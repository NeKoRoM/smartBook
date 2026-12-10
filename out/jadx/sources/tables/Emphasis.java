package tables;

import com.json.C13371cr;
import com.kursx.smartbook.p211db.model.BaseEntity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m150671d2 = {"Ltables/Emphasis;", "", "", "hash", C13371cr.f99728n, "", BaseEntity.f107935ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;J)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "J", "()J", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final /* data */ class Emphasis {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String hash;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String response;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final long _id;

    public Emphasis(String hash, String response, long j3) {
        Intrinsics.m151744j(hash, "hash");
        Intrinsics.m151744j(response, "response");
        this.hash = hash;
        this.response = response;
        this._id = j3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getHash() {
        return this.hash;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getResponse() {
        return this.response;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long get_id() {
        return this._id;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Emphasis)) {
            return false;
        }
        Emphasis emphasis = (Emphasis) other;
        return Intrinsics.m151739e(this.hash, emphasis.hash) && Intrinsics.m151739e(this.response, emphasis.response) && this._id == emphasis._id;
    }

    public int hashCode() {
        return (((this.hash.hashCode() * 31) + this.response.hashCode()) * 31) + AbstractC3742q.m42684a(this._id);
    }

    public String toString() {
        return "Emphasis(hash=" + this.hash + ", response=" + this.response + ", _id=" + this._id + ")";
    }
}
