package tables;

import androidx.core.app.NotificationCompat;
import com.kursx.smartbook.p211db.model.BaseEntity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0019\u001a\u0004\b!\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u0019\u001a\u0004\b\"\u0010\u001bR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0019\u001a\u0004\b \u0010\u001bR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u0019\u001a\u0004\b\u0018\u0010\u001bR\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b\u001e\u0010\u001bR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b#\u0010\u001b¨\u0006$"}, m150671d2 = {"Ltables/Book_statistics;", "", "", BaseEntity.f107935ID, "", DownloadModel.FILE_NAME, "time", "read_words", NotificationCompat.CATEGORY_PROGRESS, "grade", "clicks", "finished", "sent", "<init>", "(JLjava/lang/String;JJJJJJJ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "i", "()J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "c", "h", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "e", "g", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final /* data */ class Book_statistics {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final long _id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String file_name;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final long time;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final long read_words;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final long progress;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final long grade;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final long clicks;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private final long finished;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    private final long sent;

    public Book_statistics(long j3, String file_name, long j4, long j5, long j6, long j7, long j8, long j9, long j10) {
        Intrinsics.m151744j(file_name, "file_name");
        this._id = j3;
        this.file_name = file_name;
        this.time = j4;
        this.read_words = j5;
        this.progress = j6;
        this.grade = j7;
        this.clicks = j8;
        this.finished = j9;
        this.sent = j10;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getClicks() {
        return this.clicks;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getFile_name() {
        return this.file_name;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getFinished() {
        return this.finished;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getGrade() {
        return this.grade;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getProgress() {
        return this.progress;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Book_statistics)) {
            return false;
        }
        Book_statistics book_statistics = (Book_statistics) other;
        return this._id == book_statistics._id && Intrinsics.m151739e(this.file_name, book_statistics.file_name) && this.time == book_statistics.time && this.read_words == book_statistics.read_words && this.progress == book_statistics.progress && this.grade == book_statistics.grade && this.clicks == book_statistics.clicks && this.finished == book_statistics.finished && this.sent == book_statistics.sent;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getRead_words() {
        return this.read_words;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final long getSent() {
        return this.sent;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final long getTime() {
        return this.time;
    }

    public int hashCode() {
        return (((((((((((((((AbstractC3742q.m42684a(this._id) * 31) + this.file_name.hashCode()) * 31) + AbstractC3742q.m42684a(this.time)) * 31) + AbstractC3742q.m42684a(this.read_words)) * 31) + AbstractC3742q.m42684a(this.progress)) * 31) + AbstractC3742q.m42684a(this.grade)) * 31) + AbstractC3742q.m42684a(this.clicks)) * 31) + AbstractC3742q.m42684a(this.finished)) * 31) + AbstractC3742q.m42684a(this.sent);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final long get_id() {
        return this._id;
    }

    public String toString() {
        return "Book_statistics(_id=" + this._id + ", file_name=" + this.file_name + ", time=" + this.time + ", read_words=" + this.read_words + ", progress=" + this.progress + ", grade=" + this.grade + ", clicks=" + this.clicks + ", finished=" + this.finished + ", sent=" + this.sent + ")";
    }
}
