package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Handler;
import com.mbridge.msdk.out.reveue.MBridgeRevenueParamsEntity;
import io.appmetrica.analytics.AppMetrica;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.logger.appmetrica.internal.ImportantLogger;
import io.appmetrica.analytics.logger.common.BaseReleaseLogger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.h0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C24145h0 implements InterfaceC24599ya {

    /* JADX INFO: renamed from: a */
    public final Context f164928a;

    /* JADX INFO: renamed from: b */
    public final IHandlerExecutor f164929b;

    /* JADX INFO: renamed from: c */
    public final C24437s4 f164930c = new C24437s4();

    /* JADX INFO: renamed from: d */
    public final Handler f164931d = m145229f().getHandler();

    /* JADX INFO: renamed from: e */
    public final C23790T1 f164932e = new C23790T1();

    /* JADX INFO: renamed from: f */
    public final C24102fb f164933f = new C24102fb();

    /* JADX INFO: renamed from: g */
    public boolean f164934g;

    public C24145h0(@NotNull Context context, @NotNull C24122g4 c24122g4) {
        this.f164928a = context;
        this.f164929b = c24122g4.m145160a();
        BaseReleaseLogger.init(context);
        m145229f().execute(new Runnable() { // from class: io.appmetrica.analytics.impl.wo
            @Override // java.lang.Runnable
            public final void run() {
                C24145h0.m145223e();
            }
        });
        mo145224a().m145794a();
        AbstractC23864W3.m144682a().onCreate();
    }

    /* JADX INFO: renamed from: e */
    public static final void m145223e() {
        ImportantLogger.INSTANCE.info(MBridgeRevenueParamsEntity.ATTRIBUTION_PLATFORM_APP_METRICA, "Initializing of AppMetrica, " + StringUtils.capitalize("release") + " type, Version 7.2.1, API Level " + AppMetrica.getLibraryApiLevel() + ", Dated 03.10.2024.", new Object[0]);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24599ya
    @NotNull
    /* JADX INFO: renamed from: a */
    public final C24437s4 mo145224a() {
        return this.f164930c;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0029 A[Catch: all -> 0x000e, TryCatch #0 {all -> 0x000e, blocks: (B:3:0x0001, B:6:0x0007, B:8:0x000b, B:11:0x0010, B:14:0x0017, B:19:0x0032, B:21:0x0036, B:22:0x0038, B:25:0x003f, B:28:0x004c, B:26:0x0045, B:15:0x001d, B:17:0x0029), top: B:33:0x0001 }] */
    @Override // io.appmetrica.analytics.impl.InterfaceC24599ya
    /* JADX INFO: renamed from: a */
    public final synchronized void mo145225a(@Nullable AppMetricaConfig appMetricaConfig, @NotNull InterfaceC23728Qa interfaceC23728Qa) {
        try {
            if (!this.f164934g) {
                if (appMetricaConfig == null) {
                    this.f164933f.m145137c();
                    this.f164933f.m145136b();
                    if (appMetricaConfig != null) {
                        this.f164933f.m145135a(this.f164928a, appMetricaConfig, interfaceC23728Qa);
                    }
                } else {
                    Boolean bool = appMetricaConfig.crashReporting;
                    if (bool == null) {
                        bool = Boolean.TRUE;
                    }
                    if (bool.booleanValue()) {
                        this.f164933f.m145137c();
                        this.f164933f.m145136b();
                        if (appMetricaConfig != null) {
                            this.f164933f.m145135a(this.f164928a, appMetricaConfig, interfaceC23728Qa);
                        }
                    } else {
                        this.f164933f.m145134a();
                    }
                }
                if (appMetricaConfig == null) {
                    this.f164932e.m144578b();
                } else {
                    Boolean bool2 = appMetricaConfig.appOpenTrackingEnabled;
                    if (bool2 == null) {
                        bool2 = Boolean.TRUE;
                    }
                    if (bool2.booleanValue()) {
                        this.f164932e.m144578b();
                    } else {
                        this.f164932e.m144579c();
                    }
                }
                if (appMetricaConfig != null) {
                    this.f164934g = true;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24599ya
    @NotNull
    /* JADX INFO: renamed from: b */
    public final Handler mo145226b() {
        return this.f164931d;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24599ya
    @NotNull
    /* JADX INFO: renamed from: c */
    public final C23790T1 mo145227c() {
        return this.f164932e;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24599ya
    @NotNull
    /* JADX INFO: renamed from: d */
    public final C24102fb mo145228d() {
        return this.f164933f;
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public final IHandlerExecutor m145229f() {
        return this.f164929b;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24599ya
    public final ICommonExecutor getDefaultExecutor() {
        return this.f164929b;
    }
}
