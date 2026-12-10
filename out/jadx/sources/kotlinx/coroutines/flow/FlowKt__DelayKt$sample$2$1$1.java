package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.internal.ChildCancelledException;
import kotlinx.coroutines.flow.internal.NullSurrogateKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, m150671d2 = {"<anonymous>", "", "result", "Lkotlinx/coroutines/channels/ChannelResult;", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$1$1", m151441f = "Delay.kt", m151442l = {}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class FlowKt__DelayKt$sample$2$1$1 extends SuspendLambda implements Function2<ChannelResult<? extends Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f181427l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f181428m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Ref.ObjectRef f181429n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ReceiveChannel f181430o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlowKt__DelayKt$sample$2$1$1(Ref.ObjectRef objectRef, ReceiveChannel receiveChannel, Continuation continuation) {
        super(2, continuation);
        this.f181429n = objectRef;
        this.f181430o = receiveChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        FlowKt__DelayKt$sample$2$1$1 flowKt__DelayKt$sample$2$1$1 = new FlowKt__DelayKt$sample$2$1$1(this.f181429n, this.f181430o, continuation);
        flowKt__DelayKt$sample$2$1$1.f181428m = obj;
        return flowKt__DelayKt$sample$2$1$1;
    }

    /* JADX INFO: renamed from: g */
    public final Object m159152g(Object obj, Continuation continuation) {
        return ((FlowKt__DelayKt$sample$2$1$1) create(ChannelResult.m158893b(obj), continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m159152g(((ChannelResult) obj).getHolder(), (Continuation) obj2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        IntrinsicsKt.m151432f();
        if (this.f181427l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        Object holder = ((ChannelResult) this.f181428m).getHolder();
        Ref.ObjectRef objectRef = this.f181429n;
        boolean z2 = holder instanceof ChannelResult.Failed;
        if (!z2) {
            objectRef.f175969b = holder;
        }
        ReceiveChannel receiveChannel = this.f181430o;
        if (z2) {
            Throwable thM158896e = ChannelResult.m158896e(holder);
            if (thM158896e != null) {
                throw thM158896e;
            }
            receiveChannel.mo158823c(new ChildCancelledException());
            objectRef.f175969b = NullSurrogateKt.f182191c;
        }
        return Unit.f175455a;
    }
}
