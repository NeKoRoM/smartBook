package com.yandex.metrica.impl.p356ob;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.ServiceInfo;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.yandex.metrica.MetricaService;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Em */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC19966Em implements Runnable {

    /* JADX INFO: renamed from: a */
    final Context f145115a;

    public RunnableC19966Em(Context context) {
        this.f145115a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        PackageInfo packageInfo;
        Context context = this.f145115a;
        try {
            try {
                packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), IronSourceConstants.SDK_INIT_SUCCESS);
            } catch (Throwable unused) {
                packageInfo = null;
            }
            ServiceInfo[] serviceInfoArr = packageInfo.services;
            if (serviceInfoArr != null) {
                for (ServiceInfo serviceInfo : serviceInfoArr) {
                    if (MetricaService.class.getName().equals(serviceInfo.name) && !serviceInfo.enabled) {
                        try {
                            context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, (Class<?>) MetricaService.class), 1, 1);
                        } catch (Throwable unused2) {
                        }
                    }
                }
            }
        } catch (Throwable unused3) {
        }
    }
}
