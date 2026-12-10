package androidx.work.impl;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Build;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.arch.core.util.Function;
import androidx.p504lifecycle.LiveData;
import androidx.work.Configuration;
import androidx.work.Logger;
import androidx.work.Operation;
import androidx.work.WorkInfo;
import androidx.work.WorkManager;
import androidx.work.impl.background.systemjob.SystemJobScheduler;
import androidx.work.impl.constraints.trackers.Trackers;
import androidx.work.impl.foreground.SystemForegroundDispatcher;
import androidx.work.impl.model.WorkGenerationalId;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.CancelWorkRunnable;
import androidx.work.impl.utils.ForceStopRunnable;
import androidx.work.impl.utils.LiveDataUtils;
import androidx.work.impl.utils.PreferenceUtils;
import androidx.work.impl.utils.StopWorkRunnable;
import androidx.work.impl.utils.futures.SettableFuture;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes12.dex */
@RestrictTo
public class WorkManagerImpl extends WorkManager {

    /* JADX INFO: renamed from: k */
    private static final String f48870k = Logger.m41906i("WorkManagerImpl");

    /* JADX INFO: renamed from: l */
    private static WorkManagerImpl f48871l = null;

    /* JADX INFO: renamed from: m */
    private static WorkManagerImpl f48872m = null;

    /* JADX INFO: renamed from: n */
    private static final Object f48873n = new Object();

    /* JADX INFO: renamed from: a */
    private Context f48874a;

    /* JADX INFO: renamed from: b */
    private Configuration f48875b;

    /* JADX INFO: renamed from: c */
    private WorkDatabase f48876c;

    /* JADX INFO: renamed from: d */
    private TaskExecutor f48877d;

    /* JADX INFO: renamed from: e */
    private List f48878e;

    /* JADX INFO: renamed from: f */
    private Processor f48879f;

    /* JADX INFO: renamed from: g */
    private PreferenceUtils f48880g;

    /* JADX INFO: renamed from: h */
    private boolean f48881h = false;

    /* JADX INFO: renamed from: i */
    private BroadcastReceiver.PendingResult f48882i;

    /* JADX INFO: renamed from: j */
    private final Trackers f48883j;

    /* JADX INFO: renamed from: androidx.work.impl.WorkManagerImpl$1 */
    class RunnableC36081 implements Runnable {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SettableFuture f48884b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ PreferenceUtils f48885c;

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f48884b.mo42528o(Long.valueOf(this.f48885c.m42483a()));
            } catch (Throwable th) {
                this.f48884b.mo42529p(th);
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @RequiresApi
    static class Api24Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static boolean m42087a(Context context) {
            return context.isDeviceProtectedStorage();
        }
    }

    public WorkManagerImpl(Context context, Configuration configuration, TaskExecutor taskExecutor, WorkDatabase workDatabase, List list, Processor processor, Trackers trackers) {
        Context applicationContext = context.getApplicationContext();
        if (Build.VERSION.SDK_INT >= 24 && Api24Impl.m42087a(applicationContext)) {
            throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
        }
        Logger.m41905h(new Logger.LogcatLogger(configuration.getMinimumLoggingLevel()));
        this.f48874a = applicationContext;
        this.f48877d = taskExecutor;
        this.f48876c = workDatabase;
        this.f48879f = processor;
        this.f48883j = trackers;
        this.f48875b = configuration;
        this.f48878e = list;
        this.f48880g = new PreferenceUtils(workDatabase);
        Schedulers.m42016g(list, this.f48879f, taskExecutor.mo42543d(), this.f48876c, configuration);
        this.f48877d.mo42541b(new ForceStopRunnable(applicationContext, this));
    }

    /* JADX INFO: renamed from: h */
    public static void m42071h(Context context, Configuration configuration) {
        synchronized (f48873n) {
            try {
                WorkManagerImpl workManagerImpl = f48871l;
                if (workManagerImpl != null && f48872m != null) {
                    throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
                if (workManagerImpl == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (f48872m == null) {
                        f48872m = WorkManagerImplExtKt.m42090c(applicationContext, configuration);
                    }
                    f48871l = f48872m;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public static WorkManagerImpl m42072k() {
        synchronized (f48873n) {
            try {
                WorkManagerImpl workManagerImpl = f48871l;
                if (workManagerImpl != null) {
                    return workManagerImpl;
                }
                return f48872m;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: l */
    public static WorkManagerImpl m42073l(Context context) {
        WorkManagerImpl workManagerImplM42072k;
        synchronized (f48873n) {
            try {
                workManagerImplM42072k = m42072k();
                if (workManagerImplM42072k == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (!(applicationContext instanceof Configuration.Provider)) {
                        throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
                    }
                    m42071h(applicationContext, ((Configuration.Provider) applicationContext).mo41848a());
                    workManagerImplM42072k = m42073l(applicationContext);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return workManagerImplM42072k;
    }

    @Override // androidx.work.WorkManager
    /* JADX INFO: renamed from: a */
    public Operation mo41940a(String str) {
        CancelWorkRunnable cancelWorkRunnableM42436d = CancelWorkRunnable.m42436d(str, this);
        this.f48877d.mo42541b(cancelWorkRunnableM42436d);
        return cancelWorkRunnableM42436d.m42439e();
    }

    @Override // androidx.work.WorkManager
    /* JADX INFO: renamed from: b */
    public Operation mo41941b(UUID uuid) {
        CancelWorkRunnable cancelWorkRunnableM42434b = CancelWorkRunnable.m42434b(uuid, this);
        this.f48877d.mo42541b(cancelWorkRunnableM42434b);
        return cancelWorkRunnableM42434b.m42439e();
    }

    @Override // androidx.work.WorkManager
    /* JADX INFO: renamed from: c */
    public PendingIntent mo41942c(UUID uuid) {
        return PendingIntent.getService(this.f48874a, 0, SystemForegroundDispatcher.m42265c(this.f48874a, uuid.toString()), Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728);
    }

    @Override // androidx.work.WorkManager
    /* JADX INFO: renamed from: e */
    public Operation mo41944e(List list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
        }
        return new WorkContinuationImpl(this, list).m42027a();
    }

    @Override // androidx.work.WorkManager
    /* JADX INFO: renamed from: g */
    public LiveData mo41945g(UUID uuid) {
        return LiveDataUtils.m42473a(this.f48876c.mo42043L().mo42384r(Collections.singletonList(uuid.toString())), new Function<List<WorkSpec.WorkInfoPojo>, WorkInfo>() { // from class: androidx.work.impl.WorkManagerImpl.2
            @Override // androidx.arch.core.util.Function
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public WorkInfo apply(List list) {
                if (list == null || list.size() <= 0) {
                    return null;
                }
                return ((WorkSpec.WorkInfoPojo) list.get(0)).m42358e();
            }
        }, this.f48877d);
    }

    /* JADX INFO: renamed from: i */
    public Context m42074i() {
        return this.f48874a;
    }

    /* JADX INFO: renamed from: j */
    public Configuration m42075j() {
        return this.f48875b;
    }

    /* JADX INFO: renamed from: m */
    public PreferenceUtils m42076m() {
        return this.f48880g;
    }

    /* JADX INFO: renamed from: n */
    public Processor m42077n() {
        return this.f48879f;
    }

    /* JADX INFO: renamed from: o */
    public List m42078o() {
        return this.f48878e;
    }

    /* JADX INFO: renamed from: p */
    public Trackers m42079p() {
        return this.f48883j;
    }

    /* JADX INFO: renamed from: q */
    public WorkDatabase m42080q() {
        return this.f48876c;
    }

    /* JADX INFO: renamed from: r */
    public TaskExecutor m42081r() {
        return this.f48877d;
    }

    /* JADX INFO: renamed from: s */
    public void m42082s() {
        synchronized (f48873n) {
            try {
                this.f48881h = true;
                BroadcastReceiver.PendingResult pendingResult = this.f48882i;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.f48882i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public void m42083t() {
        if (Build.VERSION.SDK_INT >= 23) {
            SystemJobScheduler.m42182d(m42074i());
        }
        m42080q().mo42043L().mo42392z();
        Schedulers.m42017h(m42075j(), m42080q(), m42078o());
    }

    /* JADX INFO: renamed from: u */
    public void m42084u(BroadcastReceiver.PendingResult pendingResult) {
        synchronized (f48873n) {
            try {
                BroadcastReceiver.PendingResult pendingResult2 = this.f48882i;
                if (pendingResult2 != null) {
                    pendingResult2.finish();
                }
                this.f48882i = pendingResult;
                if (this.f48881h) {
                    pendingResult.finish();
                    this.f48882i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public void m42085v(WorkGenerationalId workGenerationalId) {
        this.f48877d.mo42541b(new StopWorkRunnable(this.f48879f, new StartStopToken(workGenerationalId), true));
    }
}
