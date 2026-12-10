package androidx.compose.foundation.text.input.internal.selection;

import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.selection.SelectionHandlesKt;
import androidx.compose.p005ui.input.pointer.PointerInputScope;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2", m151441f = "TextFieldSelectionState.kt", m151442l = {}, m151443m = "invokeSuspend")
final class TextFieldSelectionState$selectionHandleGestures$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Job>, Object> {

    /* JADX INFO: renamed from: l */
    int f11261l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f11262m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ TextFieldSelectionState f11263n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ PointerInputScope f11264o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ boolean f11265p;

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$1 */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$1", m151441f = "TextFieldSelectionState.kt", m151442l = {391}, m151443m = "invokeSuspend")
    static final class C09361 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f11266l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ TextFieldSelectionState f11267m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ PointerInputScope f11268n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09361(TextFieldSelectionState textFieldSelectionState, PointerInputScope pointerInputScope, Continuation continuation) {
            super(2, continuation);
            this.f11267m = textFieldSelectionState;
            this.f11268n = pointerInputScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C09361(this.f11267m, this.f11268n, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C09361) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f11266l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                TextFieldSelectionState textFieldSelectionState = this.f11267m;
                PointerInputScope pointerInputScope = this.f11268n;
                this.f11266l = 1;
                if (textFieldSelectionState.m8274O(pointerInputScope, this) == objF) {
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

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$2 */
    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$2", m151441f = "TextFieldSelectionState.kt", m151442l = {394}, m151443m = "invokeSuspend")
    static final class C09372 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f11269l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ PointerInputScope f11270m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ TextFieldSelectionState f11271n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ boolean f11272o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09372(PointerInputScope pointerInputScope, TextFieldSelectionState textFieldSelectionState, boolean z2, Continuation continuation) {
            super(2, continuation);
            this.f11270m = pointerInputScope;
            this.f11271n = textFieldSelectionState;
            this.f11272o = z2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C09372(this.f11270m, this.f11271n, this.f11272o, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C09372) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f11269l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                PointerInputScope pointerInputScope = this.f11270m;
                final TextFieldSelectionState textFieldSelectionState = this.f11271n;
                final boolean z2 = this.f11272o;
                TapOnPosition tapOnPosition = new TapOnPosition() { // from class: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.selectionHandleGestures.2.2.1
                    @Override // androidx.compose.foundation.text.input.internal.selection.TapOnPosition
                    /* JADX INFO: renamed from: a */
                    public final void mo8132a(long j3) {
                        textFieldSelectionState.m8240k0();
                        TextFieldSelectionState textFieldSelectionState2 = textFieldSelectionState;
                        boolean z3 = z2;
                        textFieldSelectionState2.m8268F0(z3 ? Handle.SelectionStart : Handle.SelectionEnd, SelectionHandlesKt.m8746a(textFieldSelectionState2.m8220Y(z3)));
                    }
                };
                final TextFieldSelectionState textFieldSelectionState2 = this.f11271n;
                Function0<Unit> function0 = new Function0<Unit>() { // from class: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.selectionHandleGestures.2.2.2
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168151invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168151invoke() {
                        textFieldSelectionState2.m8264D();
                    }
                };
                this.f11269l = 1;
                if (PressDownGestureKt.m8130a(pointerInputScope, tapOnPosition, function0, this) == objF) {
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

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$3 */
    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$3", m151441f = "TextFieldSelectionState.kt", m151442l = {TTAdConstant.IMAGE_URL_CODE}, m151443m = "invokeSuspend")
    static final class C09383 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f11276l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ TextFieldSelectionState f11277m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ PointerInputScope f11278n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ boolean f11279o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09383(TextFieldSelectionState textFieldSelectionState, PointerInputScope pointerInputScope, boolean z2, Continuation continuation) {
            super(2, continuation);
            this.f11277m = textFieldSelectionState;
            this.f11278n = pointerInputScope;
            this.f11279o = z2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C09383(this.f11277m, this.f11278n, this.f11279o, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C09383) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f11276l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                TextFieldSelectionState textFieldSelectionState = this.f11277m;
                PointerInputScope pointerInputScope = this.f11278n;
                boolean z2 = this.f11279o;
                this.f11276l = 1;
                if (textFieldSelectionState.m8215L(pointerInputScope, z2, this) == objF) {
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
    TextFieldSelectionState$selectionHandleGestures$2(TextFieldSelectionState textFieldSelectionState, PointerInputScope pointerInputScope, boolean z2, Continuation continuation) {
        super(2, continuation);
        this.f11263n = textFieldSelectionState;
        this.f11264o = pointerInputScope;
        this.f11265p = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TextFieldSelectionState$selectionHandleGestures$2 textFieldSelectionState$selectionHandleGestures$2 = new TextFieldSelectionState$selectionHandleGestures$2(this.f11263n, this.f11264o, this.f11265p, continuation);
        textFieldSelectionState$selectionHandleGestures$2.f11262m = obj;
        return textFieldSelectionState$selectionHandleGestures$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((TextFieldSelectionState$selectionHandleGestures$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f11261l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        CoroutineScope coroutineScope = (CoroutineScope) this.f11262m;
        CoroutineStart coroutineStart = CoroutineStart.UNDISPATCHED;
        BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, coroutineStart, new C09361(this.f11263n, this.f11264o, null), 1, null);
        BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, coroutineStart, new C09372(this.f11264o, this.f11263n, this.f11265p, null), 1, null);
        return BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, coroutineStart, new C09383(this.f11263n, this.f11264o, this.f11265p, null), 1, null);
    }
}
