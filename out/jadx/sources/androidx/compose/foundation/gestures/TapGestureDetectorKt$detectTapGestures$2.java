package androidx.compose.foundation.gestures;

import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.p005ui.input.pointer.PointerEventTimeoutCancellationException;
import androidx.compose.p005ui.input.pointer.PointerInputChange;
import androidx.compose.p005ui.input.pointer.PointerInputScope;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import io.appmetrica.analytics.BuildConfig;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2", m151441f = "TapGestureDetector.kt", m151442l = {99}, m151443m = "invokeSuspend")
final class TapGestureDetectorKt$detectTapGestures$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f6926l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f6927m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ PointerInputScope f6928n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Function3 f6929o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Function1 f6930p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ Function1 f6931q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ Function1 f6932r;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1 */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1", m151441f = "TapGestureDetector.kt", m151442l = {100, IronSourceConstants.FIRST_INSTANCE_RESULT, TsExtractor.TS_STREAM_TYPE_AC3, 141, 156, 178}, m151443m = "invokeSuspend")
    static final class C06431 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        Object f6933l;

        /* JADX INFO: renamed from: m */
        Object f6934m;

        /* JADX INFO: renamed from: n */
        Object f6935n;

        /* JADX INFO: renamed from: o */
        long f6936o;

        /* JADX INFO: renamed from: p */
        int f6937p;

        /* JADX INFO: renamed from: q */
        private /* synthetic */ Object f6938q;

        /* JADX INFO: renamed from: r */
        final /* synthetic */ CoroutineScope f6939r;

        /* JADX INFO: renamed from: s */
        final /* synthetic */ Function3 f6940s;

        /* JADX INFO: renamed from: t */
        final /* synthetic */ Function1 f6941t;

        /* JADX INFO: renamed from: u */
        final /* synthetic */ Function1 f6942u;

        /* JADX INFO: renamed from: v */
        final /* synthetic */ Function1 f6943v;

        /* JADX INFO: renamed from: w */
        final /* synthetic */ PressGestureScopeImpl f6944w;

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes13.dex */
        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        @DebugMetadata(m151440c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$1", m151441f = "TapGestureDetector.kt", m151442l = {InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS}, m151443m = "invokeSuspend")
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            int f6945l;

            /* JADX INFO: renamed from: m */
            final /* synthetic */ PressGestureScopeImpl f6946m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(PressGestureScopeImpl pressGestureScopeImpl, Continuation continuation) {
                super(2, continuation);
                this.f6946m = pressGestureScopeImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.f6946m, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f6945l;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    PressGestureScopeImpl pressGestureScopeImpl = this.f6946m;
                    this.f6945l = 1;
                    if (pressGestureScopeImpl.m4711p(this) == objF) {
                        return objF;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                }
                return Unit.f175455a;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$10, reason: invalid class name */
        /* JADX INFO: loaded from: classes12.dex */
        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        @DebugMetadata(m151440c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$10", m151441f = "TapGestureDetector.kt", m151442l = {}, m151443m = "invokeSuspend")
        static final class AnonymousClass10 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            int f6947l;

            /* JADX INFO: renamed from: m */
            final /* synthetic */ PressGestureScopeImpl f6948m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass10(PressGestureScopeImpl pressGestureScopeImpl, Continuation continuation) {
                super(2, continuation);
                this.f6948m = pressGestureScopeImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass10(this.f6948m, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((AnonymousClass10) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.m151432f();
                if (this.f6947l != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
                this.f6948m.m4710n();
                return Unit.f175455a;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$2, reason: invalid class name */
        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        @DebugMetadata(m151440c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$2", m151441f = "TapGestureDetector.kt", m151442l = {106}, m151443m = "invokeSuspend")
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            int f6949l;

            /* JADX INFO: renamed from: m */
            final /* synthetic */ Function3 f6950m;

            /* JADX INFO: renamed from: n */
            final /* synthetic */ PressGestureScopeImpl f6951n;

            /* JADX INFO: renamed from: o */
            final /* synthetic */ PointerInputChange f6952o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(Function3 function3, PressGestureScopeImpl pressGestureScopeImpl, PointerInputChange pointerInputChange, Continuation continuation) {
                super(2, continuation);
                this.f6950m = function3;
                this.f6951n = pressGestureScopeImpl;
                this.f6952o = pointerInputChange;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.f6950m, this.f6951n, this.f6952o, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f6949l;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    Function3 function3 = this.f6950m;
                    PressGestureScopeImpl pressGestureScopeImpl = this.f6951n;
                    Offset offsetM17453d = Offset.m17453d(this.f6952o.getPosition());
                    this.f6949l = 1;
                    if (function3.invoke(pressGestureScopeImpl, offsetM17453d, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                }
                return Unit.f175455a;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$3, reason: invalid class name */
        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        @DebugMetadata(m151440c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$3", m151441f = "TapGestureDetector.kt", m151442l = {BuildConfig.API_LEVEL}, m151443m = "invokeSuspend")
        static final class AnonymousClass3 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super PointerInputChange>, Object> {

            /* JADX INFO: renamed from: l */
            int f6953l;

            /* JADX INFO: renamed from: m */
            private /* synthetic */ Object f6954m;

            AnonymousClass3(Continuation continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
                anonymousClass3.f6954m = obj;
                return anonymousClass3;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation continuation) {
                return ((AnonymousClass3) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f6953l;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    AwaitPointerEventScope awaitPointerEventScope = (AwaitPointerEventScope) this.f6954m;
                    this.f6953l = 1;
                    obj = TapGestureDetectorKt.m4808l(awaitPointerEventScope, null, this, 1, null);
                    if (obj == objF) {
                        return objF;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                }
                return obj;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$4, reason: invalid class name */
        /* JADX INFO: loaded from: classes4.dex */
        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        @DebugMetadata(m151440c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$4", m151441f = "TapGestureDetector.kt", m151442l = {}, m151443m = "invokeSuspend")
        static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            int f6955l;

            /* JADX INFO: renamed from: m */
            final /* synthetic */ PressGestureScopeImpl f6956m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass4(PressGestureScopeImpl pressGestureScopeImpl, Continuation continuation) {
                super(2, continuation);
                this.f6956m = pressGestureScopeImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass4(this.f6956m, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.m151432f();
                if (this.f6955l != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
                this.f6956m.m4709m();
                return Unit.f175455a;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$5, reason: invalid class name */
        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        @DebugMetadata(m151440c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$5", m151441f = "TapGestureDetector.kt", m151442l = {}, m151443m = "invokeSuspend")
        static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            int f6957l;

            /* JADX INFO: renamed from: m */
            final /* synthetic */ PressGestureScopeImpl f6958m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass5(PressGestureScopeImpl pressGestureScopeImpl, Continuation continuation) {
                super(2, continuation);
                this.f6958m = pressGestureScopeImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass5(this.f6958m, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((AnonymousClass5) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.m151432f();
                if (this.f6957l != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
                this.f6958m.m4710n();
                return Unit.f175455a;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$6, reason: invalid class name */
        /* JADX INFO: loaded from: classes7.dex */
        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        @DebugMetadata(m151440c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$6", m151441f = "TapGestureDetector.kt", m151442l = {}, m151443m = "invokeSuspend")
        static final class AnonymousClass6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            int f6959l;

            /* JADX INFO: renamed from: m */
            final /* synthetic */ PressGestureScopeImpl f6960m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass6(PressGestureScopeImpl pressGestureScopeImpl, Continuation continuation) {
                super(2, continuation);
                this.f6960m = pressGestureScopeImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass6(this.f6960m, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((AnonymousClass6) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.m151432f();
                if (this.f6959l != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
                this.f6960m.m4710n();
                return Unit.f175455a;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$7, reason: invalid class name */
        /* JADX INFO: loaded from: classes9.dex */
        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        @DebugMetadata(m151440c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$7", m151441f = "TapGestureDetector.kt", m151442l = {148}, m151443m = "invokeSuspend")
        static final class AnonymousClass7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            int f6961l;

            /* JADX INFO: renamed from: m */
            final /* synthetic */ PressGestureScopeImpl f6962m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass7(PressGestureScopeImpl pressGestureScopeImpl, Continuation continuation) {
                super(2, continuation);
                this.f6962m = pressGestureScopeImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass7(this.f6962m, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((AnonymousClass7) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f6961l;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    PressGestureScopeImpl pressGestureScopeImpl = this.f6962m;
                    this.f6961l = 1;
                    if (pressGestureScopeImpl.m4711p(this) == objF) {
                        return objF;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                }
                return Unit.f175455a;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$8, reason: invalid class name */
        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        @DebugMetadata(m151440c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$8", m151441f = "TapGestureDetector.kt", m151442l = {151}, m151443m = "invokeSuspend")
        static final class AnonymousClass8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            int f6963l;

            /* JADX INFO: renamed from: m */
            final /* synthetic */ Function3 f6964m;

            /* JADX INFO: renamed from: n */
            final /* synthetic */ PressGestureScopeImpl f6965n;

            /* JADX INFO: renamed from: o */
            final /* synthetic */ PointerInputChange f6966o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass8(Function3 function3, PressGestureScopeImpl pressGestureScopeImpl, PointerInputChange pointerInputChange, Continuation continuation) {
                super(2, continuation);
                this.f6964m = function3;
                this.f6965n = pressGestureScopeImpl;
                this.f6966o = pointerInputChange;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass8(this.f6964m, this.f6965n, this.f6966o, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((AnonymousClass8) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f6963l;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    Function3 function3 = this.f6964m;
                    PressGestureScopeImpl pressGestureScopeImpl = this.f6965n;
                    Offset offsetM17453d = Offset.m17453d(this.f6966o.getPosition());
                    this.f6963l = 1;
                    if (function3.invoke(pressGestureScopeImpl, offsetM17453d, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                }
                return Unit.f175455a;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9, reason: invalid class name */
        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        @DebugMetadata(m151440c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9", m151441f = "TapGestureDetector.kt", m151442l = {157}, m151443m = "invokeSuspend")
        static final class AnonymousClass9 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            int f6967l;

            /* JADX INFO: renamed from: m */
            private /* synthetic */ Object f6968m;

            /* JADX INFO: renamed from: n */
            final /* synthetic */ CoroutineScope f6969n;

            /* JADX INFO: renamed from: o */
            final /* synthetic */ Function1 f6970o;

            /* JADX INFO: renamed from: p */
            final /* synthetic */ Function1 f6971p;

            /* JADX INFO: renamed from: q */
            final /* synthetic */ Ref.ObjectRef f6972q;

            /* JADX INFO: renamed from: r */
            final /* synthetic */ PressGestureScopeImpl f6973r;

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9$1, reason: invalid class name */
            /* JADX INFO: loaded from: classes6.dex */
            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
            @DebugMetadata(m151440c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9$1", m151441f = "TapGestureDetector.kt", m151442l = {}, m151443m = "invokeSuspend")
            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: l */
                int f6974l;

                /* JADX INFO: renamed from: m */
                final /* synthetic */ PressGestureScopeImpl f6975m;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(PressGestureScopeImpl pressGestureScopeImpl, Continuation continuation) {
                    super(2, continuation);
                    this.f6975m = pressGestureScopeImpl;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass1(this.f6975m, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.m151432f();
                    if (this.f6974l != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                    this.f6975m.m4710n();
                    return Unit.f175455a;
                }
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9$2, reason: invalid class name */
            /* JADX INFO: loaded from: classes10.dex */
            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
            @DebugMetadata(m151440c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9$2", m151441f = "TapGestureDetector.kt", m151442l = {}, m151443m = "invokeSuspend")
            static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: l */
                int f6976l;

                /* JADX INFO: renamed from: m */
                final /* synthetic */ PressGestureScopeImpl f6977m;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass2(PressGestureScopeImpl pressGestureScopeImpl, Continuation continuation) {
                    super(2, continuation);
                    this.f6977m = pressGestureScopeImpl;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass2(this.f6977m, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                    return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.m151432f();
                    if (this.f6976l != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                    this.f6977m.m4709m();
                    return Unit.f175455a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass9(CoroutineScope coroutineScope, Function1 function1, Function1 function2, Ref.ObjectRef objectRef, PressGestureScopeImpl pressGestureScopeImpl, Continuation continuation) {
                super(2, continuation);
                this.f6969n = coroutineScope;
                this.f6970o = function1;
                this.f6971p = function2;
                this.f6972q = objectRef;
                this.f6973r = pressGestureScopeImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass9 anonymousClass9 = new AnonymousClass9(this.f6969n, this.f6970o, this.f6971p, this.f6972q, this.f6973r, continuation);
                anonymousClass9.f6968m = obj;
                return anonymousClass9;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation continuation) {
                return ((AnonymousClass9) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f6967l;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    AwaitPointerEventScope awaitPointerEventScope = (AwaitPointerEventScope) this.f6968m;
                    this.f6967l = 1;
                    obj = TapGestureDetectorKt.m4808l(awaitPointerEventScope, null, this, 1, null);
                    if (obj == objF) {
                        return objF;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                }
                PointerInputChange pointerInputChange = (PointerInputChange) obj;
                if (pointerInputChange != null) {
                    pointerInputChange.m19396a();
                    BuildersKt__Builders_commonKt.m158294d(this.f6969n, null, null, new AnonymousClass1(this.f6973r, null), 3, null);
                    this.f6970o.invoke(Offset.m17453d(pointerInputChange.getPosition()));
                    return Unit.f175455a;
                }
                BuildersKt__Builders_commonKt.m158294d(this.f6969n, null, null, new AnonymousClass2(this.f6973r, null), 3, null);
                Function1 function1 = this.f6971p;
                if (function1 == null) {
                    return null;
                }
                function1.invoke(Offset.m17453d(((PointerInputChange) this.f6972q.f175969b).getPosition()));
                return Unit.f175455a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C06431(CoroutineScope coroutineScope, Function3 function3, Function1 function1, Function1 function2, Function1 function4, PressGestureScopeImpl pressGestureScopeImpl, Continuation continuation) {
            super(2, continuation);
            this.f6939r = coroutineScope;
            this.f6940s = function3;
            this.f6941t = function1;
            this.f6942u = function2;
            this.f6943v = function4;
            this.f6944w = pressGestureScopeImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C06431 c06431 = new C06431(this.f6939r, this.f6940s, this.f6941t, this.f6942u, this.f6943v, this.f6944w, continuation);
            c06431.f6938q = obj;
            return c06431;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation continuation) {
            return ((C06431) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x00b4  */
        /* JADX WARN: Code duplicated, block: B:28:0x00ca  */
        /* JADX WARN: Code duplicated, block: B:29:0x00d3  */
        /* JADX WARN: Code duplicated, block: B:33:0x00f5 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:34:0x00f6  */
        /* JADX WARN: Code duplicated, block: B:37:0x00ff A[Catch: PointerEventTimeoutCancellationException -> 0x0110, TryCatch #4 {PointerEventTimeoutCancellationException -> 0x0110, blocks: (B:35:0x00f9, B:37:0x00ff, B:39:0x0115), top: B:93:0x00f9 }] */
        /* JADX WARN: Code duplicated, block: B:39:0x0115 A[Catch: PointerEventTimeoutCancellationException -> 0x0110, TRY_LEAVE, TryCatch #4 {PointerEventTimeoutCancellationException -> 0x0110, blocks: (B:35:0x00f9, B:37:0x00ff, B:39:0x0115), top: B:93:0x00f9 }] */
        /* JADX WARN: Code duplicated, block: B:44:0x0132  */
        /* JADX WARN: Code duplicated, block: B:47:0x0150 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:51:0x0167  */
        /* JADX WARN: Code duplicated, block: B:53:0x016b  */
        /* JADX WARN: Code duplicated, block: B:55:0x016f  */
        /* JADX WARN: Code duplicated, block: B:56:0x017e  */
        /* JADX WARN: Code duplicated, block: B:58:0x0193 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:59:0x0194  */
        /* JADX WARN: Code duplicated, block: B:62:0x0199  */
        /* JADX WARN: Code duplicated, block: B:64:0x019d  */
        /* JADX WARN: Code duplicated, block: B:65:0x01ae  */
        /* JADX WARN: Code duplicated, block: B:67:0x01c6  */
        /* JADX WARN: Code duplicated, block: B:70:0x01f7 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:74:0x0200  */
        /* JADX WARN: Code duplicated, block: B:77:0x0213  */
        /* JADX WARN: Code duplicated, block: B:80:0x022d A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM4801e;
            AwaitPointerEventScope awaitPointerEventScope;
            PointerInputChange pointerInputChange;
            long jMo20250f;
            Ref.ObjectRef objectRef;
            Object objMo19266e0;
            AwaitPointerEventScope awaitPointerEventScope2;
            PointerInputChange pointerInputChange2;
            Ref.ObjectRef objectRef2;
            AwaitPointerEventScope awaitPointerEventScope3;
            Function1 function1;
            Object obj2;
            Object obj3;
            Object objM4802f;
            AwaitPointerEventScope awaitPointerEventScope4;
            Function1 function2;
            PointerInputChange pointerInputChange3;
            PointerInputChange pointerInputChange4;
            AwaitPointerEventScope awaitPointerEventScope5;
            Ref.ObjectRef objectRef3;
            AnonymousClass9 anonymousClass9;
            Function1 function3;
            Function1 function4;
            Function1 function5;
            Object objF = IntrinsicsKt.m151432f();
            switch (this.f6937p) {
                case 0:
                    ResultKt.m150695b(obj);
                    AwaitPointerEventScope awaitPointerEventScope6 = (AwaitPointerEventScope) this.f6938q;
                    this.f6938q = awaitPointerEventScope6;
                    this.f6937p = 1;
                    objM4801e = TapGestureDetectorKt.m4801e(awaitPointerEventScope6, false, null, this, 3, null);
                    if (objM4801e == objF) {
                        return objF;
                    }
                    awaitPointerEventScope = awaitPointerEventScope6;
                    pointerInputChange = (PointerInputChange) objM4801e;
                    pointerInputChange.m19396a();
                    BuildersKt__Builders_commonKt.m158294d(this.f6939r, null, null, new AnonymousClass1(this.f6944w, null), 3, null);
                    if (this.f6940s != TapGestureDetectorKt.f6890a) {
                        BuildersKt__Builders_commonKt.m158294d(this.f6939r, null, null, new AnonymousClass2(this.f6940s, this.f6944w, pointerInputChange, null), 3, null);
                    }
                    if (this.f6941t != null) {
                        jMo20250f = awaitPointerEventScope.getViewConfiguration().mo20250f();
                    } else {
                        jMo20250f = 4611686018427387903L;
                    }
                    objectRef = new Ref.ObjectRef();
                    try {
                        AnonymousClass3 anonymousClass3 = new AnonymousClass3(null);
                        this.f6938q = awaitPointerEventScope;
                        this.f6933l = pointerInputChange;
                        this.f6934m = objectRef;
                        this.f6935n = objectRef;
                        this.f6936o = jMo20250f;
                        this.f6937p = 2;
                        objMo19266e0 = awaitPointerEventScope.mo19266e0(jMo20250f, anonymousClass3, this);
                        if (objMo19266e0 == objF) {
                            return objF;
                        }
                        awaitPointerEventScope2 = awaitPointerEventScope;
                        pointerInputChange2 = pointerInputChange;
                        objectRef2 = objectRef;
                        try {
                            objectRef.f175969b = objMo19266e0;
                            obj2 = objectRef2.f175969b;
                            if (obj2 == null) {
                                BuildersKt__Builders_commonKt.m158294d(this.f6939r, null, null, new AnonymousClass4(this.f6944w, null), 3, null);
                            } else {
                                ((PointerInputChange) obj2).m19396a();
                                BuildersKt__Builders_commonKt.m158294d(this.f6939r, null, null, new AnonymousClass5(this.f6944w, null), 3, null);
                            }
                            break;
                        } catch (PointerEventTimeoutCancellationException unused) {
                            objectRef = objectRef2;
                            pointerInputChange = pointerInputChange2;
                            awaitPointerEventScope3 = awaitPointerEventScope2;
                            function1 = this.f6941t;
                            if (function1 != null) {
                                function1.invoke(Offset.m17453d(pointerInputChange.getPosition()));
                            }
                            this.f6938q = awaitPointerEventScope3;
                            this.f6933l = objectRef;
                            this.f6934m = null;
                            this.f6935n = null;
                            this.f6936o = jMo20250f;
                            this.f6937p = 3;
                            if (TapGestureDetectorKt.m4803g(awaitPointerEventScope3, this) == objF) {
                                return objF;
                            }
                            BuildersKt__Builders_commonKt.m158294d(this.f6939r, null, null, new AnonymousClass6(this.f6944w, null), 3, null);
                            objectRef2 = objectRef;
                            awaitPointerEventScope2 = awaitPointerEventScope3;
                        }
                        obj3 = objectRef2.f175969b;
                        if (obj3 != null) {
                            if (this.f6942u == null) {
                                function2 = this.f6943v;
                                if (function2 != null) {
                                    function2.invoke(Offset.m17453d(((PointerInputChange) obj3).getPosition()));
                                }
                            } else {
                                this.f6938q = awaitPointerEventScope2;
                                this.f6933l = objectRef2;
                                this.f6934m = null;
                                this.f6935n = null;
                                this.f6936o = jMo20250f;
                                this.f6937p = 4;
                                objM4802f = TapGestureDetectorKt.m4802f(awaitPointerEventScope2, (PointerInputChange) obj3, this);
                                if (objM4802f == objF) {
                                    return objF;
                                }
                                awaitPointerEventScope4 = awaitPointerEventScope2;
                                pointerInputChange3 = (PointerInputChange) objM4802f;
                                if (pointerInputChange3 == null) {
                                    function3 = this.f6943v;
                                    if (function3 != null) {
                                        function3.invoke(Offset.m17453d(((PointerInputChange) objectRef2.f175969b).getPosition()));
                                    }
                                } else {
                                    BuildersKt__Builders_commonKt.m158294d(this.f6939r, null, null, new AnonymousClass7(this.f6944w, null), 3, null);
                                    if (this.f6940s != TapGestureDetectorKt.f6890a) {
                                        BuildersKt__Builders_commonKt.m158294d(this.f6939r, null, null, new AnonymousClass8(this.f6940s, this.f6944w, pointerInputChange3, null), 3, null);
                                    }
                                    try {
                                        anonymousClass9 = new AnonymousClass9(this.f6939r, this.f6942u, this.f6943v, objectRef2, this.f6944w, null);
                                        this.f6938q = awaitPointerEventScope4;
                                        this.f6933l = objectRef2;
                                        this.f6934m = pointerInputChange3;
                                        this.f6937p = 5;
                                        if (awaitPointerEventScope4.mo19266e0(jMo20250f, anonymousClass9, this) == objF) {
                                            return objF;
                                        }
                                    } catch (PointerEventTimeoutCancellationException unused2) {
                                        pointerInputChange4 = pointerInputChange3;
                                        awaitPointerEventScope5 = awaitPointerEventScope4;
                                        objectRef3 = objectRef2;
                                        function4 = this.f6943v;
                                        if (function4 != null) {
                                            function4.invoke(Offset.m17453d(((PointerInputChange) objectRef3.f175969b).getPosition()));
                                        }
                                        function5 = this.f6941t;
                                        if (function5 != null) {
                                            function5.invoke(Offset.m17453d(pointerInputChange4.getPosition()));
                                        }
                                        this.f6938q = null;
                                        this.f6933l = null;
                                        this.f6934m = null;
                                        this.f6937p = 6;
                                        if (TapGestureDetectorKt.m4803g(awaitPointerEventScope5, this) == objF) {
                                            return objF;
                                        }
                                        BuildersKt__Builders_commonKt.m158294d(this.f6939r, null, null, new AnonymousClass10(this.f6944w, null), 3, null);
                                    }
                                }
                            }
                        }
                        return Unit.f175455a;
                    } catch (PointerEventTimeoutCancellationException unused3) {
                        awaitPointerEventScope3 = awaitPointerEventScope;
                        function1 = this.f6941t;
                        if (function1 != null) {
                            function1.invoke(Offset.m17453d(pointerInputChange.getPosition()));
                        }
                        this.f6938q = awaitPointerEventScope3;
                        this.f6933l = objectRef;
                        this.f6934m = null;
                        this.f6935n = null;
                        this.f6936o = jMo20250f;
                        this.f6937p = 3;
                        if (TapGestureDetectorKt.m4803g(awaitPointerEventScope3, this) == objF) {
                            return objF;
                        }
                        BuildersKt__Builders_commonKt.m158294d(this.f6939r, null, null, new AnonymousClass6(this.f6944w, null), 3, null);
                        objectRef2 = objectRef;
                        awaitPointerEventScope2 = awaitPointerEventScope3;
                        obj3 = objectRef2.f175969b;
                        if (obj3 != null) {
                            if (this.f6942u == null) {
                                function2 = this.f6943v;
                                if (function2 != null) {
                                    function2.invoke(Offset.m17453d(((PointerInputChange) obj3).getPosition()));
                                }
                            } else {
                                this.f6938q = awaitPointerEventScope2;
                                this.f6933l = objectRef2;
                                this.f6934m = null;
                                this.f6935n = null;
                                this.f6936o = jMo20250f;
                                this.f6937p = 4;
                                objM4802f = TapGestureDetectorKt.m4802f(awaitPointerEventScope2, (PointerInputChange) obj3, this);
                                if (objM4802f == objF) {
                                    return objF;
                                }
                                awaitPointerEventScope4 = awaitPointerEventScope2;
                                pointerInputChange3 = (PointerInputChange) objM4802f;
                                if (pointerInputChange3 == null) {
                                    function3 = this.f6943v;
                                    if (function3 != null) {
                                        function3.invoke(Offset.m17453d(((PointerInputChange) objectRef2.f175969b).getPosition()));
                                    }
                                } else {
                                    BuildersKt__Builders_commonKt.m158294d(this.f6939r, null, null, new AnonymousClass7(this.f6944w, null), 3, null);
                                    if (this.f6940s != TapGestureDetectorKt.f6890a) {
                                        BuildersKt__Builders_commonKt.m158294d(this.f6939r, null, null, new AnonymousClass8(this.f6940s, this.f6944w, pointerInputChange3, null), 3, null);
                                    }
                                    anonymousClass9 = new AnonymousClass9(this.f6939r, this.f6942u, this.f6943v, objectRef2, this.f6944w, null);
                                    this.f6938q = awaitPointerEventScope4;
                                    this.f6933l = objectRef2;
                                    this.f6934m = pointerInputChange3;
                                    this.f6937p = 5;
                                    if (awaitPointerEventScope4.mo19266e0(jMo20250f, anonymousClass9, this) == objF) {
                                        return objF;
                                    }
                                }
                            }
                        }
                        return Unit.f175455a;
                    }
                case 1:
                    AwaitPointerEventScope awaitPointerEventScope7 = (AwaitPointerEventScope) this.f6938q;
                    ResultKt.m150695b(obj);
                    awaitPointerEventScope = awaitPointerEventScope7;
                    objM4801e = obj;
                    pointerInputChange = (PointerInputChange) objM4801e;
                    pointerInputChange.m19396a();
                    BuildersKt__Builders_commonKt.m158294d(this.f6939r, null, null, new AnonymousClass1(this.f6944w, null), 3, null);
                    if (this.f6940s != TapGestureDetectorKt.f6890a) {
                        BuildersKt__Builders_commonKt.m158294d(this.f6939r, null, null, new AnonymousClass2(this.f6940s, this.f6944w, pointerInputChange, null), 3, null);
                    }
                    if (this.f6941t != null) {
                        jMo20250f = awaitPointerEventScope.getViewConfiguration().mo20250f();
                    } else {
                        jMo20250f = 4611686018427387903L;
                    }
                    objectRef = new Ref.ObjectRef();
                    AnonymousClass3 anonymousClass4 = new AnonymousClass3(null);
                    this.f6938q = awaitPointerEventScope;
                    this.f6933l = pointerInputChange;
                    this.f6934m = objectRef;
                    this.f6935n = objectRef;
                    this.f6936o = jMo20250f;
                    this.f6937p = 2;
                    objMo19266e0 = awaitPointerEventScope.mo19266e0(jMo20250f, anonymousClass4, this);
                    if (objMo19266e0 == objF) {
                        return objF;
                    }
                    awaitPointerEventScope2 = awaitPointerEventScope;
                    pointerInputChange2 = pointerInputChange;
                    objectRef2 = objectRef;
                    objectRef.f175969b = objMo19266e0;
                    obj2 = objectRef2.f175969b;
                    if (obj2 == null) {
                        BuildersKt__Builders_commonKt.m158294d(this.f6939r, null, null, new AnonymousClass4(this.f6944w, null), 3, null);
                    } else {
                        ((PointerInputChange) obj2).m19396a();
                        BuildersKt__Builders_commonKt.m158294d(this.f6939r, null, null, new AnonymousClass5(this.f6944w, null), 3, null);
                    }
                    obj3 = objectRef2.f175969b;
                    if (obj3 != null) {
                        if (this.f6942u == null) {
                            function2 = this.f6943v;
                            if (function2 != null) {
                                function2.invoke(Offset.m17453d(((PointerInputChange) obj3).getPosition()));
                            }
                        } else {
                            this.f6938q = awaitPointerEventScope2;
                            this.f6933l = objectRef2;
                            this.f6934m = null;
                            this.f6935n = null;
                            this.f6936o = jMo20250f;
                            this.f6937p = 4;
                            objM4802f = TapGestureDetectorKt.m4802f(awaitPointerEventScope2, (PointerInputChange) obj3, this);
                            if (objM4802f == objF) {
                                return objF;
                            }
                            awaitPointerEventScope4 = awaitPointerEventScope2;
                            pointerInputChange3 = (PointerInputChange) objM4802f;
                            if (pointerInputChange3 == null) {
                                function3 = this.f6943v;
                                if (function3 != null) {
                                    function3.invoke(Offset.m17453d(((PointerInputChange) objectRef2.f175969b).getPosition()));
                                }
                            } else {
                                BuildersKt__Builders_commonKt.m158294d(this.f6939r, null, null, new AnonymousClass7(this.f6944w, null), 3, null);
                                if (this.f6940s != TapGestureDetectorKt.f6890a) {
                                    BuildersKt__Builders_commonKt.m158294d(this.f6939r, null, null, new AnonymousClass8(this.f6940s, this.f6944w, pointerInputChange3, null), 3, null);
                                }
                                anonymousClass9 = new AnonymousClass9(this.f6939r, this.f6942u, this.f6943v, objectRef2, this.f6944w, null);
                                this.f6938q = awaitPointerEventScope4;
                                this.f6933l = objectRef2;
                                this.f6934m = pointerInputChange3;
                                this.f6937p = 5;
                                if (awaitPointerEventScope4.mo19266e0(jMo20250f, anonymousClass9, this) == objF) {
                                    return objF;
                                }
                            }
                        }
                    }
                    return Unit.f175455a;
                case 2:
                    jMo20250f = this.f6936o;
                    objectRef = (Ref.ObjectRef) this.f6935n;
                    Ref.ObjectRef objectRef4 = (Ref.ObjectRef) this.f6934m;
                    pointerInputChange = (PointerInputChange) this.f6933l;
                    awaitPointerEventScope = (AwaitPointerEventScope) this.f6938q;
                    try {
                        ResultKt.m150695b(obj);
                        awaitPointerEventScope2 = awaitPointerEventScope;
                        pointerInputChange2 = pointerInputChange;
                        objectRef2 = objectRef4;
                        objMo19266e0 = obj;
                        objectRef.f175969b = objMo19266e0;
                        obj2 = objectRef2.f175969b;
                        if (obj2 == null) {
                            BuildersKt__Builders_commonKt.m158294d(this.f6939r, null, null, new AnonymousClass4(this.f6944w, null), 3, null);
                        } else {
                            ((PointerInputChange) obj2).m19396a();
                            BuildersKt__Builders_commonKt.m158294d(this.f6939r, null, null, new AnonymousClass5(this.f6944w, null), 3, null);
                        }
                        break;
                    } catch (PointerEventTimeoutCancellationException unused4) {
                        objectRef = objectRef4;
                        awaitPointerEventScope3 = awaitPointerEventScope;
                        function1 = this.f6941t;
                        if (function1 != null) {
                            function1.invoke(Offset.m17453d(pointerInputChange.getPosition()));
                        }
                        this.f6938q = awaitPointerEventScope3;
                        this.f6933l = objectRef;
                        this.f6934m = null;
                        this.f6935n = null;
                        this.f6936o = jMo20250f;
                        this.f6937p = 3;
                        if (TapGestureDetectorKt.m4803g(awaitPointerEventScope3, this) == objF) {
                            return objF;
                        }
                        BuildersKt__Builders_commonKt.m158294d(this.f6939r, null, null, new AnonymousClass6(this.f6944w, null), 3, null);
                        objectRef2 = objectRef;
                        awaitPointerEventScope2 = awaitPointerEventScope3;
                        obj3 = objectRef2.f175969b;
                        if (obj3 != null) {
                            if (this.f6942u == null) {
                                function2 = this.f6943v;
                                if (function2 != null) {
                                    function2.invoke(Offset.m17453d(((PointerInputChange) obj3).getPosition()));
                                }
                            } else {
                                this.f6938q = awaitPointerEventScope2;
                                this.f6933l = objectRef2;
                                this.f6934m = null;
                                this.f6935n = null;
                                this.f6936o = jMo20250f;
                                this.f6937p = 4;
                                objM4802f = TapGestureDetectorKt.m4802f(awaitPointerEventScope2, (PointerInputChange) obj3, this);
                                if (objM4802f == objF) {
                                    return objF;
                                }
                                awaitPointerEventScope4 = awaitPointerEventScope2;
                                pointerInputChange3 = (PointerInputChange) objM4802f;
                                if (pointerInputChange3 == null) {
                                    function3 = this.f6943v;
                                    if (function3 != null) {
                                        function3.invoke(Offset.m17453d(((PointerInputChange) objectRef2.f175969b).getPosition()));
                                    }
                                } else {
                                    BuildersKt__Builders_commonKt.m158294d(this.f6939r, null, null, new AnonymousClass7(this.f6944w, null), 3, null);
                                    if (this.f6940s != TapGestureDetectorKt.f6890a) {
                                        BuildersKt__Builders_commonKt.m158294d(this.f6939r, null, null, new AnonymousClass8(this.f6940s, this.f6944w, pointerInputChange3, null), 3, null);
                                    }
                                    anonymousClass9 = new AnonymousClass9(this.f6939r, this.f6942u, this.f6943v, objectRef2, this.f6944w, null);
                                    this.f6938q = awaitPointerEventScope4;
                                    this.f6933l = objectRef2;
                                    this.f6934m = pointerInputChange3;
                                    this.f6937p = 5;
                                    if (awaitPointerEventScope4.mo19266e0(jMo20250f, anonymousClass9, this) == objF) {
                                        return objF;
                                    }
                                }
                            }
                        }
                        return Unit.f175455a;
                    }
                    obj3 = objectRef2.f175969b;
                    if (obj3 != null) {
                        if (this.f6942u == null) {
                            function2 = this.f6943v;
                            if (function2 != null) {
                                function2.invoke(Offset.m17453d(((PointerInputChange) obj3).getPosition()));
                            }
                        } else {
                            this.f6938q = awaitPointerEventScope2;
                            this.f6933l = objectRef2;
                            this.f6934m = null;
                            this.f6935n = null;
                            this.f6936o = jMo20250f;
                            this.f6937p = 4;
                            objM4802f = TapGestureDetectorKt.m4802f(awaitPointerEventScope2, (PointerInputChange) obj3, this);
                            if (objM4802f == objF) {
                                return objF;
                            }
                            awaitPointerEventScope4 = awaitPointerEventScope2;
                            pointerInputChange3 = (PointerInputChange) objM4802f;
                            if (pointerInputChange3 == null) {
                                function3 = this.f6943v;
                                if (function3 != null) {
                                    function3.invoke(Offset.m17453d(((PointerInputChange) objectRef2.f175969b).getPosition()));
                                }
                            } else {
                                BuildersKt__Builders_commonKt.m158294d(this.f6939r, null, null, new AnonymousClass7(this.f6944w, null), 3, null);
                                if (this.f6940s != TapGestureDetectorKt.f6890a) {
                                    BuildersKt__Builders_commonKt.m158294d(this.f6939r, null, null, new AnonymousClass8(this.f6940s, this.f6944w, pointerInputChange3, null), 3, null);
                                }
                                anonymousClass9 = new AnonymousClass9(this.f6939r, this.f6942u, this.f6943v, objectRef2, this.f6944w, null);
                                this.f6938q = awaitPointerEventScope4;
                                this.f6933l = objectRef2;
                                this.f6934m = pointerInputChange3;
                                this.f6937p = 5;
                                if (awaitPointerEventScope4.mo19266e0(jMo20250f, anonymousClass9, this) == objF) {
                                    return objF;
                                }
                            }
                        }
                    }
                    return Unit.f175455a;
                case 3:
                    jMo20250f = this.f6936o;
                    objectRef = (Ref.ObjectRef) this.f6933l;
                    awaitPointerEventScope3 = (AwaitPointerEventScope) this.f6938q;
                    ResultKt.m150695b(obj);
                    BuildersKt__Builders_commonKt.m158294d(this.f6939r, null, null, new AnonymousClass6(this.f6944w, null), 3, null);
                    objectRef2 = objectRef;
                    awaitPointerEventScope2 = awaitPointerEventScope3;
                    obj3 = objectRef2.f175969b;
                    if (obj3 != null) {
                        if (this.f6942u == null) {
                            function2 = this.f6943v;
                            if (function2 != null) {
                                function2.invoke(Offset.m17453d(((PointerInputChange) obj3).getPosition()));
                            }
                        } else {
                            this.f6938q = awaitPointerEventScope2;
                            this.f6933l = objectRef2;
                            this.f6934m = null;
                            this.f6935n = null;
                            this.f6936o = jMo20250f;
                            this.f6937p = 4;
                            objM4802f = TapGestureDetectorKt.m4802f(awaitPointerEventScope2, (PointerInputChange) obj3, this);
                            if (objM4802f == objF) {
                                return objF;
                            }
                            awaitPointerEventScope4 = awaitPointerEventScope2;
                            pointerInputChange3 = (PointerInputChange) objM4802f;
                            if (pointerInputChange3 == null) {
                                function3 = this.f6943v;
                                if (function3 != null) {
                                    function3.invoke(Offset.m17453d(((PointerInputChange) objectRef2.f175969b).getPosition()));
                                }
                            } else {
                                BuildersKt__Builders_commonKt.m158294d(this.f6939r, null, null, new AnonymousClass7(this.f6944w, null), 3, null);
                                if (this.f6940s != TapGestureDetectorKt.f6890a) {
                                    BuildersKt__Builders_commonKt.m158294d(this.f6939r, null, null, new AnonymousClass8(this.f6940s, this.f6944w, pointerInputChange3, null), 3, null);
                                }
                                anonymousClass9 = new AnonymousClass9(this.f6939r, this.f6942u, this.f6943v, objectRef2, this.f6944w, null);
                                this.f6938q = awaitPointerEventScope4;
                                this.f6933l = objectRef2;
                                this.f6934m = pointerInputChange3;
                                this.f6937p = 5;
                                if (awaitPointerEventScope4.mo19266e0(jMo20250f, anonymousClass9, this) == objF) {
                                    return objF;
                                }
                            }
                        }
                    }
                    return Unit.f175455a;
                case 4:
                    jMo20250f = this.f6936o;
                    Ref.ObjectRef objectRef5 = (Ref.ObjectRef) this.f6933l;
                    awaitPointerEventScope4 = (AwaitPointerEventScope) this.f6938q;
                    ResultKt.m150695b(obj);
                    objectRef2 = objectRef5;
                    objM4802f = obj;
                    pointerInputChange3 = (PointerInputChange) objM4802f;
                    if (pointerInputChange3 == null) {
                        function3 = this.f6943v;
                        if (function3 != null) {
                            function3.invoke(Offset.m17453d(((PointerInputChange) objectRef2.f175969b).getPosition()));
                        }
                    } else {
                        BuildersKt__Builders_commonKt.m158294d(this.f6939r, null, null, new AnonymousClass7(this.f6944w, null), 3, null);
                        if (this.f6940s != TapGestureDetectorKt.f6890a) {
                            BuildersKt__Builders_commonKt.m158294d(this.f6939r, null, null, new AnonymousClass8(this.f6940s, this.f6944w, pointerInputChange3, null), 3, null);
                        }
                        anonymousClass9 = new AnonymousClass9(this.f6939r, this.f6942u, this.f6943v, objectRef2, this.f6944w, null);
                        this.f6938q = awaitPointerEventScope4;
                        this.f6933l = objectRef2;
                        this.f6934m = pointerInputChange3;
                        this.f6937p = 5;
                        if (awaitPointerEventScope4.mo19266e0(jMo20250f, anonymousClass9, this) == objF) {
                            return objF;
                        }
                    }
                    return Unit.f175455a;
                case 5:
                    pointerInputChange4 = (PointerInputChange) this.f6934m;
                    objectRef3 = (Ref.ObjectRef) this.f6933l;
                    awaitPointerEventScope5 = (AwaitPointerEventScope) this.f6938q;
                    try {
                        ResultKt.m150695b(obj);
                        break;
                    } catch (PointerEventTimeoutCancellationException unused5) {
                        function4 = this.f6943v;
                        if (function4 != null) {
                            function4.invoke(Offset.m17453d(((PointerInputChange) objectRef3.f175969b).getPosition()));
                        }
                        function5 = this.f6941t;
                        if (function5 != null) {
                            function5.invoke(Offset.m17453d(pointerInputChange4.getPosition()));
                        }
                        this.f6938q = null;
                        this.f6933l = null;
                        this.f6934m = null;
                        this.f6937p = 6;
                        if (TapGestureDetectorKt.m4803g(awaitPointerEventScope5, this) == objF) {
                            return objF;
                        }
                        BuildersKt__Builders_commonKt.m158294d(this.f6939r, null, null, new AnonymousClass10(this.f6944w, null), 3, null);
                    }
                    return Unit.f175455a;
                case 6:
                    ResultKt.m150695b(obj);
                    BuildersKt__Builders_commonKt.m158294d(this.f6939r, null, null, new AnonymousClass10(this.f6944w, null), 3, null);
                    return Unit.f175455a;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TapGestureDetectorKt$detectTapGestures$2(PointerInputScope pointerInputScope, Function3 function3, Function1 function1, Function1 function2, Function1 function4, Continuation continuation) {
        super(2, continuation);
        this.f6928n = pointerInputScope;
        this.f6929o = function3;
        this.f6930p = function1;
        this.f6931q = function2;
        this.f6932r = function4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TapGestureDetectorKt$detectTapGestures$2 tapGestureDetectorKt$detectTapGestures$2 = new TapGestureDetectorKt$detectTapGestures$2(this.f6928n, this.f6929o, this.f6930p, this.f6931q, this.f6932r, continuation);
        tapGestureDetectorKt$detectTapGestures$2.f6927m = obj;
        return tapGestureDetectorKt$detectTapGestures$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((TapGestureDetectorKt$detectTapGestures$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f6926l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.f6927m;
            PressGestureScopeImpl pressGestureScopeImpl = new PressGestureScopeImpl(this.f6928n);
            PointerInputScope pointerInputScope = this.f6928n;
            C06431 c06431 = new C06431(coroutineScope, this.f6929o, this.f6930p, this.f6931q, this.f6932r, pressGestureScopeImpl, null);
            this.f6926l = 1;
            if (ForEachGestureKt.m4700d(pointerInputScope, c06431, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
