package androidx.compose.runtime;

import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0016\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0086\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u000e\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\rR\u0016\u0010\u0010\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012R\u0011\u0010\u0015\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0014¨\u0006\u0016"}, m150671d2 = {"Landroidx/compose/runtime/BitVector;", "", "", "index", "", "a", "(I)Z", "c", "(I)I", "", "toString", "()Ljava/lang/String;", "", "J", "first", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "second", "", "[J", "others", "()I", "size", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class BitVector {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private long first;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private long second;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private long[] others;

    /* JADX INFO: renamed from: a */
    public final boolean m14871a(int index) {
        int i3;
        if (index < 0 || index >= m14872b()) {
            throw new IllegalStateException(("Index " + index + " out of bound").toString());
        }
        if (index < 64) {
            return ((1 << index) & this.first) != 0;
        }
        if (index < 128) {
            return ((1 << (index - 64)) & this.second) != 0;
        }
        long[] jArr = this.others;
        if (jArr != null && (i3 = (index / 64) - 2) < jArr.length) {
            return ((1 << (index % 64)) & jArr[i3]) != 0;
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final int m14872b() {
        long[] jArr = this.others;
        if (jArr != null) {
            return (jArr.length + 2) * 64;
        }
        return 128;
    }

    /* JADX INFO: renamed from: c */
    public final int m14873c(int index) {
        int iM14872b = m14872b();
        while (index < iM14872b) {
            if (!m14871a(index)) {
                return index;
            }
            index++;
        }
        return Integer.MAX_VALUE;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("BitVector [");
        int iM14872b = m14872b();
        boolean z2 = true;
        for (int i3 = 0; i3 < iM14872b; i3++) {
            if (m14871a(i3)) {
                if (!z2) {
                    sb.append(", ");
                }
                sb.append(i3);
                z2 = false;
            }
        }
        sb.append(']');
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
