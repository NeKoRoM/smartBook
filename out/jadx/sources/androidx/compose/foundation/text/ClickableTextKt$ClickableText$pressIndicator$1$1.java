package androidx.compose.foundation.text;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.input.pointer.PointerInputScope;
import androidx.compose.p005ui.text.TextLayoutResult;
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

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.text.ClickableTextKt$ClickableText$pressIndicator$1$1", m151441f = "ClickableText.kt", m151442l = {87}, m151443m = "invokeSuspend")
final class ClickableTextKt$ClickableText$pressIndicator$1$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f9907l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f9908m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ MutableState f9909n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Function1 f9910o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ClickableTextKt$ClickableText$pressIndicator$1$1(MutableState mutableState, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.f9909n = mutableState;
        this.f9910o = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ClickableTextKt$ClickableText$pressIndicator$1$1 clickableTextKt$ClickableText$pressIndicator$1$1 = new ClickableTextKt$ClickableText$pressIndicator$1$1(this.f9909n, this.f9910o, continuation);
        clickableTextKt$ClickableText$pressIndicator$1$1.f9908m = obj;
        return clickableTextKt$ClickableText$pressIndicator$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        return ((ClickableTextKt$ClickableText$pressIndicator$1$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f9907l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            PointerInputScope pointerInputScope = (PointerInputScope) this.f9908m;
            final MutableState mutableState = this.f9909n;
            final Function1 function1 = this.f9910o;
            Function1<Offset, Unit> function2 = new Function1<Offset, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$pressIndicator$1$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m7006b(long j3) {
                    TextLayoutResult textLayoutResult = (TextLayoutResult) mutableState.getValue();
                    if (textLayoutResult != null) {
                        function1.invoke(Integer.valueOf(textLayoutResult.m22370x(j3)));
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m7006b(((Offset) obj2).getPackedValue());
                    return Unit.f175455a;
                }
            };
            this.f9907l = 1;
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
