
package com.amqhi.cloud

import com.amqhi.shared.core.User
import com.amqhi.shared.ui.AvatarView

fun AvatarView.setUser(user: User) {
    val theme = AppTheme.attributes
    setAvatar(
        name = user.name,
        picturePath = user.cachedPicturePath,
        backgroundColor = theme.primaryColor,
        textColor = theme.onPrimaryColor,
    )
}
