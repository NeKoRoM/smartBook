package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.input.TextHighlightType;
import androidx.compose.p005ui.text.AnnotatedString;
import androidx.compose.p005ui.text.TextRange;
import androidx.compose.p005ui.text.TextRangeKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0000\u0018\u0000 C2\u00020\u0001:\u0001NB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\b\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\nH\u0086\u0002¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0018\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001a\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u000fJ\u001d\u0010\u001b\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u001b\u0010\u000fJ(\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\r¢\u0006\u0004\b \u0010!J\u001d\u0010\"\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\"\u0010\u000fJ\r\u0010#\u001a\u00020\r¢\u0006\u0004\b#\u0010!J\u000f\u0010$\u001a\u00020\bH\u0016¢\u0006\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010'R\u0017\u0010-\u001a\u00020)8\u0006¢\u0006\f\n\u0004\b \u0010*\u001a\u0004\b+\u0010,R*\u00104\u001a\u00020\n2\u0006\u0010.\u001a\u00020\n8\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R*\u00107\u001a\u00020\n2\u0006\u0010.\u001a\u00020\n8\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010/\u001a\u0004\b5\u00101\"\u0004\b6\u00103R0\u0010>\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0004\u0018\u0001088\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R$\u0010A\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b+\u0010/\u001a\u0004\b@\u00101R$\u0010D\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bB\u0010/\u001a\u0004\bC\u00101R\u0019\u0010F\u001a\u0004\u0018\u00010\u00048Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bB\u0010ER\u0017\u0010\u0005\u001a\u00020\u00048Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bG\u0010HR$\u0010I\u001a\u00020\n2\u0006\u0010I\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bJ\u00101\"\u0004\bK\u00103R\u0011\u0010M\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\bL\u00101\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006O"}, m150671d2 = {"Landroidx/compose/foundation/text/input/internal/EditingBuffer;", "", "Landroidx/compose/ui/text/AnnotatedString;", "text", "Landroidx/compose/ui/text/TextRange;", "selection", "<init>", "(Landroidx/compose/ui/text/AnnotatedString;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "(Ljava/lang/String;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "start", TtmlNode.END, "", "a", "(II)V", "", TtmlNode.TAG_P, "()Z", "index", "", "e", "(I)C", "", CampaignEx.JSON_KEY_AD_Q, "(IILjava/lang/CharSequence;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "u", "Landroidx/compose/foundation/text/input/TextHighlightType;", "type", "t", "(III)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "r", "c", "toString", "()Ljava/lang/String;", "Landroidx/compose/foundation/text/input/internal/PartialGapBuffer;", "Landroidx/compose/foundation/text/input/internal/PartialGapBuffer;", "gapBuffer", "Landroidx/compose/foundation/text/input/internal/ChangeTracker;", "Landroidx/compose/foundation/text/input/internal/ChangeTracker;", "f", "()Landroidx/compose/foundation/text/input/internal/ChangeTracker;", "changeTracker", "value", "I", "o", "()I", "w", "(I)V", "selectionStart", C13832nb.f102296q, "v", "selectionEnd", "Lkotlin/Pair;", "Lkotlin/Pair;", CampaignEx.JSON_KEY_AD_K, "()Lkotlin/Pair;", "setHighlight", "(Lkotlin/Pair;)V", "highlight", "<set-?>", "i", "compositionStart", "g", "h", "compositionEnd", "()Landroidx/compose/ui/text/TextRange;", "composition", "m", "()J", "cursor", "j", "s", "l", "length", "Companion", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class EditingBuffer {

    /* JADX INFO: renamed from: i */
    public static final int f10716i = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final PartialGapBuffer gapBuffer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ChangeTracker changeTracker;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int selectionStart;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int selectionEnd;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private Pair highlight;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int compositionStart;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private int compositionEnd;

    private EditingBuffer(AnnotatedString annotatedString, long j3) {
        this.gapBuffer = new PartialGapBuffer(annotatedString.getText());
        this.changeTracker = new ChangeTracker(null, 1, null);
        this.selectionStart = TextRange.m22395n(j3);
        this.selectionEnd = TextRange.m22390i(j3);
        this.compositionStart = -1;
        this.compositionEnd = -1;
        m7651a(TextRange.m22395n(j3), TextRange.m22390i(j3));
    }

    public /* synthetic */ EditingBuffer(AnnotatedString annotatedString, long j3, DefaultConstructorMarker defaultConstructorMarker) {
        this(annotatedString, j3);
    }

    private EditingBuffer(String str, long j3) {
        this(new AnnotatedString(str, null, null, 6, null), j3, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ EditingBuffer(String str, long j3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j3);
    }

    /* JADX INFO: renamed from: a */
    private final void m7651a(int start, int end) {
        if (start < 0 || start > this.gapBuffer.length()) {
            throw new IndexOutOfBoundsException("start (" + start + ") offset is outside of text region " + this.gapBuffer.length());
        }
        if (end < 0 || end > this.gapBuffer.length()) {
            throw new IndexOutOfBoundsException("end (" + end + ") offset is outside of text region " + this.gapBuffer.length());
        }
    }

    /* JADX INFO: renamed from: v */
    private final void m7652v(int i3) {
        if (i3 >= 0) {
            this.selectionEnd = i3;
            this.highlight = null;
        } else {
            throw new IllegalArgumentException(("Cannot set selectionEnd to a negative value: " + i3).toString());
        }
    }

    /* JADX INFO: renamed from: w */
    private final void m7653w(int i3) {
        if (i3 >= 0) {
            this.selectionStart = i3;
            this.highlight = null;
        } else {
            throw new IllegalArgumentException(("Cannot set selectionStart to a negative value: " + i3).toString());
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m7654b() {
        this.highlight = null;
    }

    /* JADX INFO: renamed from: c */
    public final void m7655c() {
        this.compositionStart = -1;
        this.compositionEnd = -1;
    }

    /* JADX INFO: renamed from: d */
    public final void m7656d(int start, int end) {
        m7651a(start, end);
        long jM22402b = TextRangeKt.m22402b(start, end);
        this.changeTracker.m7600f(start, end, 0);
        PartialGapBuffer.m7836d(this.gapBuffer, TextRange.m22393l(jM22402b), TextRange.m22392k(jM22402b), "", 0, 0, 24, null);
        long jM7674a = EditingBufferKt.m7674a(TextRangeKt.m22402b(this.selectionStart, this.selectionEnd), jM22402b);
        m7653w(TextRange.m22395n(jM7674a));
        m7652v(TextRange.m22390i(jM7674a));
        if (m7668p()) {
            long jM7674a2 = EditingBufferKt.m7674a(TextRangeKt.m22402b(this.compositionStart, this.compositionEnd), jM22402b);
            if (TextRange.m22389h(jM7674a2)) {
                m7655c();
            } else {
                this.compositionStart = TextRange.m22393l(jM7674a2);
                this.compositionEnd = TextRange.m22392k(jM7674a2);
            }
        }
        this.highlight = null;
    }

    /* JADX INFO: renamed from: e */
    public final char m7657e(int index) {
        return this.gapBuffer.charAt(index);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final ChangeTracker getChangeTracker() {
        return this.changeTracker;
    }

    /* JADX INFO: renamed from: g */
    public final TextRange m7659g() {
        if (m7668p()) {
            return TextRange.m22383b(TextRangeKt.m22402b(this.compositionStart, this.compositionEnd));
        }
        return null;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getCompositionEnd() {
        return this.compositionEnd;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getCompositionStart() {
        return this.compositionStart;
    }

    /* JADX INFO: renamed from: j */
    public final int m7662j() {
        int i3 = this.selectionStart;
        int i4 = this.selectionEnd;
        if (i3 == i4) {
            return i4;
        }
        return -1;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Pair getHighlight() {
        return this.highlight;
    }

    /* JADX INFO: renamed from: l */
    public final int m7664l() {
        return this.gapBuffer.length();
    }

    /* JADX INFO: renamed from: m */
    public final long m7665m() {
        return TextRangeKt.m22402b(this.selectionStart, this.selectionEnd);
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final int getSelectionEnd() {
        return this.selectionEnd;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final int getSelectionStart() {
        return this.selectionStart;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m7668p() {
        return this.compositionStart != -1;
    }

    /* JADX INFO: renamed from: q */
    public final void m7669q(int start, int end, CharSequence text) {
        m7651a(start, end);
        int iMin = Math.min(start, end);
        int iMax = Math.max(start, end);
        int i3 = 0;
        int i4 = iMin;
        while (i4 < iMax && i3 < text.length() && text.charAt(i3) == this.gapBuffer.charAt(i4)) {
            i3++;
            i4++;
        }
        int length = text.length();
        int i5 = iMax;
        while (i5 > iMin && length > i3 && text.charAt(length - 1) == this.gapBuffer.charAt(i5 - 1)) {
            length--;
            i5--;
        }
        this.changeTracker.m7600f(i4, i5, length - i3);
        PartialGapBuffer.m7836d(this.gapBuffer, iMin, iMax, text, 0, 0, 24, null);
        m7653w(text.length() + iMin);
        m7652v(iMin + text.length());
        this.compositionStart = -1;
        this.compositionEnd = -1;
        this.highlight = null;
    }

    /* JADX INFO: renamed from: r */
    public final void m7670r(int start, int end) {
        if (start < 0 || start > this.gapBuffer.length()) {
            throw new IndexOutOfBoundsException("start (" + start + ") offset is outside of text region " + this.gapBuffer.length());
        }
        if (end < 0 || end > this.gapBuffer.length()) {
            throw new IndexOutOfBoundsException("end (" + end + ") offset is outside of text region " + this.gapBuffer.length());
        }
        if (start < end) {
            this.compositionStart = start;
            this.compositionEnd = end;
            return;
        }
        throw new IllegalArgumentException("Do not set reversed or empty range: " + start + " > " + end);
    }

    /* JADX INFO: renamed from: s */
    public final void m7671s(int i3) {
        m7673u(i3, i3);
    }

    /* JADX INFO: renamed from: t */
    public final void m7672t(int type, int start, int end) {
        if (start < end) {
            this.highlight = new Pair(TextHighlightType.m7510c(type), TextRange.m22383b(TextRangeKt.m22402b(RangesKt.m151912m(start, 0, m7664l()), RangesKt.m151912m(end, 0, m7664l()))));
        } else {
            throw new IllegalArgumentException("Do not set reversed or empty range: " + start + " > " + end);
        }
    }

    public String toString() {
        return this.gapBuffer.toString();
    }

    /* JADX INFO: renamed from: u */
    public final void m7673u(int start, int end) {
        int iM = RangesKt.m151912m(start, 0, m7664l());
        int iM2 = RangesKt.m151912m(end, 0, m7664l());
        m7653w(iM);
        m7652v(iM2);
    }
}
