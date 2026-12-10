package com.kursx.smartbook.entities;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000f\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0011\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000b\u0010\u0015¨\u0006\u0016"}, m150671d2 = {"Lcom/kursx/smartbook/entities/TextTranslationEntity;", "Lcom/kursx/smartbook/entities/BaseEntity;", "", "hash", "translator", "direction", "translation", "", "temporary", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getHash", "()Ljava/lang/String;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getDirection", "e", "f", "Z", "()Z", "entities_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class TextTranslationEntity extends BaseEntity {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String hash;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String translator;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final String direction;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final String translation;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final boolean temporary;

    public TextTranslationEntity(String hash, String translator, String direction, String translation, boolean z2) {
        Intrinsics.m151744j(hash, "hash");
        Intrinsics.m151744j(translator, "translator");
        Intrinsics.m151744j(direction, "direction");
        Intrinsics.m151744j(translation, "translation");
        this.hash = hash;
        this.translator = translator;
        this.direction = direction;
        this.translation = translation;
        this.temporary = z2;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getTemporary() {
        return this.temporary;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getTranslation() {
        return this.translation;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getTranslator() {
        return this.translator;
    }
}
