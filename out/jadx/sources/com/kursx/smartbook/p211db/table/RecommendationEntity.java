package com.kursx.smartbook.p211db.table;

import com.kursx.smartbook.p211db.model.BaseEntity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0015\u0010\u0018¨\u0006\u001b"}, m150671d2 = {"Lcom/kursx/smartbook/db/table/RecommendationEntity;", "Lcom/kursx/smartbook/db/model/BaseEntity;", "", "word", "language", "", "count", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "I", "a", "(I)V", "f", "Companion", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final /* data */ class RecommendationEntity extends BaseEntity {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String word;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final String language;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private int count;

    public RecommendationEntity(String word, String language, int i3) {
        Intrinsics.m151744j(word, "word");
        Intrinsics.m151744j(language, "language");
        this.word = word;
        this.language = language;
        this.count = i3;
    }

    public /* synthetic */ RecommendationEntity(String str, String str2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i4 & 4) != 0 ? 1 : i3);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getWord() {
        return this.word;
    }

    /* JADX INFO: renamed from: d */
    public final void m101787d(int i3) {
        this.count = i3;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommendationEntity)) {
            return false;
        }
        RecommendationEntity recommendationEntity = (RecommendationEntity) other;
        return Intrinsics.m151739e(this.word, recommendationEntity.word) && Intrinsics.m151739e(this.language, recommendationEntity.language) && this.count == recommendationEntity.count;
    }

    public int hashCode() {
        return (((this.word.hashCode() * 31) + this.language.hashCode()) * 31) + this.count;
    }

    public String toString() {
        return "RecommendationEntity(word=" + this.word + ", language=" + this.language + ", count=" + this.count + ")";
    }
}
