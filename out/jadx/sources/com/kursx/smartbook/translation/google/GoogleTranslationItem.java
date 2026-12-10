package com.kursx.smartbook.translation.google;

import com.kursx.smartbook.translation.adapter.BodyItem;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u000e\u001a\u0004\b\t\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Lcom/kursx/smartbook/translation/google/GoogleTranslationItem;", "Lcom/kursx/smartbook/translation/adapter/BodyItem;", "", "translation", "synonyms", "", "frequency", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "()I", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class GoogleTranslationItem implements BodyItem {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String translation;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String synonyms;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int frequency;

    public GoogleTranslationItem(String translation, String synonyms, int i3) {
        Intrinsics.m151744j(translation, "translation");
        Intrinsics.m151744j(synonyms, "synonyms");
        this.translation = translation;
        this.synonyms = synonyms;
        this.frequency = i3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getFrequency() {
        return this.frequency;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getSynonyms() {
        return this.synonyms;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getTranslation() {
        return this.translation;
    }
}
