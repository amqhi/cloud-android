
package com.amqhi.cloud

import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.amqhi.cloud.core.Core
import com.amqhi.cloud.core.NavigationBarStyle
import com.amqhi.shared.ui.applyNavigationBar

fun AppCompatActivity.setNavigationBarColor(rootComponent: View) {
    val theme = AppTheme.attributes
    applyNavigationBar(
        rootComponent = rootComponent,
        transparent = Core.settings.getNavigationBarStyle() == NavigationBarStyle.TRANSPARENT,
        backgroundColor = theme.backgroundColor,
        isDark = theme.isDark,
    )
}
