// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 Khushu contributors

package io.github.khushulabs.engine

internal fun buildDeviceLine(
  manufacturer: String?,
  brand: String?,
  model: String?,
  product: String?,
  android: String?,
  sdk: Int,
  build: String?,
  incremental: String?,
  versionName: String?,
  versionCode: Long?,
): String {
  val app = if (versionCode == null) "unknown" else "${sanitize(versionName)}($versionCode)"
  return "device manufacturer=${sanitize(manufacturer)} brand=${sanitize(brand)} " +
    "model=${sanitize(model)} product=${sanitize(product)} android=${sanitize(android)} sdk=$sdk " +
    "build=${sanitize(build)} incremental=${sanitize(incremental)} app=$app"
}

private fun sanitize(value: String?): String =
  if (value.isNullOrBlank()) "unknown" else value.map { if (it.isWhitespace()) '_' else it }.joinToString("")
