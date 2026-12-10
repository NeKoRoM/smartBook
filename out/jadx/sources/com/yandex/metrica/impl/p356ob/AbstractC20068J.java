package com.yandex.metrica.impl.p356ob;

import android.app.NotificationManager;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.Revenue;
import com.yandex.metrica.ecommerce.ECommerceEvent;
import com.yandex.metrica.plugins.IPluginReporter;
import com.yandex.metrica.plugins.PluginErrorDetails;
import com.yandex.metrica.profile.UserProfile;
import com.yandex.metrica.profile.UserProfileUpdate;
import com.yandex.metrica.rtm.wrapper.InterfaceC21208d;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.J */
/* JADX INFO: loaded from: classes12.dex */
public abstract class AbstractC20068J implements InterfaceC20293S0 {

    /* JADX INFO: renamed from: n */
    private static final Collection<Integer> f145416n = new HashSet(Arrays.asList(14, 15));

    /* JADX INFO: renamed from: o */
    private static final InterfaceC21060uo<C20509ag> f145417o = new a();

    /* JADX INFO: renamed from: a */
    protected final Context f145418a;

    /* JADX INFO: renamed from: b */
    protected final C20768k2 f145419b;

    /* JADX INFO: renamed from: c */
    @NonNull
    protected final C20066Im f145420c;

    /* JADX INFO: renamed from: d */
    @NonNull
    protected final C21139xm f145421d;

    /* JADX INFO: renamed from: e */
    @NonNull
    protected final C19976F7 f145422e;

    /* JADX INFO: renamed from: f */
    @NonNull
    protected final C19851A7 f145423f;

    /* JADX INFO: renamed from: g */
    @NonNull
    protected final C21043u7 f145424g;

    /* JADX INFO: renamed from: h */
    @NonNull
    private final C20989s7 f145425h;

    /* JADX INFO: renamed from: i */
    protected final C20849n2 f145426i;

    /* JADX INFO: renamed from: j */
    private C20794l1 f145427j;

    /* JADX INFO: renamed from: k */
    private final InterfaceC20041Hm f145428k;

    /* JADX INFO: renamed from: l */
    @NonNull
    private final C20094K0 f145429l;

    /* JADX INFO: renamed from: m */
    @NonNull
    private final C20500a7 f145430m;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.J$a */
    class a implements InterfaceC21060uo<C20509ag> {
        a() {
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC21060uo
        /* JADX INFO: renamed from: a */
        public C21006so mo130566a(@NonNull C20509ag c20509ag) {
            return C20345U2.m131421a((Object[]) c20509ag.f147009b) ? C21006so.m132996a(this, "attributes list is empty") : C21006so.m132995a(this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.J$b */
    /* JADX INFO: loaded from: classes13.dex */
    static final class b {

        /* JADX INFO: renamed from: a */
        private static final InterfaceC21060uo<Revenue> f145431a = new C21168yo();

        /* JADX INFO: renamed from: a */
        public static InterfaceC21060uo<Revenue> m130567a() {
            return f145431a;
        }
    }

    AbstractC20068J(Context context, C20849n2 c20849n2, @NonNull C20768k2 c20768k2, @NonNull C20094K0 c20094k0, @NonNull InterfaceC20041Hm interfaceC20041Hm, @NonNull InterfaceC21208d interfaceC21208d, @NonNull C21107wh c21107wh, @NonNull C19976F7 c19976f7, @NonNull C19851A7 c19851a7, @NonNull C21043u7 c21043u7, @NonNull C20989s7 c20989s7, @NonNull C20500a7 c20500a7) {
        this.f145418a = context.getApplicationContext();
        this.f145426i = c20849n2;
        this.f145419b = c20768k2;
        this.f145429l = c20094k0;
        this.f145422e = c19976f7;
        this.f145423f = c19851a7;
        this.f145424g = c21043u7;
        this.f145425h = c20989s7;
        this.f145430m = c20500a7;
        C20066Im c20066ImM133546b = AbstractC21193zm.m133546b(c20768k2.m131342b().m129857c());
        this.f145420c = c20066ImM133546b;
        c20768k2.m132439a(new C20142Ln(c20066ImM133546b, "Crash Environment"));
        C21139xm c21139xmM133545a = AbstractC21193zm.m133545a(c20768k2.m131342b().m129857c());
        this.f145421d = c21139xmM133545a;
        if (C20711i.m132252a(c20768k2.m131342b().m129855X())) {
            c20066ImM133546b.m133572e();
            c21139xmM133545a.m133572e();
        }
        this.f145428k = interfaceC20041Hm;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    private C20908p7 m130547a(@Nullable Throwable th) {
        Throwable th2;
        StackTraceElement[] stackTrace;
        if (th == null) {
            stackTrace = null;
            th2 = null;
        } else if (th instanceof C20299S6) {
            stackTrace = th.getStackTrace();
            th2 = null;
        } else {
            th2 = th;
            stackTrace = null;
        }
        return C20935q7.m132795a(th2, new C20611e7(null, null, ((C19941Dm) this.f145428k).m130190b()), stackTrace != null ? Arrays.asList(stackTrace) : null, this.f145429l.m130630a(), this.f145429l.m130631b());
    }

    /* JADX INFO: renamed from: e */
    private void m130548e(String str, String str2) {
        if (this.f145420c.m133570c()) {
            this.f145420c.m133566b("Event received: " + m130564f(str) + ". With value: " + m130564f(str2));
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20293S0
    /* JADX INFO: renamed from: a */
    public void mo130549a(int i3, String str, String str2, Map<String, String> map) {
        if (f145416n.contains(Integer.valueOf(i3)) || i3 < 1 || i3 > 99) {
            HashMap map2 = map == null ? null : new HashMap(map);
            C20066Im c20066Im = this.f145420c;
            List<Integer> list = C20069J0.f145440i;
            this.f145426i.m132641a(new C20292S(str2, str, EnumC20767k1.EVENT_TYPE_CUSTOM_EVENT.m132437b(), i3, c20066Im).m132419c(C21166ym.m133504g(map2)), this.f145419b);
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20522b1
    /* JADX INFO: renamed from: a */
    public void mo130550a(@NonNull C20611e7 c20611e7) {
        C20638f7 c20638f7 = new C20638f7(c20611e7, this.f145429l.m130630a(), this.f145429l.m130631b());
        C20849n2 c20849n2 = this.f145426i;
        byte[] bArrM131990a = AbstractC20603e.m131990a(this.f145425h.mo130024b(c20638f7));
        C20066Im c20066Im = this.f145420c;
        List<Integer> list = C20069J0.f145440i;
        c20849n2.m132641a(new C20292S(bArrM131990a, "", EnumC20767k1.EVENT_TYPE_ANR.m132437b(), c20066Im), this.f145419b);
    }

    /* JADX INFO: renamed from: a */
    void m130551a(C20794l1 c20794l1) {
        this.f145427j = c20794l1;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20522b1
    /* JADX INFO: renamed from: a */
    public void mo130552a(@NonNull C20908p7 c20908p7) {
        this.f145426i.m132642a(c20908p7, this.f145419b);
        m130557b(c20908p7);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20293S0
    /* JADX INFO: renamed from: a */
    public void mo130553a(@NonNull String str, @Nullable String str2) {
        m130548e(str, str2);
        C20066Im c20066Im = this.f145420c;
        List<Integer> list = C20069J0.f145440i;
        this.f145426i.m132641a(new C20292S(str2, str, EnumC20767k1.EVENT_TYPE_REGULAR.m132437b(), 0, c20066Im).m132410a(EnumC20044I0.JS), this.f145419b);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20393W0
    /* JADX INFO: renamed from: a */
    public void mo130554a(@NonNull String str, @NonNull JSONObject jSONObject) {
        C20849n2 c20849n2 = this.f145426i;
        C20766k0 c20766k0 = new C20766k0();
        c20766k0.f147785a = str;
        c20766k0.f147789e = EnumC20767k1.EVENT_TYPE_APPMETRICA_DIAGNOSTICS.m132437b();
        c20766k0.f147786b = jSONObject.toString();
        c20849n2.m132641a(c20766k0, this.f145419b);
    }

    /* JADX INFO: renamed from: a */
    public void m130555a(Map<String, String> map) {
        if (C20345U2.m131424b(map)) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            mo130560c(entry.getKey(), entry.getValue());
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20393W0
    /* JADX INFO: renamed from: b */
    public void mo130556b() throws JSONException {
        Integer numValueOf;
        C20849n2 c20849n2 = this.f145426i;
        Context context = this.f145418a;
        C20766k0 c20766k0 = new C20766k0();
        c20766k0.f147785a = "";
        C20219P0 c20219p0M130902i = C20219P0.m130902i();
        Intrinsics.m151743i(c20219p0M130902i, "GlobalServiceLocator.getInstance()");
        C20143M c20143mM130908d = c20219p0M130902i.m130908d();
        Intrinsics.m151743i(c20143mM130908d, "GlobalServiceLocator.get…nce().batteryInfoProvider");
        Integer numM130739a = c20143mM130908d.m130739a();
        long jElapsedRealtime = SystemClock.elapsedRealtime() / 1000;
        if (C20345U2.m131417a(23)) {
            try {
                Object systemService = context.getSystemService("notification");
                if (systemService == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.app.NotificationManager");
                }
                numValueOf = Integer.valueOf(((NotificationManager) systemService).getCurrentInterruptionFilter());
            } catch (Throwable unused) {
                numValueOf = null;
            }
        } else {
            numValueOf = null;
        }
        JSONObject jSONObjectPut = new JSONObject().put("dfid", new JSONObject().putOpt("battery", numM130739a).put("boot_time_seconds", jElapsedRealtime).putOpt("notification_filter", numValueOf));
        Intrinsics.m151743i(jSONObjectPut, "JSONObject()\n           …tionFilter)\n            )");
        c20766k0.f147789e = EnumC20767k1.EVENT_TYPE_IDENTITY_LIGHT.m132437b();
        c20766k0.f147786b = jSONObjectPut.toString();
        c20849n2.m132641a(c20766k0, this.f145419b);
    }

    /* JADX INFO: renamed from: b */
    protected void m130557b(@NonNull C20908p7 c20908p7) {
        if (this.f145420c.m133570c()) {
            this.f145420c.m133566b("Unhandled exception received: " + c20908p7.toString());
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20293S0
    /* JADX INFO: renamed from: b */
    public void mo130558b(@NonNull String str) {
        this.f145426i.m132641a(C20766k0.m132403a(str), this.f145419b);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20293S0, com.yandex.metrica.impl.p356ob.InterfaceC20393W0, com.yandex.metrica.InterfaceC19813g
    /* JADX INFO: renamed from: b */
    public void mo129981b(@Nullable String str, @Nullable String str2) {
        C20066Im c20066Im = this.f145420c;
        List<Integer> list = C20069J0.f145440i;
        this.f145426i.m132641a(new C20292S(str2, str, EnumC20767k1.EVENT_TYPE_STATBOX.m132437b(), 0, c20066Im), this.f145419b);
        if (this.f145420c.m133570c()) {
            StringBuilder sb = new StringBuilder("Statbox event received ");
            sb.append(" with name: ");
            sb.append(m130564f(str));
            sb.append(" with value: ");
            String strM130564f = m130564f(str2);
            if (strM130564f.length() > 100) {
                sb.append(strM130564f.substring(0, 100));
                sb.append("...");
            } else {
                sb.append(strM130564f);
            }
            this.f145420c.m133566b(sb.toString());
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20293S0
    /* JADX INFO: renamed from: c */
    public void mo130559c(@Nullable String str) {
        this.f145426i.m132647a(str, this.f145419b);
        if (this.f145420c.m133570c()) {
            this.f145420c.m133566b("Error received: native");
        }
    }

    /* JADX INFO: renamed from: c */
    public void mo130560c(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            this.f145419b.f147858c.m130390a(str, str2);
        } else if (this.f145420c.m133570c()) {
            this.f145420c.m133569c("Invalid Error Environment (key,value) pair: (%s,%s).", str, str2);
        }
    }

    /* JADX INFO: renamed from: d */
    void m130561d(String str) {
        if (this.f145419b.mo131836f()) {
            return;
        }
        this.f145426i.m132660d();
        this.f145427j.m132531a();
        this.f145419b.m132444g();
        C20849n2 c20849n2 = this.f145426i;
        C20066Im c20066Im = this.f145420c;
        List<Integer> list = C20069J0.f145440i;
        c20849n2.m132641a(new C20292S("", str, EnumC20767k1.EVENT_TYPE_UPDATE_FOREGROUND_TIME.m132437b(), 0, c20066Im), this.f145419b);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20293S0, com.yandex.metrica.impl.p356ob.InterfaceC20393W0, com.yandex.metrica.InterfaceC19813g
    /* JADX INFO: renamed from: d */
    public void mo129982d(@NonNull String str, @Nullable String str2) {
        List<Integer> list = C20069J0.f145440i;
        this.f145426i.m132641a(new C20766k0(str2, str, EnumC20767k1.EVENT_TYPE_DIAGNOSTIC.m132437b(), new C20191Nm()), this.f145419b);
    }

    /* JADX INFO: renamed from: e */
    void m130562e(String str) {
        this.f145426i.m132661e();
        this.f145427j.m132532b();
        C20849n2 c20849n2 = this.f145426i;
        C20066Im c20066Im = this.f145420c;
        List<Integer> list = C20069J0.f145440i;
        c20849n2.m132641a(new C20292S("", str, EnumC20767k1.EVENT_TYPE_START.m132437b(), c20066Im), this.f145419b);
        this.f145419b.m132445h();
    }

    /* JADX INFO: renamed from: e */
    boolean m130563e() {
        boolean zMo131836f = this.f145419b.mo131836f();
        boolean z2 = !zMo131836f;
        if (!zMo131836f) {
            C20066Im c20066Im = this.f145420c;
            List<Integer> list = C20069J0.f145440i;
            this.f145426i.m132641a(new C20292S("", "", EnumC20767k1.EVENT_TYPE_UPDATE_FOREGROUND_TIME.m132437b(), 0, c20066Im), this.f145419b);
        }
        return z2;
    }

    @NonNull
    /* JADX INFO: renamed from: f */
    protected String m130564f(@Nullable String str) {
        if (str == null) {
            return "<null>";
        }
        return str.isEmpty() ? "<empty>" : str;
    }

    /* JADX INFO: renamed from: f */
    public void m130565f() {
        this.f145426i.m132654b(this.f145419b);
    }

    @Override // com.yandex.metrica.IReporter
    @NonNull
    public IPluginReporter getPluginExtension() {
        return this;
    }

    @Override // com.yandex.metrica.IReporter
    public void pauseSession() {
        if (this.f145420c.m133570c()) {
            this.f145420c.m133566b("Pause session");
        }
        m130561d(null);
    }

    @Override // com.yandex.metrica.IReporter
    public void reportECommerce(@NonNull ECommerceEvent eCommerceEvent) {
        if (this.f145420c.m133570c()) {
            this.f145420c.m133566b("E-commerce event received: " + eCommerceEvent.getPublicDescription());
        }
        this.f145426i.m132637a(eCommerceEvent, this.f145419b);
    }

    @Override // com.yandex.metrica.plugins.IPluginReporter
    public void reportError(@NonNull PluginErrorDetails pluginErrorDetails, @Nullable String str) {
        C20500a7 c20500a7 = this.f145430m;
        c20500a7.getClass();
        this.f145426i.m132641a(C20069J0.m130572a(str, AbstractC20603e.m131990a(this.f145423f.mo130024b(new C20746j7(str, pluginErrorDetails != null ? c20500a7.m131777a(pluginErrorDetails) : null))), this.f145420c), this.f145419b);
        if (this.f145420c.m133570c()) {
            this.f145420c.m133563a("Error from plugin received: %s", m130564f(str));
        }
    }

    @Override // com.yandex.metrica.IReporter
    public void reportError(@NonNull String str, @Nullable String str2) {
        reportError(str, str2, (Throwable) null);
    }

    @Override // com.yandex.metrica.plugins.IPluginReporter
    public void reportError(@NonNull String str, @Nullable String str2, @Nullable PluginErrorDetails pluginErrorDetails) {
        C20500a7 c20500a7 = this.f145430m;
        c20500a7.getClass();
        this.f145426i.m132641a(C20069J0.m130572a(str2, AbstractC20603e.m131990a(this.f145424g.mo130024b(new C20692h7(new C20746j7(str2, pluginErrorDetails != null ? c20500a7.m131777a(pluginErrorDetails) : null), str))), this.f145420c), this.f145419b);
        if (this.f145420c.m133570c()) {
            this.f145420c.m133563a("Error with identifier: %s from plugin received: %s", str, m130564f(str2));
        }
    }

    @Override // com.yandex.metrica.IReporter
    public void reportError(@NonNull String str, @Nullable String str2, @Nullable Throwable th) {
        this.f145426i.m132641a(C20069J0.m130572a(str2, AbstractC20603e.m131990a(this.f145424g.mo130024b(new C20692h7(new C20746j7(str2, m130547a(th)), str))), this.f145420c), this.f145419b);
        if (this.f145420c.m133570c()) {
            this.f145420c.m133563a("Error received: id: %s, message: %s", m130564f(str), m130564f(str2));
        }
    }

    @Override // com.yandex.metrica.IReporter
    public void reportError(@NonNull String str, @Nullable Throwable th) {
        C20746j7 c20746j7 = new C20746j7(str, m130547a(th));
        C20849n2 c20849n2 = this.f145426i;
        byte[] bArrM131990a = AbstractC20603e.m131990a(this.f145423f.mo130024b(c20746j7));
        C20066Im c20066Im = this.f145420c;
        List<Integer> list = C20069J0.f145440i;
        c20849n2.m132641a(new C20292S(bArrM131990a, str, EnumC20767k1.EVENT_TYPE_EXCEPTION_USER_PROTOBUF.m132437b(), c20066Im), this.f145419b);
        if (this.f145420c.m133570c()) {
            this.f145420c.m133563a("Error received: %s", m130564f(str));
        }
    }

    @Override // com.yandex.metrica.IReporter
    public void reportEvent(@NonNull String str) {
        if (this.f145420c.m133570c() && this.f145420c.m133570c()) {
            this.f145420c.m133566b("Event received: " + m130564f(str));
        }
        C20066Im c20066Im = this.f145420c;
        List<Integer> list = C20069J0.f145440i;
        this.f145426i.m132641a(new C20292S("", str, EnumC20767k1.EVENT_TYPE_REGULAR.m132437b(), 0, c20066Im), this.f145419b);
    }

    @Override // com.yandex.metrica.IReporter
    public void reportEvent(@NonNull String str, String str2) {
        if (this.f145420c.m133570c()) {
            m130548e(str, str2);
        }
        C20066Im c20066Im = this.f145420c;
        List<Integer> list = C20069J0.f145440i;
        this.f145426i.m132641a(new C20292S(str2, str, EnumC20767k1.EVENT_TYPE_REGULAR.m132437b(), 0, c20066Im), this.f145419b);
    }

    @Override // com.yandex.metrica.IReporter
    public void reportEvent(@NonNull String str, @Nullable Map<String, Object> map) {
        HashMap map2 = C20345U2.m131424b(map) ? null : new HashMap(map);
        C20849n2 c20849n2 = this.f145426i;
        C20066Im c20066Im = this.f145420c;
        List<Integer> list = C20069J0.f145440i;
        c20849n2.m132635a(new C20292S("", str, EnumC20767k1.EVENT_TYPE_REGULAR.m132437b(), 0, c20066Im), this.f145419b, map2);
        if (this.f145420c.m133570c()) {
            m130548e(str, map2 != null ? map2.toString() : null);
        }
    }

    @Override // com.yandex.metrica.IReporter
    public void reportRevenue(@NonNull Revenue revenue) {
        C21006so c21006soMo130566a = b.m130567a().mo130566a(revenue);
        if (!c21006soMo130566a.m132998b()) {
            if (this.f145420c.m133570c()) {
                this.f145420c.m133568c("Passed revenue is not valid. Reason: " + c21006soMo130566a.m132997a());
                return;
            }
            return;
        }
        this.f145426i.m132643a(new C20930q2(revenue, this.f145420c), this.f145419b);
        if (this.f145420c.m133570c()) {
            StringBuilder sb = new StringBuilder("Revenue received ");
            sb.append("for productID: ");
            sb.append(m130564f(revenue.productID));
            sb.append(" of quantity: ");
            Integer num = revenue.quantity;
            if (num != null) {
                sb.append(num);
            } else {
                sb.append("<null>");
            }
            sb.append(" with price");
            if (revenue.priceMicros != null) {
                sb.append(" (in micros): ");
                sb.append(revenue.priceMicros);
            } else {
                sb.append(": ");
                sb.append(revenue.price);
            }
            sb.append(" ");
            sb.append(revenue.currency);
            this.f145420c.m133566b(sb.toString());
        }
    }

    @Override // com.yandex.metrica.plugins.IPluginReporter
    public void reportUnhandledException(@NonNull PluginErrorDetails pluginErrorDetails) {
        String strM132668b;
        C20908p7 c20908p7M131777a = this.f145430m.m131777a(pluginErrorDetails);
        C20849n2 c20849n2 = this.f145426i;
        C20854n7 c20854n7 = c20908p7M131777a.f148385a;
        String str = "";
        if (c20854n7 != null && (strM132668b = c20854n7.m132668b()) != null) {
            str = strM132668b;
        }
        byte[] bArrM131990a = AbstractC20603e.m131990a(this.f145422e.mo130024b(c20908p7M131777a));
        C20066Im c20066Im = this.f145420c;
        List<Integer> list = C20069J0.f145440i;
        c20849n2.m132641a(new C20292S(bArrM131990a, str, EnumC20767k1.EVENT_TYPE_EXCEPTION_UNHANDLED_PROTOBUF.m132437b(), c20066Im), this.f145419b);
        if (this.f145420c.m133570c()) {
            this.f145420c.m133563a("Crash from plugin received: %s", m130564f(pluginErrorDetails.getMessage()));
        }
    }

    @Override // com.yandex.metrica.IReporter
    public void reportUnhandledException(@NonNull Throwable th) {
        C20908p7 c20908p7M132795a = C20935q7.m132795a(th, new C20611e7(null, null, ((C19941Dm) this.f145428k).m130190b()), null, this.f145429l.m130630a(), this.f145429l.m130631b());
        this.f145426i.m132655b(c20908p7M132795a, this.f145419b);
        m130557b(c20908p7M132795a);
    }

    @Override // com.yandex.metrica.IReporter
    public void reportUserProfile(@NonNull UserProfile userProfile) {
        C20009Gf c20009Gf = new C20009Gf();
        Iterator<UserProfileUpdate<? extends InterfaceC20034Hf>> it = userProfile.getUserProfileUpdates().iterator();
        while (it.hasNext()) {
            AbstractC21159yf abstractC21159yf = (AbstractC21159yf) it.next().getUserProfileUpdatePatcher();
            abstractC21159yf.m133437a(this.f145420c);
            abstractC21159yf.mo130110a(c20009Gf);
        }
        C20509ag c20509agM130376c = c20009Gf.m130376c();
        C21006so c21006soMo130566a = f145417o.mo130566a(c20509agM130376c);
        if (c21006soMo130566a.m132998b()) {
            this.f145426i.m132640a(c20509agM130376c, this.f145419b);
            if (this.f145420c.m133570c()) {
                this.f145420c.m133566b(new StringBuilder("User profile received").toString());
                return;
            }
            return;
        }
        if (this.f145420c.m133570c()) {
            this.f145420c.m133568c("UserInfo wasn't sent because " + c21006soMo130566a.m132997a());
        }
    }

    @Override // com.yandex.metrica.IReporter
    public void resumeSession() {
        m130562e(null);
        if (this.f145420c.m133570c()) {
            this.f145420c.m133566b("Resume session");
        }
    }

    @Override // com.yandex.metrica.IReporter
    public void sendEventsBuffer() {
        C20849n2 c20849n2 = this.f145426i;
        EnumC20767k1 enumC20767k1 = EnumC20767k1.EVENT_TYPE_PURGE_BUFFER;
        C20066Im c20066Im = this.f145420c;
        List<Integer> list = C20069J0.f145440i;
        c20849n2.m132641a(new C20292S("", "", enumC20767k1.m132437b(), 0, c20066Im), this.f145419b);
    }

    @Override // com.yandex.metrica.IReporter
    public void setStatisticsSending(boolean z2) {
        this.f145419b.m131342b().m129841D(z2);
    }

    @Override // com.yandex.metrica.IReporter
    public void setUserProfileID(@Nullable String str) {
        this.f145426i.m132657b(str, this.f145419b);
        if (this.f145420c.m133570c()) {
            this.f145420c.m133566b("Set user profile ID: " + m130564f(str));
        }
    }
}
