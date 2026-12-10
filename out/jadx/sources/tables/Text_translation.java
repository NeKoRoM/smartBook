package tables;

import com.kursx.smartbook.p211db.model.BaseEntity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0018\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001a\u0010\rR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u0019\u0010\u001cR\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001d\u0010\u001c¨\u0006\u001e"}, m150671d2 = {"Ltables/Text_translation;", "", "", "hash", "translator", "direction", "translation", "", "temporary", BaseEntity.f107935ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "e", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "J", "()J", "f", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final /* data */ class Text_translation {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String hash;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String translator;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final String direction;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final String translation;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final long temporary;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final long _id;

    public Text_translation(String hash, String translator, String direction, String translation, long j3, long j4) {
        Intrinsics.m151744j(hash, "hash");
        Intrinsics.m151744j(translator, "translator");
        Intrinsics.m151744j(direction, "direction");
        Intrinsics.m151744j(translation, "translation");
        this.hash = hash;
        this.translator = translator;
        this.direction = direction;
        this.translation = translation;
        this.temporary = j3;
        this._id = j4;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDirection() {
        return this.direction;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getHash() {
        return this.hash;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getTemporary() {
        return this.temporary;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getTranslation() {
        return this.translation;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getTranslator() {
        return this.translator;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Text_translation)) {
            return false;
        }
        Text_translation text_translation = (Text_translation) other;
        return Intrinsics.m151739e(this.hash, text_translation.hash) && Intrinsics.m151739e(this.translator, text_translation.translator) && Intrinsics.m151739e(this.direction, text_translation.direction) && Intrinsics.m151739e(this.translation, text_translation.translation) && this.temporary == text_translation.temporary && this._id == text_translation._id;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long get_id() {
        return this._id;
    }

    public int hashCode() {
        return (((((((((this.hash.hashCode() * 31) + this.translator.hashCode()) * 31) + this.direction.hashCode()) * 31) + this.translation.hashCode()) * 31) + AbstractC3742q.m42684a(this.temporary)) * 31) + AbstractC3742q.m42684a(this._id);
    }

    public String toString() {
        return "Text_translation(hash=" + this.hash + ", translator=" + this.translator + ", direction=" + this.direction + ", translation=" + this.translation + ", temporary=" + this.temporary + ", _id=" + this._id + ")";
    }
}
