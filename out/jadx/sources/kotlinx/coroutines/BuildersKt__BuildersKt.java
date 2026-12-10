package kotlinx.coroutines;

import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aS\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012'\u0010\b\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003¢\u0006\u0002\b\u0007\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/coroutines/CoroutineContext;", "context", "Lkotlin/Function2;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "a", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m150672k = 5, m150673mv = {2, 0, 0}, m150675xi = 48, m150676xs = "kotlinx/coroutines/BuildersKt")
@SourceDebugExtension
public final /* synthetic */ class BuildersKt__BuildersKt {
    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    /* JADX INFO: renamed from: a */
    public static final Object m158289a(CoroutineContext coroutineContext, Function2 function2) {
        EventLoop eventLoopM158651a;
        CoroutineContext coroutineContextM158388k;
        Thread threadCurrentThread = Thread.currentThread();
        ContinuationInterceptor continuationInterceptor = (ContinuationInterceptor) coroutineContext.get(ContinuationInterceptor.INSTANCE);
        if (continuationInterceptor == null) {
            eventLoopM158651a = ThreadLocalEventLoop.f180811a.m158652b();
            coroutineContextM158388k = CoroutineContextKt.m158388k(GlobalScope.f180758b, coroutineContext.plus(eventLoopM158651a));
        } else {
            EventLoop eventLoop = continuationInterceptor instanceof EventLoop ? (EventLoop) continuationInterceptor : null;
            if (eventLoop == null) {
                eventLoopM158651a = ThreadLocalEventLoop.f180811a.m158651a();
            } else {
                EventLoop eventLoop2 = eventLoop.m158469Z0() ? eventLoop : null;
                if (eventLoop2 == null) {
                    eventLoopM158651a = ThreadLocalEventLoop.f180811a.m158651a();
                } else {
                    eventLoopM158651a = eventLoop2;
                }
            }
            coroutineContextM158388k = CoroutineContextKt.m158388k(GlobalScope.f180758b, coroutineContext);
        }
        BlockingCoroutine blockingCoroutine = new BlockingCoroutine(coroutineContextM158388k, threadCurrentThread, eventLoopM158651a);
        blockingCoroutine.m158245B1(CoroutineStart.DEFAULT, blockingCoroutine, function2);
        return blockingCoroutine.m158278C1();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m158290b(CoroutineContext coroutineContext, Function2 function2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f175698b;
        }
        return BuildersKt.m158286e(coroutineContext, function2);
    }
}
