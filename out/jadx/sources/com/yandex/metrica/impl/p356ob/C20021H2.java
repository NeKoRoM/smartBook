package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import com.yandex.metrica.MetricaService;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.H2 */
/* JADX INFO: loaded from: classes14.dex */
public final class C20021H2 {

    /* JADX INFO: renamed from: a */
    private static final C20416Wn f145295a = new C20416Wn();

    /* JADX INFO: renamed from: a */
    public static Intent m130391a(Context context) {
        return new Intent(context, (Class<?>) MetricaService.class).setAction("com.yandex.metrica.IMetricaService").setData(new Uri.Builder().scheme("metrica").authority(context.getPackageName()).build()).addFlags(32);
    }

    /* JADX INFO: renamed from: b */
    public static Intent m130392b(Context context) {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        Intent intentM130391a = m130391a(context);
        try {
            applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
        } catch (Throwable unused) {
            applicationInfo = null;
        }
        try {
            bundle = applicationInfo.metaData;
            if (bundle == null) {
                bundle = new Bundle();
            }
        } catch (Throwable unused2) {
            bundle = new Bundle();
        }
        Intent intentPutExtras = intentM130391a.putExtras(bundle);
        intentPutExtras.setData(intentPutExtras.getData().buildUpon().path("client").appendQueryParameter("pid", String.valueOf(Process.myPid())).appendQueryParameter("psid", C20346U3.f146393c).build());
        C21092w2 c21092w2M133519a = C21173z2.m133517a(context).m133519a();
        intentPutExtras.putExtra("screen_size", c21092w2M133519a != null ? C21166ym.m133470a(c21092w2M133519a) : null);
        return intentPutExtras.setPackage(context.getApplicationContext().getPackageName());
    }
}
