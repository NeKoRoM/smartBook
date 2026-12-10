package io.appmetrica.analytics.impl;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import androidx.annotation.AnyThread;
import androidx.annotation.WorkerThread;
import com.mbridge.msdk.out.reveue.MBridgeRevenueParamsEntity;
import io.appmetrica.analytics.AdvIdentifiersResult;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.DeferredDeeplinkListener;
import io.appmetrica.analytics.DeferredDeeplinkParametersListener;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.StartupParamsCallback;
import io.appmetrica.analytics.coreutils.internal.ApiKeyUtils;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.logger.appmetrica.internal.ImportantLogger;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.r0 */
/* JADX INFO: loaded from: classes10.dex */
public final class C24407r0 implements InterfaceC24625za {

    /* JADX INFO: renamed from: a */
    public final Context f165613a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC24599ya f165614b;

    /* JADX INFO: renamed from: c */
    public final C24291me f165615c;

    /* JADX INFO: renamed from: d */
    public final C23714Pk f165616d;

    /* JADX INFO: renamed from: e */
    public final C23345Af f165617e;

    /* JADX INFO: renamed from: f */
    public final C23755Re f165618f;

    /* JADX INFO: renamed from: g */
    public final C23372Bh f165619g;

    /* JADX INFO: renamed from: h */
    public final C23663Nh f165620h;

    /* JADX INFO: renamed from: i */
    public final C23412D7 f165621i;

    /* JADX INFO: renamed from: j */
    public final C23952Zj f165622j;

    /* JADX INFO: renamed from: k */
    public volatile C23920Yb f165623k;

    /* JADX INFO: renamed from: l */
    public final C24038d0 f165624l;

    /* JADX INFO: renamed from: m */
    public boolean f165625m;

    @WorkerThread
    public C24407r0(@NotNull Context context, @NotNull InterfaceC24599ya interfaceC24599ya) {
        this.f165613a = context;
        this.f165614b = interfaceC24599ya;
        C24291me c24291meM145686b = C24385q4.m145682i().m145686b(context);
        this.f165615c = c24291meM145686b;
        C23873Wc.m144701a();
        C24385q4 c24385q4M145682i = C24385q4.m145682i();
        c24385q4M145682i.m145694k().m145552a(new C23936Z3(context));
        C23755Re c23755ReM145791a = AbstractC24433s0.m145791a(context, AbstractC24433s0.m145787a(interfaceC24599ya.mo145226b(), this));
        this.f165618f = c23755ReM145791a;
        C23412D7 c23412d7M145691g = c24385q4M145682i.m145691g();
        this.f165621i = c23412d7M145691g;
        C23663Nh c23663NhM145789a = AbstractC24433s0.m145789a(c23755ReM145791a, context, interfaceC24599ya.getDefaultExecutor());
        this.f165620h = c23663NhM145789a;
        c23412d7M145691g.m144063a(c23663NhM145789a);
        C23714Pk c23714PkM145790a = AbstractC24433s0.m145790a(context, c23663NhM145789a, c24291meM145686b, interfaceC24599ya.mo145226b());
        this.f165616d = c23714PkM145790a;
        c23663NhM145789a.m144412a(c23714PkM145790a);
        this.f165617e = AbstractC24433s0.m145786a(c23663NhM145789a, c24291meM145686b, interfaceC24599ya.mo145226b());
        this.f165619g = AbstractC24433s0.m145788a(context, c23755ReM145791a, c23663NhM145789a, interfaceC24599ya.mo145226b(), c23714PkM145790a);
        this.f165622j = c24385q4M145682i.m145696m();
        this.f165624l = new C24038d0(c24291meM145686b);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24625za, io.appmetrica.analytics.impl.InterfaceC23728Qa
    /* JADX INFO: renamed from: a */
    public final InterfaceC23704Pa mo143988a() {
        return this.f165619g;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24625za, io.appmetrica.analytics.impl.InterfaceC23336A6
    @AnyThread
    /* JADX INFO: renamed from: a */
    public final void mo143934a(int i3, @NotNull Bundle bundle) {
        this.f165616d.m144472b(bundle, null);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24625za, io.appmetrica.analytics.impl.InterfaceC24445sc
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public final void mo144062a(@Nullable Location location) {
        m145758k().mo144062a(location);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24625za
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public final void mo145744a(@NotNull AppMetricaConfig appMetricaConfig) {
        boolean z2;
        PublicLogger orCreateMainPublicLogger = LoggerStorage.getOrCreateMainPublicLogger(appMetricaConfig.apiKey);
        boolean zM145750a = m145750a(orCreateMainPublicLogger, appMetricaConfig, new C24355p0(this, appMetricaConfig, orCreateMainPublicLogger));
        if (zM145750a || this.f165625m) {
            z2 = false;
        } else {
            m145745a(appMetricaConfig, orCreateMainPublicLogger);
            z2 = true;
        }
        if (zM145750a || z2) {
            this.f165615c.m145470a(appMetricaConfig);
        } else {
            orCreateMainPublicLogger.warning("AppMetrica SDK already has been activated", new Object[0]);
        }
        if (zM145750a) {
            ImportantLogger.INSTANCE.info(MBridgeRevenueParamsEntity.ATTRIBUTION_PLATFORM_APP_METRICA, "Activate AppMetrica with APIKey " + ApiKeyUtils.createPartialApiKey(appMetricaConfig.apiKey), new Object[0]);
        }
        if (z2) {
            ImportantLogger.INSTANCE.info(MBridgeRevenueParamsEntity.ATTRIBUTION_PLATFORM_APP_METRICA, "Upgrade AppMetrica anonymous mode to normal with APIKey " + ApiKeyUtils.createPartialApiKey(appMetricaConfig.apiKey), new Object[0]);
        }
        this.f165625m = true;
    }

    /* JADX INFO: renamed from: a */
    public final void m145745a(AppMetricaConfig appMetricaConfig, PublicLogger publicLogger) {
        Boolean bool = appMetricaConfig.logs;
        Boolean bool2 = Boolean.TRUE;
        if (bool2.equals(bool)) {
            publicLogger.setEnabled(true);
            PublicLogger.INSTANCE.getAnonymousInstance().setEnabled(true);
        } else {
            publicLogger.setEnabled(false);
            PublicLogger.INSTANCE.getAnonymousInstance().setEnabled(false);
        }
        if (((Boolean) WrapUtils.getOrDefault(appMetricaConfig.crashReporting, bool2)).booleanValue()) {
            this.f165614b.mo145228d().m145135a(this.f165613a, appMetricaConfig, this);
            this.f165614b.mo145228d().m145136b();
            publicLogger.info("Register application crash handler", new Object[0]);
        } else {
            this.f165614b.mo145228d().m145134a();
            publicLogger.info("Disable all crash handlers", new Object[0]);
        }
        if (((Boolean) WrapUtils.getOrDefault(appMetricaConfig.sessionsAutoTrackingEnabled, bool2)).booleanValue()) {
            this.f165622j.m144841a();
        } else {
            C23952Zj c23952Zj = this.f165622j;
            synchronized (c23952Zj) {
                if (c23952Zj.f164313g) {
                    c23952Zj.f164307a.m145650b(c23952Zj.f164309c, EnumC24276m.RESUMED);
                    c23952Zj.f164307a.m145650b(c23952Zj.f164310d, EnumC24276m.PAUSED);
                    c23952Zj.f164313g = false;
                }
            }
        }
        this.f165618f.m144519d(appMetricaConfig);
        C23714Pk c23714Pk = this.f165616d;
        c23714Pk.f163728e = publicLogger;
        c23714Pk.m144474b(appMetricaConfig.customHosts);
        C23714Pk c23714Pk2 = this.f165616d;
        Object obj = appMetricaConfig.additionalConfig.get("YMM_clids");
        c23714Pk2.m144469a(obj instanceof Map ? (Map) obj : null);
        String str = (String) appMetricaConfig.additionalConfig.get("YMM_distributionReferrer");
        this.f165616d.m144467a(str);
        if (str != null) {
            this.f165616d.m144473b("api");
        }
        C23663Nh c23663Nh = this.f165620h;
        Boolean bool3 = appMetricaConfig.locationTracking;
        Boolean bool4 = appMetricaConfig.dataSendingEnabled;
        if (AbstractC24168hn.m145264a(bool3)) {
            c23663Nh.f163619a.f164187b.setLocationTracking(bool3.booleanValue());
        }
        if (AbstractC24168hn.m145264a(bool4)) {
            c23663Nh.f163619a.f164187b.setDataSendingEnabled(bool4.booleanValue());
        } else {
            c23663Nh.getClass();
        }
        C23794T5 c23794t5M144584a = C23794T5.m144584a();
        C23793T4 c23793t4 = c23663Nh.f163619a;
        c23663Nh.m144413a(C23663Nh.m144410a(c23794t5M144584a, c23793t4), c23793t4, 1, null);
        this.f165616d.m144481i();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24625za
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public final void mo145746a(@NotNull DeferredDeeplinkListener deferredDeeplinkListener) {
        this.f165617e.m143950a(deferredDeeplinkListener);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24625za
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public final void mo145747a(@NotNull DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        this.f165617e.m143951a(deferredDeeplinkParametersListener);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24625za
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public final void mo145748a(@NotNull ReporterConfig reporterConfig) {
        this.f165619g.mo143989a(reporterConfig);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24625za
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public final void mo145749a(@NotNull StartupParamsCallback startupParamsCallback, @NotNull List<String> list) {
        this.f165616d.m144465a(startupParamsCallback, list, AbstractC23995bb.m144928c(this.f165618f.f163793a.getAsString("PROCESS_CFG_CLIDS")));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24625za, io.appmetrica.analytics.impl.InterfaceC24445sc
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public final void mo144064a(@NotNull String str, @NotNull String str2) {
        m145758k().mo144064a(str, str2);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24625za, io.appmetrica.analytics.impl.InterfaceC24445sc
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public final void mo144065a(boolean z2) {
        m145758k().mo144065a(z2);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m145750a(PublicLogger publicLogger, AppMetricaConfig appMetricaConfig, InterfaceC24157hc interfaceC24157hc) {
        if (this.f165623k != null) {
            interfaceC24157hc.mo145252a();
            return false;
        }
        m145745a(appMetricaConfig, publicLogger);
        this.f165617e.m143949a();
        C23872Wb c23872WbMo145252a = interfaceC24157hc.mo145252a();
        C24622z7 c24622z7 = new C24622z7(c23872WbMo145252a);
        C23920Yb c23920Yb = new C23920Yb(c23872WbMo145252a, c24622z7);
        this.f165614b.mo145227c().m144577a(c24622z7);
        this.f165623k = c23920Yb;
        C24438s5 c24438s5 = this.f165622j.f164308b;
        synchronized (c24438s5) {
            try {
                c24438s5.f165670a = c23872WbMo145252a;
                Iterator it = c24438s5.f165671b.iterator();
                while (it.hasNext()) {
                    ((InterfaceC24524vd) it.next()).consume(c23872WbMo145252a);
                }
                c24438s5.f165671b.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24625za
    @WorkerThread
    @NotNull
    /* JADX INFO: renamed from: c */
    public final InterfaceC23680Oa mo145751c(@NotNull ReporterConfig reporterConfig) {
        return this.f165619g.mo143992b(reporterConfig);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24625za, io.appmetrica.analytics.impl.InterfaceC24445sc
    @WorkerThread
    public final void clearAppEnvironment() {
        m145758k().clearAppEnvironment();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24625za
    @AnyThread
    @NotNull
    /* JADX INFO: renamed from: d */
    public final C23822U9 mo145752d() {
        return this.f165616d.m144477e();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24625za
    @WorkerThread
    /* JADX INFO: renamed from: e */
    public final void mo145753e() {
        C24038d0 c24038d0 = this.f165624l;
        AppMetricaConfig appMetricaConfigM145484f = c24038d0.f164567a.m145484f();
        if (appMetricaConfigM145484f == null) {
            C24251l0 c24251l0 = c24038d0.f164568b;
            c24251l0.getClass();
            AppMetricaConfig.Builder builderNewConfigBuilder = AppMetricaConfig.newConfigBuilder("629a824d-c717-4ba5-bc0f-3f3968554d01");
            if (c24251l0.f165242a.m144638c() && Intrinsics.m151739e(c24251l0.f165243b.f164292a, Boolean.TRUE)) {
                builderNewConfigBuilder.handleFirstActivationAsUpdate(true);
            }
            appMetricaConfigM145484f = builderNewConfigBuilder.build();
        }
        PublicLogger mainPublicOrAnonymousLogger = LoggerStorage.getMainPublicOrAnonymousLogger();
        if (m145750a(mainPublicOrAnonymousLogger, appMetricaConfigM145484f, new C24381q0(this, appMetricaConfigM145484f, mainPublicOrAnonymousLogger))) {
            ImportantLogger.INSTANCE.info(MBridgeRevenueParamsEntity.ATTRIBUTION_PLATFORM_APP_METRICA, "Activate AppMetrica in anonymous mode", new Object[0]);
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24625za
    @AnyThread
    @Nullable
    /* JADX INFO: renamed from: f */
    public final String mo145754f() {
        return this.f165616d.m144476d();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24625za
    @AnyThread
    @Nullable
    /* JADX INFO: renamed from: h */
    public final Map<String, String> mo145755h() {
        return this.f165616d.m144470b();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24625za
    @AnyThread
    @NotNull
    /* JADX INFO: renamed from: i */
    public final AdvIdentifiersResult mo145756i() {
        return this.f165616d.m144460a();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24625za
    @AnyThread
    @Nullable
    /* JADX INFO: renamed from: j */
    public final C23920Yb mo145757j() {
        return this.f165623k;
    }

    /* JADX INFO: renamed from: k */
    public final InterfaceC23464Fa m145758k() {
        C23920Yb c23920Yb = this.f165623k;
        Intrinsics.m151741g(c23920Yb);
        return c23920Yb.f164201a;
    }

    @AnyThread
    @NotNull
    /* JADX INFO: renamed from: l */
    public final C23372Bh m145759l() {
        return this.f165619g;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24625za, io.appmetrica.analytics.impl.InterfaceC24445sc
    @WorkerThread
    public final void putAppEnvironmentValue(@NotNull String str, @NotNull String str2) {
        m145758k().putAppEnvironmentValue(str, str2);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24625za, io.appmetrica.analytics.impl.InterfaceC24445sc
    @WorkerThread
    public final void setDataSendingEnabled(boolean z2) {
        m145758k().setDataSendingEnabled(z2);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24625za, io.appmetrica.analytics.impl.InterfaceC24445sc
    @WorkerThread
    public final void setUserProfileID(@Nullable String str) {
        m145758k().setUserProfileID(str);
    }
}
