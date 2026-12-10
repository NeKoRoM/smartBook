package androidx.constraintlayout.compose.carousel;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.foundation.gestures.AbstractC0650c;
import androidx.compose.foundation.gestures.DraggableKt;
import androidx.compose.foundation.gestures.DraggableState;
import androidx.compose.runtime.FloatState;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.saveable.SaverScope;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CancellationException;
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
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0011\u0018\u0000 j*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001qBD\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012#\b\u0002\u0010\f\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0005H\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J&\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0018\u001a\u00020\u00102\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0016H\u0000¢\u0006\u0004\b\u0018\u0010\u0019J8\u0010\u001b\u001a\u00020\u00102\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u00162\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0016H\u0080@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00028\u0000H\u0086@¢\u0006\u0004\b\u001e\u0010\u001fJ(\u0010!\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00028\u00002\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0086@¢\u0006\u0004\b!\u0010\"J\u0018\u0010$\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b$\u0010\u0012J\u0015\u0010&\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0005¢\u0006\u0004\b&\u0010'R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R5\u0010\f\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R+\u00107\u001a\u00028\u00002\u0006\u00100\u001a\u00028\u00008F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R+\u0010=\u001a\u00020\u000b2\u0006\u00100\u001a\u00020\u000b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b8\u00102\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0014\u0010A\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010C\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010@R\u0014\u0010E\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010@R\u001c\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u00102RC\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u00162\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u00168@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u00102\u001a\u0004\bI\u0010J\"\u0004\bK\u0010\u0019R&\u0010O\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u00160M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010NR\"\u0010V\u001a\u00020\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\"\u0010Y\u001a\u00020\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010Q\u001a\u0004\bW\u0010S\"\u0004\bX\u0010URO\u0010^\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050Z2\u0018\u00100\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050Z8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bI\u00102\u001a\u0004\b[\u0010\\\"\u0004\bQ\u0010]R+\u0010a\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u00058@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b*\u0010@\u001a\u0004\b_\u0010S\"\u0004\b`\u0010UR/\u0010g\u001a\u0004\u0018\u00010b2\b\u00100\u001a\u0004\u0018\u00010b8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b.\u00102\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\u001a\u0010l\u001a\u00020h8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b3\u0010i\u001a\u0004\bj\u0010kR\u0011\u0010p\u001a\u00020m8F¢\u0006\u0006\u001a\u0004\bn\u0010o¨\u0006r"}, m150671d2 = {"Landroidx/constraintlayout/compose/carousel/CarouselSwipeableState;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "initialValue", "Landroidx/compose/animation/core/AnimationSpec;", "", "animationSpec", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "newValue", "", "confirmStateChange", "<init>", "(Ljava/lang/Object;Landroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function1;)V", "target", "", "H", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "spec", "i", "(FLandroidx/compose/animation/core/AnimationSpec;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "newAnchors", "l", "(Ljava/util/Map;)V", "oldAnchors", "A", "(Ljava/util/Map;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "targetValue", "I", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "anim", "j", "(Ljava/lang/Object;Landroidx/compose/animation/core/AnimationSpec;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "velocity", "z", "delta", "y", "(F)F", "a", "Landroidx/compose/animation/core/AnimationSpec;", C13832nb.f102296q, "()Landroidx/compose/animation/core/AnimationSpec;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function1;", "o", "()Lkotlin/jvm/functions/Function1;", "<set-?>", "c", "Landroidx/compose/runtime/MutableState;", TtmlNode.TAG_P, "()Ljava/lang/Object;", "D", "(Ljava/lang/Object;)V", "currentValue", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "x", "()Z", "C", "(Z)V", "isAnimationRunning", "Landroidx/compose/runtime/MutableFloatState;", "e", "Landroidx/compose/runtime/MutableFloatState;", "offsetState", "f", "overflowState", "g", "absoluteOffset", "Landroidx/compose/runtime/MutableState;", "h", "animationTarget", "m", "()Ljava/util/Map;", "B", "anchors", "Lkotlinx/coroutines/flow/Flow;", "Lkotlinx/coroutines/flow/Flow;", "latestNonEmptyAnchorsFlow", CampaignEx.JSON_KEY_AD_K, "F", "s", "()F", "setMinBound$constraintlayout_compose_release", "(F)V", "minBound", "r", "setMaxBound$constraintlayout_compose_release", "maxBound", "Lkotlin/Function2;", "v", "()Lkotlin/jvm/functions/Function2;", "(Lkotlin/jvm/functions/Function2;)V", "thresholds", "w", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "velocityThreshold", "Landroidx/constraintlayout/compose/carousel/ResistanceConfig;", "u", "()Landroidx/constraintlayout/compose/carousel/ResistanceConfig;", "E", "(Landroidx/constraintlayout/compose/carousel/ResistanceConfig;)V", "resistance", "Landroidx/compose/foundation/gestures/DraggableState;", "Landroidx/compose/foundation/gestures/DraggableState;", CampaignEx.JSON_KEY_AD_Q, "()Landroidx/compose/foundation/gestures/DraggableState;", "draggableState", "Landroidx/compose/runtime/FloatState;", "t", "()Landroidx/compose/runtime/FloatState;", "offset", "Companion", "constraintlayout-compose_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@Stable
@SourceDebugExtension
public class CarouselSwipeableState<T> {

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final AnimationSpec animationSpec;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function1 confirmStateChange;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final MutableState currentValue;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final MutableState isAnimationRunning = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.FALSE, null, 2, null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final MutableFloatState offsetState = PrimitiveSnapshotStateKt.m15370a(0.0f);

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final MutableFloatState overflowState = PrimitiveSnapshotStateKt.m15370a(0.0f);

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final MutableFloatState absoluteOffset = PrimitiveSnapshotStateKt.m15370a(0.0f);

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final MutableState animationTarget = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final MutableState anchors = SnapshotStateKt__SnapshotStateKt.m15856e(MapsKt.m151206k(), null, 2, null);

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

    /* JADX INFO: renamed from: androidx.constraintlayout.compose.carousel.CarouselSwipeableState$1 */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "it", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, m150672k = 3, m150673mv = {1, 8, 0})
    final class C18901 extends Lambda implements Function1<Object, Boolean> {

        /* JADX INFO: renamed from: g */
        public static final C18901 f31730g = new C18901();

        C18901() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            return Boolean.TRUE;
        }
    }

    @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\r\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\f\u0012\u0004\u0012\u00028\u00010\u000b\"\b\b\u0001\u0010\u0004*\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"Landroidx/constraintlayout/compose/carousel/CarouselSwipeableState$Companion;", "", "<init>", "()V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/compose/animation/core/AnimationSpec;", "", "animationSpec", "Lkotlin/Function1;", "", "confirmStateChange", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/constraintlayout/compose/carousel/CarouselSwipeableState;", "a", "(Landroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/saveable/Saver;", "constraintlayout-compose_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Saver m24343a(final AnimationSpec animationSpec, final Function1 confirmStateChange) {
            return SaverKt.m16590a(new Function2<SaverScope, CarouselSwipeableState<Object>, Object>() { // from class: androidx.constraintlayout.compose.carousel.CarouselSwipeableState$Companion$Saver$1
                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Object invoke(SaverScope saverScope, CarouselSwipeableState carouselSwipeableState) {
                    return carouselSwipeableState.m24331p();
                }
            }, new Function1<Object, CarouselSwipeableState<Object>>() { // from class: androidx.constraintlayout.compose.carousel.CarouselSwipeableState$Companion$Saver$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final CarouselSwipeableState invoke(Object obj) {
                    return new CarouselSwipeableState(obj, animationSpec, confirmStateChange);
                }
            });
        }
    }

    public CarouselSwipeableState(Object obj, AnimationSpec animationSpec, Function1 function1) {
        this.animationSpec = animationSpec;
        this.confirmStateChange = function1;
        this.currentValue = SnapshotStateKt__SnapshotStateKt.m15856e(obj, null, 2, null);
        final Flow flowM15833p = SnapshotStateKt.m15833p(new Function0<Map<Float, ? extends T>>() { // from class: androidx.constraintlayout.compose.carousel.CarouselSwipeableState$latestNonEmptyAnchorsFlow$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Map invoke() {
                return this.f31750g.m24328m();
            }
        });
        this.latestNonEmptyAnchorsFlow = FlowKt.m159096a0(new Flow<Map<Float, ? extends T>>() { // from class: androidx.constraintlayout.compose.carousel.CarouselSwipeableState$special$$inlined$filter$1

            /* JADX INFO: renamed from: androidx.constraintlayout.compose.carousel.CarouselSwipeableState$special$$inlined$filter$1$2 */
            /* JADX INFO: loaded from: classes9.dex */
            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$filter$$inlined$unsafeTransform$1$2"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
            @SourceDebugExtension
            public static final class C18922<T> implements FlowCollector {

                /* JADX INFO: renamed from: b */
                final /* synthetic */ FlowCollector f31770b;

                /* JADX INFO: renamed from: androidx.constraintlayout.compose.carousel.CarouselSwipeableState$special$$inlined$filter$1$2$1, reason: invalid class name */
                /* JADX INFO: loaded from: classes3.dex */
                @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                @DebugMetadata(m151440c = "androidx.constraintlayout.compose.carousel.CarouselSwipeableState$special$$inlined$filter$1$2", m151441f = "CarouselSwipeable.kt", m151442l = {223}, m151443m = "emit")
                public static final class AnonymousClass1 extends ContinuationImpl {

                    /* JADX INFO: renamed from: l */
                    /* synthetic */ Object f31771l;

                    /* JADX INFO: renamed from: m */
                    int f31772m;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f31771l = obj;
                        this.f31772m |= Integer.MIN_VALUE;
                        return C18922.this.emit(null, this);
                    }
                }

                public C18922(FlowCollector flowCollector) {
                    this.f31770b = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i3 = anonymousClass1.f31772m;
                        if ((i3 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f31772m = i3 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.f31771l;
                    Object objF = IntrinsicsKt.m151432f();
                    int i4 = anonymousClass1.f31772m;
                    if (i4 == 0) {
                        ResultKt.m150695b(obj2);
                        FlowCollector flowCollector = this.f31770b;
                        if (!((Map) obj).isEmpty()) {
                            anonymousClass1.f31772m = 1;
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
                Object objCollect = flowM15833p.collect(new C18922(flowCollector), continuation);
                return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
            }
        }, 1);
        this.minBound = Float.NEGATIVE_INFINITY;
        this.maxBound = Float.POSITIVE_INFINITY;
        this.thresholds = SnapshotStateKt__SnapshotStateKt.m15856e(new Function2<Float, Float, Float>() { // from class: androidx.constraintlayout.compose.carousel.CarouselSwipeableState$thresholds$2
            /* JADX INFO: renamed from: b */
            public final Float m24354b(float f3, float f4) {
                return Float.valueOf(0.0f);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                return m24354b(((Number) obj2).floatValue(), ((Number) obj3).floatValue());
            }
        }, null, 2, null);
        this.velocityThreshold = PrimitiveSnapshotStateKt.m15370a(0.0f);
        this.resistance = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
        this.draggableState = DraggableKt.m4672a(new Function1<Float, Unit>() { // from class: androidx.constraintlayout.compose.carousel.CarouselSwipeableState$draggableState$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m24349b(float f3) {
                float fMo15227c = this.f31749g.absoluteOffset.mo15227c() + f3;
                float fL = RangesKt.m151911l(fMo15227c, this.f31749g.getMinBound(), this.f31749g.getMaxBound());
                float f4 = fMo15227c - fL;
                ResistanceConfig resistanceConfigM24336u = this.f31749g.m24336u();
                this.f31749g.offsetState.mo15325o(fL + (resistanceConfigM24336u != null ? resistanceConfigM24336u.m24356a(f4) : 0.0f));
                this.f31749g.overflowState.mo15325o(f4);
                this.f31749g.absoluteOffset.mo15325o(fMo15227c);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                m24349b(((Number) obj2).floatValue());
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public final void m24307C(boolean z2) {
        this.isAnimationRunning.setValue(Boolean.valueOf(z2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public final void m24308D(Object obj) {
        this.currentValue.setValue(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public final Object m24309H(float f3, Continuation continuation) {
        Object objM4877a = AbstractC0650c.m4877a(this.draggableState, null, new CarouselSwipeableState$snapInternalToOffset$2(f3, this, null), continuation, 1, null);
        return objM4877a == IntrinsicsKt.m151432f() ? objM4877a : Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public final Object m24318i(float f3, AnimationSpec animationSpec, Continuation continuation) {
        Object objM4877a = AbstractC0650c.m4877a(this.draggableState, null, new CarouselSwipeableState$animateInternalToOffset$2(this, f3, animationSpec, null), continuation, 1, null);
        return objM4877a == IntrinsicsKt.m151432f() ? objM4877a : Unit.f175455a;
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ Object m24319k(CarouselSwipeableState carouselSwipeableState, Object obj, AnimationSpec animationSpec, Continuation continuation, int i3, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animateTo");
        }
        if ((i3 & 2) != 0) {
            animationSpec = carouselSwipeableState.animationSpec;
        }
        return carouselSwipeableState.m24326j(obj, animationSpec, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:86:0x020e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:87:0x020f  */
    /* JADX INFO: renamed from: A */
    public final Object m24320A(Map map, Map map2, Continuation continuation) throws Throwable {
        CarouselSwipeableState$processNewAnchors$1 carouselSwipeableState$processNewAnchors$1;
        float fFloatValue;
        CarouselSwipeableState<T> carouselSwipeableState;
        CarouselSwipeableState<T> carouselSwipeableState2;
        if (continuation instanceof CarouselSwipeableState$processNewAnchors$1) {
            carouselSwipeableState$processNewAnchors$1 = (CarouselSwipeableState$processNewAnchors$1) continuation;
            int i3 = carouselSwipeableState$processNewAnchors$1.f31758q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                carouselSwipeableState$processNewAnchors$1.f31758q = i3 - Integer.MIN_VALUE;
            } else {
                carouselSwipeableState$processNewAnchors$1 = new CarouselSwipeableState$processNewAnchors$1(this, continuation);
            }
        } else {
            carouselSwipeableState$processNewAnchors$1 = new CarouselSwipeableState$processNewAnchors$1(this, continuation);
        }
        Object obj = carouselSwipeableState$processNewAnchors$1.f31756o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = carouselSwipeableState$processNewAnchors$1.f31758q;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            if (map.isEmpty()) {
                Float fO0 = CollectionsKt.m151101O0(map2.keySet());
                Intrinsics.m151741g(fO0);
                this.minBound = fO0.floatValue();
                Float fL0 = CollectionsKt.m151098L0(map2.keySet());
                Intrinsics.m151741g(fL0);
                this.maxBound = fL0.floatValue();
                Float fM24294g = CarouselSwipeableKt.m24294g(map2, m24331p());
                if (fM24294g == null) {
                    throw new IllegalArgumentException("The initial value must have an associated anchor.");
                }
                float fFloatValue2 = fM24294g.floatValue();
                carouselSwipeableState$processNewAnchors$1.f31758q = 1;
                if (m24309H(fFloatValue2, carouselSwipeableState$processNewAnchors$1) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            }
            if (!Intrinsics.m151739e(map2, map)) {
                this.minBound = Float.NEGATIVE_INFINITY;
                this.maxBound = Float.POSITIVE_INFINITY;
                Float f3 = (Float) this.animationTarget.getValue();
                Object next = null;
                if (f3 != null) {
                    Float fM24294g2 = CarouselSwipeableKt.m24294g(map2, map.get(f3));
                    if (fM24294g2 != null) {
                        fFloatValue = fM24294g2.floatValue();
                    } else {
                        Iterator<T> it = map2.keySet().iterator();
                        if (it.hasNext()) {
                            next = it.next();
                            if (it.hasNext()) {
                                float fAbs = Math.abs(((Number) next).floatValue() - f3.floatValue());
                                do {
                                    Object next2 = it.next();
                                    float fAbs2 = Math.abs(((Number) next2).floatValue() - f3.floatValue());
                                    if (Float.compare(fAbs, fAbs2) > 0) {
                                        next = next2;
                                        fAbs = fAbs2;
                                    }
                                } while (it.hasNext());
                            }
                        }
                        Intrinsics.m151741g(next);
                        fFloatValue = ((Number) next).floatValue();
                    }
                } else {
                    Object objM24331p = map.get(Boxing.m151436d(m24335t().mo15227c()));
                    if (Intrinsics.m151739e(objM24331p, m24331p())) {
                        objM24331p = m24331p();
                    }
                    Float fM24294g3 = CarouselSwipeableKt.m24294g(map2, objM24331p);
                    if (fM24294g3 != null) {
                        fFloatValue = fM24294g3.floatValue();
                    } else {
                        Iterator<T> it2 = map2.keySet().iterator();
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (it2.hasNext()) {
                                float fAbs3 = Math.abs(((Number) next).floatValue() - m24335t().mo15227c());
                                do {
                                    Object next3 = it2.next();
                                    float fAbs4 = Math.abs(((Number) next3).floatValue() - m24335t().mo15227c());
                                    if (Float.compare(fAbs3, fAbs4) > 0) {
                                        next = next3;
                                        fAbs3 = fAbs4;
                                    }
                                } while (it2.hasNext());
                            }
                        }
                        Intrinsics.m151741g(next);
                        fFloatValue = ((Number) next).floatValue();
                    }
                }
                try {
                    AnimationSpec animationSpec = this.animationSpec;
                    carouselSwipeableState$processNewAnchors$1.f31753l = this;
                    carouselSwipeableState$processNewAnchors$1.f31754m = map2;
                    carouselSwipeableState$processNewAnchors$1.f31755n = fFloatValue;
                    carouselSwipeableState$processNewAnchors$1.f31758q = 2;
                    if (m24318i(fFloatValue, animationSpec, carouselSwipeableState$processNewAnchors$1) == objF) {
                        return objF;
                    }
                    carouselSwipeableState2 = this;
                    carouselSwipeableState2.m24308D(MapsKt.m151207l(map2, Boxing.m151436d(fFloatValue)));
                    Float fO1 = CollectionsKt.m151101O0(map2.keySet());
                    Intrinsics.m151741g(fO1);
                    carouselSwipeableState2.minBound = fO1.floatValue();
                    Float fL1 = CollectionsKt.m151098L0(map2.keySet());
                    Intrinsics.m151741g(fL1);
                    carouselSwipeableState2.maxBound = fL1.floatValue();
                } catch (CancellationException unused) {
                    carouselSwipeableState2 = this;
                    carouselSwipeableState$processNewAnchors$1.f31753l = carouselSwipeableState2;
                    carouselSwipeableState$processNewAnchors$1.f31754m = map2;
                    carouselSwipeableState$processNewAnchors$1.f31755n = fFloatValue;
                    carouselSwipeableState$processNewAnchors$1.f31758q = 3;
                    if (carouselSwipeableState2.m24309H(fFloatValue, carouselSwipeableState$processNewAnchors$1) == objF) {
                        return objF;
                    }
                    carouselSwipeableState = carouselSwipeableState2;
                    carouselSwipeableState.m24308D(MapsKt.m151207l(map2, Boxing.m151436d(fFloatValue)));
                    Float fO2 = CollectionsKt.m151101O0(map2.keySet());
                    Intrinsics.m151741g(fO2);
                    carouselSwipeableState.minBound = fO2.floatValue();
                    Float fL2 = CollectionsKt.m151098L0(map2.keySet());
                    Intrinsics.m151741g(fL2);
                    carouselSwipeableState.maxBound = fL2.floatValue();
                } catch (Throwable th) {
                    th = th;
                    carouselSwipeableState = this;
                    carouselSwipeableState.m24308D(MapsKt.m151207l(map2, Boxing.m151436d(fFloatValue)));
                    Float fO3 = CollectionsKt.m151101O0(map2.keySet());
                    Intrinsics.m151741g(fO3);
                    carouselSwipeableState.minBound = fO3.floatValue();
                    Float fL3 = CollectionsKt.m151098L0(map2.keySet());
                    Intrinsics.m151741g(fL3);
                    carouselSwipeableState.maxBound = fL3.floatValue();
                    throw th;
                }
            }
        } else {
            if (i4 == 1) {
                ResultKt.m150695b(obj);
                return Unit.f175455a;
            }
            if (i4 == 2) {
                fFloatValue = carouselSwipeableState$processNewAnchors$1.f31755n;
                map2 = (Map) carouselSwipeableState$processNewAnchors$1.f31754m;
                carouselSwipeableState2 = (CarouselSwipeableState) carouselSwipeableState$processNewAnchors$1.f31753l;
                try {
                    try {
                        ResultKt.m150695b(obj);
                        carouselSwipeableState2.m24308D(MapsKt.m151207l(map2, Boxing.m151436d(fFloatValue)));
                        Float fO4 = CollectionsKt.m151101O0(map2.keySet());
                        Intrinsics.m151741g(fO4);
                        carouselSwipeableState2.minBound = fO4.floatValue();
                        Float fL4 = CollectionsKt.m151098L0(map2.keySet());
                        Intrinsics.m151741g(fL4);
                        carouselSwipeableState2.maxBound = fL4.floatValue();
                    } catch (CancellationException unused2) {
                        carouselSwipeableState$processNewAnchors$1.f31753l = carouselSwipeableState2;
                        carouselSwipeableState$processNewAnchors$1.f31754m = map2;
                        carouselSwipeableState$processNewAnchors$1.f31755n = fFloatValue;
                        carouselSwipeableState$processNewAnchors$1.f31758q = 3;
                        if (carouselSwipeableState2.m24309H(fFloatValue, carouselSwipeableState$processNewAnchors$1) == objF) {
                            return objF;
                        }
                        carouselSwipeableState = carouselSwipeableState2;
                        carouselSwipeableState.m24308D(MapsKt.m151207l(map2, Boxing.m151436d(fFloatValue)));
                        Float fO5 = CollectionsKt.m151101O0(map2.keySet());
                        Intrinsics.m151741g(fO5);
                        carouselSwipeableState.minBound = fO5.floatValue();
                        Float fL5 = CollectionsKt.m151098L0(map2.keySet());
                        Intrinsics.m151741g(fL5);
                        carouselSwipeableState.maxBound = fL5.floatValue();
                        return Unit.f175455a;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    carouselSwipeableState = carouselSwipeableState2;
                    carouselSwipeableState.m24308D(MapsKt.m151207l(map2, Boxing.m151436d(fFloatValue)));
                    Float fO6 = CollectionsKt.m151101O0(map2.keySet());
                    Intrinsics.m151741g(fO6);
                    carouselSwipeableState.minBound = fO6.floatValue();
                    Float fL6 = CollectionsKt.m151098L0(map2.keySet());
                    Intrinsics.m151741g(fL6);
                    carouselSwipeableState.maxBound = fL6.floatValue();
                    throw th;
                }
            } else {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fFloatValue = carouselSwipeableState$processNewAnchors$1.f31755n;
                map2 = (Map) carouselSwipeableState$processNewAnchors$1.f31754m;
                carouselSwipeableState = (CarouselSwipeableState) carouselSwipeableState$processNewAnchors$1.f31753l;
                try {
                    ResultKt.m150695b(obj);
                    carouselSwipeableState.m24308D(MapsKt.m151207l(map2, Boxing.m151436d(fFloatValue)));
                    Float fO7 = CollectionsKt.m151101O0(map2.keySet());
                    Intrinsics.m151741g(fO7);
                    carouselSwipeableState.minBound = fO7.floatValue();
                    Float fL7 = CollectionsKt.m151098L0(map2.keySet());
                    Intrinsics.m151741g(fL7);
                    carouselSwipeableState.maxBound = fL7.floatValue();
                } catch (Throwable th3) {
                    th = th3;
                    carouselSwipeableState.m24308D(MapsKt.m151207l(map2, Boxing.m151436d(fFloatValue)));
                    Float fO8 = CollectionsKt.m151101O0(map2.keySet());
                    Intrinsics.m151741g(fO8);
                    carouselSwipeableState.minBound = fO8.floatValue();
                    Float fL8 = CollectionsKt.m151098L0(map2.keySet());
                    Intrinsics.m151741g(fL8);
                    carouselSwipeableState.maxBound = fL8.floatValue();
                    throw th;
                }
            }
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: B */
    public final void m24321B(Map map) {
        this.anchors.setValue(map);
    }

    /* JADX INFO: renamed from: E */
    public final void m24322E(ResistanceConfig resistanceConfig) {
        this.resistance.setValue(resistanceConfig);
    }

    /* JADX INFO: renamed from: F */
    public final void m24323F(Function2 function2) {
        this.thresholds.setValue(function2);
    }

    /* JADX INFO: renamed from: G */
    public final void m24324G(float f3) {
        this.velocityThreshold.mo15325o(f3);
    }

    /* JADX INFO: renamed from: I */
    public final Object m24325I(Object obj, Continuation continuation) {
        Object objCollect = this.latestNonEmptyAnchorsFlow.collect(new CarouselSwipeableState$snapTo$2(obj, this), continuation);
        return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
    }

    /* JADX INFO: renamed from: j */
    public final Object m24326j(Object obj, AnimationSpec animationSpec, Continuation continuation) {
        Object objCollect = this.latestNonEmptyAnchorsFlow.collect(new CarouselSwipeableState$animateTo$2(obj, this, animationSpec), continuation);
        return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
    }

    /* JADX INFO: renamed from: l */
    public final void m24327l(Map newAnchors) {
        if (m24328m().isEmpty()) {
            Float fM24294g = CarouselSwipeableKt.m24294g(newAnchors, m24331p());
            if (fM24294g == null) {
                throw new IllegalArgumentException("The initial value must have an associated anchor.");
            }
            this.offsetState.mo15325o(fM24294g.floatValue());
            this.absoluteOffset.mo15325o(fM24294g.floatValue());
        }
    }

    /* JADX INFO: renamed from: m */
    public final Map m24328m() {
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
    public final Object m24331p() {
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
    public final FloatState m24335t() {
        return this.offsetState;
    }

    /* JADX INFO: renamed from: u */
    public final ResistanceConfig m24336u() {
        return (ResistanceConfig) this.resistance.getValue();
    }

    /* JADX INFO: renamed from: v */
    public final Function2 m24337v() {
        return (Function2) this.thresholds.getValue();
    }

    /* JADX INFO: renamed from: w */
    public final float m24338w() {
        return this.velocityThreshold.mo15227c();
    }

    /* JADX INFO: renamed from: x */
    public final boolean m24339x() {
        return ((Boolean) this.isAnimationRunning.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: y */
    public final float m24340y(float delta) {
        float fL = RangesKt.m151911l(this.absoluteOffset.mo15227c() + delta, this.minBound, this.maxBound) - this.absoluteOffset.mo15227c();
        if (Math.abs(fL) > 0.0f) {
            this.draggableState.mo4551a(fL);
        }
        return fL;
    }

    /* JADX INFO: renamed from: z */
    public final Object m24341z(final float f3, Continuation continuation) {
        Object objCollect = this.latestNonEmptyAnchorsFlow.collect(new FlowCollector() { // from class: androidx.constraintlayout.compose.carousel.CarouselSwipeableState$performFling$2
            @Override // kotlinx.coroutines.flow.FlowCollector
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Map map, Continuation continuation2) {
                Float fM24294g = CarouselSwipeableKt.m24294g(map, this.f31751b.m24331p());
                Intrinsics.m151741g(fM24294g);
                float fFloatValue = fM24294g.floatValue();
                Object obj = map.get(Boxing.m151436d(CarouselSwipeableKt.m24292e(this.f31751b.m24335t().mo15227c(), fFloatValue, map.keySet(), this.f31751b.m24337v(), f3, this.f31751b.m24338w())));
                if (obj != null && ((Boolean) this.f31751b.getConfirmStateChange().invoke(obj)).booleanValue()) {
                    Object objM24319k = CarouselSwipeableState.m24319k(this.f31751b, obj, null, continuation2, 2, null);
                    return objM24319k == IntrinsicsKt.m151432f() ? objM24319k : Unit.f175455a;
                }
                CarouselSwipeableState carouselSwipeableState = this.f31751b;
                Object objM24318i = carouselSwipeableState.m24318i(fFloatValue, carouselSwipeableState.getAnimationSpec(), continuation2);
                return objM24318i == IntrinsicsKt.m151432f() ? objM24318i : Unit.f175455a;
            }
        }, continuation);
        return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
    }
}
