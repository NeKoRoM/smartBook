package com.kursx.smartbook.reader.holder;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m150671d2 = {"Lcom/kursx/smartbook/reader/holder/ReaderHolderType;", "", "", "type", "<init>", "(Ljava/lang/String;II)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "()I", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "g", "h", "i", "j", CampaignEx.JSON_KEY_AD_K, "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public enum ReaderHolderType {
    Text(0),
    Image(1),
    Last(2),
    Title(3),
    SubTitle(4),
    P(5),
    Empty(6),
    ComposeText(7);


    /* JADX INFO: renamed from: m */
    private static final /* synthetic */ EnumEntries f113538m = EnumEntriesKt.m151454a(m105566a());

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int type;

    ReaderHolderType(int i3) {
        this.type = i3;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getType() {
        return this.type;
    }
}
