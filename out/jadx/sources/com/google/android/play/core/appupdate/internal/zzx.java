package com.google.android.play.core.appupdate.internal;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes9.dex */
public final class zzx {

    /* JADX INFO: renamed from: o */
    private static final Map f85555o = new HashMap();

    /* JADX INFO: renamed from: a */
    private final Context f85556a;

    /* JADX INFO: renamed from: b */
    private final zzm f85557b;

    /* JADX INFO: renamed from: g */
    private boolean f85562g;

    /* JADX INFO: renamed from: h */
    private final Intent f85563h;

    /* JADX INFO: renamed from: l */
    private ServiceConnection f85567l;

    /* JADX INFO: renamed from: m */
    private IInterface f85568m;

    /* JADX INFO: renamed from: n */
    private final com.google.android.play.core.appupdate.zzl f85569n;

    /* JADX INFO: renamed from: d */
    private final List f85559d = new ArrayList();

    /* JADX INFO: renamed from: e */
    private final Set f85560e = new HashSet();

    /* JADX INFO: renamed from: f */
    private final Object f85561f = new Object();

    /* JADX INFO: renamed from: j */
    private final IBinder.DeathRecipient f85565j = new IBinder.DeathRecipient() { // from class: com.google.android.play.core.appupdate.internal.zzp
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            zzx.m78961j(this.f85546a);
        }
    };

    /* JADX INFO: renamed from: k */
    private final AtomicInteger f85566k = new AtomicInteger(0);

    /* JADX INFO: renamed from: c */
    private final String f85558c = "AppUpdateService";

    /* JADX INFO: renamed from: i */
    private final WeakReference f85564i = new WeakReference(null);

    public zzx(Context context, zzm zzmVar, String str, Intent intent, com.google.android.play.core.appupdate.zzl zzlVar, zzs zzsVar) {
        this.f85556a = context;
        this.f85557b = zzmVar;
        this.f85563h = intent;
        this.f85569n = zzlVar;
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m78961j(zzx zzxVar) {
        zzxVar.f85557b.m78949d("reportBinderDeath", new Object[0]);
        zzs zzsVar = (zzs) zzxVar.f85564i.get();
        if (zzsVar != null) {
            zzxVar.f85557b.m78949d("calling onBinderDied", new Object[0]);
            zzsVar.zza();
        } else {
            zzxVar.f85557b.m78949d("%s : Binder has died.", zzxVar.f85558c);
            Iterator it = zzxVar.f85559d.iterator();
            while (it.hasNext()) {
                ((zzn) it.next()).m78953c(zzxVar.m78970v());
            }
            zzxVar.f85559d.clear();
        }
        synchronized (zzxVar.f85561f) {
            zzxVar.m78971w();
        }
    }

    /* JADX INFO: renamed from: n */
    static /* bridge */ /* synthetic */ void m78965n(final zzx zzxVar, final TaskCompletionSource taskCompletionSource) {
        zzxVar.f85560e.add(taskCompletionSource);
        taskCompletionSource.getTask().addOnCompleteListener(new OnCompleteListener() { // from class: com.google.android.play.core.appupdate.internal.zzo
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.f85544a.m78975t(taskCompletionSource, task);
            }
        });
    }

    /* JADX INFO: renamed from: p */
    static /* bridge */ /* synthetic */ void m78967p(zzx zzxVar, zzn zznVar) {
        if (zzxVar.f85568m != null || zzxVar.f85562g) {
            if (!zzxVar.f85562g) {
                zznVar.run();
                return;
            } else {
                zzxVar.f85557b.m78949d("Waiting to bind to the service.", new Object[0]);
                zzxVar.f85559d.add(zznVar);
                return;
            }
        }
        zzxVar.f85557b.m78949d("Initiate binding to the service.", new Object[0]);
        zzxVar.f85559d.add(zznVar);
        zzw zzwVar = new zzw(zzxVar, null);
        zzxVar.f85567l = zzwVar;
        zzxVar.f85562g = true;
        if (zzxVar.f85556a.bindService(zzxVar.f85563h, zzwVar, 1)) {
            return;
        }
        zzxVar.f85557b.m78949d("Failed to bind to the service.", new Object[0]);
        zzxVar.f85562g = false;
        Iterator it = zzxVar.f85559d.iterator();
        while (it.hasNext()) {
            ((zzn) it.next()).m78953c(new zzy());
        }
        zzxVar.f85559d.clear();
    }

    /* JADX INFO: renamed from: q */
    static /* bridge */ /* synthetic */ void m78968q(zzx zzxVar) {
        zzxVar.f85557b.m78949d("linkToDeath", new Object[0]);
        try {
            zzxVar.f85568m.asBinder().linkToDeath(zzxVar.f85565j, 0);
        } catch (RemoteException e3) {
            zzxVar.f85557b.m78948c(e3, "linkToDeath failed", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: r */
    static /* bridge */ /* synthetic */ void m78969r(zzx zzxVar) {
        zzxVar.f85557b.m78949d("unlinkToDeath", new Object[0]);
        zzxVar.f85568m.asBinder().unlinkToDeath(zzxVar.f85565j, 0);
    }

    /* JADX INFO: renamed from: v */
    private final RemoteException m78970v() {
        return new RemoteException(String.valueOf(this.f85558c).concat(" : Binder has died."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public final void m78971w() {
        Iterator it = this.f85560e.iterator();
        while (it.hasNext()) {
            ((TaskCompletionSource) it.next()).trySetException(m78970v());
        }
        this.f85560e.clear();
    }

    /* JADX INFO: renamed from: c */
    public final Handler m78972c() {
        Handler handler;
        Map map = f85555o;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f85558c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f85558c, 10);
                    handlerThread.start();
                    map.put(this.f85558c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.f85558c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    /* JADX INFO: renamed from: e */
    public final IInterface m78973e() {
        return this.f85568m;
    }

    /* JADX INFO: renamed from: s */
    public final void m78974s(zzn zznVar, TaskCompletionSource taskCompletionSource) {
        m78972c().post(new zzq(this, zznVar.m78952b(), taskCompletionSource, zznVar));
    }

    /* JADX INFO: renamed from: t */
    final /* synthetic */ void m78975t(TaskCompletionSource taskCompletionSource, Task task) {
        synchronized (this.f85561f) {
            this.f85560e.remove(taskCompletionSource);
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m78976u(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f85561f) {
            this.f85560e.remove(taskCompletionSource);
        }
        m78972c().post(new zzr(this));
    }
}
