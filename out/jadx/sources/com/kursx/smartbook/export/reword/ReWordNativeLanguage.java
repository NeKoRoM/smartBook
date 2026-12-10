package com.kursx.smartbook.export.reword;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\b\u001a\u0004\b\n\u0010\tj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, m150671d2 = {"Lcom/kursx/smartbook/export/reword/ReWordNativeLanguage;", "", "", "code3", "language", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "()Ljava/lang/String;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "g", "h", "i", "j", CampaignEx.JSON_KEY_AD_K, "l", "m", C13832nb.f102296q, "o", "export_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public enum ReWordNativeLanguage {
    RUSSIAN("rus", "ru"),
    TURKISH("tur", "tr"),
    SPANISH("spa", "es"),
    ITALIAN("ita", "it"),
    DEUTSCH("deu", DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR),
    KOREAN("kor", "ko"),
    FRENCH("fra", "fr"),
    UKRAINIAN("ukr", "uk"),
    JAPANESE("jpn", "ja"),
    CHINESE_HANS("zhs", "zh"),
    CHINESE_HANT("zht", "zhtw");


    /* JADX INFO: renamed from: q */
    private static final /* synthetic */ EnumEntries f109390q = EnumEntriesKt.m151454a(m102767a());

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String code3;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String language;

    ReWordNativeLanguage(String str, String str2) {
        this.code3 = str;
        this.language = str2;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCode3() {
        return this.code3;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }
}
