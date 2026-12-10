package androidx.compose.material;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.DraggableState;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.State;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b)\b\u0001\u0018\u0000 C*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001sBs\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\f\u0012#\b\u0002\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\u0004\b\u0011\u0010\u0012B\u0083\u0001\b\u0017\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013\u0012!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\f\u0012#\b\u0002\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\u0004\b\u0011\u0010\u0015J'\u0010\u0019\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0005¢\u0006\u0004\b \u0010!J%\u0010%\u001a\u00020$2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\u00132\b\b\u0002\u0010#\u001a\u00028\u0000¢\u0006\u0004\b%\u0010&J\u0018\u0010'\u001a\u00020$2\u0006\u0010\u0018\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b'\u0010(J^\u00100\u001a\u00020$2\b\b\u0002\u0010*\u001a\u00020)2B\u0010/\u001a>\b\u0001\u0012\u0004\u0012\u00020,\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u0013¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0-\u0012\u0006\u0012\u0004\u0018\u00010\u00020+¢\u0006\u0002\b.H\u0086@¢\u0006\u0004\b0\u00101J{\u00103\u001a\u00020$2\u0006\u0010\u001d\u001a\u00028\u00002\b\b\u0002\u0010*\u001a\u00020)2W\u0010/\u001aS\b\u0001\u0012\u0004\u0012\u00020,\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u0013¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0-\u0012\u0006\u0012\u0004\u0018\u00010\u000202¢\u0006\u0002\b.H\u0086@¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u0005H\u0000¢\u0006\u0004\b6\u00107J\u0015\u00108\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u0005¢\u0006\u0004\b8\u00107R5\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\f8\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR5\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bE\u0010:\u001a\u0004\bF\u0010<R\u0014\u0010J\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u001a\u0010P\u001a\u00020K8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR+\u0010\u0017\u001a\u00028\u00002\u0006\u0010Q\u001a\u00028\u00008F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\u001b\u0010\u001d\u001a\u00028\u00008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010UR\u001b\u0010\\\u001a\u00028\u00008@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b0\u0010Y\u001a\u0004\b[\u0010UR+\u0010\u0016\u001a\u00020\u00052\u0006\u0010Q\u001a\u00020\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b3\u0010]\u001a\u0004\b^\u0010!\"\u0004\b_\u0010`R\u001b\u0010c\u001a\u00020\u00058GX\u0086\u0084\u0002¢\u0006\f\n\u0004\ba\u0010Y\u001a\u0004\bb\u0010!R+\u0010f\u001a\u00020\u00052\u0006\u0010Q\u001a\u00020\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010]\u001a\u0004\bd\u0010!\"\u0004\be\u0010`R/\u0010i\u001a\u0004\u0018\u00018\u00002\b\u0010Q\u001a\u0004\u0018\u00018\u00008B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010S\u001a\u0004\bg\u0010U\"\u0004\bh\u0010WR7\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00132\f\u0010Q\u001a\b\u0012\u0004\u0012\u00028\u00000\u00138F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b8\u0010S\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\u0014\u0010o\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010nR\u0011\u0010r\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\bp\u0010q¨\u0006t"}, m150671d2 = {"Landroidx/compose/material/AnchoredDraggableState;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "initialValue", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "totalDistance", "positionalThreshold", "Lkotlin/Function0;", "velocityThreshold", "Landroidx/compose/animation/core/AnimationSpec;", "animationSpec", "newValue", "", "confirmValueChange", "<init>", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/material/DraggableAnchors;", "anchors", "(Ljava/lang/Object;Landroidx/compose/material/DraggableAnchors;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function1;)V", "offset", "currentValue", "velocity", "l", "(FLjava/lang/Object;F)Ljava/lang/Object;", "m", "(FLjava/lang/Object;)Ljava/lang/Object;", "targetValue", "H", "(Ljava/lang/Object;)Z", "A", "()F", "newAnchors", "newTarget", "", "I", "(Landroidx/compose/material/DraggableAnchors;Ljava/lang/Object;)V", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/MutatePriority;", "dragPriority", "Lkotlin/Function3;", "Landroidx/compose/material/AnchoredDragScope;", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "block", "i", "(Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function4;", "j", "(Ljava/lang/Object;Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delta", "z", "(F)F", C13832nb.f102296q, "a", "Lkotlin/jvm/functions/Function1;", "getPositionalThreshold$material_release", "()Lkotlin/jvm/functions/Function1;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function0;", "getVelocityThreshold$material_release", "()Lkotlin/jvm/functions/Function0;", "c", "Landroidx/compose/animation/core/AnimationSpec;", TtmlNode.TAG_P, "()Landroidx/compose/animation/core/AnimationSpec;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "r", "Landroidx/compose/material/InternalMutatorMutex;", "e", "Landroidx/compose/material/InternalMutatorMutex;", "dragMutex", "Landroidx/compose/foundation/gestures/DraggableState;", "f", "Landroidx/compose/foundation/gestures/DraggableState;", "u", "()Landroidx/compose/foundation/gestures/DraggableState;", "draggableState", "<set-?>", "g", "Landroidx/compose/runtime/MutableState;", "s", "()Ljava/lang/Object;", "C", "(Ljava/lang/Object;)V", "h", "Landroidx/compose/runtime/State;", "x", CampaignEx.JSON_KEY_AD_Q, "closestValue", "Landroidx/compose/runtime/MutableFloatState;", "w", "F", "(F)V", CampaignEx.JSON_KEY_AD_K, "getProgress", NotificationCompat.CATEGORY_PROGRESS, "v", "E", "lastVelocity", "t", "D", "dragTarget", "o", "()Landroidx/compose/material/DraggableAnchors;", "B", "(Landroidx/compose/material/DraggableAnchors;)V", "Landroidx/compose/material/AnchoredDragScope;", "anchoredDragScope", "y", "()Z", "isAnimationRunning", "Companion", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@Stable
@ExperimentalMaterialApi
@SourceDebugExtension
public final class AnchoredDraggableState<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Function1 positionalThreshold;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function0 velocityThreshold;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final AnimationSpec animationSpec;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Function1 confirmValueChange;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final InternalMutatorMutex dragMutex;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final DraggableState draggableState;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final MutableState currentValue;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final State targetValue;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final State closestValue;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final MutableFloatState offset;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final State progress;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final MutableFloatState lastVelocity;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final MutableState dragTarget;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final MutableState anchors;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final AnchoredDragScope anchoredDragScope;

    /* JADX INFO: renamed from: androidx.compose.material.AnchoredDraggableState$1 */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "it", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, m150672k = 3, m150673mv = {1, 8, 0})
    final class C10081 extends Lambda implements Function1<Object, Boolean> {

        /* JADX INFO: renamed from: g */
        public static final C10081 f12007g = new C10081();

        C10081() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            return Boolean.TRUE;
        }
    }

    public AnchoredDraggableState(Object obj, DraggableAnchors draggableAnchors, Function1 function1, Function0 function0, AnimationSpec animationSpec, Function1 function2) {
        this(obj, function1, function0, animationSpec, function2);
        m9061B(draggableAnchors);
        m9066H(obj);
    }

    public /* synthetic */ AnchoredDraggableState(Object obj, DraggableAnchors draggableAnchors, Function1 function1, Function0 function0, AnimationSpec animationSpec, Function1 function2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, draggableAnchors, function1, function0, animationSpec, (i3 & 32) != 0 ? new Function1<T, Boolean>() { // from class: androidx.compose.material.AnchoredDraggableState.2
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object obj2) {
                return Boolean.TRUE;
            }
        } : function2);
    }

    public AnchoredDraggableState(Object obj, Function1 function1, Function0 function0, AnimationSpec animationSpec, Function1 function2) {
        this.positionalThreshold = function1;
        this.velocityThreshold = function0;
        this.animationSpec = animationSpec;
        this.confirmValueChange = function2;
        this.dragMutex = new InternalMutatorMutex();
        this.draggableState = new AnchoredDraggableState$draggableState$1(this);
        this.currentValue = SnapshotStateKt__SnapshotStateKt.m15856e(obj, null, 2, null);
        this.targetValue = SnapshotStateKt.m15822e(new Function0<T>() { // from class: androidx.compose.material.AnchoredDraggableState$targetValue$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object objM9079t = this.f12048g.m9079t();
                if (objM9079t != null) {
                    return objM9079t;
                }
                AnchoredDraggableState anchoredDraggableState = this.f12048g;
                float fM9093w = anchoredDraggableState.m9093w();
                return !Float.isNaN(fM9093w) ? anchoredDraggableState.m9077l(fM9093w, anchoredDraggableState.m9090s(), 0.0f) : anchoredDraggableState.m9090s();
            }
        });
        this.closestValue = SnapshotStateKt.m15822e(new Function0<T>() { // from class: androidx.compose.material.AnchoredDraggableState$closestValue$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object objM9079t = this.f12040g.m9079t();
                if (objM9079t != null) {
                    return objM9079t;
                }
                AnchoredDraggableState anchoredDraggableState = this.f12040g;
                float fM9093w = anchoredDraggableState.m9093w();
                return !Float.isNaN(fM9093w) ? anchoredDraggableState.m9078m(fM9093w, anchoredDraggableState.m9090s()) : anchoredDraggableState.m9090s();
            }
        });
        this.offset = PrimitiveSnapshotStateKt.m15370a(Float.NaN);
        this.progress = SnapshotStateKt.m15821d(SnapshotStateKt.m15834q(), new Function0<Float>() { // from class: androidx.compose.material.AnchoredDraggableState$progress$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Float invoke() {
                float fMo9543e = this.f12047g.m9086o().mo9543e(this.f12047g.m9090s());
                float fMo9543e2 = this.f12047g.m9086o().mo9543e(this.f12047g.m9088q()) - fMo9543e;
                float fAbs = Math.abs(fMo9543e2);
                float f3 = 1.0f;
                if (!Float.isNaN(fAbs) && fAbs > 1.0E-6f) {
                    float fM9080A = (this.f12047g.m9080A() - fMo9543e) / fMo9543e2;
                    if (fM9080A < 1.0E-6f) {
                        f3 = 0.0f;
                    } else if (fM9080A <= 0.999999f) {
                        f3 = fM9080A;
                    }
                }
                return Float.valueOf(f3);
            }
        });
        this.lastVelocity = PrimitiveSnapshotStateKt.m15370a(0.0f);
        this.dragTarget = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
        this.anchors = SnapshotStateKt__SnapshotStateKt.m15856e(AnchoredDraggableKt.m9055i(), null, 2, null);
        this.anchoredDragScope = new AnchoredDragScope() { // from class: androidx.compose.material.AnchoredDraggableState$anchoredDragScope$1
            @Override // androidx.compose.material.AnchoredDragScope
            /* JADX INFO: renamed from: a */
            public void mo9046a(float newOffset, float lastKnownVelocity) {
                this.f12039a.m9065F(newOffset);
                this.f12039a.m9064E(lastKnownVelocity);
            }
        };
    }

    /* JADX INFO: renamed from: B */
    private final void m9061B(DraggableAnchors draggableAnchors) {
        this.anchors.setValue(draggableAnchors);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public final void m9062C(Object obj) {
        this.currentValue.setValue(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public final void m9063D(Object obj) {
        this.dragTarget.setValue(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public final void m9064E(float f3) {
        this.lastVelocity.mo15325o(f3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public final void m9065F(float f3) {
        this.offset.mo15325o(f3);
    }

    /* JADX INFO: renamed from: H */
    private final boolean m9066H(final Object targetValue) {
        return this.dragMutex.m9734e(new Function0<Unit>() { // from class: androidx.compose.material.AnchoredDraggableState$trySnapTo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168172invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168172invoke() {
                AnchoredDragScope anchoredDragScope = this.f12049g.anchoredDragScope;
                AnchoredDraggableState anchoredDraggableState = this.f12049g;
                Object obj = targetValue;
                float fMo9543e = anchoredDraggableState.m9086o().mo9543e(obj);
                if (!Float.isNaN(fMo9543e)) {
                    AbstractC1122a.m10501a(anchoredDragScope, fMo9543e, 0.0f, 2, null);
                    anchoredDraggableState.m9063D(null);
                }
                anchoredDraggableState.m9062C(obj);
            }
        });
    }

    /* JADX INFO: renamed from: J */
    public static /* synthetic */ void m9067J(AnchoredDraggableState anchoredDraggableState, DraggableAnchors draggableAnchors, Object obj, int i3, Object obj2) {
        if ((i3 & 2) != 0 && (Float.isNaN(anchoredDraggableState.m9093w()) || (obj = draggableAnchors.mo9540b(anchoredDraggableState.m9093w())) == null)) {
            obj = anchoredDraggableState.m9094x();
        }
        anchoredDraggableState.m9082I(draggableAnchors, obj);
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ Object m9076k(AnchoredDraggableState anchoredDraggableState, Object obj, MutatePriority mutatePriority, Function4 function4, Continuation continuation, int i3, Object obj2) throws Throwable {
        if ((i3 & 2) != 0) {
            mutatePriority = MutatePriority.Default;
        }
        return anchoredDraggableState.m9084j(obj, mutatePriority, function4, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public final Object m9077l(float offset, Object currentValue, float velocity) {
        Object objMo9539a;
        DraggableAnchors draggableAnchorsM9086o = m9086o();
        float fMo9543e = draggableAnchorsM9086o.mo9543e(currentValue);
        float fFloatValue = ((Number) this.velocityThreshold.invoke()).floatValue();
        if (fMo9543e == offset || Float.isNaN(fMo9543e)) {
            return currentValue;
        }
        if (fMo9543e < offset) {
            if (velocity >= fFloatValue) {
                Object objMo9539a2 = draggableAnchorsM9086o.mo9539a(offset, true);
                Intrinsics.m151741g(objMo9539a2);
                return objMo9539a2;
            }
            objMo9539a = draggableAnchorsM9086o.mo9539a(offset, true);
            Intrinsics.m151741g(objMo9539a);
            if (offset < Math.abs(fMo9543e + Math.abs(((Number) this.positionalThreshold.invoke(Float.valueOf(Math.abs(draggableAnchorsM9086o.mo9543e(objMo9539a) - fMo9543e)))).floatValue()))) {
                return currentValue;
            }
        } else {
            if (velocity <= (-fFloatValue)) {
                Object objMo9539a3 = draggableAnchorsM9086o.mo9539a(offset, false);
                Intrinsics.m151741g(objMo9539a3);
                return objMo9539a3;
            }
            objMo9539a = draggableAnchorsM9086o.mo9539a(offset, false);
            Intrinsics.m151741g(objMo9539a);
            float fAbs = Math.abs(fMo9543e - Math.abs(((Number) this.positionalThreshold.invoke(Float.valueOf(Math.abs(fMo9543e - draggableAnchorsM9086o.mo9543e(objMo9539a))))).floatValue()));
            if (offset < 0.0f) {
                if (Math.abs(offset) < fAbs) {
                    return currentValue;
                }
            } else if (offset > fAbs) {
                return currentValue;
            }
        }
        return objMo9539a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public final Object m9078m(float offset, Object currentValue) {
        Object objMo9539a;
        DraggableAnchors draggableAnchorsM9086o = m9086o();
        float fMo9543e = draggableAnchorsM9086o.mo9543e(currentValue);
        if (fMo9543e == offset || Float.isNaN(fMo9543e)) {
            return currentValue;
        }
        if (fMo9543e < offset) {
            objMo9539a = draggableAnchorsM9086o.mo9539a(offset, true);
            if (objMo9539a == null) {
                return currentValue;
            }
        } else {
            objMo9539a = draggableAnchorsM9086o.mo9539a(offset, false);
            if (objMo9539a == null) {
                return currentValue;
            }
        }
        return objMo9539a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public final Object m9079t() {
        return this.dragTarget.getValue();
    }

    /* JADX INFO: renamed from: A */
    public final float m9080A() {
        if (Float.isNaN(m9093w())) {
            throw new IllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        }
        return m9093w();
    }

    /* JADX INFO: renamed from: G */
    public final Object m9081G(float f3, Continuation continuation) throws Throwable {
        Object objM9090s = m9090s();
        Object objM9077l = m9077l(m9080A(), objM9090s, f3);
        if (((Boolean) this.confirmValueChange.invoke(objM9077l)).booleanValue()) {
            Object objM9052f = AnchoredDraggableKt.m9052f(this, objM9077l, f3, continuation);
            return objM9052f == IntrinsicsKt.m151432f() ? objM9052f : Unit.f175455a;
        }
        Object objM9052f2 = AnchoredDraggableKt.m9052f(this, objM9090s, f3, continuation);
        return objM9052f2 == IntrinsicsKt.m151432f() ? objM9052f2 : Unit.f175455a;
    }

    /* JADX INFO: renamed from: I */
    public final void m9082I(DraggableAnchors newAnchors, Object newTarget) {
        if (Intrinsics.m151739e(m9086o(), newAnchors)) {
            return;
        }
        m9061B(newAnchors);
        if (m9066H(newTarget)) {
            return;
        }
        m9063D(newTarget);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: i */
    public final Object m9083i(MutatePriority mutatePriority, Function3 function3, Continuation continuation) throws Throwable {
        AnchoredDraggableState$anchoredDrag$1 anchoredDraggableState$anchoredDrag$1;
        AnchoredDraggableState<T> anchoredDraggableState;
        Object objMo9540b;
        Object objMo9540b2;
        if (continuation instanceof AnchoredDraggableState$anchoredDrag$1) {
            anchoredDraggableState$anchoredDrag$1 = (AnchoredDraggableState$anchoredDrag$1) continuation;
            int i3 = anchoredDraggableState$anchoredDrag$1.f12017o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anchoredDraggableState$anchoredDrag$1.f12017o = i3 - Integer.MIN_VALUE;
            } else {
                anchoredDraggableState$anchoredDrag$1 = new AnchoredDraggableState$anchoredDrag$1(this, continuation);
            }
        } else {
            anchoredDraggableState$anchoredDrag$1 = new AnchoredDraggableState$anchoredDrag$1(this, continuation);
        }
        Object obj = anchoredDraggableState$anchoredDrag$1.f12015m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = anchoredDraggableState$anchoredDrag$1.f12017o;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            anchoredDraggableState = (AnchoredDraggableState) anchoredDraggableState$anchoredDrag$1.f12014l;
            try {
                ResultKt.m150695b(obj);
                objMo9540b2 = anchoredDraggableState.m9086o().mo9540b(anchoredDraggableState.m9093w());
                if (objMo9540b2 != null && Math.abs(anchoredDraggableState.m9093w() - anchoredDraggableState.m9086o().mo9543e(objMo9540b2)) <= 0.5f && ((Boolean) anchoredDraggableState.confirmValueChange.invoke(objMo9540b2)).booleanValue()) {
                    anchoredDraggableState.m9062C(objMo9540b2);
                }
                return Unit.f175455a;
            } catch (Throwable th) {
                th = th;
                objMo9540b = anchoredDraggableState.m9086o().mo9540b(anchoredDraggableState.m9093w());
                if (objMo9540b != null) {
                    anchoredDraggableState.m9062C(objMo9540b);
                }
                throw th;
            }
        }
        ResultKt.m150695b(obj);
        try {
            InternalMutatorMutex internalMutatorMutex = this.dragMutex;
            AnchoredDraggableState$anchoredDrag$2 anchoredDraggableState$anchoredDrag$2 = new AnchoredDraggableState$anchoredDrag$2(this, function3, null);
            anchoredDraggableState$anchoredDrag$1.f12014l = this;
            anchoredDraggableState$anchoredDrag$1.f12017o = 1;
            if (internalMutatorMutex.m9733d(mutatePriority, anchoredDraggableState$anchoredDrag$2, anchoredDraggableState$anchoredDrag$1) == objF) {
                return objF;
            }
            anchoredDraggableState = this;
            objMo9540b2 = anchoredDraggableState.m9086o().mo9540b(anchoredDraggableState.m9093w());
            if (objMo9540b2 != null) {
                anchoredDraggableState.m9062C(objMo9540b2);
            }
            return Unit.f175455a;
        } catch (Throwable th2) {
            th = th2;
            anchoredDraggableState = this;
            objMo9540b = anchoredDraggableState.m9086o().mo9540b(anchoredDraggableState.m9093w());
            if (objMo9540b != null && Math.abs(anchoredDraggableState.m9093w() - anchoredDraggableState.m9086o().mo9543e(objMo9540b)) <= 0.5f && ((Boolean) anchoredDraggableState.confirmValueChange.invoke(objMo9540b)).booleanValue()) {
                anchoredDraggableState.m9062C(objMo9540b);
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: j */
    public final Object m9084j(Object obj, MutatePriority mutatePriority, Function4 function4, Continuation continuation) throws Throwable {
        AnchoredDraggableState$anchoredDrag$3 anchoredDraggableState$anchoredDrag$3;
        AnchoredDraggableState<T> anchoredDraggableState;
        Object objMo9540b;
        Object objMo9540b2;
        if (continuation instanceof AnchoredDraggableState$anchoredDrag$3) {
            anchoredDraggableState$anchoredDrag$3 = (AnchoredDraggableState$anchoredDrag$3) continuation;
            int i3 = anchoredDraggableState$anchoredDrag$3.f12029o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anchoredDraggableState$anchoredDrag$3.f12029o = i3 - Integer.MIN_VALUE;
            } else {
                anchoredDraggableState$anchoredDrag$3 = new AnchoredDraggableState$anchoredDrag$3(this, continuation);
            }
        } else {
            anchoredDraggableState$anchoredDrag$3 = new AnchoredDraggableState$anchoredDrag$3(this, continuation);
        }
        Object obj2 = anchoredDraggableState$anchoredDrag$3.f12027m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = anchoredDraggableState$anchoredDrag$3.f12029o;
        if (i4 == 0) {
            ResultKt.m150695b(obj2);
            if (m9086o().mo9541c(obj)) {
                try {
                    InternalMutatorMutex internalMutatorMutex = this.dragMutex;
                    AnchoredDraggableState$anchoredDrag$4 anchoredDraggableState$anchoredDrag$4 = new AnchoredDraggableState$anchoredDrag$4(this, obj, function4, null);
                    anchoredDraggableState$anchoredDrag$3.f12026l = this;
                    anchoredDraggableState$anchoredDrag$3.f12029o = 1;
                    if (internalMutatorMutex.m9733d(mutatePriority, anchoredDraggableState$anchoredDrag$4, anchoredDraggableState$anchoredDrag$3) == objF) {
                        return objF;
                    }
                    anchoredDraggableState = this;
                    anchoredDraggableState.m9063D(null);
                    objMo9540b2 = anchoredDraggableState.m9086o().mo9540b(anchoredDraggableState.m9093w());
                    if (objMo9540b2 != null) {
                        anchoredDraggableState.m9062C(objMo9540b2);
                    }
                } catch (Throwable th) {
                    th = th;
                    anchoredDraggableState = this;
                    anchoredDraggableState.m9063D(null);
                    objMo9540b = anchoredDraggableState.m9086o().mo9540b(anchoredDraggableState.m9093w());
                    if (objMo9540b != null) {
                        anchoredDraggableState.m9062C(objMo9540b);
                    }
                    throw th;
                }
            } else {
                m9062C(obj);
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            anchoredDraggableState = (AnchoredDraggableState) anchoredDraggableState$anchoredDrag$3.f12026l;
            try {
                ResultKt.m150695b(obj2);
                anchoredDraggableState.m9063D(null);
                objMo9540b2 = anchoredDraggableState.m9086o().mo9540b(anchoredDraggableState.m9093w());
                if (objMo9540b2 != null && Math.abs(anchoredDraggableState.m9093w() - anchoredDraggableState.m9086o().mo9543e(objMo9540b2)) <= 0.5f && ((Boolean) anchoredDraggableState.confirmValueChange.invoke(objMo9540b2)).booleanValue()) {
                    anchoredDraggableState.m9062C(objMo9540b2);
                }
            } catch (Throwable th2) {
                th = th2;
                anchoredDraggableState.m9063D(null);
                objMo9540b = anchoredDraggableState.m9086o().mo9540b(anchoredDraggableState.m9093w());
                if (objMo9540b != null && Math.abs(anchoredDraggableState.m9093w() - anchoredDraggableState.m9086o().mo9543e(objMo9540b)) <= 0.5f && ((Boolean) anchoredDraggableState.confirmValueChange.invoke(objMo9540b)).booleanValue()) {
                    anchoredDraggableState.m9062C(objMo9540b);
                }
                throw th;
            }
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: n */
    public final float m9085n(float delta) {
        float fM9096z = m9096z(delta);
        float fM9093w = Float.isNaN(m9093w()) ? 0.0f : m9093w();
        m9065F(fM9096z);
        return fM9096z - fM9093w;
    }

    /* JADX INFO: renamed from: o */
    public final DraggableAnchors m9086o() {
        return (DraggableAnchors) this.anchors.getValue();
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final AnimationSpec getAnimationSpec() {
        return this.animationSpec;
    }

    /* JADX INFO: renamed from: q */
    public final Object m9088q() {
        return this.closestValue.getValue();
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final Function1 getConfirmValueChange() {
        return this.confirmValueChange;
    }

    /* JADX INFO: renamed from: s */
    public final Object m9090s() {
        return this.currentValue.getValue();
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final DraggableState getDraggableState() {
        return this.draggableState;
    }

    /* JADX INFO: renamed from: v */
    public final float m9092v() {
        return this.lastVelocity.mo15227c();
    }

    /* JADX INFO: renamed from: w */
    public final float m9093w() {
        return this.offset.mo15227c();
    }

    /* JADX INFO: renamed from: x */
    public final Object m9094x() {
        return this.targetValue.getValue();
    }

    /* JADX INFO: renamed from: y */
    public final boolean m9095y() {
        return m9079t() != null;
    }

    /* JADX INFO: renamed from: z */
    public final float m9096z(float delta) {
        return RangesKt.m151911l((Float.isNaN(m9093w()) ? 0.0f : m9093w()) + delta, m9086o().mo9542d(), m9086o().mo9544f());
    }
}
