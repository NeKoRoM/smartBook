package com.kursx.smartbook.translation.adapter;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0017\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000e¨\u0006\u001d"}, m150671d2 = {"Lcom/kursx/smartbook/translation/adapter/TranslationBodyItem;", "Lcom/kursx/smartbook/translation/adapter/BodyItem;", "", "translation", "synonyms", "means", "examples", "", "frequency", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getExamples", "e", "I", "getFrequency", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final /* data */ class TranslationBodyItem implements BodyItem {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String translation;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String synonyms;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final String means;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final String examples;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final int frequency;

    public TranslationBodyItem(String translation, String str, String str2, String str3, int i3) {
        Intrinsics.m151744j(translation, "translation");
        this.translation = translation;
        this.synonyms = str;
        this.means = str2;
        this.examples = str3;
        this.frequency = i3;
    }

    public /* synthetic */ TranslationBodyItem(String str, String str2, String str3, String str4, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i4 & 16) != 0 ? 0 : i3);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getMeans() {
        return this.means;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getSynonyms() {
        return this.synonyms;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getTranslation() {
        return this.translation;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TranslationBodyItem)) {
            return false;
        }
        TranslationBodyItem translationBodyItem = (TranslationBodyItem) other;
        return Intrinsics.m151739e(this.translation, translationBodyItem.translation) && Intrinsics.m151739e(this.synonyms, translationBodyItem.synonyms) && Intrinsics.m151739e(this.means, translationBodyItem.means) && Intrinsics.m151739e(this.examples, translationBodyItem.examples) && this.frequency == translationBodyItem.frequency;
    }

    public int hashCode() {
        int iHashCode = this.translation.hashCode() * 31;
        String str = this.synonyms;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.means;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.examples;
        return ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.frequency;
    }

    public String toString() {
        return "TranslationBodyItem(translation=" + this.translation + ", synonyms=" + this.synonyms + ", means=" + this.means + ", examples=" + this.examples + ", frequency=" + this.frequency + ")";
    }
}
