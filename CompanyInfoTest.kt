package com.gobletapps.winescenenote.config

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class CompanyInfoTest {
    @Test fun publishedValuesAreReady() {
        assertTrue(CompanyInfo.isUrlReady(CompanyInfo.PRIVACY_URL))
        assertTrue(CompanyInfo.isUrlReady(CompanyInfo.TERMS_URL))
        assertTrue(CompanyInfo.isUrlReady(CompanyInfo.EXTERNAL_URL))
        assertTrue(CompanyInfo.isEmailReady(CompanyInfo.SUPPORT_EMAIL))
        assertFalse(CompanyInfo.isUrlReady(CompanyInfo.TOKUSHOHO_URL)) // 一般公開の時に入れる
    }

    @Test fun realValuesAreReady() {
        assertTrue(CompanyInfo.isUrlReady("https://example.com/privacy"))
        assertFalse(CompanyInfo.isUrlReady("http://example.com"))
        assertTrue(CompanyInfo.isEmailReady("support@example.com"))
    }

    @Test fun copyrightHasYearAndName() {
        assertTrue(CompanyInfo.copyright.startsWith("© "))
        assertTrue(CompanyInfo.copyright.contains(CompanyInfo.NAME_EN))
    }
}
