package androidx.compose.foundation.text.input.internal.selection;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2", m151441f = "TextFieldSelectionState.kt", m151442l = {}, m151443m = "invokeSuspend")
final class TextFieldSelectionState$cursorHandleGestures$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Job>, Object> {

    /* JADX INFO: renamed from: l */
    int f11162l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f11163m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ TextFieldSelectionState f11164n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ PointerInputScope f11165o;

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2$1 */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2$1", m151441f = "TextFieldSelectionState.kt", m151442l = {368}, m151443m = "invokeSuspend")
    static final class C09291 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f11166l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ TextFieldSelectionState f11167m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ PointerInputScope f11168n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09291(TextFieldSelectionState textFieldSelectionState, PointerInputScope pointerInputScope, Continuation continuation) {
            super(2, continuation);
            this.f11167m = textFieldSelectionState;
            this.f11168n = pointerInputScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C09291(this.f11167m, this.f11168n, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C09291) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f11166l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                TextFieldSelectionState textFieldSelectionState = this.f11167m;
                PointerInputScope pointerInputScope = this.f11168n;
                this.f11166l = 1;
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

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2$2 */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2$2", m151441f = "TextFieldSelectionState.kt", m151442l = {371}, m151443m = "invokeSuspend")
    static final class C09302 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f11169l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ TextFieldSelectionState f11170m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ PointerInputScope f11171n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09302(TextFieldSelectionState textFieldSelectionState, PointerInputScope pointerInputScope, Continuation continuation) {
            super(2, continuation);
            this.f11170m = textFieldSelectionState;
            this.f11171n = pointerInputScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C09302(this.f11170m, this.f11171n, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C09302) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f11169l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                TextFieldSelectionState textFieldSelectionState = this.f11170m;
                PointerInputScope pointerInputScope = this.f11171n;
                this.f11169l = 1;
                if (textFieldSelectionState.m8213J(pointerInputScope, this) == objF) {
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

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2$3 */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2$3", m151441f = "TextFieldSelectionState.kt", m151442l = {374}, m151443m = "invokeSuspend")
    static final class C09313 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f11172l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ PointerInputScope f11173m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ TextFieldSelectionState f11174n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09313(PointerInputScope pointerInputScope, TextFieldSelectionState textFieldSelectionState, Continuation continuation) {
            super(2, continuation);
            this.f11173m = pointerInputScope;
            this.f11174n = textFieldSelectionState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C09313(this.f11173m, this.f11174n, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C09313) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f11172l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                PointerInputScope pointerInputScope = this.f11173m;
                final TextFieldSelectionState textFieldSelectionState = this.f11174n;
                Function1<Offset, Unit> function1 = new Function1<Offset, Unit>() { // from class: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.cursorHandleGestures.2.3.1
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m8310b(long j3) {
                        TextFieldSelectionState textFieldSelectionState2 = textFieldSelectionState;
                        TextToolbarState textToolbarStateM8232f0 = textFieldSelectionState2.m8232f0();
                        TextToolbarState textToolbarState = TextToolbarState.Cursor;
                        if (textToolbarStateM8232f0 == textToolbarState) {
                            textToolbarState = TextToolbarState.None;
                        }
                        textFieldSelectionState2.m8208B0(textToolbarState);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        m8310b(((Offset) obj2).getPackedValue());
                        return Unit.f175455a;
                    }
                };
                this.f11172l = 1;
                if (TapGestureDetectorKt.m4806j(pointerInputScope, null, null, null, function1, this, 7, null) == objF) {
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
    TextFieldSelectionState$cursorHandleGestures$2(TextFieldSelectionState textFieldSelectionState, PointerInputScope pointerInputScope, Continuation continuation) {
        super(2, continuation);
        this.f11164n = textFieldSelectionState;
        this.f11165o = pointerInputScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TextFieldSelectionState$cursorHandleGestures$2 textFieldSelectionState$cursorHandleGestures$2 = new TextFieldSelectionState$cursorHandleGestures$2(this.f11164n, this.f11165o, continuation);
        textFieldSelectionState$cursorHandleGestures$2.f11163m = obj;
        return textFieldSelectionState$cursorHandleGestures$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((TextFieldSelectionState$cursorHandleGestures$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f11162l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        CoroutineScope coroutineScope = (CoroutineScope) this.f11163m;
        CoroutineStart coroutineStart = CoroutineStart.UNDISPATCHED;
        BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, coroutineStart, new C09291(this.f11164n, this.f11165o, null), 1, null);
        BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, coroutineStart, new C09302(this.f11164n, this.f11165o, null), 1, null);
        return BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, coroutineStart, new C09313(this.f11165o, this.f11164n, null), 1, null);
    }
}
