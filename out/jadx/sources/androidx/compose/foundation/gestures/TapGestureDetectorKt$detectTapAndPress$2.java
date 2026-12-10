package androidx.compose.foundation.gestures;

import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.p005ui.input.pointer.PointerInputChange;
import androidx.compose.p005ui.input.pointer.PointerInputScope;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2", m151441f = "TapGestureDetector.kt", m151442l = {232}, m151443m = "invokeSuspend")
final class TapGestureDetectorKt$detectTapAndPress$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f6904l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f6905m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ PointerInputScope f6906n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Function3 f6907o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Function1 f6908p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ PressGestureScopeImpl f6909q;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1 */
    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1", m151441f = "TapGestureDetector.kt", m151442l = {237, 245}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    static final class C06421 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f6910l;

        /* JADX INFO: renamed from: m */
        private /* synthetic */ Object f6911m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ CoroutineScope f6912n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ Function3 f6913o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ Function1 f6914p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ PressGestureScopeImpl f6915q;

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        @DebugMetadata(m151440c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$1", m151441f = "TapGestureDetector.kt", m151442l = {234}, m151443m = "invokeSuspend")
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            int f6916l;

            /* JADX INFO: renamed from: m */
            final /* synthetic */ PressGestureScopeImpl f6917m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(PressGestureScopeImpl pressGestureScopeImpl, Continuation continuation) {
                super(2, continuation);
                this.f6917m = pressGestureScopeImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.f6917m, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f6916l;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    PressGestureScopeImpl pressGestureScopeImpl = this.f6917m;
                    this.f6916l = 1;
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

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$2, reason: invalid class name */
        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        @DebugMetadata(m151440c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$2", m151441f = "TapGestureDetector.kt", m151442l = {241}, m151443m = "invokeSuspend")
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            int f6918l;

            /* JADX INFO: renamed from: m */
            final /* synthetic */ Function3 f6919m;

            /* JADX INFO: renamed from: n */
            final /* synthetic */ PressGestureScopeImpl f6920n;

            /* JADX INFO: renamed from: o */
            final /* synthetic */ PointerInputChange f6921o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(Function3 function3, PressGestureScopeImpl pressGestureScopeImpl, PointerInputChange pointerInputChange, Continuation continuation) {
                super(2, continuation);
                this.f6919m = function3;
                this.f6920n = pressGestureScopeImpl;
                this.f6921o = pointerInputChange;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.f6919m, this.f6920n, this.f6921o, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f6918l;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    Function3 function3 = this.f6919m;
                    PressGestureScopeImpl pressGestureScopeImpl = this.f6920n;
                    Offset offsetM17453d = Offset.m17453d(this.f6921o.getPosition());
                    this.f6918l = 1;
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

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$3, reason: invalid class name */
        /* JADX INFO: loaded from: classes4.dex */
        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        @DebugMetadata(m151440c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$3", m151441f = "TapGestureDetector.kt", m151442l = {}, m151443m = "invokeSuspend")
        static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            int f6922l;

            /* JADX INFO: renamed from: m */
            final /* synthetic */ PressGestureScopeImpl f6923m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(PressGestureScopeImpl pressGestureScopeImpl, Continuation continuation) {
                super(2, continuation);
                this.f6923m = pressGestureScopeImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.f6923m, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.m151432f();
                if (this.f6922l != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
                this.f6923m.m4709m();
                return Unit.f175455a;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$4, reason: invalid class name */
        /* JADX INFO: loaded from: classes7.dex */
        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        @DebugMetadata(m151440c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$4", m151441f = "TapGestureDetector.kt", m151442l = {}, m151443m = "invokeSuspend")
        static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            int f6924l;

            /* JADX INFO: renamed from: m */
            final /* synthetic */ PressGestureScopeImpl f6925m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass4(PressGestureScopeImpl pressGestureScopeImpl, Continuation continuation) {
                super(2, continuation);
                this.f6925m = pressGestureScopeImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass4(this.f6925m, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.m151432f();
                if (this.f6924l != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
                this.f6925m.m4710n();
                return Unit.f175455a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C06421(CoroutineScope coroutineScope, Function3 function3, Function1 function1, PressGestureScopeImpl pressGestureScopeImpl, Continuation continuation) {
            super(2, continuation);
            this.f6912n = coroutineScope;
            this.f6913o = function3;
            this.f6914p = function1;
            this.f6915q = pressGestureScopeImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C06421 c06421 = new C06421(this.f6912n, this.f6913o, this.f6914p, this.f6915q, continuation);
            c06421.f6911m = obj;
            return c06421;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation continuation) {
            return ((C06421) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0081  */
        /* JADX WARN: Code duplicated, block: B:22:0x0093  */
        /* JADX WARN: Code duplicated, block: B:24:0x00b2  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AwaitPointerEventScope awaitPointerEventScope;
            Object objM4801e;
            Object objM4808l;
            PointerInputChange pointerInputChange;
            Function1 function1;
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f6910l;
            if (i3 != 0) {
                if (i3 == 1) {
                    AwaitPointerEventScope awaitPointerEventScope2 = (AwaitPointerEventScope) this.f6911m;
                    ResultKt.m150695b(obj);
                    awaitPointerEventScope = awaitPointerEventScope2;
                    objM4801e = obj;
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                    objM4808l = obj;
                }
                pointerInputChange = (PointerInputChange) objM4808l;
                if (pointerInputChange == null) {
                    BuildersKt__Builders_commonKt.m158294d(this.f6912n, null, null, new AnonymousClass3(this.f6915q, null), 3, null);
                } else {
                    pointerInputChange.m19396a();
                    BuildersKt__Builders_commonKt.m158294d(this.f6912n, null, null, new AnonymousClass4(this.f6915q, null), 3, null);
                    function1 = this.f6914p;
                    if (function1 != null) {
                        function1.invoke(Offset.m17453d(pointerInputChange.getPosition()));
                    }
                }
                return Unit.f175455a;
            }
            ResultKt.m150695b(obj);
            awaitPointerEventScope = (AwaitPointerEventScope) this.f6911m;
            BuildersKt__Builders_commonKt.m158294d(this.f6912n, null, null, new AnonymousClass1(this.f6915q, null), 3, null);
            this.f6911m = awaitPointerEventScope;
            this.f6910l = 1;
            objM4801e = TapGestureDetectorKt.m4801e(awaitPointerEventScope, false, null, this, 3, null);
            if (objM4801e == objF) {
                return objF;
            }
            PointerInputChange pointerInputChange2 = (PointerInputChange) objM4801e;
            pointerInputChange2.m19396a();
            if (this.f6913o != TapGestureDetectorKt.f6890a) {
                BuildersKt__Builders_commonKt.m158294d(this.f6912n, null, null, new AnonymousClass2(this.f6913o, this.f6915q, pointerInputChange2, null), 3, null);
            }
            this.f6911m = null;
            this.f6910l = 2;
            objM4808l = TapGestureDetectorKt.m4808l(awaitPointerEventScope, null, this, 1, null);
            if (objM4808l == objF) {
                return objF;
            }
            pointerInputChange = (PointerInputChange) objM4808l;
            if (pointerInputChange == null) {
                BuildersKt__Builders_commonKt.m158294d(this.f6912n, null, null, new AnonymousClass3(this.f6915q, null), 3, null);
            } else {
                pointerInputChange.m19396a();
                BuildersKt__Builders_commonKt.m158294d(this.f6912n, null, null, new AnonymousClass4(this.f6915q, null), 3, null);
                function1 = this.f6914p;
                if (function1 != null) {
                    function1.invoke(Offset.m17453d(pointerInputChange.getPosition()));
                }
            }
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TapGestureDetectorKt$detectTapAndPress$2(PointerInputScope pointerInputScope, Function3 function3, Function1 function1, PressGestureScopeImpl pressGestureScopeImpl, Continuation continuation) {
        super(2, continuation);
        this.f6906n = pointerInputScope;
        this.f6907o = function3;
        this.f6908p = function1;
        this.f6909q = pressGestureScopeImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TapGestureDetectorKt$detectTapAndPress$2 tapGestureDetectorKt$detectTapAndPress$2 = new TapGestureDetectorKt$detectTapAndPress$2(this.f6906n, this.f6907o, this.f6908p, this.f6909q, continuation);
        tapGestureDetectorKt$detectTapAndPress$2.f6905m = obj;
        return tapGestureDetectorKt$detectTapAndPress$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((TapGestureDetectorKt$detectTapAndPress$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f6904l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.f6905m;
            PointerInputScope pointerInputScope = this.f6906n;
            C06421 c06421 = new C06421(coroutineScope, this.f6907o, this.f6908p, this.f6909q, null);
            this.f6904l = 1;
            if (ForEachGestureKt.m4700d(pointerInputScope, c06421, this) == objF) {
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
