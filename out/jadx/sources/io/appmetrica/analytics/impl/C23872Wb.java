package io.appmetrica.analytics.impl;

import android.app.Activity;
import android.content.Context;
import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.AnrListener;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.ExternalAttribution;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.coreutils.internal.p389io.FileUtils;
import io.appmetrica.analytics.internal.CounterConfigurationReporterType;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashClientConfig;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashClientModule;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Wb */
/* JADX INFO: loaded from: classes10.dex */
public final class C23872Wb extends AbstractC23720Q2 implements InterfaceC23464Fa {

    /* JADX INFO: renamed from: q */
    public static final C23352Am f164073q = new C23352Am(new C24498ud("Referral url"));

    /* JADX INFO: renamed from: r */
    public static final Long f164074r = Long.valueOf(TimeUnit.SECONDS.toMillis(1));

    /* JADX INFO: renamed from: o */
    public final C24130gc f164075o;

    /* JADX INFO: renamed from: p */
    public final C23896Xb f164076p;

    public C23872Wb(C24130gc c24130gc) {
        super(c24130gc.m145206b(), c24130gc.m145213i(), c24130gc.m145212h(), c24130gc.m145208d(), c24130gc.m145210f(), c24130gc.m145214j(), c24130gc.m145211g(), c24130gc.m145207c(), c24130gc.m145204a(), c24130gc.m145209e());
        this.f164075o = c24130gc;
        this.f164076p = new C23896Xb(this);
        m144700m();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23464Fa
    /* JADX INFO: renamed from: a */
    public final void mo144152a(@Nullable Activity activity) {
        if (this.f164075o.f164881h.m145741a(activity, EnumC24380q.RESUMED)) {
            this.f163742c.info("Resume session", new Object[0]);
            m144487d(activity != null ? activity.getClass().getSimpleName() : null);
            C24093f2 c24093f2 = this.f164075o.f164879f;
            synchronized (c24093f2) {
                for (C24066e2 c24066e2 : c24093f2.f164765a) {
                    if (c24066e2.f164633d) {
                        c24066e2.f164633d = false;
                        c24066e2.f164631b.remove(c24066e2.f164634e);
                        C23872Wb c23872Wb = c24066e2.f164630a.f163953a;
                        c23872Wb.f163747h.f163621c.m144448b(c23872Wb.f163741b.f164186a);
                    }
                }
            }
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23464Fa, io.appmetrica.analytics.impl.InterfaceC24445sc
    /* JADX INFO: renamed from: a */
    public final void mo144062a(@Nullable Location location) {
        this.f163741b.f164187b.setManualLocation(location);
        this.f163742c.info("Set location: %s", location);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23464Fa
    /* JADX INFO: renamed from: a */
    public final void mo144153a(@NonNull AnrListener anrListener) {
        this.f164076p.m144726a(anrListener);
    }

    /* JADX INFO: renamed from: a */
    public final void m144699a(AppMetricaConfig appMetricaConfig, boolean z2) {
        if (z2) {
            clearAppEnvironment();
        }
        m144484a(appMetricaConfig.appEnvironment);
        m144485b(appMetricaConfig.errorEnvironment);
        Boolean bool = (Boolean) WrapUtils.getOrDefault(appMetricaConfig.nativeCrashReporting, Boolean.TRUE);
        boolean zBooleanValue = bool.booleanValue();
        this.f163742c.info("native crash reporting enabled: %b", bool);
        if (zBooleanValue) {
            C24077ed c24077ed = this.f164075o.f164876c;
            Context context = this.f163740a;
            c24077ed.f164706d = new C24563x0(this.f163741b.f164187b.getApiKey(), c24077ed.f164703a.f163793a.getAsString("PROCESS_CFG_PACKAGE_NAME"), CounterConfigurationReporterType.MAIN, c24077ed.f164703a.f163793a.getAsInteger("PROCESS_CFG_PROCESS_ID").intValue(), c24077ed.f164703a.f163793a.getAsString("PROCESS_CFG_PROCESS_SESSION_ID"), this.f163741b.m144790d());
            File nativeCrashDirectory = FileUtils.getNativeCrashDirectory(context);
            C24563x0 c24563x0 = null;
            String absolutePath = nativeCrashDirectory != null ? nativeCrashDirectory.getAbsolutePath() : null;
            if (absolutePath != null) {
                NativeCrashClientModule nativeCrashClientModule = c24077ed.f164704b;
                C24589y0 c24589y0 = c24077ed.f164705c;
                C24563x0 c24563x1 = c24077ed.f164706d;
                if (c24563x1 == null) {
                    Intrinsics.m151734B("nativeCrashMetadata");
                } else {
                    c24563x0 = c24563x1;
                }
                c24589y0.getClass();
                nativeCrashClientModule.initHandling(context, new NativeCrashClientConfig(absolutePath, C24589y0.m145970a(c24563x0)));
            }
        }
        C23896Xb c23896Xb = this.f164076p;
        synchronized (c23896Xb) {
            try {
                Integer num = appMetricaConfig.anrMonitoringTimeout;
                c23896Xb.f164126a = num != null ? num.intValue() : 5;
                Boolean bool2 = appMetricaConfig.anrMonitoring;
                if (bool2 == null) {
                    bool2 = Boolean.FALSE;
                }
                if (bool2.booleanValue()) {
                    c23896Xb.f164127b.m145051a(c23896Xb.f164126a);
                } else {
                    c23896Xb.f164127b.m145052b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23464Fa
    /* JADX INFO: renamed from: a */
    public final void mo144154a(@NonNull ExternalAttribution externalAttribution) {
        this.f163742c.info("External attribution received: %s", externalAttribution);
        C23663Nh c23663Nh = this.f163747h;
        byte[] bytes = externalAttribution.toBytes();
        PublicLogger publicLogger = this.f163742c;
        Set set = AbstractC24442s9.f165690a;
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
        C23988b4 c23988b4 = new C23988b4(bytes, "", 42, publicLogger);
        C23925Yg c23925Yg = this.f163741b;
        c23663Nh.getClass();
        c23663Nh.m144413a(C23663Nh.m144410a(c23988b4, c23925Yg), c23925Yg, 1, null);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23464Fa
    /* JADX INFO: renamed from: a */
    public final void mo144155a(@NonNull C23403Cn c23403Cn) {
        PublicLogger publicLogger = this.f163742c;
        synchronized (c23403Cn) {
            c23403Cn.f163077b = publicLogger;
        }
        Iterator it = c23403Cn.f163076a.iterator();
        while (it.hasNext()) {
            ((Consumer) it.next()).consume(publicLogger);
        }
        c23403Cn.f163076a.clear();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23464Fa
    /* JADX INFO: renamed from: a */
    public final void mo144156a(@NonNull EnumC24328o enumC24328o) {
        if (enumC24328o == EnumC24328o.f165440b) {
            this.f163742c.info("Enable activity auto tracking", new Object[0]);
            return;
        }
        this.f163742c.warning("Could not enable activity auto tracking. " + enumC24328o.f165444a, new Object[0]);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC23720Q2, io.appmetrica.analytics.impl.InterfaceC23464Fa, io.appmetrica.analytics.impl.InterfaceC24445sc
    /* JADX INFO: renamed from: a */
    public final void mo144064a(String str, String str2) {
        super.mo144064a(str, str2);
        C24077ed c24077ed = this.f164075o.f164876c;
        String strM144790d = this.f163741b.m144790d();
        C24563x0 c24563x0 = c24077ed.f164706d;
        if (c24563x0 != null) {
            C24563x0 c24563x1 = new C24563x0(c24563x0.f165926a, c24563x0.f165927b, c24563x0.f165928c, c24563x0.f165929d, c24563x0.f165930e, strM144790d);
            c24077ed.f164706d = c24563x1;
            NativeCrashClientModule nativeCrashClientModule = c24077ed.f164704b;
            c24077ed.f164705c.getClass();
            nativeCrashClientModule.updateAppMetricaMetadata(C24589y0.m145970a(c24563x1));
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23464Fa
    /* JADX INFO: renamed from: a */
    public final void mo144157a(@NonNull String str, boolean z2) {
        this.f163742c.info("App opened via deeplink: " + WrapUtils.wrapToTag(str), new Object[0]);
        C23663Nh c23663Nh = this.f163747h;
        PublicLogger publicLogger = this.f163742c;
        Set set = AbstractC24442s9.f165690a;
        HashMap map = new HashMap();
        map.put("type", "open");
        map.put("link", str);
        map.put("auto", Boolean.valueOf(z2));
        String strM144926b = AbstractC23995bb.m144926b(map);
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
        C23988b4 c23988b4 = new C23988b4(strM144926b, "", 8208, 0, publicLogger);
        C23925Yg c23925Yg = this.f163741b;
        c23663Nh.getClass();
        c23663Nh.m144413a(C23663Nh.m144410a(c23988b4, c23925Yg), c23925Yg, 1, null);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23464Fa, io.appmetrica.analytics.impl.InterfaceC24445sc
    /* JADX INFO: renamed from: a */
    public final void mo144065a(boolean z2) {
        this.f163741b.f164187b.setLocationTracking(z2);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23464Fa
    /* JADX INFO: renamed from: b */
    public final void mo144158b(@Nullable Activity activity) {
        if (this.f164075o.f164881h.m145741a(activity, EnumC24380q.PAUSED)) {
            this.f163742c.info("Pause session", new Object[0]);
            m144486c(activity != null ? activity.getClass().getSimpleName() : null);
            C24093f2 c24093f2 = this.f164075o.f164879f;
            synchronized (c24093f2) {
                for (C24066e2 c24066e2 : c24093f2.f164765a) {
                    if (!c24066e2.f164633d) {
                        c24066e2.f164633d = true;
                        c24066e2.f164631b.executeDelayed(c24066e2.f164634e, c24066e2.f164632c);
                    }
                }
            }
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23464Fa
    /* JADX INFO: renamed from: b */
    public final void mo144159b(@NonNull String str) {
        f164073q.mo143960a(str);
        C23663Nh c23663Nh = this.f163747h;
        PublicLogger publicLogger = this.f163742c;
        Set set = AbstractC24442s9.f165690a;
        HashMap map = new HashMap();
        map.put("type", "referral");
        map.put("link", str);
        map.put("auto", Boolean.FALSE);
        String strM144926b = AbstractC23995bb.m144926b(map);
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
        C23988b4 c23988b4 = new C23988b4(strM144926b, "", 8208, 0, publicLogger);
        C23925Yg c23925Yg = this.f163741b;
        c23663Nh.getClass();
        c23663Nh.m144413a(C23663Nh.m144410a(c23988b4, c23925Yg), c23925Yg, 1, null);
        this.f163742c.info("Referral URL received: " + WrapUtils.wrapToTag(str), new Object[0]);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23464Fa
    /* JADX INFO: renamed from: c */
    public final void mo144160c() {
        C23896Xb c23896Xb = this.f164076p;
        synchronized (c23896Xb) {
            c23896Xb.f164127b.m145051a(c23896Xb.f164126a);
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23464Fa
    /* JADX INFO: renamed from: g */
    public final List<String> mo144161g() {
        return this.f163741b.f164186a.m144514b();
    }

    @Override // io.appmetrica.analytics.impl.AbstractC23720Q2
    /* JADX INFO: renamed from: k */
    public final String mo144488k() {
        return "[MainReporter]";
    }

    @Override // io.appmetrica.analytics.impl.AbstractC23720Q2
    /* JADX INFO: renamed from: l */
    public final void mo144489l() {
        super.mo144489l();
        C24385q4.m145682i().m145694k().m145554b();
    }

    /* JADX INFO: renamed from: m */
    public final void m144700m() {
        C23663Nh c23663Nh = this.f163747h;
        c23663Nh.f163621c.m144446a(this.f163741b.f164186a);
        C24093f2 c24093f2 = this.f164075o.f164879f;
        C23848Vb c23848Vb = new C23848Vb(this);
        long jLongValue = f164074r.longValue();
        synchronized (c24093f2) {
            c24093f2.m145112a(c23848Vb, jLongValue);
        }
    }
}
