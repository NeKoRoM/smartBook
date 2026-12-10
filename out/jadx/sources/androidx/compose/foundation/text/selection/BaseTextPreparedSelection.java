package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.StringHelpersKt;
import androidx.compose.foundation.text.StringHelpers_androidKt;
import androidx.compose.foundation.text.selection.BaseTextPreparedSelection;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.text.AnnotatedString;
import androidx.compose.p005ui.text.TextLayoutResult;
import androidx.compose.p005ui.text.TextRange;
import androidx.compose.p005ui.text.TextRangeKt;
import androidx.compose.p005ui.text.input.OffsetMapping;
import androidx.compose.p005ui.text.style.ResolvedTextDirection;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0010\u000e\n\u0002\b\u0006\b \u0018\u0000 e*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u00020\u0002:\u0001fB1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0010J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001e\u0010\u0019\u001a\u00020\u0017*\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0082\u0010¢\u0006\u0004\b\u0019\u0010\u001aJ\u001e\u0010\u001b\u001a\u00020\u0017*\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0082\u0010¢\u0006\u0004\b\u001b\u0010\u001aJ\u001d\u0010\u001c\u001a\u00020\u0017*\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ\u001d\u0010\u001d\u001a\u00020\u0017*\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001d\u0010\u001aJ\u001b\u0010\u001f\u001a\u00020\u0017*\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001f\u0010\u001aJ\u000f\u0010 \u001a\u00020\u0017H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\"\u0010!J\u000f\u0010#\u001a\u00020\u0017H\u0002¢\u0006\u0004\b#\u0010!J\u0017\u0010%\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u0017H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010\u0001\u001a\u00020'2\u0006\u0010$\u001a\u00020\u0017H\u0004¢\u0006\u0004\b\u0001\u0010(J\u001f\u0010+\u001a\u00020'2\u0006\u0010)\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\u0017H\u0004¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00028\u0000¢\u0006\u0004\b-\u0010\u0010J\r\u0010.\u001a\u00028\u0000¢\u0006\u0004\b.\u0010\u0010J\r\u0010/\u001a\u00028\u0000¢\u0006\u0004\b/\u0010\u0010J\r\u00100\u001a\u00028\u0000¢\u0006\u0004\b0\u0010\u0010J&\u00104\u001a\u00028\u00002\u0017\u00103\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020'01¢\u0006\u0002\b2¢\u0006\u0004\b4\u00105J&\u00106\u001a\u00028\u00002\u0017\u00103\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020'01¢\u0006\u0002\b2¢\u0006\u0004\b6\u00105J\r\u00107\u001a\u00020\u0017¢\u0006\u0004\b7\u0010!J\r\u00108\u001a\u00020\u0017¢\u0006\u0004\b8\u0010!J\r\u00109\u001a\u00028\u0000¢\u0006\u0004\b9\u0010\u0010J\r\u0010:\u001a\u00028\u0000¢\u0006\u0004\b:\u0010\u0010J\r\u0010;\u001a\u00028\u0000¢\u0006\u0004\b;\u0010\u0010J\r\u0010<\u001a\u00028\u0000¢\u0006\u0004\b<\u0010\u0010J\u000f\u0010=\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b?\u0010>J\r\u0010@\u001a\u00028\u0000¢\u0006\u0004\b@\u0010\u0010J\r\u0010A\u001a\u00028\u0000¢\u0006\u0004\bA\u0010\u0010J\r\u0010B\u001a\u00028\u0000¢\u0006\u0004\bB\u0010\u0010J\r\u0010C\u001a\u00028\u0000¢\u0006\u0004\bC\u0010\u0010J\u000f\u0010D\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\bD\u0010>J\r\u0010E\u001a\u00028\u0000¢\u0006\u0004\bE\u0010\u0010J\u000f\u0010F\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\bF\u0010>J\r\u0010G\u001a\u00028\u0000¢\u0006\u0004\bG\u0010\u0010J\r\u0010H\u001a\u00028\u0000¢\u0006\u0004\bH\u0010\u0010J\r\u0010I\u001a\u00028\u0000¢\u0006\u0004\bI\u0010\u0010J\r\u0010J\u001a\u00028\u0000¢\u0006\u0004\bJ\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010K\u001a\u0004\bL\u0010MR\u001d\u0010\u0006\u001a\u00020\u00058\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b4\u0010<\u001a\u0004\bN\u0010OR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b6\u0010P\u001a\u0004\bQ\u0010RR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b.\u0010S\u001a\u0004\bT\u0010UR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR(\u0010]\u001a\u00020\u00058\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bF\u0010<\u001a\u0004\bZ\u0010O\"\u0004\b[\u0010\\R\"\u0010`\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010K\u001a\u0004\bV\u0010M\"\u0004\b^\u0010_R\u0014\u0010d\u001a\u00020a8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bb\u0010c\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006g"}, m150671d2 = {"Landroidx/compose/foundation/text/selection/BaseTextPreparedSelection;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "Landroidx/compose/ui/text/AnnotatedString;", "originalText", "Landroidx/compose/ui/text/TextRange;", "originalSelection", "Landroidx/compose/ui/text/TextLayoutResult;", "layoutResult", "Landroidx/compose/ui/text/input/OffsetMapping;", "offsetMapping", "Landroidx/compose/foundation/text/selection/TextPreparedSelectionState;", "state", "<init>", "(Landroidx/compose/ui/text/AnnotatedString;JLandroidx/compose/ui/text/TextLayoutResult;Landroidx/compose/ui/text/input/OffsetMapping;Landroidx/compose/foundation/text/selection/TextPreparedSelectionState;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "F", "()Landroidx/compose/foundation/text/selection/BaseTextPreparedSelection;", "C", "E", "H", "", "x", "()Z", "", "currentOffset", C13832nb.f102296q, "(Landroidx/compose/ui/text/TextLayoutResult;I)I", "r", "j", "g", "linesAmount", "y", "V", "()I", "X", "W", "offset", "a", "(I)I", "", "(I)V", "start", TtmlNode.END, "U", "(II)V", "R", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "A", "I", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "or", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/text/selection/BaseTextPreparedSelection;", "c", CampaignEx.JSON_KEY_AD_Q, "l", "L", "K", "B", "J", "m", "()Ljava/lang/Integer;", "t", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "D", "Q", "z", "i", "P", "f", "M", "N", "O", "S", "Landroidx/compose/ui/text/AnnotatedString;", "getOriginalText", "()Landroidx/compose/ui/text/AnnotatedString;", "getOriginalSelection-d9O1mEE", "()J", "Landroidx/compose/ui/text/TextLayoutResult;", "getLayoutResult", "()Landroidx/compose/ui/text/TextLayoutResult;", "Landroidx/compose/ui/text/input/OffsetMapping;", TtmlNode.TAG_P, "()Landroidx/compose/ui/text/input/OffsetMapping;", "e", "Landroidx/compose/foundation/text/selection/TextPreparedSelectionState;", "v", "()Landroidx/compose/foundation/text/selection/TextPreparedSelectionState;", "u", "setSelection-5zc-tL8", "(J)V", "selection", "setAnnotatedString", "(Landroidx/compose/ui/text/AnnotatedString;)V", "annotatedString", "", "w", "()Ljava/lang/String;", "text", "h", "Companion", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class BaseTextPreparedSelection<T extends BaseTextPreparedSelection<T>> {

    /* JADX INFO: renamed from: i */
    public static final int f11531i = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final AnnotatedString originalText;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final long originalSelection;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final TextLayoutResult layoutResult;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final OffsetMapping offsetMapping;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final TextPreparedSelectionState state;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private long selection;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private AnnotatedString annotatedString;

    private BaseTextPreparedSelection(AnnotatedString annotatedString, long j3, TextLayoutResult textLayoutResult, OffsetMapping offsetMapping, TextPreparedSelectionState textPreparedSelectionState) {
        this.originalText = annotatedString;
        this.originalSelection = j3;
        this.layoutResult = textLayoutResult;
        this.offsetMapping = offsetMapping;
        this.state = textPreparedSelectionState;
        this.selection = j3;
        this.annotatedString = annotatedString;
    }

    public /* synthetic */ BaseTextPreparedSelection(AnnotatedString annotatedString, long j3, TextLayoutResult textLayoutResult, OffsetMapping offsetMapping, TextPreparedSelectionState textPreparedSelectionState, DefaultConstructorMarker defaultConstructorMarker) {
        this(annotatedString, j3, textLayoutResult, offsetMapping, textPreparedSelectionState);
    }

    /* JADX INFO: renamed from: C */
    private final BaseTextPreparedSelection m8532C() {
        int iM8573l;
        getState().m9019b();
        if (m8580w().length() > 0 && (iM8573l = m8573l()) != -1) {
            m8565T(iM8573l);
        }
        Intrinsics.m151742h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    /* JADX INFO: renamed from: E */
    private final BaseTextPreparedSelection m8533E() {
        Integer numM8574m;
        getState().m9019b();
        if (m8580w().length() > 0 && (numM8574m = m8574m()) != null) {
            m8565T(numM8574m.intValue());
        }
        Intrinsics.m151742h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    /* JADX INFO: renamed from: F */
    private final BaseTextPreparedSelection m8534F() {
        int iM8576q;
        getState().m9019b();
        if (m8580w().length() > 0 && (iM8576q = m8576q()) != -1) {
            m8565T(iM8576q);
        }
        Intrinsics.m151742h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    /* JADX INFO: renamed from: H */
    private final BaseTextPreparedSelection m8535H() {
        Integer numM8577t;
        getState().m9019b();
        if (m8580w().length() > 0 && (numM8577t = m8577t()) != null) {
            m8565T(numM8577t.intValue());
        }
        Intrinsics.m151742h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    /* JADX INFO: renamed from: V */
    private final int m8536V() {
        return this.offsetMapping.mo7407b(TextRange.m22390i(this.selection));
    }

    /* JADX INFO: renamed from: W */
    private final int m8537W() {
        return this.offsetMapping.mo7407b(TextRange.m22392k(this.selection));
    }

    /* JADX INFO: renamed from: X */
    private final int m8538X() {
        return this.offsetMapping.mo7407b(TextRange.m22393l(this.selection));
    }

    /* JADX INFO: renamed from: a */
    private final int m8539a(int offset) {
        return RangesKt.m151907h(offset, m8580w().length() - 1);
    }

    /* JADX INFO: renamed from: g */
    private final int m8540g(TextLayoutResult textLayoutResult, int i3) {
        return this.offsetMapping.mo7406a(textLayoutResult.m22362o(textLayoutResult.m22363q(i3), true));
    }

    /* JADX INFO: renamed from: h */
    static /* synthetic */ int m8541h(BaseTextPreparedSelection baseTextPreparedSelection, TextLayoutResult textLayoutResult, int i3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLineEndByOffsetForLayout");
        }
        if ((i4 & 1) != 0) {
            i3 = baseTextPreparedSelection.m8537W();
        }
        return baseTextPreparedSelection.m8540g(textLayoutResult, i3);
    }

    /* JADX INFO: renamed from: j */
    private final int m8542j(TextLayoutResult textLayoutResult, int i3) {
        return this.offsetMapping.mo7406a(textLayoutResult.m22367u(textLayoutResult.m22363q(i3)));
    }

    /* JADX INFO: renamed from: k */
    static /* synthetic */ int m8543k(BaseTextPreparedSelection baseTextPreparedSelection, TextLayoutResult textLayoutResult, int i3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLineStartByOffsetForLayout");
        }
        if ((i4 & 1) != 0) {
            i3 = baseTextPreparedSelection.m8538X();
        }
        return baseTextPreparedSelection.m8542j(textLayoutResult, i3);
    }

    /* JADX INFO: renamed from: n */
    private final int m8544n(TextLayoutResult textLayoutResult, int i3) {
        while (i3 < this.originalText.length()) {
            long jM22348C = textLayoutResult.m22348C(m8539a(i3));
            if (TextRange.m22390i(jM22348C) > i3) {
                return this.offsetMapping.mo7406a(TextRange.m22390i(jM22348C));
            }
            i3++;
        }
        return this.originalText.length();
    }

    /* JADX INFO: renamed from: o */
    static /* synthetic */ int m8545o(BaseTextPreparedSelection baseTextPreparedSelection, TextLayoutResult textLayoutResult, int i3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getNextWordOffsetForLayout");
        }
        if ((i4 & 1) != 0) {
            i3 = baseTextPreparedSelection.m8536V();
        }
        return baseTextPreparedSelection.m8544n(textLayoutResult, i3);
    }

    /* JADX INFO: renamed from: r */
    private final int m8546r(TextLayoutResult textLayoutResult, int i3) {
        while (i3 > 0) {
            long jM22348C = textLayoutResult.m22348C(m8539a(i3));
            if (TextRange.m22395n(jM22348C) < i3) {
                return this.offsetMapping.mo7406a(TextRange.m22395n(jM22348C));
            }
            i3--;
        }
        return 0;
    }

    /* JADX INFO: renamed from: s */
    static /* synthetic */ int m8547s(BaseTextPreparedSelection baseTextPreparedSelection, TextLayoutResult textLayoutResult, int i3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPrevWordOffset");
        }
        if ((i4 & 1) != 0) {
            i3 = baseTextPreparedSelection.m8536V();
        }
        return baseTextPreparedSelection.m8546r(textLayoutResult, i3);
    }

    /* JADX INFO: renamed from: x */
    private final boolean m8548x() {
        TextLayoutResult textLayoutResult = this.layoutResult;
        return (textLayoutResult != null ? textLayoutResult.m22371y(m8536V()) : null) != ResolvedTextDirection.Rtl;
    }

    /* JADX INFO: renamed from: y */
    private final int m8549y(TextLayoutResult textLayoutResult, int i3) {
        int iM8536V = m8536V();
        if (this.state.getCachedX() == null) {
            this.state.m9020c(Float.valueOf(textLayoutResult.m22352e(iM8536V).m17496o()));
        }
        int iM22363q = textLayoutResult.m22363q(iM8536V) + i3;
        if (iM22363q < 0) {
            return 0;
        }
        if (iM22363q >= textLayoutResult.m22361n()) {
            return m8580w().length();
        }
        float fM22360m = textLayoutResult.m22360m(iM22363q) - 1;
        Float cachedX = this.state.getCachedX();
        Intrinsics.m151741g(cachedX);
        float fFloatValue = cachedX.floatValue();
        if ((m8548x() && fFloatValue >= textLayoutResult.m22366t(iM22363q)) || (!m8548x() && fFloatValue <= textLayoutResult.m22365s(iM22363q))) {
            return textLayoutResult.m22362o(iM22363q, true);
        }
        return this.offsetMapping.mo7406a(textLayoutResult.m22370x(OffsetKt.m17475a(cachedX.floatValue(), fM22360m)));
    }

    /* JADX INFO: renamed from: A */
    public final BaseTextPreparedSelection m8550A() {
        getState().m9019b();
        if (m8580w().length() > 0) {
            if (m8548x()) {
                m8534F();
            } else {
                m8532C();
            }
        }
        Intrinsics.m151742h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    /* JADX INFO: renamed from: B */
    public final BaseTextPreparedSelection m8551B() {
        getState().m9019b();
        if (m8580w().length() > 0) {
            if (m8548x()) {
                m8535H();
            } else {
                m8533E();
            }
        }
        Intrinsics.m151742h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    /* JADX INFO: renamed from: D */
    public final BaseTextPreparedSelection m8552D() {
        getState().m9019b();
        if (m8580w().length() > 0) {
            int iM7221a = StringHelpersKt.m7221a(m8580w(), TextRange.m22392k(this.selection));
            if (iM7221a == TextRange.m22392k(this.selection) && iM7221a != m8580w().length()) {
                iM7221a = StringHelpersKt.m7221a(m8580w(), iM7221a + 1);
            }
            m8565T(iM7221a);
        }
        Intrinsics.m151742h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    /* JADX INFO: renamed from: G */
    public final BaseTextPreparedSelection m8553G() {
        getState().m9019b();
        if (m8580w().length() > 0) {
            int iM7222b = StringHelpersKt.m7222b(m8580w(), TextRange.m22393l(this.selection));
            if (iM7222b == TextRange.m22393l(this.selection) && iM7222b != 0) {
                iM7222b = StringHelpersKt.m7222b(m8580w(), iM7222b - 1);
            }
            m8565T(iM7222b);
        }
        Intrinsics.m151742h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    /* JADX INFO: renamed from: I */
    public final BaseTextPreparedSelection m8554I() {
        getState().m9019b();
        if (m8580w().length() > 0) {
            if (m8548x()) {
                m8532C();
            } else {
                m8534F();
            }
        }
        Intrinsics.m151742h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    /* JADX INFO: renamed from: J */
    public final BaseTextPreparedSelection m8555J() {
        getState().m9019b();
        if (m8580w().length() > 0) {
            if (m8548x()) {
                m8533E();
            } else {
                m8535H();
            }
        }
        Intrinsics.m151742h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    /* JADX INFO: renamed from: K */
    public final BaseTextPreparedSelection m8556K() {
        getState().m9019b();
        if (m8580w().length() > 0) {
            m8565T(m8580w().length());
        }
        Intrinsics.m151742h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    /* JADX INFO: renamed from: L */
    public final BaseTextPreparedSelection m8557L() {
        getState().m9019b();
        if (m8580w().length() > 0) {
            m8565T(0);
        }
        Intrinsics.m151742h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    /* JADX INFO: renamed from: M */
    public final BaseTextPreparedSelection m8558M() {
        Integer numM8571f;
        getState().m9019b();
        if (m8580w().length() > 0 && (numM8571f = m8571f()) != null) {
            m8565T(numM8571f.intValue());
        }
        Intrinsics.m151742h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    /* JADX INFO: renamed from: N */
    public final BaseTextPreparedSelection m8559N() {
        getState().m9019b();
        if (m8580w().length() > 0) {
            if (m8548x()) {
                m8561P();
            } else {
                m8558M();
            }
        }
        Intrinsics.m151742h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    /* JADX INFO: renamed from: O */
    public final BaseTextPreparedSelection m8560O() {
        getState().m9019b();
        if (m8580w().length() > 0) {
            if (m8548x()) {
                m8558M();
            } else {
                m8561P();
            }
        }
        Intrinsics.m151742h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    /* JADX INFO: renamed from: P */
    public final BaseTextPreparedSelection m8561P() {
        Integer numM8572i;
        getState().m9019b();
        if (m8580w().length() > 0 && (numM8572i = m8572i()) != null) {
            m8565T(numM8572i.intValue());
        }
        Intrinsics.m151742h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    /* JADX INFO: renamed from: Q */
    public final BaseTextPreparedSelection m8562Q() {
        TextLayoutResult textLayoutResult;
        if (m8580w().length() > 0 && (textLayoutResult = this.layoutResult) != null) {
            m8565T(m8549y(textLayoutResult, -1));
        }
        Intrinsics.m151742h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    /* JADX INFO: renamed from: R */
    public final BaseTextPreparedSelection m8563R() {
        getState().m9019b();
        if (m8580w().length() > 0) {
            m8566U(0, m8580w().length());
        }
        Intrinsics.m151742h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    /* JADX INFO: renamed from: S */
    public final BaseTextPreparedSelection m8564S() {
        if (m8580w().length() > 0) {
            this.selection = TextRangeKt.m22402b(TextRange.m22395n(this.originalSelection), TextRange.m22390i(this.selection));
        }
        Intrinsics.m151742h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    /* JADX INFO: renamed from: T */
    protected final void m8565T(int offset) {
        m8566U(offset, offset);
    }

    /* JADX INFO: renamed from: U */
    protected final void m8566U(int start, int end) {
        this.selection = TextRangeKt.m22402b(start, end);
    }

    /* JADX INFO: renamed from: b */
    public final BaseTextPreparedSelection m8567b(Function1 or) {
        getState().m9019b();
        if (m8580w().length() > 0) {
            if (TextRange.m22389h(this.selection)) {
                Intrinsics.m151742h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection.collapseLeftOr$lambda$4");
                or.invoke(this);
            } else if (m8548x()) {
                m8565T(TextRange.m22393l(this.selection));
            } else {
                m8565T(TextRange.m22392k(this.selection));
            }
        }
        Intrinsics.m151742h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final BaseTextPreparedSelection m8568c(Function1 or) {
        getState().m9019b();
        if (m8580w().length() > 0) {
            if (TextRange.m22389h(this.selection)) {
                Intrinsics.m151742h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection.collapseRightOr$lambda$5");
                or.invoke(this);
            } else if (m8548x()) {
                m8565T(TextRange.m22392k(this.selection));
            } else {
                m8565T(TextRange.m22393l(this.selection));
            }
        }
        Intrinsics.m151742h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final BaseTextPreparedSelection m8569d() {
        getState().m9019b();
        if (m8580w().length() > 0) {
            m8565T(TextRange.m22390i(this.selection));
        }
        Intrinsics.m151742h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final AnnotatedString getAnnotatedString() {
        return this.annotatedString;
    }

    /* JADX INFO: renamed from: f */
    public final Integer m8571f() {
        TextLayoutResult textLayoutResult = this.layoutResult;
        if (textLayoutResult != null) {
            return Integer.valueOf(m8541h(this, textLayoutResult, 0, 1, null));
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final Integer m8572i() {
        TextLayoutResult textLayoutResult = this.layoutResult;
        if (textLayoutResult != null) {
            return Integer.valueOf(m8543k(this, textLayoutResult, 0, 1, null));
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public final int m8573l() {
        return StringHelpers_androidKt.m7224a(this.annotatedString.getText(), TextRange.m22390i(this.selection));
    }

    /* JADX INFO: renamed from: m */
    public final Integer m8574m() {
        TextLayoutResult textLayoutResult = this.layoutResult;
        if (textLayoutResult != null) {
            return Integer.valueOf(m8545o(this, textLayoutResult, 0, 1, null));
        }
        return null;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final OffsetMapping getOffsetMapping() {
        return this.offsetMapping;
    }

    /* JADX INFO: renamed from: q */
    public final int m8576q() {
        return StringHelpers_androidKt.m7225b(this.annotatedString.getText(), TextRange.m22390i(this.selection));
    }

    /* JADX INFO: renamed from: t */
    public final Integer m8577t() {
        TextLayoutResult textLayoutResult = this.layoutResult;
        if (textLayoutResult != null) {
            return Integer.valueOf(m8547s(this, textLayoutResult, 0, 1, null));
        }
        return null;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final long getSelection() {
        return this.selection;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final TextPreparedSelectionState getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: w */
    public final String m8580w() {
        return this.annotatedString.getText();
    }

    /* JADX INFO: renamed from: z */
    public final BaseTextPreparedSelection m8581z() {
        TextLayoutResult textLayoutResult;
        if (m8580w().length() > 0 && (textLayoutResult = this.layoutResult) != null) {
            m8565T(m8549y(textLayoutResult, 1));
        }
        Intrinsics.m151742h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }
}
