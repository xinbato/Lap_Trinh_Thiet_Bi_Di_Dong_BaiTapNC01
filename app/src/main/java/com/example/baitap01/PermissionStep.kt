package com.example.baitap01

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class PermissionStep(
    val permission: String,
    @field:StringRes val titleRes: Int,
    @field:StringRes val descRes: Int,
    @field:DrawableRes val iconRes: Int,
    @field:StringRes val actionBtnRes: Int
)
