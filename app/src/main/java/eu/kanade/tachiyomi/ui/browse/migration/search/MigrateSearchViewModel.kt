package eu.kanade.tachiyomi.ui.browse.migration.search

import androidx.lifecycle.viewModelScope
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.Assisted
import dev.zacsweers.metro.AssistedFactory
import dev.zacsweers.metro.AssistedInject
import dev.zacsweers.metro.ContributesIntoMap
import dev.zacsweers.metrox.viewmodel.ManualViewModelAssistedFactory
import dev.zacsweers.metrox.viewmodel.ManualViewModelAssistedFactoryKey
import eu.kanade.domain.manga.model.toSManga
import eu.kanade.domain.source.service.SourcePreferences
import eu.kanade.tachiyomi.extension.ExtensionManager
import eu.kanade.tachiyomi.source.Source
import eu.kanade.tachiyomi.ui.browse.source.globalsearch.SearchItemResult
import eu.kanade.tachiyomi.ui.browse.source.globalsearch.SearchViewModel
import kotlinx.coroutines.launch
import tachiyomi.domain.manga.interactor.GetManga
import tachiyomi.domain.manga.interactor.NetworkToLocalManga
import tachiyomi.domain.source.service.SourceManager

@AssistedInject
class MigrateSearchViewModel(
    @Assisted val mangaId: Long,
    sourcePreferences: SourcePreferences,
    extensionManager: ExtensionManager,
    networkToLocalManga: NetworkToLocalManga,
    private val getMangaForValidation: GetManga,
    preferences: SourcePreferences,
    private val sourceManager: SourceManager,
) : SearchViewModel(
        sourcePreferences = sourcePreferences,
        sourceManager = sourceManager,
        extensionManager = extensionManager,
        networkToLocalManga = networkToLocalManga,
        getManga = getMangaForValidation,
        preferences = preferences,
    ) {
    @AssistedFactory
    @ManualViewModelAssistedFactoryKey
    @ContributesIntoMap(AppScope::class)
    interface Factory : ManualViewModelAssistedFactory {
        fun create(mangaId: Long): MigrateSearchViewModel
    }

    private val migrationSources by lazy { sourcePreferences.migrationSources.get() }

    override val sortComparator = { map: Map<Source, SearchItemResult> ->
        compareBy<Source>(
            { (map[it] as? SearchItemResult.Success)?.isEmpty ?: true },
            { migrationSources.indexOf(it.id) },
        )
    }

    init {
        viewModelScope.launch {
            val manga = getMangaForValidation.await(mangaId)!!
            updateState {
                it.copy(
                    from = manga,
                    searchQuery = manga.title,
                )
            }
            search()
        }
    }

    /**
     * Only allow a source switch when the candidate has at least as many chapters
     * as the current source. Counts are fetched from the source APIs, not inferred
     * from search-result metadata.
     */
    fun validateAndSetMigrateDialog(target: tachiyomi.domain.manga.model.Manga) {
        viewModelScope.launch {
            val current = getMangaForValidation.await(mangaId) ?: return@launch
            val currentSource = sourceManager.get(current.source)
            val targetSource = sourceManager.get(target.source)
            if (currentSource == null || targetSource == null) {
                updateState {
                    it.copy(
                        dialog =
                            SearchViewModel.Dialog.SourceChapterCountWarning(
                                null,
                                null,
                                "Chapter counts could not be checked for one of these sources.",
                            ),
                    )
                }
                return@launch
            }
            try {
                val currentCount =
                    kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
                        currentSource
                            .getMangaUpdate(
                                current.toSManga(),
                                emptyList(),
                                fetchDetails = false,
                                fetchChapters = true,
                            ).chapters.size
                    }
                val targetCount =
                    kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
                        targetSource
                            .getMangaUpdate(
                                target.toSManga(),
                                emptyList(),
                                fetchDetails = false,
                                fetchChapters = true,
                            ).chapters.size
                    }
                if (targetCount < currentCount) {
                    updateState {
                        it.copy(
                            dialog =
                                SearchViewModel.Dialog.SourceChapterCountWarning(
                                    currentCount,
                                    targetCount,
                                    "This source has fewer chapters than the current source.",
                                ),
                        )
                    }
                } else {
                    setMigrateDialog(mangaId, target)
                }
            } catch (e: Exception) {
                updateState {
                    it.copy(
                        dialog =
                            SearchViewModel.Dialog.SourceChapterCountWarning(
                                null,
                                null,
                                "Could not verify chapter counts. Please try again later.",
                            ),
                    )
                }
            }
        }
    }

    override suspend fun getEnabledSources(): List<Source> = migrationSources.mapNotNull { sourceManager.get(it) }
}
