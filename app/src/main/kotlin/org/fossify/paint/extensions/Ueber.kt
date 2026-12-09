package org.fossify.paint.extensions

import org.fossify.commons.activities.BaseSimpleActivity
import org.fossify.commons.helpers.LICENSE_GLIDE
import org.fossify.commons.models.FAQItem
import org.fossify.paint.BuildConfig
import org.fossify.paint.R

/**
 * Ueber-Seite der App (Lizenzen und FAQ wie bisher). Aufgerufen aus dem Menue der Hauptansicht und
 * aus dem Rosenweg-Abschnitt der Einstellungen (RosenwegEinstellungen.einbinden).
 */
fun BaseSimpleActivity.launchAbout() {
    val licenses = LICENSE_GLIDE

    val faqItems = ArrayList<FAQItem>()

    if (resources.getBoolean(R.bool.is_google_play_build)) {
        faqItems.add(FAQItem(R.string.faq_2_title_commons, R.string.faq_2_text_commons))
        faqItems.add(FAQItem(R.string.faq_6_title_commons, R.string.faq_6_text_commons))
        faqItems.add(FAQItem(R.string.faq_7_title_commons, R.string.faq_7_text_commons))
        faqItems.add(FAQItem(R.string.faq_10_title_commons, R.string.faq_10_text_commons))
    }

    startAboutActivity(
        appNameId = R.string.app_name,
        licenseMask = licenses,
        versionName = BuildConfig.VERSION_NAME,
        faqItems = faqItems,
        showFAQBeforeMail = false
    )
}
