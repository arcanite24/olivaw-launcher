package app.olauncher

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

/**
 * Receives Now Reading updates from Encyclopedia so the home screen can display
 * the active book title and reading progress even while offline.
 */
class NowReadingReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != ACTION_NOW_READING) return
        val title = intent.getStringExtra("title")?.trim().orEmpty()
        if (title.isEmpty()) return
        val author = intent.getStringExtra("author")?.trim().orEmpty()
        val percent = intent.getFloatExtra("percent", 0f).coerceIn(0f, 1f)
        val bookId = intent.getStringExtra("bookId")?.trim().orEmpty()

        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_TITLE, title)
            .putString(KEY_AUTHOR, author)
            .putFloat(KEY_PERCENT, percent)
            .putString(KEY_BOOK_ID, bookId)
            .putLong(KEY_UPDATED_AT, System.currentTimeMillis())
            .apply()
    }

    companion object {
        const val ACTION_NOW_READING = "io.github.arcanite24.encyclopedia.NOW_READING"
        const val PREFS_NAME = "olivaw_now_reading"
        const val KEY_TITLE = "title"
        const val KEY_AUTHOR = "author"
        const val KEY_PERCENT = "percent"
        const val KEY_BOOK_ID = "book_id"
        const val KEY_UPDATED_AT = "updated_at"
    }
}
