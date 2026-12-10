package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0015\n\u0002\u0010\u0015\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\bJ\u0017\u0010\u0014\u001a\u00020\u00042\b\b\u0002\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\n\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\bR$\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010R\u0016\u0010\u001e\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001dR\u0016\u0010\u0005\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001dR\u0016\u0010 \u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0019¨\u0006!"}, m150671d2 = {"Landroidx/compose/runtime/snapshots/SnapshotDoubleIndexHeap;", "", "<init>", "()V", "", "index", "", "h", "(I)V", "g", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "i", "(II)V", "atLeast", "c", "()I", "handle", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "default", "e", "(I)I", "value", "f", "<set-?>", "I", "getSize", "size", "", "[I", "values", "handles", "firstFreeHandle", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class SnapshotDoubleIndexHeap {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private int size;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int[] values = new int[16];

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int[] index = new int[16];

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int[] handles;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private int firstFreeHandle;

    public SnapshotDoubleIndexHeap() {
        int[] iArr = new int[16];
        int i3 = 0;
        while (i3 < 16) {
            int i4 = i3 + 1;
            iArr[i3] = i4;
            i3 = i4;
        }
        this.handles = iArr;
    }

    /* JADX INFO: renamed from: b */
    private final int m16683b() {
        int length = this.handles.length;
        if (this.firstFreeHandle >= length) {
            int i3 = length * 2;
            int[] iArr = new int[i3];
            int i4 = 0;
            while (i4 < i3) {
                int i5 = i4 + 1;
                iArr[i4] = i5;
                i4 = i5;
            }
            ArraysKt.m150881r(this.handles, iArr, 0, 0, 0, 14, null);
            this.handles = iArr;
        }
        int i6 = this.firstFreeHandle;
        this.firstFreeHandle = this.handles[i6];
        return i6;
    }

    /* JADX INFO: renamed from: c */
    private final void m16684c(int atLeast) {
        int[] iArr = this.values;
        int length = iArr.length;
        if (atLeast <= length) {
            return;
        }
        int i3 = length * 2;
        int[] iArr2 = new int[i3];
        int[] iArr3 = new int[i3];
        ArraysKt.m150881r(iArr, iArr2, 0, 0, 0, 14, null);
        ArraysKt.m150881r(this.index, iArr3, 0, 0, 0, 14, null);
        this.values = iArr2;
        this.index = iArr3;
    }

    /* JADX INFO: renamed from: d */
    private final void m16685d(int handle) {
        this.handles[handle] = this.firstFreeHandle;
        this.firstFreeHandle = handle;
    }

    /* JADX INFO: renamed from: g */
    private final void m16686g(int index) {
        int i3;
        int[] iArr = this.values;
        int i4 = this.size >> 1;
        while (index < i4) {
            int i5 = (index + 1) << 1;
            int i6 = i5 - 1;
            if (i5 >= this.size || (i3 = iArr[i5]) >= iArr[i6]) {
                if (iArr[i6] >= iArr[index]) {
                    return;
                }
                m16688i(i6, index);
                index = i6;
            } else {
                if (i3 >= iArr[index]) {
                    return;
                }
                m16688i(i5, index);
                index = i5;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    private final void m16687h(int index) {
        int[] iArr = this.values;
        int i3 = iArr[index];
        while (index > 0) {
            int i4 = ((index + 1) >> 1) - 1;
            if (iArr[i4] <= i3) {
                return;
            }
            m16688i(i4, index);
            index = i4;
        }
    }

    /* JADX INFO: renamed from: i */
    private final void m16688i(int a3, int b3) {
        int[] iArr = this.values;
        int[] iArr2 = this.index;
        int[] iArr3 = this.handles;
        int i3 = iArr[a3];
        iArr[a3] = iArr[b3];
        iArr[b3] = i3;
        int i4 = iArr2[a3];
        iArr2[a3] = iArr2[b3];
        iArr2[b3] = i4;
        iArr3[iArr2[a3]] = a3;
        iArr3[iArr2[b3]] = b3;
    }

    /* JADX INFO: renamed from: a */
    public final int m16689a(int value) {
        m16684c(this.size + 1);
        int i3 = this.size;
        this.size = i3 + 1;
        int iM16683b = m16683b();
        this.values[i3] = value;
        this.index[i3] = iM16683b;
        this.handles[iM16683b] = i3;
        m16687h(i3);
        return iM16683b;
    }

    /* JADX INFO: renamed from: e */
    public final int m16690e(int i3) {
        return this.size > 0 ? this.values[0] : i3;
    }

    /* JADX INFO: renamed from: f */
    public final void m16691f(int handle) {
        int i3 = this.handles[handle];
        m16688i(i3, this.size - 1);
        this.size--;
        m16687h(i3);
        m16686g(i3);
        m16685d(handle);
    }
}
