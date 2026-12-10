package com.json.environment.thread;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.json.C13582i9;
import com.json.C14335zp;
import com.json.HandlerThreadC14106ti;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b6\u00107J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0006\u0010\u0007\u001a\u00020\u0006J$\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\nJ\u001a\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007J\u000e\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002J\u001a\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007J\u000e\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002J\u001a\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007J\u000e\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002J\u001a\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007R\"\u0010\u001c\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0017\u0010$\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\"\u0010#R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010*\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010'R\u0014\u0010,\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010'R\u001b\u00101\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b\u0005\u00100R\u001b\u00105\u001a\u00020%8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b2\u0010/\u001a\u0004\b3\u00104¨\u00068"}, m150671d2 = {"Lcom/ironsource/environment/thread/IronSourceThreadManager;", "", "Ljava/lang/Runnable;", "action", "", "a", "Ljava/util/concurrent/ThreadPoolExecutor;", "getThreadPoolExecutor", "shouldExecuteAsync", "shouldWaitUntilAllOperationsCompleted", "", "tasks", "", "executeTasks", "", "delay", "postOnUiThreadTask", "removeUiThreadTask", "postMediationBackgroundTask", "removeMediationBackgroundTask", "postAdapterBackgroundTask", "removeAdapterBackgroundTask", "postPublisherCallback", "Z", "getUseSharedExecutorService", "()Z", "setUseSharedExecutorService", "(Z)V", "useSharedExecutorService", "Landroid/os/Handler;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/os/Handler;", "uiHandler", "c", "getInitHandler", "()Landroid/os/Handler;", "initHandler", "Lcom/ironsource/ti;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/ironsource/ti;", "mediationBackgroundHandler", "e", "adapterBackgroundHandler", "f", "publisherCallbackHandler", "Lcom/ironsource/zp;", "g", "Lkotlin/Lazy;", "()Lcom/ironsource/zp;", "executorService", "h", "getSharedManagersThread", "()Lcom/ironsource/ti;", "sharedManagersThread", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class IronSourceThreadManager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private static boolean useSharedExecutorService;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private static final Handler initHandler;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private static final HandlerThreadC14106ti mediationBackgroundHandler;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private static final HandlerThreadC14106ti adapterBackgroundHandler;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private static final HandlerThreadC14106ti publisherCallbackHandler;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private static final Lazy executorService;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private static final Lazy sharedManagersThread;

    @NotNull
    public static final IronSourceThreadManager INSTANCE = new IronSourceThreadManager();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final Handler uiHandler = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: com.ironsource.environment.thread.IronSourceThreadManager$a */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Lcom/ironsource/zp;", "a", "()Lcom/ironsource/zp;"}, m150672k = 3, m150673mv = {1, 8, 0})
    static final class C13444a extends Lambda implements Function0<C14335zp> {

        /* JADX INFO: renamed from: a */
        public static final C13444a f100053a = new C13444a();

        C13444a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C14335zp invoke() {
            return new C14335zp(0, null, null, 7, null);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.environment.thread.IronSourceThreadManager$b */
    @Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Lcom/ironsource/ti;", "a", "()Lcom/ironsource/ti;"}, m150672k = 3, m150673mv = {1, 8, 0})
    static final class C13445b extends Lambda implements Function0<HandlerThreadC14106ti> {

        /* JADX INFO: renamed from: a */
        public static final C13445b f100054a = new C13445b();

        C13445b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HandlerThreadC14106ti invoke() {
            HandlerThreadC14106ti handlerThreadC14106ti = new HandlerThreadC14106ti("managersThread");
            handlerThreadC14106ti.start();
            handlerThreadC14106ti.m98388a();
            return handlerThreadC14106ti;
        }
    }

    static {
        HandlerThread handlerThread = new HandlerThread("IronSourceInitiatorHandler");
        handlerThread.start();
        initHandler = new Handler(handlerThread.getLooper());
        HandlerThreadC14106ti handlerThreadC14106ti = new HandlerThreadC14106ti("mediationBackground");
        handlerThreadC14106ti.start();
        handlerThreadC14106ti.m98388a();
        mediationBackgroundHandler = handlerThreadC14106ti;
        HandlerThreadC14106ti handlerThreadC14106ti2 = new HandlerThreadC14106ti("adapterBackground");
        handlerThreadC14106ti2.start();
        handlerThreadC14106ti2.m98388a();
        adapterBackgroundHandler = handlerThreadC14106ti2;
        HandlerThreadC14106ti handlerThreadC14106ti3 = new HandlerThreadC14106ti("publisher-callbacks");
        handlerThreadC14106ti3.start();
        handlerThreadC14106ti3.m98388a();
        publisherCallbackHandler = handlerThreadC14106ti3;
        executorService = LazyKt.m150666b(C13444a.f100053a);
        sharedManagersThread = LazyKt.m150666b(C13445b.f100054a);
    }

    private IronSourceThreadManager() {
    }

    /* JADX INFO: renamed from: a */
    private final C14335zp m94474a() {
        return (C14335zp) executorService.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m94475a(Runnable it, final CountDownLatch latch) {
        Intrinsics.m151744j(it, "$it");
        Intrinsics.m151744j(latch, "$latch");
        it.run();
        new Runnable() { // from class: com.ironsource.environment.thread.a
            @Override // java.lang.Runnable
            public final void run() {
                IronSourceThreadManager.m94476a(latch);
            }
        }.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m94476a(CountDownLatch latch) {
        Intrinsics.m151744j(latch, "$latch");
        latch.countDown();
    }

    /* JADX INFO: renamed from: a */
    private final boolean m94477a(Runnable action) {
        return useSharedExecutorService && m94474a().getQueue().contains(action);
    }

    public static /* synthetic */ void postAdapterBackgroundTask$default(IronSourceThreadManager ironSourceThreadManager, Runnable runnable, long j3, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            j3 = 0;
        }
        ironSourceThreadManager.postAdapterBackgroundTask(runnable, j3);
    }

    public static /* synthetic */ void postMediationBackgroundTask$default(IronSourceThreadManager ironSourceThreadManager, Runnable runnable, long j3, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            j3 = 0;
        }
        ironSourceThreadManager.postMediationBackgroundTask(runnable, j3);
    }

    public static /* synthetic */ void postOnUiThreadTask$default(IronSourceThreadManager ironSourceThreadManager, Runnable runnable, long j3, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            j3 = 0;
        }
        ironSourceThreadManager.postOnUiThreadTask(runnable, j3);
    }

    public static /* synthetic */ void postPublisherCallback$default(IronSourceThreadManager ironSourceThreadManager, Runnable runnable, long j3, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            j3 = 0;
        }
        ironSourceThreadManager.postPublisherCallback(runnable, j3);
    }

    public final void executeTasks(boolean shouldExecuteAsync, boolean shouldWaitUntilAllOperationsCompleted, @NotNull List<? extends Runnable> tasks) {
        Intrinsics.m151744j(tasks, "tasks");
        if (!shouldExecuteAsync) {
            Iterator<T> it = tasks.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            return;
        }
        if (!shouldWaitUntilAllOperationsCompleted) {
            Iterator<T> it2 = tasks.iterator();
            while (it2.hasNext()) {
                postMediationBackgroundTask$default(INSTANCE, (Runnable) it2.next(), 0L, 2, null);
            }
            return;
        }
        final CountDownLatch countDownLatch = new CountDownLatch(tasks.size());
        for (final Runnable runnable : tasks) {
            postMediationBackgroundTask$default(INSTANCE, new Runnable() { // from class: com.ironsource.environment.thread.b
                @Override // java.lang.Runnable
                public final void run() {
                    IronSourceThreadManager.m94475a(runnable, countDownLatch);
                }
            }, 0L, 2, null);
        }
        try {
            countDownLatch.await();
        } catch (InterruptedException e3) {
            C13582i9.m95343d().m95345a(e3);
        }
    }

    @NotNull
    public final Handler getInitHandler() {
        return initHandler;
    }

    @NotNull
    public final HandlerThreadC14106ti getSharedManagersThread() {
        return (HandlerThreadC14106ti) sharedManagersThread.getValue();
    }

    @NotNull
    public final ThreadPoolExecutor getThreadPoolExecutor() {
        return new ThreadPoolExecutor(Runtime.getRuntime().availableProcessors(), Runtime.getRuntime().availableProcessors(), Long.MAX_VALUE, TimeUnit.NANOSECONDS, new LinkedBlockingQueue());
    }

    public final boolean getUseSharedExecutorService() {
        return useSharedExecutorService;
    }

    @JvmOverloads
    public final void postAdapterBackgroundTask(@NotNull Runnable action) {
        Intrinsics.m151744j(action, "action");
        postAdapterBackgroundTask$default(this, action, 0L, 2, null);
    }

    @JvmOverloads
    public final void postAdapterBackgroundTask(@NotNull Runnable action, long delay) {
        Intrinsics.m151744j(action, "action");
        if (useSharedExecutorService) {
            m94474a().schedule(action, delay, TimeUnit.MILLISECONDS);
        } else {
            adapterBackgroundHandler.m98390a(action, delay);
        }
    }

    @JvmOverloads
    public final void postMediationBackgroundTask(@NotNull Runnable action) {
        Intrinsics.m151744j(action, "action");
        postMediationBackgroundTask$default(this, action, 0L, 2, null);
    }

    @JvmOverloads
    public final void postMediationBackgroundTask(@NotNull Runnable action, long delay) {
        Intrinsics.m151744j(action, "action");
        if (useSharedExecutorService) {
            m94474a().schedule(action, delay, TimeUnit.MILLISECONDS);
        } else {
            mediationBackgroundHandler.m98390a(action, delay);
        }
    }

    @JvmOverloads
    public final void postOnUiThreadTask(@NotNull Runnable action) {
        Intrinsics.m151744j(action, "action");
        postOnUiThreadTask$default(this, action, 0L, 2, null);
    }

    @JvmOverloads
    public final void postOnUiThreadTask(@NotNull Runnable action, long delay) {
        Intrinsics.m151744j(action, "action");
        uiHandler.postDelayed(action, delay);
    }

    @JvmOverloads
    public final void postPublisherCallback(@NotNull Runnable action) {
        Intrinsics.m151744j(action, "action");
        postPublisherCallback$default(this, action, 0L, 2, null);
    }

    @JvmOverloads
    public final void postPublisherCallback(@NotNull Runnable action, long delay) {
        Intrinsics.m151744j(action, "action");
        publisherCallbackHandler.m98390a(action, delay);
    }

    public final void removeAdapterBackgroundTask(@NotNull Runnable action) {
        Intrinsics.m151744j(action, "action");
        if (m94477a(action)) {
            m94474a().remove(action);
        } else {
            adapterBackgroundHandler.m98391b(action);
        }
    }

    public final void removeMediationBackgroundTask(@NotNull Runnable action) {
        Intrinsics.m151744j(action, "action");
        if (m94477a(action)) {
            m94474a().remove(action);
        } else {
            mediationBackgroundHandler.m98391b(action);
        }
    }

    public final void removeUiThreadTask(@NotNull Runnable action) {
        Intrinsics.m151744j(action, "action");
        uiHandler.removeCallbacks(action);
    }

    public final void setUseSharedExecutorService(boolean z2) {
        useSharedExecutorService = z2;
    }
}
