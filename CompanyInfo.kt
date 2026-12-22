package com.gobletapps.winescenenote.config

/**
 * 事業者情報（1か所にまとめる）。コードの中に、会社名・連絡先・URLを直接書かない。
 * 値が決まるまでは、仮の文字（大文字の英語）のまま。URL は、https:// で始まる値を入れると、リンクが有効になる。
 * 差し替える場所の一覧は docs/Company_Placeholders.md
 */
object CompanyInfo {
    const val NAME_JA = "GobletApps" // 会社の登記前の仮の名前
    const val NAME_EN = "GobletApps"
    const val SUPPORT_EMAIL = "gobletapps@gmail.com"
    const val SUPPORT_URL = "SUPPORT_URL"
    const val PRIVACY_URL = "https://gobletapps.github.io/wine-scene-note/privacy.html"
    const val TERMS_URL = "https://gobletapps.github.io/wine-scene-note/terms.html"
    const val EXTERNAL_URL = "https://gobletapps.github.io/wine-scene-note/privacy.html#external" // 外部に送る情報（プライバシーポリシー内の章でもよい）
    const val TOKUSHOHO_URL = "TOKUSHOHO_URL" // 特定商取引法に基づく表記
    const val COPYRIGHT_YEAR = "2027"

    /** 著作権表示（例: © 2027 XXXX） */
    val copyright: String get() = "© $COPYRIGHT_YEAR $NAME_EN"

    /** 仮の文字のままではないか（URL は https:// で始まる値、メールは @ を含む値） */
    fun isUrlReady(url: String): Boolean = url.startsWith("https://")
    fun isEmailReady(email: String): Boolean = '@' in email
}
