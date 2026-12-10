package androidx.compose.foundation.text.handwriting;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.text.handwriting.HandwritingHandlerNode$onFocusEvent$1", m151441f = "HandwritingHandler.android.kt", m151442l = {}, m151443m = "invokeSuspend")
final class HandwritingHandlerNode$onFocusEvent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f10543l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ HandwritingHandlerNode f10544m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HandwritingHandlerNode$onFocusEvent$1(HandwritingHandlerNode handwritingHandlerNode, Continuation continuation) {
        super(2, continuation);
        this.f10544m = handwritingHandlerNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new HandwritingHandlerNode$onFocusEvent$1(this.f10544m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((HandwritingHandlerNode$onFocusEvent$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f10543l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        this.f10544m.m7432s2().mo7617e();
        return Unit.f175455a;
    }
}
