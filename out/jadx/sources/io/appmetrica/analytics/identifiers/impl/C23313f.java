package io.appmetrica.analytics.identifiers.impl;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: io.appmetrica.analytics.identifiers.impl.f */
/* JADX INFO: loaded from: classes11.dex */
public final class C23313f {

    /* JADX INFO: renamed from: a */
    public final ServiceConnectionC23312e f162918a;

    /* JADX INFO: renamed from: b */
    public final Function1 f162919b;

    /* JADX INFO: renamed from: c */
    public final String f162920c;

    /* JADX INFO: renamed from: d */
    public final SafePackageManager f162921d;

    public C23313f(Intent intent, Function1 function1, String str) {
        this(new ServiceConnectionC23312e(intent, str), function1, str, new SafePackageManager());
    }

    public C23313f(ServiceConnectionC23312e serviceConnectionC23312e, Function1 function1, String str, SafePackageManager safePackageManager) {
        this.f162918a = serviceConnectionC23312e;
        this.f162919b = function1;
        this.f162920c = str;
        this.f162921d = safePackageManager;
    }

    /* JADX INFO: renamed from: a */
    public final Object m143922a(Context context) throws C23314g {
        IBinder iBinder;
        if (this.f162921d.resolveService(context, this.f162918a.f162915a, 0) == null) {
            throw new C23319l("could not resolve " + this.f162920c + " services");
        }
        try {
            ServiceConnectionC23312e serviceConnectionC23312e = this.f162918a;
            if (context.bindService(serviceConnectionC23312e.f162915a, serviceConnectionC23312e, 1)) {
                ServiceConnectionC23312e serviceConnectionC23312e2 = this.f162918a;
                if (serviceConnectionC23312e2.f162916b == null) {
                    synchronized (serviceConnectionC23312e2.f162917c) {
                        if (serviceConnectionC23312e2.f162916b == null) {
                            try {
                                serviceConnectionC23312e2.f162917c.wait(3000L);
                            } catch (InterruptedException unused) {
                            }
                        }
                    }
                }
                iBinder = serviceConnectionC23312e2.f162916b;
            } else {
                iBinder = null;
            }
        } catch (Throwable unused2) {
        }
        if (iBinder != null) {
            return this.f162919b.invoke(iBinder);
        }
        throw new C23314g("could not bind to " + this.f162920c + " services");
    }

    /* JADX INFO: renamed from: b */
    public final void m143923b(Context context) {
        try {
            this.f162918a.m143921a(context);
        } catch (Throwable unused) {
        }
    }
}
