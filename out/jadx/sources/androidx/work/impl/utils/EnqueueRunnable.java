package androidx.work.impl.utils;

import android.text.TextUtils;
import androidx.annotation.RestrictTo;
import androidx.work.ExistingWorkPolicy;
import androidx.work.Logger;
import androidx.work.Operation;
import androidx.work.WorkInfo;
import androidx.work.WorkRequest;
import androidx.work.impl.OperationImpl;
import androidx.work.impl.Schedulers;
import androidx.work.impl.WorkContinuationImpl;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import androidx.work.impl.model.Dependency;
import androidx.work.impl.model.DependencyDao;
import androidx.work.impl.model.WorkName;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.model.WorkSpecDao;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
@RestrictTo
public class EnqueueRunnable implements Runnable {

    /* JADX INFO: renamed from: d */
    private static final String f49318d = Logger.m41906i("EnqueueRunnable");

    /* JADX INFO: renamed from: b */
    private final WorkContinuationImpl f49319b;

    /* JADX INFO: renamed from: c */
    private final OperationImpl f49320c;

    public EnqueueRunnable(WorkContinuationImpl workContinuationImpl) {
        this(workContinuationImpl, new OperationImpl());
    }

    public EnqueueRunnable(WorkContinuationImpl workContinuationImpl, OperationImpl operationImpl) {
        this.f49319b = workContinuationImpl;
        this.f49320c = operationImpl;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m42443b(WorkContinuationImpl workContinuationImpl) {
        boolean zM42444c = m42444c(workContinuationImpl.m42033g(), workContinuationImpl.m42032f(), (String[]) WorkContinuationImpl.m42026l(workContinuationImpl).toArray(new String[0]), workContinuationImpl.m42030d(), workContinuationImpl.m42028b());
        workContinuationImpl.m42036k();
        return zM42444c;
    }

    /* JADX WARN: Code duplicated, block: B:84:0x0156  */
    /* JADX INFO: renamed from: c */
    private static boolean m42444c(WorkManagerImpl workManagerImpl, List list, String[] strArr, String str, ExistingWorkPolicy existingWorkPolicy) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        String[] strArr2 = strArr;
        long jCurrentTimeMillis = workManagerImpl.m42075j().getClock().currentTimeMillis();
        WorkDatabase workDatabaseM42080q = workManagerImpl.m42080q();
        boolean z6 = strArr2 != null && strArr2.length > 0;
        if (z6) {
            z2 = true;
            z3 = false;
            z4 = false;
            for (String str2 : strArr2) {
                WorkSpec workSpecMo42391y = workDatabaseM42080q.mo42043L().mo42391y(str2);
                if (workSpecMo42391y == null) {
                    Logger.m41904e().mo41909c(f49318d, "Prerequisite " + str2 + " doesn't exist; not enqueuing");
                    return false;
                }
                WorkInfo.State state = workSpecMo42391y.state;
                z2 &= state == WorkInfo.State.SUCCEEDED;
                if (state == WorkInfo.State.FAILED) {
                    z4 = true;
                } else if (state == WorkInfo.State.CANCELLED) {
                    z3 = true;
                }
            }
        } else {
            z2 = true;
            z3 = false;
            z4 = false;
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        if (zIsEmpty || z6) {
            z5 = false;
        } else {
            List<WorkSpec.IdAndState> listMo42360B = workDatabaseM42080q.mo42043L().mo42360B(str);
            if (!listMo42360B.isEmpty()) {
                if (existingWorkPolicy == ExistingWorkPolicy.APPEND || existingWorkPolicy == ExistingWorkPolicy.APPEND_OR_REPLACE) {
                    DependencyDao dependencyDaoMo42037F = workDatabaseM42080q.mo42037F();
                    List arrayList = new ArrayList();
                    for (WorkSpec.IdAndState idAndState : listMo42360B) {
                        if (!dependencyDaoMo42037F.mo42292d(idAndState.id)) {
                            WorkInfo.State state2 = idAndState.state;
                            boolean z7 = (state2 == WorkInfo.State.SUCCEEDED) & z2;
                            if (state2 == WorkInfo.State.FAILED) {
                                z4 = true;
                            } else if (state2 == WorkInfo.State.CANCELLED) {
                                z3 = true;
                            }
                            arrayList.add(idAndState.id);
                            z2 = z7;
                        }
                        dependencyDaoMo42037F = dependencyDaoMo42037F;
                    }
                    if (existingWorkPolicy == ExistingWorkPolicy.APPEND_OR_REPLACE && (z3 || z4)) {
                        WorkSpecDao workSpecDaoMo42043L = workDatabaseM42080q.mo42043L();
                        Iterator it = workSpecDaoMo42043L.mo42360B(str).iterator();
                        while (it.hasNext()) {
                            workSpecDaoMo42043L.mo42368b(((WorkSpec.IdAndState) it.next()).id);
                        }
                        arrayList = Collections.emptyList();
                        z3 = false;
                        z4 = false;
                    }
                    strArr2 = (String[]) arrayList.toArray(strArr2);
                    z6 = strArr2.length > 0;
                } else {
                    if (existingWorkPolicy == ExistingWorkPolicy.KEEP) {
                        Iterator it2 = listMo42360B.iterator();
                        while (it2.hasNext()) {
                            WorkInfo.State state3 = ((WorkSpec.IdAndState) it2.next()).state;
                            if (state3 == WorkInfo.State.ENQUEUED || state3 == WorkInfo.State.RUNNING) {
                                return false;
                            }
                        }
                    }
                    CancelWorkRunnable.m42435c(str, workManagerImpl, false).run();
                    WorkSpecDao workSpecDaoMo42043L2 = workDatabaseM42080q.mo42043L();
                    Iterator it3 = listMo42360B.iterator();
                    while (it3.hasNext()) {
                        workSpecDaoMo42043L2.mo42368b(((WorkSpec.IdAndState) it3.next()).id);
                    }
                    z5 = true;
                }
            }
            z5 = false;
        }
        Iterator it4 = list.iterator();
        while (it4.hasNext()) {
            WorkRequest workRequest = (WorkRequest) it4.next();
            WorkSpec workSpec = workRequest.getWorkSpec();
            if (!z6 || z2) {
                workSpec.lastEnqueueTime = jCurrentTimeMillis;
            } else if (z4) {
                workSpec.state = WorkInfo.State.FAILED;
            } else if (z3) {
                workSpec.state = WorkInfo.State.CANCELLED;
            } else {
                workSpec.state = WorkInfo.State.BLOCKED;
            }
            Iterator it5 = it4;
            if (workSpec.state == WorkInfo.State.ENQUEUED) {
                z5 = true;
            }
            workDatabaseM42080q.mo42043L().mo42370d(EnqueueUtilsKt.m42452d(workManagerImpl.m42078o(), workSpec));
            if (z6) {
                int length = strArr2.length;
                int i3 = 0;
                while (i3 < length) {
                    workDatabaseM42080q.mo42037F().mo42289a(new Dependency(workRequest.m41953b(), strArr2[i3]));
                    i3++;
                    length = length;
                    strArr2 = strArr2;
                }
            }
            String[] strArr3 = strArr2;
            workDatabaseM42080q.mo42044M().mo42411a(workRequest.m41953b(), workRequest.getTags());
            if (!zIsEmpty) {
                workDatabaseM42080q.mo42041J().mo42329a(new WorkName(str, workRequest.m41953b()));
            }
            it4 = it5;
            strArr2 = strArr3;
        }
        return z5;
    }

    /* JADX INFO: renamed from: e */
    private static boolean m42445e(WorkContinuationImpl workContinuationImpl) {
        List<WorkContinuationImpl> listM42031e = workContinuationImpl.m42031e();
        boolean zM42445e = false;
        if (listM42031e != null) {
            for (WorkContinuationImpl workContinuationImpl2 : listM42031e) {
                if (workContinuationImpl2.m42035j()) {
                    Logger.m41904e().mo41914k(f49318d, "Already enqueued work ids (" + TextUtils.join(", ", workContinuationImpl2.m42029c()) + ")");
                } else {
                    zM42445e |= m42445e(workContinuationImpl2);
                }
            }
        }
        return m42443b(workContinuationImpl) | zM42445e;
    }

    /* JADX INFO: renamed from: a */
    public boolean m42446a() {
        WorkManagerImpl workManagerImplM42033g = this.f49319b.m42033g();
        WorkDatabase workDatabaseM42080q = workManagerImplM42033g.m42080q();
        workDatabaseM42080q.m40520e();
        try {
            EnqueueUtilsKt.m42449a(workDatabaseM42080q, workManagerImplM42033g.m42075j(), this.f49319b);
            boolean zM42445e = m42445e(this.f49319b);
            workDatabaseM42080q.m40517D();
            return zM42445e;
        } finally {
            workDatabaseM42080q.m40524i();
        }
    }

    /* JADX INFO: renamed from: d */
    public Operation m42447d() {
        return this.f49320c;
    }

    /* JADX INFO: renamed from: f */
    public void m42448f() {
        WorkManagerImpl workManagerImplM42033g = this.f49319b.m42033g();
        Schedulers.m42017h(workManagerImplM42033g.m42075j(), workManagerImplM42033g.m42080q(), workManagerImplM42033g.m42078o());
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.f49319b.m42034h()) {
                throw new IllegalStateException("WorkContinuation has cycles (" + this.f49319b + ")");
            }
            if (m42446a()) {
                PackageManagerHelper.m42481c(this.f49319b.m42033g().m42074i(), RescheduleReceiver.class, true);
                m42448f();
            }
            this.f49320c.m41983b(Operation.f48739a);
        } catch (Throwable th) {
            this.f49320c.m41983b(new Operation.State.FAILURE(th));
        }
    }
}
