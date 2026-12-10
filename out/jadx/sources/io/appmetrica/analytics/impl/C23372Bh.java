package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Handler;
import androidx.annotation.WorkerThread;
import com.mbridge.msdk.out.reveue.MBridgeRevenueParamsEntity;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.coreutils.internal.ApiKeyUtils;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.logger.appmetrica.internal.ImportantLogger;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Bh */
/* JADX INFO: loaded from: classes.dex */
public final class C23372Bh implements InterfaceC23704Pa {

    /* JADX INFO: renamed from: a */
    public final Context f162995a;

    /* JADX INFO: renamed from: b */
    public final C23755Re f162996b;

    /* JADX INFO: renamed from: c */
    public final C23663Nh f162997c;

    /* JADX INFO: renamed from: d */
    public final Handler f162998d;

    /* JADX INFO: renamed from: e */
    public final C23714Pk f162999e;

    /* JADX INFO: renamed from: f */
    public final C24130gc f163000f;

    /* JADX INFO: renamed from: g */
    public final LinkedHashMap f163001g;

    /* JADX INFO: renamed from: h */
    public final C23352Am f163002h;

    /* JADX INFO: renamed from: i */
    public final List f163003i;

    /* JADX INFO: renamed from: j */
    public C23872Wb f163004j;

    public C23372Bh(@NotNull Context context, @NotNull C23755Re c23755Re, @NotNull C23663Nh c23663Nh, @NotNull Handler handler, @NotNull C23714Pk c23714Pk) {
        this.f162995a = context;
        this.f162996b = c23755Re;
        this.f162997c = c23663Nh;
        this.f162998d = handler;
        this.f162999e = c23714Pk;
        this.f163000f = new C24130gc(context, c23755Re, c23663Nh, c23714Pk);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f163001g = linkedHashMap;
        this.f163002h = new C23352Am(new C23422Dh(linkedHashMap));
        this.f163003i = CollectionsKt.m151045q("20799a27-fa80-4b36-b2db-0f8141f24180", "0e5e9c33-f8c3-4568-86c5-2e4f57523f72");
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23704Pa, io.appmetrica.analytics.impl.InterfaceC23728Qa
    /* JADX INFO: renamed from: a */
    public final InterfaceC23704Pa mo143988a() {
        return this;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23704Pa
    /* JADX INFO: renamed from: a */
    public final synchronized void mo143989a(@NotNull ReporterConfig reporterConfig) {
        try {
            if (this.f163001g.containsKey(reporterConfig.apiKey)) {
                LoggerStorage.getOrCreatePublicLogger(reporterConfig.apiKey).warning("Reporter with apiKey=%s already exists.", reporterConfig.apiKey);
            } else {
                mo143992b(reporterConfig);
                ImportantLogger.INSTANCE.info(MBridgeRevenueParamsEntity.ATTRIBUTION_PLATFORM_APP_METRICA, "Activate reporter with APIKey " + ApiKeyUtils.createPartialApiKey(reporterConfig.apiKey), new Object[0]);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final C23372Bh m143990b() {
        return this;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23704Pa
    @NotNull
    /* JADX INFO: renamed from: b */
    public final synchronized InterfaceC23680Oa mo143992b(@NotNull ReporterConfig reporterConfig) {
        InterfaceC23680Oa interfaceC23680Oa;
        try {
            interfaceC23680Oa = (InterfaceC23680Oa) this.f163001g.get(reporterConfig.apiKey);
            if (interfaceC23680Oa == null) {
                if (!this.f163003i.contains(reporterConfig.apiKey)) {
                    this.f162999e.m144481i();
                }
                Context context = this.f162995a;
                C24211jc c24211jc = new C24211jc(context, this.f162996b, reporterConfig, this.f162997c, new C23559J9(context));
                c24211jc.f163748i = new C24183ib(this.f162998d, c24211jc);
                C23714Pk c23714Pk = this.f162999e;
                C23925Yg c23925Yg = c24211jc.f163741b;
                if (c23714Pk != null) {
                    c23925Yg.f164187b.setUuid(c23714Pk.m144479g());
                } else {
                    c23925Yg.getClass();
                }
                c24211jc.mo144489l();
                this.f163001g.put(reporterConfig.apiKey, c24211jc);
                interfaceC23680Oa = c24211jc;
            }
        } catch (Throwable th) {
            throw th;
        }
        return interfaceC23680Oa;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23704Pa
    @NotNull
    /* JADX INFO: renamed from: b */
    public final synchronized InterfaceC23751Ra mo143993b(@NotNull AppMetricaConfig appMetricaConfig) {
        AbstractC23720Q2 c24335o6;
        try {
            c24335o6 = this.f163004j;
            if (c24335o6 == null) {
                Context context = this.f162995a;
                c24335o6 = new C24335o6(context, this.f162996b, appMetricaConfig, this.f162997c, new C23559J9(context));
                c24335o6.f163748i = new C24183ib(this.f162998d, c24335o6);
                C23714Pk c23714Pk = this.f162999e;
                C23925Yg c23925Yg = c24335o6.f163741b;
                if (c23714Pk != null) {
                    c23925Yg.f164187b.setUuid(c23714Pk.m144479g());
                } else {
                    c23925Yg.getClass();
                }
                c24335o6.m144485b(appMetricaConfig.errorEnvironment);
                c24335o6.mo144489l();
            }
        } catch (Throwable th) {
            throw th;
        }
        return c24335o6;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23704Pa
    @NotNull
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final synchronized C23872Wb mo143987a(@NotNull AppMetricaConfig appMetricaConfig, @NotNull PublicLogger publicLogger, boolean z2) {
        C23872Wb c23872Wb;
        try {
            c23872Wb = this.f163004j;
            if (c23872Wb == null) {
                this.f163002h.mo143960a(appMetricaConfig.apiKey);
                this.f163000f.m145205a(appMetricaConfig, publicLogger);
                c23872Wb = new C23872Wb(this.f163000f);
                c23872Wb.f163748i = new C24183ib(this.f162998d, c23872Wb);
                C23714Pk c23714Pk = this.f162999e;
                C23925Yg c23925Yg = c23872Wb.f163741b;
                if (c23714Pk != null) {
                    c23925Yg.f164187b.setUuid(c23714Pk.m144479g());
                } else {
                    c23925Yg.getClass();
                }
                c23872Wb.m144699a(appMetricaConfig, z2);
                c23872Wb.mo144489l();
                this.f162997c.f163624f.f165282c = new C23347Ah(c23872Wb);
                this.f163001g.put(appMetricaConfig.apiKey, c23872Wb);
                this.f163004j = c23872Wb;
            }
        } catch (Throwable th) {
            throw th;
        }
        return c23872Wb;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23704Pa
    @WorkerThread
    @NotNull
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final synchronized C23872Wb mo143991b(@NotNull AppMetricaConfig appMetricaConfig, @NotNull PublicLogger publicLogger, boolean z2) {
        C23872Wb c23872Wb;
        try {
            c23872Wb = this.f163004j;
            if (c23872Wb != null) {
                this.f163000f.m145205a(appMetricaConfig, publicLogger);
                c23872Wb.m144699a(appMetricaConfig, z2);
                C24385q4.m145682i().getClass();
                this.f163001g.put(appMetricaConfig.apiKey, c23872Wb);
            } else {
                this.f163002h.mo143960a(appMetricaConfig.apiKey);
                this.f163000f.m145205a(appMetricaConfig, publicLogger);
                c23872Wb = new C23872Wb(this.f163000f);
                c23872Wb.f163748i = new C24183ib(this.f162998d, c23872Wb);
                C23714Pk c23714Pk = this.f162999e;
                C23925Yg c23925Yg = c23872Wb.f163741b;
                if (c23714Pk != null) {
                    c23925Yg.f164187b.setUuid(c23714Pk.m144479g());
                } else {
                    c23925Yg.getClass();
                }
                c23872Wb.m144699a(appMetricaConfig, z2);
                c23872Wb.mo144489l();
                this.f162997c.f163624f.f165282c = new C23347Ah(c23872Wb);
                this.f163001g.put(appMetricaConfig.apiKey, c23872Wb);
                C24385q4.m145682i().getClass();
                this.f163004j = c23872Wb;
            }
        } catch (Throwable th) {
            throw th;
        }
        return c23872Wb;
    }
}
