package androidx.compose.foundation.text.input.internal;

import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u0000 $2\u00020\u0001:\u0001%B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J9\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0005H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0002\u001a\u00020\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010!\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001eR\u0014\u0010#\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\"¨\u0006&"}, m150671d2 = {"Landroidx/compose/foundation/text/input/internal/PartialGapBuffer;", "", "text", "<init>", "(Ljava/lang/CharSequence;)V", "", "start", TtmlNode.END, "textStart", "textEnd", "", "c", "(IILjava/lang/CharSequence;II)V", "index", "", "a", "(I)C", "startIndex", "endIndex", "subSequence", "(II)Ljava/lang/CharSequence;", "", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/CharSequence;", "Landroidx/compose/foundation/text/input/internal/GapBuffer;", "Landroidx/compose/foundation/text/input/internal/GapBuffer;", "buffer", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "I", "bufStart", "f", "bufEnd", "()I", "length", "g", "Companion", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class PartialGapBuffer implements CharSequence {

    /* JADX INFO: renamed from: h */
    public static final int f10798h = 8;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private CharSequence text;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private GapBuffer buffer;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int bufStart = -1;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int bufEnd = -1;

    public PartialGapBuffer(CharSequence charSequence) {
        this.text = charSequence;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m7836d(PartialGapBuffer partialGapBuffer, int i3, int i4, CharSequence charSequence, int i5, int i6, int i7, Object obj) {
        int i8 = (i7 & 8) != 0 ? 0 : i5;
        if ((i7 & 16) != 0) {
            i6 = charSequence.length();
        }
        partialGapBuffer.m7839c(i3, i4, charSequence, i8, i6);
    }

    /* JADX INFO: renamed from: a */
    public char m7837a(int index) {
        GapBuffer gapBuffer = this.buffer;
        if (gapBuffer != null && index >= this.bufStart) {
            int iM7684e = gapBuffer.m7684e();
            int i3 = this.bufStart;
            return index < iM7684e + i3 ? gapBuffer.m7683d(index - i3) : this.text.charAt(index - ((iM7684e - this.bufEnd) + i3));
        }
        return this.text.charAt(index);
    }

    /* JADX INFO: renamed from: b */
    public int m7838b() {
        GapBuffer gapBuffer = this.buffer;
        return gapBuffer == null ? this.text.length() : (this.text.length() - (this.bufEnd - this.bufStart)) + gapBuffer.m7684e();
    }

    /* JADX INFO: renamed from: c */
    public final void m7839c(int start, int end, CharSequence text, int textStart, int textEnd) {
        if (start > end) {
            throw new IllegalArgumentException(("start=" + start + " > end=" + end).toString());
        }
        if (textStart > textEnd) {
            throw new IllegalArgumentException(("textStart=" + textStart + " > textEnd=" + textEnd).toString());
        }
        if (start < 0) {
            throw new IllegalArgumentException(("start must be non-negative, but was " + start).toString());
        }
        if (textStart < 0) {
            throw new IllegalArgumentException(("textStart must be non-negative, but was " + textStart).toString());
        }
        GapBuffer gapBuffer = this.buffer;
        int i3 = textEnd - textStart;
        if (gapBuffer != null) {
            int i4 = this.bufStart;
            int i5 = start - i4;
            int i6 = end - i4;
            if (i5 >= 0 && i6 <= gapBuffer.m7684e()) {
                gapBuffer.m7685g(i5, i6, text, textStart, textEnd);
                return;
            }
            this.text = toString();
            this.buffer = null;
            this.bufStart = -1;
            this.bufEnd = -1;
            m7839c(start, end, text, textStart, textEnd);
            return;
        }
        int iMax = Math.max(255, i3 + 128);
        char[] cArr = new char[iMax];
        int iMin = Math.min(start, 64);
        int iMin2 = Math.min(this.text.length() - end, 64);
        int i7 = start - iMin;
        ToCharArray_androidKt.m8044a(this.text, cArr, 0, i7, start);
        int i8 = iMax - iMin2;
        int i9 = iMin2 + end;
        ToCharArray_androidKt.m8044a(this.text, cArr, i8, end, i9);
        ToCharArray_androidKt.m8044a(text, cArr, iMin, textStart, textEnd);
        this.buffer = new GapBuffer(cArr, iMin + i3, i8);
        this.bufStart = i7;
        this.bufEnd = i9;
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ char charAt(int i3) {
        return m7837a(i3);
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
        return m7838b();
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int startIndex, int endIndex) {
        return toString().subSequence(startIndex, endIndex);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        GapBuffer gapBuffer = this.buffer;
        if (gapBuffer == null) {
            return this.text.toString();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.text, 0, this.bufStart);
        gapBuffer.m7682a(sb);
        CharSequence charSequence = this.text;
        sb.append(charSequence, this.bufEnd, charSequence.length());
        return sb.toString();
    }
}
