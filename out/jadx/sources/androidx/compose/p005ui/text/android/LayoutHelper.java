package androidx.compose.p005ui.text.android;

import android.text.Layout;
import android.text.TextUtils;
import androidx.compose.animation.AbstractC0536a;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import okio.Segment;

/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0018\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001:\u0001:B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00062\b\b\u0001\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\b2\b\b\u0001\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b \u0010\u0019J\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010\u001f\u001a\u00020\u0006H\u0000¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020%¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00060+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010,R\u001c\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010,R\u0014\u00102\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u00101R\u0018\u00105\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u00104R\u0017\u00109\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u00106\u001a\u0004\b7\u00108¨\u0006;"}, m150671d2 = {"Landroidx/compose/ui/text/android/LayoutHelper;", "", "Landroid/text/Layout;", TtmlNode.TAG_LAYOUT, "<init>", "(Landroid/text/Layout;)V", "", "offset", "", "primary", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(IZ)F", "lineEnd", "lineStart", CampaignEx.JSON_KEY_AD_K, "(II)I", "paragraphIndex", "Ljava/text/Bidi;", "a", "(I)Ljava/text/Bidi;", "upstream", "f", "(IZ)I", "h", "(I)I", "j", "(I)Z", "usePrimaryDirection", "c", "(IZZ)F", "lineIndex", "e", "", "Landroidx/compose/ui/text/android/LayoutHelper$BidiRun;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)[Landroidx/compose/ui/text/android/LayoutHelper$BidiRun;", "", "i", "(C)Z", "Landroid/text/Layout;", "getLayout", "()Landroid/text/Layout;", "", "Ljava/util/List;", "paragraphEnds", "", "paragraphBidi", "", "[Z", "bidiProcessedParagraphs", "", "[C", "tmpBuffer", "I", "getParagraphCount", "()I", "paragraphCount", "BidiRun", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LayoutHelper {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Layout layout;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final List paragraphEnds;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final List paragraphBidi;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final boolean[] bidiProcessedParagraphs;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private char[] tmpBuffer;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final int paragraphCount;

    /* JADX INFO: loaded from: classes9.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m150671d2 = {"Landroidx/compose/ui/text/android/LayoutHelper$BidiRun;", "", "", "start", TtmlNode.END, "", "isRtl", "<init>", "(IIZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "Z", "()Z", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final /* data */ class BidiRun {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final int start;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final int end;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final boolean isRtl;

        public BidiRun(int i3, int i4, boolean z2) {
            this.start = i3;
            this.end = i4;
            this.isRtl = z2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getEnd() {
            return this.end;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getStart() {
            return this.start;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getIsRtl() {
            return this.isRtl;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BidiRun)) {
                return false;
            }
            BidiRun bidiRun = (BidiRun) other;
            return this.start == bidiRun.start && this.end == bidiRun.end && this.isRtl == bidiRun.isRtl;
        }

        public int hashCode() {
            return (((this.start * 31) + this.end) * 31) + AbstractC0536a.m3176a(this.isRtl);
        }

        public String toString() {
            return "BidiRun(start=" + this.start + ", end=" + this.end + ", isRtl=" + this.isRtl + ')';
        }
    }

    public LayoutHelper(Layout layout) {
        this.layout = layout;
        ArrayList arrayList = new ArrayList();
        int length = 0;
        do {
            int iJ0 = StringsKt.m158033j0(this.layout.getText(), '\n', length, false, 4, null);
            length = iJ0 < 0 ? this.layout.getText().length() : iJ0 + 1;
            arrayList.add(Integer.valueOf(length));
        } while (length < this.layout.getText().length());
        this.paragraphEnds = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            arrayList2.add(null);
        }
        this.paragraphBidi = arrayList2;
        this.bidiProcessedParagraphs = new boolean[this.paragraphEnds.size()];
        this.paragraphCount = this.paragraphEnds.size();
    }

    /* JADX INFO: renamed from: b */
    private final float m22497b(int offset, boolean primary) {
        int iH = RangesKt.m151907h(offset, this.layout.getLineEnd(this.layout.getLineForOffset(offset)));
        return primary ? this.layout.getPrimaryHorizontal(iH) : this.layout.getSecondaryHorizontal(iH);
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ int m22498g(LayoutHelper layoutHelper, int i3, boolean z2, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            z2 = false;
        }
        return layoutHelper.m22504f(i3, z2);
    }

    /* JADX INFO: renamed from: k */
    private final int m22499k(int lineEnd, int lineStart) {
        while (lineEnd > lineStart && m22506i(this.layout.getText().charAt(lineEnd - 1))) {
            lineEnd--;
        }
        return lineEnd;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0062  */
    /* JADX INFO: renamed from: a */
    public final Bidi m22500a(int paragraphIndex) {
        Bidi bidi;
        if (this.bidiProcessedParagraphs[paragraphIndex]) {
            return (Bidi) this.paragraphBidi.get(paragraphIndex);
        }
        int iIntValue = paragraphIndex == 0 ? 0 : ((Number) this.paragraphEnds.get(paragraphIndex - 1)).intValue();
        int iIntValue2 = ((Number) this.paragraphEnds.get(paragraphIndex)).intValue();
        int i3 = iIntValue2 - iIntValue;
        char[] cArr = this.tmpBuffer;
        if (cArr == null || cArr.length < i3) {
            cArr = new char[i3];
        }
        char[] cArr2 = cArr;
        TextUtils.getChars(this.layout.getText(), iIntValue, iIntValue2, cArr2, 0);
        if (Bidi.requiresBidi(cArr2, 0, i3)) {
            bidi = new Bidi(cArr2, 0, null, 0, i3, m22507j(paragraphIndex) ? 1 : 0);
            if (bidi.getRunCount() == 1) {
                bidi = null;
            }
        } else {
            bidi = null;
        }
        this.paragraphBidi.set(paragraphIndex, bidi);
        this.bidiProcessedParagraphs[paragraphIndex] = true;
        if (bidi != null) {
            char[] cArr3 = this.tmpBuffer;
            cArr2 = cArr2 == cArr3 ? null : cArr3;
        }
        this.tmpBuffer = cArr2;
        return bidi;
    }

    /* JADX INFO: renamed from: c */
    public final float m22501c(int offset, boolean usePrimaryDirection, boolean upstream) {
        int iM22499k = offset;
        if (!upstream) {
            return m22497b(offset, usePrimaryDirection);
        }
        int iM22496a = LayoutCompat_androidKt.m22496a(this.layout, iM22499k, upstream);
        int lineStart = this.layout.getLineStart(iM22496a);
        int lineEnd = this.layout.getLineEnd(iM22496a);
        if (iM22499k != lineStart && iM22499k != lineEnd) {
            return m22497b(offset, usePrimaryDirection);
        }
        if (iM22499k == 0 || iM22499k == this.layout.getText().length()) {
            return m22497b(offset, usePrimaryDirection);
        }
        int iM22504f = m22504f(iM22499k, upstream);
        boolean zM22507j = m22507j(iM22504f);
        int iM22499k2 = m22499k(lineEnd, lineStart);
        int iM22505h = m22505h(iM22504f);
        int i3 = lineStart - iM22505h;
        int i4 = iM22499k2 - iM22505h;
        Bidi bidiM22500a = m22500a(iM22504f);
        Bidi bidiCreateLineBidi = bidiM22500a != null ? bidiM22500a.createLineBidi(i3, i4) : null;
        boolean z2 = false;
        if (bidiCreateLineBidi == null || bidiCreateLineBidi.getRunCount() == 1) {
            boolean zIsRtlCharAt = this.layout.isRtlCharAt(lineStart);
            if (usePrimaryDirection || zM22507j == zIsRtlCharAt) {
                zM22507j = !zM22507j;
            }
            if (iM22499k == lineStart) {
                z2 = zM22507j;
            } else if (!zM22507j) {
                z2 = true;
            }
            Layout layout = this.layout;
            return z2 ? layout.getLineLeft(iM22496a) : layout.getLineRight(iM22496a);
        }
        int runCount = bidiCreateLineBidi.getRunCount();
        BidiRun[] bidiRunArr = new BidiRun[runCount];
        for (int i5 = 0; i5 < runCount; i5++) {
            bidiRunArr[i5] = new BidiRun(bidiCreateLineBidi.getRunStart(i5) + lineStart, bidiCreateLineBidi.getRunLimit(i5) + lineStart, bidiCreateLineBidi.getRunLevel(i5) % 2 == 1);
        }
        int runCount2 = bidiCreateLineBidi.getRunCount();
        byte[] bArr = new byte[runCount2];
        for (int i6 = 0; i6 < runCount2; i6++) {
            bArr[i6] = (byte) bidiCreateLineBidi.getRunLevel(i6);
        }
        Bidi.reorderVisually(bArr, 0, bidiRunArr, 0, runCount);
        int i7 = -1;
        if (iM22499k == lineStart) {
            for (int i8 = 0; i8 < runCount; i8++) {
                if (bidiRunArr[i8].getStart() == iM22499k) {
                    i7 = i8;
                    break;
                }
            }
            BidiRun bidiRun = bidiRunArr[i7];
            if (usePrimaryDirection || zM22507j == bidiRun.getIsRtl()) {
                zM22507j = !zM22507j;
            }
            if (i7 == 0 && zM22507j) {
                return this.layout.getLineLeft(iM22496a);
            }
            if (i7 != ArraysKt.m151008w0(bidiRunArr) || zM22507j) {
                return zM22507j ? this.layout.getPrimaryHorizontal(bidiRunArr[i7 - 1].getStart()) : this.layout.getPrimaryHorizontal(bidiRunArr[i7 + 1].getStart());
            }
            return this.layout.getLineRight(iM22496a);
        }
        if (iM22499k > iM22499k2) {
            iM22499k = m22499k(iM22499k, lineStart);
        }
        for (int i9 = 0; i9 < runCount; i9++) {
            if (bidiRunArr[i9].getEnd() == iM22499k) {
                i7 = i9;
                break;
            }
        }
        BidiRun bidiRun2 = bidiRunArr[i7];
        if (!usePrimaryDirection && zM22507j != bidiRun2.getIsRtl()) {
            zM22507j = !zM22507j;
        }
        if (i7 == 0 && zM22507j) {
            return this.layout.getLineLeft(iM22496a);
        }
        if (i7 != ArraysKt.m151008w0(bidiRunArr) || zM22507j) {
            return zM22507j ? this.layout.getPrimaryHorizontal(bidiRunArr[i7 - 1].getEnd()) : this.layout.getPrimaryHorizontal(bidiRunArr[i7 + 1].getEnd());
        }
        return this.layout.getLineRight(iM22496a);
    }

    /* JADX INFO: renamed from: d */
    public final BidiRun[] m22502d(int lineIndex) {
        Bidi bidiCreateLineBidi;
        int lineStart = this.layout.getLineStart(lineIndex);
        int lineEnd = this.layout.getLineEnd(lineIndex);
        int iM22498g = m22498g(this, lineStart, false, 2, null);
        int iM22505h = m22505h(iM22498g);
        int i3 = lineStart - iM22505h;
        int i4 = lineEnd - iM22505h;
        Bidi bidiM22500a = m22500a(iM22498g);
        if (bidiM22500a == null || (bidiCreateLineBidi = bidiM22500a.createLineBidi(i3, i4)) == null) {
            return new BidiRun[]{new BidiRun(lineStart, lineEnd, this.layout.isRtlCharAt(lineStart))};
        }
        int runCount = bidiCreateLineBidi.getRunCount();
        BidiRun[] bidiRunArr = new BidiRun[runCount];
        for (int i5 = 0; i5 < runCount; i5++) {
            bidiRunArr[i5] = new BidiRun(bidiCreateLineBidi.getRunStart(i5) + lineStart, bidiCreateLineBidi.getRunLimit(i5) + lineStart, bidiCreateLineBidi.getRunLevel(i5) % 2 == 1);
        }
        return bidiRunArr;
    }

    /* JADX INFO: renamed from: e */
    public final int m22503e(int lineIndex) {
        return m22499k(this.layout.getLineEnd(lineIndex), this.layout.getLineStart(lineIndex));
    }

    /* JADX INFO: renamed from: f */
    public final int m22504f(int offset, boolean upstream) {
        int iM = CollectionsKt.m151041m(this.paragraphEnds, Integer.valueOf(offset), 0, 0, 6, null);
        int i3 = iM < 0 ? -(iM + 1) : iM + 1;
        if (upstream && i3 > 0) {
            int i4 = i3 - 1;
            if (offset == ((Number) this.paragraphEnds.get(i4)).intValue()) {
                return i4;
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: h */
    public final int m22505h(int paragraphIndex) {
        if (paragraphIndex == 0) {
            return 0;
        }
        return ((Number) this.paragraphEnds.get(paragraphIndex - 1)).intValue();
    }

    /* JADX INFO: renamed from: i */
    public final boolean m22506i(char c3) {
        return c3 == ' ' || c3 == '\n' || c3 == 5760 || (Intrinsics.m151746l(c3, Segment.SIZE) >= 0 && Intrinsics.m151746l(c3, 8202) <= 0 && c3 != 8199) || c3 == 8287 || c3 == 12288;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m22507j(int paragraphIndex) {
        return this.layout.getParagraphDirection(this.layout.getLineForOffset(m22505h(paragraphIndex))) == -1;
    }
}
