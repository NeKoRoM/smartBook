package com.kursx.smartbook.entities;

import com.json.C13371cr;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000e\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u000b\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Lcom/kursx/smartbook/entities/OfflineTranslationEntity;", "Lcom/kursx/smartbook/entities/BaseEntity;", "", "word", "translator", "direction", C13371cr.f99728n, "", "count", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "e", "()Ljava/lang/String;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "I", "getCount", "()I", "entities_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class OfflineTranslationEntity extends BaseEntity {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String word;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String translator;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final String direction;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final String response;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final int count;

    public OfflineTranslationEntity(String word, String translator, String direction, String response, int i3) {
        Intrinsics.m151744j(word, "word");
        Intrinsics.m151744j(translator, "translator");
        Intrinsics.m151744j(direction, "direction");
        Intrinsics.m151744j(response, "response");
        this.word = word;
        this.translator = translator;
        this.direction = direction;
        this.response = response;
        this.count = i3;
    }

    public /* synthetic */ OfflineTranslationEntity(String str, String str2, String str3, String str4, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i4 & 16) != 0 ? 1 : i3);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDirection() {
        return this.direction;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getResponse() {
        return this.response;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getTranslator() {
        return this.translator;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getWord() {
        return this.word;
    }
}
