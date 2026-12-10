package androidx.compose.foundation;

import androidx.compose.p005ui.input.pointer.PointerInputScope;
import com.json.mediationsdk.logger.IronSourceError;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.AbstractClickableNode$onPointerEvent$3", m151441f = "Clickable.kt", m151442l = {IronSourceError.ERROR_RV_ALL_SMASHES_SESSION_CAPPED}, m151443m = "invokeSuspend")
final class AbstractClickableNode$onPointerEvent$3 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f5430l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f5431m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ AbstractClickableNode f5432n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AbstractClickableNode$onPointerEvent$3(AbstractClickableNode abstractClickableNode, Continuation continuation) {
        super(2, continuation);
        this.f5432n = abstractClickableNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AbstractClickableNode$onPointerEvent$3 abstractClickableNode$onPointerEvent$3 = new AbstractClickableNode$onPointerEvent$3(this.f5432n, continuation);
        abstractClickableNode$onPointerEvent$3.f5431m = obj;
        return abstractClickableNode$onPointerEvent$3;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        return ((AbstractClickableNode$onPointerEvent$3) create(pointerInputScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f5430l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            PointerInputScope pointerInputScope = (PointerInputScope) this.f5431m;
            AbstractClickableNode abstractClickableNode = this.f5432n;
            this.f5430l = 1;
            if (abstractClickableNode.mo3777E2(pointerInputScope, this) == objF) {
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
