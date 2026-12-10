package io.appmetrica.analytics.impl;

import android.content.Context;
import android.location.Location;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import io.appmetrica.analytics.AdvIdentifiersResult;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.DeferredDeeplinkListener;
import io.appmetrica.analytics.DeferredDeeplinkParametersListener;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.StartupParamsCallback;
import io.appmetrica.analytics.coreutils.internal.executors.BlockingExecutor;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.n0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C24303n0 implements InterfaceC23728Qa {

    /* JADX INFO: renamed from: e */
    public static volatile C24303n0 f165363e;

    /* JADX INFO: renamed from: f */
    public static volatile boolean f165364f;

    /* JADX INFO: renamed from: a */
    public final Context f165365a;

    /* JADX INFO: renamed from: b */
    public final C24172i0 f165366b;

    /* JADX INFO: renamed from: c */
    public final FutureTask f165367c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC24599ya f165368d;

    @AnyThread
    public C24303n0(@NonNull Context context) {
        this.f165365a = context;
        C24172i0 c24172i0M145685b = C24385q4.m145682i().m145685b();
        this.f165366b = c24172i0M145685b;
        this.f165368d = c24172i0M145685b.m145269a(context, C24385q4.m145682i().m145689e());
        this.f165367c = new FutureTask(new Callable() { // from class: io.appmetrica.analytics.impl.cp
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f164564b.m145545o();
            }
        });
    }

    @NonNull
    @AnyThread
    /* JADX INFO: renamed from: a */
    public static C24303n0 m145517a(@NonNull Context context, boolean z2) {
        C24303n0 c24303n0 = f165363e;
        if (c24303n0 == null) {
            synchronized (C24303n0.class) {
                try {
                    c24303n0 = f165363e;
                    if (c24303n0 == null) {
                        c24303n0 = new C24303n0(context);
                        c24303n0.m145534b(z2);
                        C24385q4.m145682i().f165552c.m145160a().execute(new RunnableC24277m0(c24303n0));
                        f165363e = c24303n0;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c24303n0;
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public static void m145518a(@Nullable Location location) {
        m145522g().mo144062a(location);
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public static synchronized void m145519a(@Nullable C24303n0 c24303n0) {
        f165363e = c24303n0;
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public static void m145520a(String str, String str2) {
        m145522g().mo144064a(str, str2);
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public static void m145521a(boolean z2) {
        m145522g().mo144065a(z2);
    }

    @WorkerThread
    public static void clearAppEnvironment() {
        m145522g().clearAppEnvironment();
    }

    /* JADX INFO: renamed from: g */
    public static InterfaceC24445sc m145522g() {
        return m145524m() ? f165363e.m145544k() : C24385q4.m145682i().f165551b;
    }

    @AnyThread
    /* JADX INFO: renamed from: l */
    public static synchronized boolean m145523l() {
        return f165364f;
    }

    @AnyThread
    /* JADX INFO: renamed from: m */
    public static synchronized boolean m145524m() {
        C24303n0 c24303n0;
        c24303n0 = f165363e;
        return (c24303n0 == null || !c24303n0.f165367c.isDone() || c24303n0.m145544k().mo145757j() == null) ? false : true;
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: n */
    public static synchronized void m145525n() {
        f165363e = null;
        f165364f = false;
    }

    @AnyThread
    /* JADX INFO: renamed from: p */
    public static synchronized void m145526p() {
        f165364f = true;
    }

    @WorkerThread
    public static void putAppEnvironmentValue(String str, String str2) {
        m145522g().putAppEnvironmentValue(str, str2);
    }

    @Nullable
    @AnyThread
    /* JADX INFO: renamed from: q */
    public static C24303n0 m145527q() {
        return f165363e;
    }

    @WorkerThread
    public static void setDataSendingEnabled(boolean z2) {
        m145522g().setDataSendingEnabled(z2);
    }

    @WorkerThread
    public static void setUserProfileID(@Nullable String str) {
        m145522g().setUserProfileID(str);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23728Qa
    @NonNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC23704Pa mo143988a() {
        return m145544k().mo143988a();
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public final void m145528a(DeferredDeeplinkListener deferredDeeplinkListener) {
        m145544k().mo145746a(deferredDeeplinkListener);
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public final void m145529a(DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        m145544k().mo145747a(deferredDeeplinkParametersListener);
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public final void m145530a(@NonNull ReporterConfig reporterConfig) {
        m145544k().mo145748a(reporterConfig);
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public final void m145531a(@NonNull StartupParamsCallback startupParamsCallback, @NonNull List<String> list) {
        m145544k().mo145749a(startupParamsCallback, list);
    }

    /* JADX INFO: renamed from: a */
    public final void m145532a(C24385q4 c24385q4) {
        c24385q4.f165566q.m144832a(this.f165365a);
        new C24229k4(this.f165365a).m145884a(this.f165365a);
        C24385q4.m145682i().m145683a(this.f165365a).m144785a();
    }

    @WorkerThread
    /* JADX INFO: renamed from: b */
    public final void m145533b() {
        m145544k().mo145753e();
    }

    /* JADX INFO: renamed from: b */
    public final void m145534b(boolean z2) {
        final C24385q4 c24385q4M145682i = C24385q4.m145682i();
        Executor executorM145160a = z2 ? c24385q4M145682i.f165552c.m145160a() : new BlockingExecutor();
        executorM145160a.execute(new Runnable() { // from class: io.appmetrica.analytics.impl.dp
            @Override // java.lang.Runnable
            public final void run() {
                this.f164616b.m145532a(c24385q4M145682i);
            }
        });
        executorM145160a.execute(this.f165367c);
    }

    @NonNull
    @WorkerThread
    /* JADX INFO: renamed from: c */
    public final InterfaceC23680Oa m145535c(@NonNull ReporterConfig reporterConfig) {
        return m145544k().mo145751c(reporterConfig);
    }

    @NonNull
    @AnyThread
    /* JADX INFO: renamed from: c */
    public final C24437s4 m145536c() {
        return this.f165368d.mo145224a();
    }

    @AnyThread
    /* JADX INFO: renamed from: c */
    public final void m145537c(@Nullable AppMetricaConfig appMetricaConfig) {
        this.f165368d.mo145225a(appMetricaConfig, this);
    }

    @NonNull
    @AnyThread
    /* JADX INFO: renamed from: d */
    public final C23822U9 m145538d() {
        return m145544k().mo145752d();
    }

    @WorkerThread
    /* JADX INFO: renamed from: d */
    public final void m145539d(@NonNull AppMetricaConfig appMetricaConfig) {
        m145544k().mo145744a(appMetricaConfig);
    }

    @Nullable
    @AnyThread
    /* JADX INFO: renamed from: f */
    public final String m145540f() {
        return m145544k().mo145754f();
    }

    @Nullable
    @AnyThread
    /* JADX INFO: renamed from: h */
    public final Map<String, String> m145541h() {
        return m145544k().mo145755h();
    }

    @NonNull
    @AnyThread
    /* JADX INFO: renamed from: i */
    public final AdvIdentifiersResult m145542i() {
        return m145544k().mo145756i();
    }

    @Nullable
    @WorkerThread
    /* JADX INFO: renamed from: j */
    public final C23920Yb m145543j() {
        return m145544k().mo145757j();
    }

    /* JADX INFO: renamed from: k */
    public final InterfaceC24625za m145544k() {
        try {
            return (InterfaceC24625za) this.f165367c.get();
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }

    /* JADX INFO: renamed from: o */
    public final InterfaceC24625za m145545o() {
        InterfaceC24625za interfaceC24625za;
        C24172i0 c24172i0 = this.f165366b;
        Context context = this.f165365a;
        InterfaceC24599ya interfaceC24599ya = this.f165368d;
        synchronized (c24172i0) {
            try {
                if (c24172i0.f165000d == null) {
                    if (c24172i0.m145270a(context)) {
                        c24172i0.f165000d = new C24459t0();
                    } else {
                        c24172i0.f165000d = new C24407r0(context, interfaceC24599ya);
                    }
                }
                interfaceC24625za = c24172i0.f165000d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC24625za;
    }
}
