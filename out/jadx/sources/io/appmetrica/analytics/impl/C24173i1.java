package io.appmetrica.analytics.impl;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.out.reveue.MBridgeRevenueParamsEntity;
import io.appmetrica.analytics.AdRevenue;
import io.appmetrica.analytics.AnrListener;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.DeferredDeeplinkListener;
import io.appmetrica.analytics.DeferredDeeplinkParametersListener;
import io.appmetrica.analytics.ExternalAttribution;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.Revenue;
import io.appmetrica.analytics.StartupParamsCallback;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.internal.IdentifiersResult;
import io.appmetrica.analytics.internal.p390js.AppMetricaInitializerJsInterface;
import io.appmetrica.analytics.internal.p390js.AppMetricaJsInterface;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdRevenueProcessor;
import io.appmetrica.analytics.profile.UserProfile;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.i1 */
/* JADX INFO: loaded from: classes12.dex */
public final class C24173i1 {

    /* JADX INFO: renamed from: a */
    public final C24329o0 f165001a;

    /* JADX INFO: renamed from: b */
    public final C23403Cn f165002b;

    /* JADX INFO: renamed from: c */
    public final C23495Gh f165003c;

    /* JADX INFO: renamed from: d */
    public final C23412D7 f165004d;

    /* JADX INFO: renamed from: e */
    public final C24192ik f165005e;

    /* JADX INFO: renamed from: f */
    public final C23504H2 f165006f;

    /* JADX INFO: renamed from: g */
    public final C24086em f165007g;

    /* JADX INFO: renamed from: h */
    public final C23952Zj f165008h;

    public C24173i1() {
        this(C24385q4.m145682i().m145687c(), new C23403Cn());
    }

    public C24173i1(C24329o0 c24329o0, C23403Cn c23403Cn) {
        this(c24329o0, new C23504H2(c24329o0), new C24192ik(c24329o0), c23403Cn, new C24086em(c24329o0, c23403Cn), C23495Gh.m144199a(), C24385q4.m145682i().m145691g(), C24385q4.m145682i().m145696m());
    }

    public C24173i1(C24329o0 c24329o0, C23504H2 c23504h2, C24192ik c24192ik, C23403Cn c23403Cn, C24086em c24086em, C23495Gh c23495Gh, C23412D7 c23412d7, C23952Zj c23952Zj) {
        this.f165001a = c24329o0;
        this.f165002b = c23403Cn;
        this.f165003c = c23495Gh;
        this.f165004d = c23412d7;
        this.f165006f = c23504h2;
        this.f165007g = c24086em;
        this.f165005e = c24192ik;
        this.f165008h = c23952Zj;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC23464Fa m145271a(C24173i1 c24173i1) {
        return c24173i1.m145310d().f164201a;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m145272a(Object[] objArr) {
        ModuleAdRevenueProcessor moduleAdRevenueProcessorM145550a = C24385q4.m145682i().m145694k().m145550a();
        if (moduleAdRevenueProcessorM145550a != null) {
            moduleAdRevenueProcessorM145550a.process(objArr);
        }
    }

    /* JADX INFO: renamed from: c */
    public static IHandlerExecutor m145273c() {
        return C24385q4.m145682i().f165552c.m145160a();
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC23680Oa m145274a(@NonNull Context context, @NonNull String str) {
        C23504H2 c23504h2 = this.f165006f;
        c23504h2.f163311f.mo143960a(context);
        c23504h2.f163316k.mo143960a(str);
        C24086em c24086em = this.f165007g;
        c24086em.f164754e.m144243a(context.getApplicationContext());
        return this.f165003c.m144200a(context.getApplicationContext(), str);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final IdentifiersResult m145275a(@NonNull Context context) {
        this.f165006f.f163321p.mo143960a(context);
        C24086em c24086em = this.f165007g;
        Context applicationContext = context.getApplicationContext();
        c24086em.f164754e.m144243a(applicationContext);
        c24086em.f164755f.m144832a(applicationContext);
        return C24385q4.m145682i().m145683a(context.getApplicationContext()).m144785a();
    }

    /* JADX INFO: renamed from: a */
    public final void m145276a() {
        this.f165006f.getClass();
        this.f165007g.getClass();
        IHandlerExecutor iHandlerExecutorM145273c = m145273c();
        ((C24546w9) iHandlerExecutorM145273c).f165900b.post(new RunnableC23861W0(this));
    }

    /* JADX INFO: renamed from: a */
    public final void m145277a(@Nullable Activity activity) {
        this.f165006f.f163306a.mo143960a(null);
        this.f165007g.getClass();
        IHandlerExecutor iHandlerExecutorM145273c = m145273c();
        ((C24546w9) iHandlerExecutorM145273c).f165900b.post(new RunnableC23985b1(this, activity));
    }

    /* JADX INFO: renamed from: a */
    public final void m145278a(@NonNull Application application) {
        this.f165006f.f163310e.mo143960a(application);
        this.f165007g.f164752c.m145646a(application);
        IHandlerExecutor iHandlerExecutorM145273c = m145273c();
        ((C24546w9) iHandlerExecutorM145273c).f165900b.post(new Runnable() { // from class: io.appmetrica.analytics.impl.yo
            @Override // java.lang.Runnable
            public final void run() {
                this.f166040b.m145313e();
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m145279a(@NonNull final Context context, @NonNull final AppMetricaConfig appMetricaConfig) {
        C23504H2 c23504h2 = this.f165006f;
        c23504h2.f163311f.mo143960a(context);
        c23504h2.f163307b.mo143960a(appMetricaConfig);
        C24086em c24086em = this.f165007g;
        Context applicationContext = context.getApplicationContext();
        c24086em.f164754e.m144243a(applicationContext);
        PublicLogger orCreatePublicLogger = LoggerStorage.getOrCreatePublicLogger(appMetricaConfig.apiKey);
        if (((Boolean) WrapUtils.getOrDefault(appMetricaConfig.sessionsAutoTrackingEnabled, Boolean.TRUE)).booleanValue()) {
            orCreatePublicLogger.info("Session auto tracking enabled", new Object[0]);
            c24086em.f164753d.m144841a();
        } else {
            orCreatePublicLogger.info("Session auto tracking disabled", new Object[0]);
        }
        c24086em.f164750a.getClass();
        C24303n0 c24303n0M145517a = C24303n0.m145517a(applicationContext, true);
        c24303n0M145517a.f165368d.mo145225a(appMetricaConfig, c24303n0M145517a);
        IHandlerExecutor iHandlerExecutorM145273c = m145273c();
        ((C24546w9) iHandlerExecutorM145273c).f165900b.post(new Runnable() { // from class: io.appmetrica.analytics.impl.xo
            @Override // java.lang.Runnable
            public final void run() {
                this.f165972b.m145302b(context, appMetricaConfig);
            }
        });
        this.f165001a.getClass();
        synchronized (C24303n0.class) {
            C24303n0.f165364f = true;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m145280a(@NonNull Context context, @NonNull ReporterConfig reporterConfig) {
        C23504H2 c23504h2 = this.f165006f;
        c23504h2.f163311f.mo143960a(context);
        c23504h2.f163313h.mo143960a(reporterConfig);
        C24086em c24086em = this.f165007g;
        c24086em.f164754e.m144243a(context.getApplicationContext());
        C23495Gh c23495Gh = this.f165003c;
        Context applicationContext = context.getApplicationContext();
        if (((C24606yh) c23495Gh.f163281a.get(reporterConfig.apiKey)) == null) {
            synchronized (c23495Gh.f163281a) {
                try {
                    if (((C24606yh) c23495Gh.f163281a.get(reporterConfig.apiKey)) == null) {
                        String str = reporterConfig.apiKey;
                        IHandlerExecutor iHandlerExecutorM145160a = C24385q4.m145682i().f165552c.m145160a();
                        c23495Gh.f163282b.getClass();
                        if (C24303n0.f165363e == null) {
                            ((C24546w9) iHandlerExecutorM145160a).f165900b.post(new RunnableC23447Eh(c23495Gh, applicationContext));
                        }
                        C24606yh c24606yh = new C24606yh(applicationContext.getApplicationContext(), str, new C24329o0());
                        c23495Gh.f163281a.put(str, c24606yh);
                        c24606yh.m145975a(reporterConfig);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m145281a(@NonNull Context context, @NonNull StartupParamsCallback startupParamsCallback, @NonNull List<String> list) {
        C23504H2 c23504h2 = this.f165006f;
        c23504h2.f163311f.mo143960a(context);
        c23504h2.f163321p.mo143960a(startupParamsCallback);
        C24086em c24086em = this.f165007g;
        c24086em.f164754e.m144243a(context.getApplicationContext());
        IHandlerExecutor iHandlerExecutorM145273c = m145273c();
        ((C24546w9) iHandlerExecutorM145273c).f165900b.post(new RunnableC23909Y0(this, context, startupParamsCallback, list));
    }

    /* JADX INFO: renamed from: a */
    public final void m145282a(@NonNull Intent intent) {
        C23504H2 c23504h2 = this.f165006f;
        c23504h2.f163306a.mo143960a(null);
        c23504h2.f163309d.mo143960a(intent);
        this.f165007g.getClass();
        IHandlerExecutor iHandlerExecutorM145273c = m145273c();
        ((C24546w9) iHandlerExecutorM145273c).f165900b.post(new RunnableC23430E0(this, intent));
    }

    /* JADX INFO: renamed from: a */
    public final void m145283a(@Nullable Location location) {
        this.f165006f.getClass();
        this.f165007g.getClass();
        IHandlerExecutor iHandlerExecutorM145273c = m145273c();
        ((C24546w9) iHandlerExecutorM145273c).f165900b.post(new RunnableC23478G0(this, location));
    }

    /* JADX INFO: renamed from: a */
    public final void m145284a(@NonNull WebView webView) {
        C23504H2 c23504h2 = this.f165006f;
        c23504h2.f163306a.mo143960a(null);
        c23504h2.f163318m.mo143960a(webView);
        C23403Cn c23403Cn = this.f165007g.f164751b;
        c23403Cn.getClass();
        try {
            if (webView.getSettings().getJavaScriptEnabled()) {
                webView.addJavascriptInterface(new AppMetricaJsInterface(this), MBridgeRevenueParamsEntity.ATTRIBUTION_PLATFORM_APP_METRICA);
                webView.addJavascriptInterface(new AppMetricaInitializerJsInterface(this), "AppMetricaInitializer");
                C24638zn c24638zn = new C24638zn();
                synchronized (c23403Cn) {
                    try {
                        PublicLogger publicLogger = c23403Cn.f163077b;
                        if (publicLogger == null) {
                            c23403Cn.f163076a.add(c24638zn);
                        } else {
                            c24638zn.consume(publicLogger);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else {
                c23403Cn.m144053a(new C23353An());
            }
        } catch (Throwable th2) {
            c23403Cn.m144053a(new C23378Bn(th2));
        }
        IHandlerExecutor iHandlerExecutorM145273c = m145273c();
        ((C24546w9) iHandlerExecutorM145273c).f165900b.post(new RunnableC23765S0(this));
    }

    /* JADX INFO: renamed from: a */
    public final void m145285a(@NonNull AdRevenue adRevenue) {
        C23504H2 c23504h2 = this.f165006f;
        c23504h2.f163306a.mo143960a(null);
        c23504h2.f163330y.mo143960a(adRevenue);
        this.f165007g.getClass();
        IHandlerExecutor iHandlerExecutorM145273c = m145273c();
        ((C24546w9) iHandlerExecutorM145273c).f165900b.post(new RunnableC23646N0(this, adRevenue));
    }

    /* JADX INFO: renamed from: a */
    public final void m145286a(@NonNull AnrListener anrListener) {
        C23504H2 c23504h2 = this.f165006f;
        c23504h2.f163306a.mo143960a(null);
        c23504h2.f163322q.mo143960a(anrListener);
        this.f165007g.getClass();
        IHandlerExecutor iHandlerExecutorM145273c = m145273c();
        ((C24546w9) iHandlerExecutorM145273c).f165900b.post(new RunnableC23933Z0(this, anrListener));
    }

    /* JADX INFO: renamed from: a */
    public final void m145287a(@NonNull DeferredDeeplinkListener deferredDeeplinkListener) {
        C23504H2 c23504h2 = this.f165006f;
        c23504h2.f163306a.mo143960a(null);
        c23504h2.f163312g.mo143960a(deferredDeeplinkListener);
        this.f165007g.getClass();
        IHandlerExecutor iHandlerExecutorM145273c = m145273c();
        ((C24546w9) iHandlerExecutorM145273c).f165900b.post(new RunnableC23718Q0(this, deferredDeeplinkListener));
    }

    /* JADX INFO: renamed from: a */
    public final void m145288a(@NonNull DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        C23504H2 c23504h2 = this.f165006f;
        c23504h2.f163306a.mo143960a(null);
        c23504h2.f163312g.mo143960a(deferredDeeplinkParametersListener);
        this.f165007g.getClass();
        IHandlerExecutor iHandlerExecutorM145273c = m145273c();
        ((C24546w9) iHandlerExecutorM145273c).f165900b.post(new RunnableC23694P0(this, deferredDeeplinkParametersListener));
    }

    /* JADX INFO: renamed from: a */
    public final void m145289a(@NonNull ExternalAttribution externalAttribution) {
        C23504H2 c23504h2 = this.f165006f;
        c23504h2.f163306a.mo143960a(null);
        c23504h2.f163323r.mo143960a(externalAttribution);
        this.f165007g.getClass();
        IHandlerExecutor iHandlerExecutorM145273c = m145273c();
        ((C24546w9) iHandlerExecutorM145273c).f165900b.post(new RunnableC23958a1(this, externalAttribution));
    }

    /* JADX INFO: renamed from: a */
    public final void m145290a(@NonNull Revenue revenue) {
        C23504H2 c23504h2 = this.f165006f;
        c23504h2.f163306a.mo143960a(null);
        c23504h2.f163329x.mo143960a(revenue);
        this.f165007g.getClass();
        IHandlerExecutor iHandlerExecutorM145273c = m145273c();
        ((C24546w9) iHandlerExecutorM145273c).f165900b.post(new RunnableC23598L0(this, revenue));
    }

    /* JADX INFO: renamed from: a */
    public final void m145291a(@NonNull ECommerceEvent eCommerceEvent) {
        C23504H2 c23504h2 = this.f165006f;
        c23504h2.f163306a.mo143960a(null);
        c23504h2.f163331z.mo143960a(eCommerceEvent);
        this.f165007g.getClass();
        IHandlerExecutor iHandlerExecutorM145273c = m145273c();
        ((C24546w9) iHandlerExecutorM145273c).f165900b.post(new RunnableC23670O0(this, eCommerceEvent));
    }

    /* JADX INFO: renamed from: a */
    public final void m145292a(@NonNull UserProfile userProfile) {
        C23504H2 c23504h2 = this.f165006f;
        c23504h2.f163306a.mo143960a(null);
        c23504h2.f163328w.mo143960a(userProfile);
        this.f165007g.getClass();
        IHandlerExecutor iHandlerExecutorM145273c = m145273c();
        ((C24546w9) iHandlerExecutorM145273c).f165900b.post(new RunnableC23574K0(this, userProfile));
    }

    /* JADX INFO: renamed from: a */
    public final void m145293a(@NonNull String str) {
        C23504H2 c23504h2 = this.f165006f;
        c23504h2.f163306a.mo143960a(null);
        c23504h2.f163314i.mo143960a(str);
        this.f165007g.getClass();
        IHandlerExecutor iHandlerExecutorM145273c = m145273c();
        ((C24546w9) iHandlerExecutorM145273c).f165900b.post(new RunnableC23405D0(this, str));
    }

    /* JADX INFO: renamed from: a */
    public final void m145294a(@NonNull String str, @Nullable String str2) {
        this.f165006f.getClass();
        this.f165007g.getClass();
        IHandlerExecutor iHandlerExecutorM145273c = m145273c();
        ((C24546w9) iHandlerExecutorM145273c).f165900b.post(new RunnableC23837V0(this, str, str2));
    }

    /* JADX INFO: renamed from: a */
    public final void m145295a(@NonNull String str, @Nullable String str2, @Nullable Throwable th) {
        C23504H2 c23504h2 = this.f165006f;
        c23504h2.f163306a.mo143960a(null);
        c23504h2.f163326u.mo143960a(str);
        this.f165007g.getClass();
        IHandlerExecutor iHandlerExecutorM145273c = m145273c();
        ((C24546w9) iHandlerExecutorM145273c).f165900b.post(new RunnableC24119g1(this, str, str2, th));
    }

    /* JADX INFO: renamed from: a */
    public final void m145296a(@NonNull String str, @Nullable Throwable th) {
        C23504H2 c23504h2 = this.f165006f;
        c23504h2.f163306a.mo143960a(null);
        c23504h2.f163325t.mo143960a(str);
        this.f165007g.getClass();
        if (th == null) {
            th = new C23671O1();
            th.fillInStackTrace();
        }
        IHandlerExecutor iHandlerExecutorM145273c = m145273c();
        ((C24546w9) iHandlerExecutorM145273c).f165900b.post(new RunnableC24092f1(this, str, th));
    }

    /* JADX INFO: renamed from: a */
    public final void m145297a(@NonNull String str, @Nullable Map<String, Object> map) {
        C23504H2 c23504h2 = this.f165006f;
        c23504h2.f163306a.mo143960a(null);
        c23504h2.f163324s.mo143960a(str);
        this.f165007g.getClass();
        List listFromMap = CollectionUtils.getListFromMap(map);
        IHandlerExecutor iHandlerExecutorM145273c = m145273c();
        ((C24546w9) iHandlerExecutorM145273c).f165900b.post(new RunnableC24065e1(this, str, listFromMap));
    }

    /* JADX INFO: renamed from: a */
    public final void m145298a(@NonNull Throwable th) {
        C23504H2 c23504h2 = this.f165006f;
        c23504h2.f163306a.mo143960a(null);
        c23504h2.f163327v.mo143960a(th);
        this.f165007g.getClass();
        IHandlerExecutor iHandlerExecutorM145273c = m145273c();
        ((C24546w9) iHandlerExecutorM145273c).f165900b.post(new RunnableC24146h1(this, th));
    }

    /* JADX INFO: renamed from: a */
    public final void m145299a(boolean z2) {
        this.f165006f.getClass();
        this.f165007g.getClass();
        IHandlerExecutor iHandlerExecutorM145273c = m145273c();
        ((C24546w9) iHandlerExecutorM145273c).f165900b.post(new RunnableC23526I0(this, z2));
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final String m145300b() {
        this.f165001a.getClass();
        C24303n0 c24303n0 = C24303n0.f165363e;
        if (c24303n0 == null) {
            return null;
        }
        return c24303n0.m145544k().mo145754f();
    }

    /* JADX INFO: renamed from: b */
    public final void m145301b(@NonNull Activity activity) {
        C23504H2 c23504h2 = this.f165006f;
        c23504h2.f163306a.mo143960a(null);
        c23504h2.f163308c.mo143960a(activity);
        this.f165007g.getClass();
        Intent intentM145103a = C24086em.m145103a(activity);
        IHandlerExecutor iHandlerExecutorM145273c = m145273c();
        ((C24546w9) iHandlerExecutorM145273c).f165900b.post(new RunnableC23380C0(this, intentM145103a));
    }

    /* JADX INFO: renamed from: b */
    public final void m145302b(Context context, AppMetricaConfig appMetricaConfig) {
        C24329o0 c24329o0 = this.f165001a;
        Context applicationContext = context.getApplicationContext();
        c24329o0.getClass();
        C24303n0 c24303n0M145517a = C24303n0.m145517a(applicationContext, false);
        c24303n0M145517a.m145544k().mo145744a(this.f165004d.m144066b(appMetricaConfig));
    }

    /* JADX INFO: renamed from: b */
    public final void m145303b(@NonNull String str) {
        C23504H2 c23504h2 = this.f165006f;
        c23504h2.f163306a.mo143960a(null);
        c23504h2.f163324s.mo143960a(str);
        this.f165007g.getClass();
        IHandlerExecutor iHandlerExecutorM145273c = m145273c();
        ((C24546w9) iHandlerExecutorM145273c).f165900b.post(new RunnableC24012c1(this, str));
    }

    /* JADX INFO: renamed from: b */
    public final void m145304b(@NonNull String str, @Nullable String str2) {
        this.f165006f.f163317l.mo143960a(str);
        this.f165007g.getClass();
        IHandlerExecutor iHandlerExecutorM145273c = m145273c();
        ((C24546w9) iHandlerExecutorM145273c).f165900b.post(new RunnableC23741R0(this, str, str2));
    }

    /* JADX INFO: renamed from: b */
    public final void m145305b(boolean z2) {
        this.f165006f.getClass();
        this.f165007g.getClass();
        IHandlerExecutor iHandlerExecutorM145273c = m145273c();
        ((C24546w9) iHandlerExecutorM145273c).f165900b.post(new RunnableC23502H0(this, z2));
    }

    /* JADX INFO: renamed from: b */
    public final void m145306b(@NonNull final Object... objArr) {
        this.f165006f.f163306a.mo143960a(null);
        this.f165007g.getClass();
        IHandlerExecutor iHandlerExecutorM145273c = m145273c();
        ((C24546w9) iHandlerExecutorM145273c).f165900b.post(new Runnable() { // from class: io.appmetrica.analytics.impl.zo
            @Override // java.lang.Runnable
            public final void run() {
                C24173i1.m145272a(objArr);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public final void m145307c(@Nullable Activity activity) {
        this.f165006f.f163306a.mo143960a(null);
        this.f165007g.getClass();
        IHandlerExecutor iHandlerExecutorM145273c = m145273c();
        ((C24546w9) iHandlerExecutorM145273c).f165900b.post(new RunnableC23885X0(this, activity));
    }

    /* JADX INFO: renamed from: c */
    public final void m145308c(@NonNull String str) {
        if (this.f165005e.mo143960a((Void) null).f165360a && this.f165006f.f163319n.mo143960a(str).f165360a) {
            this.f165007g.getClass();
            IHandlerExecutor iHandlerExecutorM145273c = m145273c();
            ((C24546w9) iHandlerExecutorM145273c).f165900b.post(new RunnableC23813U0(this, str));
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m145309c(@NonNull String str, @Nullable String str2) {
        C23504H2 c23504h2 = this.f165006f;
        c23504h2.f163306a.mo143960a(null);
        c23504h2.f163324s.mo143960a(str);
        this.f165007g.getClass();
        IHandlerExecutor iHandlerExecutorM145273c = m145273c();
        ((C24546w9) iHandlerExecutorM145273c).f165900b.post(new RunnableC24039d1(this, str, str2));
    }

    /* JADX INFO: renamed from: d */
    public final C23920Yb m145310d() {
        this.f165001a.getClass();
        return C24303n0.f165363e.m145544k().mo145757j();
    }

    /* JADX INFO: renamed from: d */
    public final void m145311d(@NonNull String str) {
        C23504H2 c23504h2 = this.f165006f;
        c23504h2.f163306a.mo143960a(null);
        c23504h2.f163315j.mo143960a(str);
        this.f165007g.getClass();
        IHandlerExecutor iHandlerExecutorM145273c = m145273c();
        ((C24546w9) iHandlerExecutorM145273c).f165900b.post(new RunnableC23454F0(this, str));
    }

    /* JADX INFO: renamed from: d */
    public final void m145312d(@NonNull String str, @Nullable String str2) {
        C23504H2 c23504h2 = this.f165006f;
        c23504h2.f163306a.mo143960a(null);
        if (c23504h2.f163320o.mo143960a(str).f165360a) {
            this.f165007g.getClass();
            IHandlerExecutor iHandlerExecutorM145273c = m145273c();
            ((C24546w9) iHandlerExecutorM145273c).f165900b.post(new RunnableC23789T0(this, str, str2));
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m145313e() {
        m145310d().f164201a.mo144156a(this.f165008h.m144841a());
    }

    /* JADX INFO: renamed from: e */
    public final void m145314e(@Nullable String str) {
        this.f165006f.getClass();
        this.f165007g.getClass();
        IHandlerExecutor iHandlerExecutorM145273c = m145273c();
        ((C24546w9) iHandlerExecutorM145273c).f165900b.post(new RunnableC23550J0(this, str));
    }

    /* JADX INFO: renamed from: f */
    public final void m145315f() {
        this.f165006f.f163306a.mo143960a(null);
        this.f165007g.getClass();
        IHandlerExecutor iHandlerExecutorM145273c = m145273c();
        ((C24546w9) iHandlerExecutorM145273c).f165900b.post(new RunnableC23622M0(this));
    }
}
