/*
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package com.amqhi.cloud

import android.view.View
import com.amqhi.cloud.core.Core
import com.amqhi.shared.core.NotifierBase
import com.amqhi.shared.ui.AuthActivityBase
import com.amqhi.shared.ui.AuthColors

class AuthActivity : AuthActivityBase() {
    override val notifier: NotifierBase
        get() = Core.notifier

    override fun onPrepareAuth() {
        applyAppTheme(if (isDarkMode()) AppThemeAttributes.dark() else AppThemeAttributes.light())
    }

    override fun authColors(): AuthColors {
        val theme = AppTheme.attributes
        return AuthColors(
            backgroundColor = theme.backgroundColor,
            primaryColor = theme.primaryColor,
            onPrimaryColor = theme.onPrimaryColor,
            textColorPrimary = theme.textColorPrimary,
            textColorHint = theme.textColorHint,
            dividerColor = theme.dividerColor,
            titleColor = theme.titleColor,
            titleBold = theme.titleBold,
            isDark = theme.isDark,
        )
    }

    override fun applyNavigationBar(root: View) {
        setNavigationBarColor(root)
    }

    override fun selectedUserEmail(): String = Core.getSelectedUser().email

    override fun login(launchType: Short, instanceUrl: String, email: String, password: String) {
        if (launchType == LAUNCH_RELOGIN) {
            Core.handleLogin(email = email, password = password)
        } else {
            Core.handleLogin(instanceUrl = instanceUrl, email = email, password = password)
        }
    }

    override fun register(instanceUrl: String, email: String, name: String, password: String) {
        Core.handleRegister(
            instanceUrl = instanceUrl,
            email = email,
            name = name,
            password = password,
        )
    }
}
