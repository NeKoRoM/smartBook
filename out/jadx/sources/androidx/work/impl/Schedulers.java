package androidx.work.impl;

import android.content.Context;
import android.os.Build;
import androidx.annotation.RestrictTo;
import androidx.work.Clock;
import androidx.work.Configuration;
import androidx.work.Logger;
import androidx.work.impl.background.systemalarm.SystemAlarmScheduler;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import androidx.work.impl.background.systemjob.SystemJobScheduler;
import androidx.work.impl.background.systemjob.SystemJobService;
import androidx.work.impl.model.WorkGenerationalId;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.model.WorkSpecDao;
import androidx.work.impl.utils.PackageManagerHelper;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes10.dex */
@RestrictTo
public class Schedulers {

    /* JADX INFO: renamed from: a */
    private static final String f48837a = Logger.m41906i("Schedulers");

    /* JADX INFO: renamed from: c */
    static Scheduler m42012c(Context context, WorkDatabase workDatabase, Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 23) {
            SystemJobScheduler systemJobScheduler = new SystemJobScheduler(context, workDatabase, configuration);
            PackageManagerHelper.m42481c(context, SystemJobService.class, true);
            Logger.m41904e().mo41907a(f48837a, "Created SystemJobScheduler and enabled SystemJobService");
            return systemJobScheduler;
        }
        Scheduler schedulerM42018i = m42018i(context, configuration.getClock());
        if (schedulerM42018i != null) {
            return schedulerM42018i;
        }
        SystemAlarmScheduler systemAlarmScheduler = new SystemAlarmScheduler(context);
        PackageManagerHelper.m42481c(context, SystemAlarmService.class, true);
        Logger.m41904e().mo41907a(f48837a, "Created SystemAlarmScheduler");
        return systemAlarmScheduler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m42013d(List list, WorkGenerationalId workGenerationalId, Configuration configuration, WorkDatabase workDatabase) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((Scheduler) it.next()).mo42008b(workGenerationalId.getWorkSpecId());
        }
        m42017h(configuration, workDatabase, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m42014e(Executor executor, final List list, final Configuration configuration, final WorkDatabase workDatabase, final WorkGenerationalId workGenerationalId, boolean z2) {
        executor.execute(new Runnable() { // from class: androidx.work.impl.e
            @Override // java.lang.Runnable
            public final void run() {
                Schedulers.m42013d(list, workGenerationalId, configuration, workDatabase);
            }
        });
    }

    /* JADX INFO: renamed from: f */
    private static void m42015f(WorkSpecDao workSpecDao, Clock clock, List list) {
        if (list.size() > 0) {
            long jCurrentTimeMillis = clock.currentTimeMillis();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                workSpecDao.mo42359A(((WorkSpec) it.next()).id, jCurrentTimeMillis);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m42016g(final List list, Processor processor, final Executor executor, final WorkDatabase workDatabase, final Configuration configuration) {
        processor.m41997e(new ExecutionListener() { // from class: androidx.work.impl.d
            @Override // androidx.work.impl.ExecutionListener
            /* JADX INFO: renamed from: d */
            public final void mo41982d(WorkGenerationalId workGenerationalId, boolean z2) {
                Schedulers.m42014e(executor, list, configuration, workDatabase, workGenerationalId, z2);
            }
        });
    }

    /* JADX INFO: renamed from: h */
    public static void m42017h(Configuration configuration, WorkDatabase workDatabase, List list) {
        List listMo42382p;
        if (list == null || list.size() == 0) {
            return;
        }
        WorkSpecDao workSpecDaoMo42043L = workDatabase.mo42043L();
        workDatabase.m40520e();
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                listMo42382p = workSpecDaoMo42043L.mo42382p();
                m42015f(workSpecDaoMo42043L, configuration.getClock(), listMo42382p);
            } else {
                listMo42382p = null;
            }
            List listMo42361C = workSpecDaoMo42043L.mo42361C(configuration.getMaxSchedulerLimit());
            m42015f(workSpecDaoMo42043L, configuration.getClock(), listMo42361C);
            if (listMo42382p != null) {
                listMo42361C.addAll(listMo42382p);
            }
            List listMo42377k = workSpecDaoMo42043L.mo42377k(200);
            workDatabase.m40517D();
            workDatabase.m40524i();
            if (listMo42361C.size() > 0) {
                WorkSpec[] workSpecArr = (WorkSpec[]) listMo42361C.toArray(new WorkSpec[listMo42361C.size()]);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Scheduler scheduler = (Scheduler) it.next();
                    if (scheduler.mo42007a()) {
                        scheduler.mo42009c(workSpecArr);
                    }
                }
            }
            if (listMo42377k.size() > 0) {
                WorkSpec[] workSpecArr2 = (WorkSpec[]) listMo42377k.toArray(new WorkSpec[listMo42377k.size()]);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    Scheduler scheduler2 = (Scheduler) it2.next();
                    if (!scheduler2.mo42007a()) {
                        scheduler2.mo42009c(workSpecArr2);
                    }
                }
            }
        } catch (Throwable th) {
            workDatabase.m40524i();
            throw th;
        }
    }

    /* JADX INFO: renamed from: i */
    private static Scheduler m42018i(Context context, Clock clock) {
        try {
            Scheduler scheduler = (Scheduler) Class.forName("androidx.work.impl.background.gcm.GcmScheduler").getConstructor(Context.class, Clock.class).newInstance(context, clock);
            Logger.m41904e().mo41907a(f48837a, "Created androidx.work.impl.background.gcm.GcmScheduler");
            return scheduler;
        } catch (Throwable th) {
            Logger.m41904e().mo41908b(f48837a, "Unable to create GCM Scheduler", th);
            return null;
        }
    }
}
