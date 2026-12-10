package com.kursx.smartbook.entities;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, m150671d2 = {"Lcom/kursx/smartbook/entities/Region;", "", "", "id", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "c", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "g", "h", "i", "j", CampaignEx.JSON_KEY_AD_K, "l", "entities_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public enum Region {
    Other("other"),
    Russia("russia"),
    Ukraine("ukraine"),
    Belarus("belarus"),
    Poland("Poland"),
    Armenia("Armenia"),
    Kyrgyzstan("Kyrgyzstan"),
    Kazakhstan("Kazakhstan"),
    Europe("Europe");


    /* JADX INFO: renamed from: n */
    private static final /* synthetic */ EnumEntries f109115n = EnumEntriesKt.m151454a(m102616a());

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String id;

    Region(String str) {
        this.id = str;
    }

    /* JADX INFO: renamed from: b */
    public static EnumEntries m102617b() {
        return f109115n;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getId() {
        return this.id;
    }
}
