package androidx.compose.material3.internal;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, m150671d2 = {"<anonymous>", ""}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material3.internal.BasicTooltipStateImpl$show$cancellableShow$1", m151441f = "BasicTooltip.kt", m151442l = {PsExtractor.PRIVATE_STREAM_1}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class BasicTooltipStateImpl$show$cancellableShow$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f22271l;

    /* JADX INFO: renamed from: m */
    int f22272m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ BasicTooltipStateImpl f22273n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BasicTooltipStateImpl$show$cancellableShow$1(BasicTooltipStateImpl basicTooltipStateImpl, Continuation continuation) {
        super(1, continuation);
        this.f22273n = basicTooltipStateImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new BasicTooltipStateImpl$show$cancellableShow$1(this.f22273n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation continuation) {
        return ((BasicTooltipStateImpl$show$cancellableShow$1) create(continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f22272m;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            BasicTooltipStateImpl basicTooltipStateImpl = this.f22273n;
            this.f22271l = basicTooltipStateImpl;
            this.f22272m = 1;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.m151429c(this), 1);
            cancellableContinuationImpl.m158328C();
            basicTooltipStateImpl.m13710f(true);
            basicTooltipStateImpl.job = cancellableContinuationImpl;
            Object objM158345v = cancellableContinuationImpl.m158345v();
            if (objM158345v == IntrinsicsKt.m151432f()) {
                DebugProbesKt.m151451c(this);
            }
            if (objM158345v == objF) {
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
