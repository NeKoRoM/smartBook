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
import kotlinx.coroutines.flow.internal.NullSurrogateKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, m150671d2 = {"<anonymous>", "", "value", "Lkotlinx/coroutines/channels/ChannelResult;", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$2", m151441f = "Delay.kt", m151442l = {236}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class FlowKt__DelayKt$debounceInternal$1$3$2 extends SuspendLambda implements Function2<ChannelResult<? extends Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f181405l;

    /* JADX INFO: renamed from: m */
    int f181406m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f181407n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Ref.ObjectRef f181408o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ FlowCollector f181409p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlowKt__DelayKt$debounceInternal$1$3$2(Ref.ObjectRef objectRef, FlowCollector flowCollector, Continuation continuation) {
        super(2, continuation);
        this.f181408o = objectRef;
        this.f181409p = flowCollector;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        FlowKt__DelayKt$debounceInternal$1$3$2 flowKt__DelayKt$debounceInternal$1$3$2 = new FlowKt__DelayKt$debounceInternal$1$3$2(this.f181408o, this.f181409p, continuation);
        flowKt__DelayKt$debounceInternal$1$3$2.f181407n = obj;
        return flowKt__DelayKt$debounceInternal$1$3$2;
    }

    /* JADX INFO: renamed from: g */
    public final Object m159150g(Object obj, Continuation continuation) {
        return ((FlowKt__DelayKt$debounceInternal$1$3$2) create(ChannelResult.m158893b(obj), continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m159150g(((ChannelResult) obj).getHolder(), (Continuation) obj2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f181406m;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Object holder = ((ChannelResult) this.f181407n).getHolder();
            objectRef = this.f181408o;
            boolean z2 = holder instanceof ChannelResult.Failed;
            if (!z2) {
                objectRef.f175969b = holder;
            }
            FlowCollector flowCollector = this.f181409p;
            if (z2) {
                Throwable thM158896e = ChannelResult.m158896e(holder);
                if (thM158896e != null) {
                    throw thM158896e;
                }
                Object obj2 = objectRef.f175969b;
                if (obj2 != null) {
                    if (obj2 == NullSurrogateKt.f182189a) {
                        obj2 = null;
                    }
                    this.f181407n = holder;
                    this.f181405l = objectRef;
                    this.f181406m = 1;
                    if (flowCollector.emit(obj2, this) == objF) {
                        return objF;
                    }
                    objectRef2 = objectRef;
                }
                objectRef.f175969b = NullSurrogateKt.f182191c;
            }
            return Unit.f175455a;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        objectRef2 = (Ref.ObjectRef) this.f181405l;
        ResultKt.m150695b(obj);
        objectRef = objectRef2;
        objectRef.f175969b = NullSurrogateKt.f182191c;
        return Unit.f175455a;
    }
}
