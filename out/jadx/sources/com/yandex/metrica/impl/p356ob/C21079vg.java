package com.yandex.metrica.impl.p356ob;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.util.Log;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.mbridge.msdk.out.reveue.MBridgeRevenueParamsEntity;
import com.yandex.metrica.AppMetricaDeviceIDListener;
import com.yandex.metrica.C19817i;
import com.yandex.metrica.C21197j;
import com.yandex.metrica.C21199l;
import com.yandex.metrica.DeferredDeeplinkListener;
import com.yandex.metrica.DeferredDeeplinkParametersListener;
import com.yandex.metrica.IReporter;
import com.yandex.metrica.ReporterConfig;
import com.yandex.metrica.Revenue;
import com.yandex.metrica.YandexMetricaConfig;
import com.yandex.metrica.ecommerce.ECommerceEvent;
import com.yandex.metrica.profile.UserProfile;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vg */
/* JADX INFO: loaded from: classes14.dex */
public final class C21079vg extends C20863ng {

    /* JADX INFO: renamed from: i */
    @NonNull
    private final C20971rg f148975i;

    /* JADX INFO: renamed from: j */
    private final C21160yg f148976j;

    /* JADX INFO: renamed from: k */
    private final C21133xg f148977k;

    /* JADX INFO: renamed from: l */
    @NonNull
    private final C20046I2 f148978l;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vg$A */
    /* JADX INFO: loaded from: classes9.dex */
    class A implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C21143y.c f148979a;

        A(C21143y.c cVar) {
            this.f148979a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            C21079vg.m133174a(C21079vg.this).mo130661a(this.f148979a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vg$B */
    class B implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f148981a;

        B(String str) {
            this.f148981a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C21079vg.m133174a(C21079vg.this).reportEvent(this.f148981a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vg$C */
    /* JADX INFO: loaded from: classes7.dex */
    class C implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f148983a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f148984b;

        C(String str, String str2) {
            this.f148983a = str;
            this.f148984b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            C21079vg.m133174a(C21079vg.this).reportEvent(this.f148983a, this.f148984b);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vg$D */
    /* JADX INFO: loaded from: classes9.dex */
    class D implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f148986a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ List f148987b;

        D(String str, List list) {
            this.f148986a = str;
            this.f148987b = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            C21079vg.m133174a(C21079vg.this).reportEvent(this.f148986a, C20345U2.m131411a(this.f148987b));
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vg$E */
    /* JADX INFO: loaded from: classes2.dex */
    class E implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f148989a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Throwable f148990b;

        E(String str, Throwable th) {
            this.f148989a = str;
            this.f148990b = th;
        }

        @Override // java.lang.Runnable
        public void run() {
            C21079vg.m133174a(C21079vg.this).reportError(this.f148989a, this.f148990b);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vg$a, reason: case insensitive filesystem */
    /* JADX INFO: loaded from: classes11.dex */
    class RunnableC28468a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f148992a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f148993b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Throwable f148994c;

        RunnableC28468a(String str, String str2, Throwable th) {
            this.f148992a = str;
            this.f148993b = str2;
            this.f148994c = th;
        }

        @Override // java.lang.Runnable
        public void run() {
            C21079vg.m133174a(C21079vg.this).reportError(this.f148992a, this.f148993b, this.f148994c);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vg$b, reason: case insensitive filesystem */
    /* JADX INFO: loaded from: classes13.dex */
    class RunnableC28469b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Throwable f148996a;

        RunnableC28469b(Throwable th) {
            this.f148996a = th;
        }

        @Override // java.lang.Runnable
        public void run() {
            C21079vg.m133174a(C21079vg.this).reportUnhandledException(this.f148996a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vg$c, reason: case insensitive filesystem */
    class RunnableC28470c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f148998a;

        RunnableC28470c(String str) {
            this.f148998a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C21079vg.m133174a(C21079vg.this).mo130559c(this.f148998a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vg$d, reason: case insensitive filesystem */
    /* JADX INFO: loaded from: classes3.dex */
    class RunnableC28471d implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Intent f149000a;

        RunnableC28471d(Intent intent) {
            this.f149000a = intent;
        }

        @Override // java.lang.Runnable
        public void run() {
            C21079vg.m133176c(C21079vg.this).m133000a().m132836a(this.f149000a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vg$e, reason: case insensitive filesystem */
    /* JADX INFO: loaded from: classes7.dex */
    class RunnableC28472e implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f149002a;

        RunnableC28472e(String str) {
            this.f149002a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C21079vg.m133176c(C21079vg.this).m133000a().m132837a(this.f149002a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vg$f */
    class f implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Intent f149004a;

        f(Intent intent) {
            this.f149004a = intent;
        }

        @Override // java.lang.Runnable
        public void run() {
            C21079vg.m133176c(C21079vg.this).m133000a().m132836a(this.f149004a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vg$g */
    /* JADX INFO: loaded from: classes2.dex */
    class g implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f149006a;

        g(String str) {
            this.f149006a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C21079vg.m133174a(C21079vg.this).mo130662a(this.f149006a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vg$h */
    /* JADX INFO: loaded from: classes8.dex */
    class h implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Location f149008a;

        h(Location location) {
            this.f149008a = location;
        }

        @Override // java.lang.Runnable
        public void run() {
            C21025tg c21025tgM132682e = C21079vg.this.m132682e();
            Location location = this.f149008a;
            c21025tgM132682e.getClass();
            C20796l3.m132538a(location);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vg$i */
    /* JADX INFO: loaded from: classes11.dex */
    class i implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ boolean f149010a;

        i(boolean z2) {
            this.f149010a = z2;
        }

        @Override // java.lang.Runnable
        public void run() {
            C21025tg c21025tgM132682e = C21079vg.this.m132682e();
            boolean z2 = this.f149010a;
            c21025tgM132682e.getClass();
            C20796l3.m132541a(z2);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vg$j */
    /* JADX INFO: loaded from: classes9.dex */
    class j implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ boolean f149012a;

        j(boolean z2) {
            this.f149012a = z2;
        }

        @Override // java.lang.Runnable
        public void run() {
            C21025tg c21025tgM132682e = C21079vg.this.m132682e();
            boolean z2 = this.f149012a;
            c21025tgM132682e.getClass();
            C20796l3.m132541a(z2);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vg$k */
    /* JADX INFO: loaded from: classes13.dex */
    class k implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f149014a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ YandexMetricaConfig f149015b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C21199l f149016c;

        k(Context context, YandexMetricaConfig yandexMetricaConfig, C21199l c21199l) {
            this.f149014a = context;
            this.f149015b = yandexMetricaConfig;
            this.f149016c = c21199l;
        }

        @Override // java.lang.Runnable
        public void run() {
            C21025tg c21025tgM132682e = C21079vg.this.m132682e();
            Context context = this.f149014a;
            c21025tgM132682e.getClass();
            C20796l3.m132537a(context).m132559b(this.f149015b, C21079vg.this.m132680c().m133081a(this.f149016c));
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vg$l */
    /* JADX INFO: loaded from: classes3.dex */
    class l implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ boolean f149018a;

        l(boolean z2) {
            this.f149018a = z2;
        }

        @Override // java.lang.Runnable
        public void run() {
            C21025tg c21025tgM132682e = C21079vg.this.m132682e();
            boolean z2 = this.f149018a;
            c21025tgM132682e.getClass();
            C20796l3.m132545c(z2);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vg$m */
    /* JADX INFO: loaded from: classes7.dex */
    class m implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f149020a;

        m(String str) {
            this.f149020a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C21025tg c21025tgM132682e = C21079vg.this.m132682e();
            String str = this.f149020a;
            c21025tgM132682e.getClass();
            C20796l3.m132539a(str);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vg$n */
    class n implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ UserProfile f149022a;

        n(UserProfile userProfile) {
            this.f149022a = userProfile;
        }

        @Override // java.lang.Runnable
        public void run() {
            C21079vg.m133174a(C21079vg.this).reportUserProfile(this.f149022a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vg$o */
    /* JADX INFO: loaded from: classes6.dex */
    class o implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Revenue f149024a;

        o(Revenue revenue) {
            this.f149024a = revenue;
        }

        @Override // java.lang.Runnable
        public void run() {
            C21079vg.m133174a(C21079vg.this).reportRevenue(this.f149024a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vg$p */
    /* JADX INFO: loaded from: classes.dex */
    class p implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ECommerceEvent f149026a;

        p(ECommerceEvent eCommerceEvent) {
            this.f149026a = eCommerceEvent;
        }

        @Override // java.lang.Runnable
        public void run() {
            C21079vg.m133174a(C21079vg.this).reportECommerce(this.f149026a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vg$q */
    /* JADX INFO: loaded from: classes11.dex */
    class q implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ DeferredDeeplinkParametersListener f149028a;

        q(DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
            this.f149028a = deferredDeeplinkParametersListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C21079vg.this.m132682e().getClass();
            C20796l3.m132551k().m132555a(this.f149028a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vg$r */
    /* JADX INFO: loaded from: classes8.dex */
    class r implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ DeferredDeeplinkListener f149030a;

        r(DeferredDeeplinkListener deferredDeeplinkListener) {
            this.f149030a = deferredDeeplinkListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C21079vg.this.m132682e().getClass();
            C20796l3.m132551k().m132554a(this.f149030a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vg$s */
    /* JADX INFO: loaded from: classes9.dex */
    class s implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AppMetricaDeviceIDListener f149032a;

        s(AppMetricaDeviceIDListener appMetricaDeviceIDListener) {
            this.f149032a = appMetricaDeviceIDListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C21079vg.this.m132682e().getClass();
            C20796l3.m132551k().m132558b(this.f149032a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vg$t */
    /* JADX INFO: loaded from: classes2.dex */
    class t implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f149034a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f149035b;

        t(String str, String str2) {
            this.f149034a = str;
            this.f149035b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            C21025tg c21025tgM132682e = C21079vg.this.m132682e();
            String str = this.f149034a;
            String str2 = this.f149035b;
            c21025tgM132682e.getClass();
            C20796l3.m132540a(str, str2);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vg$u */
    class u implements Runnable {
        u() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C21079vg.m133174a(C21079vg.this).mo130660a(C21079vg.this.m132685h());
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vg$v */
    /* JADX INFO: loaded from: classes6.dex */
    class v implements Runnable {
        v() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C21079vg.m133174a(C21079vg.this).sendEventsBuffer();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vg$w */
    /* JADX INFO: loaded from: classes11.dex */
    class w implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f149039a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f149040b;

        w(String str, String str2) {
            this.f149039a = str;
            this.f149040b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            C21079vg.m133174a(C21079vg.this).mo130553a(this.f149039a, this.f149040b);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vg$x */
    /* JADX INFO: loaded from: classes7.dex */
    class x implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f149042a;

        x(String str) {
            this.f149042a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C21079vg.m133174a(C21079vg.this).mo130558b(this.f149042a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vg$y */
    /* JADX INFO: loaded from: classes13.dex */
    class y implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Activity f149044a;

        y(Activity activity) {
            this.f149044a = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            C21079vg.this.f148978l.m130455b(this.f149044a, C21079vg.m133174a(C21079vg.this));
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vg$z */
    /* JADX INFO: loaded from: classes.dex */
    class z implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Activity f149046a;

        z(Activity activity) {
            this.f149046a = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            C21079vg.this.f148978l.m130453a(this.f149046a, C21079vg.m133174a(C21079vg.this));
        }
    }

    public C21079vg(@NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn) {
        this(new C21025tg(), interfaceExecutorC21005sn, new C21160yg(), new C21133xg(), new C20420X2());
    }

    private C21079vg(@NonNull C21025tg c21025tg, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull C21160yg c21160yg, @NonNull C21133xg c21133xg, @NonNull C20420X2 c20420x2) {
        this(c21025tg, interfaceExecutorC21005sn, c21160yg, c21133xg, new C20836mg(c21025tg), new C20971rg(c21025tg), c20420x2, new C21197j(c21025tg, c20420x2), C20944qg.m132813a(), C20442Y.m131616g().m131622f(), C20442Y.m131616g().m131626k(), C20442Y.m131616g().m131621e());
    }

    @VisibleForTesting
    C21079vg(@NonNull C21025tg c21025tg, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull C21160yg c21160yg, @NonNull C21133xg c21133xg, @NonNull C20836mg c20836mg, @NonNull C20971rg c20971rg, @NonNull C20420X2 c20420x2, @NonNull C21197j c21197j, @NonNull C20944qg c20944qg, @NonNull C21036u0 c21036u0, @NonNull C20046I2 c20046i2, @NonNull C20712i0 c20712i0) {
        super(c21025tg, interfaceExecutorC21005sn, c20836mg, c20420x2, c21197j, c20944qg, c21036u0, c20712i0);
        this.f148977k = c21133xg;
        this.f148976j = c21160yg;
        this.f148975i = c20971rg;
        this.f148978l = c20046i2;
    }

    /* JADX INFO: renamed from: a */
    static InterfaceC20343U0 m133174a(C21079vg c21079vg) {
        c21079vg.m132682e().getClass();
        return C20796l3.m132551k().m132563d().m133001b();
    }

    /* JADX INFO: renamed from: c */
    static C21010t1 m133176c(C21079vg c21079vg) {
        c21079vg.m132682e().getClass();
        return C20796l3.m132551k().m132563d();
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public IReporter m133177a(@NonNull Context context, @NonNull String str) {
        this.f148976j.m133446a(context, str);
        m132679b().m132259a(context);
        return m132683f().m132817a(context, str);
    }

    /* JADX INFO: renamed from: a */
    public void m133178a(@Nullable Activity activity) {
        m132678a().mo130566a(null);
        this.f148976j.getClass();
        m132684g().getClass();
        ((C20978rn) m132681d()).execute(new z(activity));
    }

    /* JADX INFO: renamed from: a */
    public void m133179a(@NonNull Application application) {
        m132678a().mo130566a(null);
        this.f148976j.m133442a(application);
        C21143y.c cVarM133574a = m132684g().m133574a(application);
        ((C20978rn) m132681d()).execute(new A(cVarM133574a));
    }

    /* JADX INFO: renamed from: a */
    public void m133180a(@NonNull Context context, @NonNull ReporterConfig reporterConfig) {
        this.f148976j.m133444a(context, reporterConfig);
        C19817i c19817iM129986c = C19817i.m129986c(reporterConfig);
        m132684g().m133575b(context);
        m132683f().m132816a(context, c19817iM129986c);
    }

    /* JADX INFO: renamed from: a */
    public void m133181a(@NonNull Context context, @NonNull YandexMetricaConfig yandexMetricaConfig) {
        this.f148976j.m133445a(context, yandexMetricaConfig);
        C21199l c21199lM133382a = this.f148977k.m133382a(yandexMetricaConfig instanceof C21199l ? (C21199l) yandexMetricaConfig : new C21199l(yandexMetricaConfig));
        m132684g().m133576c(context, c21199lM133382a);
        ((C20978rn) m132681d()).execute(new k(context, yandexMetricaConfig, c21199lM133382a));
        m132682e().getClass();
        C20796l3.m132550j();
    }

    /* JADX INFO: renamed from: a */
    public void m133182a(@NonNull Context context, boolean z2) {
        this.f148976j.m133443a(context);
        m132684g().m133578e(context);
        ((C20978rn) m132681d()).execute(new j(z2));
    }

    /* JADX INFO: renamed from: a */
    public void m133183a(@NonNull Intent intent) {
        m132678a().mo130566a(null);
        this.f148976j.m133447a(intent);
        m132684g().getClass();
        ((C20978rn) m132681d()).execute(new f(intent));
    }

    /* JADX INFO: renamed from: a */
    public void m133184a(@Nullable Location location) {
        this.f148976j.getClass();
        m132684g().getClass();
        ((C20978rn) m132681d()).execute(new h(location));
    }

    /* JADX INFO: renamed from: a */
    public void m133185a(@NonNull WebView webView) {
        m132678a().mo130566a(null);
        this.f148976j.m133448a(webView);
        m132684g().m133577d(webView, this);
        ((C20978rn) m132681d()).execute(new u());
    }

    /* JADX INFO: renamed from: a */
    public void m133186a(@NonNull AppMetricaDeviceIDListener appMetricaDeviceIDListener) {
        m132678a().mo130566a(null);
        this.f148976j.m133449a(appMetricaDeviceIDListener);
        m132684g().getClass();
        ((C20978rn) m132681d()).execute(new s(appMetricaDeviceIDListener));
    }

    /* JADX INFO: renamed from: a */
    public void m133187a(@NonNull DeferredDeeplinkListener deferredDeeplinkListener) {
        m132678a().mo130566a(null);
        this.f148976j.m133450a(deferredDeeplinkListener);
        m132684g().getClass();
        ((C20978rn) m132681d()).execute(new r(deferredDeeplinkListener));
    }

    /* JADX INFO: renamed from: a */
    public void m133188a(@NonNull DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        m132678a().mo130566a(null);
        this.f148976j.m133451a(deferredDeeplinkParametersListener);
        m132684g().getClass();
        ((C20978rn) m132681d()).execute(new q(deferredDeeplinkParametersListener));
    }

    /* JADX INFO: renamed from: a */
    public void m133189a(@NonNull Revenue revenue) {
        m132678a().mo130566a(null);
        this.f148976j.reportRevenue(revenue);
        m132684g().getClass();
        ((C20978rn) m132681d()).execute(new o(revenue));
    }

    /* JADX INFO: renamed from: a */
    public void m133190a(@NonNull ECommerceEvent eCommerceEvent) {
        m132678a().mo130566a(null);
        this.f148976j.reportECommerce(eCommerceEvent);
        m132684g().getClass();
        ((C20978rn) m132681d()).execute(new p(eCommerceEvent));
    }

    /* JADX INFO: renamed from: a */
    public void m133191a(@NonNull UserProfile userProfile) {
        m132678a().mo130566a(null);
        this.f148976j.reportUserProfile(userProfile);
        m132684g().getClass();
        ((C20978rn) m132681d()).execute(new n(userProfile));
    }

    /* JADX INFO: renamed from: a */
    public void m133192a(@NonNull String str) {
        m132678a().mo130566a(null);
        this.f148976j.m133457e(str);
        m132684g().getClass();
        ((C20978rn) m132681d()).execute(new RunnableC28472e(str));
    }

    /* JADX INFO: renamed from: a */
    public void m133193a(@NonNull String str, @Nullable String str2) {
        this.f148976j.m133456d(str);
        m132684g().getClass();
        ((C20978rn) m132681d()).execute(new t(str, str2));
    }

    /* JADX INFO: renamed from: a */
    public void m133194a(@NonNull String str, @Nullable String str2, @Nullable Throwable th) {
        m132678a().mo130566a(null);
        this.f148976j.reportError(str, str2, th);
        ((C20978rn) m132681d()).execute(new RunnableC28468a(str, str2, th));
    }

    /* JADX INFO: renamed from: a */
    public void m133195a(@NonNull String str, @Nullable Throwable th) {
        m132678a().mo130566a(null);
        this.f148976j.reportError(str, th);
        m132684g().getClass();
        if (th == null) {
            th = new C20299S6();
            th.fillInStackTrace();
        }
        ((C20978rn) m132681d()).execute(new E(str, th));
    }

    /* JADX INFO: renamed from: a */
    public void m133196a(@NonNull String str, @Nullable Map<String, Object> map) {
        m132678a().mo130566a(null);
        this.f148976j.reportEvent(str, map);
        m132684g().getClass();
        List listM131409a = C20345U2.m131409a((Map) map);
        ((C20978rn) m132681d()).execute(new D(str, listM131409a));
    }

    /* JADX INFO: renamed from: a */
    public void m133197a(@NonNull Throwable th) {
        m132678a().mo130566a(null);
        this.f148976j.reportUnhandledException(th);
        m132684g().getClass();
        ((C20978rn) m132681d()).execute(new RunnableC28469b(th));
    }

    /* JADX INFO: renamed from: a */
    public void m133198a(boolean z2) {
        this.f148976j.getClass();
        m132684g().getClass();
        ((C20978rn) m132681d()).execute(new i(z2));
    }

    /* JADX INFO: renamed from: b */
    public void m133199b(@NonNull Activity activity) {
        Intent intent = null;
        m132678a().mo130566a(null);
        this.f148976j.m133454c(activity);
        m132684g().getClass();
        if (activity != null) {
            try {
                intent = activity.getIntent();
            } catch (Throwable unused) {
            }
        }
        ((C20978rn) m132681d()).execute(new RunnableC28471d(intent));
    }

    /* JADX INFO: renamed from: b */
    public void m133200b(@NonNull Context context, boolean z2) {
        this.f148976j.m133453b(context);
        m132684g().m133579f(context);
        ((C20978rn) m132681d()).execute(new l(z2));
    }

    /* JADX INFO: renamed from: b */
    public void m133201b(@NonNull String str) {
        m132678a().mo130566a(null);
        this.f148976j.reportEvent(str);
        m132684g().getClass();
        ((C20978rn) m132681d()).execute(new B(str));
    }

    /* JADX INFO: renamed from: b */
    public void m133202b(@NonNull String str, @Nullable String str2) {
        m132678a().mo130566a(null);
        this.f148976j.reportEvent(str, str2);
        m132684g().getClass();
        ((C20978rn) m132681d()).execute(new C(str, str2));
    }

    /* JADX INFO: renamed from: c */
    public void m133203c(@Nullable Activity activity) {
        m132678a().mo130566a(null);
        this.f148976j.getClass();
        m132684g().getClass();
        ((C20978rn) m132681d()).execute(new y(activity));
    }

    /* JADX INFO: renamed from: c */
    public void m133204c(@NonNull String str) {
        if (this.f148975i.m132887a().m132998b() && this.f148976j.m133459g(str)) {
            m132684g().getClass();
            ((C20978rn) m132681d()).execute(new x(str));
        }
    }

    /* JADX INFO: renamed from: c */
    public void m133205c(@NonNull String str, @Nullable String str2) {
        m132678a().mo130566a(null);
        if (!this.f148976j.m133458f(str)) {
            Log.w(MBridgeRevenueParamsEntity.ATTRIBUTION_PLATFORM_APP_METRICA, "Impossible to report event because parameters are invalid.");
            return;
        }
        m132684g().getClass();
        ((C20978rn) m132681d()).execute(new w(str, str2));
    }

    /* JADX INFO: renamed from: d */
    public void m133206d(@NonNull String str) {
        m132678a().mo130566a(null);
        this.f148976j.m133455c(str);
        m132684g().getClass();
        ((C20978rn) m132681d()).execute(new RunnableC28470c(str));
    }

    /* JADX INFO: renamed from: e */
    public void m133207e(@NonNull String str) {
        m132678a().mo130566a(null);
        this.f148976j.m133452a(str);
        ((C20978rn) m132681d()).execute(new g(str));
    }

    /* JADX INFO: renamed from: f */
    public void m133208f(@Nullable String str) {
        this.f148976j.getClass();
        m132684g().getClass();
        ((C20978rn) m132681d()).execute(new m(str));
    }

    /* JADX INFO: renamed from: i */
    public void m133209i() {
        m132678a().mo130566a(null);
        this.f148976j.getClass();
        m132684g().getClass();
        ((C20978rn) m132681d()).execute(new v());
    }
}
