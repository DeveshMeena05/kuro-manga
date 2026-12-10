package eu.kanade.tachiyomi.ui.base.delegate

import android.app.Activity
import eu.kanade.domain.ui.model.AppTheme
import eu.kanade.tachiyomi.R
import mihon.app.di.appGraph

interface ThemingDelegate {
    fun applyAppTheme(activity: Activity)

    companion object {
        fun getThemeResIds(appTheme: AppTheme, isAmoled: Boolean): List<Int> {
            return buildList(2) {
                add(themeResources.getOrDefault(appTheme, R.style.Theme_Tachiyomi))
                if (isAmoled) add(R.style.ThemeOverlay_Tachiyomi_Amoled)
            }
        }
    }
}

class ThemingDelegateImpl : ThemingDelegate {
    override fun applyAppTheme(activity: Activity) {
        val uiPreferences = activity.appGraph.uiPreferences
        ThemingDelegate.getThemeResIds(uiPreferences.appTheme.get(), uiPreferences.themeDarkAmoled.get())
            .forEach(activity::setTheme)
    }
}

private val themeResources: Map<AppTheme, Int> = mapOf(
    AppTheme.FROST to R.style.Theme_Tachiyomi,
    AppTheme.MONET to R.style.Theme_Tachiyomi_Monet,
    AppTheme.AURORA to R.style.Theme_Tachiyomi_Aurora,
    AppTheme.ROSE_QUARTZ to R.style.Theme_Tachiyomi_RoseQuartz,
    AppTheme.MIDNIGHT_INK to R.style.Theme_Tachiyomi_MidnightInk,
    AppTheme.SAGE_MIST to R.style.Theme_Tachiyomi_SageMist,
    AppTheme.GRAPHITE to R.style.Theme_Tachiyomi_Graphite,
)
