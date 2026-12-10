package com.yandex.metrica.impl.p356ob;

import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.C21199l;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.u0 */
/* JADX INFO: loaded from: classes11.dex */
public class C21036u0 implements InterfaceC21091w1 {

    /* JADX INFO: renamed from: a */
    private Location f148831a;

    /* JADX INFO: renamed from: b */
    private Boolean f148832b;

    /* JADX INFO: renamed from: c */
    private Boolean f148833c;

    /* JADX INFO: renamed from: d */
    private Boolean f148834d;

    /* JADX INFO: renamed from: e */
    private Map<String, String> f148835e = new LinkedHashMap();

    /* JADX INFO: renamed from: f */
    private Map<String, String> f148836f = new LinkedHashMap();

    /* JADX INFO: renamed from: g */
    @Nullable
    private String f148837g;

    /* JADX INFO: renamed from: h */
    private boolean f148838h;

    /* JADX INFO: renamed from: i */
    private C20849n2 f148839i;

    /* JADX INFO: renamed from: a */
    private void m133077a(@Nullable Map<String, String> map, @NonNull C21199l.b bVar) {
        if (C20345U2.m131424b(map)) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            bVar.m133613g(entry.getKey(), entry.getValue());
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m133078a(Object obj) {
        return obj == null;
    }

    /* JADX INFO: renamed from: b */
    private void m133079b() {
        C20849n2 c20849n2 = this.f148839i;
        if (c20849n2 != null) {
            c20849n2.m132645a(this.f148832b, this.f148834d, this.f148833c);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m133080b(@Nullable Map<String, String> map, @NonNull C21199l.b bVar) {
        if (C20345U2.m131424b(map)) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            bVar.m133621o(entry.getKey(), entry.getValue());
        }
    }

    /* JADX INFO: renamed from: a */
    public C21199l m133081a(C21199l c21199l) {
        if (this.f148838h) {
            return c21199l;
        }
        C21199l.b bVarM133587b = C21199l.m133587b(c21199l.apiKey);
        bVarM133587b.m133615i(c21199l.f149433b, c21199l.f149440i);
        bVarM133587b.m133620n(c21199l.f149432a);
        bVarM133587b.m133610d(c21199l.preloadInfo);
        bVarM133587b.m133609c(c21199l.location);
        if (C20345U2.m131418a((Object) c21199l.f149435d)) {
            bVarM133587b.m133614h(c21199l.f149435d);
        }
        if (C20345U2.m131418a((Object) c21199l.appVersion)) {
            bVarM133587b.m133612f(c21199l.appVersion);
        }
        if (C20345U2.m131418a(c21199l.f149437f)) {
            bVarM133587b.m133619m(c21199l.f149437f.intValue());
        }
        if (C20345U2.m131418a(c21199l.f149436e)) {
            bVarM133587b.m133608b(c21199l.f149436e.intValue());
        }
        if (C20345U2.m131418a(c21199l.f149438g)) {
            bVarM133587b.m133623r(c21199l.f149438g.intValue());
        }
        if (C20345U2.m131418a(c21199l.logs) && c21199l.logs.booleanValue()) {
            bVarM133587b.m133618l();
        }
        if (C20345U2.m131418a(c21199l.sessionTimeout)) {
            bVarM133587b.m133628z(c21199l.sessionTimeout.intValue());
        }
        if (C20345U2.m131418a(c21199l.crashReporting)) {
            bVarM133587b.m133627w(c21199l.crashReporting.booleanValue());
        }
        if (C20345U2.m131418a(c21199l.nativeCrashReporting)) {
            bVarM133587b.m133603B(c21199l.nativeCrashReporting.booleanValue());
        }
        if (C20345U2.m131418a(c21199l.locationTracking)) {
            bVarM133587b.m133602A(c21199l.locationTracking.booleanValue());
        }
        if (C20345U2.m131418a((Object) c21199l.f149434c)) {
            bVarM133587b.f149449f = c21199l.f149434c;
        }
        if (C20345U2.m131418a(c21199l.firstActivationAsUpdate)) {
            bVarM133587b.m133616j(c21199l.firstActivationAsUpdate.booleanValue());
        }
        if (C20345U2.m131418a(c21199l.statisticsSending)) {
            bVarM133587b.m133607J(c21199l.statisticsSending.booleanValue());
        }
        if (C20345U2.m131418a(c21199l.f149442k)) {
            bVarM133587b.m133622p(c21199l.f149442k.booleanValue());
        }
        if (C20345U2.m131418a(c21199l.maxReportsInDatabaseCount)) {
            bVarM133587b.m133626v(c21199l.maxReportsInDatabaseCount.intValue());
        }
        if (C20345U2.m131418a(c21199l.f149443l)) {
            bVarM133587b.m133611e(c21199l.f149443l);
        }
        if (C20345U2.m131418a((Object) c21199l.userProfileID)) {
            bVarM133587b.m133624s(c21199l.userProfileID);
        }
        if (C20345U2.m131418a(c21199l.revenueAutoTrackingEnabled)) {
            bVarM133587b.m133605F(c21199l.revenueAutoTrackingEnabled.booleanValue());
        }
        if (C20345U2.m131418a(c21199l.appOpenTrackingEnabled)) {
            bVarM133587b.m133625t(c21199l.appOpenTrackingEnabled.booleanValue());
        }
        m133077a(this.f148835e, bVarM133587b);
        m133077a(c21199l.f149439h, bVarM133587b);
        m133080b(this.f148836f, bVarM133587b);
        m133080b(c21199l.errorEnvironment, bVarM133587b);
        Boolean bool = this.f148832b;
        if (m133078a(c21199l.locationTracking) && C20345U2.m131418a(bool)) {
            bVarM133587b.m133602A(bool.booleanValue());
        }
        Location location = this.f148831a;
        if (m133078a((Object) c21199l.location) && C20345U2.m131418a(location)) {
            bVarM133587b.m133609c(location);
        }
        Boolean bool2 = this.f148834d;
        if (m133078a(c21199l.statisticsSending) && C20345U2.m131418a(bool2)) {
            bVarM133587b.m133607J(bool2.booleanValue());
        }
        if (!C20345U2.m131418a((Object) c21199l.userProfileID) && C20345U2.m131418a((Object) this.f148837g)) {
            bVarM133587b.m133624s(this.f148837g);
        }
        this.f148838h = true;
        this.f148831a = null;
        this.f148832b = null;
        this.f148834d = null;
        this.f148835e.clear();
        this.f148836f.clear();
        this.f148837g = null;
        return bVarM133587b.m133617k();
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21091w1
    /* JADX INFO: renamed from: a */
    public void mo130658a(@Nullable Location location) {
        this.f148831a = location;
    }

    /* JADX INFO: renamed from: a */
    public void m133082a(C20849n2 c20849n2) {
        this.f148839i = c20849n2;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21091w1
    /* JADX INFO: renamed from: a */
    public void mo130665a(boolean z2) {
        this.f148833c = Boolean.valueOf(z2);
        m133079b();
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21091w1
    /* JADX INFO: renamed from: b */
    public void mo130668b(boolean z2) {
        this.f148832b = Boolean.valueOf(z2);
        m133079b();
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21091w1
    /* JADX INFO: renamed from: c */
    public void mo130560c(String str, String str2) {
        this.f148836f.put(str, str2);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21091w1
    public void setStatisticsSending(boolean z2) {
        this.f148834d = Boolean.valueOf(z2);
        m133079b();
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21091w1
    public void setUserProfileID(@Nullable String str) {
        this.f148837g = str;
    }
}
