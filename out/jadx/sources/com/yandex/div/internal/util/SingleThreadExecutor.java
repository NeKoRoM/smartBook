package com.yandex.div.internal.util;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.annotations.InternalApi;
import com.yandex.div.internal.Assert;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@InternalApi
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001:\u0001!B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\fJ\u001b\u0010\u0011\u001a\u00020\n2\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000fH$¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001d\u001a\b\u0018\u00010\u001aR\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001e\u0010 \u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001f¨\u0006\""}, m150671d2 = {"Lcom/yandex/div/internal/util/SingleThreadExecutor;", "", "Ljava/util/concurrent/Executor;", "executor", "", "threadNameSuffix", "<init>", "(Ljava/util/concurrent/Executor;Ljava/lang/String;)V", "Ljava/lang/Runnable;", "task", "", "g", "(Ljava/lang/Runnable;)V", "i", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "e", "h", "(Ljava/lang/RuntimeException;)V", "a", "Ljava/util/concurrent/Executor;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "c", "Ljava/lang/Object;", "monitor", "Lcom/yandex/div/internal/util/SingleThreadExecutor$Worker;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/div/internal/util/SingleThreadExecutor$Worker;", "currentWorker", "", "Ljava/util/List;", "passedTasks", "Worker", "utils_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public abstract class SingleThreadExecutor {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Executor executor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String threadNameSuffix;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Object monitor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Worker currentWorker;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private List passedTasks;

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Lcom/yandex/div/internal/util/SingleThreadExecutor$Worker;", "Lcom/yandex/div/internal/util/NamedRunnable;", "<init>", "(Lcom/yandex/div/internal/util/SingleThreadExecutor;)V", "", "a", "()V", "utils_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @SourceDebugExtension
    private final class Worker extends NamedRunnable {
        public Worker() {
            super(SingleThreadExecutor.this.threadNameSuffix);
        }

        @Override // com.yandex.div.internal.util.NamedRunnable
        /* JADX INFO: renamed from: a */
        public void mo123543a() {
            Object obj = SingleThreadExecutor.this.monitor;
            SingleThreadExecutor singleThreadExecutor = SingleThreadExecutor.this;
            synchronized (obj) {
                if (Intrinsics.m151739e(singleThreadExecutor.currentWorker, this) && singleThreadExecutor.passedTasks != null) {
                    List list = singleThreadExecutor.passedTasks;
                    singleThreadExecutor.passedTasks = null;
                    Unit unit = Unit.f175455a;
                    boolean z2 = true;
                    while (z2) {
                        if (list != null) {
                            try {
                                SingleThreadExecutor singleThreadExecutor2 = SingleThreadExecutor.this;
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    try {
                                        ((Runnable) it.next()).run();
                                    } catch (RuntimeException e3) {
                                        singleThreadExecutor2.mo119929h(e3);
                                    }
                                }
                            } catch (Throwable th) {
                                Object obj2 = SingleThreadExecutor.this.monitor;
                                SingleThreadExecutor singleThreadExecutor3 = SingleThreadExecutor.this;
                                synchronized (obj2) {
                                    singleThreadExecutor3.currentWorker = null;
                                    Unit unit2 = Unit.f175455a;
                                    throw th;
                                }
                            }
                        }
                        Object obj3 = SingleThreadExecutor.this.monitor;
                        SingleThreadExecutor singleThreadExecutor4 = SingleThreadExecutor.this;
                        synchronized (obj3) {
                            try {
                                if (singleThreadExecutor4.passedTasks != null) {
                                    list = singleThreadExecutor4.passedTasks;
                                    singleThreadExecutor4.passedTasks = null;
                                } else {
                                    singleThreadExecutor4.currentWorker = null;
                                    z2 = false;
                                }
                                Unit unit3 = Unit.f175455a;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                    return;
                }
                Assert.m123222k("We shouldn't create excessive workers");
            }
        }
    }

    public SingleThreadExecutor(Executor executor, String threadNameSuffix) {
        Intrinsics.m151744j(executor, "executor");
        Intrinsics.m151744j(threadNameSuffix, "threadNameSuffix");
        this.executor = executor;
        this.threadNameSuffix = threadNameSuffix;
        this.monitor = new Object();
    }

    /* JADX INFO: renamed from: g */
    private final void m123557g(Runnable task) {
        if (this.passedTasks == null) {
            this.passedTasks = new ArrayList(2);
        }
        List list = this.passedTasks;
        if (list != null) {
            list.add(task);
        }
    }

    /* JADX INFO: renamed from: h */
    protected abstract void mo119929h(RuntimeException e3);

    /* JADX INFO: renamed from: i */
    public final void m123558i(Runnable task) {
        Worker worker;
        Intrinsics.m151744j(task, "task");
        synchronized (this.monitor) {
            try {
                m123557g(task);
                if (this.currentWorker == null) {
                    worker = new Worker();
                    this.currentWorker = worker;
                } else {
                    worker = null;
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (worker != null) {
            this.executor.execute(worker);
        }
    }
}
