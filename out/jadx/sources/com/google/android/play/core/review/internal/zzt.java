package com.google.android.play.core.review.internal;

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
public final class zzt {

    /* JADX INFO: renamed from: n */
    private static final Map f85690n = new HashMap();

    /* JADX INFO: renamed from: a */
    private final Context f85691a;

    /* JADX INFO: renamed from: b */
    private final zzi f85692b;

    /* JADX INFO: renamed from: g */
    private boolean f85697g;

    /* JADX INFO: renamed from: h */
    private final Intent f85698h;

    /* JADX INFO: renamed from: l */
    private ServiceConnection f85702l;

    /* JADX INFO: renamed from: m */
    private IInterface f85703m;

    /* JADX INFO: renamed from: d */
    private final List f85694d = new ArrayList();

    /* JADX INFO: renamed from: e */
    private final Set f85695e = new HashSet();

    /* JADX INFO: renamed from: f */
    private final Object f85696f = new Object();

    /* JADX INFO: renamed from: j */
    private final IBinder.DeathRecipient f85700j = new IBinder.DeathRecipient() { // from class: com.google.android.play.core.review.internal.zzk
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            zzt.m79047j(this.f85679a);
        }
    };

    /* JADX INFO: renamed from: k */
    private final AtomicInteger f85701k = new AtomicInteger(0);

    /* JADX INFO: renamed from: c */
    private final String f85693c = "com.google.android.finsky.inappreviewservice.InAppReviewService";

    /* JADX INFO: renamed from: i */
    private final WeakReference f85699i = new WeakReference(null);

    public zzt(Context context, zzi zziVar, String str, Intent intent, com.google.android.play.core.review.zze zzeVar, zzo zzoVar) {
        this.f85691a = context;
        this.f85692b = zziVar;
        this.f85698h = intent;
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m79047j(zzt zztVar) {
        zztVar.f85692b.m79035c("reportBinderDeath", new Object[0]);
        zzo zzoVar = (zzo) zztVar.f85699i.get();
        if (zzoVar != null) {
            zztVar.f85692b.m79035c("calling onBinderDied", new Object[0]);
            zzoVar.zza();
        } else {
            zztVar.f85692b.m79035c("%s : Binder has died.", zztVar.f85693c);
            Iterator it = zztVar.f85694d.iterator();
            while (it.hasNext()) {
                ((zzj) it.next()).m79039c(zztVar.m79056v());
            }
            zztVar.f85694d.clear();
        }
        synchronized (zztVar.f85696f) {
            zztVar.m79057w();
        }
    }

    /* JADX INFO: renamed from: n */
    static /* bridge */ /* synthetic */ void m79051n(final zzt zztVar, final TaskCompletionSource taskCompletionSource) {
        zztVar.f85695e.add(taskCompletionSource);
        taskCompletionSource.getTask().addOnCompleteListener(new OnCompleteListener() { // from class: com.google.android.play.core.review.internal.zzl
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.f85680a.m79061t(taskCompletionSource, task);
            }
        });
    }

    /* JADX INFO: renamed from: p */
    static /* bridge */ /* synthetic */ void m79053p(zzt zztVar, zzj zzjVar) {
        if (zztVar.f85703m != null || zztVar.f85697g) {
            if (!zztVar.f85697g) {
                zzjVar.run();
                return;
            } else {
                zztVar.f85692b.m79035c("Waiting to bind to the service.", new Object[0]);
                zztVar.f85694d.add(zzjVar);
                return;
            }
        }
        zztVar.f85692b.m79035c("Initiate binding to the service.", new Object[0]);
        zztVar.f85694d.add(zzjVar);
        zzr zzrVar = new zzr(zztVar, null);
        zztVar.f85702l = zzrVar;
        zztVar.f85697g = true;
        if (zztVar.f85691a.bindService(zztVar.f85698h, zzrVar, 1)) {
            return;
        }
        zztVar.f85692b.m79035c("Failed to bind to the service.", new Object[0]);
        zztVar.f85697g = false;
        Iterator it = zztVar.f85694d.iterator();
        while (it.hasNext()) {
            ((zzj) it.next()).m79039c(new zzu());
        }
        zztVar.f85694d.clear();
    }

    /* JADX INFO: renamed from: q */
    static /* bridge */ /* synthetic */ void m79054q(zzt zztVar) {
        zztVar.f85692b.m79035c("linkToDeath", new Object[0]);
        try {
            zztVar.f85703m.asBinder().linkToDeath(zztVar.f85700j, 0);
        } catch (RemoteException e3) {
            zztVar.f85692b.m79034b(e3, "linkToDeath failed", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: r */
    static /* bridge */ /* synthetic */ void m79055r(zzt zztVar) {
        zztVar.f85692b.m79035c("unlinkToDeath", new Object[0]);
        zztVar.f85703m.asBinder().unlinkToDeath(zztVar.f85700j, 0);
    }

    /* JADX INFO: renamed from: v */
    private final RemoteException m79056v() {
        return new RemoteException(String.valueOf(this.f85693c).concat(" : Binder has died."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public final void m79057w() {
        Iterator it = this.f85695e.iterator();
        while (it.hasNext()) {
            ((TaskCompletionSource) it.next()).trySetException(m79056v());
        }
        this.f85695e.clear();
    }

    /* JADX INFO: renamed from: c */
    public final Handler m79058c() {
        Handler handler;
        Map map = f85690n;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f85693c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f85693c, 10);
                    handlerThread.start();
                    map.put(this.f85693c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.f85693c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    /* JADX INFO: renamed from: e */
    public final IInterface m79059e() {
        return this.f85703m;
    }

    /* JADX INFO: renamed from: s */
    public final void m79060s(zzj zzjVar, TaskCompletionSource taskCompletionSource) {
        m79058c().post(new zzm(this, zzjVar.m79038b(), taskCompletionSource, zzjVar));
    }

    /* JADX INFO: renamed from: t */
    final /* synthetic */ void m79061t(TaskCompletionSource taskCompletionSource, Task task) {
        synchronized (this.f85696f) {
            this.f85695e.remove(taskCompletionSource);
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m79062u(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f85696f) {
            this.f85695e.remove(taskCompletionSource);
        }
        m79058c().post(new zzn(this));
    }
}
