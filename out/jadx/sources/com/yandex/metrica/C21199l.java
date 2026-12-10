package com.yandex.metrica;

import android.location.Location;
import com.yandex.metrica.impl.p356ob.C20345U2;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.l */
/* JADX INFO: loaded from: classes9.dex */
public class C21199l extends YandexMetricaConfig {

    /* JADX INFO: renamed from: a */
    public final String f149432a;

    /* JADX INFO: renamed from: b */
    public final Map f149433b;

    /* JADX INFO: renamed from: c */
    public final String f149434c;

    /* JADX INFO: renamed from: d */
    public final List f149435d;

    /* JADX INFO: renamed from: e */
    public final Integer f149436e;

    /* JADX INFO: renamed from: f */
    public final Integer f149437f;

    /* JADX INFO: renamed from: g */
    public final Integer f149438g;

    /* JADX INFO: renamed from: h */
    public final Map f149439h;

    /* JADX INFO: renamed from: i */
    public final Boolean f149440i;

    /* JADX INFO: renamed from: j */
    public final Boolean f149441j;

    /* JADX INFO: renamed from: k */
    public final Boolean f149442k;

    /* JADX INFO: renamed from: l */
    public final InterfaceC19812f f149443l;

    /* JADX INFO: renamed from: com.yandex.metrica.l$b */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private YandexMetricaConfig.Builder f149444a;

        /* JADX INFO: renamed from: b */
        private String f149445b;

        /* JADX INFO: renamed from: c */
        private List f149446c;

        /* JADX INFO: renamed from: d */
        private Integer f149447d;

        /* JADX INFO: renamed from: e */
        private Map f149448e;

        /* JADX INFO: renamed from: f */
        public String f149449f;

        /* JADX INFO: renamed from: g */
        private Integer f149450g;

        /* JADX INFO: renamed from: h */
        private Integer f149451h;

        /* JADX INFO: renamed from: i */
        private LinkedHashMap f149452i = new LinkedHashMap();

        /* JADX INFO: renamed from: j */
        private Boolean f149453j;

        /* JADX INFO: renamed from: k */
        private Boolean f149454k;

        /* JADX INFO: renamed from: l */
        private Boolean f149455l;

        /* JADX INFO: renamed from: m */
        private InterfaceC19812f f149456m;

        protected b(String str) {
            this.f149444a = YandexMetricaConfig.newConfigBuilder(str);
        }

        /* JADX INFO: renamed from: C */
        static /* synthetic */ void m133588C(b bVar) {
        }

        /* JADX INFO: renamed from: u */
        static /* synthetic */ void m133599u(b bVar) {
        }

        /* JADX INFO: renamed from: A */
        public b m133602A(boolean z2) {
            this.f149444a.withLocationTracking(z2);
            return this;
        }

        /* JADX INFO: renamed from: B */
        public b m133603B(boolean z2) {
            this.f149444a.withNativeCrashReporting(z2);
            return this;
        }

        /* JADX INFO: renamed from: D */
        public b m133604D(boolean z2) {
            this.f149454k = Boolean.valueOf(z2);
            return this;
        }

        /* JADX INFO: renamed from: F */
        public b m133605F(boolean z2) {
            this.f149444a.withRevenueAutoTrackingEnabled(z2);
            return this;
        }

        /* JADX INFO: renamed from: H */
        public b m133606H(boolean z2) {
            this.f149444a.withSessionsAutoTrackingEnabled(z2);
            return this;
        }

        /* JADX INFO: renamed from: J */
        public b m133607J(boolean z2) {
            this.f149444a.withStatisticsSending(z2);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public b m133608b(int i3) {
            if (i3 < 0) {
                throw new IllegalArgumentException(String.format(Locale.US, "Invalid %1$s. %1$s should be positive.", "App Build Number"));
            }
            this.f149447d = Integer.valueOf(i3);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m133609c(Location location) {
            this.f149444a.withLocation(location);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m133610d(PreloadInfo preloadInfo) {
            this.f149444a.withPreloadInfo(preloadInfo);
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m133611e(InterfaceC19812f interfaceC19812f) {
            this.f149456m = interfaceC19812f;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public b m133612f(String str) {
            this.f149444a.withAppVersion(str);
            return this;
        }

        /* JADX INFO: renamed from: g */
        public b m133613g(String str, String str2) {
            this.f149452i.put(str, str2);
            return this;
        }

        /* JADX INFO: renamed from: h */
        public b m133614h(List list) {
            this.f149446c = list;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public b m133615i(Map map, Boolean bool) {
            this.f149453j = bool;
            this.f149448e = map;
            return this;
        }

        /* JADX INFO: renamed from: j */
        public b m133616j(boolean z2) {
            this.f149444a.handleFirstActivationAsUpdate(z2);
            return this;
        }

        /* JADX INFO: renamed from: k */
        public C21199l m133617k() {
            return new C21199l(this);
        }

        /* JADX INFO: renamed from: l */
        public b m133618l() {
            this.f149444a.withLogs();
            return this;
        }

        /* JADX INFO: renamed from: m */
        public b m133619m(int i3) {
            this.f149450g = Integer.valueOf(i3);
            return this;
        }

        /* JADX INFO: renamed from: n */
        public b m133620n(String str) {
            this.f149445b = str;
            return this;
        }

        /* JADX INFO: renamed from: o */
        public b m133621o(String str, String str2) {
            this.f149444a.withErrorEnvironmentValue(str, str2);
            return this;
        }

        /* JADX INFO: renamed from: p */
        public b m133622p(boolean z2) {
            this.f149455l = Boolean.valueOf(z2);
            return this;
        }

        /* JADX INFO: renamed from: r */
        public b m133623r(int i3) {
            this.f149451h = Integer.valueOf(i3);
            return this;
        }

        /* JADX INFO: renamed from: s */
        public b m133624s(String str) {
            this.f149444a.withUserProfileID(str);
            return this;
        }

        /* JADX INFO: renamed from: t */
        public b m133625t(boolean z2) {
            this.f149444a.withAppOpenTrackingEnabled(z2);
            return this;
        }

        /* JADX INFO: renamed from: v */
        public b m133626v(int i3) {
            this.f149444a.withMaxReportsInDatabaseCount(i3);
            return this;
        }

        /* JADX INFO: renamed from: w */
        public b m133627w(boolean z2) {
            this.f149444a.withCrashReporting(z2);
            return this;
        }

        /* JADX INFO: renamed from: z */
        public b m133628z(int i3) {
            this.f149444a.withSessionTimeout(i3);
            return this;
        }
    }

    public C21199l(YandexMetricaConfig yandexMetricaConfig) {
        super(yandexMetricaConfig);
        this.f149432a = null;
        this.f149433b = null;
        this.f149436e = null;
        this.f149437f = null;
        this.f149438g = null;
        this.f149434c = null;
        this.f149439h = null;
        this.f149440i = null;
        this.f149441j = null;
        this.f149435d = null;
        this.f149442k = null;
        this.f149443l = null;
    }

    private C21199l(b bVar) {
        super(bVar.f149444a);
        this.f149436e = bVar.f149447d;
        List list = bVar.f149446c;
        this.f149435d = list == null ? null : Collections.unmodifiableList(list);
        this.f149432a = bVar.f149445b;
        Map map = bVar.f149448e;
        this.f149433b = map != null ? Collections.unmodifiableMap(map) : null;
        this.f149438g = bVar.f149451h;
        this.f149437f = bVar.f149450g;
        this.f149434c = bVar.f149449f;
        this.f149439h = Collections.unmodifiableMap(bVar.f149452i);
        this.f149440i = bVar.f149453j;
        this.f149441j = bVar.f149454k;
        b.m133599u(bVar);
        this.f149442k = bVar.f149455l;
        this.f149443l = bVar.f149456m;
        b.m133588C(bVar);
    }

    /* JADX INFO: renamed from: a */
    public static b m133586a(YandexMetricaConfig yandexMetricaConfig) {
        b bVar = new b(yandexMetricaConfig.apiKey);
        if (C20345U2.m131418a((Object) yandexMetricaConfig.appVersion)) {
            bVar.m133612f(yandexMetricaConfig.appVersion);
        }
        if (C20345U2.m131418a(yandexMetricaConfig.sessionTimeout)) {
            bVar.m133628z(yandexMetricaConfig.sessionTimeout.intValue());
        }
        if (C20345U2.m131418a(yandexMetricaConfig.crashReporting)) {
            bVar.m133627w(yandexMetricaConfig.crashReporting.booleanValue());
        }
        if (C20345U2.m131418a(yandexMetricaConfig.nativeCrashReporting)) {
            bVar.m133603B(yandexMetricaConfig.nativeCrashReporting.booleanValue());
        }
        if (C20345U2.m131418a(yandexMetricaConfig.location)) {
            bVar.m133609c(yandexMetricaConfig.location);
        }
        if (C20345U2.m131418a(yandexMetricaConfig.locationTracking)) {
            bVar.m133602A(yandexMetricaConfig.locationTracking.booleanValue());
        }
        if (C20345U2.m131418a(yandexMetricaConfig.logs) && yandexMetricaConfig.logs.booleanValue()) {
            bVar.m133618l();
        }
        if (C20345U2.m131418a(yandexMetricaConfig.preloadInfo)) {
            bVar.m133610d(yandexMetricaConfig.preloadInfo);
        }
        if (C20345U2.m131418a(yandexMetricaConfig.firstActivationAsUpdate)) {
            bVar.m133616j(yandexMetricaConfig.firstActivationAsUpdate.booleanValue());
        }
        if (C20345U2.m131418a(yandexMetricaConfig.statisticsSending)) {
            bVar.m133607J(yandexMetricaConfig.statisticsSending.booleanValue());
        }
        if (C20345U2.m131418a(yandexMetricaConfig.maxReportsInDatabaseCount)) {
            bVar.m133626v(yandexMetricaConfig.maxReportsInDatabaseCount.intValue());
        }
        if (C20345U2.m131418a((Object) yandexMetricaConfig.errorEnvironment)) {
            for (Map.Entry<String, String> entry : yandexMetricaConfig.errorEnvironment.entrySet()) {
                bVar.m133621o(entry.getKey(), entry.getValue());
            }
        }
        if (C20345U2.m131418a((Object) yandexMetricaConfig.userProfileID)) {
            bVar.m133624s(yandexMetricaConfig.userProfileID);
        }
        if (C20345U2.m131418a(yandexMetricaConfig.revenueAutoTrackingEnabled)) {
            bVar.m133605F(yandexMetricaConfig.revenueAutoTrackingEnabled.booleanValue());
        }
        if (C20345U2.m131418a(yandexMetricaConfig.sessionsAutoTrackingEnabled)) {
            bVar.m133606H(yandexMetricaConfig.sessionsAutoTrackingEnabled.booleanValue());
        }
        if (C20345U2.m131418a(yandexMetricaConfig.appOpenTrackingEnabled)) {
            bVar.m133625t(yandexMetricaConfig.appOpenTrackingEnabled.booleanValue());
        }
        if (yandexMetricaConfig instanceof C21199l) {
            C21199l c21199l = (C21199l) yandexMetricaConfig;
            if (C20345U2.m131418a((Object) c21199l.f149435d)) {
                bVar.m133614h(c21199l.f149435d);
            }
            if (C20345U2.m131418a(c21199l.f149443l)) {
                bVar.m133611e(c21199l.f149443l);
            }
            C20345U2.m131418a((Object) null);
        }
        return bVar;
    }

    /* JADX INFO: renamed from: b */
    public static b m133587b(String str) {
        return new b(str);
    }
}
