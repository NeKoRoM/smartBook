package tables;

import com.kursx.smartbook.p211db.model.BaseEntity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u0004R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004R\u0017\u0010\u001b\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m150671d2 = {"Ltables/Not_translatable;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getText", "text", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getTranslator", "translator", "c", "getDirection", "direction", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "J", "get_id", "()J", BaseEntity.f107935ID, "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final /* data */ class Not_translatable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String text;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String translator;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final String direction;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final long _id;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Not_translatable)) {
            return false;
        }
        Not_translatable not_translatable = (Not_translatable) other;
        return Intrinsics.m151739e(this.text, not_translatable.text) && Intrinsics.m151739e(this.translator, not_translatable.translator) && Intrinsics.m151739e(this.direction, not_translatable.direction) && this._id == not_translatable._id;
    }

    public int hashCode() {
        return (((((this.text.hashCode() * 31) + this.translator.hashCode()) * 31) + this.direction.hashCode()) * 31) + AbstractC3742q.m42684a(this._id);
    }

    public String toString() {
        return "Not_translatable(text=" + this.text + ", translator=" + this.translator + ", direction=" + this.direction + ", _id=" + this._id + ")";
    }
}
