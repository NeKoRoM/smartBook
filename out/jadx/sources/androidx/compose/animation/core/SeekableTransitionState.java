package androidx.compose.animation.core;

import androidx.collection.MutableObjectList;
import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 Z*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0002[\\J\u000f\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0003H\u0082@¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0003H\u0082@¢\u0006\u0004\b\b\u0010\u0007J\u0010\u0010\t\u001a\u00020\u0003H\u0082@¢\u0006\u0004\b\t\u0010\u0007J\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0003H\u0082@¢\u0006\u0004\b\u0010\u0010\u0007J\u0010\u0010\u0011\u001a\u00020\u0003H\u0082@¢\u0006\u0004\b\u0011\u0010\u0007J\u000f\u0010\u0012\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u000f\u0010\u0013\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0013\u0010\u0005J\u001d\u0010\u0016\u001a\u00020\u00032\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0003H\u0010¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u001a\u0010\u0005R+\u0010!\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00028\u00008V@PX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e\"\u0004\b\u001f\u0010 R+\u0010%\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00028\u00008V@PX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u001e\"\u0004\b$\u0010 R\"\u0010)\u001a\u00028\u00008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b$\u0010&\u001a\u0004\b'\u0010\u001e\"\u0004\b(\u0010 R\u001e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\"\u0010/\u001a\u00020\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b,\u0010-\"\u0004\b\u0001\u0010.R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u0003008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u00101R+\u0010:\u001a\u0002032\u0006\u0010\u001b\u001a\u0002038G@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R*\u0010B\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010;8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001a\u0010H\u001a\u00020C8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0016\u0010J\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010\u0019R\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020\n0K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010Q\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR \u0010U\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010W\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010FR \u0010Y\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010T¨\u0006]"}, m150671d2 = {"Landroidx/compose/animation/core/SeekableTransitionState;", "S", "Landroidx/compose/animation/core/TransitionState;", "", "C", "()V", "M", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "B", "A", "Landroidx/compose/animation/core/SeekableTransitionState$SeekingAnimationState;", "animation", "", "deltaPlayTimeNanos", "L", "(Landroidx/compose/animation/core/SeekableTransitionState$SeekingAnimationState;J)V", "U", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "I", "N", "Landroidx/compose/animation/core/Transition;", "transition", "f", "(Landroidx/compose/animation/core/Transition;)V", "g", "J", "K", "<set-?>", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/runtime/MutableState;", "()Ljava/lang/Object;", "R", "(Ljava/lang/Object;)V", "targetState", "c", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "currentState", "Ljava/lang/Object;", "D", "O", "composedTargetState", "e", "Landroidx/compose/animation/core/Transition;", "H", "()J", "(J)V", "totalDurationNanos", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "recalculateTotalDurationNanos", "", "h", "Landroidx/compose/runtime/MutableFloatState;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "()F", "Q", "(F)V", "fraction", "Lkotlinx/coroutines/CancellableContinuation;", "i", "Lkotlinx/coroutines/CancellableContinuation;", "E", "()Lkotlinx/coroutines/CancellableContinuation;", "P", "(Lkotlinx/coroutines/CancellableContinuation;)V", "compositionContinuation", "Lkotlinx/coroutines/sync/Mutex;", "j", "Lkotlinx/coroutines/sync/Mutex;", "F", "()Lkotlinx/coroutines/sync/Mutex;", "compositionContinuationMutex", CampaignEx.JSON_KEY_AD_K, "lastFrameTimeNanos", "Landroidx/collection/MutableObjectList;", "l", "Landroidx/collection/MutableObjectList;", "initialValueAnimations", "m", "Landroidx/compose/animation/core/SeekableTransitionState$SeekingAnimationState;", "currentAnimation", "Lkotlin/Function1;", C13832nb.f102296q, "Lkotlin/jvm/functions/Function1;", "firstFrameLambda", "o", "durationScale", TtmlNode.TAG_P, "animateOneFrameLambda", CampaignEx.JSON_KEY_AD_Q, "Companion", "SeekingAnimationState", "animation-core_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SeekableTransitionState<S> extends TransitionState<S> {

    /* JADX INFO: renamed from: q */
    private static final Companion f5068q = new Companion(null);

    /* JADX INFO: renamed from: r */
    public static final int f5069r = 8;

    /* JADX INFO: renamed from: s */
    private static final AnimationVector1D f5070s = new AnimationVector1D(0.0f);

    /* JADX INFO: renamed from: t */
    private static final AnimationVector1D f5071t = new AnimationVector1D(1.0f);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final MutableState targetState;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final MutableState currentState;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Object composedTargetState;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private Transition transition;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private long totalDurationNanos;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Function0 recalculateTotalDurationNanos;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final MutableFloatState fraction;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private CancellableContinuation compositionContinuation;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Mutex compositionContinuationMutex;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private long lastFrameTimeNanos;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final MutableObjectList initialValueAnimations;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private SeekingAnimationState currentAnimation;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final Function1 firstFrameLambda;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private float durationScale;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final Function1 animateOneFrameLambda;

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, m150671d2 = {"Landroidx/compose/animation/core/SeekableTransitionState$Companion;", "", "<init>", "()V", "Landroidx/compose/animation/core/AnimationVector1D;", "ZeroVelocity", "Landroidx/compose/animation/core/AnimationVector1D;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroidx/compose/animation/core/AnimationVector1D;", "Target1", "a", "animation-core_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final AnimationVector1D m3487a() {
            return SeekableTransitionState.f5071t;
        }

        /* JADX INFO: renamed from: b */
        public final AnimationVector1D m3488b() {
            return SeekableTransitionState.f5070s;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0014\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\u000e\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR*\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\b\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010,\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010.\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010'\u001a\u0004\b \u0010)\"\u0004\b-\u0010+R\"\u00100\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\t\u001a\u0004\b\u0018\u0010\u000b\"\u0004\b/\u0010\rR\"\u00102\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\t\u001a\u0004\b\u0011\u0010\u000b\"\u0004\b1\u0010\r¨\u00063"}, m150671d2 = {"Landroidx/compose/animation/core/SeekableTransitionState$SeekingAnimationState;", "", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "a", "J", "e", "()J", C13832nb.f102296q, "(J)V", "progressNanos", "Landroidx/compose/animation/core/VectorizedAnimationSpec;", "Landroidx/compose/animation/core/AnimationVector1D;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/animation/core/VectorizedAnimationSpec;", "()Landroidx/compose/animation/core/VectorizedAnimationSpec;", "i", "(Landroidx/compose/animation/core/VectorizedAnimationSpec;)V", "animationSpec", "", "c", "Z", "h", "()Z", CampaignEx.JSON_KEY_AD_K, "(Z)V", "isComplete", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "F", "g", "()F", "o", "(F)V", "value", "Landroidx/compose/animation/core/AnimationVector1D;", "f", "()Landroidx/compose/animation/core/AnimationVector1D;", "setStart", "(Landroidx/compose/animation/core/AnimationVector1D;)V", "start", "m", "initialVelocity", "l", "durationNanos", "j", "animationSpecDuration", "animation-core_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class SeekingAnimationState {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private long progressNanos;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private VectorizedAnimationSpec animationSpec;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private boolean isComplete;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private float value;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private AnimationVector1D start = new AnimationVector1D(0.0f);

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private AnimationVector1D initialVelocity;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private long durationNanos;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private long animationSpecDuration;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final VectorizedAnimationSpec getAnimationSpec() {
            return this.animationSpec;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getAnimationSpecDuration() {
            return this.animationSpecDuration;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final long getDurationNanos() {
            return this.durationNanos;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final AnimationVector1D getInitialVelocity() {
            return this.initialVelocity;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final long getProgressNanos() {
            return this.progressNanos;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final AnimationVector1D getStart() {
            return this.start;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final float getValue() {
            return this.value;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final boolean getIsComplete() {
            return this.isComplete;
        }

        /* JADX INFO: renamed from: i */
        public final void m3497i(VectorizedAnimationSpec vectorizedAnimationSpec) {
            this.animationSpec = vectorizedAnimationSpec;
        }

        /* JADX INFO: renamed from: j */
        public final void m3498j(long j3) {
            this.animationSpecDuration = j3;
        }

        /* JADX INFO: renamed from: k */
        public final void m3499k(boolean z2) {
            this.isComplete = z2;
        }

        /* JADX INFO: renamed from: l */
        public final void m3500l(long j3) {
            this.durationNanos = j3;
        }

        /* JADX INFO: renamed from: m */
        public final void m3501m(AnimationVector1D animationVector1D) {
            this.initialVelocity = animationVector1D;
        }

        /* JADX INFO: renamed from: n */
        public final void m3502n(long j3) {
            this.progressNanos = j3;
        }

        /* JADX INFO: renamed from: o */
        public final void m3503o(float f3) {
            this.value = f3;
        }

        public String toString() {
            return "progress nanos: " + this.progressNanos + ", animationSpec: " + this.animationSpec + ", isComplete: " + this.isComplete + ", value: " + this.value + ", start: " + this.start + ", initialVelocity: " + this.initialVelocity + ", durationNanos: " + this.durationNanos + ", animationSpecDuration: " + this.animationSpecDuration;
        }
    }

    /* JADX INFO: renamed from: A */
    private final Object m3447A(Continuation continuation) {
        float fM3560o = SuspendAnimationKt.m3560o(continuation.getF175397b());
        if (fM3560o <= 0.0f) {
            m3449C();
            return Unit.f175455a;
        }
        this.durationScale = fM3560o;
        Object objM15291c = MonotonicFrameClockKt.m15291c(this.animateOneFrameLambda, continuation);
        return objM15291c == IntrinsicsKt.m151432f() ? objM15291c : Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public final Object m3448B(Continuation continuation) {
        if (this.lastFrameTimeNanos == Long.MIN_VALUE) {
            Object objM15291c = MonotonicFrameClockKt.m15291c(this.firstFrameLambda, continuation);
            return objM15291c == IntrinsicsKt.m151432f() ? objM15291c : Unit.f175455a;
        }
        Object objM3447A = m3447A(continuation);
        return objM3447A == IntrinsicsKt.m151432f() ? objM3447A : Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public final void m3449C() {
        Transition transition = this.transition;
        if (transition != null) {
            transition.m3602g();
        }
        this.initialValueAnimations.m2482o();
        if (this.currentAnimation != null) {
            this.currentAnimation = null;
            m3454Q(1.0f);
            m3453N();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public final void m3450I() {
        Transition transition = this.transition;
        if (transition == null) {
            return;
        }
        SeekingAnimationState seekingAnimationState = this.currentAnimation;
        if (seekingAnimationState == null) {
            if (this.totalDurationNanos <= 0 || m3479G() == 1.0f || Intrinsics.m151739e(mo3427a(), mo3428b())) {
                seekingAnimationState = null;
            } else {
                seekingAnimationState = new SeekingAnimationState();
                seekingAnimationState.m3503o(m3479G());
                long j3 = this.totalDurationNanos;
                seekingAnimationState.m3500l(j3);
                seekingAnimationState.m3498j(MathKt.m151832e(j3 * (1.0d - ((double) m3479G()))));
                seekingAnimationState.getStart().mo3284e(0, m3479G());
            }
        }
        if (seekingAnimationState != null) {
            seekingAnimationState.m3500l(this.totalDurationNanos);
            this.initialValueAnimations.m2479l(seekingAnimationState);
            transition.m3592J(seekingAnimationState);
        }
        this.currentAnimation = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public final void m3451L(SeekingAnimationState animation, long deltaPlayTimeNanos) {
        long progressNanos = animation.getProgressNanos() + deltaPlayTimeNanos;
        animation.m3502n(progressNanos);
        long animationSpecDuration = animation.getAnimationSpecDuration();
        if (progressNanos >= animationSpecDuration) {
            animation.m3503o(1.0f);
            return;
        }
        VectorizedAnimationSpec animationSpec = animation.getAnimationSpec();
        if (animationSpec == null) {
            animation.m3503o(VectorConvertersKt.m3698k(animation.getStart().mo3280a(0), 1.0f, progressNanos / animationSpecDuration));
            return;
        }
        AnimationVector1D start = animation.getStart();
        AnimationVector1D animationVector1D = f5071t;
        AnimationVector1D initialVelocity = animation.getInitialVelocity();
        if (initialVelocity == null) {
            initialVelocity = f5070s;
        }
        animation.m3503o(RangesKt.m151911l(((AnimationVector1D) animationSpec.mo3530e(progressNanos, start, animationVector1D, initialVelocity)).mo3280a(0), 0.0f, 1.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: M */
    public final Object m3452M(Continuation continuation) {
        SeekableTransitionState$runAnimations$1 seekableTransitionState$runAnimations$1;
        SeekableTransitionState<S> seekableTransitionState;
        if (continuation instanceof SeekableTransitionState$runAnimations$1) {
            seekableTransitionState$runAnimations$1 = (SeekableTransitionState$runAnimations$1) continuation;
            int i3 = seekableTransitionState$runAnimations$1.f5113o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                seekableTransitionState$runAnimations$1.f5113o = i3 - Integer.MIN_VALUE;
            } else {
                seekableTransitionState$runAnimations$1 = new SeekableTransitionState$runAnimations$1(this, continuation);
            }
        } else {
            seekableTransitionState$runAnimations$1 = new SeekableTransitionState$runAnimations$1(this, continuation);
        }
        Object obj = seekableTransitionState$runAnimations$1.f5111m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = seekableTransitionState$runAnimations$1.f5113o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            if (this.initialValueAnimations.m2573f() && this.currentAnimation == null) {
                return Unit.f175455a;
            }
            if (SuspendAnimationKt.m3560o(seekableTransitionState$runAnimations$1.getF175397b()) == 0.0f) {
                m3449C();
                this.lastFrameTimeNanos = Long.MIN_VALUE;
                return Unit.f175455a;
            }
            if (this.lastFrameTimeNanos == Long.MIN_VALUE) {
                Function1 function1 = this.firstFrameLambda;
                seekableTransitionState$runAnimations$1.f5110l = this;
                seekableTransitionState$runAnimations$1.f5113o = 1;
                if (MonotonicFrameClockKt.m15291c(function1, seekableTransitionState$runAnimations$1) == objF) {
                    return objF;
                }
            }
            seekableTransitionState = this;
        } else {
            if (i4 != 1 && i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            seekableTransitionState = (SeekableTransitionState) seekableTransitionState$runAnimations$1.f5110l;
            ResultKt.m150695b(obj);
        }
        do {
            if (!seekableTransitionState.initialValueAnimations.m2574g() && seekableTransitionState.currentAnimation == null) {
                seekableTransitionState.lastFrameTimeNanos = Long.MIN_VALUE;
                return Unit.f175455a;
            }
            seekableTransitionState$runAnimations$1.f5110l = seekableTransitionState;
            seekableTransitionState$runAnimations$1.f5113o = 2;
        } while (seekableTransitionState.m3447A(seekableTransitionState$runAnimations$1) != objF);
        return objF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public final void m3453N() {
        Transition transition = this.transition;
        if (transition == null) {
            return;
        }
        transition.m3591I(MathKt.m151832e(((double) m3479G()) * transition.m3613r()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public final void m3454Q(float f3) {
        this.fraction.mo15325o(f3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x0092  */
    /* JADX WARN: Code duplicated, block: B:30:0x0095  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: T */
    public final Object m3455T(Continuation continuation) {
        SeekableTransitionState$waitForComposition$1 seekableTransitionState$waitForComposition$1;
        Object objMo3428b;
        SeekableTransitionState<S> seekableTransitionState;
        Object obj;
        SeekableTransitionState<S> seekableTransitionState2;
        if (continuation instanceof SeekableTransitionState$waitForComposition$1) {
            seekableTransitionState$waitForComposition$1 = (SeekableTransitionState$waitForComposition$1) continuation;
            int i3 = seekableTransitionState$waitForComposition$1.f5137p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                seekableTransitionState$waitForComposition$1.f5137p = i3 - Integer.MIN_VALUE;
            } else {
                seekableTransitionState$waitForComposition$1 = new SeekableTransitionState$waitForComposition$1(this, continuation);
            }
        } else {
            seekableTransitionState$waitForComposition$1 = new SeekableTransitionState$waitForComposition$1(this, continuation);
        }
        Object obj2 = seekableTransitionState$waitForComposition$1.f5135n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = seekableTransitionState$waitForComposition$1.f5137p;
        if (i4 != 0) {
            if (i4 == 1) {
                Object obj3 = seekableTransitionState$waitForComposition$1.f5134m;
                seekableTransitionState = (SeekableTransitionState) seekableTransitionState$waitForComposition$1.f5133l;
                ResultKt.m150695b(obj2);
                objMo3428b = obj3;
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj = seekableTransitionState$waitForComposition$1.f5134m;
                seekableTransitionState2 = (SeekableTransitionState) seekableTransitionState$waitForComposition$1.f5133l;
                ResultKt.m150695b(obj2);
            }
            if (Intrinsics.m151739e(obj2, obj)) {
                return Unit.f175455a;
            }
            seekableTransitionState2.lastFrameTimeNanos = Long.MIN_VALUE;
            throw new CancellationException("targetState while waiting for composition");
        }
        ResultKt.m150695b(obj2);
        objMo3428b = mo3428b();
        Mutex mutex = this.compositionContinuationMutex;
        seekableTransitionState$waitForComposition$1.f5133l = this;
        seekableTransitionState$waitForComposition$1.f5134m = objMo3428b;
        seekableTransitionState$waitForComposition$1.f5137p = 1;
        if (Mutex.DefaultImpls.m159707a(mutex, null, seekableTransitionState$waitForComposition$1, 1, null) == objF) {
            return objF;
        }
        seekableTransitionState = this;
        seekableTransitionState$waitForComposition$1.f5133l = seekableTransitionState;
        seekableTransitionState$waitForComposition$1.f5134m = objMo3428b;
        seekableTransitionState$waitForComposition$1.f5137p = 2;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.m151429c(seekableTransitionState$waitForComposition$1), 1);
        cancellableContinuationImpl.m158328C();
        seekableTransitionState.m3484P(cancellableContinuationImpl);
        Mutex.DefaultImpls.m159709c(seekableTransitionState.getCompositionContinuationMutex(), null, 1, null);
        Object objM158345v = cancellableContinuationImpl.m158345v();
        if (objM158345v == IntrinsicsKt.m151432f()) {
            DebugProbesKt.m151451c(seekableTransitionState$waitForComposition$1);
        }
        if (objM158345v == objF) {
            return objF;
        }
        obj = objMo3428b;
        obj2 = objM158345v;
        seekableTransitionState2 = seekableTransitionState;
        if (Intrinsics.m151739e(obj2, obj)) {
            return Unit.f175455a;
        }
        seekableTransitionState2.lastFrameTimeNanos = Long.MIN_VALUE;
        throw new CancellationException("targetState while waiting for composition");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:33:0x00a3, please report this as an issue */
    /* JADX INFO: renamed from: U */
    public final Object m3456U(Continuation continuation) {
        C0547x32473571 c0547x32473571;
        Object objMo3428b;
        SeekableTransitionState<S> seekableTransitionState;
        Object obj;
        SeekableTransitionState<S> seekableTransitionState2;
        if (continuation instanceof C0547x32473571) {
            c0547x32473571 = (C0547x32473571) continuation;
            int i3 = c0547x32473571.f5142p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c0547x32473571.f5142p = i3 - Integer.MIN_VALUE;
            } else {
                c0547x32473571 = new C0547x32473571(this, continuation);
            }
        } else {
            c0547x32473571 = new C0547x32473571(this, continuation);
        }
        Object obj2 = c0547x32473571.f5140n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c0547x32473571.f5142p;
        if (i4 != 0) {
            if (i4 == 1) {
                Object obj3 = c0547x32473571.f5139m;
                seekableTransitionState = (SeekableTransitionState) c0547x32473571.f5138l;
                ResultKt.m150695b(obj2);
                objMo3428b = obj3;
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj = c0547x32473571.f5139m;
                seekableTransitionState2 = (SeekableTransitionState) c0547x32473571.f5138l;
                ResultKt.m150695b(obj2);
            }
            if (!Intrinsics.m151739e(obj2, obj)) {
                seekableTransitionState2.lastFrameTimeNanos = Long.MIN_VALUE;
                throw new CancellationException("snapTo() was canceled because state was changed to " + obj2 + " instead of " + obj);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj2);
        objMo3428b = mo3428b();
        Mutex mutex = this.compositionContinuationMutex;
        c0547x32473571.f5138l = this;
        c0547x32473571.f5139m = objMo3428b;
        c0547x32473571.f5142p = 1;
        if (Mutex.DefaultImpls.m159707a(mutex, null, c0547x32473571, 1, null) == objF) {
            return objF;
        }
        seekableTransitionState = this;
        if (Intrinsics.m151739e(objMo3428b, seekableTransitionState.composedTargetState)) {
            Mutex.DefaultImpls.m159709c(seekableTransitionState.compositionContinuationMutex, null, 1, null);
        } else {
            c0547x32473571.f5138l = seekableTransitionState;
            c0547x32473571.f5139m = objMo3428b;
            c0547x32473571.f5142p = 2;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.m151429c(c0547x32473571), 1);
            cancellableContinuationImpl.m158328C();
            seekableTransitionState.m3484P(cancellableContinuationImpl);
            Mutex.DefaultImpls.m159709c(seekableTransitionState.getCompositionContinuationMutex(), null, 1, null);
            Object objM158345v = cancellableContinuationImpl.m158345v();
            if (objM158345v == IntrinsicsKt.m151432f()) {
                DebugProbesKt.m151451c(c0547x32473571);
            }
            if (objM158345v == objF) {
                return objF;
            }
            obj = objMo3428b;
            obj2 = objM158345v;
            seekableTransitionState2 = seekableTransitionState;
            if (!Intrinsics.m151739e(obj2, obj)) {
                seekableTransitionState2.lastFrameTimeNanos = Long.MIN_VALUE;
                throw new CancellationException("snapTo() was canceled because state was changed to " + obj2 + " instead of " + obj);
            }
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final Object getComposedTargetState() {
        return this.composedTargetState;
    }

    /* JADX INFO: renamed from: E, reason: from getter */
    public final CancellableContinuation getCompositionContinuation() {
        return this.compositionContinuation;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final Mutex getCompositionContinuationMutex() {
        return this.compositionContinuationMutex;
    }

    /* JADX INFO: renamed from: G */
    public final float m3479G() {
        return this.fraction.mo15227c();
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final long getTotalDurationNanos() {
        return this.totalDurationNanos;
    }

    /* JADX INFO: renamed from: J */
    public final void m3481J() {
        TransitionKt.m3662e().m16834o(this, TransitionKt.f5253a, this.recalculateTotalDurationNanos);
    }

    /* JADX INFO: renamed from: K */
    public final void m3482K() {
        long j3 = this.totalDurationNanos;
        m3481J();
        long j4 = this.totalDurationNanos;
        if (j3 != j4) {
            SeekingAnimationState seekingAnimationState = this.currentAnimation;
            if (seekingAnimationState == null) {
                if (j4 != 0) {
                    m3453N();
                }
            } else {
                seekingAnimationState.m3500l(j4);
                if (seekingAnimationState.getAnimationSpec() == null) {
                    seekingAnimationState.m3498j(MathKt.m151832e((1.0d - ((double) seekingAnimationState.getStart().mo3280a(0))) * this.totalDurationNanos));
                }
            }
        }
    }

    /* JADX INFO: renamed from: O */
    public final void m3483O(Object obj) {
        this.composedTargetState = obj;
    }

    /* JADX INFO: renamed from: P */
    public final void m3484P(CancellableContinuation cancellableContinuation) {
        this.compositionContinuation = cancellableContinuation;
    }

    /* JADX INFO: renamed from: R */
    public void m3485R(Object obj) {
        this.targetState.setValue(obj);
    }

    /* JADX INFO: renamed from: S */
    public final void m3486S(long j3) {
        this.totalDurationNanos = j3;
    }

    @Override // androidx.compose.animation.core.TransitionState
    /* JADX INFO: renamed from: a */
    public Object mo3427a() {
        return this.currentState.getValue();
    }

    @Override // androidx.compose.animation.core.TransitionState
    /* JADX INFO: renamed from: b */
    public Object mo3428b() {
        return this.targetState.getValue();
    }

    @Override // androidx.compose.animation.core.TransitionState
    /* JADX INFO: renamed from: d */
    public void mo3429d(Object obj) {
        this.currentState.setValue(obj);
    }

    @Override // androidx.compose.animation.core.TransitionState
    /* JADX INFO: renamed from: f */
    public void mo3430f(Transition transition) {
        Transition transition2 = this.transition;
        if (!(transition2 == null || Intrinsics.m151739e(transition, transition2))) {
            PreconditionsKt.m3444b("An instance of SeekableTransitionState has been used in different Transitions. Previous instance: " + this.transition + ", new instance: " + transition);
        }
        this.transition = transition;
    }

    @Override // androidx.compose.animation.core.TransitionState
    /* JADX INFO: renamed from: g */
    public void mo3431g() {
        this.transition = null;
        TransitionKt.m3662e().m16832k(this);
    }
}
