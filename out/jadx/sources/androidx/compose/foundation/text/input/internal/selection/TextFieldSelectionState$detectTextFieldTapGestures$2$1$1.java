package androidx.compose.foundation.text.input.internal.selection;

import androidx.compose.foundation.gestures.PressGestureScope;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.interaction.PressInteraction;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectTextFieldTapGestures$2$1$1", m151441f = "TextFieldSelectionState.kt", m151442l = {PglCryptUtils.BASE64_FAILED, 511}, m151443m = "invokeSuspend")
final class TextFieldSelectionState$detectTextFieldTapGestures$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f11224l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f11225m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ PressGestureScope f11226n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ TextFieldSelectionState f11227o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ long f11228p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ MutableInteractionSource f11229q;

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectTextFieldTapGestures$2$1$1$1 */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectTextFieldTapGestures$2$1$1$1", m151441f = "TextFieldSelectionState.kt", m151442l = {496, 501}, m151443m = "invokeSuspend")
    static final class C09321 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        Object f11230l;

        /* JADX INFO: renamed from: m */
        int f11231m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ TextFieldSelectionState f11232n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ long f11233o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ MutableInteractionSource f11234p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09321(TextFieldSelectionState textFieldSelectionState, long j3, MutableInteractionSource mutableInteractionSource, Continuation continuation) {
            super(2, continuation);
            this.f11232n = textFieldSelectionState;
            this.f11233o = j3;
            this.f11234p = mutableInteractionSource;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C09321(this.f11232n, this.f11233o, this.f11234p, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C09321) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x005d A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:20:0x005e  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            TextFieldSelectionState textFieldSelectionState;
            PressInteraction.Press press;
            MutableInteractionSource mutableInteractionSource;
            PressInteraction.Press press2;
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f11231m;
            if (i3 != 0) {
                if (i3 == 1) {
                    textFieldSelectionState = (TextFieldSelectionState) this.f11230l;
                    ResultKt.m150695b(obj);
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    press2 = (PressInteraction.Press) this.f11230l;
                    ResultKt.m150695b(obj);
                }
                this.f11232n.pressInteraction = press2;
                return Unit.f175455a;
            }
            ResultKt.m150695b(obj);
            PressInteraction.Press press3 = this.f11232n.pressInteraction;
            if (press3 != null) {
                MutableInteractionSource mutableInteractionSource2 = this.f11234p;
                TextFieldSelectionState textFieldSelectionState2 = this.f11232n;
                PressInteraction.Cancel cancel = new PressInteraction.Cancel(press3);
                this.f11230l = textFieldSelectionState2;
                this.f11231m = 1;
                if (mutableInteractionSource2.mo4970b(cancel, this) == objF) {
                    return objF;
                }
                textFieldSelectionState = textFieldSelectionState2;
            }
            press = new PressInteraction.Press(this.f11233o, null);
            mutableInteractionSource = this.f11234p;
            this.f11230l = press;
            this.f11231m = 2;
            if (mutableInteractionSource.mo4970b(press, this) == objF) {
                return objF;
            }
            press2 = press;
            this.f11232n.pressInteraction = press2;
            return Unit.f175455a;
            textFieldSelectionState.pressInteraction = null;
            press = new PressInteraction.Press(this.f11233o, null);
            mutableInteractionSource = this.f11234p;
            this.f11230l = press;
            this.f11231m = 2;
            if (mutableInteractionSource.mo4970b(press, this) == objF) {
                return objF;
            }
            press2 = press;
            this.f11232n.pressInteraction = press2;
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TextFieldSelectionState$detectTextFieldTapGestures$2$1$1(PressGestureScope pressGestureScope, TextFieldSelectionState textFieldSelectionState, long j3, MutableInteractionSource mutableInteractionSource, Continuation continuation) {
        super(2, continuation);
        this.f11226n = pressGestureScope;
        this.f11227o = textFieldSelectionState;
        this.f11228p = j3;
        this.f11229q = mutableInteractionSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TextFieldSelectionState$detectTextFieldTapGestures$2$1$1 textFieldSelectionState$detectTextFieldTapGestures$2$1$1 = new TextFieldSelectionState$detectTextFieldTapGestures$2$1$1(this.f11226n, this.f11227o, this.f11228p, this.f11229q, continuation);
        textFieldSelectionState$detectTextFieldTapGestures$2$1$1.f11225m = obj;
        return textFieldSelectionState$detectTextFieldTapGestures$2$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((TextFieldSelectionState$detectTextFieldTapGestures$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f11224l;
        if (i3 != 0) {
            if (i3 == 1) {
                ResultKt.m150695b(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            this.f11227o.pressInteraction = null;
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        BuildersKt__Builders_commonKt.m158294d((CoroutineScope) this.f11225m, null, null, new C09321(this.f11227o, this.f11228p, this.f11229q, null), 3, null);
        PressGestureScope pressGestureScope = this.f11226n;
        this.f11224l = 1;
        obj = pressGestureScope.mo4707c1(this);
        if (obj == objF) {
            return objF;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        PressInteraction.Press press = this.f11227o.pressInteraction;
        if (press != null) {
            MutableInteractionSource mutableInteractionSource = this.f11229q;
            Interaction release = zBooleanValue ? new PressInteraction.Release(press) : new PressInteraction.Cancel(press);
            this.f11224l = 2;
            if (mutableInteractionSource.mo4970b(release, this) == objF) {
                return objF;
            }
        }
        this.f11227o.pressInteraction = null;
        return Unit.f175455a;
    }
}
