package androidx.compose.foundation.text;

import androidx.compose.foundation.gestures.PressGestureScope;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.input.pointer.PointerInputScope;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.json.C13864o6;
import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1", m151441f = "TextFieldPressGestureFilter.kt", m151442l = {IronSourceConstants.REGISTER_TRIGGER}, m151443m = "invokeSuspend")
final class TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f10416l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f10417m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ CoroutineScope f10418n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ MutableState f10419o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ MutableInteractionSource f10420p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ State f10421q;

    /* JADX INFO: renamed from: androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1 */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/PressGestureScope;", "it", "Landroidx/compose/ui/geometry/Offset;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1", m151441f = "TextFieldPressGestureFilter.kt", m151442l = {67}, m151443m = "invokeSuspend")
    static final class C08321 extends SuspendLambda implements Function3<PressGestureScope, Offset, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f10422l;

        /* JADX INFO: renamed from: m */
        private /* synthetic */ Object f10423m;

        /* JADX INFO: renamed from: n */
        /* synthetic */ long f10424n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ CoroutineScope f10425o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ MutableState f10426p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ MutableInteractionSource f10427q;

        /* JADX INFO: renamed from: androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        @DebugMetadata(m151440c = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$1", m151441f = "TextFieldPressGestureFilter.kt", m151442l = {C13864o6.f102389f, 64}, m151443m = "invokeSuspend")
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            Object f10428l;

            /* JADX INFO: renamed from: m */
            int f10429m;

            /* JADX INFO: renamed from: n */
            final /* synthetic */ MutableState f10430n;

            /* JADX INFO: renamed from: o */
            final /* synthetic */ long f10431o;

            /* JADX INFO: renamed from: p */
            final /* synthetic */ MutableInteractionSource f10432p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(MutableState mutableState, long j3, MutableInteractionSource mutableInteractionSource, Continuation continuation) {
                super(2, continuation);
                this.f10430n = mutableState;
                this.f10431o = j3;
                this.f10432p = mutableInteractionSource;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.f10430n, this.f10431o, this.f10432p, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
            }

            /* JADX WARN: Code duplicated, block: B:22:0x005a  */
            /* JADX WARN: Code duplicated, block: B:24:0x0064 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:25:0x0065  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                MutableState mutableState;
                MutableState mutableState2;
                PressInteraction.Press press;
                MutableInteractionSource mutableInteractionSource;
                PressInteraction.Press press2;
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f10429m;
                if (i3 != 0) {
                    if (i3 == 1) {
                        mutableState2 = (MutableState) this.f10428l;
                        ResultKt.m150695b(obj);
                    } else {
                        if (i3 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        press2 = (PressInteraction.Press) this.f10428l;
                        ResultKt.m150695b(obj);
                    }
                    press = press2;
                    this.f10430n.setValue(press);
                    return Unit.f175455a;
                }
                ResultKt.m150695b(obj);
                PressInteraction.Press press3 = (PressInteraction.Press) this.f10430n.getValue();
                if (press3 != null) {
                    MutableInteractionSource mutableInteractionSource2 = this.f10432p;
                    mutableState = this.f10430n;
                    PressInteraction.Cancel cancel = new PressInteraction.Cancel(press3);
                    if (mutableInteractionSource2 != null) {
                        this.f10428l = mutableState;
                        this.f10429m = 1;
                        if (mutableInteractionSource2.mo4970b(cancel, this) == objF) {
                            return objF;
                        }
                        mutableState2 = mutableState;
                    }
                    mutableState.setValue(null);
                    press = new PressInteraction.Press(this.f10431o, null);
                    mutableInteractionSource = this.f10432p;
                    if (mutableInteractionSource != null) {
                        this.f10428l = press;
                        this.f10429m = 2;
                        if (mutableInteractionSource.mo4970b(press, this) == objF) {
                            return objF;
                        }
                        press2 = press;
                        press = press2;
                    }
                } else {
                    press = new PressInteraction.Press(this.f10431o, null);
                    mutableInteractionSource = this.f10432p;
                    if (mutableInteractionSource != null) {
                        this.f10428l = press;
                        this.f10429m = 2;
                        if (mutableInteractionSource.mo4970b(press, this) == objF) {
                            return objF;
                        }
                        press2 = press;
                        press = press2;
                    }
                }
                this.f10430n.setValue(press);
                return Unit.f175455a;
                mutableState = mutableState2;
                mutableState.setValue(null);
                press = new PressInteraction.Press(this.f10431o, null);
                mutableInteractionSource = this.f10432p;
                if (mutableInteractionSource != null) {
                    this.f10428l = press;
                    this.f10429m = 2;
                    if (mutableInteractionSource.mo4970b(press, this) == objF) {
                        return objF;
                    }
                    press2 = press;
                    press = press2;
                }
                this.f10430n.setValue(press);
                return Unit.f175455a;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$2, reason: invalid class name */
        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        @DebugMetadata(m151440c = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$2", m151441f = "TextFieldPressGestureFilter.kt", m151442l = {76}, m151443m = "invokeSuspend")
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            Object f10433l;

            /* JADX INFO: renamed from: m */
            int f10434m;

            /* JADX INFO: renamed from: n */
            final /* synthetic */ MutableState f10435n;

            /* JADX INFO: renamed from: o */
            final /* synthetic */ boolean f10436o;

            /* JADX INFO: renamed from: p */
            final /* synthetic */ MutableInteractionSource f10437p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(MutableState mutableState, boolean z2, MutableInteractionSource mutableInteractionSource, Continuation continuation) {
                super(2, continuation);
                this.f10435n = mutableState;
                this.f10436o = z2;
                this.f10437p = mutableInteractionSource;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.f10435n, this.f10436o, this.f10437p, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                MutableState mutableState;
                MutableState mutableState2;
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f10434m;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    PressInteraction.Press press = (PressInteraction.Press) this.f10435n.getValue();
                    if (press != null) {
                        boolean z2 = this.f10436o;
                        MutableInteractionSource mutableInteractionSource = this.f10437p;
                        mutableState = this.f10435n;
                        Interaction release = z2 ? new PressInteraction.Release(press) : new PressInteraction.Cancel(press);
                        if (mutableInteractionSource != null) {
                            this.f10433l = mutableState;
                            this.f10434m = 1;
                            if (mutableInteractionSource.mo4970b(release, this) == objF) {
                                return objF;
                            }
                            mutableState2 = mutableState;
                        }
                        mutableState.setValue(null);
                    }
                    return Unit.f175455a;
                }
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutableState2 = (MutableState) this.f10433l;
                ResultKt.m150695b(obj);
                mutableState = mutableState2;
                mutableState.setValue(null);
                return Unit.f175455a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08321(CoroutineScope coroutineScope, MutableState mutableState, MutableInteractionSource mutableInteractionSource, Continuation continuation) {
            super(3, continuation);
            this.f10425o = coroutineScope;
            this.f10426p = mutableState;
            this.f10427q = mutableInteractionSource;
        }

        /* JADX INFO: renamed from: g */
        public final Object m7310g(PressGestureScope pressGestureScope, long j3, Continuation continuation) {
            C08321 c08321 = new C08321(this.f10425o, this.f10426p, this.f10427q, continuation);
            c08321.f10423m = pressGestureScope;
            c08321.f10424n = j3;
            return c08321.invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return m7310g((PressGestureScope) obj, ((Offset) obj2).getPackedValue(), (Continuation) obj3);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f10422l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                PressGestureScope pressGestureScope = (PressGestureScope) this.f10423m;
                BuildersKt__Builders_commonKt.m158294d(this.f10425o, null, null, new AnonymousClass1(this.f10426p, this.f10424n, this.f10427q, null), 3, null);
                this.f10422l = 1;
                obj = pressGestureScope.mo4707c1(this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            BuildersKt__Builders_commonKt.m158294d(this.f10425o, null, null, new AnonymousClass2(this.f10426p, ((Boolean) obj).booleanValue(), this.f10427q, null), 3, null);
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1(CoroutineScope coroutineScope, MutableState mutableState, MutableInteractionSource mutableInteractionSource, State state, Continuation continuation) {
        super(2, continuation);
        this.f10418n = coroutineScope;
        this.f10419o = mutableState;
        this.f10420p = mutableInteractionSource;
        this.f10421q = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1 textFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1 = new TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1(this.f10418n, this.f10419o, this.f10420p, this.f10421q, continuation);
        textFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1.f10417m = obj;
        return textFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        return ((TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f10416l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            PointerInputScope pointerInputScope = (PointerInputScope) this.f10417m;
            C08321 c08321 = new C08321(this.f10418n, this.f10419o, this.f10420p, null);
            final State state = this.f10421q;
            Function1<Offset, Unit> function1 = new Function1<Offset, Unit>() { // from class: androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1.2
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m7311b(long j3) {
                    ((Function1) state.getValue()).invoke(Offset.m17453d(j3));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m7311b(((Offset) obj2).getPackedValue());
                    return Unit.f175455a;
                }
            };
            this.f10416l = 1;
            if (TapGestureDetectorKt.m4804h(pointerInputScope, c08321, function1, this) == objF) {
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
