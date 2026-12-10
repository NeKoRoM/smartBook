package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ReceiveChannel;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "delayMillis", "Lkotlinx/coroutines/channels/ReceiveChannel;", "", "a", "(Lkotlinx/coroutines/CoroutineScope;J)Lkotlinx/coroutines/channels/ReceiveChannel;", "kotlinx-coroutines-core"}, m150672k = 5, m150673mv = {2, 0, 0}, m150675xi = 48, m150676xs = "kotlinx/coroutines/flow/FlowKt")
@SourceDebugExtension
final /* synthetic */ class FlowKt__DelayKt {
    /* JADX INFO: renamed from: a */
    public static final ReceiveChannel m159148a(CoroutineScope coroutineScope, long j3) {
        return ProduceKt.m158984d(coroutineScope, null, 0, new FlowKt__DelayKt$fixedPeriodTicker$1(j3, null), 1, null);
    }
}
