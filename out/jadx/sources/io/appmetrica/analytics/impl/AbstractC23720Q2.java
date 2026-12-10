package io.appmetrica.analytics.impl;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.AdRevenue;
import io.appmetrica.analytics.ModuleEvent;
import io.appmetrica.analytics.Revenue;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.coreutils.internal.p389io.Base64Utils;
import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.internal.CounterConfiguration;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import io.appmetrica.analytics.plugins.IPluginReporter;
import io.appmetrica.analytics.plugins.PluginErrorDetails;
import io.appmetrica.analytics.profile.UserProfile;
import io.appmetrica.analytics.profile.UserProfileUpdate;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import okio.Segment;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Q2 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC23720Q2 implements InterfaceC23340Aa {

    /* JADX INFO: renamed from: m */
    public static final HashSet f163738m = new HashSet(Arrays.asList(1, 13));

    /* JADX INFO: renamed from: n */
    public static final C23672O2 f163739n = new C23672O2();

    /* JADX INFO: renamed from: a */
    protected final Context f163740a;

    /* JADX INFO: renamed from: b */
    protected final C23925Yg f163741b;

    /* JADX INFO: renamed from: c */
    @NonNull
    protected final PublicLogger f163742c;

    /* JADX INFO: renamed from: d */
    @NonNull
    protected final C23668Nm f163743d;

    /* JADX INFO: renamed from: e */
    @NonNull
    protected final C23852Vf f163744e;

    /* JADX INFO: renamed from: f */
    @NonNull
    protected final C24517v6 f163745f;

    /* JADX INFO: renamed from: g */
    public final C23908Y f163746g;

    /* JADX INFO: renamed from: h */
    protected final C23663Nh f163747h;

    /* JADX INFO: renamed from: i */
    public C24183ib f163748i;

    /* JADX INFO: renamed from: j */
    public final C23824Ub f163749j;

    /* JADX INFO: renamed from: k */
    public final C23559J9 f163750k;

    /* JADX INFO: renamed from: l */
    public final C23998be f163751l;

    public AbstractC23720Q2(Context context, C23663Nh c23663Nh, C23925Yg c23925Yg, C23559J9 c23559j9, C23824Ub c23824Ub, C23668Nm c23668Nm, C23852Vf c23852Vf, C24517v6 c24517v6, C23908Y c23908y, C23998be c23998be) {
        this.f163740a = context.getApplicationContext();
        this.f163747h = c23663Nh;
        this.f163741b = c23925Yg;
        this.f163750k = c23559j9;
        this.f163743d = c23668Nm;
        this.f163744e = c23852Vf;
        this.f163745f = c24517v6;
        this.f163746g = c23908y;
        this.f163751l = c23998be;
        PublicLogger orCreatePublicLogger = LoggerStorage.getOrCreatePublicLogger(c23925Yg.m144771b().getApiKey());
        this.f163742c = orCreatePublicLogger;
        c23925Yg.m144788a(new C24453sk(orCreatePublicLogger, "Crash Environment"));
        if (AbstractC24358p3.m145654a(c23925Yg.m144771b().isLogEnabled())) {
            orCreatePublicLogger.setEnabled(true);
        }
        this.f163749j = c23824Ub;
    }

    /* JADX INFO: renamed from: a */
    public final C23644Mm m144483a(Throwable th) {
        Throwable th2;
        StackTraceElement[] stackTrace;
        if (th == null) {
            stackTrace = null;
            th2 = null;
        } else if (th instanceof C23671O1) {
            stackTrace = th.getStackTrace();
            th2 = null;
        } else {
            th2 = th;
            stackTrace = null;
        }
        return AbstractC23716Pm.m144482a(th2, new C23788T(null, null, this.f163749j.m144637b()), stackTrace != null ? Arrays.asList(stackTrace) : null, (String) this.f163750k.f163454a.m144567a(), (Boolean) this.f163750k.f163455b.m144567a());
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23680Oa, io.appmetrica.analytics.impl.InterfaceC23751Ra
    /* JADX INFO: renamed from: a */
    public void mo144433a(@NonNull C23644Mm c23644Mm) {
        C23663Nh c23663Nh = this.f163747h;
        C23925Yg c23925Yg = this.f163741b;
        c23663Nh.f163622d.m145156b();
        C23710Pg c23710PgM144454a = c23663Nh.f163620b.m144454a(c23644Mm, c23925Yg);
        C23925Yg c23925Yg2 = c23710PgM144454a.f163721e;
        InterfaceC23738Qk interfaceC23738Qk = c23663Nh.f163623e;
        if (interfaceC23738Qk != null) {
            c23925Yg2.f164187b.setUuid(((C23714Pk) interfaceC23738Qk).m144479g());
        } else {
            c23925Yg2.getClass();
        }
        c23663Nh.f163621c.m144447b(c23710PgM144454a);
        this.f163742c.info("Unhandled exception received: " + c23644Mm, new Object[0]);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23680Oa, io.appmetrica.analytics.impl.InterfaceC23751Ra
    /* JADX INFO: renamed from: a */
    public final void mo144434a(@NonNull C23788T c23788t) {
        C23884X c23884x = new C23884X(c23788t, (String) this.f163750k.f163454a.m144567a(), (Boolean) this.f163750k.f163455b.m144567a());
        C23663Nh c23663Nh = this.f163747h;
        byte[] byteArray = MessageNano.toByteArray(this.f163746g.fromModel(c23884x));
        PublicLogger publicLogger = this.f163742c;
        Set set = AbstractC24442s9.f165690a;
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
        C23988b4 c23988b4 = new C23988b4(byteArray, "", 5968, publicLogger);
        C23925Yg c23925Yg = this.f163741b;
        c23663Nh.getClass();
        c23663Nh.m144413a(C23663Nh.m144410a(c23988b4, c23925Yg), c23925Yg, 1, null);
        this.f163742c.info("Received ANR", new Object[0]);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23340Aa
    /* JADX INFO: renamed from: a */
    public final void mo143935a(@NonNull String str) {
        C23663Nh c23663Nh = this.f163747h;
        C23794T5 c23794t5M144591a = C23794T5.m144591a(str);
        C23925Yg c23925Yg = this.f163741b;
        c23663Nh.getClass();
        c23663Nh.m144413a(C23663Nh.m144410a(c23794t5M144591a, c23925Yg), c23925Yg, 1, null);
    }

    /* JADX INFO: renamed from: a */
    public void mo144064a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            this.f163742c.warning("Invalid Error Environment (key,value) pair: (%s,%s).", str, str2);
            return;
        }
        this.f163742c.info("Put error environment pair <%s, %s>", str, str2);
        C23338A8 c23338a8 = this.f163741b.f164213c;
        c23338a8.f162946b.m145805b(c23338a8.f162945a, str, str2);
    }

    /* JADX INFO: renamed from: a */
    public final void m144484a(Map<String, String> map) {
        if (AbstractC24168hn.m145267a((Map) map)) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            putAppEnvironmentValue(entry.getKey(), entry.getValue());
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23340Aa
    /* JADX INFO: renamed from: b */
    public final void mo143936b(@NonNull String str, @Nullable String str2) {
        this.f163742c.info("Event received: " + WrapUtils.wrapToTag(str) + ". With value: " + WrapUtils.wrapToTag(str2), new Object[0]);
        C23663Nh c23663Nh = this.f163747h;
        PublicLogger publicLogger = this.f163742c;
        Set set = AbstractC24442s9.f165690a;
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
        C23988b4 c23988b4 = new C23988b4(str2, str, 1, 0, publicLogger);
        c23988b4.f163869l = EnumC24234k9.JS;
        C23925Yg c23925Yg = this.f163741b;
        c23663Nh.getClass();
        c23663Nh.m144413a(C23663Nh.m144410a(c23988b4, c23925Yg), c23925Yg, 1, null);
    }

    /* JADX INFO: renamed from: b */
    public final void m144485b(Map<String, String> map) {
        if (AbstractC24168hn.m145267a((Map) map)) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            mo144064a(entry.getKey(), entry.getValue());
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23340Aa
    /* JADX INFO: renamed from: b */
    public final boolean mo143937b() {
        return this.f163741b.mo144582f();
    }

    /* JADX INFO: renamed from: c */
    public final void m144486c(String str) {
        if (this.f163741b.mo144582f()) {
            return;
        }
        this.f163747h.f163622d.m145157c();
        C24183ib c24183ib = this.f163748i;
        c24183ib.f165051a.removeCallbacks(c24183ib.f165053c, c24183ib.f165052b.f163741b.f164187b.getApiKey());
        this.f163741b.f164215e = true;
        C23663Nh c23663Nh = this.f163747h;
        PublicLogger publicLogger = this.f163742c;
        Set set = AbstractC24442s9.f165690a;
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
        C23988b4 c23988b4 = new C23988b4("", str, 3, 0, publicLogger);
        C23925Yg c23925Yg = this.f163741b;
        c23663Nh.getClass();
        c23663Nh.m144413a(C23663Nh.m144410a(c23988b4, c23925Yg), c23925Yg, 1, null);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void clearAppEnvironment() {
        String str;
        this.f163742c.info("Clear app environment", new Object[0]);
        C23663Nh c23663Nh = this.f163747h;
        C23925Yg c23925Yg = this.f163741b;
        c23663Nh.getClass();
        C23794T5 c23794t5M144893n = C23988b4.m144893n();
        C23755Re c23755Re = new C23755Re(c23925Yg.f164186a);
        CounterConfiguration counterConfiguration = new CounterConfiguration(c23925Yg.f164187b);
        synchronized (c23925Yg) {
            str = c23925Yg.f164216f;
        }
        c23663Nh.m144411a(new C23710Pg(c23794t5M144893n, false, 1, null, new C23925Yg(c23755Re, counterConfiguration, str)));
    }

    /* JADX INFO: renamed from: d */
    public final void m144487d(String str) {
        this.f163747h.f163622d.m145156b();
        C24183ib c24183ib = this.f163748i;
        C24183ib.m145327a(c24183ib.f165051a, c24183ib.f165052b, c24183ib.f165053c);
        C23663Nh c23663Nh = this.f163747h;
        PublicLogger publicLogger = this.f163742c;
        Set set = AbstractC24442s9.f165690a;
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
        C23988b4 c23988b4 = new C23988b4("", str, 6400, 0, publicLogger);
        C23925Yg c23925Yg = this.f163741b;
        c23663Nh.getClass();
        c23663Nh.m144413a(C23663Nh.m144410a(c23988b4, c23925Yg), c23925Yg, 1, null);
        this.f163741b.f164215e = false;
    }

    @Override // io.appmetrica.analytics.IReporter
    @NonNull
    public final IPluginReporter getPluginExtension() {
        return this;
    }

    /* JADX INFO: renamed from: k */
    public String mo144488k() {
        return "[BaseReporter]";
    }

    /* JADX INFO: renamed from: l */
    public void mo144489l() {
        String str;
        C23516He c23516He;
        C23663Nh c23663Nh = this.f163747h;
        C23925Yg c23925Yg = this.f163741b;
        c23663Nh.getClass();
        C23612Le c23612Le = c23925Yg.f164214d;
        synchronized (c23925Yg) {
            str = c23925Yg.f164216f;
        }
        PublicLogger orCreatePublicLogger = LoggerStorage.getOrCreatePublicLogger(c23925Yg.f164187b.getApiKey());
        Set set = AbstractC24442s9.f165690a;
        JSONObject jSONObject = new JSONObject();
        if (c23612Le != null && (c23516He = c23612Le.f163545a) != null) {
            try {
                jSONObject.put("preloadInfo", c23516He.m144223c());
            } catch (Throwable unused) {
            }
        }
        String string = jSONObject.toString();
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
        C23988b4 c23988b4 = new C23988b4(string, "", 6144, 0, orCreatePublicLogger);
        c23988b4.mo144608c(str);
        c23663Nh.m144413a(C23663Nh.m144410a(c23988b4, c23925Yg), c23925Yg, 1, null);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void pauseSession() {
        this.f163742c.info("Pause session", new Object[0]);
        m144486c(null);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void putAppEnvironmentValue(String str, String str2) {
        String str3;
        if (TextUtils.isEmpty(str)) {
            this.f163742c.warning("Invalid App Environment (key,value) pair: (%s,%s).", str, str2);
            return;
        }
        this.f163742c.info("Put app environment: <%s, %s>", str, str2);
        C23663Nh c23663Nh = this.f163747h;
        C23925Yg c23925Yg = this.f163741b;
        c23663Nh.getClass();
        C23794T5 c23794t5M144892b = C23988b4.m144892b(str, str2);
        C23755Re c23755Re = new C23755Re(c23925Yg.f164186a);
        CounterConfiguration counterConfiguration = new CounterConfiguration(c23925Yg.f164187b);
        synchronized (c23925Yg) {
            str3 = c23925Yg.f164216f;
        }
        c23663Nh.m144411a(new C23710Pg(c23794t5M144892b, false, 1, null, new C23925Yg(c23755Re, counterConfiguration, str3)));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportAdRevenue(@NonNull AdRevenue adRevenue) {
        reportAdRevenue(adRevenue, false);
    }

    @Override // io.appmetrica.analytics.IModuleReporter
    public final void reportAdRevenue(@NonNull AdRevenue adRevenue, boolean z2) {
        String str;
        C23663Nh c23663Nh = this.f163747h;
        C23354B c23354b = new C23354B(adRevenue, z2, this.f163742c);
        C23925Yg c23925Yg = this.f163741b;
        c23663Nh.getClass();
        C23988b4 c23988b4M144890a = C23988b4.m144890a(LoggerStorage.getOrCreatePublicLogger(c23925Yg.f164187b.getApiKey()), c23354b);
        C23755Re c23755Re = new C23755Re(c23925Yg.f164186a);
        CounterConfiguration counterConfiguration = new CounterConfiguration(c23925Yg.f164187b);
        synchronized (c23925Yg) {
            str = c23925Yg.f164216f;
        }
        c23663Nh.m144411a(new C23710Pg(c23988b4M144890a, false, 1, null, new C23925Yg(c23755Re, counterConfiguration, str)));
        this.f163742c.info("AdRevenue Received: AdRevenue{adRevenue=" + adRevenue.adRevenue + ", currency='" + WrapUtils.wrapToTag(adRevenue.currency.getCurrencyCode()) + "', adType=" + WrapUtils.wrapToTag(adRevenue.adType) + ", adNetwork='" + WrapUtils.wrapToTag(adRevenue.adNetwork) + "', adUnitId='" + WrapUtils.wrapToTag(adRevenue.adUnitId) + "', adUnitName='" + WrapUtils.wrapToTag(adRevenue.adUnitName) + "', adPlacementId='" + WrapUtils.wrapToTag(adRevenue.adPlacementId) + "', adPlacementName='" + WrapUtils.wrapToTag(adRevenue.adPlacementName) + "', precision='" + WrapUtils.wrapToTag(adRevenue.precision) + "', payload=" + AbstractC23995bb.m144926b(adRevenue.payload) + ", autoCollected=" + z2 + "}", new Object[0]);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportECommerce(@NonNull ECommerceEvent eCommerceEvent) {
        String str;
        this.f163742c.info("E-commerce event received: " + eCommerceEvent.getPublicDescription(), new Object[0]);
        C23663Nh c23663Nh = this.f163747h;
        C23925Yg c23925Yg = this.f163741b;
        c23663Nh.getClass();
        for (C23806Th c23806Th : eCommerceEvent.toProto()) {
            C23988b4 c23988b4 = new C23988b4(LoggerStorage.getOrCreatePublicLogger(c23925Yg.f164187b.getApiKey()));
            EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
            c23988b4.f163861d = 41000;
            c23988b4.f163859b = c23988b4.m144900e(Base64Utils.compressBase64(MessageNano.toByteArray((MessageNano) c23806Th.f163885a)));
            c23988b4.f163864g = c23806Th.f163886b.getBytesTruncated();
            C23755Re c23755Re = new C23755Re(c23925Yg.f164186a);
            CounterConfiguration counterConfiguration = new CounterConfiguration(c23925Yg.f164187b);
            synchronized (c23925Yg) {
                str = c23925Yg.f164216f;
            }
            c23663Nh.m144411a(new C23710Pg(c23988b4, false, 1, null, new C23925Yg(c23755Re, counterConfiguration, str)));
        }
    }

    @Override // io.appmetrica.analytics.plugins.IPluginReporter
    public final void reportError(@NonNull PluginErrorDetails pluginErrorDetails, @Nullable String str) {
        C23644Mm c23644MmM144942a;
        C23998be c23998be = this.f163751l;
        if (pluginErrorDetails != null) {
            c23644MmM144942a = c23998be.m144942a(pluginErrorDetails);
        } else {
            c23998be.getClass();
            c23644MmM144942a = null;
        }
        C23828Uf c23828Uf = new C23828Uf(str, c23644MmM144942a);
        C23663Nh c23663Nh = this.f163747h;
        byte[] byteArray = MessageNano.toByteArray(this.f163744e.fromModel(c23828Uf));
        PublicLogger publicLogger = this.f163742c;
        Set set = AbstractC24442s9.f165690a;
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
        C23988b4 c23988b4 = new C23988b4(byteArray, str, 5896, publicLogger);
        C23925Yg c23925Yg = this.f163741b;
        c23663Nh.getClass();
        c23663Nh.m144413a(C23663Nh.m144410a(c23988b4, c23925Yg), c23925Yg, 1, null);
        this.f163742c.info("Error from plugin received: %s", WrapUtils.wrapToTag(str));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportError(@NonNull String str, @Nullable String str2) {
        reportError(str, str2, (Throwable) null);
    }

    @Override // io.appmetrica.analytics.plugins.IPluginReporter
    public final void reportError(@NonNull String str, @Nullable String str2, @Nullable PluginErrorDetails pluginErrorDetails) {
        C23644Mm c23644MmM144942a;
        C23998be c23998be = this.f163751l;
        if (pluginErrorDetails != null) {
            c23644MmM144942a = c23998be.m144942a(pluginErrorDetails);
        } else {
            c23998be.getClass();
            c23644MmM144942a = null;
        }
        C24491u6 c24491u6 = new C24491u6(new C23828Uf(str2, c23644MmM144942a), str);
        C23663Nh c23663Nh = this.f163747h;
        byte[] byteArray = MessageNano.toByteArray(this.f163745f.fromModel(c24491u6));
        PublicLogger publicLogger = this.f163742c;
        Set set = AbstractC24442s9.f165690a;
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
        C23988b4 c23988b4 = new C23988b4(byteArray, str2, 5896, publicLogger);
        C23925Yg c23925Yg = this.f163741b;
        c23663Nh.getClass();
        c23663Nh.m144413a(C23663Nh.m144410a(c23988b4, c23925Yg), c23925Yg, 1, null);
        this.f163742c.info("Error with identifier: %s from plugin received: %s", str, WrapUtils.wrapToTag(str2));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportError(@NonNull String str, @Nullable String str2, @Nullable Throwable th) {
        C24491u6 c24491u6 = new C24491u6(new C23828Uf(str2, m144483a(th)), str);
        C23663Nh c23663Nh = this.f163747h;
        byte[] byteArray = MessageNano.toByteArray(this.f163745f.fromModel(c24491u6));
        PublicLogger publicLogger = this.f163742c;
        Set set = AbstractC24442s9.f165690a;
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
        C23988b4 c23988b4 = new C23988b4(byteArray, str2, 5896, publicLogger);
        C23925Yg c23925Yg = this.f163741b;
        c23663Nh.getClass();
        c23663Nh.m144413a(C23663Nh.m144410a(c23988b4, c23925Yg), c23925Yg, 1, null);
        this.f163742c.info("Error received: id: %s, message: %s", WrapUtils.wrapToTag(str), WrapUtils.wrapToTag(str2));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportError(@NonNull String str, @Nullable Throwable th) {
        C23828Uf c23828Uf = new C23828Uf(str, m144483a(th));
        C23663Nh c23663Nh = this.f163747h;
        byte[] byteArray = MessageNano.toByteArray(this.f163744e.fromModel(c23828Uf));
        PublicLogger publicLogger = this.f163742c;
        Set set = AbstractC24442s9.f165690a;
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
        C23988b4 c23988b4 = new C23988b4(byteArray, str, 5892, publicLogger);
        C23925Yg c23925Yg = this.f163741b;
        c23663Nh.getClass();
        c23663Nh.m144413a(C23663Nh.m144410a(c23988b4, c23925Yg), c23925Yg, 1, null);
        this.f163742c.info("Error received: %s", WrapUtils.wrapToTag(str));
    }

    @Override // io.appmetrica.analytics.IModuleReporter
    public final void reportEvent(@NonNull ModuleEvent moduleEvent) {
        if (f163738m.contains(Integer.valueOf(moduleEvent.getType()))) {
            return;
        }
        int type = moduleEvent.getType();
        String name = moduleEvent.getName();
        String value = moduleEvent.getValue();
        Map<String, Object> environment = moduleEvent.getEnvironment();
        Map<String, byte[]> extras = moduleEvent.getExtras();
        PublicLogger publicLogger = this.f163742c;
        Set set = AbstractC24442s9.f165690a;
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
        C23988b4 c23988b4 = new C23988b4(value, name, Segment.SIZE, type, publicLogger);
        c23988b4.f163860c = AbstractC23995bb.m144926b(environment);
        if (extras != null) {
            c23988b4.f163873p = extras;
        }
        this.f163747h.m144413a(c23988b4, this.f163741b, moduleEvent.getServiceDataReporterType(), moduleEvent.getAttributes());
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportEvent(@NonNull String str) {
        this.f163742c.info("Event received: " + WrapUtils.wrapToTag(str), new Object[0]);
        C23663Nh c23663Nh = this.f163747h;
        PublicLogger publicLogger = this.f163742c;
        Set set = AbstractC24442s9.f165690a;
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
        C23988b4 c23988b4 = new C23988b4("", str, 1, 0, publicLogger);
        C23925Yg c23925Yg = this.f163741b;
        c23663Nh.getClass();
        c23663Nh.m144413a(C23663Nh.m144410a(c23988b4, c23925Yg), c23925Yg, 1, null);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportEvent(@NonNull String str, String str2) {
        this.f163742c.info("Event received: " + WrapUtils.wrapToTag(str) + ". With value: " + WrapUtils.wrapToTag(str2), new Object[0]);
        C23663Nh c23663Nh = this.f163747h;
        PublicLogger publicLogger = this.f163742c;
        Set set = AbstractC24442s9.f165690a;
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
        C23988b4 c23988b4 = new C23988b4(str2, str, 1, 0, publicLogger);
        C23925Yg c23925Yg = this.f163741b;
        c23663Nh.getClass();
        c23663Nh.m144413a(C23663Nh.m144410a(c23988b4, c23925Yg), c23925Yg, 1, null);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportEvent(@NonNull String str, @Nullable Map<String, Object> map) {
        C23663Nh c23663Nh = this.f163747h;
        PublicLogger publicLogger = this.f163742c;
        Set set = AbstractC24442s9.f165690a;
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
        c23663Nh.m144413a(new C23988b4("", str, 1, 0, publicLogger), this.f163741b, 1, map);
        PublicLogger publicLogger2 = this.f163742c;
        StringBuilder sb = new StringBuilder("Event received: ");
        sb.append(WrapUtils.wrapToTag(str));
        sb.append(". With value: ");
        sb.append(WrapUtils.wrapToTag(map == null ? null : map.toString()));
        publicLogger2.info(sb.toString(), new Object[0]);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportRevenue(@NonNull Revenue revenue) {
        String str;
        C24056di c24056di = AbstractC23696P2.f163695a;
        c24056di.getClass();
        C24300mn c24300mnMo143960a = c24056di.mo143960a(revenue);
        if (!c24300mnMo143960a.f165360a) {
            this.f163742c.warning("Passed revenue is not valid. Reason: " + c24300mnMo143960a.f165361b, new Object[0]);
            return;
        }
        C23663Nh c23663Nh = this.f163747h;
        C24082ei c24082ei = new C24082ei(revenue, this.f163742c);
        C23925Yg c23925Yg = this.f163741b;
        c23663Nh.getClass();
        C23988b4 c23988b4M144891a = C23988b4.m144891a(LoggerStorage.getOrCreatePublicLogger(c23925Yg.f164187b.getApiKey()), c24082ei);
        C23755Re c23755Re = new C23755Re(c23925Yg.f164186a);
        CounterConfiguration counterConfiguration = new CounterConfiguration(c23925Yg.f164187b);
        synchronized (c23925Yg) {
            str = c23925Yg.f164216f;
        }
        c23663Nh.m144411a(new C23710Pg(c23988b4M144891a, false, 1, null, new C23925Yg(c23755Re, counterConfiguration, str)));
        this.f163742c.info("Revenue received for productID: " + WrapUtils.wrapToTag(revenue.productID) + " of quantity: " + WrapUtils.wrapToTag(revenue.quantity) + " with price (in micros): " + revenue.priceMicros + " " + revenue.currency, new Object[0]);
    }

    @Override // io.appmetrica.analytics.plugins.IPluginReporter
    public final void reportUnhandledException(@NonNull PluginErrorDetails pluginErrorDetails) {
        C23644Mm c23644MmM144942a = this.f163751l.m144942a(pluginErrorDetails);
        C23663Nh c23663Nh = this.f163747h;
        C23402Cm c23402Cm = c23644MmM144942a.f163586a;
        String str = c23402Cm != null ? (String) WrapUtils.getOrDefault(c23402Cm.f163071a, "") : "";
        byte[] byteArray = MessageNano.toByteArray(this.f163743d.fromModel(c23644MmM144942a));
        PublicLogger publicLogger = this.f163742c;
        Set set = AbstractC24442s9.f165690a;
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
        C23988b4 c23988b4 = new C23988b4(byteArray, str, 5891, publicLogger);
        C23925Yg c23925Yg = this.f163741b;
        c23663Nh.getClass();
        c23663Nh.m144413a(C23663Nh.m144410a(c23988b4, c23925Yg), c23925Yg, 1, null);
        this.f163742c.info("Crash from plugin received: %s", WrapUtils.wrapToTag(pluginErrorDetails.getMessage()));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportUnhandledException(@NonNull Throwable th) {
        C23644Mm c23644MmM144482a = AbstractC23716Pm.m144482a(th, new C23788T(null, null, this.f163749j.m144637b()), null, (String) this.f163750k.f163454a.m144567a(), (Boolean) this.f163750k.f163455b.m144567a());
        C23663Nh c23663Nh = this.f163747h;
        C23925Yg c23925Yg = this.f163741b;
        c23663Nh.f163622d.m145156b();
        c23663Nh.m144411a(c23663Nh.f163620b.m144454a(c23644MmM144482a, c23925Yg));
        this.f163742c.info("Unhandled exception received: " + c23644MmM144482a, new Object[0]);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportUserProfile(@NonNull UserProfile userProfile) {
        String str;
        C23955Zm c23955Zm = new C23955Zm(C23955Zm.f164326c);
        Iterator<UserProfileUpdate<? extends InterfaceC23980an>> it = userProfile.getUserProfileUpdates().iterator();
        while (it.hasNext()) {
            InterfaceC23980an userProfileUpdatePatcher = it.next().getUserProfileUpdatePatcher();
            ((AbstractC24051dd) userProfileUpdatePatcher).f164596e = this.f163742c;
            userProfileUpdatePatcher.mo144207a(c23955Zm);
        }
        C24087en c24087en = new C24087en();
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < c23955Zm.f164327a.size(); i3++) {
            SparseArray sparseArray = c23955Zm.f164327a;
            Iterator it2 = ((HashMap) sparseArray.get(sparseArray.keyAt(i3))).values().iterator();
            while (it2.hasNext()) {
                arrayList.add((C24007bn) it2.next());
            }
        }
        c24087en.f164757a = (C24007bn[]) arrayList.toArray(new C24007bn[arrayList.size()]);
        C24300mn c24300mnMo143960a = f163739n.mo143960a(c24087en);
        if (!c24300mnMo143960a.f165360a) {
            this.f163742c.warning("UserInfo wasn't sent because " + c24300mnMo143960a.f165361b, new Object[0]);
            return;
        }
        C23663Nh c23663Nh = this.f163747h;
        C23925Yg c23925Yg = this.f163741b;
        c23663Nh.getClass();
        C23794T5 c23794t5M144889a = C23988b4.m144889a(c24087en);
        C23755Re c23755Re = new C23755Re(c23925Yg.f164186a);
        CounterConfiguration counterConfiguration = new CounterConfiguration(c23925Yg.f164187b);
        synchronized (c23925Yg) {
            str = c23925Yg.f164216f;
        }
        c23663Nh.m144411a(new C23710Pg(c23794t5M144889a, false, 1, null, new C23925Yg(c23755Re, counterConfiguration, str)));
        this.f163742c.info("User profile received", new Object[0]);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void resumeSession() {
        m144487d(null);
        this.f163742c.info("Resume session", new Object[0]);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void sendEventsBuffer() {
        this.f163742c.info("Send event buffer", new Object[0]);
        C23663Nh c23663Nh = this.f163747h;
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
        PublicLogger publicLogger = this.f163742c;
        Set set = AbstractC24442s9.f165690a;
        C23988b4 c23988b4 = new C23988b4("", "", 256, 0, publicLogger);
        C23925Yg c23925Yg = this.f163741b;
        c23663Nh.getClass();
        c23663Nh.m144413a(C23663Nh.m144410a(c23988b4, c23925Yg), c23925Yg, 1, null);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void setDataSendingEnabled(boolean z2) {
        this.f163741b.f164187b.setDataSendingEnabled(z2);
        this.f163742c.info("Updated data sending enabled: %s", Boolean.valueOf(z2));
    }

    @Override // io.appmetrica.analytics.IModuleReporter
    public final void setSessionExtra(@NonNull String str, @Nullable byte[] bArr) {
        C23663Nh c23663Nh = this.f163747h;
        PublicLogger publicLogger = this.f163742c;
        Set set = AbstractC24442s9.f165690a;
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
        C23988b4 c23988b4 = new C23988b4("", null, 8193, 0, publicLogger);
        if (bArr == null) {
            bArr = new byte[0];
        }
        c23988b4.f163873p = Collections.singletonMap(str, bArr);
        C23925Yg c23925Yg = this.f163741b;
        c23663Nh.getClass();
        c23663Nh.m144413a(C23663Nh.m144410a(c23988b4, c23925Yg), c23925Yg, 1, null);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void setUserProfileID(@Nullable String str) {
        String str2;
        C23663Nh c23663Nh = this.f163747h;
        C23925Yg c23925Yg = this.f163741b;
        c23663Nh.getClass();
        C23988b4 c23988b4 = new C23988b4(LoggerStorage.getOrCreatePublicLogger(c23925Yg.f164187b.getApiKey()));
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
        c23988b4.f163861d = 40962;
        c23988b4.mo144608c(str);
        c23988b4.f163859b = c23988b4.m144900e(str);
        C23755Re c23755Re = new C23755Re(c23925Yg.f164186a);
        CounterConfiguration counterConfiguration = new CounterConfiguration(c23925Yg.f164187b);
        synchronized (c23925Yg) {
            str2 = c23925Yg.f164216f;
        }
        c23663Nh.m144411a(new C23710Pg(c23988b4, false, 1, null, new C23925Yg(c23755Re, counterConfiguration, str2)));
        this.f163742c.info("Set user profile ID: " + WrapUtils.wrapToTag(str), new Object[0]);
    }
}
