package io.ktor.client.engine;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "c", "()Lkotlinx/coroutines/ExecutorCoroutineDispatcher;"}, m150672k = 3, m150673mv = {1, 7, 1})
final class HttpClientJvmEngine$_dispatcher$2 extends Lambda implements Function0<ExecutorCoroutineDispatcher> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ HttpClientJvmEngine f166467g;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final Thread m146162f(Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setDaemon(true);
        return thread;
    }

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final ExecutorCoroutineDispatcher invoke() {
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(this.f166467g.getConfig().getThreadsCount(), new ThreadFactory() { // from class: io.ktor.client.engine.a
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return HttpClientJvmEngine$_dispatcher$2.m146162f(runnable);
            }
        });
        Intrinsics.m151743i(executorServiceNewFixedThreadPool, "newFixedThreadPool(confi…e\n            }\n        }");
        return ExecutorsKt.m158507c(executorServiceNewFixedThreadPool);
    }
}
