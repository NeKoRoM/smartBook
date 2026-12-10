package androidx.compose.foundation.text.input;

import androidx.compose.foundation.ExperimentalFoundationApi;
import androidx.compose.foundation.text.input.internal.ChangeTracker;
import androidx.compose.foundation.text.input.internal.OffsetMappingCalculator;
import androidx.compose.foundation.text.input.internal.PartialGapBuffer;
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
@Metadata(m150670d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\r\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001TB3\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0015H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ;\u0010!\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001f\u001a\u00020\f2\b\b\u0002\u0010 \u001a\u00020\fH\u0000¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u001bH\u0000¢\u0006\u0004\b$\u0010%J\u001d\u0010&\u001a\u00060\u0001j\u0002`\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b&\u0010'J-\u0010&\u001a\u00060\u0001j\u0002`\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\fH\u0016¢\u0006\u0004\b&\u0010(J\u001b\u0010&\u001a\u00060\u0001j\u0002`\u00022\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b&\u0010+J\u000f\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\u001b¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\u0010¢\u0006\u0004\b1\u0010\u0014J(\u00104\u001a\u00020\u00032\b\b\u0002\u00102\u001a\u00020\u00152\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u0015H\u0000ø\u0001\u0000¢\u0006\u0004\b4\u00105R\u001a\u0010\u0007\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u00106\u001a\u0004\b7\u00108R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010@\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010?R\u001c\u0010C\u001a\u00020\u00158\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010E\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b9\u0010DR\u0011\u0010H\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bF\u0010GR\u001a\u0010L\u001a\u00020I8FX\u0087\u0004¢\u0006\f\u0012\u0004\bK\u0010\u0014\u001a\u0004\b<\u0010JR\u0011\u0010P\u001a\u00020M8G¢\u0006\u0006\u001a\u0004\bN\u0010OR*\u00102\u001a\u00020\u00152\u0006\u0010Q\u001a\u00020\u00158F@FX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\bA\u0010R\"\u0004\bS\u0010\u0018\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006U"}, m150671d2 = {"Landroidx/compose/foundation/text/input/TextFieldBuffer;", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "Landroidx/compose/foundation/text/input/TextFieldCharSequence;", "initialValue", "Landroidx/compose/foundation/text/input/internal/ChangeTracker;", "initialChanges", "originalValue", "Landroidx/compose/foundation/text/input/internal/OffsetMappingCalculator;", "offsetMappingCalculator", "<init>", "(Landroidx/compose/foundation/text/input/TextFieldCharSequence;Landroidx/compose/foundation/text/input/internal/ChangeTracker;Landroidx/compose/foundation/text/input/TextFieldCharSequence;Landroidx/compose/foundation/text/input/internal/OffsetMappingCalculator;)V", "", "replaceStart", "replaceEnd", "newLength", "", "i", "(III)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "Landroidx/compose/ui/text/TextRange;", "range", "l", "(J)V", "start", TtmlNode.END, "", "text", "j", "(IILjava/lang/CharSequence;)V", "textStart", "textEnd", CampaignEx.JSON_KEY_AD_K, "(IILjava/lang/CharSequence;II)V", "newText", "o", "(Ljava/lang/CharSequence;)V", "append", "(Ljava/lang/CharSequence;)Ljava/lang/Appendable;", "(Ljava/lang/CharSequence;II)Ljava/lang/Appendable;", "", "char", "(C)Ljava/lang/Appendable;", "", "toString", "()Ljava/lang/String;", "a", "()Ljava/lang/CharSequence;", "m", "selection", "composition", TtmlNode.TAG_P, "(JLandroidx/compose/ui/text/TextRange;)Landroidx/compose/foundation/text/input/TextFieldCharSequence;", "Landroidx/compose/foundation/text/input/TextFieldCharSequence;", "f", "()Landroidx/compose/foundation/text/input/TextFieldCharSequence;", "c", "Landroidx/compose/foundation/text/input/internal/OffsetMappingCalculator;", "Landroidx/compose/foundation/text/input/internal/PartialGapBuffer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/foundation/text/input/internal/PartialGapBuffer;", "buffer", "Landroidx/compose/foundation/text/input/internal/ChangeTracker;", "backingChangeTracker", "g", "J", "selectionInChars", "()Landroidx/compose/foundation/text/input/internal/ChangeTracker;", "changeTracker", "e", "()I", "length", "Landroidx/compose/foundation/text/input/TextFieldBuffer$ChangeList;", "()Landroidx/compose/foundation/text/input/TextFieldBuffer$ChangeList;", "getChanges$annotations", "changes", "", "h", "()Z", "hasSelection", "value", "()J", C13832nb.f102296q, "ChangeList", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TextFieldBuffer implements Appendable {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final TextFieldCharSequence originalValue;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final OffsetMappingCalculator offsetMappingCalculator;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final PartialGapBuffer buffer;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private ChangeTracker backingChangeTracker;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private long selectionInChars;

    /* JADX INFO: loaded from: classes12.dex */
    @ExperimentalFoundationApi
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001J\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0007\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tø\u0001\u0002\u0082\u0002\u0011\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, m150671d2 = {"Landroidx/compose/foundation/text/input/TextFieldBuffer$ChangeList;", "", "", "changeIndex", "Landroidx/compose/ui/text/TextRange;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)J", "a", "c", "()I", "changeCount", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public interface ChangeList {
        /* JADX INFO: renamed from: a */
        long mo7467a(int changeIndex);

        /* JADX INFO: renamed from: b */
        long mo7468b(int changeIndex);

        /* JADX INFO: renamed from: c */
        int mo7469c();
    }

    public TextFieldBuffer(TextFieldCharSequence textFieldCharSequence, ChangeTracker changeTracker, TextFieldCharSequence textFieldCharSequence2, OffsetMappingCalculator offsetMappingCalculator) {
        this.originalValue = textFieldCharSequence2;
        this.offsetMappingCalculator = offsetMappingCalculator;
        this.buffer = new PartialGapBuffer(textFieldCharSequence);
        this.backingChangeTracker = changeTracker != null ? new ChangeTracker(changeTracker) : null;
        this.selectionInChars = textFieldCharSequence.getSelection();
    }

    public /* synthetic */ TextFieldBuffer(TextFieldCharSequence textFieldCharSequence, ChangeTracker changeTracker, TextFieldCharSequence textFieldCharSequence2, OffsetMappingCalculator offsetMappingCalculator, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(textFieldCharSequence, (i3 & 2) != 0 ? null : changeTracker, (i3 & 4) != 0 ? textFieldCharSequence : textFieldCharSequence2, (i3 & 8) != 0 ? null : offsetMappingCalculator);
    }

    /* JADX INFO: renamed from: b */
    private final void m7450b() {
        m7451c().m7599e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    private final ChangeTracker m7451c() {
        ChangeTracker changeTracker = this.backingChangeTracker;
        if (changeTracker != null) {
            return changeTracker;
        }
        ChangeTracker changeTracker2 = new ChangeTracker(null, 1, 0 == true ? 1 : 0);
        this.backingChangeTracker = changeTracker2;
        return changeTracker2;
    }

    /* JADX INFO: renamed from: i */
    private final void m7452i(int replaceStart, int replaceEnd, int newLength) {
        int i3;
        m7451c().m7600f(replaceStart, replaceEnd, newLength);
        OffsetMappingCalculator offsetMappingCalculator = this.offsetMappingCalculator;
        if (offsetMappingCalculator != null) {
            offsetMappingCalculator.m7826e(replaceStart, replaceEnd, newLength);
        }
        int iMin = Math.min(replaceStart, replaceEnd);
        int iMax = Math.max(replaceStart, replaceEnd);
        int iM22393l = TextRange.m22393l(getSelectionInChars());
        int iM22392k = TextRange.m22392k(getSelectionInChars());
        if (iM22392k < iMin) {
            return;
        }
        if (iM22393l <= iMin && iMax <= iM22392k) {
            i3 = newLength - (iMax - iMin);
            if (iM22393l == iM22392k) {
                iM22393l += i3;
            }
            iMin = iM22392k + i3;
        } else if (iM22393l > iMin && iM22392k < iMax) {
            iMin += newLength;
            iM22393l = iMin;
        } else if (iM22393l >= iMax) {
            i3 = newLength - (iMax - iMin);
            iM22393l += i3;
            iMin = iM22392k + i3;
        } else if (iMin < iM22393l) {
            iM22393l = iMin + newLength;
            i3 = newLength - (iMax - iMin);
            iMin = iM22392k + i3;
        }
        this.selectionInChars = TextRangeKt.m22402b(iM22393l, iMin);
    }

    /* JADX INFO: renamed from: l */
    private final void m7453l(long range) {
        long jM22402b = TextRangeKt.m22402b(0, m7457e());
        if (TextRange.m22385d(jM22402b, range)) {
            return;
        }
        throw new IllegalArgumentException(("Expected " + ((Object) TextRange.m22398q(range)) + " to be in " + ((Object) TextRange.m22398q(jM22402b))).toString());
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ TextFieldCharSequence m7454q(TextFieldBuffer textFieldBuffer, long j3, TextRange textRange, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            j3 = textFieldBuffer.getSelectionInChars();
        }
        if ((i3 & 2) != 0) {
            textRange = null;
        }
        return textFieldBuffer.m7466p(j3, textRange);
    }

    /* JADX INFO: renamed from: a */
    public final CharSequence m7455a() {
        return this.buffer;
    }

    @Override // java.lang.Appendable
    public Appendable append(char c3) {
        m7452i(m7457e(), m7457e(), 1);
        PartialGapBuffer partialGapBuffer = this.buffer;
        PartialGapBuffer.m7836d(partialGapBuffer, partialGapBuffer.length(), this.buffer.length(), String.valueOf(c3), 0, 0, 24, null);
        return this;
    }

    @Override // java.lang.Appendable
    public Appendable append(CharSequence text) {
        if (text != null) {
            m7452i(m7457e(), m7457e(), text.length());
            PartialGapBuffer partialGapBuffer = this.buffer;
            PartialGapBuffer.m7836d(partialGapBuffer, partialGapBuffer.length(), this.buffer.length(), text, 0, 0, 24, null);
        }
        return this;
    }

    @Override // java.lang.Appendable
    public Appendable append(CharSequence text, int start, int end) {
        if (text != null) {
            m7452i(m7457e(), m7457e(), end - start);
            PartialGapBuffer partialGapBuffer = this.buffer;
            PartialGapBuffer.m7836d(partialGapBuffer, partialGapBuffer.length(), this.buffer.length(), text.subSequence(start, end), 0, 0, 24, null);
        }
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final ChangeList m7456d() {
        return m7451c();
    }

    /* JADX INFO: renamed from: e */
    public final int m7457e() {
        return this.buffer.length();
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final TextFieldCharSequence getOriginalValue() {
        return this.originalValue;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final long getSelectionInChars() {
        return this.selectionInChars;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m7460h() {
        return !TextRange.m22389h(getSelectionInChars());
    }

    /* JADX INFO: renamed from: j */
    public final void m7461j(int start, int end, CharSequence text) {
        m7462k(start, end, text, 0, text.length());
    }

    /* JADX INFO: renamed from: k */
    public final void m7462k(int start, int end, CharSequence text, int textStart, int textEnd) {
        if (start > end) {
            throw new IllegalArgumentException(("Expected start=" + start + " <= end=" + end).toString());
        }
        if (textStart <= textEnd) {
            m7452i(start, end, textEnd - textStart);
            this.buffer.m7839c(start, end, text, textStart, textEnd);
            return;
        }
        throw new IllegalArgumentException(("Expected textStart=" + textStart + " <= textEnd=" + textEnd).toString());
    }

    /* JADX INFO: renamed from: m */
    public final void m7463m() {
        m7461j(0, m7457e(), this.originalValue.toString());
        m7464n(this.originalValue.getSelection());
        m7450b();
    }

    /* JADX INFO: renamed from: n */
    public final void m7464n(long j3) {
        m7453l(j3);
        this.selectionInChars = j3;
    }

    /* JADX INFO: renamed from: o */
    public final void m7465o(CharSequence newText) {
        int i3;
        int i4;
        int i5;
        int i6;
        PartialGapBuffer partialGapBuffer = this.buffer;
        int length = partialGapBuffer.length();
        int length2 = newText.length();
        boolean z2 = false;
        if (partialGapBuffer.length() <= 0 || newText.length() <= 0) {
            i3 = length;
            i4 = length2;
            i5 = 0;
            i6 = 0;
        } else {
            int i7 = 0;
            int i8 = 0;
            boolean z3 = false;
            while (true) {
                if (!z2) {
                    if (partialGapBuffer.charAt(i7) == newText.charAt(i8)) {
                        i7++;
                        i8++;
                    } else {
                        z2 = true;
                    }
                }
                if (!z3) {
                    if (partialGapBuffer.charAt(length - 1) == newText.charAt(length2 - 1)) {
                        length--;
                        length2--;
                    } else {
                        z3 = true;
                    }
                }
                if (i7 >= length || i8 >= length2 || (z2 && z3)) {
                    break;
                }
            }
            i3 = length;
            i4 = length2;
            i5 = i7;
            i6 = i8;
        }
        if (i5 < i3 || i6 < i4) {
            m7462k(i5, i3, newText, i6, i4);
        }
    }

    /* JADX INFO: renamed from: p */
    public final TextFieldCharSequence m7466p(long selection, TextRange composition) {
        return new TextFieldCharSequence(this.buffer.toString(), selection, composition, null, 8, null);
    }

    public String toString() {
        return this.buffer.toString();
    }
}
