# LearnPrefs – Educational App with SharedPreferences

An Android app (Java) that shows educational lessons and lets the user choose:
- **App language**: English / Arabic
- **Text size**: Small / Medium / Large

Settings are saved locally with **SharedPreferences** and loaded automatically when the app restarts.

## Project structure
| File | Role |
|---|---|
| `PrefsManager.java` | Saves and reads language + text size using SharedPreferences |
| `BaseActivity.java` | Applies the saved language to every screen |
| `MainActivity.java` | Shows lessons in a RecyclerView with the saved text size |
| `SettingsActivity.java` | Lets the user pick language and text size, then saves them |
| `LessonAdapter.java` / `Lesson.java` | RecyclerView adapter and model |
| `res/values` and `res/values-ar` | English and Arabic texts + lesson content |

## How it works
1. User opens **Settings**, chooses a language and text size, then presses **Save**.
2. `PrefsManager` stores the values with `SharedPreferences.Editor.putString(...).apply()`.
3. On every app start, `BaseActivity` reads the language and `MainActivity` reads the text size, and both are applied automatically.
