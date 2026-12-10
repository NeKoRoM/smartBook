package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.AdRevenue;
import io.appmetrica.analytics.ModuleEvent;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.Revenue;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.plugins.IPluginReporter;
import io.appmetrica.analytics.profile.UserProfile;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.yh */
/* JADX INFO: loaded from: classes.dex */
public final class C24606yh implements InterfaceC23680Oa {

    /* JADX INFO: renamed from: a */
    public final C24329o0 f165998a;

    /* JADX INFO: renamed from: b */
    public final C23829Ug f165999b;

    /* JADX INFO: renamed from: c */
    public final IHandlerExecutor f166000c;

    /* JADX INFO: renamed from: d */
    public final Context f166001d;

    /* JADX INFO: renamed from: e */
    public final ReporterConfig f166002e;

    /* JADX INFO: renamed from: f */
    public final C23519Hh f166003f;

    /* JADX INFO: renamed from: g */
    public final C24105fe f166004g;

    public C24606yh(Context context, C23829Ug c23829Ug, C24329o0 c24329o0, C23519Hh c23519Hh, ReporterConfig reporterConfig) {
        this(context, c23829Ug, c24329o0, c23519Hh, reporterConfig, new C24105fe(new C24216jh(c24329o0, context, reporterConfig)));
    }

    public C24606yh(Context context, C23829Ug c23829Ug, C24329o0 c24329o0, C23519Hh c23519Hh, ReporterConfig reporterConfig, C24105fe c24105fe) {
        this.f166000c = C24385q4.m145682i().m145689e().m145160a();
        this.f166001d = context;
        this.f165999b = c23829Ug;
        this.f165998a = c24329o0;
        this.f166003f = c23519Hh;
        this.f166002e = reporterConfig;
        this.f166004g = c24105fe;
    }

    public C24606yh(Context context, String str, C24329o0 c24329o0) {
        this(context, new C23829Ug(), c24329o0, new C23519Hh(), ReporterConfig.newConfigBuilder(str).build());
    }

    public C24606yh(@NonNull ICommonExecutor iCommonExecutor, @NonNull Context context, @NonNull String str) {
        this(context.getApplicationContext(), str, new C24329o0());
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC23680Oa m145974a(C24329o0 c24329o0, Context context, ReporterConfig reporterConfig) {
        c24329o0.getClass();
        return C24303n0.m145517a(context, false).m145544k().mo145751c(reporterConfig);
    }

    /* JADX INFO: renamed from: a */
    public final void m145975a(@NonNull ReporterConfig reporterConfig) {
        this.f165999b.getClass();
        this.f166003f.getClass();
        this.f166000c.execute(new RunnableC24294mh(this, reporterConfig));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23680Oa, io.appmetrica.analytics.impl.InterfaceC23751Ra
    /* JADX INFO: renamed from: a */
    public final void mo144433a(@NonNull C23644Mm c23644Mm) {
        this.f165999b.f163914d.mo143960a(c23644Mm);
        this.f166003f.getClass();
        this.f166000c.execute(new RunnableC24398qh(this, c23644Mm));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23680Oa, io.appmetrica.analytics.impl.InterfaceC23751Ra
    /* JADX INFO: renamed from: a */
    public final void mo144434a(@NonNull C23788T c23788t) {
        this.f165999b.getClass();
        this.f166003f.getClass();
        this.f166000c.execute(new RunnableC24424rh(this, c23788t));
    }

    /* JADX INFO: renamed from: c */
    public final void m145976c(@NonNull String str) {
        ReporterConfig reporterConfigBuild = ReporterConfig.newConfigBuilder(str).build();
        this.f165999b.getClass();
        this.f166003f.getClass();
        this.f166000c.execute(new RunnableC24268lh(this, reporterConfigBuild));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void clearAppEnvironment() {
        this.f165999b.getClass();
        this.f166003f.getClass();
        this.f166000c.execute(new RunnableC24502uh(this));
    }

    @Override // io.appmetrica.analytics.IReporter
    @NonNull
    public final IPluginReporter getPluginExtension() {
        return this.f166004g;
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void pauseSession() {
        this.f165999b.getClass();
        this.f166003f.getClass();
        this.f166000c.execute(new RunnableC24055dh(this));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void putAppEnvironmentValue(@NonNull String str, @Nullable String str2) {
        this.f165999b.getClass();
        this.f166003f.getClass();
        this.f166000c.execute(new RunnableC24476th(this, str, str2));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportAdRevenue(@NonNull AdRevenue adRevenue) {
        this.f165999b.f163918h.mo143960a(adRevenue);
        this.f166003f.getClass();
        this.f166000c.execute(new RunnableC24162hh(this, adRevenue));
    }

    @Override // io.appmetrica.analytics.IModuleReporter
    public final void reportAdRevenue(@NonNull AdRevenue adRevenue, boolean z2) {
        this.f165999b.f163918h.mo143960a(adRevenue);
        this.f166003f.getClass();
        this.f166000c.execute(new RunnableC24372ph(this, adRevenue, z2));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportECommerce(@NonNull ECommerceEvent eCommerceEvent) {
        this.f165999b.f163919i.mo143960a(eCommerceEvent);
        this.f166003f.getClass();
        this.f166000c.execute(new RunnableC24189ih(this, eCommerceEvent));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportError(@NonNull String str, @Nullable String str2) {
        reportError(str, str2, null);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportError(@NonNull String str, @Nullable String str2, @Nullable Throwable th) {
        this.f165999b.f163913c.mo143960a(str);
        this.f166003f.getClass();
        this.f166000c.execute(new RunnableC23974ah(this, str, str2, th));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportError(@NonNull String str, @Nullable Throwable th) {
        this.f165999b.f163912b.mo143960a(str);
        this.f166003f.getClass();
        if (th == null) {
            th = new C23671O1();
            th.fillInStackTrace();
        }
        this.f166000c.execute(new RunnableC23949Zg(this, str, th));
    }

    @Override // io.appmetrica.analytics.IModuleReporter
    public final void reportEvent(@NonNull ModuleEvent moduleEvent) {
        this.f165999b.getClass();
        this.f166003f.getClass();
        this.f166000c.execute(new RunnableC24320nh(this, moduleEvent));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportEvent(@NonNull String str) {
        this.f165999b.f163911a.mo143960a(str);
        this.f166003f.getClass();
        this.f166000c.execute(new RunnableC24528vh(this, str));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportEvent(@NonNull String str, @Nullable String str2) {
        this.f165999b.f163911a.mo143960a(str);
        this.f166003f.getClass();
        this.f166000c.execute(new RunnableC24554wh(this, str, str2));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportEvent(@NonNull String str, @Nullable Map<String, Object> map) {
        this.f165999b.f163911a.mo143960a(str);
        this.f166003f.getClass();
        this.f166000c.execute(new RunnableC24580xh(this, str, CollectionUtils.getListFromMap(map)));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportRevenue(@NonNull Revenue revenue) {
        this.f165999b.f163917g.mo143960a(revenue);
        this.f166003f.getClass();
        this.f166000c.execute(new RunnableC24135gh(this, revenue));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportUnhandledException(@NonNull Throwable th) {
        this.f165999b.f163915e.mo143960a(th);
        this.f166003f.getClass();
        this.f166000c.execute(new RunnableC24001bh(this, th));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportUserProfile(@NonNull UserProfile userProfile) {
        this.f165999b.f163916f.mo143960a(userProfile);
        this.f166003f.getClass();
        this.f166000c.execute(new RunnableC24108fh(this, userProfile));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void resumeSession() {
        this.f165999b.getClass();
        this.f166003f.getClass();
        this.f166000c.execute(new RunnableC24028ch(this));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void sendEventsBuffer() {
        this.f165999b.getClass();
        this.f166003f.getClass();
        this.f166000c.execute(new RunnableC24450sh(this));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void setDataSendingEnabled(boolean z2) {
        this.f165999b.getClass();
        this.f166003f.getClass();
        this.f166000c.execute(new RunnableC24242kh(this, z2));
    }

    @Override // io.appmetrica.analytics.IModuleReporter
    public final void setSessionExtra(@NonNull String str, @Nullable byte[] bArr) {
        this.f165999b.getClass();
        this.f166003f.getClass();
        this.f166000c.execute(new RunnableC24346oh(this, str, bArr));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void setUserProfileID(@Nullable String str) {
        this.f165999b.getClass();
        this.f166003f.getClass();
        this.f166000c.execute(new RunnableC24081eh(this, str));
    }
}
