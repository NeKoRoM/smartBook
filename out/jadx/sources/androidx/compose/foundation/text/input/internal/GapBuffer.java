package androidx.compose.foundation.text.input.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0015\u0010\u0016J9\u0010\u001b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00042\b\b\u0002\u0010\u001a\u001a\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010 \u001a\u00020\f2\n\u0010\u001f\u001a\u00060\u001dj\u0002`\u001e¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010\nJ\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%R\u0016\u0010'\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010&R\u0016\u0010)\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010(R\u0016\u0010*\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010&R\u0016\u0010+\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010&¨\u0006,"}, m150671d2 = {"Landroidx/compose/foundation/text/input/internal/GapBuffer;", "", "", "initBuffer", "", "initGapStart", "initGapEnd", "<init>", "([CII)V", "c", "()I", "requestSize", "", "f", "(I)V", "start", TtmlNode.END, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(II)V", "index", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)C", "", "text", "textStart", "textEnd", "g", "(IILjava/lang/CharSequence;II)V", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "builder", "a", "(Ljava/lang/StringBuilder;)V", "e", "", "toString", "()Ljava/lang/String;", "I", "capacity", "[C", "buffer", "gapStart", "gapEnd", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class GapBuffer {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private int capacity;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private char[] buffer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int gapStart;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int gapEnd;

    public GapBuffer(char[] cArr, int i3, int i4) {
        this.capacity = cArr.length;
        this.buffer = cArr;
        this.gapStart = i3;
        this.gapEnd = i4;
    }

    /* JADX INFO: renamed from: b */
    private final void m7679b(int start, int end) {
        int i3 = this.gapStart;
        if (start < i3 && end <= i3) {
            int i4 = i3 - end;
            char[] cArr = this.buffer;
            ArraysKt.m150874k(cArr, cArr, this.gapEnd - i4, end, i3);
            this.gapStart = start;
            this.gapEnd -= i4;
            return;
        }
        if (start < i3 && end >= i3) {
            this.gapEnd = end + m7680c();
            this.gapStart = start;
            return;
        }
        int iM7680c = start + m7680c();
        int iM7680c2 = end + m7680c();
        int i5 = this.gapEnd;
        char[] cArr2 = this.buffer;
        ArraysKt.m150874k(cArr2, cArr2, this.gapStart, i5, iM7680c);
        this.gapStart += iM7680c - i5;
        this.gapEnd = iM7680c2;
    }

    /* JADX INFO: renamed from: c */
    private final int m7680c() {
        return this.gapEnd - this.gapStart;
    }

    /* JADX INFO: renamed from: f */
    private final void m7681f(int requestSize) {
        if (requestSize <= m7680c()) {
            return;
        }
        int iM7680c = requestSize - m7680c();
        int i3 = this.capacity;
        do {
            i3 *= 2;
        } while (i3 - this.capacity < iM7680c);
        char[] cArr = new char[i3];
        ArraysKt.m150874k(this.buffer, cArr, 0, 0, this.gapStart);
        int i4 = this.capacity;
        int i5 = this.gapEnd;
        int i6 = i4 - i5;
        int i7 = i3 - i6;
        ArraysKt.m150874k(this.buffer, cArr, i7, i5, i6 + i5);
        this.buffer = cArr;
        this.capacity = i3;
        this.gapEnd = i7;
    }

    /* JADX INFO: renamed from: a */
    public final void m7682a(StringBuilder builder) {
        builder.append(this.buffer, 0, this.gapStart);
        Intrinsics.m151743i(builder, "this.append(value, start…x, endIndex - startIndex)");
        char[] cArr = this.buffer;
        int i3 = this.gapEnd;
        builder.append(cArr, i3, this.capacity - i3);
        Intrinsics.m151743i(builder, "this.append(value, start…x, endIndex - startIndex)");
    }

    /* JADX INFO: renamed from: d */
    public final char m7683d(int index) {
        int i3 = this.gapStart;
        return index < i3 ? this.buffer[index] : this.buffer[(index - i3) + this.gapEnd];
    }

    /* JADX INFO: renamed from: e */
    public final int m7684e() {
        return this.capacity - m7680c();
    }

    /* JADX INFO: renamed from: g */
    public final void m7685g(int start, int end, CharSequence text, int textStart, int textEnd) {
        int i3 = textEnd - textStart;
        m7681f(i3 - (end - start));
        m7679b(start, end);
        ToCharArray_androidKt.m8044a(text, this.buffer, this.gapStart, textStart, textEnd);
        this.gapStart += i3;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) sb);
        return sb.toString();
    }
}
