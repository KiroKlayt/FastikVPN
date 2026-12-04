package com.example.vpn.ui.theme.models

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import com.example.vpn.ui.theme.constans.Dimens

/**
 * Скругления компонентов. Значения берутся из Dimens (радиусы с дашборда):
 *  small  - карточка IP и нижнее меню;
 *  medium - кнопки.
 */
val AppShapes = Shapes(
    small = RoundedCornerShape(Dimens.IpCardRadius),
    medium = RoundedCornerShape(Dimens.EnterButtonRadius),
    large = RoundedCornerShape(Dimens.BottomBarRadius)
)