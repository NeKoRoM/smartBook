package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.mbridge.msdk.out.reveue.MBridgeRevenueParamsEntity;
import com.yandex.metrica.AppMetricaDeviceIDListener;
import com.yandex.metrica.C19817i;
import com.yandex.metrica.C21199l;
import com.yandex.metrica.DeferredDeeplinkListener;
import com.yandex.metrica.DeferredDeeplinkParametersListener;
import com.yandex.metrica.IIdentifierCallback;
import com.yandex.metrica.YandexMetricaConfig;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.n3 */
/* JADX INFO: loaded from: classes14.dex */
public class C20850n3 implements InterfaceC20578d1 {

    /* JADX INFO: renamed from: n */
    private static final EnumMap<IIdentifierCallback.Reason, AppMetricaDeviceIDListener.Reason> f148249n;

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Context f148250a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C19978F9 f148251b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20062Ii f148252c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C19935Dg f148253d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final C20346U3 f148254e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final C20795l2 f148255f;

    /* JADX INFO: renamed from: g */
    @NonNull
    private final C20849n2 f148256g;

    /* JADX INFO: renamed from: h */
    @NonNull
    private final C21036u0 f148257h;

    /* JADX INFO: renamed from: i */
    @NonNull
    private final C20504ab f148258i;

    /* JADX INFO: renamed from: j */
    @NonNull
    private final C19893C f148259j;

    /* JADX INFO: renamed from: k */
    @NonNull
    private final C20046I2 f148260k;

    /* JADX INFO: renamed from: l */
    @Nullable
    private volatile C21010t1 f148261l;

    /* JADX INFO: renamed from: m */
    @Nullable
    private IIdentifierCallback f148262m;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.n3$a */
    /* JADX INFO: loaded from: classes2.dex */
    class a implements IIdentifierCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AppMetricaDeviceIDListener f148263a;

        a(AppMetricaDeviceIDListener appMetricaDeviceIDListener) {
            this.f148263a = appMetricaDeviceIDListener;
        }

        @Override // com.yandex.metrica.IIdentifierCallback
        public void onReceive(Map<String, String> map) {
            C20850n3.m132665a(C20850n3.this, (IIdentifierCallback) null);
            this.f148263a.onLoaded(map.get("appmetrica_device_id_hash"));
        }

        @Override // com.yandex.metrica.IIdentifierCallback
        public void onRequestError(IIdentifierCallback.Reason reason) {
            C20850n3.m132665a(C20850n3.this, (IIdentifierCallback) null);
            this.f148263a.onError((AppMetricaDeviceIDListener.Reason) C20850n3.f148249n.get(reason));
        }
    }

    static {
        EnumMap<IIdentifierCallback.Reason, AppMetricaDeviceIDListener.Reason> enumMap = new EnumMap<>(IIdentifierCallback.Reason.class);
        f148249n = enumMap;
        enumMap.put(IIdentifierCallback.Reason.UNKNOWN, AppMetricaDeviceIDListener.Reason.UNKNOWN);
        enumMap.put(IIdentifierCallback.Reason.INVALID_RESPONSE, AppMetricaDeviceIDListener.Reason.INVALID_RESPONSE);
        enumMap.put(IIdentifierCallback.Reason.NETWORK, AppMetricaDeviceIDListener.Reason.NETWORK);
    }

    @WorkerThread
    C20850n3(@NonNull Context context, @NonNull InterfaceC20550c1 interfaceC20550c1) {
        this(context.getApplicationContext(), interfaceC20550c1, new C19978F9(C20254Qa.m130989a(context.getApplicationContext()).m131001c()));
    }

    @WorkerThread
    private C20850n3(@NonNull Context context, @NonNull InterfaceC20550c1 interfaceC20550c1, @NonNull C19978F9 c19978f9) {
        this(context, interfaceC20550c1, c19978f9, new C20417X(context), new C20877o3(), C20442Y.m131616g(), new C20504ab());
    }

    @VisibleForTesting
    @WorkerThread
    C20850n3(@NonNull Context context, @NonNull InterfaceC20550c1 interfaceC20550c1, @NonNull C19978F9 c19978f9, @NonNull C20417X c20417x, @NonNull C20877o3 c20877o3, @NonNull C20442Y c20442y, @NonNull C20504ab c20504ab) {
        this.f148250a = context;
        this.f148251b = c19978f9;
        Handler handlerMo130897c = interfaceC20550c1.mo130897c();
        C20346U3 c20346u3M132718a = c20877o3.m132718a(context, c20877o3.m132720a(handlerMo130897c, this));
        this.f148254e = c20346u3M132718a;
        C21036u0 c21036u0M131622f = c20442y.m131622f();
        this.f148257h = c21036u0M131622f;
        C20849n2 c20849n2M132721a = c20877o3.m132721a(c20346u3M132718a, context, interfaceC20550c1.mo130896b());
        this.f148256g = c20849n2M132721a;
        c21036u0M131622f.m133082a(c20849n2M132721a);
        c20417x.m130981a(context);
        C20062Ii c20062IiM132717a = c20877o3.m132717a(context, c20849n2M132721a, c19978f9, handlerMo130897c);
        this.f148252c = c20062IiM132717a;
        this.f148259j = interfaceC20550c1.mo130893a();
        this.f148258i = c20504ab;
        c20849n2M132721a.m132639a(c20062IiM132717a);
        this.f148253d = c20877o3.m132716a(c20849n2M132721a, c19978f9, handlerMo130897c);
        this.f148255f = c20877o3.m132719a(context, c20346u3M132718a, c20849n2M132721a, handlerMo130897c, c20062IiM132717a);
        this.f148260k = c20442y.m131626k();
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ IIdentifierCallback m132665a(C20850n3 c20850n3, IIdentifierCallback iIdentifierCallback) {
        c20850n3.f148262m = null;
        return null;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20578d1
    @NonNull
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public InterfaceC20393W0 mo130965a(@NonNull C19817i c19817i) {
        return this.f148255f.mo130844b(c19817i);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20578d1
    @Nullable
    @AnyThread
    /* JADX INFO: renamed from: a */
    public String mo130966a() {
        return this.f148252c.m130539e();
    }

    @Override // com.yandex.metrica.impl.p356ob.ResultReceiverC20847n0.a
    @AnyThread
    /* JADX INFO: renamed from: a */
    public void mo130541a(int i3, @NonNull Bundle bundle) {
        this.f148252c.m130528a(bundle, (InterfaceC21162yi) null);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21091w1
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public void mo130658a(@Nullable Location location) {
        this.f148261l.m133001b().mo130658a(location);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20578d1
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public void mo130967a(@NonNull AppMetricaDeviceIDListener appMetricaDeviceIDListener) {
        a aVar = new a(appMetricaDeviceIDListener);
        this.f148262m = aVar;
        this.f148252c.m130529a(aVar, Collections.singletonList("appmetrica_device_id_hash"), this.f148254e.m131428a());
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20578d1
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public void mo130968a(DeferredDeeplinkListener deferredDeeplinkListener) {
        this.f148253d.m130175a(deferredDeeplinkListener);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20578d1
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public void mo130969a(DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        this.f148253d.m130176a(deferredDeeplinkParametersListener);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20578d1
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public void mo130970a(IIdentifierCallback iIdentifierCallback, @NonNull List<String> list) {
        this.f148252c.m130529a(iIdentifierCallback, list, this.f148254e.m131428a());
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20578d1
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public void mo130971a(@NonNull YandexMetricaConfig yandexMetricaConfig, @NonNull C21199l c21199l) {
        this.f148258i.m131779a(this.f148250a, this.f148252c).m131712a(yandexMetricaConfig, this.f148252c.m130537c());
        C20066Im c20066ImM133546b = AbstractC21193zm.m133546b(c21199l.apiKey);
        C21139xm c21139xmM133545a = AbstractC21193zm.m133545a(c21199l.apiKey);
        this.f148257h.getClass();
        if (this.f148261l != null) {
            if (c20066ImM133546b.m133570c()) {
                c20066ImM133546b.m133568c("Appmetrica already has been activated!");
                return;
            }
            return;
        }
        this.f148253d.m130174a();
        this.f148252c.m130530a(c20066ImM133546b);
        this.f148252c.m130533a(c21199l.f149435d);
        this.f148252c.m130534a(c21199l.f149433b);
        this.f148252c.m130532a(c21199l.f149434c);
        if (C20345U2.m131418a((Object) c21199l.f149434c)) {
            this.f148252c.m130536b("api");
        }
        this.f148254e.m131433b(c21199l);
        this.f148256g.m132645a(c21199l.locationTracking, c21199l.statisticsSending, (Boolean) null);
        C20983s1 c20983s1M132534a = this.f148255f.m132534a(c21199l, false, this.f148251b);
        this.f148261l = new C21010t1(c20983s1M132534a, new C20955r0(c20983s1M132534a));
        this.f148259j.m130119a(this.f148261l.m133000a());
        this.f148260k.m130454a(c20983s1M132534a);
        this.f148252c.m130540g();
        Log.i(MBridgeRevenueParamsEntity.ATTRIBUTION_PLATFORM_APP_METRICA, "Activate AppMetrica with APIKey " + C20345U2.m131405a(c21199l.apiKey));
        if (Boolean.TRUE.equals(c21199l.logs)) {
            c20066ImM133546b.m133572e();
            c21139xmM133545a.m133572e();
            C20066Im.m130544g().m133572e();
            C21139xm.m133394g().m133572e();
            return;
        }
        c20066ImM133546b.m133571d();
        c21139xmM133545a.m133571d();
        C20066Im.m130544g().m133571d();
        C21139xm.m133394g().m133571d();
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21091w1
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public void mo130665a(boolean z2) {
        this.f148261l.m133001b().mo130665a(z2);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20443Y0
    @NonNull
    @AnyThread
    /* JADX INFO: renamed from: b */
    public InterfaceC20418X0 mo130845b() {
        return this.f148255f;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21091w1
    @WorkerThread
    /* JADX INFO: renamed from: b */
    public void mo130668b(boolean z2) {
        this.f148261l.m133001b().mo130668b(z2);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20578d1
    @Nullable
    @AnyThread
    /* JADX INFO: renamed from: c */
    public String mo130972c() {
        return this.f148252c.m130535b();
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20578d1
    @WorkerThread
    /* JADX INFO: renamed from: c */
    public void mo130973c(@NonNull C19817i c19817i) {
        this.f148255f.m132535c(c19817i);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21091w1
    @WorkerThread
    /* JADX INFO: renamed from: c */
    public void mo130560c(String str, String str2) {
        this.f148261l.m133001b().mo130560c(str, str2);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20578d1
    @Nullable
    @AnyThread
    /* JADX INFO: renamed from: d */
    public C21010t1 mo130974d() {
        return this.f148261l;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21091w1
    @WorkerThread
    public void setStatisticsSending(boolean z2) {
        this.f148261l.m133001b().setStatisticsSending(z2);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21091w1
    @WorkerThread
    public void setUserProfileID(@Nullable String str) {
        this.f148261l.m133001b().setUserProfileID(str);
    }
}
