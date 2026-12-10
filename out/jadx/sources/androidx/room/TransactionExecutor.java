package androidx.room;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.json.sdk.controller.InterfaceC14040f;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000fR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m150671d2 = {"Landroidx/room/TransactionExecutor;", "Ljava/util/concurrent/Executor;", "executor", "<init>", "(Ljava/util/concurrent/Executor;)V", "Ljava/lang/Runnable;", InterfaceC14040f.b.f103172g, "", "execute", "(Ljava/lang/Runnable;)V", "c", "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/concurrent/Executor;", "Ljava/util/ArrayDeque;", "Ljava/util/ArrayDeque;", "tasks", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/Runnable;", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "", "f", "Ljava/lang/Object;", "syncLock", "room-runtime_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class TransactionExecutor implements Executor {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Executor executor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ArrayDeque tasks;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Runnable active;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Object syncLock;

    public TransactionExecutor(Executor executor) {
        Intrinsics.m151744j(executor, "executor");
        this.executor = executor;
        this.tasks = new ArrayDeque();
        this.syncLock = new Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m40617b(Runnable command, TransactionExecutor this$0) {
        Intrinsics.m151744j(command, "$command");
        Intrinsics.m151744j(this$0, "this$0");
        try {
            command.run();
        } finally {
            this$0.m40618c();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m40618c() {
        synchronized (this.syncLock) {
            try {
                Object objPoll = this.tasks.poll();
                Runnable runnable = (Runnable) objPoll;
                this.active = runnable;
                if (objPoll != null) {
                    this.executor.execute(runnable);
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(final Runnable command) {
        Intrinsics.m151744j(command, "command");
        synchronized (this.syncLock) {
            try {
                this.tasks.offer(new Runnable() { // from class: androidx.room.x
                    @Override // java.lang.Runnable
                    public final void run() {
                        TransactionExecutor.m40617b(command, this);
                    }
                });
                if (this.active == null) {
                    m40618c();
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
