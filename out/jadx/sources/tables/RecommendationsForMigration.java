package tables;

import com.kursx.smartbook.p211db.model.BaseEntity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u0017\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016¨\u0006\u001a"}, m150671d2 = {"Ltables/RecommendationsForMigration;", "", "", BaseEntity.f107935ID, "", "word", "language", "count", "<init>", "(JLjava/lang/String;Ljava/lang/String;J)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "c", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final /* data */ class RecommendationsForMigration {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final long _id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String word;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final String language;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final long count;

    public RecommendationsForMigration(long j3, String word, String language, long j4) {
        Intrinsics.m151744j(word, "word");
        Intrinsics.m151744j(language, "language");
        this._id = j3;
        this.word = word;
        this.language = language;
        this.count = j4;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getCount() {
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

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long get_id() {
        return this._id;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommendationsForMigration)) {
            return false;
        }
        RecommendationsForMigration recommendationsForMigration = (RecommendationsForMigration) other;
        return this._id == recommendationsForMigration._id && Intrinsics.m151739e(this.word, recommendationsForMigration.word) && Intrinsics.m151739e(this.language, recommendationsForMigration.language) && this.count == recommendationsForMigration.count;
    }

    public int hashCode() {
        return (((((AbstractC3742q.m42684a(this._id) * 31) + this.word.hashCode()) * 31) + this.language.hashCode()) * 31) + AbstractC3742q.m42684a(this.count);
    }

    public String toString() {
        return "RecommendationsForMigration(_id=" + this._id + ", word=" + this.word + ", language=" + this.language + ", count=" + this.count + ")";
    }
}
