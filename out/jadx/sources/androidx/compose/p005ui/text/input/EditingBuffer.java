package androidx.compose.p005ui.text.input;

import androidx.compose.p005ui.text.AnnotatedString;
import androidx.compose.p005ui.text.TextRange;
import androidx.compose.p005ui.text.TextRangeKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0007\u0018\u0000 /2\u00020\u0001:\u0001<B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0080\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0018\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0019\u0010\u0017J\u000f\u0010\u001a\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010!R*\u0010)\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u000b8\u0000@BX\u0080\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R*\u0010,\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u000b8\u0000@BX\u0080\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010$\u001a\u0004\b*\u0010&\"\u0004\b+\u0010(R$\u00100\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u000b8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b.\u0010$\u001a\u0004\b/\u0010&R$\u00102\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u000b8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b1\u0010$\u001a\u0004\b1\u0010&R\u001c\u00104\u001a\u0004\u0018\u00010\u00048@X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b.\u00103R\u001a\u0010\u0005\u001a\u00020\u00048@X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b5\u00106R$\u00107\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u000b8@@@X\u0080\u000e¢\u0006\f\u001a\u0004\b8\u0010&\"\u0004\b9\u0010(R\u0014\u0010;\u001a\u00020\u000b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b:\u0010&\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006="}, m150671d2 = {"Landroidx/compose/ui/text/input/EditingBuffer;", "", "Landroidx/compose/ui/text/AnnotatedString;", "text", "Landroidx/compose/ui/text/TextRange;", "selection", "<init>", "(Landroidx/compose/ui/text/AnnotatedString;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "l", "()Z", "", "index", "", "c", "(I)C", "start", TtmlNode.END, "", "", "m", "(IILjava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(II)V", TtmlNode.TAG_P, C13832nb.f102296q, "a", "()V", "toString", "()Ljava/lang/String;", "s", "()Landroidx/compose/ui/text/AnnotatedString;", "Landroidx/compose/ui/text/input/PartialGapBuffer;", "Landroidx/compose/ui/text/input/PartialGapBuffer;", "gapBuffer", "value", "I", CampaignEx.JSON_KEY_AD_K, "()I", "r", "(I)V", "selectionStart", "j", CampaignEx.JSON_KEY_AD_Q, "selectionEnd", "<set-?>", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "compositionStart", "e", "compositionEnd", "()Landroidx/compose/ui/text/TextRange;", "composition", "i", "()J", "cursor", "g", "o", "h", "length", "Companion", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class EditingBuffer {

    /* JADX INFO: renamed from: g */
    public static final int f30313g = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final PartialGapBuffer gapBuffer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int selectionStart;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int selectionEnd;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int compositionStart;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private int compositionEnd;

    private EditingBuffer(AnnotatedString annotatedString, long j3) {
        this.gapBuffer = new PartialGapBuffer(annotatedString.getText());
        this.selectionStart = TextRange.m22393l(j3);
        this.selectionEnd = TextRange.m22392k(j3);
        this.compositionStart = -1;
        this.compositionEnd = -1;
        int iM22393l = TextRange.m22393l(j3);
        int iM22392k = TextRange.m22392k(j3);
        if (iM22393l < 0 || iM22393l > annotatedString.length()) {
            throw new IndexOutOfBoundsException("start (" + iM22393l + ") offset is outside of text region " + annotatedString.length());
        }
        if (iM22392k < 0 || iM22392k > annotatedString.length()) {
            throw new IndexOutOfBoundsException("end (" + iM22392k + ") offset is outside of text region " + annotatedString.length());
        }
        if (iM22393l <= iM22392k) {
            return;
        }
        throw new IllegalArgumentException("Do not set reversed range: " + iM22393l + " > " + iM22392k);
    }

    public /* synthetic */ EditingBuffer(AnnotatedString annotatedString, long j3, DefaultConstructorMarker defaultConstructorMarker) {
        this(annotatedString, j3);
    }

    /* JADX INFO: renamed from: q */
    private final void m22966q(int i3) {
        if (i3 >= 0) {
            this.selectionEnd = i3;
            return;
        }
        throw new IllegalArgumentException(("Cannot set selectionEnd to a negative value: " + i3).toString());
    }

    /* JADX INFO: renamed from: r */
    private final void m22967r(int i3) {
        if (i3 >= 0) {
            this.selectionStart = i3;
            return;
        }
        throw new IllegalArgumentException(("Cannot set selectionStart to a negative value: " + i3).toString());
    }

    /* JADX INFO: renamed from: a */
    public final void m22968a() {
        this.compositionStart = -1;
        this.compositionEnd = -1;
    }

    /* JADX INFO: renamed from: b */
    public final void m22969b(int start, int end) {
        long jM22402b = TextRangeKt.m22402b(start, end);
        this.gapBuffer.m23096c(start, end, "");
        long jM22985a = EditingBufferKt.m22985a(TextRangeKt.m22402b(this.selectionStart, this.selectionEnd), jM22402b);
        m22967r(TextRange.m22393l(jM22985a));
        m22966q(TextRange.m22392k(jM22985a));
        if (m22979l()) {
            long jM22985a2 = EditingBufferKt.m22985a(TextRangeKt.m22402b(this.compositionStart, this.compositionEnd), jM22402b);
            if (TextRange.m22389h(jM22985a2)) {
                m22968a();
            } else {
                this.compositionStart = TextRange.m22393l(jM22985a2);
                this.compositionEnd = TextRange.m22392k(jM22985a2);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final char m22970c(int index) {
        return this.gapBuffer.m23094a(index);
    }

    /* JADX INFO: renamed from: d */
    public final TextRange m22971d() {
        if (m22979l()) {
            return TextRange.m22383b(TextRangeKt.m22402b(this.compositionStart, this.compositionEnd));
        }
        return null;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getCompositionEnd() {
        return this.compositionEnd;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getCompositionStart() {
        return this.compositionStart;
    }

    /* JADX INFO: renamed from: g */
    public final int m22974g() {
        int i3 = this.selectionStart;
        int i4 = this.selectionEnd;
        if (i3 == i4) {
            return i4;
        }
        return -1;
    }

    /* JADX INFO: renamed from: h */
    public final int m22975h() {
        return this.gapBuffer.m23095b();
    }

    /* JADX INFO: renamed from: i */
    public final long m22976i() {
        return TextRangeKt.m22402b(this.selectionStart, this.selectionEnd);
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getSelectionEnd() {
        return this.selectionEnd;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final int getSelectionStart() {
        return this.selectionStart;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m22979l() {
        return this.compositionStart != -1;
    }

    /* JADX INFO: renamed from: m */
    public final void m22980m(int start, int end, String text) {
        if (start < 0 || start > this.gapBuffer.m23095b()) {
            throw new IndexOutOfBoundsException("start (" + start + ") offset is outside of text region " + this.gapBuffer.m23095b());
        }
        if (end < 0 || end > this.gapBuffer.m23095b()) {
            throw new IndexOutOfBoundsException("end (" + end + ") offset is outside of text region " + this.gapBuffer.m23095b());
        }
        if (start <= end) {
            this.gapBuffer.m23096c(start, end, text);
            m22967r(text.length() + start);
            m22966q(start + text.length());
            this.compositionStart = -1;
            this.compositionEnd = -1;
            return;
        }
        throw new IllegalArgumentException("Do not set reversed range: " + start + " > " + end);
    }

    /* JADX INFO: renamed from: n */
    public final void m22981n(int start, int end) {
        if (start < 0 || start > this.gapBuffer.m23095b()) {
            throw new IndexOutOfBoundsException("start (" + start + ") offset is outside of text region " + this.gapBuffer.m23095b());
        }
        if (end < 0 || end > this.gapBuffer.m23095b()) {
            throw new IndexOutOfBoundsException("end (" + end + ") offset is outside of text region " + this.gapBuffer.m23095b());
        }
        if (start < end) {
            this.compositionStart = start;
            this.compositionEnd = end;
            return;
        }
        throw new IllegalArgumentException("Do not set reversed or empty range: " + start + " > " + end);
    }

    /* JADX INFO: renamed from: o */
    public final void m22982o(int i3) {
        m22983p(i3, i3);
    }

    /* JADX INFO: renamed from: p */
    public final void m22983p(int start, int end) {
        if (start < 0 || start > this.gapBuffer.m23095b()) {
            throw new IndexOutOfBoundsException("start (" + start + ") offset is outside of text region " + this.gapBuffer.m23095b());
        }
        if (end < 0 || end > this.gapBuffer.m23095b()) {
            throw new IndexOutOfBoundsException("end (" + end + ") offset is outside of text region " + this.gapBuffer.m23095b());
        }
        if (start <= end) {
            m22967r(start);
            m22966q(end);
            return;
        }
        throw new IllegalArgumentException("Do not set reversed range: " + start + " > " + end);
    }

    /* JADX INFO: renamed from: s */
    public final AnnotatedString m22984s() {
        return new AnnotatedString(toString(), null, null, 6, null);
    }

    public String toString() {
        return this.gapBuffer.toString();
    }
}
