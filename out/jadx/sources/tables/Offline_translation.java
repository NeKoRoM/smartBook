package tables;

import com.json.C13371cr;
import com.kursx.smartbook.p211db.model.BaseEntity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0018\u0010\rR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001a\u0010\u001d¨\u0006\u001f"}, m150671d2 = {"Ltables/Offline_translation;", "", "", "word", "translator", "direction", C13371cr.f99728n, "", "count", BaseEntity.f107935ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "e", "J", "getCount", "()J", "f", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final /* data */ class Offline_translation {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String word;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String translator;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final String direction;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final String response;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final long count;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final long _id;

    public Offline_translation(String word, String translator, String direction, String response, long j3, long j4) {
        Intrinsics.m151744j(word, "word");
        Intrinsics.m151744j(translator, "translator");
        Intrinsics.m151744j(direction, "direction");
        Intrinsics.m151744j(response, "response");
        this.word = word;
        this.translator = translator;
        this.direction = direction;
        this.response = response;
        this.count = j3;
        this._id = j4;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDirection() {
        return this.direction;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getResponse() {
        return this.response;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getTranslator() {
        return this.translator;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getWord() {
        return this.word;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long get_id() {
        return this._id;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Offline_translation)) {
            return false;
        }
        Offline_translation offline_translation = (Offline_translation) other;
        return Intrinsics.m151739e(this.word, offline_translation.word) && Intrinsics.m151739e(this.translator, offline_translation.translator) && Intrinsics.m151739e(this.direction, offline_translation.direction) && Intrinsics.m151739e(this.response, offline_translation.response) && this.count == offline_translation.count && this._id == offline_translation._id;
    }

    public int hashCode() {
        return (((((((((this.word.hashCode() * 31) + this.translator.hashCode()) * 31) + this.direction.hashCode()) * 31) + this.response.hashCode()) * 31) + AbstractC3742q.m42684a(this.count)) * 31) + AbstractC3742q.m42684a(this._id);
    }

    public String toString() {
        return "Offline_translation(word=" + this.word + ", translator=" + this.translator + ", direction=" + this.direction + ", response=" + this.response + ", count=" + this.count + ", _id=" + this._id + ")";
    }
}
