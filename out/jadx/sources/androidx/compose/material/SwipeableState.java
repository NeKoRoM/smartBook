package androidx.compose.material;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.foundation.gestures.AbstractC0650c;
import androidx.compose.foundation.gestures.DraggableKt;
import androidx.compose.foundation.gestures.DraggableState;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.State;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u0000 h*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001oBD\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012#\b\u0002\u0010\f\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0005H\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J&\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0018\u001a\u00020\u00102\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0016H\u0000¢\u0006\u0004\b\u0018\u0010\u0019J8\u0010\u001b\u001a\u00020\u00102\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u00162\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0016H\u0080@¢\u0006\u0004\b\u001b\u0010\u001cJ(\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00028\u00002\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0087@¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010\"\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b\"\u0010\u0012J\u0015\u0010$\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u0005¢\u0006\u0004\b$\u0010%R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R5\u0010\f\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R+\u00105\u001a\u00028\u00002\u0006\u0010.\u001a\u00028\u00008F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R+\u0010;\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\u000b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b6\u00100\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u0014\u0010?\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010A\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010>R\u0014\u0010C\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010>R\u001c\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u00100RC\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u00162\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u00168@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u00100\u001a\u0004\bG\u0010H\"\u0004\bI\u0010\u0019R&\u0010M\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u00160K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010LR\"\u0010T\u001a\u00020\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\"\u0010W\u001a\u00020\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010O\u001a\u0004\bU\u0010Q\"\u0004\bV\u0010SRO\u0010\\\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050X2\u0018\u0010.\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050X8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bG\u00100\u001a\u0004\bY\u0010Z\"\u0004\bO\u0010[R+\u0010_\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\u00058@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b(\u0010>\u001a\u0004\b]\u0010Q\"\u0004\b^\u0010SR/\u0010e\u001a\u0004\u0018\u00010`2\b\u0010.\u001a\u0004\u0018\u00010`8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b,\u00100\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\u001a\u0010j\u001a\u00020f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b1\u0010g\u001a\u0004\bh\u0010iR\u0017\u0010n\u001a\b\u0012\u0004\u0012\u00020\u00050k8F¢\u0006\u0006\u001a\u0004\bl\u0010m¨\u0006p"}, m150671d2 = {"Landroidx/compose/material/SwipeableState;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "initialValue", "Landroidx/compose/animation/core/AnimationSpec;", "", "animationSpec", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "newValue", "", "confirmStateChange", "<init>", "(Ljava/lang/Object;Landroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function1;)V", "target", "", "H", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "spec", "i", "(FLandroidx/compose/animation/core/AnimationSpec;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "newAnchors", "l", "(Ljava/util/Map;)V", "oldAnchors", "A", "(Ljava/util/Map;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "targetValue", "anim", "j", "(Ljava/lang/Object;Landroidx/compose/animation/core/AnimationSpec;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "velocity", "z", "delta", "y", "(F)F", "a", "Landroidx/compose/animation/core/AnimationSpec;", C13832nb.f102296q, "()Landroidx/compose/animation/core/AnimationSpec;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function1;", "o", "()Lkotlin/jvm/functions/Function1;", "<set-?>", "c", "Landroidx/compose/runtime/MutableState;", TtmlNode.TAG_P, "()Ljava/lang/Object;", "D", "(Ljava/lang/Object;)V", "currentValue", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "x", "()Z", "C", "(Z)V", "isAnimationRunning", "Landroidx/compose/runtime/MutableFloatState;", "e", "Landroidx/compose/runtime/MutableFloatState;", "offsetState", "f", "overflowState", "g", "absoluteOffset", "Landroidx/compose/runtime/MutableState;", "h", "animationTarget", "m", "()Ljava/util/Map;", "B", "anchors", "Lkotlinx/coroutines/flow/Flow;", "Lkotlinx/coroutines/flow/Flow;", "latestNonEmptyAnchorsFlow", CampaignEx.JSON_KEY_AD_K, "F", "s", "()F", "setMinBound$material_release", "(F)V", "minBound", "r", "setMaxBound$material_release", "maxBound", "Lkotlin/Function2;", "v", "()Lkotlin/jvm/functions/Function2;", "(Lkotlin/jvm/functions/Function2;)V", "thresholds", "w", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "velocityThreshold", "Landroidx/compose/material/ResistanceConfig;", "u", "()Landroidx/compose/material/ResistanceConfig;", "E", "(Landroidx/compose/material/ResistanceConfig;)V", "resistance", "Landroidx/compose/foundation/gestures/DraggableState;", "Landroidx/compose/foundation/gestures/DraggableState;", CampaignEx.JSON_KEY_AD_Q, "()Landroidx/compose/foundation/gestures/DraggableState;", "draggableState", "Landroidx/compose/runtime/State;", "t", "()Landroidx/compose/runtime/State;", "offset", "Companion", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@Stable
@Deprecated
@ExperimentalMaterialApi
@SourceDebugExtension
public class SwipeableState<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final AnimationSpec animationSpec;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function1 confirmStateChange;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final MutableState currentValue;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final MutableState isAnimationRunning;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final MutableFloatState offsetState;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final MutableFloatState overflowState;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final MutableFloatState absoluteOffset;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final MutableState animationTarget;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final MutableState anchors;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Flow latestNonEmptyAnchorsFlow;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private float minBound;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private float maxBound;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final MutableState thresholds;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final MutableFloatState velocityThreshold;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final MutableState resistance;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final DraggableState draggableState;

    public SwipeableState(Object obj, AnimationSpec animationSpec, Function1 function1) {
        this.animationSpec = animationSpec;
        this.confirmStateChange = function1;
        this.currentValue = SnapshotStateKt__SnapshotStateKt.m15856e(obj, null, 2, null);
        this.isAnimationRunning = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.FALSE, null, 2, null);
        this.offsetState = PrimitiveSnapshotStateKt.m15370a(0.0f);
        this.overflowState = PrimitiveSnapshotStateKt.m15370a(0.0f);
        this.absoluteOffset = PrimitiveSnapshotStateKt.m15370a(0.0f);
        this.animationTarget = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
        this.anchors = SnapshotStateKt__SnapshotStateKt.m15856e(MapsKt.m151206k(), null, 2, null);
        final Flow flowM15833p = SnapshotStateKt.m15833p(new Function0<Map<Float, ? extends T>>() { // from class: androidx.compose.material.SwipeableState$latestNonEmptyAnchorsFlow$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Map invoke() {
                return this.f14691g.m10248m();
            }
        });
        this.latestNonEmptyAnchorsFlow = FlowKt.m159096a0(new Flow<Map<Float, ? extends T>>() { // from class: androidx.compose.material.SwipeableState$special$$inlined$filter$1

            /* JADX INFO: renamed from: androidx.compose.material.SwipeableState$special$$inlined$filter$1$2 */
            /* JADX INFO: loaded from: classes7.dex */
            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$filter$$inlined$unsafeTransform$1$2"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
            @SourceDebugExtension
            public static final class C11132<T> implements FlowCollector {

                /* JADX INFO: renamed from: b */
                final /* synthetic */ FlowCollector f14711b;

                /* JADX INFO: renamed from: androidx.compose.material.SwipeableState$special$$inlined$filter$1$2$1, reason: invalid class name */
                @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                @DebugMetadata(m151440c = "androidx.compose.material.SwipeableState$special$$inlined$filter$1$2", m151441f = "Swipeable.kt", m151442l = {223}, m151443m = "emit")
                @SourceDebugExtension
                public static final class AnonymousClass1 extends ContinuationImpl {

                    /* JADX INFO: renamed from: l */
                    /* synthetic */ Object f14712l;

                    /* JADX INFO: renamed from: m */
                    int f14713m;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f14712l = obj;
                        this.f14713m |= Integer.MIN_VALUE;
                        return C11132.this.emit(null, this);
                    }
                }

                public C11132(FlowCollector flowCollector) {
                    this.f14711b = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i3 = anonymousClass1.f14713m;
                        if ((i3 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f14713m = i3 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.f14712l;
                    Object objF = IntrinsicsKt.m151432f();
                    int i4 = anonymousClass1.f14713m;
                    if (i4 == 0) {
                        ResultKt.m150695b(obj2);
                        FlowCollector flowCollector = this.f14711b;
                        if (!((Map) obj).isEmpty()) {
                            anonymousClass1.f14713m = 1;
                            if (flowCollector.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i4 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m150695b(obj2);
                    }
                    return Unit.f175455a;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector flowCollector, Continuation continuation) {
                Object objCollect = flowM15833p.collect(new C11132(flowCollector), continuation);
                return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
            }
        }, 1);
        this.minBound = Float.NEGATIVE_INFINITY;
        this.maxBound = Float.POSITIVE_INFINITY;
        this.thresholds = SnapshotStateKt__SnapshotStateKt.m15856e(new Function2<Float, Float, Float>() { // from class: androidx.compose.material.SwipeableState$thresholds$2
            /* JADX INFO: renamed from: b */
            public final Float m10273b(float f3, float f4) {
                return Float.valueOf(0.0f);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                return m10273b(((Number) obj2).floatValue(), ((Number) obj3).floatValue());
            }
        }, null, 2, null);
        this.velocityThreshold = PrimitiveSnapshotStateKt.m15370a(0.0f);
        this.resistance = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
        this.draggableState = DraggableKt.m4672a(new Function1<Float, Unit>() { // from class: androidx.compose.material.SwipeableState$draggableState$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m10268b(float f3) {
                float fMo15227c = this.f14690g.absoluteOffset.mo15227c() + f3;
                float fL = RangesKt.m151911l(fMo15227c, this.f14690g.getMinBound(), this.f14690g.getMaxBound());
                float f4 = fMo15227c - fL;
                ResistanceConfig resistanceConfigM10256u = this.f14690g.m10256u();
                this.f14690g.offsetState.mo15325o(fL + (resistanceConfigM10256u != null ? resistanceConfigM10256u.m9977a(f4) : 0.0f));
                this.f14690g.overflowState.mo15325o(f4);
                this.f14690g.absoluteOffset.mo15325o(fMo15227c);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                m10268b(((Number) obj2).floatValue());
                return Unit.f175455a;
            }
        });
    }

    public /* synthetic */ SwipeableState(Object obj, AnimationSpec animationSpec, Function1 function1, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, (i3 & 2) != 0 ? SwipeableDefaults.f14594a.m10207a() : animationSpec, (i3 & 4) != 0 ? new Function1<T, Boolean>() { // from class: androidx.compose.material.SwipeableState.1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object obj2) {
                return Boolean.TRUE;
            }
        } : function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public final void m10228C(boolean z2) {
        this.isAnimationRunning.setValue(Boolean.valueOf(z2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public final void m10229D(Object obj) {
        this.currentValue.setValue(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public final Object m10230H(float f3, Continuation continuation) {
        Object objM4877a = AbstractC0650c.m4877a(this.draggableState, null, new SwipeableState$snapInternalToOffset$2(f3, this, null), continuation, 1, null);
        return objM4877a == IntrinsicsKt.m151432f() ? objM4877a : Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public final Object m10239i(float f3, AnimationSpec animationSpec, Continuation continuation) {
        Object objM4877a = AbstractC0650c.m4877a(this.draggableState, null, new SwipeableState$animateInternalToOffset$2(this, f3, animationSpec, null), continuation, 1, null);
        return objM4877a == IntrinsicsKt.m151432f() ? objM4877a : Unit.f175455a;
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ Object m10240k(SwipeableState swipeableState, Object obj, AnimationSpec animationSpec, Continuation continuation, int i3, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animateTo");
        }
        if ((i3 & 2) != 0) {
            animationSpec = swipeableState.animationSpec;
        }
        return swipeableState.m10246j(obj, animationSpec, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:86:0x0216 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:87:0x0217  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v21, types: [float] */
    /* JADX WARN: Type inference failed for: r10v76, types: [float] */
    /* JADX WARN: Type inference failed for: r10v78, types: [float] */
    /* JADX WARN: Type inference failed for: r10v83 */
    /* JADX WARN: Type inference failed for: r10v84 */
    /* JADX WARN: Type inference failed for: r10v85 */
    /* JADX WARN: Type inference failed for: r10v86 */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX INFO: renamed from: A */
    public final Object m10241A(Map map, Map map2, Continuation continuation) throws Throwable {
        SwipeableState$processNewAnchors$1 swipeableState$processNewAnchors$1;
        SwipeableState swipeableState;
        SwipeableState swipeableState2;
        SwipeableState swipeableState3;
        float f3;
        float f4;
        if (continuation instanceof SwipeableState$processNewAnchors$1) {
            swipeableState$processNewAnchors$1 = (SwipeableState$processNewAnchors$1) continuation;
            int i3 = swipeableState$processNewAnchors$1.f14699q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                swipeableState$processNewAnchors$1.f14699q = i3 - Integer.MIN_VALUE;
            } else {
                swipeableState$processNewAnchors$1 = new SwipeableState$processNewAnchors$1(this, continuation);
            }
        } else {
            swipeableState$processNewAnchors$1 = new SwipeableState$processNewAnchors$1(this, continuation);
        }
        Object obj = swipeableState$processNewAnchors$1.f14697o;
        Object objF = IntrinsicsKt.m151432f();
        ?? r2 = swipeableState$processNewAnchors$1.f14699q;
        try {
            if (r2 == 0) {
                ResultKt.m150695b(obj);
                if (map.isEmpty()) {
                    Float fO0 = CollectionsKt.m151101O0(map2.keySet());
                    Intrinsics.m151741g(fO0);
                    this.minBound = fO0.floatValue();
                    Float fL0 = CollectionsKt.m151098L0(map2.keySet());
                    Intrinsics.m151741g(fL0);
                    this.maxBound = fL0.floatValue();
                    Float fM10214e = SwipeableKt.m10214e(map2, m10251p());
                    if (fM10214e == null) {
                        throw new IllegalArgumentException("The initial value must have an associated anchor.");
                    }
                    float fFloatValue = fM10214e.floatValue();
                    swipeableState$processNewAnchors$1.f14699q = 1;
                    if (m10230H(fFloatValue, swipeableState$processNewAnchors$1) == objF) {
                        return objF;
                    }
                    return Unit.f175455a;
                }
                if (!Intrinsics.m151739e(map2, map)) {
                    this.minBound = Float.NEGATIVE_INFINITY;
                    this.maxBound = Float.POSITIVE_INFINITY;
                    Float f5 = (Float) this.animationTarget.getValue();
                    Object next = null;
                    if (f5 != null) {
                        Float fM10214e2 = SwipeableKt.m10214e(map2, map.get(f5));
                        if (fM10214e2 != null) {
                            map = fM10214e2.floatValue();
                        } else {
                            Iterator<T> it = map2.keySet().iterator();
                            if (it.hasNext()) {
                                next = it.next();
                                if (it.hasNext()) {
                                    float fAbs = Math.abs(((Number) next).floatValue() - f5.floatValue());
                                    do {
                                        Object next2 = it.next();
                                        float fAbs2 = Math.abs(((Number) next2).floatValue() - f5.floatValue());
                                        if (Float.compare(fAbs, fAbs2) > 0) {
                                            next = next2;
                                            fAbs = fAbs2;
                                        }
                                    } while (it.hasNext());
                                }
                            }
                            Intrinsics.m151741g(next);
                            map = ((Number) next).floatValue();
                        }
                    } else {
                        Object objM10251p = map.get(m10255t().getValue());
                        if (Intrinsics.m151739e(objM10251p, m10251p())) {
                            objM10251p = m10251p();
                        }
                        Float fM10214e3 = SwipeableKt.m10214e(map2, objM10251p);
                        if (fM10214e3 != null) {
                            map = fM10214e3.floatValue();
                        } else {
                            Iterator<T> it2 = map2.keySet().iterator();
                            if (it2.hasNext()) {
                                next = it2.next();
                                if (it2.hasNext()) {
                                    float fAbs3 = Math.abs(((Number) next).floatValue() - ((Number) m10255t().getValue()).floatValue());
                                    do {
                                        Object next3 = it2.next();
                                        float fAbs4 = Math.abs(((Number) next3).floatValue() - ((Number) m10255t().getValue()).floatValue());
                                        if (Float.compare(fAbs3, fAbs4) > 0) {
                                            next = next3;
                                            fAbs3 = fAbs4;
                                        }
                                    } while (it2.hasNext());
                                }
                            }
                            Intrinsics.m151741g(next);
                            map = ((Number) next).floatValue();
                        }
                    }
                    try {
                        AnimationSpec animationSpec = this.animationSpec;
                        swipeableState$processNewAnchors$1.f14694l = this;
                        swipeableState$processNewAnchors$1.f14695m = map2;
                        swipeableState$processNewAnchors$1.f14696n = map;
                        swipeableState$processNewAnchors$1.f14699q = 2;
                        if (m10239i(map, animationSpec, swipeableState$processNewAnchors$1) == objF) {
                            return objF;
                        }
                        swipeableState2 = this;
                        f3 = map;
                        swipeableState2.m10229D(MapsKt.m151207l(map2, Boxing.m151436d(f3)));
                        Float fO1 = CollectionsKt.m151101O0(map2.keySet());
                        Intrinsics.m151741g(fO1);
                        swipeableState2.minBound = fO1.floatValue();
                        Float fL1 = CollectionsKt.m151098L0(map2.keySet());
                        Intrinsics.m151741g(fL1);
                        swipeableState2.maxBound = fL1.floatValue();
                    } catch (CancellationException unused) {
                        swipeableState2 = this;
                        swipeableState$processNewAnchors$1.f14694l = swipeableState2;
                        swipeableState$processNewAnchors$1.f14695m = map2;
                        swipeableState$processNewAnchors$1.f14696n = map;
                        swipeableState$processNewAnchors$1.f14699q = 3;
                        if (swipeableState2.m10230H(map, swipeableState$processNewAnchors$1) == objF) {
                            return objF;
                        }
                        swipeableState3 = swipeableState2;
                        f4 = map;
                        swipeableState3.m10229D(MapsKt.m151207l(map2, Boxing.m151436d(f4)));
                        Float fO2 = CollectionsKt.m151101O0(map2.keySet());
                        Intrinsics.m151741g(fO2);
                        swipeableState3.minBound = fO2.floatValue();
                        Float fL2 = CollectionsKt.m151098L0(map2.keySet());
                        Intrinsics.m151741g(fL2);
                        swipeableState3.maxBound = fL2.floatValue();
                    } catch (Throwable th) {
                        th = th;
                        swipeableState = this;
                        swipeableState.m10229D(MapsKt.m151207l(map2, Boxing.m151436d(map)));
                        Float fO3 = CollectionsKt.m151101O0(map2.keySet());
                        Intrinsics.m151741g(fO3);
                        swipeableState.minBound = fO3.floatValue();
                        Float fL3 = CollectionsKt.m151098L0(map2.keySet());
                        Intrinsics.m151741g(fL3);
                        swipeableState.maxBound = fL3.floatValue();
                        throw th;
                    }
                }
            } else {
                if (r2 == 1) {
                    ResultKt.m150695b(obj);
                    return Unit.f175455a;
                }
                if (r2 == 2) {
                    map = swipeableState$processNewAnchors$1.f14696n;
                    map2 = (Map) swipeableState$processNewAnchors$1.f14695m;
                    swipeableState2 = (SwipeableState) swipeableState$processNewAnchors$1.f14694l;
                    try {
                        ResultKt.m150695b(obj);
                        f3 = map;
                        swipeableState2.m10229D(MapsKt.m151207l(map2, Boxing.m151436d(f3)));
                        Float fO4 = CollectionsKt.m151101O0(map2.keySet());
                        Intrinsics.m151741g(fO4);
                        swipeableState2.minBound = fO4.floatValue();
                        Float fL4 = CollectionsKt.m151098L0(map2.keySet());
                        Intrinsics.m151741g(fL4);
                        swipeableState2.maxBound = fL4.floatValue();
                    } catch (CancellationException unused2) {
                        swipeableState$processNewAnchors$1.f14694l = swipeableState2;
                        swipeableState$processNewAnchors$1.f14695m = map2;
                        swipeableState$processNewAnchors$1.f14696n = map;
                        swipeableState$processNewAnchors$1.f14699q = 3;
                        if (swipeableState2.m10230H(map, swipeableState$processNewAnchors$1) == objF) {
                            return objF;
                        }
                        swipeableState3 = swipeableState2;
                        f4 = map;
                        swipeableState3.m10229D(MapsKt.m151207l(map2, Boxing.m151436d(f4)));
                        Float fO5 = CollectionsKt.m151101O0(map2.keySet());
                        Intrinsics.m151741g(fO5);
                        swipeableState3.minBound = fO5.floatValue();
                        Float fL5 = CollectionsKt.m151098L0(map2.keySet());
                        Intrinsics.m151741g(fL5);
                        swipeableState3.maxBound = fL5.floatValue();
                    }
                } else {
                    if (r2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    map = swipeableState$processNewAnchors$1.f14696n;
                    map2 = (Map) swipeableState$processNewAnchors$1.f14695m;
                    swipeableState = (SwipeableState) swipeableState$processNewAnchors$1.f14694l;
                    try {
                        ResultKt.m150695b(obj);
                        swipeableState3 = swipeableState;
                        f4 = map;
                        swipeableState3.m10229D(MapsKt.m151207l(map2, Boxing.m151436d(f4)));
                        Float fO6 = CollectionsKt.m151101O0(map2.keySet());
                        Intrinsics.m151741g(fO6);
                        swipeableState3.minBound = fO6.floatValue();
                        Float fL6 = CollectionsKt.m151098L0(map2.keySet());
                        Intrinsics.m151741g(fL6);
                        swipeableState3.maxBound = fL6.floatValue();
                    } catch (Throwable th2) {
                        th = th2;
                        swipeableState.m10229D(MapsKt.m151207l(map2, Boxing.m151436d(map)));
                        Float fO7 = CollectionsKt.m151101O0(map2.keySet());
                        Intrinsics.m151741g(fO7);
                        swipeableState.minBound = fO7.floatValue();
                        Float fL7 = CollectionsKt.m151098L0(map2.keySet());
                        Intrinsics.m151741g(fL7);
                        swipeableState.maxBound = fL7.floatValue();
                        throw th;
                    }
                }
            }
            return Unit.f175455a;
        } catch (Throwable th3) {
            th = th3;
            swipeableState = r2;
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m10242B(Map map) {
        this.anchors.setValue(map);
    }

    /* JADX INFO: renamed from: E */
    public final void m10243E(ResistanceConfig resistanceConfig) {
        this.resistance.setValue(resistanceConfig);
    }

    /* JADX INFO: renamed from: F */
    public final void m10244F(Function2 function2) {
        this.thresholds.setValue(function2);
    }

    /* JADX INFO: renamed from: G */
    public final void m10245G(float f3) {
        this.velocityThreshold.mo15325o(f3);
    }

    /* JADX INFO: renamed from: j */
    public final Object m10246j(Object obj, AnimationSpec animationSpec, Continuation continuation) {
        Object objCollect = this.latestNonEmptyAnchorsFlow.collect(new SwipeableState$animateTo$2(obj, this, animationSpec), continuation);
        return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
    }

    /* JADX INFO: renamed from: l */
    public final void m10247l(Map newAnchors) {
        if (m10248m().isEmpty()) {
            Float fM10214e = SwipeableKt.m10214e(newAnchors, m10251p());
            if (fM10214e == null) {
                throw new IllegalArgumentException("The initial value must have an associated anchor.");
            }
            this.offsetState.mo15325o(fM10214e.floatValue());
            this.absoluteOffset.mo15325o(fM10214e.floatValue());
        }
    }

    /* JADX INFO: renamed from: m */
    public final Map m10248m() {
        return (Map) this.anchors.getValue();
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final AnimationSpec getAnimationSpec() {
        return this.animationSpec;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final Function1 getConfirmStateChange() {
        return this.confirmStateChange;
    }

    /* JADX INFO: renamed from: p */
    public final Object m10251p() {
        return this.currentValue.getValue();
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final DraggableState getDraggableState() {
        return this.draggableState;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final float getMaxBound() {
        return this.maxBound;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final float getMinBound() {
        return this.minBound;
    }

    /* JADX INFO: renamed from: t */
    public final State m10255t() {
        return this.offsetState;
    }

    /* JADX INFO: renamed from: u */
    public final ResistanceConfig m10256u() {
        return (ResistanceConfig) this.resistance.getValue();
    }

    /* JADX INFO: renamed from: v */
    public final Function2 m10257v() {
        return (Function2) this.thresholds.getValue();
    }

    /* JADX INFO: renamed from: w */
    public final float m10258w() {
        return this.velocityThreshold.mo15227c();
    }

    /* JADX INFO: renamed from: x */
    public final boolean m10259x() {
        return ((Boolean) this.isAnimationRunning.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: y */
    public final float m10260y(float delta) {
        float fL = RangesKt.m151911l(this.absoluteOffset.mo15227c() + delta, this.minBound, this.maxBound) - this.absoluteOffset.mo15227c();
        if (Math.abs(fL) > 0.0f) {
            this.draggableState.mo4551a(fL);
        }
        return fL;
    }

    /* JADX INFO: renamed from: z */
    public final Object m10261z(final float f3, Continuation continuation) {
        Object objCollect = this.latestNonEmptyAnchorsFlow.collect(new FlowCollector() { // from class: androidx.compose.material.SwipeableState$performFling$2
            @Override // kotlinx.coroutines.flow.FlowCollector
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Map map, Continuation continuation2) {
                Float fM10214e = SwipeableKt.m10214e(map, this.f14692b.m10251p());
                Intrinsics.m151741g(fM10214e);
                float fFloatValue = fM10214e.floatValue();
                Object obj = map.get(Boxing.m151436d(SwipeableKt.m10212c(((Number) this.f14692b.m10255t().getValue()).floatValue(), fFloatValue, map.keySet(), this.f14692b.m10257v(), f3, this.f14692b.m10258w())));
                if (obj != null && ((Boolean) this.f14692b.getConfirmStateChange().invoke(obj)).booleanValue()) {
                    Object objM10240k = SwipeableState.m10240k(this.f14692b, obj, null, continuation2, 2, null);
                    return objM10240k == IntrinsicsKt.m151432f() ? objM10240k : Unit.f175455a;
                }
                SwipeableState swipeableState = this.f14692b;
                Object objM10239i = swipeableState.m10239i(fFloatValue, swipeableState.getAnimationSpec(), continuation2);
                return objM10239i == IntrinsicsKt.m151432f() ? objM10239i : Unit.f175455a;
            }
        }, continuation);
        return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
    }
}
