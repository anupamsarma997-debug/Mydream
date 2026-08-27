package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.model.AppLanguage
import com.example.data.model.LanguageStrings
import com.example.data.model.SampleInspectionPreset
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class ExampleRobolectricTest {

  @Test
  fun `read string from context`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertEquals("AR Task Monitor", appName)
  }

  @Test
  fun `verify multilingual presets translation`() {
    val hindiTitle = LanguageStrings.getAppTitle(AppLanguage.HINDI)
    assertEquals("AR उपकरण एवं यंत्र मॉनिटर", hindiTitle)

    val assameseTitle = LanguageStrings.getAppTitle(AppLanguage.ASSAMESE)
    assertEquals("AR সঁজুলি আৰু যন্ত্ৰ নিৰীক্ষক", assameseTitle)

    val preset = SampleInspectionPreset.SAMPLES.first()
    val localizedReport = LanguageStrings.getLocalizedReportForPreset(
        presetId = preset.id,
        language = AppLanguage.HINDI,
        fallbackReport = preset.mockReport
    )
    assertNotNull(localizedReport)
    assertEquals("खतरा पहचाना गया - रुकें", localizedReport.safetyStatus)
  }
}
