/*
 * Copyright 2021 The Android Open Source Project
 * Copyright 2023 Eliezer Graber
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 */

package com.eygraber.compose.placeholder

import com.tencent.kuikly.compose.ui.geometry.Offset
import com.tencent.kuikly.compose.ui.geometry.Size
import com.tencent.kuikly.compose.ui.graphics.Brush
import com.tencent.kuikly.compose.ui.graphics.Color

internal actual fun shimmerBrush(
  highlightColor: Color,
  progress: Float,
  size: Size,
): Brush = Brush.linearGradient(
  colors = listOf(
    highlightColor.copy(alpha = 0f),
    highlightColor,
    highlightColor.copy(alpha = 0f),
  ),
  start = Offset.Zero,
  end = Offset(
    x = (maxOf(size.width, size.height) * progress * 2).coerceAtLeast(0.01f),
    y = (maxOf(size.width, size.height) * progress * 2).coerceAtLeast(0.01f),
  ),
)
