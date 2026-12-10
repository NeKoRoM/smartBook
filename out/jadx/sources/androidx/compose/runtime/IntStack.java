package androidx.compose.runtime;

import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\nJ\r\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\nJ\u0015\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\rJ\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0003J\u0015\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\rR\u0016\u0010\u0019\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001d\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\n¨\u0006\u001e"}, m150671d2 = {"Landroidx/compose/runtime/IntStack;", "", "<init>", "()V", "", "value", "", "j", "(I)V", "i", "()I", "default", "h", "(I)I", "e", "g", "index", "f", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Z", "a", "c", "", "[I", "slots", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "tos", "size", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class IntStack {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private int[] slots = new int[10];

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int tos;

    /* JADX INFO: renamed from: a */
    public final void m15256a() {
        this.tos = 0;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getTos() {
        return this.tos;
    }

    /* JADX INFO: renamed from: c */
    public final int m15258c(int value) {
        int i3 = this.tos;
        for (int i4 = 0; i4 < i3; i4++) {
            if (this.slots[i4] == value) {
                return i4;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m15259d() {
        return this.tos == 0;
    }

    /* JADX INFO: renamed from: e */
    public final int m15260e() {
        return this.slots[this.tos - 1];
    }

    /* JADX INFO: renamed from: f */
    public final int m15261f(int index) {
        return this.slots[index];
    }

    /* JADX INFO: renamed from: g */
    public final int m15262g() {
        return this.slots[this.tos - 2];
    }

    /* JADX INFO: renamed from: h */
    public final int m15263h(int i3) {
        return this.tos > 0 ? m15260e() : i3;
    }

    /* JADX INFO: renamed from: i */
    public final int m15264i() {
        int[] iArr = this.slots;
        int i3 = this.tos - 1;
        this.tos = i3;
        return iArr[i3];
    }

    /* JADX INFO: renamed from: j */
    public final void m15265j(int value) {
        int i3 = this.tos;
        int[] iArr = this.slots;
        if (i3 >= iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            Intrinsics.m151743i(iArrCopyOf, "copyOf(this, newSize)");
            this.slots = iArrCopyOf;
        }
        int[] iArr2 = this.slots;
        int i4 = this.tos;
        this.tos = i4 + 1;
        iArr2[i4] = value;
    }
}
