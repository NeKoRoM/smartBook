package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.yandex.metrica.C19817i;
import com.yandex.metrica.C21197j;
import com.yandex.metrica.Revenue;
import com.yandex.metrica.ecommerce.ECommerceEvent;
import com.yandex.metrica.plugins.IPluginReporter;
import com.yandex.metrica.profile.UserProfile;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pg */
/* JADX INFO: loaded from: classes13.dex */
public class C20917pg implements InterfaceC20393W0 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C21025tg f148408a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C19885Bg f148409b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final InterfaceExecutorC21005sn f148410c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final Context f148411d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final C21133xg f148412e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final C19817i f148413f;

    /* JADX INFO: renamed from: g */
    @NonNull
    private final C21197j f148414g;

    /* JADX INFO: renamed from: h */
    @NonNull
    private final C20890og f148415h;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pg$a */
    /* JADX INFO: loaded from: classes.dex */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f148416a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f148417b;

        a(String str, String str2) {
            this.f148416a = str;
            this.f148417b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            C20917pg.this.m132777a().mo129981b(this.f148416a, this.f148417b);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pg$b */
    /* JADX INFO: loaded from: classes10.dex */
    class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f148419a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f148420b;

        b(String str, String str2) {
            this.f148419a = str;
            this.f148420b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            C20917pg.this.m132777a().mo129982d(this.f148419a, this.f148420b);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pg$c */
    /* JADX INFO: loaded from: classes6.dex */
    class c implements InterfaceC20465Ym<InterfaceC20393W0> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C21025tg f148422a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Context f148423b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C19817i f148424c;

        c(C21025tg c21025tg, Context context, C19817i c19817i) {
            this.f148422a = c21025tg;
            this.f148423b = context;
            this.f148424c = c19817i;
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20465Ym
        /* JADX INFO: renamed from: a */
        public InterfaceC20393W0 mo131693a() {
            C21025tg c21025tg = this.f148422a;
            Context context = this.f148423b;
            C19817i c19817i = this.f148424c;
            c21025tg.getClass();
            return C20796l3.m132537a(context).m132552a(c19817i);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pg$d */
    /* JADX INFO: loaded from: classes8.dex */
    class d implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f148425a;

        d(String str) {
            this.f148425a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C20917pg.this.m132777a().reportEvent(this.f148425a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pg$e */
    /* JADX INFO: loaded from: classes.dex */
    class e implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f148427a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f148428b;

        e(String str, String str2) {
            this.f148427a = str;
            this.f148428b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            C20917pg.this.m132777a().reportEvent(this.f148427a, this.f148428b);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pg$f */
    /* JADX INFO: loaded from: classes9.dex */
    class f implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f148430a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ List f148431b;

        f(String str, List list) {
            this.f148430a = str;
            this.f148431b = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            C20917pg.this.m132777a().reportEvent(this.f148430a, C20345U2.m131411a(this.f148431b));
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pg$g */
    /* JADX INFO: loaded from: classes10.dex */
    class g implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f148433a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Throwable f148434b;

        g(String str, Throwable th) {
            this.f148433a = str;
            this.f148434b = th;
        }

        @Override // java.lang.Runnable
        public void run() {
            C20917pg.this.m132777a().reportError(this.f148433a, this.f148434b);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pg$h */
    /* JADX INFO: loaded from: classes6.dex */
    class h implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f148436a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f148437b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Throwable f148438c;

        h(String str, String str2, Throwable th) {
            this.f148436a = str;
            this.f148437b = str2;
            this.f148438c = th;
        }

        @Override // java.lang.Runnable
        public void run() {
            C20917pg.this.m132777a().reportError(this.f148436a, this.f148437b, this.f148438c);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pg$i */
    /* JADX INFO: loaded from: classes8.dex */
    class i implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Throwable f148440a;

        i(Throwable th) {
            this.f148440a = th;
        }

        @Override // java.lang.Runnable
        public void run() {
            C20917pg.this.m132777a().reportUnhandledException(this.f148440a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pg$j */
    /* JADX INFO: loaded from: classes2.dex */
    class j implements Runnable {
        j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C20917pg.this.m132777a().resumeSession();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pg$k */
    /* JADX INFO: loaded from: classes.dex */
    class k implements Runnable {
        k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C20917pg.this.m132777a().pauseSession();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pg$l */
    /* JADX INFO: loaded from: classes6.dex */
    class l implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f148444a;

        l(String str) {
            this.f148444a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C20917pg.this.m132777a().setUserProfileID(this.f148444a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pg$m */
    /* JADX INFO: loaded from: classes8.dex */
    class m implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C20908p7 f148446a;

        m(C20908p7 c20908p7) {
            this.f148446a = c20908p7;
        }

        @Override // java.lang.Runnable
        public void run() {
            C20917pg.this.m132777a().mo130552a(this.f148446a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pg$n */
    /* JADX INFO: loaded from: classes10.dex */
    class n implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ UserProfile f148448a;

        n(UserProfile userProfile) {
            this.f148448a = userProfile;
        }

        @Override // java.lang.Runnable
        public void run() {
            C20917pg.this.m132777a().reportUserProfile(this.f148448a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pg$o */
    /* JADX INFO: loaded from: classes4.dex */
    class o implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Revenue f148450a;

        o(Revenue revenue) {
            this.f148450a = revenue;
        }

        @Override // java.lang.Runnable
        public void run() {
            C20917pg.this.m132777a().reportRevenue(this.f148450a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pg$p */
    /* JADX INFO: loaded from: classes9.dex */
    class p implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ECommerceEvent f148452a;

        p(ECommerceEvent eCommerceEvent) {
            this.f148452a = eCommerceEvent;
        }

        @Override // java.lang.Runnable
        public void run() {
            C20917pg.this.m132777a().reportECommerce(this.f148452a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pg$q */
    class q implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ boolean f148454a;

        q(boolean z2) {
            this.f148454a = z2;
        }

        @Override // java.lang.Runnable
        public void run() {
            C20917pg.this.m132777a().setStatisticsSending(this.f148454a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pg$r */
    /* JADX INFO: loaded from: classes7.dex */
    class r implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C19817i f148456a;

        r(C19817i c19817i) {
            this.f148456a = c19817i;
        }

        @Override // java.lang.Runnable
        public void run() {
            C20917pg.m132776a(C20917pg.this, this.f148456a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pg$s */
    /* JADX INFO: loaded from: classes2.dex */
    class s implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C19817i f148458a;

        s(C19817i c19817i) {
            this.f148458a = c19817i;
        }

        @Override // java.lang.Runnable
        public void run() {
            C20917pg.m132776a(C20917pg.this, this.f148458a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pg$t */
    /* JADX INFO: loaded from: classes6.dex */
    class t implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C20611e7 f148460a;

        t(C20611e7 c20611e7) {
            this.f148460a = c20611e7;
        }

        @Override // java.lang.Runnable
        public void run() {
            C20917pg.this.m132777a().mo130550a(this.f148460a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pg$u */
    /* JADX INFO: loaded from: classes8.dex */
    class u implements Runnable {
        u() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C20917pg.this.m132777a().mo130556b();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pg$v */
    /* JADX INFO: loaded from: classes.dex */
    class v implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f148463a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ JSONObject f148464b;

        v(String str, JSONObject jSONObject) {
            this.f148463a = str;
            this.f148464b = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            C20917pg.this.m132777a().mo130554a(this.f148463a, this.f148464b);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pg$w */
    /* JADX INFO: loaded from: classes11.dex */
    class w implements Runnable {
        w() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C20917pg.this.m132777a().sendEventsBuffer();
        }
    }

    private C20917pg(@NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull Context context, @NonNull C19885Bg c19885Bg, @NonNull C21025tg c21025tg, @NonNull C21133xg c21133xg, @NonNull C21197j c21197j, @NonNull C19817i c19817i) {
        this(interfaceExecutorC21005sn, context, c19885Bg, c21025tg, c21133xg, c21197j, c19817i, new C20890og(c19885Bg.m130039a(), c21197j, interfaceExecutorC21005sn, new c(c21025tg, context, c19817i)));
    }

    @VisibleForTesting
    C20917pg(@NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull Context context, @NonNull C19885Bg c19885Bg, @NonNull C21025tg c21025tg, @NonNull C21133xg c21133xg, @NonNull C21197j c21197j, @NonNull C19817i c19817i, @NonNull C20890og c20890og) {
        this.f148410c = interfaceExecutorC21005sn;
        this.f148411d = context;
        this.f148409b = c19885Bg;
        this.f148408a = c21025tg;
        this.f148412e = c21133xg;
        this.f148414g = c21197j;
        this.f148413f = c19817i;
        this.f148415h = c20890og;
    }

    public C20917pg(@NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull Context context, @NonNull String str) {
        this(interfaceExecutorC21005sn, context.getApplicationContext(), str, new C21025tg());
    }

    private C20917pg(@NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull Context context, @NonNull String str, @NonNull C21025tg c21025tg) {
        this(interfaceExecutorC21005sn, context, new C19885Bg(), c21025tg, new C21133xg(), new C21197j(c21025tg, new C20420X2()), C19817i.m129985b(str).m129988b());
    }

    /* JADX INFO: renamed from: a */
    static void m132776a(C20917pg c20917pg, C19817i c19817i) {
        C21025tg c21025tg = c20917pg.f148408a;
        Context context = c20917pg.f148411d;
        c21025tg.getClass();
        C20796l3.m132537a(context).m132562c(c19817i);
    }

    @NonNull
    @WorkerThread
    /* JADX INFO: renamed from: a */
    final InterfaceC20393W0 m132777a() {
        C21025tg c21025tg = this.f148408a;
        Context context = this.f148411d;
        C19817i c19817i = this.f148413f;
        c21025tg.getClass();
        return C20796l3.m132537a(context).m132552a(c19817i);
    }

    /* JADX INFO: renamed from: a */
    public void m132778a(@NonNull C19817i c19817i) {
        C19817i c19817iM133381a = this.f148412e.m133381a(c19817i);
        this.f148414g.getClass();
        ((C20978rn) this.f148410c).execute(new s(c19817iM133381a));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20522b1
    /* JADX INFO: renamed from: a */
    public void mo130550a(@NonNull C20611e7 c20611e7) {
        this.f148414g.getClass();
        ((C20978rn) this.f148410c).execute(new t(c20611e7));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20522b1
    /* JADX INFO: renamed from: a */
    public void mo130552a(@NonNull C20908p7 c20908p7) {
        this.f148414g.getClass();
        ((C20978rn) this.f148410c).execute(new m(c20908p7));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20393W0
    /* JADX INFO: renamed from: a */
    public void mo130554a(@NonNull String str, @NonNull JSONObject jSONObject) {
        this.f148414g.getClass();
        ((C20978rn) this.f148410c).execute(new v(str, jSONObject));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20393W0
    /* JADX INFO: renamed from: b */
    public void mo130556b() {
        this.f148414g.getClass();
        ((C20978rn) this.f148410c).execute(new u());
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20393W0, com.yandex.metrica.InterfaceC19813g
    /* JADX INFO: renamed from: b */
    public void mo129981b(@Nullable String str, @Nullable String str2) {
        this.f148409b.getClass();
        this.f148414g.getClass();
        ((C20978rn) this.f148410c).execute(new a(str, str2));
    }

    /* JADX INFO: renamed from: d */
    public void m132779d(@NonNull String str) {
        C19817i c19817iM129988b = new C19817i.a(str).m129988b();
        this.f148414g.getClass();
        ((C20978rn) this.f148410c).execute(new r(c19817iM129988b));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20393W0, com.yandex.metrica.InterfaceC19813g
    /* JADX INFO: renamed from: d */
    public void mo129982d(@NonNull String str, @Nullable String str2) {
        this.f148409b.mo129982d(str, str2);
        this.f148414g.getClass();
        ((C20978rn) this.f148410c).execute(new b(str, str2));
    }

    @Override // com.yandex.metrica.IReporter
    @NonNull
    public IPluginReporter getPluginExtension() {
        return this.f148415h;
    }

    @Override // com.yandex.metrica.IReporter
    public void pauseSession() {
        this.f148409b.getClass();
        this.f148414g.getClass();
        ((C20978rn) this.f148410c).execute(new k());
    }

    @Override // com.yandex.metrica.IReporter
    public void reportECommerce(@NonNull ECommerceEvent eCommerceEvent) {
        this.f148409b.reportECommerce(eCommerceEvent);
        this.f148414g.getClass();
        ((C20978rn) this.f148410c).execute(new p(eCommerceEvent));
    }

    @Override // com.yandex.metrica.IReporter
    public void reportError(@NonNull String str, @Nullable String str2) {
        reportError(str, str2, null);
    }

    @Override // com.yandex.metrica.IReporter
    public void reportError(@NonNull String str, @Nullable String str2, @Nullable Throwable th) {
        this.f148409b.reportError(str, str2, th);
        ((C20978rn) this.f148410c).execute(new h(str, str2, th));
    }

    @Override // com.yandex.metrica.IReporter
    public void reportError(@NonNull String str, @Nullable Throwable th) {
        this.f148409b.reportError(str, th);
        this.f148414g.getClass();
        if (th == null) {
            th = new C20299S6();
            th.fillInStackTrace();
        }
        ((C20978rn) this.f148410c).execute(new g(str, th));
    }

    @Override // com.yandex.metrica.IReporter
    public void reportEvent(@NonNull String str) {
        this.f148409b.reportEvent(str);
        this.f148414g.getClass();
        ((C20978rn) this.f148410c).execute(new d(str));
    }

    @Override // com.yandex.metrica.IReporter
    public void reportEvent(@NonNull String str, @Nullable String str2) {
        this.f148409b.reportEvent(str, str2);
        this.f148414g.getClass();
        ((C20978rn) this.f148410c).execute(new e(str, str2));
    }

    @Override // com.yandex.metrica.IReporter
    public void reportEvent(@NonNull String str, @Nullable Map<String, Object> map) {
        this.f148409b.reportEvent(str, map);
        this.f148414g.getClass();
        List listM131409a = C20345U2.m131409a((Map) map);
        ((C20978rn) this.f148410c).execute(new f(str, listM131409a));
    }

    @Override // com.yandex.metrica.IReporter
    public void reportRevenue(@NonNull Revenue revenue) {
        this.f148409b.reportRevenue(revenue);
        this.f148414g.getClass();
        ((C20978rn) this.f148410c).execute(new o(revenue));
    }

    @Override // com.yandex.metrica.IReporter
    public void reportUnhandledException(@NonNull Throwable th) {
        this.f148409b.reportUnhandledException(th);
        this.f148414g.getClass();
        ((C20978rn) this.f148410c).execute(new i(th));
    }

    @Override // com.yandex.metrica.IReporter
    public void reportUserProfile(@NonNull UserProfile userProfile) {
        this.f148409b.reportUserProfile(userProfile);
        this.f148414g.getClass();
        ((C20978rn) this.f148410c).execute(new n(userProfile));
    }

    @Override // com.yandex.metrica.IReporter
    public void resumeSession() {
        this.f148409b.getClass();
        this.f148414g.getClass();
        ((C20978rn) this.f148410c).execute(new j());
    }

    @Override // com.yandex.metrica.IReporter
    public void sendEventsBuffer() {
        this.f148409b.getClass();
        this.f148414g.getClass();
        ((C20978rn) this.f148410c).execute(new w());
    }

    @Override // com.yandex.metrica.IReporter
    public void setStatisticsSending(boolean z2) {
        this.f148409b.getClass();
        this.f148414g.getClass();
        ((C20978rn) this.f148410c).execute(new q(z2));
    }

    @Override // com.yandex.metrica.IReporter
    public void setUserProfileID(@Nullable String str) {
        this.f148409b.getClass();
        this.f148414g.getClass();
        ((C20978rn) this.f148410c).execute(new l(str));
    }
}
