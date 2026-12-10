package tables;

import com.kursx.smartbook.p211db.model.BaseEntity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0019\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b\u0018\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001e\u0010\u001dR\u0017\u0010\t\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0017\u001a\u0004\b\u001a\u0010\u000e¨\u0006 "}, m150671d2 = {"Ltables/Reading_time_v2;", "", "", "book", "translation", "", "seconds", "clicks", "sent", BaseEntity.f107935ID, "day", "<init>", "(Ljava/lang/String;Ljava/lang/String;JJJJLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "f", "c", "J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()J", "e", "g", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final /* data */ class Reading_time_v2 {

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
    private final String day;

    public Reading_time_v2(String book, String translation, long j3, long j4, long j5, long j6, String day) {
        Intrinsics.m151744j(book, "book");
        Intrinsics.m151744j(translation, "translation");
        Intrinsics.m151744j(day, "day");
        this.book = book;
        this.translation = translation;
        this.seconds = j3;
        this.clicks = j4;
        this.sent = j5;
        this._id = j6;
        this.day = day;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBook() {
        return this.book;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getClicks() {
        return this.clicks;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getDay() {
        return this.day;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getSeconds() {
        return this.seconds;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getSent() {
        return this.sent;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Reading_time_v2)) {
            return false;
        }
        Reading_time_v2 reading_time_v2 = (Reading_time_v2) other;
        return Intrinsics.m151739e(this.book, reading_time_v2.book) && Intrinsics.m151739e(this.translation, reading_time_v2.translation) && this.seconds == reading_time_v2.seconds && this.clicks == reading_time_v2.clicks && this.sent == reading_time_v2.sent && this._id == reading_time_v2._id && Intrinsics.m151739e(this.day, reading_time_v2.day);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getTranslation() {
        return this.translation;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final long get_id() {
        return this._id;
    }

    public int hashCode() {
        return (((((((((((this.book.hashCode() * 31) + this.translation.hashCode()) * 31) + AbstractC3742q.m42684a(this.seconds)) * 31) + AbstractC3742q.m42684a(this.clicks)) * 31) + AbstractC3742q.m42684a(this.sent)) * 31) + AbstractC3742q.m42684a(this._id)) * 31) + this.day.hashCode();
    }

    public String toString() {
        return "Reading_time_v2(book=" + this.book + ", translation=" + this.translation + ", seconds=" + this.seconds + ", clicks=" + this.clicks + ", sent=" + this.sent + ", _id=" + this._id + ", day=" + this.day + ")";
    }
}
