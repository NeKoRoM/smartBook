package androidx.work;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public abstract class WorkerFactory {

    /* JADX INFO: renamed from: a */
    private static final String f48793a = Logger.m41906i("WorkerFactory");

    /* JADX INFO: renamed from: c */
    public static WorkerFactory m41965c() {
        return new WorkerFactory() { // from class: androidx.work.WorkerFactory.1
            @Override // androidx.work.WorkerFactory
            /* JADX INFO: renamed from: a */
            public ListenableWorker mo31277a(Context context, String str, WorkerParameters workerParameters) {
                return null;
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public abstract ListenableWorker mo31277a(Context context, String str, WorkerParameters workerParameters);

    /* JADX INFO: renamed from: b */
    public final ListenableWorker m41966b(Context context, String str, WorkerParameters workerParameters) {
        Class clsAsSubclass;
        ListenableWorker listenableWorkerMo31277a = mo31277a(context, str, workerParameters);
        if (listenableWorkerMo31277a == null) {
            try {
                clsAsSubclass = Class.forName(str).asSubclass(ListenableWorker.class);
            } catch (Throwable th) {
                Logger.m41904e().mo41910d(f48793a, "Invalid class: " + str, th);
                clsAsSubclass = null;
            }
            if (clsAsSubclass != null) {
                try {
                    listenableWorkerMo31277a = (ListenableWorker) clsAsSubclass.getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(context, workerParameters);
                } catch (Throwable th2) {
                    Logger.m41904e().mo41910d(f48793a, "Could not instantiate " + str, th2);
                }
            }
        }
        if (listenableWorkerMo31277a == null || !listenableWorkerMo31277a.isUsed()) {
            return listenableWorkerMo31277a;
        }
        throw new IllegalStateException("WorkerFactory (" + getClass().getName() + ") returned an instance of a ListenableWorker (" + str + ") which has already been invoked. createWorker() must always return a new instance of a ListenableWorker.");
    }
}
