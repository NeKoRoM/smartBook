package com.kursx.smartbook.news;

import com.applovin.sdk.AppLovinEventTypes;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b2\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3¨\u00064"}, m150671d2 = {"Lcom/kursx/smartbook/news/Update;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "c", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "g", "h", "i", "j", CampaignEx.JSON_KEY_AD_K, "l", "m", C13832nb.f102296q, "o", TtmlNode.TAG_P, CampaignEx.JSON_KEY_AD_Q, "r", "s", "t", "u", "v", "w", "x", "y", "z", "A", "B", "C", "D", "E", "F", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "news_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public enum Update {
    UpdateOxford("update_oxford"),
    TranslatorsDisabling("translators_disabling"),
    TranslatorScreen("translator_screen"),
    UkrainianReverso("ukrainian_reverso"),
    BackButton("back_button"),
    GoogleInitial("google_initial"),
    PremiumFeatures("premium_features"),
    Login(AppLovinEventTypes.USER_LOGGED_IN),
    UkrainianOffline("ukrainian_offline"),
    UkrainianDeepl("ukrainian_deepl"),
    Top100("top_100"),
    Report("report"),
    TranslationPronunciation("translation_pronunciation"),
    ManyFonts("many_fonts"),
    Pinuin("pinuin"),
    OfflineServices("offline_services"),
    ChatGptText("chatgpt_text"),
    ChatGptWord("chatgpt_word"),
    WordStatistics("word_statistics"),
    ExportSelection("export_selection"),
    Ngsl("ngsl"),
    LongClick("long_click"),
    Comparing("comparing"),
    GPT4("gpt_4"),
    Search(AppLovinEventTypes.USER_EXECUTED_SEARCH),
    RestrictedAccess("restricted_access"),
    WordStatisticsFilter("words_statistics_filter"),
    AutoPronunciation("auto_pronunciation"),
    OfflineParagraphs("paragraphs_offline_translation"),
    Phrases("phrases"),
    Learnt("learnt"),
    TranslationSpeed("translation_speed"),
    PageMode("page_mode"),
    Offline("offline"),
    Bionic("bionic"),
    Backup("backup"),
    KnownWords("known_words"),
    AIs("ais"),
    Explanation("explanation"),
    Grammar("grammar"),
    Etymology("etymology"),
    OpenRouter("openrouter"),
    BooksFilter("update_books_filter");


    /* JADX INFO: renamed from: V */
    private static final /* synthetic */ EnumEntries f111406V = EnumEntriesKt.m151454a(m104130a());

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String value;

    Update(String str) {
        this.value = str;
    }

    /* JADX INFO: renamed from: b */
    public static EnumEntries m104131b() {
        return f111406V;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getValue() {
        return this.value;
    }
}
