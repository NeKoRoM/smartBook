package io.appmetrica.analytics.internal;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.IBinder;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.impl.BinderC24278m1;
import io.appmetrica.analytics.impl.C23381C1;
import io.appmetrica.analytics.impl.C23423Di;
import io.appmetrica.analytics.impl.C23448Ei;
import io.appmetrica.analytics.impl.C23455F1;
import io.appmetrica.analytics.impl.C24235ka;
import io.appmetrica.analytics.impl.C24252l1;
import io.appmetrica.analytics.impl.C24282m5;
import io.appmetrica.analytics.impl.C24356p1;
import io.appmetrica.analytics.impl.C24374pj;
import io.appmetrica.analytics.impl.C24408r1;
import io.appmetrica.analytics.impl.C24434s1;
import io.appmetrica.analytics.impl.C24460t1;
import io.appmetrica.analytics.impl.C24486u1;
import io.appmetrica.analytics.impl.C24512v1;
import io.appmetrica.analytics.impl.C24616z1;
import io.appmetrica.analytics.logger.common.BaseReleaseLogger;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class AppMetricaService extends Service {

    /* JADX INFO: renamed from: c */
    private static C24616z1 f166086c;

    /* JADX INFO: renamed from: a */
    private final C24252l1 f166087a = new C24252l1(this);

    /* JADX INFO: renamed from: b */
    private final BinderC24640a f166088b = new BinderC24640a();

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        String action = intent.getAction();
        IBinder binderC24278m1 = (action == null || !action.startsWith("io.appmetrica.analytics.ACTION_SERVICE_WAKELOCK")) ? this.f166088b : new BinderC24278m1();
        C24616z1 c24616z1 = f166086c;
        c24616z1.f166043a.execute(new C24460t1(c24616z1, intent));
        return binderC24278m1;
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C24616z1 c24616z1 = f166086c;
        c24616z1.f166043a.execute(new C24356p1(c24616z1, configuration));
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        C24235ka.m145366a(getApplicationContext());
        BaseReleaseLogger.init(getApplicationContext());
        C24616z1 c24616z1 = f166086c;
        if (c24616z1 == null) {
            Context applicationContext = getApplicationContext();
            C23381C1 c23381c1 = new C23381C1(applicationContext, this.f166087a, new C24282m5(applicationContext));
            C24374pj c24374pj = C24235ka.f165164C.f165188v;
            C23455F1 c23455f1 = new C23455F1(c23381c1);
            LinkedHashMap linkedHashMap = c24374pj.f165534a;
            Object arrayList = linkedHashMap.get(1);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(1, arrayList);
            }
            ((List) arrayList).add(c23455f1);
            f166086c = new C24616z1(C24235ka.f165164C.f165170d.m145894b(), c23381c1);
        } else {
            c24616z1.f166044b.mo144003a(this.f166087a);
        }
        C24235ka c24235ka = C24235ka.f165164C;
        C23448Ei c23448Ei = new C23448Ei(f166086c);
        synchronized (c24235ka) {
            c24235ka.f165172f = new C23423Di(c24235ka.f165167a, c23448Ei);
        }
        f166086c.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        f166086c.onDestroy();
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        super.onRebind(intent);
        C24616z1 c24616z1 = f166086c;
        c24616z1.f166043a.execute(new C24486u1(c24616z1, intent));
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i3) {
        C24616z1 c24616z1 = f166086c;
        c24616z1.f166043a.execute(new C24408r1(c24616z1, intent, i3));
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i3, int i4) {
        C24616z1 c24616z1 = f166086c;
        c24616z1.f166043a.execute(new C24434s1(c24616z1, intent, i3, i4));
        return 2;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        C24616z1 c24616z1 = f166086c;
        c24616z1.f166043a.execute(new C24512v1(c24616z1, intent));
        String action = intent.getAction();
        return (action == null || !action.startsWith("io.appmetrica.analytics.ACTION_SERVICE_WAKELOCK")) && intent.getData() != null;
    }
}
