package androidx.compose.foundation.text.input.internal.selection;

import androidx.compose.foundation.gestures.PressGestureScope;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.p005ui.geometry.Offset;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/PressGestureScope;", "offset", "Landroidx/compose/ui/geometry/Offset;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectTextFieldTapGestures$2", m151441f = "TextFieldSelectionState.kt", m151442l = {491}, m151443m = "invokeSuspend")
final class TextFieldSelectionState$detectTextFieldTapGestures$2 extends SuspendLambda implements Function3<PressGestureScope, Offset, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f11219l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f11220m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ long f11221n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ MutableInteractionSource f11222o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ TextFieldSelectionState f11223p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TextFieldSelectionState$detectTextFieldTapGestures$2(MutableInteractionSource mutableInteractionSource, TextFieldSelectionState textFieldSelectionState, Continuation continuation) {
        super(3, continuation);
        this.f11222o = mutableInteractionSource;
        this.f11223p = textFieldSelectionState;
    }

    /* JADX INFO: renamed from: g */
    public final Object m8316g(PressGestureScope pressGestureScope, long j3, Continuation continuation) {
        TextFieldSelectionState$detectTextFieldTapGestures$2 textFieldSelectionState$detectTextFieldTapGestures$2 = new TextFieldSelectionState$detectTextFieldTapGestures$2(this.f11222o, this.f11223p, continuation);
        textFieldSelectionState$detectTextFieldTapGestures$2.f11220m = pressGestureScope;
        textFieldSelectionState$detectTextFieldTapGestures$2.f11221n = j3;
        return textFieldSelectionState$detectTextFieldTapGestures$2.invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m8316g((PressGestureScope) obj, ((Offset) obj2).getPackedValue(), (Continuation) obj3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f11219l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            PressGestureScope pressGestureScope = (PressGestureScope) this.f11220m;
            long j3 = this.f11221n;
            MutableInteractionSource mutableInteractionSource = this.f11222o;
            if (mutableInteractionSource != null) {
                TextFieldSelectionState$detectTextFieldTapGestures$2$1$1 textFieldSelectionState$detectTextFieldTapGestures$2$1$1 = new TextFieldSelectionState$detectTextFieldTapGestures$2$1$1(pressGestureScope, this.f11223p, j3, mutableInteractionSource, null);
                this.f11219l = 1;
                if (CoroutineScopeKt.m158413g(textFieldSelectionState$detectTextFieldTapGestures$2$1$1, this) == objF) {
                    return objF;
                }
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
