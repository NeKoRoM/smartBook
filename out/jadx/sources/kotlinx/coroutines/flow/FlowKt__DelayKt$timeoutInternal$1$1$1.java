package kotlinx.coroutines.flow;

import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.ChannelResult;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004H\n"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "value", "Lkotlinx/coroutines/channels/ChannelResult;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1$1$1", m151441f = "Delay.kt", m151442l = {395}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class FlowKt__DelayKt$timeoutInternal$1$1$1 extends SuspendLambda implements Function2<ChannelResult<Object>, Continuation<? super Boolean>, Object> {

    /* JADX INFO: renamed from: l */
    int f181447l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f181448m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ FlowCollector f181449n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlowKt__DelayKt$timeoutInternal$1$1$1(FlowCollector flowCollector, Continuation continuation) {
        super(2, continuation);
        this.f181449n = flowCollector;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        FlowKt__DelayKt$timeoutInternal$1$1$1 flowKt__DelayKt$timeoutInternal$1$1$1 = new FlowKt__DelayKt$timeoutInternal$1$1$1(this.f181449n, continuation);
        flowKt__DelayKt$timeoutInternal$1$1$1.f181448m = obj;
        return flowKt__DelayKt$timeoutInternal$1$1$1;
    }

    /* JADX INFO: renamed from: g */
    public final Object m159155g(Object obj, Continuation continuation) {
        return ((FlowKt__DelayKt$timeoutInternal$1$1$1) create(ChannelResult.m158893b(obj), continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m159155g(((ChannelResult) obj).getHolder(), (Continuation) obj2);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003c  */
    /* JADX WARN: Code duplicated, block: B:19:0x0042  */
    /* JADX WARN: Code duplicated, block: B:21:0x0048  */
    /* JADX WARN: Code duplicated, block: B:22:0x0049  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object holder;
        Object obj2;
        Throwable thM158896e;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f181447l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            holder = ((ChannelResult) this.f181448m).getHolder();
            FlowCollector flowCollector = this.f181449n;
            if (!(holder instanceof ChannelResult.Failed)) {
                this.f181448m = holder;
                this.f181447l = 1;
                if (flowCollector.emit(holder, this) == objF) {
                    return objF;
                }
                obj2 = holder;
            }
            if (holder instanceof ChannelResult.Closed) {
                return Boxing.m151433a(true);
            }
            thM158896e = ChannelResult.m158896e(holder);
            if (thM158896e == null) {
                return Boxing.m151433a(false);
            }
            throw thM158896e;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        obj2 = this.f181448m;
        ResultKt.m150695b(obj);
        holder = obj2;
        if (holder instanceof ChannelResult.Closed) {
            return Boxing.m151433a(true);
        }
        thM158896e = ChannelResult.m158896e(holder);
        if (thM158896e == null) {
            return Boxing.m151433a(false);
        }
        throw thM158896e;
    }
}
