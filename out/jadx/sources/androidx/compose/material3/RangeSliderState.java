package androidx.compose.material3;

import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred
@ExperimentalMaterial3Api
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0014\n\u0002\b.\b\u0007\u0018\u00002\u00020\u0001BG\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0013\u0010\u0014J*\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0017H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R*\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b\u001e\u0010%R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R+\u00100\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-\"\u0004\b.\u0010/R+\u00103\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b1\u0010,\u001a\u0004\b!\u0010-\"\u0004\b2\u0010/R0\u0010;\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\b\u0018\u0001048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001a\u0010A\u001a\u00020<8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R+\u0010E\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u00028@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bB\u0010,\u001a\u0004\bC\u0010-\"\u0004\bD\u0010/R+\u0010I\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u00028@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bF\u0010,\u001a\u0004\bG\u0010-\"\u0004\bH\u0010/R+\u0010L\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u00028@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bJ\u0010,\u001a\u0004\bB\u0010-\"\u0004\bK\u0010/R+\u0010R\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u00058@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010 \"\u0004\bP\u0010QR+\u0010U\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u00028@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b7\u0010,\u001a\u0004\bS\u0010-\"\u0004\bT\u0010/R+\u0010X\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u00028@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b#\u0010,\u001a\u0004\bV\u0010-\"\u0004\bW\u0010/R+\u0010^\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020\u000e8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bV\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R&\u0010_\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bS\u00106\u001a\u0004\bF\u00108R+\u0010\u0016\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b`\u0010,\u001a\u0004\bJ\u0010-\"\u0004\ba\u0010/R+\u0010\u0015\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bG\u0010,\u001a\u0004\bM\u0010-\"\u0004\bb\u0010/R$\u0010\u0003\u001a\u00020\u00022\u0006\u0010c\u001a\u00020\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b&\u0010-\"\u0004\bd\u0010/R$\u0010\u0004\u001a\u00020\u00022\u0006\u0010c\u001a\u00020\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010-\"\u0004\be\u0010/R\u0014\u0010f\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b5\u0010-R\u0014\u0010g\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b1\u0010-R\u0014\u0010h\u001a\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b`\u0010 R\u0014\u0010i\u001a\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b=\u0010 \u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006j"}, m150671d2 = {"Landroidx/compose/material3/RangeSliderState;", "", "", "activeRangeStart", "activeRangeEnd", "", "steps", "Lkotlin/Function0;", "", "onValueChangeFinished", "Lkotlin/ranges/ClosedFloatingPointRange;", "valueRange", "<init>", "(FFILkotlin/jvm/functions/Function0;Lkotlin/ranges/ClosedFloatingPointRange;)V", "", "isStart", "offset", "x", "(ZF)V", "P", "()V", "minPx", "maxPx", "Landroidx/compose/material3/SliderRange;", "z", "(FFJ)J", "userValue", "y", "(FFF)F", "a", "I", "r", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function0;", "m", "()Lkotlin/jvm/functions/Function0;", "(Lkotlin/jvm/functions/Function0;)V", "c", "Lkotlin/ranges/ClosedFloatingPointRange;", "v", "()Lkotlin/ranges/ClosedFloatingPointRange;", "<set-?>", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/runtime/MutableFloatState;", "()F", "D", "(F)V", "activeRangeStartState", "e", "B", "activeRangeEndState", "Lkotlin/Function1;", "f", "Lkotlin/jvm/functions/Function1;", "l", "()Lkotlin/jvm/functions/Function1;", "H", "(Lkotlin/jvm/functions/Function1;)V", "onValueChange", "", "g", "[F", "s", "()[F", "tickFractions", "h", "u", "O", "trackHeight", "i", CampaignEx.JSON_KEY_AD_Q, "M", "startThumbWidth", "j", "E", "endThumbWidth", CampaignEx.JSON_KEY_AD_K, "Landroidx/compose/runtime/MutableIntState;", "t", "N", "(I)V", "totalWidth", "o", "K", "rawOffsetStart", C13832nb.f102296q, "J", "rawOffsetEnd", "Landroidx/compose/runtime/MutableState;", "w", "()Z", "L", "(Z)V", "isRtl", "gestureEndAction", TtmlNode.TAG_P, "F", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "newVal", "C", "A", "coercedActiveRangeStartAsFraction", "coercedActiveRangeEndAsFraction", "startSteps", "endSteps", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class RangeSliderState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int steps;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private Function0 onValueChangeFinished;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ClosedFloatingPointRange valueRange;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final MutableFloatState activeRangeStartState;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final MutableFloatState activeRangeEndState;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private Function1 onValueChange;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final float[] tickFractions;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final MutableFloatState trackHeight = PrimitiveSnapshotStateKt.m15370a(0.0f);

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final MutableFloatState startThumbWidth = PrimitiveSnapshotStateKt.m15370a(0.0f);

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final MutableFloatState endThumbWidth = PrimitiveSnapshotStateKt.m15370a(0.0f);

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final MutableIntState totalWidth = SnapshotIntStateKt.m15798a(0);

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final MutableFloatState rawOffsetStart = PrimitiveSnapshotStateKt.m15370a(0.0f);

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final MutableFloatState rawOffsetEnd = PrimitiveSnapshotStateKt.m15370a(0.0f);

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final MutableState isRtl = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.FALSE, null, 2, null);

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final Function1 gestureEndAction = new Function1<Boolean, Unit>() { // from class: androidx.compose.material3.RangeSliderState$gestureEndAction$1
        {
            super(1);
        }

        /* JADX INFO: renamed from: b */
        public final void m12519b(boolean z2) {
            Function0 onValueChangeFinished = this.f19699g.getOnValueChangeFinished();
            if (onValueChangeFinished != null) {
                onValueChangeFinished.invoke();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m12519b(((Boolean) obj).booleanValue());
            return Unit.f175455a;
        }
    };

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final MutableFloatState maxPx = PrimitiveSnapshotStateKt.m15370a(0.0f);

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final MutableFloatState minPx = PrimitiveSnapshotStateKt.m15370a(0.0f);

    public RangeSliderState(float f3, float f4, int i3, Function0 function0, ClosedFloatingPointRange closedFloatingPointRange) {
        this.steps = i3;
        this.onValueChangeFinished = function0;
        this.valueRange = closedFloatingPointRange;
        this.activeRangeStartState = PrimitiveSnapshotStateKt.m15370a(f3);
        this.activeRangeEndState = PrimitiveSnapshotStateKt.m15370a(f4);
        this.tickFractions = SliderKt.m12762G(i3);
    }

    /* JADX INFO: renamed from: B */
    private final void m12477B(float f3) {
        this.activeRangeEndState.mo15325o(f3);
    }

    /* JADX INFO: renamed from: D */
    private final void m12478D(float f3) {
        this.activeRangeStartState.mo15325o(f3);
    }

    /* JADX INFO: renamed from: F */
    private final void m12479F(float f3) {
        this.maxPx.mo15325o(f3);
    }

    /* JADX INFO: renamed from: G */
    private final void m12480G(float f3) {
        this.minPx.mo15325o(f3);
    }

    /* JADX INFO: renamed from: b */
    private final float m12481b() {
        return this.activeRangeEndState.mo15227c();
    }

    /* JADX INFO: renamed from: d */
    private final float m12482d() {
        return this.activeRangeStartState.mo15227c();
    }

    /* JADX INFO: renamed from: j */
    private final float m12483j() {
        return this.maxPx.mo15227c();
    }

    /* JADX INFO: renamed from: k */
    private final float m12484k() {
        return this.minPx.mo15227c();
    }

    /* JADX INFO: renamed from: y */
    private final float m12485y(float minPx, float maxPx, float userValue) {
        return SliderKt.m12757B(((Number) this.valueRange.getStart()).floatValue(), ((Number) this.valueRange.getEndInclusive()).floatValue(), userValue, minPx, maxPx);
    }

    /* JADX INFO: renamed from: z */
    private final long m12486z(float minPx, float maxPx, long offset) {
        return SliderKt.m12758C(minPx, maxPx, offset, ((Number) this.valueRange.getStart()).floatValue(), ((Number) this.valueRange.getEndInclusive()).floatValue());
    }

    /* JADX INFO: renamed from: A */
    public final void m12487A(float f3) {
        m12477B(SliderKt.m12761F(RangesKt.m151911l(f3, m12500c(), ((Number) this.valueRange.getEndInclusive()).floatValue()), this.tickFractions, ((Number) this.valueRange.getStart()).floatValue(), ((Number) this.valueRange.getEndInclusive()).floatValue()));
    }

    /* JADX INFO: renamed from: C */
    public final void m12488C(float f3) {
        m12478D(SliderKt.m12761F(RangesKt.m151911l(f3, ((Number) this.valueRange.getStart()).floatValue(), m12499a()), this.tickFractions, ((Number) this.valueRange.getStart()).floatValue(), ((Number) this.valueRange.getEndInclusive()).floatValue()));
    }

    /* JADX INFO: renamed from: E */
    public final void m12489E(float f3) {
        this.endThumbWidth.mo15325o(f3);
    }

    /* JADX INFO: renamed from: H */
    public final void m12490H(Function1 function1) {
        this.onValueChange = function1;
    }

    /* JADX INFO: renamed from: I */
    public final void m12491I(Function0 function0) {
        this.onValueChangeFinished = function0;
    }

    /* JADX INFO: renamed from: J */
    public final void m12492J(float f3) {
        this.rawOffsetEnd.mo15325o(f3);
    }

    /* JADX INFO: renamed from: K */
    public final void m12493K(float f3) {
        this.rawOffsetStart.mo15325o(f3);
    }

    /* JADX INFO: renamed from: L */
    public final void m12494L(boolean z2) {
        this.isRtl.setValue(Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: M */
    public final void m12495M(float f3) {
        this.startThumbWidth.mo15325o(f3);
    }

    /* JADX INFO: renamed from: N */
    public final void m12496N(int i3) {
        this.totalWidth.mo15326a(i3);
    }

    /* JADX INFO: renamed from: O */
    public final void m12497O(float f3) {
        this.trackHeight.mo15325o(f3);
    }

    /* JADX INFO: renamed from: P */
    public final void m12498P() {
        float f3 = 2;
        float fMax = Math.max(m12514t() - (m12504h() / f3), 0.0f);
        float fMin = Math.min(m12511q() / f3, fMax);
        if (m12484k() == fMin && m12483j() == fMax) {
            return;
        }
        m12480G(fMin);
        m12479F(fMax);
        m12493K(m12485y(m12484k(), m12483j(), m12500c()));
        m12492J(m12485y(m12484k(), m12483j(), m12499a()));
    }

    /* JADX INFO: renamed from: a */
    public final float m12499a() {
        return m12481b();
    }

    /* JADX INFO: renamed from: c */
    public final float m12500c() {
        return m12482d();
    }

    /* JADX INFO: renamed from: e */
    public final float m12501e() {
        return SliderKt.m12784v(((Number) this.valueRange.getStart()).floatValue(), ((Number) this.valueRange.getEndInclusive()).floatValue(), m12499a());
    }

    /* JADX INFO: renamed from: f */
    public final float m12502f() {
        return SliderKt.m12784v(((Number) this.valueRange.getStart()).floatValue(), ((Number) this.valueRange.getEndInclusive()).floatValue(), m12500c());
    }

    /* JADX INFO: renamed from: g */
    public final int m12503g() {
        return (int) Math.floor(this.steps * (1.0f - m12502f()));
    }

    /* JADX INFO: renamed from: h */
    public final float m12504h() {
        return this.endThumbWidth.mo15227c();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Function1 getGestureEndAction() {
        return this.gestureEndAction;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final Function1 getOnValueChange() {
        return this.onValueChange;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final Function0 getOnValueChangeFinished() {
        return this.onValueChangeFinished;
    }

    /* JADX INFO: renamed from: n */
    public final float m12508n() {
        return this.rawOffsetEnd.mo15227c();
    }

    /* JADX INFO: renamed from: o */
    public final float m12509o() {
        return this.rawOffsetStart.mo15227c();
    }

    /* JADX INFO: renamed from: p */
    public final int m12510p() {
        return (int) Math.floor(this.steps * m12501e());
    }

    /* JADX INFO: renamed from: q */
    public final float m12511q() {
        return this.startThumbWidth.mo15227c();
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final int getSteps() {
        return this.steps;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final float[] getTickFractions() {
        return this.tickFractions;
    }

    /* JADX INFO: renamed from: t */
    public final int m12514t() {
        return this.totalWidth.getIntValue();
    }

    /* JADX INFO: renamed from: u */
    public final float m12515u() {
        return this.trackHeight.mo15227c();
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final ClosedFloatingPointRange getValueRange() {
        return this.valueRange;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m12517w() {
        return ((Boolean) this.isRtl.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: x */
    public final void m12518x(boolean isStart, float offset) {
        long jM12771i;
        if (isStart) {
            m12493K(m12509o() + offset);
            m12492J(m12485y(m12484k(), m12483j(), m12499a()));
            float fM12508n = m12508n();
            jM12771i = SliderKt.m12771i(SliderKt.m12761F(RangesKt.m151911l(m12509o(), m12484k(), fM12508n), this.tickFractions, m12484k(), m12483j()), fM12508n);
        } else {
            m12492J(m12508n() + offset);
            m12493K(m12485y(m12484k(), m12483j(), m12500c()));
            float fM12509o = m12509o();
            jM12771i = SliderKt.m12771i(fM12509o, SliderKt.m12761F(RangesKt.m151911l(m12508n(), fM12509o, m12483j()), this.tickFractions, m12484k(), m12483j()));
        }
        long jM12486z = m12486z(m12484k(), m12483j(), jM12771i);
        if (SliderRange.m12840e(jM12486z, SliderKt.m12771i(m12500c(), m12499a()))) {
            return;
        }
        Function1 function1 = this.onValueChange;
        if (function1 == null) {
            m12488C(SliderRange.m12842g(jM12486z));
            m12487A(SliderRange.m12841f(jM12486z));
        } else if (function1 != null) {
            function1.invoke(SliderRange.m12837b(jM12486z));
        }
    }
}
