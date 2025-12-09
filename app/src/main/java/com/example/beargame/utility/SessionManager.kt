// util/SessionManager.kt
class SessionManager(context: Context) {
    private val prefs = context.getSharedPreferences("session", Context.MODE_PRIVATE)

    fun saveUserId(id: Long) {
        prefs.edit().putLong("userId", id).apply()
    }

    fun getUserId(): Long? {
        val id = prefs.getLong("userId", -1)
        return if (id == -1L) null else id
    }

    fun clear() = prefs.edit().clear().apply()
}
