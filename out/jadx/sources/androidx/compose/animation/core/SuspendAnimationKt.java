package androidx.compose.animation.core;

import androidx.compose.p005ui.MotionDurationScale;
import androidx.compose.runtime.MonotonicFrameClockKt;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000p\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ar\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u000426\u0010\f\u001a2\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006H\u0086@¢\u0006\u0004\b\r\u0010\u000e\u001a`\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u000f26\u0010\f\u001a2\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006H\u0086@¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0098\u0001\u0010\u0017\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0012\"\b\b\u0001\u0010\u0014*\u00020\u00132\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00152\u0006\u0010\u0001\u001a\u00028\u00002\u0006\u0010\u0002\u001a\u00028\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u000426\u0010\f\u001a2\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006H\u0086@¢\u0006\u0004\b\u0017\u0010\u0018\u001ay\u0010\u001f\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0012\"\b\b\u0001\u0010\u0014*\u00020\u0013*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00192\u0006\u0010\u0002\u001a\u00028\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\b\b\u0002\u0010\u001b\u001a\u00020\u001a2%\b\u0002\u0010\f\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001d\u0012\u0004\u0012\u00020\u000b0\u001c¢\u0006\u0002\b\u001eH\u0086@¢\u0006\u0004\b\u001f\u0010 \u001ao\u0010\"\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0012\"\b\b\u0001\u0010\u0014*\u00020\u0013*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00192\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000!2\b\b\u0002\u0010\u001b\u001a\u00020\u001a2%\b\u0002\u0010\f\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001d\u0012\u0004\u0012\u00020\u000b0\u001c¢\u0006\u0002\b\u001eH\u0086@¢\u0006\u0004\b\"\u0010#\u001au\u0010(\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0012\"\b\b\u0001\u0010\u0014*\u00020\u0013*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00192\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010$2\b\b\u0002\u0010'\u001a\u00020&2%\b\u0002\u0010\f\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001d\u0012\u0004\u0012\u00020\u000b0\u001c¢\u0006\u0002\b\u001eH\u0080@¢\u0006\u0004\b(\u0010)\u001aY\u0010-\u001a\u00028\u0000\"\u0004\b\u0000\u0010*\"\u0004\b\u0001\u0010\u0012\"\b\b\u0002\u0010\u0014*\u00020\u0013*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020$2!\u0010,\u001a\u001d\u0012\u0013\u0012\u00110&¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(+\u0012\u0004\u0012\u00028\u00000\u001cH\u0082@¢\u0006\u0004\b-\u0010.\u001aC\u00100\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0012\"\b\b\u0001\u0010\u0014*\u00020\u0013*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001d2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0019H\u0000¢\u0006\u0004\b0\u00101\u001a\u008c\u0001\u00104\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0012\"\b\b\u0001\u0010\u0014*\u00020\u0013*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001d2\u0006\u0010+\u001a\u00020&2\u0006\u00102\u001a\u00020\u00002\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010$2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00192#\u0010\f\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001d\u0012\u0004\u0012\u00020\u000b0\u001c¢\u0006\u0002\b\u001eH\u0002¢\u0006\u0004\b4\u00105\u001a\u008c\u0001\u00107\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0012\"\b\b\u0001\u0010\u0014*\u00020\u0013*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001d2\u0006\u0010+\u001a\u00020&2\u0006\u00106\u001a\u00020&2\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010$2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00192#\u0010\f\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001d\u0012\u0004\u0012\u00020\u000b0\u001c¢\u0006\u0002\b\u001eH\u0002¢\u0006\u0004\b7\u00108\"\u0018\u00102\u001a\u00020\u0000*\u0002098@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;¨\u0006<"}, m150671d2 = {"", "initialValue", "targetValue", "initialVelocity", "Landroidx/compose/animation/core/AnimationSpec;", "animationSpec", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "value", "velocity", "", "block", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(FFFLandroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/animation/core/FloatDecayAnimationSpec;", "g", "(FFLandroidx/compose/animation/core/FloatDecayAnimationSpec;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/compose/animation/core/AnimationVector;", "V", "Landroidx/compose/animation/core/TwoWayConverter;", "typeConverter", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/animation/core/TwoWayConverter;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/animation/core/AnimationState;", "", "sequentialAnimation", "Lkotlin/Function1;", "Landroidx/compose/animation/core/AnimationScope;", "Lkotlin/ExtensionFunctionType;", "j", "(Landroidx/compose/animation/core/AnimationState;Ljava/lang/Object;Landroidx/compose/animation/core/AnimationSpec;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/animation/core/DecayAnimationSpec;", "h", "(Landroidx/compose/animation/core/AnimationState;Landroidx/compose/animation/core/DecayAnimationSpec;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/animation/core/Animation;", "animation", "", "startTimeNanos", "c", "(Landroidx/compose/animation/core/AnimationState;Landroidx/compose/animation/core/Animation;JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "R", "frameTimeNanos", "onFrame", "l", "(Landroidx/compose/animation/core/Animation;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "state", TtmlNode.TAG_P, "(Landroidx/compose/animation/core/AnimationScope;Landroidx/compose/animation/core/AnimationState;)V", "durationScale", "anim", C13832nb.f102296q, "(Landroidx/compose/animation/core/AnimationScope;JFLandroidx/compose/animation/core/Animation;Landroidx/compose/animation/core/AnimationState;Lkotlin/jvm/functions/Function1;)V", "playTimeNanos", "m", "(Landroidx/compose/animation/core/AnimationScope;JJLandroidx/compose/animation/core/Animation;Landroidx/compose/animation/core/AnimationState;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/coroutines/CoroutineContext;", "o", "(Lkotlin/coroutines/CoroutineContext;)F", "animation-core_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SuspendAnimationKt {
    /* JADX INFO: renamed from: b */
    public static final Object m3547b(float f3, float f4, float f5, AnimationSpec animationSpec, Function2 function2, Continuation continuation) {
        Object objM3549d = m3549d(VectorConvertersKt.m3696i(FloatCompanionObject.f175956a), Boxing.m151436d(f3), Boxing.m151436d(f4), Boxing.m151436d(f5), animationSpec, function2, continuation);
        return objM3549d == IntrinsicsKt.m151432f() ? objM3549d : Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x012b  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX INFO: renamed from: c */
    public static final Object m3548c(final AnimationState animationState, final Animation animation, long j3, final Function1 function1, Continuation continuation) {
        SuspendAnimationKt$animate$4 suspendAnimationKt$animate$4;
        Ref.ObjectRef objectRef;
        Function1 function2;
        AnimationState animationState2;
        AnimationScope animationScope;
        AnimationScope animationScope2;
        Function1<Long, Unit> function3;
        final AnimationState animationState3 = animationState;
        Animation animation2 = animation;
        if (continuation instanceof SuspendAnimationKt$animate$4) {
            suspendAnimationKt$animate$4 = (SuspendAnimationKt$animate$4) continuation;
            int i3 = suspendAnimationKt$animate$4.f5172q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                suspendAnimationKt$animate$4.f5172q = i3 - Integer.MIN_VALUE;
            } else {
                suspendAnimationKt$animate$4 = new SuspendAnimationKt$animate$4(continuation);
            }
        } else {
            suspendAnimationKt$animate$4 = new SuspendAnimationKt$animate$4(continuation);
        }
        SuspendAnimationKt$animate$4 suspendAnimationKt$animate$5 = suspendAnimationKt$animate$4;
        Object obj = suspendAnimationKt$animate$5.f5171p;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = suspendAnimationKt$animate$5.f5172q;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            final Object objMo3220e = animation2.mo3220e(0L);
            final AnimationVector animationVectorMo3222g = animation2.mo3222g(0L);
            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            try {
                if (j3 == Long.MIN_VALUE) {
                    final float fM3560o = m3560o(suspendAnimationKt$animate$5.getContext());
                    Function1<Long, Unit> function4 = new Function1<Long, Unit>() { // from class: androidx.compose.animation.core.SuspendAnimationKt$animate$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m3564b(long j4) {
                            Ref.ObjectRef objectRef3 = objectRef2;
                            Object obj2 = objMo3220e;
                            TwoWayConverter typeConverter = animation.getTypeConverter();
                            AnimationVector animationVector = animationVectorMo3222g;
                            Object mutableTargetValue = animation.getMutableTargetValue();
                            final AnimationState animationState4 = animationState;
                            AnimationScope animationScope3 = new AnimationScope(obj2, typeConverter, animationVector, j4, mutableTargetValue, j4, true, new Function0<Unit>() { // from class: androidx.compose.animation.core.SuspendAnimationKt$animate$6.1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168108invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168108invoke() {
                                    animationState4.m3267v(false);
                                }
                            });
                            SuspendAnimationKt.m3559n(animationScope3, j4, fM3560o, animation, animationState, function1);
                            objectRef3.f175969b = animationScope3;
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            m3564b(((Number) obj2).longValue());
                            return Unit.f175455a;
                        }
                    };
                    suspendAnimationKt$animate$5.f5167l = animationState3;
                    suspendAnimationKt$animate$5.f5168m = animation2;
                    function2 = function1;
                    suspendAnimationKt$animate$5.f5169n = function2;
                    suspendAnimationKt$animate$5.f5170o = objectRef2;
                    suspendAnimationKt$animate$5.f5172q = 1;
                    if (m3557l(animation2, function4, suspendAnimationKt$animate$5) == objF) {
                        return objF;
                    }
                } else {
                    function2 = function1;
                    try {
                        AnimationScope animationScope3 = new AnimationScope(objMo3220e, animation.getTypeConverter(), animationVectorMo3222g, j3, animation.getMutableTargetValue(), j3, true, new Function0<Unit>() { // from class: androidx.compose.animation.core.SuspendAnimationKt$animate$7
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168109invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168109invoke() {
                                animationState3.m3267v(false);
                            }
                        });
                        objectRef2 = objectRef2;
                        m3559n(animationScope3, j3, m3560o(suspendAnimationKt$animate$5.getContext()), animation, animationState, function1);
                        objectRef2.f175969b = animationScope3;
                    } catch (CancellationException e3) {
                        e = e3;
                        objectRef2 = objectRef2;
                        objectRef = objectRef2;
                        animationScope = (AnimationScope) objectRef.f175969b;
                        if (animationScope != null) {
                            animationScope.m3241k(false);
                        }
                        animationScope2 = (AnimationScope) objectRef.f175969b;
                        if (animationScope2 != null && animationScope2.getLastFrameTimeNanos() == animationState3.getLastFrameTimeNanos()) {
                            animationState3.m3267v(false);
                        }
                        throw e;
                    }
                }
                animationState2 = animationState3;
                objectRef = objectRef2;
            } catch (CancellationException e4) {
                e = e4;
            }
        } else {
            if (i4 != 1 && i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) suspendAnimationKt$animate$5.f5170o;
            Function1 function5 = (Function1) suspendAnimationKt$animate$5.f5169n;
            Animation animation3 = (Animation) suspendAnimationKt$animate$5.f5168m;
            animationState2 = (AnimationState) suspendAnimationKt$animate$5.f5167l;
            try {
                ResultKt.m150695b(obj);
                function2 = function5;
                animation2 = animation3;
            } catch (CancellationException e5) {
                e = e5;
                animationState3 = animationState2;
                animationScope = (AnimationScope) objectRef.f175969b;
                if (animationScope != null) {
                    animationScope.m3241k(false);
                }
                animationScope2 = (AnimationScope) objectRef.f175969b;
                if (animationScope2 != null) {
                    animationState3.m3267v(false);
                }
                throw e;
            }
        }
        do {
            Object obj2 = objectRef.f175969b;
            Intrinsics.m151741g(obj2);
            if (!((AnimationScope) obj2).m3238h()) {
                return Unit.f175455a;
            }
            final float fM3560o2 = m3560o(suspendAnimationKt$animate$5.getContext());
            final Ref.ObjectRef objectRef3 = objectRef;
            final Animation animation4 = animation2;
            final AnimationState animationState4 = animationState2;
            final Function1 function6 = function2;
            function3 = new Function1<Long, Unit>() { // from class: androidx.compose.animation.core.SuspendAnimationKt$animate$9
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m3565b(long j4) {
                    Object obj3 = objectRef3.f175969b;
                    Intrinsics.m151741g(obj3);
                    SuspendAnimationKt.m3559n((AnimationScope) obj3, j4, fM3560o2, animation4, animationState4, function6);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                    m3565b(((Number) obj3).longValue());
                    return Unit.f175455a;
                }
            };
            suspendAnimationKt$animate$5.f5167l = animationState2;
            suspendAnimationKt$animate$5.f5168m = animation2;
            suspendAnimationKt$animate$5.f5169n = function2;
            suspendAnimationKt$animate$5.f5170o = objectRef;
            suspendAnimationKt$animate$5.f5172q = 2;
        } while (m3557l(animation2, function3, suspendAnimationKt$animate$5) != objF);
        return objF;
    }

    /* JADX INFO: renamed from: d */
    public static final Object m3549d(final TwoWayConverter twoWayConverter, Object obj, Object obj2, Object obj3, AnimationSpec animationSpec, final Function2 function2, Continuation continuation) {
        AnimationVector animationVectorM3302g;
        if (obj3 == null || (animationVectorM3302g = (AnimationVector) twoWayConverter.getConvertToVector().invoke(obj3)) == null) {
            animationVectorM3302g = AnimationVectorsKt.m3302g((AnimationVector) twoWayConverter.getConvertToVector().invoke(obj));
        }
        Object objM3551f = m3551f(new AnimationState(twoWayConverter, obj, animationVectorM3302g, 0L, 0L, false, 56, null), new TargetBasedAnimation(animationSpec, twoWayConverter, obj, obj2, animationVectorM3302g), 0L, new Function1<AnimationScope<Object, AnimationVector>, Unit>() { // from class: androidx.compose.animation.core.SuspendAnimationKt$animate$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m3562b(AnimationScope animationScope) {
                function2.invoke(animationScope.m3235e(), twoWayConverter.getConvertFromVector().invoke(animationScope.getVelocityVector()));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj4) {
                m3562b((AnimationScope) obj4);
                return Unit.f175455a;
            }
        }, continuation, 2, null);
        return objM3551f == IntrinsicsKt.m151432f() ? objM3551f : Unit.f175455a;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ Object m3550e(float f3, float f4, float f5, AnimationSpec animationSpec, Function2 function2, Continuation continuation, int i3, Object obj) {
        float f6 = (i3 & 4) != 0 ? 0.0f : f5;
        if ((i3 & 8) != 0) {
            animationSpec = AnimationSpecKt.m3256l(0.0f, 0.0f, null, 7, null);
        }
        return m3547b(f3, f4, f6, animationSpec, function2, continuation);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ Object m3551f(AnimationState animationState, Animation animation, long j3, Function1 function1, Continuation continuation, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            j3 = Long.MIN_VALUE;
        }
        long j4 = j3;
        if ((i3 & 4) != 0) {
            function1 = new Function1() { // from class: androidx.compose.animation.core.SuspendAnimationKt$animate$5
                /* JADX INFO: renamed from: b */
                public final void m3563b(AnimationScope animationScope) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m3563b((AnimationScope) obj2);
                    return Unit.f175455a;
                }
            };
        }
        return m3548c(animationState, animation, j4, function1, continuation);
    }

    /* JADX INFO: renamed from: g */
    public static final Object m3552g(float f3, float f4, FloatDecayAnimationSpec floatDecayAnimationSpec, final Function2 function2, Continuation continuation) {
        Object objM3551f = m3551f(AnimationStateKt.m3272c(f3, f4, 0L, 0L, false, 28, null), AnimationKt.m3224a(floatDecayAnimationSpec, f3, f4), 0L, new Function1<AnimationScope<Float, AnimationVector1D>, Unit>() { // from class: androidx.compose.animation.core.SuspendAnimationKt$animateDecay$2
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m3566b(AnimationScope animationScope) {
                function2.invoke(animationScope.m3235e(), Float.valueOf(((AnimationVector1D) animationScope.getVelocityVector()).getValue()));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m3566b((AnimationScope) obj);
                return Unit.f175455a;
            }
        }, continuation, 2, null);
        return objM3551f == IntrinsicsKt.m151432f() ? objM3551f : Unit.f175455a;
    }

    /* JADX INFO: renamed from: h */
    public static final Object m3553h(AnimationState animationState, DecayAnimationSpec decayAnimationSpec, boolean z2, Function1 function1, Continuation continuation) {
        Object objM3548c = m3548c(animationState, new DecayAnimation(decayAnimationSpec, animationState.getTypeConverter(), animationState.getValue(), animationState.getVelocityVector()), z2 ? animationState.getLastFrameTimeNanos() : Long.MIN_VALUE, function1, continuation);
        return objM3548c == IntrinsicsKt.m151432f() ? objM3548c : Unit.f175455a;
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ Object m3554i(AnimationState animationState, DecayAnimationSpec decayAnimationSpec, boolean z2, Function1 function1, Continuation continuation, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = false;
        }
        if ((i3 & 4) != 0) {
            function1 = new Function1() { // from class: androidx.compose.animation.core.SuspendAnimationKt$animateDecay$4
                /* JADX INFO: renamed from: b */
                public final void m3567b(AnimationScope animationScope) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m3567b((AnimationScope) obj2);
                    return Unit.f175455a;
                }
            };
        }
        return m3553h(animationState, decayAnimationSpec, z2, function1, continuation);
    }

    /* JADX INFO: renamed from: j */
    public static final Object m3555j(AnimationState animationState, Object obj, AnimationSpec animationSpec, boolean z2, Function1 function1, Continuation continuation) {
        Object objM3548c = m3548c(animationState, new TargetBasedAnimation(animationSpec, animationState.getTypeConverter(), animationState.getValue(), obj, animationState.getVelocityVector()), z2 ? animationState.getLastFrameTimeNanos() : Long.MIN_VALUE, function1, continuation);
        return objM3548c == IntrinsicsKt.m151432f() ? objM3548c : Unit.f175455a;
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ Object m3556k(AnimationState animationState, Object obj, AnimationSpec animationSpec, boolean z2, Function1 function1, Continuation continuation, int i3, Object obj2) {
        if ((i3 & 2) != 0) {
            animationSpec = AnimationSpecKt.m3256l(0.0f, 0.0f, null, 7, null);
        }
        AnimationSpec animationSpec2 = animationSpec;
        boolean z3 = (i3 & 4) != 0 ? false : z2;
        if ((i3 & 8) != 0) {
            function1 = new Function1() { // from class: androidx.compose.animation.core.SuspendAnimationKt$animateTo$2
                /* JADX INFO: renamed from: b */
                public final void m3568b(AnimationScope animationScope) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                    m3568b((AnimationScope) obj3);
                    return Unit.f175455a;
                }
            };
        }
        return m3555j(animationState, obj, animationSpec2, z3, function1, continuation);
    }

    /* JADX INFO: renamed from: l */
    private static final Object m3557l(Animation animation, final Function1 function1, Continuation continuation) {
        return animation.getIsInfinite() ? InfiniteAnimationPolicyKt.m3370a(function1, continuation) : MonotonicFrameClockKt.m15291c(new Function1<Long, Object>() { // from class: androidx.compose.animation.core.SuspendAnimationKt$callWithFrameNanos$2
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final Object m3569b(long j3) {
                return function1.invoke(Long.valueOf(j3));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m3569b(((Number) obj).longValue());
            }
        }, continuation);
    }

    /* JADX INFO: renamed from: m */
    private static final void m3558m(AnimationScope animationScope, long j3, long j4, Animation animation, AnimationState animationState, Function1 function1) {
        animationScope.m3240j(j3);
        animationScope.m3242l(animation.mo3220e(j4));
        animationScope.m3243m(animation.mo3222g(j4));
        if (animation.mo3217b(j4)) {
            animationScope.m3239i(animationScope.getLastFrameTimeNanos());
            animationScope.m3241k(false);
        }
        m3561p(animationScope, animationState);
        function1.invoke(animationScope);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final void m3559n(AnimationScope animationScope, long j3, float f3, Animation animation, AnimationState animationState, Function1 function1) {
        m3558m(animationScope, j3, f3 == 0.0f ? animation.getDurationNanos() : (long) ((j3 - animationScope.getStartTimeNanos()) / f3), animation, animationState, function1);
    }

    /* JADX INFO: renamed from: o */
    public static final float m3560o(CoroutineContext coroutineContext) {
        MotionDurationScale motionDurationScale = (MotionDurationScale) coroutineContext.get(MotionDurationScale.INSTANCE);
        float fMo4053j0 = motionDurationScale != null ? motionDurationScale.mo4053j0() : 1.0f;
        if (!(fMo4053j0 >= 0.0f)) {
            PreconditionsKt.m3444b("negative scale factor");
        }
        return fMo4053j0;
    }

    /* JADX INFO: renamed from: p */
    public static final void m3561p(AnimationScope animationScope, AnimationState animationState) {
        animationState.m3268w(animationScope.m3235e());
        AnimationVectorsKt.m3301f(animationState.getVelocityVector(), animationScope.getVelocityVector());
        animationState.m3265s(animationScope.getFinishedTimeNanos());
        animationState.m3266u(animationScope.getLastFrameTimeNanos());
        animationState.m3267v(animationScope.m3238h());
    }
}
