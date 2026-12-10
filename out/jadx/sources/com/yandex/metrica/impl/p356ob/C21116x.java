package com.yandex.metrica.impl.p356ob;

import android.app.Activity;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.x */
/* JADX INFO: loaded from: classes11.dex */
public class C21116x implements C21143y.b {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Set<b> f149170a = new HashSet();

    /* JADX INFO: renamed from: b */
    @NonNull
    private final InterfaceExecutorC21005sn f149171b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.x$a */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Activity f149172a;

        a(Activity activity) {
            this.f149172a = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            C21116x.this.m133353a(this.f149172a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.x$b */
    /* JADX INFO: loaded from: classes6.dex */
    public interface b {
        @WorkerThread
        /* JADX INFO: renamed from: a */
        void mo133355a(@NonNull Activity activity);
    }

    public C21116x(@NonNull C21143y c21143y, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn) {
        this.f149171b = interfaceExecutorC21005sn;
        c21143y.m133402a(this, new C21143y.a[0]);
    }

    /* JADX INFO: renamed from: a */
    public void m133353a(@NonNull Activity activity) {
        HashSet hashSet;
        synchronized (this) {
            hashSet = new HashSet(this.f149170a);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((b) it.next()).mo133355a(activity);
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.C21143y.b
    @MainThread
    /* JADX INFO: renamed from: a */
    public void mo130118a(@NonNull Activity activity, @NonNull C21143y.a aVar) {
        ((C20978rn) this.f149171b).execute(new a(activity));
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m133354a(@NonNull b bVar) {
        this.f149170a.add(bVar);
    }
}
