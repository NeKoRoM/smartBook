package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.net.Network;
import android.net.Uri;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.work.Logger;
import androidx.work.WorkerParameters;
import androidx.work.impl.ExecutionListener;
import androidx.work.impl.Processor;
import androidx.work.impl.StartStopToken;
import androidx.work.impl.StartStopTokens;
import androidx.work.impl.WorkLauncher;
import androidx.work.impl.WorkLauncherImpl;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.model.WorkGenerationalId;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
@RequiresApi
@RestrictTo
public class SystemJobService extends JobService implements ExecutionListener {

    /* JADX INFO: renamed from: g */
    private static final String f49033g = Logger.m41906i("SystemJobService");

    /* JADX INFO: renamed from: b */
    private WorkManagerImpl f49034b;

    /* JADX INFO: renamed from: c */
    private final Map f49035c = new HashMap();

    /* JADX INFO: renamed from: d */
    private final StartStopTokens f49036d = new StartStopTokens();

    /* JADX INFO: renamed from: f */
    private WorkLauncher f49037f;

    @RequiresApi
    static class Api24Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static String[] m42191a(JobParameters jobParameters) {
            return jobParameters.getTriggeredContentAuthorities();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static Uri[] m42192b(JobParameters jobParameters) {
            return jobParameters.getTriggeredContentUris();
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @RequiresApi
    static class Api28Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static Network m42193a(JobParameters jobParameters) {
            return jobParameters.getNetwork();
        }
    }

    @RequiresApi
    static class Api31Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static int m42194a(JobParameters jobParameters) {
            return SystemJobService.m42189a(jobParameters.getStopReason());
        }
    }

    /* JADX INFO: renamed from: a */
    static int m42189a(int i3) {
        switch (i3) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return i3;
            default:
                return -512;
        }
    }

    /* JADX INFO: renamed from: b */
    private static WorkGenerationalId m42190b(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new WorkGenerationalId(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // androidx.work.impl.ExecutionListener
    /* JADX INFO: renamed from: d */
    public void mo41982d(WorkGenerationalId workGenerationalId, boolean z2) {
        JobParameters jobParameters;
        Logger.m41904e().mo41907a(f49033g, workGenerationalId.getWorkSpecId() + " executed on JobScheduler");
        synchronized (this.f49035c) {
            jobParameters = (JobParameters) this.f49035c.remove(workGenerationalId);
        }
        this.f49036d.m42021b(workGenerationalId);
        if (jobParameters != null) {
            jobFinished(jobParameters, z2);
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        try {
            WorkManagerImpl workManagerImplM42073l = WorkManagerImpl.m42073l(getApplicationContext());
            this.f49034b = workManagerImplM42073l;
            Processor processorM42077n = workManagerImplM42073l.m42077n();
            this.f49037f = new WorkLauncherImpl(processorM42077n, this.f49034b.m42081r());
            processorM42077n.m41997e(this);
        } catch (IllegalStateException e3) {
            if (!Application.class.equals(getApplication().getClass())) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e3);
            }
            Logger.m41904e().mo41914k(f49033g, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.");
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        WorkManagerImpl workManagerImpl = this.f49034b;
        if (workManagerImpl != null) {
            workManagerImpl.m42077n().m42001p(this);
        }
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        WorkerParameters.RuntimeExtras runtimeExtras;
        if (this.f49034b == null) {
            Logger.m41904e().mo41907a(f49033g, "WorkManager is not initialized; requesting retry.");
            jobFinished(jobParameters, true);
            return false;
        }
        WorkGenerationalId workGenerationalIdM42190b = m42190b(jobParameters);
        if (workGenerationalIdM42190b == null) {
            Logger.m41904e().mo41909c(f49033g, "WorkSpec id not found!");
            return false;
        }
        synchronized (this.f49035c) {
            try {
                if (this.f49035c.containsKey(workGenerationalIdM42190b)) {
                    Logger.m41904e().mo41907a(f49033g, "Job is already being executed by SystemJobService: " + workGenerationalIdM42190b);
                    return false;
                }
                Logger.m41904e().mo41907a(f49033g, "onStartJob for " + workGenerationalIdM42190b);
                this.f49035c.put(workGenerationalIdM42190b, jobParameters);
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 24) {
                    runtimeExtras = new WorkerParameters.RuntimeExtras();
                    if (Api24Impl.m42192b(jobParameters) != null) {
                        runtimeExtras.f48806b = Arrays.asList(Api24Impl.m42192b(jobParameters));
                    }
                    if (Api24Impl.m42191a(jobParameters) != null) {
                        runtimeExtras.f48805a = Arrays.asList(Api24Impl.m42191a(jobParameters));
                    }
                    if (i3 >= 28) {
                        runtimeExtras.f48807c = Api28Impl.m42193a(jobParameters);
                    }
                } else {
                    runtimeExtras = null;
                }
                this.f49037f.mo42068c(this.f49036d.m42023d(workGenerationalIdM42190b), runtimeExtras);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        if (this.f49034b == null) {
            Logger.m41904e().mo41907a(f49033g, "WorkManager is not initialized; requesting retry.");
            return true;
        }
        WorkGenerationalId workGenerationalIdM42190b = m42190b(jobParameters);
        if (workGenerationalIdM42190b == null) {
            Logger.m41904e().mo41909c(f49033g, "WorkSpec id not found!");
            return false;
        }
        Logger.m41904e().mo41907a(f49033g, "onStopJob for " + workGenerationalIdM42190b);
        synchronized (this.f49035c) {
            this.f49035c.remove(workGenerationalIdM42190b);
        }
        StartStopToken startStopTokenM42021b = this.f49036d.m42021b(workGenerationalIdM42190b);
        if (startStopTokenM42021b != null) {
            this.f49037f.mo42066a(startStopTokenM42021b, Build.VERSION.SDK_INT >= 31 ? Api31Impl.m42194a(jobParameters) : -512);
        }
        return !this.f49034b.m42077n().m41999j(workGenerationalIdM42190b.getWorkSpecId());
    }
}
