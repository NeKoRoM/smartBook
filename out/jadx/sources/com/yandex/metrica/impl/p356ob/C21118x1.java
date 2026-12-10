package com.yandex.metrica.impl.p356ob;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.IMetricaService;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.x1 */
/* JADX INFO: loaded from: classes3.dex */
public class C21118x1 {

    /* JADX INFO: renamed from: j */
    public static final long f149177j = TimeUnit.SECONDS.toMillis(10);

    /* JADX INFO: renamed from: a */
    private final Context f149178a;

    /* JADX INFO: renamed from: b */
    private final InterfaceExecutorC21005sn f149179b;

    /* JADX INFO: renamed from: c */
    private boolean f149180c;

    /* JADX INFO: renamed from: d */
    private final List<c> f149181d;

    /* JADX INFO: renamed from: e */
    private IMetricaService f149182e;

    /* JADX INFO: renamed from: f */
    private final Object f149183f;

    /* JADX INFO: renamed from: g */
    @NonNull
    private final C20120L1 f149184g;

    /* JADX INFO: renamed from: h */
    private final Runnable f149185h;

    /* JADX INFO: renamed from: i */
    private final ServiceConnection f149186i;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.x1$a */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C21118x1.m133357a(C21118x1.this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.x1$b */
    /* JADX INFO: loaded from: classes9.dex */
    class b implements ServiceConnection {
        b() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            synchronized (C21118x1.this) {
                C21118x1.this.f149182e = IMetricaService.AbstractBinderC19768a.m129870h0(iBinder);
            }
            C21118x1.m133358b(C21118x1.this);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            synchronized (C21118x1.this) {
                C21118x1.this.f149182e = null;
            }
            C21118x1.m133359c(C21118x1.this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.x1$c */
    interface c {
        void onServiceConnected();

        void onServiceDisconnected();
    }

    public C21118x1(Context context, InterfaceExecutorC21005sn interfaceExecutorC21005sn) {
        this(context, interfaceExecutorC21005sn, C20442Y.m131616g().m131624i());
    }

    @VisibleForTesting
    C21118x1(@NonNull Context context, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull C20120L1 c20120l1) {
        this.f149181d = new CopyOnWriteArrayList();
        this.f149182e = null;
        this.f149183f = new Object();
        this.f149185h = new a();
        this.f149186i = new b();
        this.f149178a = context.getApplicationContext();
        this.f149179b = interfaceExecutorC21005sn;
        this.f149180c = false;
        this.f149184g = c20120l1;
    }

    /* JADX INFO: renamed from: a */
    static void m133357a(C21118x1 c21118x1) {
        synchronized (c21118x1) {
            if (c21118x1.f149178a != null && c21118x1.m133365e()) {
                try {
                    c21118x1.f149182e = null;
                    c21118x1.f149178a.unbindService(c21118x1.f149186i);
                } catch (Throwable unused) {
                }
            }
            c21118x1.f149182e = null;
            Iterator<c> it = c21118x1.f149181d.iterator();
            while (it.hasNext()) {
                it.next().onServiceDisconnected();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    static void m133358b(C21118x1 c21118x1) {
        Iterator<c> it = c21118x1.f149181d.iterator();
        while (it.hasNext()) {
            it.next().onServiceConnected();
        }
    }

    /* JADX INFO: renamed from: c */
    static void m133359c(C21118x1 c21118x1) {
        Iterator<c> it = c21118x1.f149181d.iterator();
        while (it.hasNext()) {
            it.next().onServiceDisconnected();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m133360a() {
        synchronized (this.f149183f) {
            this.f149180c = false;
            m133367g();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m133361a(c cVar) {
        this.f149181d.add(cVar);
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m133362b() {
        if (this.f149182e == null) {
            Intent intentM130392b = C20021H2.m130392b(this.f149178a);
            try {
                this.f149184g.m130680a(this.f149178a);
                this.f149178a.bindService(intentM130392b, this.f149186i, 1);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m133363c() {
        synchronized (this.f149183f) {
            this.f149180c = true;
            m133366f();
        }
    }

    /* JADX INFO: renamed from: d */
    public synchronized IMetricaService m133364d() {
        return this.f149182e;
    }

    /* JADX INFO: renamed from: e */
    public synchronized boolean m133365e() {
        return this.f149182e != null;
    }

    /* JADX INFO: renamed from: f */
    void m133366f() {
        synchronized (this.f149183f) {
            ((C20978rn) this.f149179b).m132897a(this.f149185h);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m133367g() {
        InterfaceExecutorC21005sn interfaceExecutorC21005sn = this.f149179b;
        synchronized (this.f149183f) {
            try {
                C20978rn c20978rn = (C20978rn) interfaceExecutorC21005sn;
                c20978rn.m132897a(this.f149185h);
                if (!this.f149180c) {
                    c20978rn.m132898a(this.f149185h, f149177j);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
