package com.cloudmail.client

import android.content.Context

/**
 * 保存用户配置的 cloud-mail 服务地址。
 */
object Prefs {

    private const val FILE = "cloud_mail_settings"
    private const val KEY_SERVER = "server_url"

    fun getServer(context: Context): String {
        return context.getSharedPreferences(FILE, Context.MODE_PRIVATE)
            .getString(KEY_SERVER, "") ?: ""
    }

    fun setServer(context: Context, url: String) {
        context.getSharedPreferences(FILE, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_SERVER, url.trimEnd('/'))
            .apply()
    }

    fun clearServer(context: Context) {
        context.getSharedPreferences(FILE, Context.MODE_PRIVATE)
            .edit()
            .remove(KEY_SERVER)
            .apply()
    }
}
