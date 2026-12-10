package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.Revenue;
import com.yandex.metrica.ecommerce.ECommerceEvent;
import com.yandex.metrica.plugins.IPluginReporter;
import com.yandex.metrica.plugins.PluginErrorDetails;
import com.yandex.metrica.profile.UserProfile;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Nh */
/* JADX INFO: loaded from: classes8.dex */
public class C20186Nh implements InterfaceC20393W0, IPluginReporter {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final List<InterfaceC20086Jh> f145739a = new ArrayList();

    /* JADX INFO: renamed from: b */
    @Nullable
    private volatile InterfaceC20393W0 f145740b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Nh$a */
    /* JADX INFO: loaded from: classes9.dex */
    class a implements InterfaceC20086Jh {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f145741a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f145742b;

        a(C20186Nh c20186Nh, String str, String str2) {
            this.f145741a = str;
            this.f145742b = str2;
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20086Jh
        /* JADX INFO: renamed from: a */
        public void mo130619a(@NonNull InterfaceC20393W0 interfaceC20393W0) {
            interfaceC20393W0.mo129982d(this.f145741a, this.f145742b);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Nh$b */
    /* JADX INFO: loaded from: classes11.dex */
    class b implements InterfaceC20086Jh {
        b(C20186Nh c20186Nh) {
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20086Jh
        /* JADX INFO: renamed from: a */
        public void mo130619a(@NonNull InterfaceC20393W0 interfaceC20393W0) {
            interfaceC20393W0.sendEventsBuffer();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Nh$c */
    /* JADX INFO: loaded from: classes2.dex */
    class c implements InterfaceC20086Jh {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C20908p7 f145743a;

        c(C20186Nh c20186Nh, C20908p7 c20908p7) {
            this.f145743a = c20908p7;
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20086Jh
        /* JADX INFO: renamed from: a */
        public void mo130619a(@NonNull InterfaceC20393W0 interfaceC20393W0) {
            interfaceC20393W0.mo130552a(this.f145743a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Nh$d */
    class d implements InterfaceC20086Jh {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f145744a;

        d(C20186Nh c20186Nh, String str) {
            this.f145744a = str;
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20086Jh
        /* JADX INFO: renamed from: a */
        public void mo130619a(@NonNull InterfaceC20393W0 interfaceC20393W0) {
            interfaceC20393W0.reportEvent(this.f145744a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Nh$e */
    /* JADX INFO: loaded from: classes13.dex */
    class e implements InterfaceC20086Jh {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f145745a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f145746b;

        e(C20186Nh c20186Nh, String str, String str2) {
            this.f145745a = str;
            this.f145746b = str2;
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20086Jh
        /* JADX INFO: renamed from: a */
        public void mo130619a(@NonNull InterfaceC20393W0 interfaceC20393W0) {
            interfaceC20393W0.reportEvent(this.f145745a, this.f145746b);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Nh$f */
    /* JADX INFO: loaded from: classes5.dex */
    class f implements InterfaceC20086Jh {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f145747a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f145748b;

        f(C20186Nh c20186Nh, String str, Map map) {
            this.f145747a = str;
            this.f145748b = map;
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20086Jh
        /* JADX INFO: renamed from: a */
        public void mo130619a(@NonNull InterfaceC20393W0 interfaceC20393W0) {
            interfaceC20393W0.reportEvent(this.f145747a, this.f145748b);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Nh$g */
    /* JADX INFO: loaded from: classes3.dex */
    class g implements InterfaceC20086Jh {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f145749a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Throwable f145750b;

        g(C20186Nh c20186Nh, String str, Throwable th) {
            this.f145749a = str;
            this.f145750b = th;
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20086Jh
        /* JADX INFO: renamed from: a */
        public void mo130619a(@NonNull InterfaceC20393W0 interfaceC20393W0) {
            interfaceC20393W0.reportError(this.f145749a, this.f145750b);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Nh$h */
    /* JADX INFO: loaded from: classes10.dex */
    class h implements InterfaceC20086Jh {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f145751a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f145752b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Throwable f145753c;

        h(C20186Nh c20186Nh, String str, String str2, Throwable th) {
            this.f145751a = str;
            this.f145752b = str2;
            this.f145753c = th;
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20086Jh
        /* JADX INFO: renamed from: a */
        public void mo130619a(@NonNull InterfaceC20393W0 interfaceC20393W0) {
            interfaceC20393W0.reportError(this.f145751a, this.f145752b, this.f145753c);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Nh$i */
    class i implements InterfaceC20086Jh {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Throwable f145754a;

        i(C20186Nh c20186Nh, Throwable th) {
            this.f145754a = th;
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20086Jh
        /* JADX INFO: renamed from: a */
        public void mo130619a(@NonNull InterfaceC20393W0 interfaceC20393W0) {
            interfaceC20393W0.reportUnhandledException(this.f145754a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Nh$j */
    /* JADX INFO: loaded from: classes9.dex */
    class j implements InterfaceC20086Jh {
        j(C20186Nh c20186Nh) {
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20086Jh
        /* JADX INFO: renamed from: a */
        public void mo130619a(@NonNull InterfaceC20393W0 interfaceC20393W0) {
            interfaceC20393W0.resumeSession();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Nh$k */
    /* JADX INFO: loaded from: classes11.dex */
    class k implements InterfaceC20086Jh {
        k(C20186Nh c20186Nh) {
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20086Jh
        /* JADX INFO: renamed from: a */
        public void mo130619a(@NonNull InterfaceC20393W0 interfaceC20393W0) {
            interfaceC20393W0.pauseSession();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Nh$l */
    /* JADX INFO: loaded from: classes13.dex */
    class l implements InterfaceC20086Jh {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f145755a;

        l(C20186Nh c20186Nh, String str) {
            this.f145755a = str;
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20086Jh
        /* JADX INFO: renamed from: a */
        public void mo130619a(@NonNull InterfaceC20393W0 interfaceC20393W0) {
            interfaceC20393W0.setUserProfileID(this.f145755a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Nh$m */
    /* JADX INFO: loaded from: classes14.dex */
    class m implements InterfaceC20086Jh {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ UserProfile f145756a;

        m(C20186Nh c20186Nh, UserProfile userProfile) {
            this.f145756a = userProfile;
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20086Jh
        /* JADX INFO: renamed from: a */
        public void mo130619a(@NonNull InterfaceC20393W0 interfaceC20393W0) {
            interfaceC20393W0.reportUserProfile(this.f145756a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Nh$n */
    /* JADX INFO: loaded from: classes2.dex */
    class n implements InterfaceC20086Jh {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C20611e7 f145757a;

        n(C20186Nh c20186Nh, C20611e7 c20611e7) {
            this.f145757a = c20611e7;
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20086Jh
        /* JADX INFO: renamed from: a */
        public void mo130619a(@NonNull InterfaceC20393W0 interfaceC20393W0) {
            interfaceC20393W0.mo130550a(this.f145757a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Nh$o */
    /* JADX INFO: loaded from: classes5.dex */
    class o implements InterfaceC20086Jh {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Revenue f145758a;

        o(C20186Nh c20186Nh, Revenue revenue) {
            this.f145758a = revenue;
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20086Jh
        /* JADX INFO: renamed from: a */
        public void mo130619a(@NonNull InterfaceC20393W0 interfaceC20393W0) {
            interfaceC20393W0.reportRevenue(this.f145758a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Nh$p */
    /* JADX INFO: loaded from: classes3.dex */
    class p implements InterfaceC20086Jh {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ECommerceEvent f145759a;

        p(C20186Nh c20186Nh, ECommerceEvent eCommerceEvent) {
            this.f145759a = eCommerceEvent;
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20086Jh
        /* JADX INFO: renamed from: a */
        public void mo130619a(@NonNull InterfaceC20393W0 interfaceC20393W0) {
            interfaceC20393W0.reportECommerce(this.f145759a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Nh$q */
    /* JADX INFO: loaded from: classes6.dex */
    class q implements InterfaceC20086Jh {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ boolean f145760a;

        q(C20186Nh c20186Nh, boolean z2) {
            this.f145760a = z2;
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20086Jh
        /* JADX INFO: renamed from: a */
        public void mo130619a(@NonNull InterfaceC20393W0 interfaceC20393W0) {
            interfaceC20393W0.setStatisticsSending(this.f145760a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Nh$r */
    /* JADX INFO: loaded from: classes10.dex */
    class r implements InterfaceC20086Jh {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ PluginErrorDetails f145761a;

        r(C20186Nh c20186Nh, PluginErrorDetails pluginErrorDetails) {
            this.f145761a = pluginErrorDetails;
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20086Jh
        /* JADX INFO: renamed from: a */
        public void mo130619a(@NonNull InterfaceC20393W0 interfaceC20393W0) {
            interfaceC20393W0.getPluginExtension().reportUnhandledException(this.f145761a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Nh$s */
    /* JADX INFO: loaded from: classes11.dex */
    class s implements InterfaceC20086Jh {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ PluginErrorDetails f145762a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f145763b;

        s(C20186Nh c20186Nh, PluginErrorDetails pluginErrorDetails, String str) {
            this.f145762a = pluginErrorDetails;
            this.f145763b = str;
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20086Jh
        /* JADX INFO: renamed from: a */
        public void mo130619a(@NonNull InterfaceC20393W0 interfaceC20393W0) {
            interfaceC20393W0.getPluginExtension().reportError(this.f145762a, this.f145763b);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Nh$t */
    /* JADX INFO: loaded from: classes.dex */
    class t implements InterfaceC20086Jh {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f145764a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f145765b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ PluginErrorDetails f145766c;

        t(C20186Nh c20186Nh, String str, String str2, PluginErrorDetails pluginErrorDetails) {
            this.f145764a = str;
            this.f145765b = str2;
            this.f145766c = pluginErrorDetails;
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20086Jh
        /* JADX INFO: renamed from: a */
        public void mo130619a(@NonNull InterfaceC20393W0 interfaceC20393W0) {
            interfaceC20393W0.getPluginExtension().reportError(this.f145764a, this.f145765b, this.f145766c);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Nh$u */
    class u implements InterfaceC20086Jh {
        u(C20186Nh c20186Nh) {
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20086Jh
        /* JADX INFO: renamed from: a */
        public void mo130619a(@NonNull InterfaceC20393W0 interfaceC20393W0) {
            interfaceC20393W0.mo130556b();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Nh$v */
    /* JADX INFO: loaded from: classes9.dex */
    class v implements InterfaceC20086Jh {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f145767a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ JSONObject f145768b;

        v(C20186Nh c20186Nh, String str, JSONObject jSONObject) {
            this.f145767a = str;
            this.f145768b = jSONObject;
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20086Jh
        /* JADX INFO: renamed from: a */
        public void mo130619a(@NonNull InterfaceC20393W0 interfaceC20393W0) {
            interfaceC20393W0.mo130554a(this.f145767a, this.f145768b);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Nh$w */
    /* JADX INFO: loaded from: classes13.dex */
    class w implements InterfaceC20086Jh {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f145769a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f145770b;

        w(C20186Nh c20186Nh, String str, String str2) {
            this.f145769a = str;
            this.f145770b = str2;
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20086Jh
        /* JADX INFO: renamed from: a */
        public void mo130619a(@NonNull InterfaceC20393W0 interfaceC20393W0) {
            interfaceC20393W0.mo129981b(this.f145769a, this.f145770b);
        }
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m130822a(@NonNull InterfaceC20086Jh interfaceC20086Jh) {
        try {
            if (this.f145740b == null) {
                this.f145739a.add(interfaceC20086Jh);
            } else {
                interfaceC20086Jh.mo130619a(this.f145740b);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    synchronized void m130823a(@NonNull Context context) {
        try {
            this.f145740b = C20944qg.m132813a().m132817a(context, "20799a27-fa80-4b36-b2db-0f8141f24180");
            Iterator<InterfaceC20086Jh> it = this.f145739a.iterator();
            while (it.hasNext()) {
                it.next().mo130619a(this.f145740b);
            }
            this.f145739a.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20522b1
    /* JADX INFO: renamed from: a */
    public void mo130550a(@NonNull C20611e7 c20611e7) {
        m130822a(new n(this, c20611e7));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20522b1
    /* JADX INFO: renamed from: a */
    public void mo130552a(@NonNull C20908p7 c20908p7) {
        m130822a(new c(this, c20908p7));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20393W0
    /* JADX INFO: renamed from: a */
    public void mo130554a(@NonNull String str, @NonNull JSONObject jSONObject) {
        m130822a(new v(this, str, jSONObject));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20393W0
    /* JADX INFO: renamed from: b */
    public void mo130556b() {
        m130822a(new u(this));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20393W0, com.yandex.metrica.InterfaceC19813g
    /* JADX INFO: renamed from: b */
    public void mo129981b(@Nullable String str, @Nullable String str2) {
        m130822a(new w(this, str, str2));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20393W0, com.yandex.metrica.InterfaceC19813g
    /* JADX INFO: renamed from: d */
    public void mo129982d(@NonNull String str, @Nullable String str2) {
        m130822a(new a(this, str, str2));
    }

    @Override // com.yandex.metrica.IReporter
    @NonNull
    public IPluginReporter getPluginExtension() {
        return this;
    }

    @Override // com.yandex.metrica.IReporter
    public void pauseSession() {
        m130822a(new k(this));
    }

    @Override // com.yandex.metrica.IReporter
    public void reportECommerce(@NonNull ECommerceEvent eCommerceEvent) {
        m130822a(new p(this, eCommerceEvent));
    }

    @Override // com.yandex.metrica.plugins.IPluginReporter
    public void reportError(@NonNull PluginErrorDetails pluginErrorDetails, @Nullable String str) {
        m130822a(new s(this, pluginErrorDetails, str));
    }

    @Override // com.yandex.metrica.IReporter
    public void reportError(@NonNull String str, @Nullable String str2) {
        m130822a(new h(this, str, str2, null));
    }

    @Override // com.yandex.metrica.plugins.IPluginReporter
    public void reportError(@NonNull String str, @Nullable String str2, @Nullable PluginErrorDetails pluginErrorDetails) {
        m130822a(new t(this, str, str2, pluginErrorDetails));
    }

    @Override // com.yandex.metrica.IReporter
    public void reportError(@NonNull String str, @Nullable String str2, @NonNull Throwable th) {
        m130822a(new h(this, str, str2, th));
    }

    @Override // com.yandex.metrica.IReporter
    public void reportError(@NonNull String str, @Nullable Throwable th) {
        m130822a(new g(this, str, th));
    }

    @Override // com.yandex.metrica.IReporter
    public void reportEvent(@NonNull String str) {
        m130822a(new d(this, str));
    }

    @Override // com.yandex.metrica.IReporter
    public void reportEvent(@NonNull String str, @Nullable String str2) {
        m130822a(new e(this, str, str2));
    }

    @Override // com.yandex.metrica.IReporter
    public void reportEvent(@NonNull String str, @Nullable Map<String, Object> map) {
        m130822a(new f(this, str, map));
    }

    @Override // com.yandex.metrica.IReporter
    public void reportRevenue(@NonNull Revenue revenue) {
        m130822a(new o(this, revenue));
    }

    @Override // com.yandex.metrica.plugins.IPluginReporter
    public void reportUnhandledException(@NonNull PluginErrorDetails pluginErrorDetails) {
        m130822a(new r(this, pluginErrorDetails));
    }

    @Override // com.yandex.metrica.IReporter
    public void reportUnhandledException(@NonNull Throwable th) {
        m130822a(new i(this, th));
    }

    @Override // com.yandex.metrica.IReporter
    public void reportUserProfile(@NonNull UserProfile userProfile) {
        m130822a(new m(this, userProfile));
    }

    @Override // com.yandex.metrica.IReporter
    public void resumeSession() {
        m130822a(new j(this));
    }

    @Override // com.yandex.metrica.IReporter
    public void sendEventsBuffer() {
        m130822a(new b(this));
    }

    @Override // com.yandex.metrica.IReporter
    public void setStatisticsSending(boolean z2) {
        m130822a(new q(this, z2));
    }

    @Override // com.yandex.metrica.IReporter
    public void setUserProfileID(@Nullable String str) {
        m130822a(new l(this, str));
    }
}
