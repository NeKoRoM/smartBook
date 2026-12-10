package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import io.appmetrica.analytics.internal.AppMetricaService;
import io.appmetrica.analytics.modulesapi.internal.service.ServiceWakeLock;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Fj */
/* JADX INFO: loaded from: classes6.dex */
public final class C23473Fj implements ServiceWakeLock {

    /* JADX INFO: renamed from: a */
    public final Context f163246a;

    /* JADX INFO: renamed from: b */
    public final C23449Ej f163247b;

    /* JADX INFO: renamed from: c */
    public final HashMap f163248c = new HashMap();

    public C23473Fj(@NotNull Context context, @NotNull C23449Ej c23449Ej) {
        this.f163246a = context;
        this.f163247b = c23449Ej;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m144170a(@NotNull String str) {
        return "io.appmetrica.analytics.ACTION_SERVICE_WAKELOCK." + str;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceWakeLock
    public final synchronized boolean acquireWakeLock(@NotNull String str) {
        try {
            if (this.f163248c.get(str) == null) {
                HashMap map = this.f163248c;
                C23449Ej c23449Ej = this.f163247b;
                Context context = this.f163246a;
                String strM144170a = m144170a(str);
                c23449Ej.f163201a.getClass();
                Intent intent = new Intent(context, (Class<?>) AppMetricaService.class);
                intent.setAction(strM144170a);
                ServiceConnectionC23424Dj serviceConnectionC23424Dj = new ServiceConnectionC23424Dj();
                try {
                    context.bindService(intent, serviceConnectionC23424Dj, 1);
                } catch (Throwable unused) {
                    serviceConnectionC23424Dj = null;
                }
                map.put(str, serviceConnectionC23424Dj);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f163248c.get(str) != null;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceWakeLock
    public final synchronized void releaseWakeLock(@NotNull String str) {
        ServiceConnection serviceConnection = (ServiceConnection) this.f163248c.get(str);
        if (serviceConnection != null) {
            C23449Ej c23449Ej = this.f163247b;
            m144170a(str);
            Context context = this.f163246a;
            c23449Ej.getClass();
            try {
                context.unbindService(serviceConnection);
            } catch (Throwable unused) {
            }
        }
    }
}
