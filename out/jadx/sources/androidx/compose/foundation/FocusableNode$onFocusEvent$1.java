package androidx.compose.foundation;

import androidx.compose.foundation.relocation.ScrollIntoView__ScrollIntoViewRequesterKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.FocusableNode$onFocusEvent$1", m151441f = "Focusable.kt", m151442l = {224}, m151443m = "invokeSuspend")
final class FocusableNode$onFocusEvent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f5806l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ FocusableNode f5807m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FocusableNode$onFocusEvent$1(FocusableNode focusableNode, Continuation continuation) {
        super(2, continuation);
        this.f5807m = focusableNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FocusableNode$onFocusEvent$1(this.f5807m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((FocusableNode$onFocusEvent$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f5806l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            FocusableNode focusableNode = this.f5807m;
            this.f5806l = 1;
            if (ScrollIntoView__ScrollIntoViewRequesterKt.m6829b(focusableNode, null, this, 1, null) == objF) {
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
