## Download and Install

1. Go to the [Releases](https://github.com/sora-nova/Book-Reader/releases) page on this repository.
2. Open the latest release (**Book Reader v1.0.0**) and download `BookReader.apk` under **Assets**.
3. Open `BookReader.apk` on your Android device (allow installing unknown apps from your browser if prompted) and tap **Install**.
# Book-Reader
An Android book-reading application that combines an HTML-based reading surface (`app/src/main/assets/book-reader.html`) with native Android UI controls, a reader settings sheet, chapter navigation, and display adjustments[cite: 9, 10].

## Features

* **HTML Reading Surface & Library Flow:** Renders book content through `book-reader.html` paired with native Android UI, library browsing, loading states, and live page tracking (`Page X / total`)[cite: 9, 10].
* **Flexible Navigation:** Switch between `Right ->`, `Left <-`, and `Scroll` modes, toggle tap-to-turn and page animations, split two-page spreads, and jump across chapters.
* **Reader Settings Sheet & Tools:** Open native reader controls and built-in tools without leaving your reading session[cite: 10].

## Display Controls

Customize readability and visual comfort directly from the reader controls:

* **Dim** — Lower screen brightness/overlay intensity for low-light reading[cite: 10].
* **Warmth** — Shift color warmth to reduce harsh blue light[cite: 10].
* **Saturation** — Adjust color intensity across pages and illustrations[cite: 10].
* **Contrast** — Increase or tune text-to-background contrast[cite: 10].
* **Grayscale** — View content in monochrome[cite: 10].
* **Inverted** — Flip light and dark tones for high-contrast or night reading[cite: 10].

## Project Structure

* `app/src/main/assets/book-reader.html` — Core HTML/WebView reading view[cite: 9, 10].
* `app/src/main/java/.../MainActivity.java` — Main Android activity and native-to-reader bridge[cite: 9].
* `app/src/main/res/` — Layouts, themes, launcher icons, and visual resources[cite: 3, 9].
* `build.gradle.kts`, `settings.gradle.kts`, `gradle/` — Gradle build configuration and version catalog[cite: 6, 9, 10].

## Building in Android Studio

1. Clone the repository:
   ```bash
   git clone [https://github.com/sora-nova/Book-Reader.git](https://github.com/sora-nova/Book-Reader.git)
   ```[cite: 2, 10]
2. Open **Android Studio** and select **Open** (or **File > Open**), then choose the `Book-Reader` folder[cite: 3, 9, 10].
3. Wait for Android Studio to index files and sync Gradle dependencies (it will create a local `local.properties` file pointing to your Android SDK, which is excluded by `.gitignore`)[cite: 6, 9].
4. Select an emulator or connected Android device and click **Run** (`Shift + F10`) to build and install the app.
