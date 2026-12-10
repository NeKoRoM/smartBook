package com.yandex.metrica.impl.p356ob;

import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.qm */
/* JADX INFO: loaded from: classes4.dex */
public class C20950qm<T> {

    /* JADX INFO: renamed from: a */
    @Nullable
    private T f148516a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final InterfaceExecutorC21005sn f148517b;

    /* JADX INFO: renamed from: c */
    private final List<InterfaceC20444Y1<T>> f148518c = new ArrayList();

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.qm$a */
    /* JADX INFO: loaded from: classes10.dex */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC20444Y1 f148519a;

        a(InterfaceC20444Y1 interfaceC20444Y1) {
            this.f148519a = interfaceC20444Y1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            synchronized (C20950qm.this) {
                try {
                    Object obj = C20950qm.this.f148516a;
                    if (obj == null) {
                        C20950qm.this.f148518c.add(this.f148519a);
                    } else {
                        this.f148519a.mo130120b(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @AnyThread
    public C20950qm(@NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn) {
        this.f148517b = interfaceExecutorC21005sn;
    }

    @AnyThread
    /* JADX INFO: renamed from: a */
    public void m132828a(@NonNull InterfaceC20444Y1<T> interfaceC20444Y1) {
        ((C20978rn) this.f148517b).execute(new a(interfaceC20444Y1));
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public synchronized void m132829a(@NonNull T t2) {
        try {
            this.f148516a = t2;
            Iterator<InterfaceC20444Y1<T>> it = this.f148518c.iterator();
            while (it.hasNext()) {
                it.next().mo130120b(t2);
            }
            this.f148518c.clear();
        } catch (Throwable th) {
            throw th;
        }
    }
}
