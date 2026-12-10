package androidx.work.impl.utils;

import androidx.annotation.RestrictTo;
import androidx.work.Operation;
import androidx.work.impl.OperationImpl;
import androidx.work.impl.WorkManagerImpl;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class PruneWorkRunnable implements Runnable {

    /* JADX INFO: renamed from: b */
    private final WorkManagerImpl f49339b;

    /* JADX INFO: renamed from: c */
    private final OperationImpl f49340c;

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f49339b.m42080q().mo42043L().mo42369c();
            this.f49340c.m41983b(Operation.f48739a);
        } catch (Throwable th) {
            this.f49340c.m41983b(new Operation.State.FAILURE(th));
        }
    }
}
