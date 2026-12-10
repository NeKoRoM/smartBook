package androidx.compose.runtime;

import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0012\b\u0000\u0018\u00002\u00020\u0001B3\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u0011\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u0013\u0010\f¨\u0006\u0014"}, m150671d2 = {"Landroidx/compose/runtime/KeyInfo;", "", "", C14170v8.h.f104159W, "objectKey", "location", "nodes", "index", "<init>", "(ILjava/lang/Object;III)V", "a", "I", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/Object;", "c", "e", "getIndex", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class KeyInfo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int key;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Object objectKey;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int location;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int nodes;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final int index;

    public KeyInfo(int i3, Object obj, int i4, int i5, int i6) {
        this.key = i3;
        this.objectKey = obj;
        this.location = i4;
        this.nodes = i5;
        this.index = i6;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getNodes() {
        return this.nodes;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Object getObjectKey() {
        return this.objectKey;
    }
}
