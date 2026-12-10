package androidx.compose.foundation.text;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.input.pointer.PointerEventPass;
import androidx.compose.p005ui.input.pointer.PointerInputScope;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.text.ClickableTextKt$ClickableText$pointerInputModifier$1$1", m151441f = "ClickableText.kt", m151442l = {184}, m151443m = "invokeSuspend")
final class ClickableTextKt$ClickableText$pointerInputModifier$1$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f9892l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f9893m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ CoroutineScope f9894n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Function1 f9895o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ MutableState f9896p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ Function1 f9897q;

    /* JADX INFO: renamed from: androidx.compose.foundation.text.ClickableTextKt$ClickableText$pointerInputModifier$1$1$1 */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.foundation.text.ClickableTextKt$ClickableText$pointerInputModifier$1$1$1", m151441f = "ClickableText.kt", m151442l = {175}, m151443m = "invokeSuspend")
    static final class C07981 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f9898l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ PointerInputScope f9899m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ Function1 f9900n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ MutableState f9901o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07981(PointerInputScope pointerInputScope, Function1 function1, MutableState mutableState, Continuation continuation) {
            super(2, continuation);
            this.f9899m = pointerInputScope;
            this.f9900n = function1;
            this.f9901o = mutableState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C07981(this.f9899m, this.f9900n, this.f9901o, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C07981) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f9898l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                PointerInputScope pointerInputScope = this.f9899m;
                PointerEventPass pointerEventPass = PointerEventPass.Main;
                final Function1 function1 = this.f9900n;
                final MutableState mutableState = this.f9901o;
                Function1<Offset, Unit> function2 = new Function1<Offset, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt.ClickableText.pointerInputModifier.1.1.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m7003b(long j3) {
                        Integer numM6993c = ClickableTextKt.m6993c(mutableState, j3);
                        if (Intrinsics.m151739e(objectRef.f175969b, numM6993c)) {
                            return;
                        }
                        objectRef.f175969b = numM6993c;
                        function1.invoke(numM6993c);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        m7003b(((Offset) obj2).getPackedValue());
                        return Unit.f175455a;
                    }
                };
                this.f9898l = 1;
                if (PointerMoveDetectorKt.m7208a(pointerInputScope, pointerEventPass, function2, this) == objF) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ClickableTextKt$ClickableText$pointerInputModifier$1$1(CoroutineScope coroutineScope, Function1 function1, MutableState mutableState, Function1 function2, Continuation continuation) {
        super(2, continuation);
        this.f9894n = coroutineScope;
        this.f9895o = function1;
        this.f9896p = mutableState;
        this.f9897q = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ClickableTextKt$ClickableText$pointerInputModifier$1$1 clickableTextKt$ClickableText$pointerInputModifier$1$1 = new ClickableTextKt$ClickableText$pointerInputModifier$1$1(this.f9894n, this.f9895o, this.f9896p, this.f9897q, continuation);
        clickableTextKt$ClickableText$pointerInputModifier$1$1.f9893m = obj;
        return clickableTextKt$ClickableText$pointerInputModifier$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        return ((ClickableTextKt$ClickableText$pointerInputModifier$1$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f9892l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            PointerInputScope pointerInputScope = (PointerInputScope) this.f9893m;
            BuildersKt__Builders_commonKt.m158294d(this.f9894n, null, null, new C07981(pointerInputScope, this.f9895o, this.f9896p, null), 3, null);
            final Function1 function1 = this.f9897q;
            final MutableState mutableState = this.f9896p;
            Function1<Offset, Unit> function2 = new Function1<Offset, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$pointerInputModifier$1$1.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m7004b(long j3) {
                    Integer numM6993c = ClickableTextKt.m6993c(mutableState, j3);
                    if (numM6993c != null) {
                        function1.invoke(numM6993c);
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m7004b(((Offset) obj2).getPackedValue());
                    return Unit.f175455a;
                }
            };
            this.f9892l = 1;
            if (TapGestureDetectorKt.m4806j(pointerInputScope, null, null, null, function2, this, 7, null) == objF) {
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
