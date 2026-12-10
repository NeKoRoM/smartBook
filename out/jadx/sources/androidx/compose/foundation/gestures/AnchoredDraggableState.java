package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.foundation.ExperimentalFoundationApi;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.MutatorMutex;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000s\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\b\u0005*\u0001h\b\u0007\u0018\u0000 @*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001kB\u0081\u0001\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\f\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e\u0012#\b\u0002\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\u0004¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0018\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0005¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b\u001c\u0010\u001dJ^\u0010(\u001a\u00020%2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2B\u0010'\u001a>\b\u0001\u0012\u0004\u0012\u00020!\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\"¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(#\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$\u0012\u0006\u0012\u0004\u0018\u00010\u00020 ¢\u0006\u0002\b&H\u0086@¢\u0006\u0004\b(\u0010)J{\u0010-\u001a\u00020%2\u0006\u0010*\u001a\u00028\u00002\b\b\u0002\u0010\u001f\u001a\u00020\u001e2W\u0010'\u001aS\b\u0001\u0012\u0004\u0012\u00020!\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\"¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(,\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(*\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$\u0012\u0006\u0012\u0004\u0018\u00010\u00020+¢\u0006\u0002\b&H\u0086@¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u0005H\u0000¢\u0006\u0004\b0\u00101R5\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\f8\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e8\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR5\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bB\u00103\u001a\u0004\bC\u00105R\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR+\u0010\u0016\u001a\u00028\u00002\u0006\u0010H\u001a\u00028\u00008F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR+\u0010Q\u001a\u00028\u00002\u0006\u0010H\u001a\u00028\u00008F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b(\u0010J\u001a\u0004\bO\u0010L\"\u0004\bP\u0010NR\u001b\u0010*\u001a\u00028\u00008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b-\u0010R\u001a\u0004\bS\u0010LR+\u0010\u0015\u001a\u00020\u00052\u0006\u0010H\u001a\u00020\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010\u001b\"\u0004\bW\u0010XR!\u0010]\u001a\u00020\u00058GX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\bY\u0010R\u0012\u0004\b[\u0010\\\u001a\u0004\bZ\u0010\u001bR+\u0010`\u001a\u00020\u00052\u0006\u0010H\u001a\u00020\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010U\u001a\u0004\b^\u0010\u001b\"\u0004\b_\u0010XR/\u0010d\u001a\u0004\u0018\u00018\u00002\b\u0010H\u001a\u0004\u0018\u00018\u00008B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\ba\u0010J\u001a\u0004\bb\u0010L\"\u0004\bc\u0010NR7\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\"2\f\u0010H\u001a\b\u0012\u0004\u0012\u00028\u00000\"8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bC\u0010J\u001a\u0004\ba\u0010e\"\u0004\bf\u0010gR\u001a\u0010j\u001a\b\u0012\u0004\u0012\u00028\u00000h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010i¨\u0006l"}, m150671d2 = {"Landroidx/compose/foundation/gestures/AnchoredDraggableState;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "initialValue", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "totalDistance", "positionalThreshold", "Lkotlin/Function0;", "velocityThreshold", "Landroidx/compose/animation/core/AnimationSpec;", "snapAnimationSpec", "Landroidx/compose/animation/core/DecayAnimationSpec;", "decayAnimationSpec", "newValue", "", "confirmValueChange", "<init>", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/core/AnimationSpec;Landroidx/compose/animation/core/DecayAnimationSpec;Lkotlin/jvm/functions/Function1;)V", "offset", "currentValue", "velocity", "l", "(FLjava/lang/Object;F)Ljava/lang/Object;", "x", "()F", "D", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/MutatePriority;", "dragPriority", "Lkotlin/Function3;", "Landroidx/compose/foundation/gestures/AnchoredDragScope;", "Landroidx/compose/foundation/gestures/DraggableAnchors;", "anchors", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "h", "(Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "targetValue", "Lkotlin/Function4;", "anchor", "i", "(Ljava/lang/Object;Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delta", "w", "(F)F", "a", "Lkotlin/jvm/functions/Function1;", "getPositionalThreshold$foundation_release", "()Lkotlin/jvm/functions/Function1;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function0;", "getVelocityThreshold$foundation_release", "()Lkotlin/jvm/functions/Function0;", "c", "Landroidx/compose/animation/core/AnimationSpec;", "u", "()Landroidx/compose/animation/core/AnimationSpec;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/animation/core/DecayAnimationSpec;", TtmlNode.TAG_P, "()Landroidx/compose/animation/core/DecayAnimationSpec;", "e", C13832nb.f102296q, "Landroidx/compose/foundation/MutatorMutex;", "f", "Landroidx/compose/foundation/MutatorMutex;", "dragMutex", "<set-?>", "g", "Landroidx/compose/runtime/MutableState;", "o", "()Ljava/lang/Object;", "y", "(Ljava/lang/Object;)V", "t", "C", "settledValue", "Landroidx/compose/runtime/State;", "v", "j", "Landroidx/compose/runtime/MutableFloatState;", "s", "B", "(F)V", CampaignEx.JSON_KEY_AD_K, "getProgress", "getProgress$annotations", "()V", NotificationCompat.CATEGORY_PROGRESS, "r", "A", "lastVelocity", "m", CampaignEx.JSON_KEY_AD_Q, "z", "dragTarget", "()Landroidx/compose/foundation/gestures/DraggableAnchors;", "setAnchors", "(Landroidx/compose/foundation/gestures/DraggableAnchors;)V", "androidx/compose/foundation/gestures/AnchoredDraggableState$anchoredDragScope$1", "Landroidx/compose/foundation/gestures/AnchoredDraggableState$anchoredDragScope$1;", "anchoredDragScope", "Companion", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@Stable
@ExperimentalFoundationApi
@SourceDebugExtension
public final class AnchoredDraggableState<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Function1 positionalThreshold;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function0 velocityThreshold;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final AnimationSpec snapAnimationSpec;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final DecayAnimationSpec decayAnimationSpec;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Function1 confirmValueChange;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final MutableState currentValue;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final MutableState settledValue;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final MutatorMutex dragMutex = new MutatorMutex();

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final State targetValue = SnapshotStateKt.m15822e(new Function0<T>() { // from class: androidx.compose.foundation.gestures.AnchoredDraggableState$targetValue$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Object objMo4664b;
            Object objM4472q = this.f6327g.m4472q();
            if (objM4472q != null) {
                return objM4472q;
            }
            AnchoredDraggableState anchoredDraggableState = this.f6327g;
            if (!Float.isNaN(anchoredDraggableState.m4483s()) && (objMo4664b = anchoredDraggableState.m4478m().mo4664b(anchoredDraggableState.m4483s())) != null) {
                return objMo4664b;
            }
            return anchoredDraggableState.m4480o();
        }
    });

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final MutableFloatState offset = PrimitiveSnapshotStateKt.m15370a(Float.NaN);

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final State progress = SnapshotStateKt.m15821d(SnapshotStateKt.m15834q(), new Function0<Float>() { // from class: androidx.compose.foundation.gestures.AnchoredDraggableState$progress$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Float invoke() {
            float fMo4667e = this.f6326g.m4478m().mo4667e(this.f6326g.m4484t());
            float fMo4667e2 = this.f6326g.m4478m().mo4667e(this.f6326g.m4486v()) - fMo4667e;
            float fAbs = Math.abs(fMo4667e2);
            float f3 = 1.0f;
            if (!Float.isNaN(fAbs) && fAbs > 1.0E-6f) {
                float fM4488x = (this.f6326g.m4488x() - fMo4667e) / fMo4667e2;
                if (fM4488x < 1.0E-6f) {
                    f3 = 0.0f;
                } else if (fM4488x <= 0.999999f) {
                    f3 = fM4488x;
                }
            }
            return Float.valueOf(f3);
        }
    });

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final MutableFloatState lastVelocity = PrimitiveSnapshotStateKt.m15370a(0.0f);

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final MutableState dragTarget = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final MutableState anchors = SnapshotStateKt__SnapshotStateKt.m15856e(AnchoredDraggableKt.m4425k(), null, 2, null);

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final AnchoredDraggableState$anchoredDragScope$1 anchoredDragScope = new AnchoredDraggableState$anchoredDragScope$1(this);

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.AnchoredDraggableState$1 */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "it", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, m150672k = 3, m150673mv = {1, 8, 0})
    final class C06171 extends Lambda implements Function1<Object, Boolean> {

        /* JADX INFO: renamed from: g */
        public static final C06171 f6292g = new C06171();

        C06171() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.AnchoredDraggableState$2 */
    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "it", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, m150672k = 3, m150673mv = {1, 8, 0})
    final class C06182 extends Lambda implements Function1<Object, Boolean> {

        /* JADX INFO: renamed from: g */
        public static final C06182 f6293g = new C06182();

        C06182() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            return Boolean.TRUE;
        }
    }

    public AnchoredDraggableState(Object obj, Function1 function1, Function0 function0, AnimationSpec animationSpec, DecayAnimationSpec decayAnimationSpec, Function1 function2) {
        this.positionalThreshold = function1;
        this.velocityThreshold = function0;
        this.snapAnimationSpec = animationSpec;
        this.decayAnimationSpec = decayAnimationSpec;
        this.confirmValueChange = function2;
        this.currentValue = SnapshotStateKt__SnapshotStateKt.m15856e(obj, null, 2, null);
        this.settledValue = SnapshotStateKt__SnapshotStateKt.m15856e(obj, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public final void m4459A(float f3) {
        this.lastVelocity.mo15325o(f3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public final void m4460B(float f3) {
        this.offset.mo15325o(f3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public final void m4461C(Object obj) {
        this.settledValue.setValue(obj);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ Object m4469j(AnchoredDraggableState anchoredDraggableState, MutatePriority mutatePriority, Function3 function3, Continuation continuation, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            mutatePriority = MutatePriority.Default;
        }
        return anchoredDraggableState.m4476h(mutatePriority, function3, continuation);
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ Object m4470k(AnchoredDraggableState anchoredDraggableState, Object obj, MutatePriority mutatePriority, Function4 function4, Continuation continuation, int i3, Object obj2) {
        if ((i3 & 2) != 0) {
            mutatePriority = MutatePriority.Default;
        }
        return anchoredDraggableState.m4477i(obj, mutatePriority, function4, continuation);
    }

    /* JADX INFO: renamed from: l */
    private final Object m4471l(float offset, Object currentValue, float velocity) {
        DraggableAnchors draggableAnchorsM4478m = m4478m();
        float fMo4667e = draggableAnchorsM4478m.mo4667e(currentValue);
        float fFloatValue = ((Number) this.velocityThreshold.invoke()).floatValue();
        if (fMo4667e == offset || Float.isNaN(fMo4667e)) {
            return currentValue;
        }
        if (Math.abs(velocity) >= Math.abs(fFloatValue)) {
            Object objMo4663a = draggableAnchorsM4478m.mo4663a(offset, Math.signum(velocity) > 0.0f);
            Intrinsics.m151741g(objMo4663a);
            return objMo4663a;
        }
        Object objMo4663a2 = draggableAnchorsM4478m.mo4663a(offset, offset - fMo4667e > 0.0f);
        Intrinsics.m151741g(objMo4663a2);
        return Math.abs(fMo4667e - offset) <= Math.abs(((Number) this.positionalThreshold.invoke(Float.valueOf(Math.abs(fMo4667e - draggableAnchorsM4478m.mo4667e(objMo4663a2))))).floatValue()) ? currentValue : objMo4663a2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public final Object m4472q() {
        return this.dragTarget.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public final void m4473y(Object obj) {
        this.currentValue.setValue(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public final void m4474z(Object obj) {
        this.dragTarget.setValue(obj);
    }

    /* JADX INFO: renamed from: D */
    public final Object m4475D(float f3, Continuation continuation) {
        Object objM4480o = m4480o();
        Object objM4471l = m4471l(m4488x(), objM4480o, f3);
        return ((Boolean) this.confirmValueChange.invoke(objM4471l)).booleanValue() ? AnchoredDraggableKt.m4423i(this, objM4471l, f3, continuation) : AnchoredDraggableKt.m4423i(this, objM4480o, f3, continuation);
    }

    /* JADX INFO: renamed from: h */
    public final Object m4476h(MutatePriority mutatePriority, Function3 function3, Continuation continuation) {
        Object objM4177d = this.dragMutex.m4177d(mutatePriority, new AnchoredDraggableState$anchoredDrag$2(this, function3, null), continuation);
        return objM4177d == IntrinsicsKt.m151432f() ? objM4177d : Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: i */
    public final Object m4477i(Object obj, MutatePriority mutatePriority, Function4 function4, Continuation continuation) throws Throwable {
        AnchoredDraggableState$anchoredDrag$3 anchoredDraggableState$anchoredDrag$3;
        AnchoredDraggableState<T> anchoredDraggableState;
        if (continuation instanceof AnchoredDraggableState$anchoredDrag$3) {
            anchoredDraggableState$anchoredDrag$3 = (AnchoredDraggableState$anchoredDrag$3) continuation;
            int i3 = anchoredDraggableState$anchoredDrag$3.f6312o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anchoredDraggableState$anchoredDrag$3.f6312o = i3 - Integer.MIN_VALUE;
            } else {
                anchoredDraggableState$anchoredDrag$3 = new AnchoredDraggableState$anchoredDrag$3(this, continuation);
            }
        } else {
            anchoredDraggableState$anchoredDrag$3 = new AnchoredDraggableState$anchoredDrag$3(this, continuation);
        }
        Object obj2 = anchoredDraggableState$anchoredDrag$3.f6310m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = anchoredDraggableState$anchoredDrag$3.f6312o;
        if (i4 == 0) {
            ResultKt.m150695b(obj2);
            if (m4478m().mo4665c(obj)) {
                try {
                    MutatorMutex mutatorMutex = this.dragMutex;
                    AnchoredDraggableState$anchoredDrag$4 anchoredDraggableState$anchoredDrag$4 = new AnchoredDraggableState$anchoredDrag$4(this, obj, function4, null);
                    anchoredDraggableState$anchoredDrag$3.f6309l = this;
                    anchoredDraggableState$anchoredDrag$3.f6312o = 1;
                    if (mutatorMutex.m4177d(mutatePriority, anchoredDraggableState$anchoredDrag$4, anchoredDraggableState$anchoredDrag$3) == objF) {
                        return objF;
                    }
                    anchoredDraggableState = this;
                    anchoredDraggableState.m4474z(null);
                } catch (Throwable th) {
                    th = th;
                    anchoredDraggableState = this;
                    anchoredDraggableState.m4474z(null);
                    throw th;
                }
            } else if (((Boolean) this.confirmValueChange.invoke(obj)).booleanValue()) {
                m4461C(obj);
                m4473y(obj);
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            anchoredDraggableState = (AnchoredDraggableState) anchoredDraggableState$anchoredDrag$3.f6309l;
            try {
                ResultKt.m150695b(obj2);
                anchoredDraggableState.m4474z(null);
            } catch (Throwable th2) {
                th = th2;
                anchoredDraggableState.m4474z(null);
                throw th;
            }
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: m */
    public final DraggableAnchors m4478m() {
        return (DraggableAnchors) this.anchors.getValue();
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final Function1 getConfirmValueChange() {
        return this.confirmValueChange;
    }

    /* JADX INFO: renamed from: o */
    public final Object m4480o() {
        return this.currentValue.getValue();
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final DecayAnimationSpec getDecayAnimationSpec() {
        return this.decayAnimationSpec;
    }

    /* JADX INFO: renamed from: r */
    public final float m4482r() {
        return this.lastVelocity.mo15227c();
    }

    /* JADX INFO: renamed from: s */
    public final float m4483s() {
        return this.offset.mo15227c();
    }

    /* JADX INFO: renamed from: t */
    public final Object m4484t() {
        return this.settledValue.getValue();
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final AnimationSpec getSnapAnimationSpec() {
        return this.snapAnimationSpec;
    }

    /* JADX INFO: renamed from: v */
    public final Object m4486v() {
        return this.targetValue.getValue();
    }

    /* JADX INFO: renamed from: w */
    public final float m4487w(float delta) {
        return RangesKt.m151911l((Float.isNaN(m4483s()) ? 0.0f : m4483s()) + delta, m4478m().mo4666d(), m4478m().mo4668f());
    }

    /* JADX INFO: renamed from: x */
    public final float m4488x() {
        if (Float.isNaN(m4483s())) {
            throw new IllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        }
        return m4483s();
    }
}
