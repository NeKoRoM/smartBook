package com.yandex.metrica;

import android.app.Service;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import com.yandex.metrica.impl.p356ob.AbstractC19866Am;
import com.yandex.metrica.impl.p356ob.C19870B1;
import com.yandex.metrica.impl.p356ob.C19946E2;
import com.yandex.metrica.impl.p356ob.C20219P0;
import com.yandex.metrica.impl.p356ob.C21172z1;
import com.yandex.metrica.impl.p356ob.InterfaceC21145y1;

/* JADX INFO: loaded from: classes2.dex */
public class MetricaService extends Service {

    /* JADX INFO: renamed from: d */
    private static InterfaceC21145y1 f144481d;

    /* JADX INFO: renamed from: b */
    private final InterfaceC19773e f144482b = new C19769a();

    /* JADX INFO: renamed from: c */
    private final IMetricaService.AbstractBinderC19768a f144483c = new BinderC19770b(this);

    /* JADX INFO: renamed from: com.yandex.metrica.MetricaService$a */
    /* JADX INFO: loaded from: classes11.dex */
    class C19769a implements InterfaceC19773e {
        C19769a() {
        }

        @Override // com.yandex.metrica.MetricaService.InterfaceC19773e
        /* JADX INFO: renamed from: a */
        public void mo129872a(int i3) {
            MetricaService.this.stopSelfResult(i3);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.MetricaService$b */
    /* JADX INFO: loaded from: classes10.dex */
    class BinderC19770b extends IMetricaService.AbstractBinderC19768a {
        BinderC19770b(MetricaService metricaService) {
        }

        @Override // com.yandex.metrica.IMetricaService
        /* JADX INFO: renamed from: a */
        public void mo129867a(int i3, Bundle bundle) {
            MetricaService.f144481d.mo130069a(i3, bundle);
        }

        @Override // com.yandex.metrica.IMetricaService
        /* JADX INFO: renamed from: a */
        public void mo129868a(Bundle bundle) {
            MetricaService.f144481d.mo130073a(bundle);
        }

        @Override // com.yandex.metrica.IMetricaService
        /* JADX INFO: renamed from: b */
        public void mo129869b(Bundle bundle) {
            MetricaService.f144481d.mo130079b(bundle);
        }

        @Override // com.yandex.metrica.IMetricaService
        public void reportData(Bundle bundle) {
            MetricaService.f144481d.reportData(bundle);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.MetricaService$c */
    /* JADX INFO: loaded from: classes14.dex */
    static class BinderC19771c extends Binder {
        BinderC19771c() {
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.MetricaService$d */
    /* JADX INFO: loaded from: classes8.dex */
    static class BinderC19772d extends Binder {
        BinderC19772d() {
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.MetricaService$e */
    /* JADX INFO: loaded from: classes10.dex */
    public interface InterfaceC19773e {
        /* JADX INFO: renamed from: a */
        void mo129872a(int i3);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        IBinder binderC19771c;
        String action = intent.getAction();
        if ("com.yandex.metrica.ACTION_BIND_TO_LOCAL_SERVER".equals(action)) {
            binderC19771c = new BinderC19772d();
        } else {
            binderC19771c = "com.yandex.metrica.ACTION_C_BG_L".equals(action) ? new BinderC19771c() : this.f144483c;
        }
        f144481d.mo130070a(intent);
        return binderC19771c;
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        f144481d.onConfigurationChanged(configuration);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        C20219P0.m130901a(getApplicationContext());
        AbstractC19866Am.m130048a(getApplicationContext());
        InterfaceC21145y1 interfaceC21145y1 = f144481d;
        if (interfaceC21145y1 == null) {
            f144481d = new C21172z1(new C19870B1(getApplicationContext(), this.f144482b));
        } else {
            interfaceC21145y1.mo130074a(this.f144482b);
        }
        f144481d.mo130068a();
        C20219P0.m130902i().m130904a(new C19946E2(f144481d));
    }

    @Override // android.app.Service
    public void onDestroy() {
        f144481d.mo130077b();
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        super.onRebind(intent);
        f144481d.mo130080c(intent);
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i3) {
        f144481d.mo130071a(intent, i3);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i3, int i4) {
        f144481d.mo130072a(intent, i3, i4);
        return 2;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        f144481d.mo130078b(intent);
        String action = intent.getAction();
        if ("com.yandex.metrica.ACTION_BIND_TO_LOCAL_SERVER".equals(action)) {
            return false;
        }
        return "com.yandex.metrica.ACTION_C_BG_L".equals(action) || intent.getData() != null;
    }
}
