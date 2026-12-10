package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import io.appmetrica.analytics.coreapi.internal.model.ScreenInfo;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import io.appmetrica.analytics.internal.AppMetricaService;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Cj */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC23399Cj {

    /* JADX INFO: renamed from: a */
    public static final SafePackageManager f163067a = new SafePackageManager();

    /* JADX INFO: renamed from: a */
    public static Intent m144034a(Context context) {
        Bundle bundle;
        C24425ri c24425ri;
        Intent intentAddFlags = new Intent(context, (Class<?>) AppMetricaService.class).setAction("io.appmetrica.analytics.IAppMetricaService").setData(new Uri.Builder().scheme("appmetrica").authority(context.getPackageName()).build()).addFlags(32);
        try {
            bundle = f163067a.getApplicationInfo(context, context.getPackageName(), 128).metaData;
            if (bundle == null) {
                bundle = new Bundle();
            }
        } catch (Throwable unused) {
            bundle = new Bundle();
        }
        Intent intentPutExtras = intentAddFlags.putExtras(bundle);
        intentPutExtras.setData(intentPutExtras.getData().buildUpon().path("client").appendQueryParameter("pid", String.valueOf(Process.myPid())).appendQueryParameter("psid", C23755Re.f163792c).build());
        C24385q4 c24385q4M145682i = C24385q4.m145682i();
        synchronized (c24385q4M145682i) {
            try {
                if (c24385q4M145682i.f165564o == null) {
                    C24425ri c24425ri2 = new C24425ri();
                    c24385q4M145682i.f165564o = c24425ri2;
                    c24385q4M145682i.f165557h.m145415a(c24425ri2);
                }
                c24425ri = c24385q4M145682i.f165564o;
            } catch (Throwable th) {
                throw th;
            }
        }
        ScreenInfo screenInfoM145771a = c24425ri.m145771a(context);
        intentPutExtras.putExtra("screen_size", screenInfoM145771a == null ? null : AbstractC23995bb.m144921a(screenInfoM145771a));
        return intentPutExtras.setPackage(context.getApplicationContext().getPackageName());
    }
}
