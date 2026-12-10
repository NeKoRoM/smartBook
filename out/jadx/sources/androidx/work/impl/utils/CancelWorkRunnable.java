package androidx.work.impl.utils;

import androidx.annotation.RestrictTo;
import androidx.work.Operation;
import androidx.work.WorkInfo;
import androidx.work.impl.OperationImpl;
import androidx.work.impl.Scheduler;
import androidx.work.impl.Schedulers;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.model.DependencyDao;
import androidx.work.impl.model.WorkSpecDao;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.UUID;

/* JADX INFO: loaded from: classes12.dex */
@RestrictTo
public abstract class CancelWorkRunnable implements Runnable {

    /* JADX INFO: renamed from: b */
    private final OperationImpl f49309b = new OperationImpl();

    /* JADX INFO: renamed from: androidx.work.impl.utils.CancelWorkRunnable$4 */
    /* JADX INFO: loaded from: classes10.dex */
    class C36954 extends CancelWorkRunnable {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ WorkManagerImpl f49317c;

        @Override // androidx.work.impl.utils.CancelWorkRunnable
        /* JADX INFO: renamed from: h */
        void mo42441h() {
            WorkDatabase workDatabaseM42080q = this.f49317c.m42080q();
            workDatabaseM42080q.m40520e();
            try {
                Iterator it = workDatabaseM42080q.mo42043L().mo42380n().iterator();
                while (it.hasNext()) {
                    m42438a(this.f49317c, (String) it.next());
                }
                new PreferenceUtils(this.f49317c.m42080q()).m42486e(this.f49317c.m42075j().getClock().currentTimeMillis());
                workDatabaseM42080q.m40517D();
            } finally {
                workDatabaseM42080q.m40524i();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static CancelWorkRunnable m42434b(final UUID uuid, final WorkManagerImpl workManagerImpl) {
        return new CancelWorkRunnable() { // from class: androidx.work.impl.utils.CancelWorkRunnable.1
            @Override // androidx.work.impl.utils.CancelWorkRunnable
            /* JADX INFO: renamed from: h */
            void mo42441h() {
                WorkDatabase workDatabaseM42080q = workManagerImpl.m42080q();
                workDatabaseM42080q.m40520e();
                try {
                    m42438a(workManagerImpl, uuid.toString());
                    workDatabaseM42080q.m40517D();
                    workDatabaseM42080q.m40524i();
                    m42440g(workManagerImpl);
                } catch (Throwable th) {
                    workDatabaseM42080q.m40524i();
                    throw th;
                }
            }
        };
    }

    /* JADX INFO: renamed from: c */
    public static CancelWorkRunnable m42435c(final String str, final WorkManagerImpl workManagerImpl, final boolean z2) {
        return new CancelWorkRunnable() { // from class: androidx.work.impl.utils.CancelWorkRunnable.3
            @Override // androidx.work.impl.utils.CancelWorkRunnable
            /* JADX INFO: renamed from: h */
            void mo42441h() {
                WorkDatabase workDatabaseM42080q = workManagerImpl.m42080q();
                workDatabaseM42080q.m40520e();
                try {
                    Iterator it = workDatabaseM42080q.mo42043L().mo42371e(str).iterator();
                    while (it.hasNext()) {
                        m42438a(workManagerImpl, (String) it.next());
                    }
                    workDatabaseM42080q.m40517D();
                    workDatabaseM42080q.m40524i();
                    if (z2) {
                        m42440g(workManagerImpl);
                    }
                } catch (Throwable th) {
                    workDatabaseM42080q.m40524i();
                    throw th;
                }
            }
        };
    }

    /* JADX INFO: renamed from: d */
    public static CancelWorkRunnable m42436d(final String str, final WorkManagerImpl workManagerImpl) {
        return new CancelWorkRunnable() { // from class: androidx.work.impl.utils.CancelWorkRunnable.2
            @Override // androidx.work.impl.utils.CancelWorkRunnable
            /* JADX INFO: renamed from: h */
            void mo42441h() {
                WorkDatabase workDatabaseM42080q = workManagerImpl.m42080q();
                workDatabaseM42080q.m40520e();
                try {
                    Iterator it = workDatabaseM42080q.mo42043L().mo42374h(str).iterator();
                    while (it.hasNext()) {
                        m42438a(workManagerImpl, (String) it.next());
                    }
                    workDatabaseM42080q.m40517D();
                    workDatabaseM42080q.m40524i();
                    m42440g(workManagerImpl);
                } catch (Throwable th) {
                    workDatabaseM42080q.m40524i();
                    throw th;
                }
            }
        };
    }

    /* JADX INFO: renamed from: f */
    private void m42437f(WorkDatabase workDatabase, String str) {
        WorkSpecDao workSpecDaoMo42043L = workDatabase.mo42043L();
        DependencyDao dependencyDaoMo42037F = workDatabase.mo42037F();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            WorkInfo.State stateMo42372f = workSpecDaoMo42043L.mo42372f(str2);
            if (stateMo42372f != WorkInfo.State.SUCCEEDED && stateMo42372f != WorkInfo.State.FAILED) {
                workSpecDaoMo42043L.mo42373g(str2);
            }
            linkedList.addAll(dependencyDaoMo42037F.mo42290b(str2));
        }
    }

    /* JADX INFO: renamed from: a */
    void m42438a(WorkManagerImpl workManagerImpl, String str) {
        m42437f(workManagerImpl.m42080q(), str);
        workManagerImpl.m42077n().m42004t(str, 1);
        Iterator it = workManagerImpl.m42078o().iterator();
        while (it.hasNext()) {
            ((Scheduler) it.next()).mo42008b(str);
        }
    }

    /* JADX INFO: renamed from: e */
    public Operation m42439e() {
        return this.f49309b;
    }

    /* JADX INFO: renamed from: g */
    void m42440g(WorkManagerImpl workManagerImpl) {
        Schedulers.m42017h(workManagerImpl.m42075j(), workManagerImpl.m42080q(), workManagerImpl.m42078o());
    }

    /* JADX INFO: renamed from: h */
    abstract void mo42441h();

    @Override // java.lang.Runnable
    public void run() {
        try {
            mo42441h();
            this.f49309b.m41983b(Operation.f48739a);
        } catch (Throwable th) {
            this.f49309b.m41983b(new Operation.State.FAILURE(th));
        }
    }
}
