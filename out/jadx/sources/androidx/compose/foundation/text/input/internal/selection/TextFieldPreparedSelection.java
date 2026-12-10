package androidx.compose.foundation.text.input.internal.selection;

import androidx.compose.foundation.text.StringHelpersKt;
import androidx.compose.foundation.text.StringHelpers_androidKt;
import androidx.compose.foundation.text.input.TextFieldCharSequence;
import androidx.compose.foundation.text.input.internal.TransformedTextFieldState;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.text.TextLayoutResult;
import androidx.compose.p005ui.text.TextRange;
import androidx.compose.p005ui.text.TextRangeKt;
import androidx.compose.p005ui.text.style.ResolvedTextDirection;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.snapshots.Snapshot;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u0000 P2\u00020\u0001:\u0001\\B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0019\u0010\u0017J\u000f\u0010\u001a\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u001a\u0010\u0017J\u000f\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001e\u0010\u001e\u001a\u00020\u000e*\u00020\u00042\b\b\u0002\u0010\u001d\u001a\u00020\u000eH\u0082\u0010¢\u0006\u0004\b\u001e\u0010\u001fJ\u001e\u0010 \u001a\u00020\u000e*\u00020\u00042\b\b\u0002\u0010\u001d\u001a\u00020\u000eH\u0082\u0010¢\u0006\u0004\b \u0010\u001fJ\u001d\u0010!\u001a\u00020\u000e*\u00020\u00042\b\b\u0002\u0010\u001d\u001a\u00020\u000eH\u0002¢\u0006\u0004\b!\u0010\u001fJ\u001d\u0010\"\u001a\u00020\u000e*\u00020\u00042\b\b\u0002\u0010\u001d\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\"\u0010\u001fJ\u001b\u0010$\u001a\u00020\u000e*\u00020\u00042\u0006\u0010#\u001a\u00020\u000eH\u0002¢\u0006\u0004\b$\u0010\u001fJ\u0017\u0010%\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b%\u0010\u0011J\r\u0010&\u001a\u00020\u0000¢\u0006\u0004\b&\u0010\u0017J\r\u0010'\u001a\u00020\u0000¢\u0006\u0004\b'\u0010\u0017J\r\u0010(\u001a\u00020\u0000¢\u0006\u0004\b(\u0010\u0017J\r\u0010)\u001a\u00020\u0000¢\u0006\u0004\b)\u0010\u0017J\r\u0010*\u001a\u00020\u0000¢\u0006\u0004\b*\u0010\u0017J\r\u0010+\u001a\u00020\u0000¢\u0006\u0004\b+\u0010\u0017J&\u0010/\u001a\u00020\u00002\u0017\u0010.\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00130,¢\u0006\u0002\b-¢\u0006\u0004\b/\u00100J&\u00101\u001a\u00020\u00002\u0017\u0010.\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00130,¢\u0006\u0002\b-¢\u0006\u0004\b1\u00100J\r\u00102\u001a\u00020\u000e¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\u000e¢\u0006\u0004\b4\u00103J\r\u00105\u001a\u00020\u0000¢\u0006\u0004\b5\u0010\u0017J\r\u00106\u001a\u00020\u0000¢\u0006\u0004\b6\u0010\u0017J\r\u00107\u001a\u00020\u0000¢\u0006\u0004\b7\u0010\u0017J\r\u00108\u001a\u00020\u0000¢\u0006\u0004\b8\u0010\u0017J\r\u00109\u001a\u00020\u000e¢\u0006\u0004\b9\u00103J\r\u0010:\u001a\u00020\u000e¢\u0006\u0004\b:\u00103J\r\u0010;\u001a\u00020\u0000¢\u0006\u0004\b;\u0010\u0017J\r\u0010<\u001a\u00020\u0000¢\u0006\u0004\b<\u0010\u0017J\r\u0010=\u001a\u00020\u0000¢\u0006\u0004\b=\u0010\u0017J\r\u0010>\u001a\u00020\u0000¢\u0006\u0004\b>\u0010\u0017J\r\u0010?\u001a\u00020\u000e¢\u0006\u0004\b?\u00103J\r\u0010@\u001a\u00020\u0000¢\u0006\u0004\b@\u0010\u0017J\r\u0010A\u001a\u00020\u000e¢\u0006\u0004\bA\u00103J\r\u0010B\u001a\u00020\u0000¢\u0006\u0004\bB\u0010\u0017J\r\u0010C\u001a\u00020\u0000¢\u0006\u0004\bC\u0010\u0017J\r\u0010D\u001a\u00020\u0000¢\u0006\u0004\bD\u0010\u0017J\r\u0010E\u001a\u00020\u0000¢\u0006\u0004\bE\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010\u0018R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010MR\u0017\u0010R\u001a\u00020N8\u0006¢\u0006\f\n\u0004\b/\u0010O\u001a\u0004\bP\u0010QR(\u0010X\u001a\u00020S8\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b1\u0010;\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\u0014\u0010[\u001a\u00020Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010Z\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006]"}, m150671d2 = {"Landroidx/compose/foundation/text/input/internal/selection/TextFieldPreparedSelection;", "", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "state", "Landroidx/compose/ui/text/TextLayoutResult;", "textLayoutResult", "", "isFromSoftKeyboard", "", "visibleTextLayoutHeight", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldPreparedSelectionState;", "textPreparedSelectionState", "<init>", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/ui/text/TextLayoutResult;ZFLandroidx/compose/foundation/text/input/internal/selection/TextFieldPreparedSelectionState;)V", "", "pagesAmount", "A", "(I)I", "offset", "", "X", "(I)V", "I", "()Landroidx/compose/foundation/text/input/internal/selection/TextFieldPreparedSelection;", "F", "H", "K", "y", "()Z", "currentOffset", "r", "(Landroidx/compose/ui/text/TextLayoutResult;I)I", "u", C13832nb.f102296q, CampaignEx.JSON_KEY_AD_K, "linesAmount", "z", "e", "U", "C", "V", "h", "D", "L", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "or", "f", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/text/input/internal/selection/TextFieldPreparedSelection;", "g", "t", "()I", TtmlNode.TAG_P, "O", "N", "E", "M", CampaignEx.JSON_KEY_AD_Q, "w", "J", RequestConfiguration.MAX_AD_CONTENT_RATING_G, RequestConfiguration.MAX_AD_CONTENT_RATING_T, "B", "m", "S", "j", "P", "Q", "R", "W", "a", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/text/TextLayoutResult;", "c", "Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/foundation/text/input/internal/selection/TextFieldPreparedSelectionState;", "Landroidx/compose/foundation/text/input/TextFieldCharSequence;", "Landroidx/compose/foundation/text/input/TextFieldCharSequence;", "i", "()Landroidx/compose/foundation/text/input/TextFieldCharSequence;", "initialValue", "Landroidx/compose/ui/text/TextRange;", "x", "()J", "setSelection-5zc-tL8", "(J)V", "selection", "", "Ljava/lang/String;", "text", "Companion", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TextFieldPreparedSelection {

    /* JADX INFO: renamed from: j */
    public static final int f11108j = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final TransformedTextFieldState state;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final TextLayoutResult textLayoutResult;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean isFromSoftKeyboard;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final float visibleTextLayoutHeight;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final TextFieldPreparedSelectionState textPreparedSelectionState;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final TextFieldCharSequence initialValue;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private long selection;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final String text;

    public TextFieldPreparedSelection(TransformedTextFieldState transformedTextFieldState, TextLayoutResult textLayoutResult, boolean z2, float f3, TextFieldPreparedSelectionState textFieldPreparedSelectionState) {
        this.state = transformedTextFieldState;
        this.textLayoutResult = textLayoutResult;
        this.isFromSoftKeyboard = z2;
        this.visibleTextLayoutHeight = f3;
        this.textPreparedSelectionState = textFieldPreparedSelectionState;
        Snapshot.Companion companion = Snapshot.INSTANCE;
        Snapshot snapshotM16668d = companion.m16668d();
        Function1 function1Mo16628h = snapshotM16668d != null ? snapshotM16668d.getReadObserver() : null;
        Snapshot snapshotM16670f = companion.m16670f(snapshotM16668d);
        try {
            TextFieldCharSequence textFieldCharSequenceM8061l = transformedTextFieldState.m8061l();
            companion.m16675n(snapshotM16668d, snapshotM16670f, function1Mo16628h);
            this.initialValue = textFieldCharSequenceM8061l;
            this.selection = textFieldCharSequenceM8061l.getSelection();
            this.text = textFieldCharSequenceM8061l.toString();
        } catch (Throwable th) {
            companion.m16675n(snapshotM16668d, snapshotM16670f, function1Mo16628h);
            throw th;
        }
    }

    /* JADX INFO: renamed from: A */
    private final int m8154A(int pagesAmount) {
        int iM22390i = TextRange.m22390i(this.initialValue.getSelection());
        if (this.textLayoutResult == null || Float.isNaN(this.visibleTextLayoutHeight)) {
            return iM22390i;
        }
        Rect rectM17482A = this.textLayoutResult.m22352e(iM22390i).m17482A(0.0f, this.visibleTextLayoutHeight * pagesAmount);
        float fM22360m = this.textLayoutResult.m22360m(this.textLayoutResult.m22364r(rectM17482A.m17499r()));
        return Math.abs(rectM17482A.m17499r() - fM22360m) > Math.abs(rectM17482A.m17490i() - fM22360m) ? this.textLayoutResult.m22370x(rectM17482A.m17501t()) : this.textLayoutResult.m22370x(rectM17482A.m17492k());
    }

    /* JADX INFO: renamed from: F */
    private final TextFieldPreparedSelection m8155F() {
        int iM22390i;
        int iM8331a;
        this.textPreparedSelectionState.m8205b();
        if (this.text.length() > 0 && (iM8331a = TextPreparedSelectionKt.m8331a(this.text, (iM22390i = TextRange.m22390i(this.selection)), true, this.state)) != iM22390i) {
            m8159X(iM8331a);
        }
        return this;
    }

    /* JADX INFO: renamed from: H */
    private final TextFieldPreparedSelection m8156H() {
        this.textPreparedSelectionState.m8205b();
        if (this.text.length() > 0) {
            m8159X(m8200q());
        }
        return this;
    }

    /* JADX INFO: renamed from: I */
    private final TextFieldPreparedSelection m8157I() {
        int iM22390i;
        int iM8331a;
        this.textPreparedSelectionState.m8205b();
        if (this.text.length() > 0 && (iM8331a = TextPreparedSelectionKt.m8331a(this.text, (iM22390i = TextRange.m22390i(this.selection)), false, this.state)) != iM22390i) {
            m8159X(iM8331a);
        }
        return this;
    }

    /* JADX INFO: renamed from: K */
    private final TextFieldPreparedSelection m8158K() {
        this.textPreparedSelectionState.m8205b();
        if (this.text.length() > 0) {
            m8159X(m8202w());
        }
        return this;
    }

    /* JADX INFO: renamed from: X */
    private final void m8159X(int offset) {
        this.selection = TextRangeKt.m22402b(offset, offset);
    }

    /* JADX INFO: renamed from: e */
    private final int m8164e(int offset) {
        return RangesKt.m151907h(offset, this.text.length() - 1);
    }

    /* JADX INFO: renamed from: k */
    private final int m8165k(TextLayoutResult textLayoutResult, int i3) {
        return textLayoutResult.m22362o(textLayoutResult.m22363q(i3), true);
    }

    /* JADX INFO: renamed from: l */
    static /* synthetic */ int m8166l(TextFieldPreparedSelection textFieldPreparedSelection, TextLayoutResult textLayoutResult, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i3 = TextRange.m22392k(textFieldPreparedSelection.selection);
        }
        return textFieldPreparedSelection.m8165k(textLayoutResult, i3);
    }

    /* JADX INFO: renamed from: n */
    private final int m8167n(TextLayoutResult textLayoutResult, int i3) {
        return textLayoutResult.m22367u(textLayoutResult.m22363q(i3));
    }

    /* JADX INFO: renamed from: o */
    static /* synthetic */ int m8168o(TextFieldPreparedSelection textFieldPreparedSelection, TextLayoutResult textLayoutResult, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i3 = TextRange.m22393l(textFieldPreparedSelection.selection);
        }
        return textFieldPreparedSelection.m8167n(textLayoutResult, i3);
    }

    /* JADX INFO: renamed from: r */
    private final int m8169r(TextLayoutResult textLayoutResult, int i3) {
        while (i3 < this.initialValue.length()) {
            long jM22348C = textLayoutResult.m22348C(m8164e(i3));
            if (TextRange.m22390i(jM22348C) > i3) {
                return TextRange.m22390i(jM22348C);
            }
            i3++;
        }
        return this.initialValue.length();
    }

    /* JADX INFO: renamed from: s */
    static /* synthetic */ int m8170s(TextFieldPreparedSelection textFieldPreparedSelection, TextLayoutResult textLayoutResult, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i3 = TextRange.m22390i(textFieldPreparedSelection.selection);
        }
        return textFieldPreparedSelection.m8169r(textLayoutResult, i3);
    }

    /* JADX INFO: renamed from: u */
    private final int m8171u(TextLayoutResult textLayoutResult, int i3) {
        while (i3 > 0) {
            long jM22348C = textLayoutResult.m22348C(m8164e(i3));
            if (TextRange.m22395n(jM22348C) < i3) {
                return TextRange.m22395n(jM22348C);
            }
            i3--;
        }
        return 0;
    }

    /* JADX INFO: renamed from: v */
    static /* synthetic */ int m8172v(TextFieldPreparedSelection textFieldPreparedSelection, TextLayoutResult textLayoutResult, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i3 = TextRange.m22390i(textFieldPreparedSelection.selection);
        }
        return textFieldPreparedSelection.m8171u(textLayoutResult, i3);
    }

    /* JADX INFO: renamed from: y */
    private final boolean m8173y() {
        ResolvedTextDirection resolvedTextDirectionM22371y;
        TextLayoutResult textLayoutResult = this.textLayoutResult;
        return textLayoutResult == null || (resolvedTextDirectionM22371y = textLayoutResult.m22371y(TextRange.m22390i(this.selection))) == null || resolvedTextDirectionM22371y == ResolvedTextDirection.Ltr;
    }

    /* JADX INFO: renamed from: z */
    private final int m8174z(TextLayoutResult textLayoutResult, int i3) {
        int iM22390i = TextRange.m22390i(this.selection);
        if (Float.isNaN(this.textPreparedSelectionState.getCachedX())) {
            this.textPreparedSelectionState.m8206c(textLayoutResult.m22352e(iM22390i).m17496o());
        }
        int iM22363q = textLayoutResult.m22363q(iM22390i) + i3;
        if (iM22363q < 0) {
            return 0;
        }
        if (iM22363q >= textLayoutResult.m22361n()) {
            return this.text.length();
        }
        float fM22360m = textLayoutResult.m22360m(iM22363q) - 1;
        float cachedX = this.textPreparedSelectionState.getCachedX();
        return ((!m8173y() || cachedX < textLayoutResult.m22366t(iM22363q)) && (m8173y() || cachedX > textLayoutResult.m22365s(iM22363q))) ? textLayoutResult.m22370x(OffsetKt.m17475a(cachedX, fM22360m)) : textLayoutResult.m22362o(iM22363q, true);
    }

    /* JADX INFO: renamed from: B */
    public final TextFieldPreparedSelection m8175B() {
        if (this.textLayoutResult != null && this.text.length() > 0) {
            TextLayoutResult textLayoutResult = this.textLayoutResult;
            Intrinsics.m151741g(textLayoutResult);
            m8159X(m8174z(textLayoutResult, 1));
        }
        return this;
    }

    /* JADX INFO: renamed from: C */
    public final TextFieldPreparedSelection m8176C() {
        if (this.text.length() > 0) {
            m8159X(m8154A(1));
        }
        return this;
    }

    /* JADX INFO: renamed from: D */
    public final TextFieldPreparedSelection m8177D() {
        this.textPreparedSelectionState.m8205b();
        if (this.text.length() > 0) {
            if (m8173y()) {
                m8157I();
            } else {
                m8155F();
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: E */
    public final TextFieldPreparedSelection m8178E() {
        this.textPreparedSelectionState.m8205b();
        if (this.text.length() > 0) {
            if (m8173y()) {
                m8158K();
            } else {
                m8156H();
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: G */
    public final TextFieldPreparedSelection m8179G() {
        this.textPreparedSelectionState.m8205b();
        if (this.text.length() > 0) {
            int iM7221a = StringHelpersKt.m7221a(this.text, TextRange.m22392k(this.selection));
            if (iM7221a == TextRange.m22392k(this.selection) && iM7221a != this.text.length()) {
                iM7221a = StringHelpersKt.m7221a(this.text, iM7221a + 1);
            }
            m8159X(iM7221a);
        }
        return this;
    }

    /* JADX INFO: renamed from: J */
    public final TextFieldPreparedSelection m8180J() {
        this.textPreparedSelectionState.m8205b();
        if (this.text.length() > 0) {
            int iM7222b = StringHelpersKt.m7222b(this.text, TextRange.m22393l(this.selection));
            if (iM7222b == TextRange.m22393l(this.selection) && iM7222b != 0) {
                iM7222b = StringHelpersKt.m7222b(this.text, iM7222b - 1);
            }
            m8159X(iM7222b);
        }
        return this;
    }

    /* JADX INFO: renamed from: L */
    public final TextFieldPreparedSelection m8181L() {
        this.textPreparedSelectionState.m8205b();
        if (this.text.length() > 0) {
            if (m8173y()) {
                m8155F();
            } else {
                m8157I();
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: M */
    public final TextFieldPreparedSelection m8182M() {
        this.textPreparedSelectionState.m8205b();
        if (this.text.length() > 0) {
            if (m8173y()) {
                m8156H();
            } else {
                m8158K();
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: N */
    public final TextFieldPreparedSelection m8183N() {
        this.textPreparedSelectionState.m8205b();
        if (this.text.length() > 0) {
            m8159X(this.text.length());
        }
        return this;
    }

    /* JADX INFO: renamed from: O */
    public final TextFieldPreparedSelection m8184O() {
        this.textPreparedSelectionState.m8205b();
        if (this.text.length() > 0) {
            m8159X(0);
        }
        return this;
    }

    /* JADX INFO: renamed from: P */
    public final TextFieldPreparedSelection m8185P() {
        this.textPreparedSelectionState.m8205b();
        if (this.text.length() > 0) {
            m8159X(m8197j());
        }
        return this;
    }

    /* JADX INFO: renamed from: Q */
    public final TextFieldPreparedSelection m8186Q() {
        this.textPreparedSelectionState.m8205b();
        if (this.text.length() > 0) {
            if (m8173y()) {
                m8188S();
            } else {
                m8185P();
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: R */
    public final TextFieldPreparedSelection m8187R() {
        this.textPreparedSelectionState.m8205b();
        if (this.text.length() > 0) {
            if (m8173y()) {
                m8185P();
            } else {
                m8188S();
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: S */
    public final TextFieldPreparedSelection m8188S() {
        this.textPreparedSelectionState.m8205b();
        if (this.text.length() > 0) {
            m8159X(m8198m());
        }
        return this;
    }

    /* JADX INFO: renamed from: T */
    public final TextFieldPreparedSelection m8189T() {
        if (this.textLayoutResult != null && this.text.length() > 0) {
            TextLayoutResult textLayoutResult = this.textLayoutResult;
            Intrinsics.m151741g(textLayoutResult);
            m8159X(m8174z(textLayoutResult, -1));
        }
        return this;
    }

    /* JADX INFO: renamed from: U */
    public final TextFieldPreparedSelection m8190U() {
        if (this.text.length() > 0) {
            m8159X(m8154A(-1));
        }
        return this;
    }

    /* JADX INFO: renamed from: V */
    public final TextFieldPreparedSelection m8191V() {
        this.textPreparedSelectionState.m8205b();
        if (this.text.length() > 0) {
            this.selection = TextRangeKt.m22402b(0, this.text.length());
        }
        return this;
    }

    /* JADX INFO: renamed from: W */
    public final TextFieldPreparedSelection m8192W() {
        if (this.text.length() > 0) {
            this.selection = TextRangeKt.m22402b(TextRange.m22395n(this.initialValue.getSelection()), TextRange.m22390i(this.selection));
        }
        return this;
    }

    /* JADX INFO: renamed from: f */
    public final TextFieldPreparedSelection m8193f(Function1 or) {
        this.textPreparedSelectionState.m8205b();
        if (this.text.length() > 0) {
            if (TextRange.m22389h(this.selection)) {
                or.invoke(this);
            } else if (m8173y()) {
                m8159X(TextRange.m22393l(this.selection));
            } else {
                m8159X(TextRange.m22392k(this.selection));
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: g */
    public final TextFieldPreparedSelection m8194g(Function1 or) {
        this.textPreparedSelectionState.m8205b();
        if (this.text.length() > 0) {
            if (TextRange.m22389h(this.selection)) {
                or.invoke(this);
            } else if (m8173y()) {
                m8159X(TextRange.m22392k(this.selection));
            } else {
                m8159X(TextRange.m22393l(this.selection));
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: h */
    public final TextFieldPreparedSelection m8195h() {
        this.textPreparedSelectionState.m8205b();
        if (this.text.length() > 0) {
            m8159X(TextRange.m22390i(this.selection));
        }
        return this;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final TextFieldCharSequence getInitialValue() {
        return this.initialValue;
    }

    /* JADX INFO: renamed from: j */
    public final int m8197j() {
        TextLayoutResult textLayoutResult = this.textLayoutResult;
        return textLayoutResult != null ? m8166l(this, textLayoutResult, 0, 1, null) : this.text.length();
    }

    /* JADX INFO: renamed from: m */
    public final int m8198m() {
        TextLayoutResult textLayoutResult = this.textLayoutResult;
        if (textLayoutResult != null) {
            return m8168o(this, textLayoutResult, 0, 1, null);
        }
        return 0;
    }

    /* JADX INFO: renamed from: p */
    public final int m8199p() {
        return StringHelpers_androidKt.m7224a(this.text, TextRange.m22390i(this.selection));
    }

    /* JADX INFO: renamed from: q */
    public final int m8200q() {
        TextLayoutResult textLayoutResult = this.textLayoutResult;
        return textLayoutResult != null ? m8170s(this, textLayoutResult, 0, 1, null) : this.text.length();
    }

    /* JADX INFO: renamed from: t */
    public final int m8201t() {
        return StringHelpers_androidKt.m7225b(this.text, TextRange.m22390i(this.selection));
    }

    /* JADX INFO: renamed from: w */
    public final int m8202w() {
        TextLayoutResult textLayoutResult = this.textLayoutResult;
        if (textLayoutResult != null) {
            return m8172v(this, textLayoutResult, 0, 1, null);
        }
        return 0;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final long getSelection() {
        return this.selection;
    }
}
