package tables;

import com.kursx.smartbook.p211db.model.BaseEntity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u0019\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001a\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001b\u0010\u0016¨\u0006\u001c"}, m150671d2 = {"Ltables/Dividing;", "", "", "book_id", "", "chapter", "indexes", "type", BaseEntity.f107935ID, "<init>", "(JLjava/lang/String;Ljava/lang/String;JJ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final /* data */ class Dividing {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final long book_id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String chapter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final String indexes;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final long type;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final long _id;

    public Dividing(long j3, String chapter, String indexes, long j4, long j5) {
        Intrinsics.m151744j(chapter, "chapter");
        Intrinsics.m151744j(indexes, "indexes");
        this.book_id = j3;
        this.chapter = chapter;
        this.indexes = indexes;
        this.type = j4;
        this._id = j5;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getBook_id() {
        return this.book_id;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getChapter() {
        return this.chapter;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getIndexes() {
        return this.indexes;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long get_id() {
        return this._id;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Dividing)) {
            return false;
        }
        Dividing dividing = (Dividing) other;
        return this.book_id == dividing.book_id && Intrinsics.m151739e(this.chapter, dividing.chapter) && Intrinsics.m151739e(this.indexes, dividing.indexes) && this.type == dividing.type && this._id == dividing._id;
    }

    public int hashCode() {
        return (((((((AbstractC3742q.m42684a(this.book_id) * 31) + this.chapter.hashCode()) * 31) + this.indexes.hashCode()) * 31) + AbstractC3742q.m42684a(this.type)) * 31) + AbstractC3742q.m42684a(this._id);
    }

    public String toString() {
        return "Dividing(book_id=" + this.book_id + ", chapter=" + this.chapter + ", indexes=" + this.indexes + ", type=" + this.type + ", _id=" + this._id + ")";
    }
}
