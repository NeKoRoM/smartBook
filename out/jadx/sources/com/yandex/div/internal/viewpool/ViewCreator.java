package com.yandex.div.internal.viewpool;

import android.os.Process;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.yandex.div.histogram.CpuUsageHistogramReporter;
import com.yandex.div.histogram.util.Cancelable;
import com.yandex.div.internal.util.UtilsKt;
import java.util.Iterator;
import java.util.PriorityQueue;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u000b2\u00020\u0001:\u0003\u0012\u0013\u0014B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\r\u001a\u00020\n2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0000¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0010¨\u0006\u0015"}, m150671d2 = {"Lcom/yandex/div/internal/viewpool/ViewCreator;", "", "Lcom/yandex/div/histogram/CpuUsageHistogramReporter;", "cpuUsageHistogramReporter", "<init>", "(Lcom/yandex/div/histogram/CpuUsageHistogramReporter;)V", "Lcom/yandex/div/internal/viewpool/AdvanceViewPool$Channel;", "channel", "", HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div/internal/viewpool/AdvanceViewPool$Channel;I)V", "a", "(Lcom/yandex/div/internal/viewpool/AdvanceViewPool$Channel;)V", "Lcom/yandex/div/internal/viewpool/ViewCreator$ViewCreatorThread;", "Lcom/yandex/div/internal/viewpool/ViewCreator$ViewCreatorThread;", "creatorThread", "Companion", "CreateViewTask", "ViewCreatorThread", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class ViewCreator {

    /* JADX INFO: renamed from: b */
    private static final Companion f135760b = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ViewCreatorThread creatorThread;

    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, m150671d2 = {"Lcom/yandex/div/internal/viewpool/ViewCreator$Companion;", "", "()V", "CPU_USAGE_HISTOGRAM_NAME", "", "TASK_HIGHEST_PRIORITY", "", "TASK_QUEUE_INITIAL_CAPACITY", "THREAD_DEFAULT_PRIORITY", "THREAD_LOW_PRIORITY", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u001b\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\f\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001b\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR!\u0010\u001f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0015\u0010\u001e¨\u0006 "}, m150671d2 = {"Lcom/yandex/div/internal/viewpool/ViewCreator$CreateViewTask;", "Ljava/lang/Runnable;", "", "Lcom/yandex/div/internal/viewpool/AdvanceViewPool$Channel;", "channel", "", HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, "<init>", "(Lcom/yandex/div/internal/viewpool/AdvanceViewPool$Channel;I)V", "", "run", "()V", "other", "a", "(Lcom/yandex/div/internal/viewpool/ViewCreator$CreateViewTask;)I", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "", "c", "Ljava/lang/String;", "()Ljava/lang/String;", "viewName", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/properties/ReadWriteProperty;", "()Lcom/yandex/div/internal/viewpool/AdvanceViewPool$Channel;", "channelRef", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private static final class CreateViewTask implements Runnable, Comparable<CreateViewTask> {

        /* JADX INFO: renamed from: f */
        static final /* synthetic */ KProperty[] f135762f = {Reflection.m151775j(new PropertyReference1Impl(CreateViewTask.class, "channelRef", "getChannelRef()Lcom/yandex/div/internal/viewpool/AdvanceViewPool$Channel;", 0))};

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final int priority;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String viewName;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final ReadWriteProperty channelRef;

        public CreateViewTask(AdvanceViewPool.Channel channel, int i3) {
            Intrinsics.m151744j(channel, "channel");
            this.priority = i3;
            this.viewName = channel.getViewName();
            this.channelRef = UtilsKt.m123567c(channel);
        }

        /* JADX INFO: renamed from: b */
        private final AdvanceViewPool.Channel m123613b() {
            return (AdvanceViewPool.Channel) this.channelRef.getValue(this, f135762f[0]);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(CreateViewTask other) {
            Intrinsics.m151744j(other, "other");
            int i3 = this.priority - other.priority;
            return i3 != 0 ? i3 : !Intrinsics.m151739e(this.viewName, other.viewName) ? 1 : 0;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getViewName() {
            return this.viewName;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.m151739e(CreateViewTask.class, other != null ? other.getClass() : null)) {
                return false;
            }
            Intrinsics.m151742h(other, "null cannot be cast to non-null type com.yandex.div.internal.viewpool.ViewCreator.CreateViewTask");
            CreateViewTask createViewTask = (CreateViewTask) other;
            return Intrinsics.m151739e(this.viewName, createViewTask.viewName) && this.priority == createViewTask.priority;
        }

        public int hashCode() {
            return ((6913 + this.priority) * 31) + this.viewName.hashCode();
        }

        @Override // java.lang.Runnable
        public void run() {
            AdvanceViewPool.Channel channelM123613b = m123613b();
            if (channelM123613b != null) {
                channelM123613b.m123578f();
            }
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR%\u0010\u0014\u001a\u0010\u0012\f\u0012\n \u0010*\u0004\u0018\u00010\u000f0\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R(\u0010\u0019\u001a\u0004\u0018\u00010\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\f\u0010\u0018¨\u0006\u001a"}, m150671d2 = {"Lcom/yandex/div/internal/viewpool/ViewCreator$ViewCreatorThread;", "Ljava/lang/Thread;", "", "name", "Lcom/yandex/div/histogram/CpuUsageHistogramReporter;", "cpuUsageHistogramReporter", "<init>", "(Ljava/lang/String;Lcom/yandex/div/histogram/CpuUsageHistogramReporter;)V", "", "a", "()V", "run", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/histogram/CpuUsageHistogramReporter;", "Lcom/yandex/div/internal/viewpool/BatchBlockingQueue;", "Lcom/yandex/div/internal/viewpool/ViewCreator$CreateViewTask;", "kotlin.jvm.PlatformType", "c", "Lcom/yandex/div/internal/viewpool/BatchBlockingQueue;", "()Lcom/yandex/div/internal/viewpool/BatchBlockingQueue;", "taskQueue", "<set-?>", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/String;", "()Ljava/lang/String;", "currentViewName", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private static final class ViewCreatorThread extends Thread {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final CpuUsageHistogramReporter cpuUsageHistogramReporter;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final BatchBlockingQueue taskQueue;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private volatile String currentViewName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewCreatorThread(String name, CpuUsageHistogramReporter cpuUsageHistogramReporter) {
            super(name);
            Intrinsics.m151744j(name, "name");
            Intrinsics.m151744j(cpuUsageHistogramReporter, "cpuUsageHistogramReporter");
            this.cpuUsageHistogramReporter = cpuUsageHistogramReporter;
            this.taskQueue = new BatchBlockingQueue(new PriorityQueue(32));
            setPriority(5);
        }

        /* JADX INFO: renamed from: a */
        private final void m123616a() {
            CreateViewTask createViewTask = (CreateViewTask) this.taskQueue.poll();
            if (createViewTask == null) {
                try {
                    setPriority(3);
                    createViewTask = (CreateViewTask) this.taskQueue.take();
                    setPriority(5);
                    Intrinsics.m151743i(createViewTask, "run {\n                //…          }\n            }");
                } catch (Throwable th) {
                    setPriority(5);
                    throw th;
                }
            }
            this.currentViewName = createViewTask.getViewName();
            createViewTask.run();
            this.currentViewName = null;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getCurrentViewName() {
            return this.currentViewName;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final BatchBlockingQueue getTaskQueue() {
            return this.taskQueue;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Cancelable cancelableMo123132a = this.cpuUsageHistogramReporter.mo123132a("Div.ViewPool.CPU", Process.myTid());
            while (true) {
                try {
                    try {
                        m123616a();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        cancelableMo123132a.cancel();
                        return;
                    }
                } catch (Throwable th) {
                    cancelableMo123132a.cancel();
                    throw th;
                }
            }
        }
    }

    public ViewCreator(CpuUsageHistogramReporter cpuUsageHistogramReporter) {
        Intrinsics.m151744j(cpuUsageHistogramReporter, "cpuUsageHistogramReporter");
        ViewCreatorThread viewCreatorThread = new ViewCreatorThread("ViewPoolThread", cpuUsageHistogramReporter);
        this.creatorThread = viewCreatorThread;
        viewCreatorThread.start();
    }

    /* JADX INFO: renamed from: a */
    public final void m123611a(AdvanceViewPool.Channel channel) {
        Intrinsics.m151744j(channel, "channel");
        if (Intrinsics.m151739e(channel.getViewName(), this.creatorThread.getCurrentViewName()) || channel.getNotEmpty()) {
            return;
        }
        BatchBlockingQueue taskQueue = this.creatorThread.getTaskQueue();
        taskQueue.lock.lock();
        try {
            if (!Intrinsics.m151739e(channel.getViewName(), this.creatorThread.getCurrentViewName()) && !channel.getNotEmpty()) {
                taskQueue = this.creatorThread.getTaskQueue();
                taskQueue.lock.lock();
                try {
                    Iterator it = taskQueue.queue.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.m151739e(((CreateViewTask) it.next()).getViewName(), channel.getViewName())) {
                            it.remove();
                            break;
                        }
                    }
                    taskQueue.lock.unlock();
                    this.creatorThread.getTaskQueue().offer(new CreateViewTask(channel, -1));
                    Unit unit = Unit.f175455a;
                    return;
                } finally {
                    taskQueue.lock.unlock();
                }
            }
            taskQueue.lock.unlock();
        } catch (Throwable th) {
            taskQueue.lock.unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m123612b(AdvanceViewPool.Channel channel, int priority) {
        Intrinsics.m151744j(channel, "channel");
        this.creatorThread.getTaskQueue().offer(new CreateViewTask(channel, priority));
    }
}
