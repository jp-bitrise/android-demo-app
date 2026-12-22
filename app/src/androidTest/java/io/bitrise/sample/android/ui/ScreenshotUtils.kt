package io.bitrise.sample.android.ui

import android.os.ParcelFileDescriptor
import androidx.test.platform.app.InstrumentationRegistry

// Must match deviceScreenshotsDirectory in app/build.gradle
private const val SCREENSHOTS_DIRECTORY = "/sdcard/Pictures/screenshots"

/**
 * Saves a screenshot that Bitrise can attach to the test case in Test Reports.
 *
 * Bitrise matches files to tests by name: <classname>__<test name>__<label>.png
 *
 * The screenshot is taken with a shell command, so the app needs no storage permission.
 */
fun takeScreenshot(className: String, testName: String, label: String) {
    val path = "$SCREENSHOTS_DIRECTORY/${className}__${testName}__$label.png"
    runShellCommand("mkdir -p $SCREENSHOTS_DIRECTORY")
    runShellCommand("screencap -p $path")
    check(runShellCommand("ls $path").trim() == path) { "Screenshot was not saved to $path" }
}

/** Runs the command and waits for it to finish by reading all of its output. */
private fun runShellCommand(command: String): String {
    val output = InstrumentationRegistry.getInstrumentation().uiAutomation.executeShellCommand(command)
    return ParcelFileDescriptor.AutoCloseInputStream(output).bufferedReader().use { it.readText() }
}
