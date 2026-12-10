package tables;

import com.kursx.smartbook.p211db.model.BaseEntity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u0004R\u0017\u0010\u0018\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001b\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R\u0017\u0010\u001e\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001d\u0010\u0017R\u0017\u0010!\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0015\u001a\u0004\b \u0010\u0017R\u0017\u0010$\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\r\u001a\u0004\b#\u0010\u0004¨\u0006%"}, m150671d2 = {"Ltables/Reading_time;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getBook", "book", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getTranslation", "translation", "", "c", "J", "getSeconds", "()J", "seconds", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getClicks", "clicks", "e", "getSent", "sent", "f", "get_id", BaseEntity.f107935ID, "g", "getDate", "date", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final /* data */ class Reading_time {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String book;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String translation;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final long seconds;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final long clicks;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final long sent;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final long _id;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final String date;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Reading_time)) {
            return false;
        }
        Reading_time reading_time = (Reading_time) other;
        return Intrinsics.m151739e(this.book, reading_time.book) && Intrinsics.m151739e(this.translation, reading_time.translation) && this.seconds == reading_time.seconds && this.clicks == reading_time.clicks && this.sent == reading_time.sent && this._id == reading_time._id && Intrinsics.m151739e(this.date, reading_time.date);
    }

    public int hashCode() {
        return (((((((((((this.book.hashCode() * 31) + this.translation.hashCode()) * 31) + AbstractC3742q.m42684a(this.seconds)) * 31) + AbstractC3742q.m42684a(this.clicks)) * 31) + AbstractC3742q.m42684a(this.sent)) * 31) + AbstractC3742q.m42684a(this._id)) * 31) + this.date.hashCode();
    }

    public String toString() {
        return "Reading_time(book=" + this.book + ", translation=" + this.translation + ", seconds=" + this.seconds + ", clicks=" + this.clicks + ", sent=" + this.sent + ", _id=" + this._id + ", date=" + this.date + ")";
    }
}
