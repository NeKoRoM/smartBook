package com.yandex.metrica;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.yandex.metrica.impl.p356ob.AbstractC20225P6;
import com.yandex.metrica.impl.p356ob.C19975F6;
import com.yandex.metrica.impl.p356ob.C20075J6;
import com.yandex.metrica.impl.p356ob.C20175N6;
import com.yandex.metrica.impl.p356ob.C20219P0;
import com.yandex.metrica.impl.p356ob.C20250Q6;
import com.yandex.metrica.impl.p356ob.C20274R6;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ConfigurationService extends Service {

    /* JADX INFO: renamed from: b */
    private Map f144467b = new HashMap();

    /* JADX INFO: renamed from: c */
    private C20075J6 f144468c;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        C20219P0.m130901a(getApplicationContext());
        String.format("[ConfigurationService:%s]", getPackageName());
        this.f144468c = new C20075J6();
        Context applicationContext = getApplicationContext();
        C20175N6 c20175n6 = new C20175N6(applicationContext, this.f144468c.m130593a(), new C19975F6(applicationContext));
        this.f144467b.put("com.yandex.metrica.configuration.ACTION_INIT", new C20274R6(getApplicationContext(), c20175n6));
        this.f144467b.put("com.yandex.metrica.configuration.ACTION_SCHEDULED_START", new C20250Q6(getApplicationContext(), c20175n6));
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i3, int i4) {
        AbstractC20225P6 abstractC20225P6 = (AbstractC20225P6) this.f144467b.get(intent == null ? null : intent.getAction());
        if (abstractC20225P6 == null) {
            return 2;
        }
        this.f144468c.m130594a(abstractC20225P6, intent != null ? intent.getExtras() : null);
        return 2;
    }
}
