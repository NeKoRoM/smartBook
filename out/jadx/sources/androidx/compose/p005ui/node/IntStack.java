package androidx.compose.p005ui.node;

import androidx.compose.p005ui.internal.InlineClassHelperKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0015\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\f\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0014J\u0018\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0002H\u0086\u0002¢\u0006\u0004\b\u0012\u0010\u0016J-\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010 \u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u0002¢\u0006\u0004\b \u0010\u000bJ\r\u0010!\u001a\u00020\u0002¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0013¢\u0006\u0004\b#\u0010$J\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010%R\u0016\u0010(\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010'R\u0016\u0010*\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010)R\u0011\u0010\u001f\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b+\u0010\"¨\u0006,"}, m150671d2 = {"Landroidx/compose/ui/node/IntStack;", "", "", "initialCapacity", "<init>", "(I)V", "start", TtmlNode.END, "elSize", "", "i", "(III)V", "e", "(III)I", "j", CampaignEx.JSON_KEY_AD_K, "(II)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "(II)Z", "index", "(I)I", "oldStart", "oldEnd", "newStart", "newEnd", "h", "(IIII)V", "x", "y", "size", "g", "f", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Z", "()V", "", "[I", "stack", "I", "lastIndex", "c", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class IntStack {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private int[] stack;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int lastIndex;

    public IntStack(int i3) {
        this.stack = new int[i3];
    }

    /* JADX INFO: renamed from: a */
    private final boolean m20072a(int a3, int b3) {
        int[] iArr = this.stack;
        int i3 = iArr[a3];
        int i4 = iArr[b3];
        if (i3 >= i4) {
            return i3 == i4 && iArr[a3 + 1] <= iArr[b3 + 1];
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    private final int m20073e(int start, int end, int elSize) {
        int i3 = start - elSize;
        while (start < end) {
            if (m20072a(start, end)) {
                i3 += elSize;
                m20075k(i3, start);
            }
            start += elSize;
        }
        int i4 = i3 + elSize;
        m20075k(i4, end);
        return i4;
    }

    /* JADX INFO: renamed from: i */
    private final void m20074i(int start, int end, int elSize) {
        if (start < end) {
            int iM20073e = m20073e(start, end, elSize);
            m20074i(start, iM20073e - elSize, elSize);
            m20074i(iM20073e + elSize, end, elSize);
        }
    }

    /* JADX INFO: renamed from: k */
    private final void m20075k(int i3, int j3) {
        int[] iArr = this.stack;
        MyersDiffKt.m20490i(iArr, i3, j3);
        MyersDiffKt.m20490i(iArr, i3 + 1, j3 + 1);
        MyersDiffKt.m20490i(iArr, i3 + 2, j3 + 2);
    }

    /* JADX INFO: renamed from: b */
    public final int m20076b(int index) {
        return this.stack[index];
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getLastIndex() {
        return this.lastIndex;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m20078d() {
        return this.lastIndex != 0;
    }

    /* JADX INFO: renamed from: f */
    public final int m20079f() {
        int[] iArr = this.stack;
        int i3 = this.lastIndex - 1;
        this.lastIndex = i3;
        return iArr[i3];
    }

    /* JADX INFO: renamed from: g */
    public final void m20080g(int x2, int y2, int size) {
        int i3 = this.lastIndex;
        int i4 = i3 + 3;
        int[] iArr = this.stack;
        if (i4 >= iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            Intrinsics.m151743i(iArrCopyOf, "copyOf(this, newSize)");
            this.stack = iArrCopyOf;
        }
        int[] iArr2 = this.stack;
        iArr2[i3] = x2 + size;
        iArr2[i3 + 1] = y2 + size;
        iArr2[i3 + 2] = size;
        this.lastIndex = i4;
    }

    /* JADX INFO: renamed from: h */
    public final void m20081h(int oldStart, int oldEnd, int newStart, int newEnd) {
        int i3 = this.lastIndex;
        int i4 = i3 + 4;
        int[] iArr = this.stack;
        if (i4 >= iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            Intrinsics.m151743i(iArrCopyOf, "copyOf(this, newSize)");
            this.stack = iArrCopyOf;
        }
        int[] iArr2 = this.stack;
        iArr2[i3] = oldStart;
        iArr2[i3 + 1] = oldEnd;
        iArr2[i3 + 2] = newStart;
        iArr2[i3 + 3] = newEnd;
        this.lastIndex = i4;
    }

    /* JADX INFO: renamed from: j */
    public final void m20082j() {
        int i3 = this.lastIndex;
        if (!(i3 % 3 == 0)) {
            InlineClassHelperKt.m19569b("Array size not a multiple of 3");
        }
        if (i3 > 3) {
            m20074i(0, i3 - 3, 3);
        }
    }
}
