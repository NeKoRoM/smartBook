package androidx.compose.foundation;

import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DisposableHandle;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.FocusableInteractionNode$emitWithFallback$1", m151441f = "Focusable.kt", m151442l = {309}, m151443m = "invokeSuspend")
final class FocusableInteractionNode$emitWithFallback$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f5791l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ MutableInteractionSource f5792m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Interaction f5793n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ DisposableHandle f5794o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FocusableInteractionNode$emitWithFallback$1(MutableInteractionSource mutableInteractionSource, Interaction interaction, DisposableHandle disposableHandle, Continuation continuation) {
        super(2, continuation);
        this.f5792m = mutableInteractionSource;
        this.f5793n = interaction;
        this.f5794o = disposableHandle;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FocusableInteractionNode$emitWithFallback$1(this.f5792m, this.f5793n, this.f5794o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((FocusableInteractionNode$emitWithFallback$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f5791l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            MutableInteractionSource mutableInteractionSource = this.f5792m;
            Interaction interaction = this.f5793n;
            this.f5791l = 1;
            if (mutableInteractionSource.mo4970b(interaction, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        DisposableHandle disposableHandle = this.f5794o;
        if (disposableHandle != null) {
            disposableHandle.dispose();
        }
        return Unit.f175455a;
    }
}
