package androidx.compose.material3;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.MutatorMutex;
import androidx.compose.foundation.gestures.DragScope;
import androidx.compose.foundation.gestures.DraggableState;
import androidx.compose.p005ui.geometry.Offset;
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
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred
@ExperimentalMaterial3Api
@Metadata(m150670d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0014\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B=\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t¢\u0006\u0004\b\u000b\u0010\fJA\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2'\u0010\u0014\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u000f¢\u0006\u0002\b\u0013H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001eH\u0000ø\u0001\u0000¢\u0006\u0004\b \u0010!J'\u0010%\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\u0002H\u0002¢\u0006\u0004\b%\u0010&J'\u0010(\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\u0002H\u0002¢\u0006\u0004\b(\u0010&R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010)\u001a\u0004\b*\u0010+R*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R+\u0010:\u001a\u00020\u00022\u0006\u00105\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b)\u0010\u0019R0\u0010B\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007\u0018\u00010;8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001a\u0010H\u001a\u00020C8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR+\u0010N\u001a\u00020\u00042\u0006\u00105\u001a\u00020\u00048B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010+\"\u0004\bL\u0010MR\"\u0010U\u001a\u00020O8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b>\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR+\u0010X\u001a\u00020\u00022\u0006\u00105\u001a\u00020\u00028@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b-\u00107\u001a\u0004\bV\u00109\"\u0004\bW\u0010\u0019R+\u0010\\\u001a\u00020\u00022\u0006\u00105\u001a\u00020\u00028@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bY\u00107\u001a\u0004\bZ\u00109\"\u0004\b[\u0010\u0019R+\u0010a\u001a\u00020O2\u0006\u00105\u001a\u00020O8@@BX\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010R\"\u0004\b`\u0010TR \u0010b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b*\u0010,\u001a\u0004\bI\u0010.R+\u0010d\u001a\u00020\u00022\u0006\u00105\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bZ\u00107\u001a\u0004\b]\u00109\"\u0004\bc\u0010\u0019R+\u0010f\u001a\u00020\u00022\u0006\u00105\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bF\u00107\u001a\u0004\bY\u00109\"\u0004\be\u0010\u0019R\u0014\u0010h\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010gR\u0014\u0010k\u001a\u00020i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010jR$\u0010\u0003\u001a\u00020\u00022\u0006\u0010l\u001a\u00020\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bm\u00109\"\u0004\bn\u0010\u0019R\u0014\u0010o\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bD\u00109\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006p"}, m150671d2 = {"Landroidx/compose/material3/SliderState;", "Landroidx/compose/foundation/gestures/DraggableState;", "", "value", "", "steps", "Lkotlin/Function0;", "", "onValueChangeFinished", "Lkotlin/ranges/ClosedFloatingPointRange;", "valueRange", "<init>", "(FILkotlin/jvm/functions/Function0;Lkotlin/ranges/ClosedFloatingPointRange;)V", "Landroidx/compose/foundation/MutatePriority;", "dragPriority", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/DragScope;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delta", "a", "(F)V", "newTrackHeight", "newTotalWidth", "J", "(FI)V", "Landroidx/compose/ui/geometry/Offset;", "pos", "v", "(J)V", "minPx", "maxPx", "offset", "x", "(FFF)F", "userValue", "w", "I", "l", "()I", "Lkotlin/jvm/functions/Function0;", "i", "()Lkotlin/jvm/functions/Function0;", "A", "(Lkotlin/jvm/functions/Function0;)V", "c", "Lkotlin/ranges/ClosedFloatingPointRange;", "r", "()Lkotlin/ranges/ClosedFloatingPointRange;", "<set-?>", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/runtime/MutableFloatState;", "s", "()F", "valueState", "Lkotlin/Function1;", "e", "Lkotlin/jvm/functions/Function1;", "h", "()Lkotlin/jvm/functions/Function1;", "z", "(Lkotlin/jvm/functions/Function1;)V", "onValueChange", "", "f", "[F", C13832nb.f102296q, "()[F", "tickFractions", "g", "Landroidx/compose/runtime/MutableIntState;", "o", "F", "(I)V", "totalWidth", "", "Z", "u", "()Z", "D", "(Z)V", "isRtl", TtmlNode.TAG_P, RequestConfiguration.MAX_AD_CONTENT_RATING_G, "trackHeight", "j", "m", "E", "thumbWidth", CampaignEx.JSON_KEY_AD_K, "Landroidx/compose/runtime/MutableState;", "t", "y", "isDragging", "gestureEndAction", "C", "rawOffset", "B", "pressOffset", "Landroidx/compose/foundation/gestures/DragScope;", "dragScope", "Landroidx/compose/foundation/MutatorMutex;", "Landroidx/compose/foundation/MutatorMutex;", "scrollMutex", "newVal", CampaignEx.JSON_KEY_AD_Q, "H", "coercedValueAsFraction", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SliderState implements DraggableState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int steps;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private Function0 onValueChangeFinished;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ClosedFloatingPointRange valueRange;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final MutableFloatState valueState;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private Function1 onValueChange;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final float[] tickFractions;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private boolean isRtl;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final MutableFloatState rawOffset;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final MutableIntState totalWidth = SnapshotIntStateKt.m15798a(0);

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final MutableFloatState trackHeight = PrimitiveSnapshotStateKt.m15370a(0.0f);

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final MutableFloatState thumbWidth = PrimitiveSnapshotStateKt.m15370a(0.0f);

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final MutableState isDragging = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.FALSE, null, 2, null);

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Function0 gestureEndAction = new Function0<Unit>() { // from class: androidx.compose.material3.SliderState$gestureEndAction$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m168219invoke();
            return Unit.f175455a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m168219invoke() {
            Function0 onValueChangeFinished;
            if (this.f20532g.m12877t() || (onValueChangeFinished = this.f20532g.getOnValueChangeFinished()) == null) {
                return;
            }
            onValueChangeFinished.invoke();
        }
    };

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final MutableFloatState pressOffset = PrimitiveSnapshotStateKt.m15370a(0.0f);

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final DragScope dragScope = new DragScope() { // from class: androidx.compose.material3.SliderState$dragScope$1
        @Override // androidx.compose.foundation.gestures.DragScope
        /* JADX INFO: renamed from: a */
        public void mo4554a(float pixels) {
            this.f20531a.mo4551a(pixels);
        }
    };

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final MutatorMutex scrollMutex = new MutatorMutex();

    public SliderState(float f3, int i3, Function0 function0, ClosedFloatingPointRange closedFloatingPointRange) {
        this.steps = i3;
        this.onValueChangeFinished = function0;
        this.valueRange = closedFloatingPointRange;
        this.valueState = PrimitiveSnapshotStateKt.m15370a(f3);
        this.tickFractions = SliderKt.m12762G(i3);
        this.rawOffset = PrimitiveSnapshotStateKt.m15370a(m12858w(0.0f, 0.0f, f3));
    }

    /* JADX INFO: renamed from: B */
    private final void m12847B(float f3) {
        this.pressOffset.mo15325o(f3);
    }

    /* JADX INFO: renamed from: C */
    private final void m12848C(float f3) {
        this.rawOffset.mo15325o(f3);
    }

    /* JADX INFO: renamed from: F */
    private final void m12849F(int i3) {
        this.totalWidth.mo15326a(i3);
    }

    /* JADX INFO: renamed from: I */
    private final void m12850I(float f3) {
        this.valueState.mo15325o(f3);
    }

    /* JADX INFO: renamed from: j */
    private final float m12854j() {
        return this.pressOffset.mo15227c();
    }

    /* JADX INFO: renamed from: k */
    private final float m12855k() {
        return this.rawOffset.mo15227c();
    }

    /* JADX INFO: renamed from: o */
    private final int m12856o() {
        return this.totalWidth.getIntValue();
    }

    /* JADX INFO: renamed from: s */
    private final float m12857s() {
        return this.valueState.mo15227c();
    }

    /* JADX INFO: renamed from: w */
    private final float m12858w(float minPx, float maxPx, float userValue) {
        return SliderKt.m12757B(((Number) this.valueRange.getStart()).floatValue(), ((Number) this.valueRange.getEndInclusive()).floatValue(), userValue, minPx, maxPx);
    }

    /* JADX INFO: renamed from: x */
    private final float m12859x(float minPx, float maxPx, float offset) {
        return SliderKt.m12757B(minPx, maxPx, offset, ((Number) this.valueRange.getStart()).floatValue(), ((Number) this.valueRange.getEndInclusive()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public final void m12860y(boolean z2) {
        this.isDragging.setValue(Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: A */
    public final void m12861A(Function0 function0) {
        this.onValueChangeFinished = function0;
    }

    /* JADX INFO: renamed from: D */
    public final void m12862D(boolean z2) {
        this.isRtl = z2;
    }

    /* JADX INFO: renamed from: E */
    public final void m12863E(float f3) {
        this.thumbWidth.mo15325o(f3);
    }

    /* JADX INFO: renamed from: G */
    public final void m12864G(float f3) {
        this.trackHeight.mo15325o(f3);
    }

    /* JADX INFO: renamed from: H */
    public final void m12865H(float f3) {
        m12850I(SliderKt.m12761F(RangesKt.m151911l(f3, ((Number) this.valueRange.getStart()).floatValue(), ((Number) this.valueRange.getEndInclusive()).floatValue()), this.tickFractions, ((Number) this.valueRange.getStart()).floatValue(), ((Number) this.valueRange.getEndInclusive()).floatValue()));
    }

    /* JADX INFO: renamed from: J */
    public final void m12866J(float newTrackHeight, int newTotalWidth) {
        m12864G(newTrackHeight);
        m12849F(newTotalWidth);
    }

    @Override // androidx.compose.foundation.gestures.DraggableState
    /* JADX INFO: renamed from: a */
    public void mo4551a(float delta) {
        float f3 = 2;
        float fMax = Math.max(m12856o() - (m12872m() / f3), 0.0f);
        float fMin = Math.min(m12872m() / f3, fMax);
        m12848C(m12855k() + delta + m12854j());
        m12847B(0.0f);
        float fM12859x = m12859x(fMin, fMax, SliderKt.m12761F(m12855k(), this.tickFractions, fMin, fMax));
        if (fM12859x == m12875q()) {
            return;
        }
        Function1 function1 = this.onValueChange;
        if (function1 == null) {
            m12865H(fM12859x);
        } else if (function1 != null) {
            function1.invoke(Float.valueOf(fM12859x));
        }
    }

    @Override // androidx.compose.foundation.gestures.DraggableState
    /* JADX INFO: renamed from: b */
    public Object mo4552b(MutatePriority mutatePriority, Function2 function2, Continuation continuation) {
        Object objM158413g = CoroutineScopeKt.m158413g(new SliderState$drag$2(this, mutatePriority, function2, null), continuation);
        return objM158413g == IntrinsicsKt.m151432f() ? objM158413g : Unit.f175455a;
    }

    /* JADX INFO: renamed from: f */
    public final float m12867f() {
        return SliderKt.m12784v(((Number) this.valueRange.getStart()).floatValue(), ((Number) this.valueRange.getEndInclusive()).floatValue(), RangesKt.m151911l(m12875q(), ((Number) this.valueRange.getStart()).floatValue(), ((Number) this.valueRange.getEndInclusive()).floatValue()));
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Function0 getGestureEndAction() {
        return this.gestureEndAction;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Function1 getOnValueChange() {
        return this.onValueChange;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Function0 getOnValueChangeFinished() {
        return this.onValueChangeFinished;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final int getSteps() {
        return this.steps;
    }

    /* JADX INFO: renamed from: m */
    public final float m12872m() {
        return this.thumbWidth.mo15227c();
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final float[] getTickFractions() {
        return this.tickFractions;
    }

    /* JADX INFO: renamed from: p */
    public final float m12874p() {
        return this.trackHeight.mo15227c();
    }

    /* JADX INFO: renamed from: q */
    public final float m12875q() {
        return m12857s();
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final ClosedFloatingPointRange getValueRange() {
        return this.valueRange;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m12877t() {
        return ((Boolean) this.isDragging.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final boolean getIsRtl() {
        return this.isRtl;
    }

    /* JADX INFO: renamed from: v */
    public final void m12879v(long pos) {
        m12847B((this.isRtl ? m12856o() - Offset.m17462m(pos) : Offset.m17462m(pos)) - m12855k());
    }

    /* JADX INFO: renamed from: z */
    public final void m12880z(Function1 function1) {
        this.onValueChange = function1;
    }
}
