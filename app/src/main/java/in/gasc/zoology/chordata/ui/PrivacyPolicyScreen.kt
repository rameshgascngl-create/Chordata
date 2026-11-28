package `in`.gasc.zoology.chordata.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.AlertDialog
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import `in`.gasc.zoology.chordata.domain.ReadingLanguage

private const val PRIVACY_CONTACT_EMAIL = "rameshgascngl@gmail.com"

/** In-app privacy disclosure; all data paths are local to this APK. */
@Composable
fun PrivacyPolicyPage(language: ReadingLanguage, textScale: Float,
                      onEraseLocalData: () -> Boolean,
                      onExportLocalData: () -> Unit,
                      onImportLocalData: () -> Unit,
                      transferMessage: String) {
    var showEraseConfirmation by remember { mutableStateOf(false) }
    var showImportConfirmation by remember { mutableStateOf(false) }
    var eraseFailed by remember { mutableStateOf(false) }
    val scale = textScale.coerceIn(1f, 2f)
    val tamil = language == ReadingLanguage.TA
    fun tr(en: String, ta: String): String = if (tamil) ta else en

    if (showEraseConfirmation) {
        AlertDialog(
            modifier = Modifier.testTag("privacy-erase-dialog"),
            onDismissRequest = { showEraseConfirmation = false },
            title = { Text(tr("Erase learning data?", "கற்றல் தரவை அழிக்கவா?")) },
            text = { Text(tr(
                "This will permanently remove completed lessons, bookmarks, quiz scores, and language and text-size preferences from this device. This cannot be undone.",
                "முடித்த பாடங்கள், சேமித்த பாடங்கள், வினா மதிப்பெண்கள், மொழி மற்றும் எழுத்தளவுத் தேர்வுகள் ஆகியவை இச்சாதனத்திலிருந்து நிரந்தரமாக நீக்கப்படும். இதை மீட்க இயலாது."
            )) },
            confirmButton = {
                TextButton(
                    modifier = Modifier.testTag("privacy-erase-confirm"),
                    onClick = {
                        showEraseConfirmation = false
                        eraseFailed = !onEraseLocalData()
                    }
                ) { Text(tr("Erase", "அழி")) }
            },
            dismissButton = {
                TextButton(
                    modifier = Modifier.testTag("privacy-erase-cancel"),
                    onClick = { showEraseConfirmation = false }
                ) { Text(tr("Cancel", "வேண்டாம்")) }
            }
        )
    }

    if (showImportConfirmation) {
        AlertDialog(
            modifier = Modifier.testTag("privacy-import-dialog"),
            onDismissRequest = { showImportConfirmation = false },
            title = { Text(tr("Restore learning progress?", "கற்றல் முன்னேற்றத்தை மீட்டெடுக்கவா?")) },
            text = { Text(tr(
                "Importing a backup replaces all learning progress, bookmarks, quiz scores and reading preferences currently saved on this device. Choose only a trusted Chordata JSON backup.",
                "காப்புக் கோப்பை இறக்குமதி செய்தால் இச்சாதனத்தில் சேமித்த பாட முன்னேற்றம், சேமித்த பாடங்கள், வினா மதிப்பெண்கள், வாசிப்பு அமைப்புகள் அனைத்தும் மாற்றப்படும். நம்பகமான CHORDATA JSON காப்புக் கோப்பை மட்டும் தேர்ந்தெடுக்கவும்."
            )) },
            confirmButton = {
                TextButton(
                    modifier = Modifier.testTag("privacy-import-confirm"),
                    onClick = { showImportConfirmation = false; onImportLocalData() }
                ) { Text(tr("Choose backup", "காப்புக் கோப்பைத் தேர்வு செய்")) }
            },
            dismissButton = {
                TextButton(
                    modifier = Modifier.testTag("privacy-import-cancel"),
                    onClick = { showImportConfirmation = false }
                ) { Text(tr("Cancel", "வேண்டாம்")) }
            }
        )
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize().testTag("privacy-policy-page"),
        contentPadding = PaddingValues(horizontal = 18.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            Text(tr("Privacy policy", "தனியுரிமைக் கொள்கை"),
                fontSize = (24f * scale).sp,
                lineHeight = (32f * scale).sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.testTag("privacy-policy-heading"),
                color = MaterialTheme.colorScheme.primary)
            Text(tr("Chordata Atlas · Updated 28 November 2026",
                "Chordata Atlas · புதுப்பிப்பு: 28 நவம்பர் 2026"),
                fontSize = (12f * scale).sp,
                lineHeight = (18f * scale).sp)
        }
        item { PrivacySection(scale,
            tr("About this app", "செயலியைப் பற்றி"),
            tr("Chordata Atlas is an offline Zoology learning app from the Department of Zoology, Government Arts & Science College, Nagercoil. No account or sign-in is required.",
               "Chordata Atlas என்பது நாகர்கோவில் அரசு கலை மற்றும் அறிவியல் கல்லூரியின் விலங்கியல் துறைக்கான இணையமற்ற கற்றல் செயலி. பயனர் கணக்கோ உள்நுழைவோ தேவையில்லை.")
        ) }
        item { PrivacySection(scale,
            tr("Stored on your device", "உங்கள் சாதனத்தில் சேமிக்கப்படும் தரவு"),
            tr("Completed lessons, bookmarks, quiz scores, reading language and text-size preference are stored in the app's private storage on your device. Unsubmitted quiz selections are held in the app's current session.",
               "முடித்த பாடங்கள், சேமித்த பாடங்கள், வினாடி வினா மதிப்பெண்கள், வாசிப்பு மொழி மற்றும் எழுத்தளவுத் தேர்வு ஆகியவை உங்கள் சாதனத்தின் செயலிக்குரிய தனிப்பட்ட சேமிப்பகத்தில் மட்டுமே பதிவாகும். சமர்ப்பிக்காத வினா விடைகள் நடப்பு பயன்பாட்டு அமர்வில் வைத்திருக்கப்படும்.")
        ) }
        item { PrivacySection(scale,
            tr("Collection and sharing", "தரவு சேகரிப்பும் பகிர்வும்"),
            tr("The app does not request Internet access. It does not send learner information to developer servers or third parties, and has no advertising, analytics or user-tracking integration. Educational figures and credits are bundled offline.",
               "இந்தச் செயலி இணைய அணுகல் அனுமதி கோராது. கற்பவரின் தரவு உருவாக்குநரின் சேவையகங்களுக்கோ மூன்றாம் தரப்பினருக்கோ அனுப்பப்படாது. விளம்பரங்கள், பயன்பாட்டுப் பகுப்பாய்வு அல்லது பயனர் கண்காணிப்புச் சேவைகள் இல்லை. கல்விப் படங்களும் அவற்றின் மூல விவரங்களும் செயலியில் உள்ளடக்கப்பட்டுள்ளன.")
        ) }
        item { PrivacySection(scale,
            tr("Protection, retention and deletion", "பாதுகாப்பு, வைத்திருத்தல் மற்றும் நீக்குதல்"),
            tr("Android private app storage is used and Android automatic backup is disabled. You may manually export learning data to a user-chosen, unencrypted JSON file and import it later. The app never uploads that file. Local preferences remain until you choose Erase all learning data below, uninstall the app or clear its storage in Android Settings > Apps > Chordata Atlas > Storage > Clear storage. No app-managed cloud copy exists.",
               "Android செயலியின் தனிப்பட்ட சேமிப்பகம் பயன்படுத்தப்படுகிறது; தானியங்கி காப்புப்பிரதி முடக்கப்பட்டுள்ளது. நீங்கள் தேர்ந்தெடுக்கும் இடத்தில் மறையாக்கம் செய்யப்படாத JSON காப்புக் கோப்பைச் சேமித்து, பின்னர் மீட்டெடுக்கலாம். செயலி அந்தக் கோப்பை இணையத்தில் பதிவேற்றாது. கீழே உள்ள கற்றல் தரவு அனைத்தையும் அழி பொத்தானைப் பயன்படுத்தினாலோ, செயலியை நீக்கினாலோ, Android அமைப்புகள் > செயலிகள் > Chordata Atlas > சேமிப்பகம் > தரவை அழி என்பதைத் தேர்ந்தெடுத்தாலோ உள்ளூர் பதிவுகள் நீங்கும். செயலி தனியாக மேகச் சேமிப்பக நகலை வைத்திருக்காது.")
        ) }
        item(key = "backup-learning-data") {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(tr("Learning data backup", "கற்றல் தரவுக் காப்பு"),
                    fontWeight = FontWeight.Bold, fontSize = (17f * scale).sp,
                    lineHeight = (24f * scale).sp,
                    color = MaterialTheme.colorScheme.primary)
                Text(tr(
                    "Export a readable JSON backup before reinstalling a differently signed QA build. The file is saved only where you choose and is not encrypted. Keep it private; importing replaces existing progress.",
                    "வேறுபட்ட கையொப்பமுள்ள சோதனைச் செயலியை மீண்டும் நிறுவுவதற்கு முன் JSON காப்பைச் சேமிக்கலாம். நீங்கள் தேர்ந்தெடுக்கும் இடத்திலேயே கோப்பு சேமிக்கப்படும்; அது மறையாக்கம் செய்யப்பட்டதல்ல. அதைத் தனிப்பட்டதாக வைத்திருக்கவும்; இறக்குமதி செய்தால் ஏற்கெனவே உள்ள கற்றல் தரவு மாற்றப்படும்."
                ), fontSize = (14f * scale).sp, lineHeight = (22f * scale).sp)
                TextButton(
                    modifier = Modifier.testTag("privacy-export-entry"),
                    onClick = onExportLocalData
                ) { Text(tr("Export learning data", "கற்றல் தரவை ஏற்றுமதி செய்"),
                    fontSize = (15f * scale).sp, lineHeight = (22f * scale).sp) }
                TextButton(
                    modifier = Modifier.testTag("privacy-import-entry"),
                    onClick = { showImportConfirmation = true }
                ) { Text(tr("Import learning data", "கற்றல் தரவை இறக்குமதி செய்"),
                    fontSize = (15f * scale).sp, lineHeight = (22f * scale).sp) }
                if (transferMessage.isNotBlank()) {
                    Text(transferMessage, modifier = Modifier.testTag("privacy-transfer-status"),
                        fontSize = (14f * scale).sp, lineHeight = (21f * scale).sp)
                }
            }
        }
        item(key = "erase-learning-data") {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                TextButton(
                    modifier = Modifier.testTag("privacy-erase-entry"),
                    onClick = {
                        eraseFailed = false
                        showEraseConfirmation = true
                    }
                ) {
                    Text(tr("Erase all learning data", "கற்றல் தரவு அனைத்தையும் அழி"),
                        fontSize = (15f * scale).sp, lineHeight = (22f * scale).sp)
                }
                if (eraseFailed) {
                    Text(tr(
                        "Could not erase saved data. Clear app storage in Android Settings instead.",
                        "சேமித்த தரவை நீக்க இயலவில்லை. Android அமைப்புகளில் செயலியின் சேமிப்பகத்தை அழிக்கவும்."
                    ), fontSize = (14f * scale).sp, lineHeight = (21f * scale).sp,
                        modifier = Modifier.testTag("privacy-erase-error"))
                }
            }
        }
        item { PrivacySection(scale,
            tr("Privacy enquiries", "தனியுரிமை தொடர்பான கேள்விகள்"),
            tr("For privacy enquiries or grievances, email the developer at $PRIVACY_CONTACT_EMAIL.",
               "தனியுரிமை தொடர்பான கேள்விகள் அல்லது குறைகளுக்குச் செயலி உருவாக்குநருக்கு $PRIVACY_CONTACT_EMAIL என்ற முகவரியில் மின்னஞ்சல் அனுப்பலாம்.")
        ) }
        item { Spacer(Modifier.height(8.dp)) }
    }
}

@Composable
private fun PrivacySection(scale: Float, heading: String, body: String) {
    Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(heading, fontWeight = FontWeight.Bold,
            fontSize = (17f * scale).sp, lineHeight = (24f * scale).sp,
            color = MaterialTheme.colorScheme.primary)
        Text(body, fontSize = (16f * scale).sp,
            lineHeight = (25f * scale).sp)
    }
}
