package com.google.android.play.core.appupdate.internal;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import com.google.android.play.core.listener.StateUpdatedListener;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzl {

    /* JADX INFO: renamed from: a */
    protected final zzm f85536a;

    /* JADX INFO: renamed from: b */
    private final IntentFilter f85537b;

    /* JADX INFO: renamed from: c */
    private final Context f85538c;

    /* JADX INFO: renamed from: d */
    protected final Set f85539d = new HashSet();

    /* JADX INFO: renamed from: e */
    private zzk f85540e = null;

    /* JADX INFO: renamed from: f */
    private volatile boolean f85541f = false;

    protected zzl(zzm zzmVar, IntentFilter intentFilter, Context context) {
        this.f85536a = zzmVar;
        this.f85537b = intentFilter;
        this.f85538c = zzz.m78977a(context);
    }

    /* JADX INFO: renamed from: e */
    private final void m78940e() {
        zzk zzkVar;
        if (!this.f85539d.isEmpty() && this.f85540e == null) {
            zzk zzkVar2 = new zzk(this, null);
            this.f85540e = zzkVar2;
            if (Build.VERSION.SDK_INT >= 33) {
                this.f85538c.registerReceiver(zzkVar2, this.f85537b, 2);
            } else {
                this.f85538c.registerReceiver(zzkVar2, this.f85537b);
            }
        }
        if (!this.f85539d.isEmpty() || (zzkVar = this.f85540e) == null) {
            return;
        }
        this.f85538c.unregisterReceiver(zzkVar);
        this.f85540e = null;
    }

    /* JADX INFO: renamed from: a */
    protected abstract void mo78941a(Context context, Intent intent);

    /* JADX INFO: renamed from: b */
    public final synchronized void m78942b(StateUpdatedListener stateUpdatedListener) {
        this.f85536a.m78949d("registerListener", new Object[0]);
        zzac.m78928a(stateUpdatedListener, "Registered Play Core listener should not be null.");
        this.f85539d.add(stateUpdatedListener);
        m78940e();
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m78943c(StateUpdatedListener stateUpdatedListener) {
        this.f85536a.m78949d("unregisterListener", new Object[0]);
        zzac.m78928a(stateUpdatedListener, "Unregistered Play Core listener should not be null.");
        this.f85539d.remove(stateUpdatedListener);
        m78940e();
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m78944d(Object obj) {
        Iterator it = new HashSet(this.f85539d).iterator();
        while (it.hasNext()) {
            ((StateUpdatedListener) it.next()).mo79008a(obj);
        }
    }
}
