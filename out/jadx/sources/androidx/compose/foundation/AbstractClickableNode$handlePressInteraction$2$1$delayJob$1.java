package androidx.compose.foundation;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.interaction.PressInteraction;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteraction$2$1$delayJob$1", m151441f = "Clickable.kt", m151442l = {1133, 1136}, m151443m = "invokeSuspend")
final class AbstractClickableNode$handlePressInteraction$2$1$delayJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f5415l;

    /* JADX INFO: renamed from: m */
    int f5416m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ AbstractClickableNode f5417n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ long f5418o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ MutableInteractionSource f5419p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AbstractClickableNode$handlePressInteraction$2$1$delayJob$1(AbstractClickableNode abstractClickableNode, long j3, MutableInteractionSource mutableInteractionSource, Continuation continuation) {
        super(2, continuation);
        this.f5417n = abstractClickableNode;
        this.f5418o = j3;
        this.f5419p = mutableInteractionSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AbstractClickableNode$handlePressInteraction$2$1$delayJob$1(this.f5417n, this.f5418o, this.f5419p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((AbstractClickableNode$handlePressInteraction$2$1$delayJob$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PressInteraction.Press press;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f5416m;
        if (i3 != 0) {
            if (i3 == 1) {
                ResultKt.m150695b(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                press = (PressInteraction.Press) this.f5415l;
                ResultKt.m150695b(obj);
            }
            this.f5417n.pressInteraction = press;
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        if (this.f5417n.m3766F2()) {
            long jM3972a = Clickable_androidKt.m3972a();
            this.f5416m = 1;
            if (DelayKt.m158438b(jM3972a, this) == objF) {
                return objF;
            }
        }
        PressInteraction.Press press2 = new PressInteraction.Press(this.f5418o, null);
        MutableInteractionSource mutableInteractionSource = this.f5419p;
        this.f5415l = press2;
        this.f5416m = 2;
        if (mutableInteractionSource.mo4970b(press2, this) == objF) {
            return objF;
        }
        press = press2;
        this.f5417n.pressInteraction = press;
        return Unit.f175455a;
    }
}
