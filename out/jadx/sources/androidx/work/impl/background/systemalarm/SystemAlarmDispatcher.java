package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.annotation.RestrictTo;
import androidx.work.Logger;
import androidx.work.impl.ExecutionListener;
import androidx.work.impl.Processor;
import androidx.work.impl.StartStopTokens;
import androidx.work.impl.WorkLauncher;
import androidx.work.impl.WorkLauncherImpl;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.model.WorkGenerationalId;
import androidx.work.impl.utils.WakeLocks;
import androidx.work.impl.utils.WorkTimer;
import androidx.work.impl.utils.taskexecutor.SerialExecutor;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo
public class SystemAlarmDispatcher implements ExecutionListener {

    /* JADX INFO: renamed from: n */
    static final String f48999n = Logger.m41906i("SystemAlarmDispatcher");

    /* JADX INFO: renamed from: b */
    final Context f49000b;

    /* JADX INFO: renamed from: c */
    final TaskExecutor f49001c;

    /* JADX INFO: renamed from: d */
    private final WorkTimer f49002d;

    /* JADX INFO: renamed from: f */
    private final Processor f49003f;

    /* JADX INFO: renamed from: g */
    private final WorkManagerImpl f49004g;

    /* JADX INFO: renamed from: h */
    final CommandHandler f49005h;

    /* JADX INFO: renamed from: i */
    final List f49006i;

    /* JADX INFO: renamed from: j */
    Intent f49007j;

    /* JADX INFO: renamed from: k */
    private CommandsCompletedListener f49008k;

    /* JADX INFO: renamed from: l */
    private StartStopTokens f49009l;

    /* JADX INFO: renamed from: m */
    private final WorkLauncher f49010m;

    static class AddRunnable implements Runnable {

        /* JADX INFO: renamed from: b */
        private final SystemAlarmDispatcher f49012b;

        /* JADX INFO: renamed from: c */
        private final Intent f49013c;

        /* JADX INFO: renamed from: d */
        private final int f49014d;

        AddRunnable(SystemAlarmDispatcher systemAlarmDispatcher, Intent intent, int i3) {
            this.f49012b = systemAlarmDispatcher;
            this.f49013c = intent;
            this.f49014d = i3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f49012b.m42166a(this.f49013c, this.f49014d);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    interface CommandsCompletedListener {
        /* JADX INFO: renamed from: b */
        void mo42175b();
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class DequeueAndCheckForCompletion implements Runnable {

        /* JADX INFO: renamed from: b */
        private final SystemAlarmDispatcher f49015b;

        DequeueAndCheckForCompletion(SystemAlarmDispatcher systemAlarmDispatcher) {
            this.f49015b = systemAlarmDispatcher;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f49015b.m42167c();
        }
    }

    SystemAlarmDispatcher(Context context) {
        this(context, null, null, null);
    }

    SystemAlarmDispatcher(Context context, Processor processor, WorkManagerImpl workManagerImpl, WorkLauncher workLauncher) {
        Context applicationContext = context.getApplicationContext();
        this.f49000b = applicationContext;
        this.f49009l = new StartStopTokens();
        workManagerImpl = workManagerImpl == null ? WorkManagerImpl.m42073l(context) : workManagerImpl;
        this.f49004g = workManagerImpl;
        this.f49005h = new CommandHandler(applicationContext, workManagerImpl.m42075j().getClock(), this.f49009l);
        this.f49002d = new WorkTimer(workManagerImpl.m42075j().getRunnableScheduler());
        processor = processor == null ? workManagerImpl.m42077n() : processor;
        this.f49003f = processor;
        TaskExecutor taskExecutorM42081r = workManagerImpl.m42081r();
        this.f49001c = taskExecutorM42081r;
        this.f49010m = workLauncher == null ? new WorkLauncherImpl(processor, taskExecutorM42081r) : workLauncher;
        processor.m41997e(this);
        this.f49006i = new ArrayList();
        this.f49007j = null;
    }

    /* JADX INFO: renamed from: b */
    private void m42163b() {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    /* JADX INFO: renamed from: j */
    private boolean m42164j(String str) {
        m42163b();
        synchronized (this.f49006i) {
            try {
                Iterator it = this.f49006i.iterator();
                while (it.hasNext()) {
                    if (str.equals(((Intent) it.next()).getAction())) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    private void m42165l() {
        m42163b();
        PowerManager.WakeLock wakeLockM42502b = WakeLocks.m42502b(this.f49000b, "ProcessCommand");
        try {
            wakeLockM42502b.acquire();
            this.f49004g.m42081r().mo42541b(new Runnable() { // from class: androidx.work.impl.background.systemalarm.SystemAlarmDispatcher.1
                @Override // java.lang.Runnable
                public void run() {
                    Executor executorMo42542c;
                    DequeueAndCheckForCompletion dequeueAndCheckForCompletion;
                    synchronized (SystemAlarmDispatcher.this.f49006i) {
                        SystemAlarmDispatcher systemAlarmDispatcher = SystemAlarmDispatcher.this;
                        systemAlarmDispatcher.f49007j = (Intent) systemAlarmDispatcher.f49006i.get(0);
                    }
                    Intent intent = SystemAlarmDispatcher.this.f49007j;
                    if (intent != null) {
                        String action = intent.getAction();
                        int intExtra = SystemAlarmDispatcher.this.f49007j.getIntExtra("KEY_START_ID", 0);
                        Logger loggerM41904e = Logger.m41904e();
                        String str = SystemAlarmDispatcher.f48999n;
                        loggerM41904e.mo41907a(str, "Processing command " + SystemAlarmDispatcher.this.f49007j + ", " + intExtra);
                        PowerManager.WakeLock wakeLockM42502b2 = WakeLocks.m42502b(SystemAlarmDispatcher.this.f49000b, action + " (" + intExtra + ")");
                        try {
                            Logger.m41904e().mo41907a(str, "Acquiring operation wake lock (" + action + ") " + wakeLockM42502b2);
                            wakeLockM42502b2.acquire();
                            SystemAlarmDispatcher systemAlarmDispatcher2 = SystemAlarmDispatcher.this;
                            systemAlarmDispatcher2.f49005h.m42151q(systemAlarmDispatcher2.f49007j, intExtra, systemAlarmDispatcher2);
                            Logger.m41904e().mo41907a(str, "Releasing operation wake lock (" + action + ") " + wakeLockM42502b2);
                            wakeLockM42502b2.release();
                            executorMo42542c = SystemAlarmDispatcher.this.f49001c.mo42542c();
                            dequeueAndCheckForCompletion = new DequeueAndCheckForCompletion(SystemAlarmDispatcher.this);
                        } catch (Throwable th) {
                            try {
                                Logger loggerM41904e2 = Logger.m41904e();
                                String str2 = SystemAlarmDispatcher.f48999n;
                                loggerM41904e2.mo41910d(str2, "Unexpected error in onHandleIntent", th);
                                Logger.m41904e().mo41907a(str2, "Releasing operation wake lock (" + action + ") " + wakeLockM42502b2);
                                wakeLockM42502b2.release();
                                executorMo42542c = SystemAlarmDispatcher.this.f49001c.mo42542c();
                                dequeueAndCheckForCompletion = new DequeueAndCheckForCompletion(SystemAlarmDispatcher.this);
                            } catch (Throwable th2) {
                                Logger.m41904e().mo41907a(SystemAlarmDispatcher.f48999n, "Releasing operation wake lock (" + action + ") " + wakeLockM42502b2);
                                wakeLockM42502b2.release();
                                SystemAlarmDispatcher.this.f49001c.mo42542c().execute(new DequeueAndCheckForCompletion(SystemAlarmDispatcher.this));
                                throw th2;
                            }
                        }
                        executorMo42542c.execute(dequeueAndCheckForCompletion);
                    }
                }
            });
        } finally {
            wakeLockM42502b.release();
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m42166a(Intent intent, int i3) {
        Logger loggerM41904e = Logger.m41904e();
        String str = f48999n;
        loggerM41904e.mo41907a(str, "Adding command " + intent + " (" + i3 + ")");
        m42163b();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            Logger.m41904e().mo41914k(str, "Unknown command. Ignoring");
            return false;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action) && m42164j("ACTION_CONSTRAINTS_CHANGED")) {
            return false;
        }
        intent.putExtra("KEY_START_ID", i3);
        synchronized (this.f49006i) {
            try {
                boolean zIsEmpty = this.f49006i.isEmpty();
                this.f49006i.add(intent);
                if (zIsEmpty) {
                    m42165l();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    void m42167c() {
        Logger loggerM41904e = Logger.m41904e();
        String str = f48999n;
        loggerM41904e.mo41907a(str, "Checking if commands are complete.");
        m42163b();
        synchronized (this.f49006i) {
            try {
                if (this.f49007j != null) {
                    Logger.m41904e().mo41907a(str, "Removing command " + this.f49007j);
                    if (!((Intent) this.f49006i.remove(0)).equals(this.f49007j)) {
                        throw new IllegalStateException("Dequeue-d command is not the first.");
                    }
                    this.f49007j = null;
                }
                SerialExecutor serialExecutorMo42543d = this.f49001c.mo42543d();
                if (!this.f49005h.m42150p() && this.f49006i.isEmpty() && !serialExecutorMo42543d.mo42494p()) {
                    Logger.m41904e().mo41907a(str, "No more commands & intents.");
                    CommandsCompletedListener commandsCompletedListener = this.f49008k;
                    if (commandsCompletedListener != null) {
                        commandsCompletedListener.mo42175b();
                    }
                } else if (!this.f49006i.isEmpty()) {
                    m42165l();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.work.impl.ExecutionListener
    /* JADX INFO: renamed from: d */
    public void mo41982d(WorkGenerationalId workGenerationalId, boolean z2) {
        this.f49001c.mo42542c().execute(new AddRunnable(this, CommandHandler.m42136c(this.f49000b, workGenerationalId, z2), 0));
    }

    /* JADX INFO: renamed from: e */
    Processor m42168e() {
        return this.f49003f;
    }

    /* JADX INFO: renamed from: f */
    TaskExecutor m42169f() {
        return this.f49001c;
    }

    /* JADX INFO: renamed from: g */
    WorkManagerImpl m42170g() {
        return this.f49004g;
    }

    /* JADX INFO: renamed from: h */
    WorkTimer m42171h() {
        return this.f49002d;
    }

    /* JADX INFO: renamed from: i */
    WorkLauncher m42172i() {
        return this.f49010m;
    }

    /* JADX INFO: renamed from: k */
    void m42173k() {
        Logger.m41904e().mo41907a(f48999n, "Destroying SystemAlarmDispatcher");
        this.f49003f.m42001p(this);
        this.f49008k = null;
    }

    /* JADX INFO: renamed from: m */
    void m42174m(CommandsCompletedListener commandsCompletedListener) {
        if (this.f49008k != null) {
            Logger.m41904e().mo41909c(f48999n, "A completion listener for SystemAlarmDispatcher already exists.");
        } else {
            this.f49008k = commandsCompletedListener;
        }
    }
}
