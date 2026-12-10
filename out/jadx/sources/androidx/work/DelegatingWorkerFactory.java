package androidx.work;

import android.content.Context;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class DelegatingWorkerFactory extends WorkerFactory {

    /* JADX INFO: renamed from: c */
    private static final String f48700c = Logger.m41906i("DelegatingWkrFctry");

    /* JADX INFO: renamed from: b */
    private final List f48701b;

    @Override // androidx.work.WorkerFactory
    /* JADX INFO: renamed from: a */
    public final ListenableWorker mo31277a(Context context, String str, WorkerParameters workerParameters) {
        Iterator it = this.f48701b.iterator();
        while (it.hasNext()) {
            try {
                ListenableWorker listenableWorkerMo31277a = ((WorkerFactory) it.next()).mo31277a(context, str, workerParameters);
                if (listenableWorkerMo31277a != null) {
                    return listenableWorkerMo31277a;
                }
            } catch (Throwable th) {
                Logger.m41904e().mo41910d(f48700c, "Unable to instantiate a ListenableWorker (" + str + ")", th);
                throw th;
            }
        }
        return null;
    }
}
