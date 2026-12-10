package androidx.work.impl.background.systemjob;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.util.Consumer;
import androidx.work.Configuration;
import androidx.work.Logger;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo;
import androidx.work.impl.Scheduler;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.SystemIdInfo;
import androidx.work.impl.model.SystemIdInfoKt;
import androidx.work.impl.model.WorkGenerationalId;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.model.WorkSpecDao;
import androidx.work.impl.model.WorkSpecKt;
import androidx.work.impl.utils.IdGenerator;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
@RestrictTo
public class SystemJobScheduler implements Scheduler {

    /* JADX INFO: renamed from: h */
    private static final String f49027h = Logger.m41906i("SystemJobScheduler");

    /* JADX INFO: renamed from: b */
    private final Context f49028b;

    /* JADX INFO: renamed from: c */
    private final JobScheduler f49029c;

    /* JADX INFO: renamed from: d */
    private final SystemJobInfoConverter f49030d;

    /* JADX INFO: renamed from: f */
    private final WorkDatabase f49031f;

    /* JADX INFO: renamed from: g */
    private final Configuration f49032g;

    public SystemJobScheduler(Context context, WorkDatabase workDatabase, Configuration configuration) {
        this(context, workDatabase, configuration, (JobScheduler) context.getSystemService("jobscheduler"), new SystemJobInfoConverter(context, configuration.getClock()));
    }

    public SystemJobScheduler(Context context, WorkDatabase workDatabase, Configuration configuration, JobScheduler jobScheduler, SystemJobInfoConverter systemJobInfoConverter) {
        this.f49028b = context;
        this.f49029c = jobScheduler;
        this.f49030d = systemJobInfoConverter;
        this.f49031f = workDatabase;
        this.f49032g = configuration;
    }

    /* JADX INFO: renamed from: d */
    public static void m42182d(Context context) {
        List listM42185g;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (jobScheduler == null || (listM42185g = m42185g(context, jobScheduler)) == null || listM42185g.isEmpty()) {
            return;
        }
        Iterator it = listM42185g.iterator();
        while (it.hasNext()) {
            m42183e(jobScheduler, ((JobInfo) it.next()).getId());
        }
    }

    /* JADX INFO: renamed from: e */
    private static void m42183e(JobScheduler jobScheduler, int i3) {
        try {
            jobScheduler.cancel(i3);
        } catch (Throwable th) {
            Logger.m41904e().mo41910d(f49027h, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i3)), th);
        }
    }

    /* JADX INFO: renamed from: f */
    private static List m42184f(Context context, JobScheduler jobScheduler, String str) {
        List<JobInfo> listM42185g = m42185g(context, jobScheduler);
        if (listM42185g == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(2);
        for (JobInfo jobInfo : listM42185g) {
            WorkGenerationalId workGenerationalIdM42186h = m42186h(jobInfo);
            if (workGenerationalIdM42186h != null && str.equals(workGenerationalIdM42186h.getWorkSpecId())) {
                arrayList.add(Integer.valueOf(jobInfo.getId()));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    private static List m42185g(Context context, JobScheduler jobScheduler) {
        List<JobInfo> allPendingJobs;
        try {
            allPendingJobs = jobScheduler.getAllPendingJobs();
        } catch (Throwable th) {
            Logger.m41904e().mo41910d(f49027h, "getAllPendingJobs() is not reliable on this device.", th);
            allPendingJobs = null;
        }
        if (allPendingJobs == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(allPendingJobs.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : allPendingJobs) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    private static WorkGenerationalId m42186h(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (!extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new WorkGenerationalId(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    public static boolean m42187i(Context context, WorkDatabase workDatabase) {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        List<JobInfo> listM42185g = m42185g(context, jobScheduler);
        List listMo42317e = workDatabase.mo42040I().mo42317e();
        boolean z2 = false;
        HashSet hashSet = new HashSet(listM42185g != null ? listM42185g.size() : 0);
        if (listM42185g != null && !listM42185g.isEmpty()) {
            for (JobInfo jobInfo : listM42185g) {
                WorkGenerationalId workGenerationalIdM42186h = m42186h(jobInfo);
                if (workGenerationalIdM42186h != null) {
                    hashSet.add(workGenerationalIdM42186h.getWorkSpecId());
                } else {
                    m42183e(jobScheduler, jobInfo.getId());
                }
            }
        }
        Iterator it = listMo42317e.iterator();
        while (it.hasNext()) {
            if (!hashSet.contains((String) it.next())) {
                Logger.m41904e().mo41907a(f49027h, "Reconciling jobs");
                z2 = true;
                break;
            }
        }
        if (z2) {
            workDatabase.m40520e();
            try {
                WorkSpecDao workSpecDaoMo42043L = workDatabase.mo42043L();
                Iterator it2 = listMo42317e.iterator();
                while (it2.hasNext()) {
                    workSpecDaoMo42043L.mo42359A((String) it2.next(), -1L);
                }
                workDatabase.m40517D();
            } finally {
                workDatabase.m40524i();
            }
        }
        return z2;
    }

    @Override // androidx.work.impl.Scheduler
    /* JADX INFO: renamed from: a */
    public boolean mo42007a() {
        return true;
    }

    @Override // androidx.work.impl.Scheduler
    /* JADX INFO: renamed from: b */
    public void mo42008b(String str) {
        List listM42184f = m42184f(this.f49028b, this.f49029c, str);
        if (listM42184f == null || listM42184f.isEmpty()) {
            return;
        }
        Iterator it = listM42184f.iterator();
        while (it.hasNext()) {
            m42183e(this.f49029c, ((Integer) it.next()).intValue());
        }
        this.f49031f.mo42040I().mo42319g(str);
    }

    @Override // androidx.work.impl.Scheduler
    /* JADX INFO: renamed from: c */
    public void mo42009c(WorkSpec... workSpecArr) {
        List listM42184f;
        IdGenerator idGenerator = new IdGenerator(this.f49031f);
        for (WorkSpec workSpec : workSpecArr) {
            this.f49031f.m40520e();
            try {
                WorkSpec workSpecMo42391y = this.f49031f.mo42043L().mo42391y(workSpec.id);
                if (workSpecMo42391y == null) {
                    Logger.m41904e().mo41914k(f49027h, "Skipping scheduling " + workSpec.id + " because it's no longer in the DB");
                    this.f49031f.m40517D();
                } else if (workSpecMo42391y.state != WorkInfo.State.ENQUEUED) {
                    Logger.m41904e().mo41914k(f49027h, "Skipping scheduling " + workSpec.id + " because it is no longer enqueued");
                    this.f49031f.m40517D();
                } else {
                    WorkGenerationalId workGenerationalIdM42408a = WorkSpecKt.m42408a(workSpec);
                    SystemIdInfo systemIdInfoMo42316d = this.f49031f.mo42040I().mo42316d(workGenerationalIdM42408a);
                    int iM42467e = systemIdInfoMo42316d != null ? systemIdInfoMo42316d.systemId : idGenerator.m42467e(this.f49032g.getMinJobSchedulerId(), this.f49032g.getMaxJobSchedulerId());
                    if (systemIdInfoMo42316d == null) {
                        this.f49031f.mo42040I().mo42315c(SystemIdInfoKt.m42324a(workGenerationalIdM42408a, iM42467e));
                    }
                    m42188j(workSpec, iM42467e);
                    if (Build.VERSION.SDK_INT == 23 && (listM42184f = m42184f(this.f49028b, this.f49029c, workSpec.id)) != null) {
                        int iIndexOf = listM42184f.indexOf(Integer.valueOf(iM42467e));
                        if (iIndexOf >= 0) {
                            listM42184f.remove(iIndexOf);
                        }
                        m42188j(workSpec, !listM42184f.isEmpty() ? ((Integer) listM42184f.get(0)).intValue() : idGenerator.m42467e(this.f49032g.getMinJobSchedulerId(), this.f49032g.getMaxJobSchedulerId()));
                    }
                    this.f49031f.m40517D();
                }
                this.f49031f.m40524i();
            } catch (Throwable th) {
                this.f49031f.m40524i();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public void m42188j(WorkSpec workSpec, int i3) {
        JobInfo jobInfoM42181a = this.f49030d.m42181a(workSpec, i3);
        Logger loggerM41904e = Logger.m41904e();
        String str = f49027h;
        loggerM41904e.mo41907a(str, "Scheduling work ID " + workSpec.id + "Job ID " + i3);
        try {
            if (this.f49029c.schedule(jobInfoM42181a) == 0) {
                Logger.m41904e().mo41914k(str, "Unable to schedule work ID " + workSpec.id);
                if (workSpec.expedited && workSpec.outOfQuotaPolicy == OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST) {
                    workSpec.expedited = false;
                    Logger.m41904e().mo41907a(str, String.format("Scheduling a non-expedited job (work ID %s)", workSpec.id));
                    m42188j(workSpec, i3);
                }
            }
        } catch (IllegalStateException e3) {
            List listM42185g = m42185g(this.f49028b, this.f49029c);
            String str2 = String.format(Locale.getDefault(), "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", Integer.valueOf(listM42185g != null ? listM42185g.size() : 0), Integer.valueOf(this.f49031f.mo42043L().mo42389w().size()), Integer.valueOf(this.f49032g.getMaxSchedulerLimit()));
            Logger.m41904e().mo41909c(f49027h, str2);
            IllegalStateException illegalStateException = new IllegalStateException(str2, e3);
            Consumer schedulingExceptionHandler = this.f49032g.getSchedulingExceptionHandler();
            if (schedulingExceptionHandler == null) {
                throw illegalStateException;
            }
            schedulingExceptionHandler.accept(illegalStateException);
        } catch (Throwable th) {
            Logger.m41904e().mo41910d(f49027h, "Unable to schedule " + workSpec, th);
        }
    }
}
