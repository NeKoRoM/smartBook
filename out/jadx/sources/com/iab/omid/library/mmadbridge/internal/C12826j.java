package com.iab.omid.library.mmadbridge.internal;

import android.annotation.SuppressLint;
import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import com.iab.omid.library.mmadbridge.adsession.C12809a;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.internal.j */
/* JADX INFO: loaded from: classes.dex */
public class C12826j {

    /* JADX INFO: renamed from: d */
    @SuppressLint({"StaticFieldLeak"})
    private static C12826j f95086d = new C12826j();

    /* JADX INFO: renamed from: a */
    private WeakReference<Context> f95087a;

    /* JADX INFO: renamed from: b */
    private boolean f95088b = false;

    /* JADX INFO: renamed from: c */
    private boolean f95089c = false;

    /* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.internal.j$a */
    /* JADX INFO: loaded from: classes9.dex */
    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            C12826j c12826j;
            boolean z2;
            boolean z3;
            if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
                c12826j = C12826j.this;
                z2 = c12826j.f95089c;
                z3 = true;
            } else {
                if (!intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                    return;
                }
                c12826j = C12826j.this;
                z2 = c12826j.f95089c;
                z3 = false;
            }
            c12826j.m90227a(z3, z2);
            C12826j.this.f95088b = z3;
        }
    }

    /* JADX INFO: renamed from: b */
    public static C12826j m90224b() {
        return f95086d;
    }

    /* JADX INFO: renamed from: a */
    public void m90225a() {
        Context context = this.f95087a.get();
        if (context == null) {
            return;
        }
        KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
        boolean zIsDeviceLocked = Build.VERSION.SDK_INT >= 22 ? keyguardManager.isDeviceLocked() : keyguardManager.inKeyguardRestrictedInputMode();
        m90227a(this.f95088b, zIsDeviceLocked);
        this.f95089c = zIsDeviceLocked;
    }

    /* JADX INFO: renamed from: a */
    public void m90226a(Context context) {
        if (context == null) {
            return;
        }
        this.f95087a = new WeakReference<>(context);
        IntentFilter intentFilter = new IntentFilter("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        context.registerReceiver(new a(), intentFilter);
    }

    /* JADX INFO: renamed from: a */
    public void m90227a(boolean z2, boolean z3) {
        if ((z3 || z2) == (this.f95089c || this.f95088b)) {
            return;
        }
        Iterator<C12809a> it = C12819c.m90169c().m90172b().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().m90253b(z3 || z2);
        }
    }
}
