package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.util.Base64;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.yandex.metrica.IMetricaService;
import com.yandex.metrica.rtm.wrapper.InterfaceC21215k;
import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.n2 */
/* JADX INFO: loaded from: classes12.dex */
public class C20849n2 implements InterfaceC20468Z0 {

    /* JADX INFO: renamed from: a */
    private final Context f148234a;

    /* JADX INFO: renamed from: b */
    private C21118x1 f148235b;

    /* JADX INFO: renamed from: c */
    private C20983s1 f148236c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C20521b0 f148237d;

    /* JADX INFO: renamed from: e */
    private InterfaceC20112Ki f148238e;

    /* JADX INFO: renamed from: f */
    private final C21124x7 f148239f;

    /* JADX INFO: renamed from: g */
    @NonNull
    private final C20584d7 f148240g;

    /* JADX INFO: renamed from: h */
    private final C20876o2 f148241h = new C20876o2(this);

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.n2$a */
    class a implements C20876o2.e {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Map f148242a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C20768k2 f148243b;

        a(Map map, C20768k2 c20768k2) {
            this.f148242a = map;
            this.f148243b = c20768k2;
        }

        @Override // com.yandex.metrica.impl.p356ob.C20876o2.e
        /* JADX INFO: renamed from: a */
        public C20766k0 mo132664a(C20766k0 c20766k0) {
            C20849n2 c20849n2 = C20849n2.this;
            C20766k0 c20766k0Mo131277f = c20766k0.mo131277f(C21166ym.m133504g(this.f148242a));
            C20768k2 c20768k2 = this.f148243b;
            c20849n2.getClass();
            if (C20069J0.m130582f(c20766k0Mo131277f.f147789e)) {
                c20766k0Mo131277f.m132419c(c20768k2.f147858c.m130389a());
            }
            return c20766k0Mo131277f;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.n2$b */
    /* JADX INFO: loaded from: classes8.dex */
    class b implements C20876o2.e {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C20509ag f148245a;

        b(C20849n2 c20849n2, C20509ag c20509ag) {
            this.f148245a = c20509ag;
        }

        @Override // com.yandex.metrica.impl.p356ob.C20876o2.e
        /* JADX INFO: renamed from: a */
        public C20766k0 mo132664a(C20766k0 c20766k0) {
            return c20766k0.mo131277f(new String(Base64.encode(AbstractC20603e.m131990a(this.f148245a), 0)));
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.n2$c */
    /* JADX INFO: loaded from: classes6.dex */
    class c implements C20876o2.e {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f148246a;

        c(C20849n2 c20849n2, String str) {
            this.f148246a = str;
        }

        @Override // com.yandex.metrica.impl.p356ob.C20876o2.e
        /* JADX INFO: renamed from: a */
        public C20766k0 mo132664a(C20766k0 c20766k0) {
            return c20766k0.mo131277f(this.f148246a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.n2$d */
    /* JADX INFO: loaded from: classes.dex */
    class d implements C20876o2.e {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C20930q2 f148247a;

        d(C20849n2 c20849n2, C20930q2 c20930q2) {
            this.f148247a = c20930q2;
        }

        @Override // com.yandex.metrica.impl.p356ob.C20876o2.e
        /* JADX INFO: renamed from: a */
        public C20766k0 mo132664a(C20766k0 c20766k0) {
            Pair<byte[], Integer> pairM132792a = this.f148247a.m132792a();
            C20766k0 c20766k0Mo131277f = c20766k0.mo131277f(new String(Base64.encode((byte[]) pairM132792a.first, 0)));
            c20766k0Mo131277f.f147792h = ((Integer) pairM132792a.second).intValue();
            return c20766k0Mo131277f;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.n2$e */
    /* JADX INFO: loaded from: classes8.dex */
    class e implements C20876o2.e {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C21020tb f148248a;

        e(C20849n2 c20849n2, C21020tb c21020tb) {
            this.f148248a = c21020tb;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yandex.metrica.impl.p356ob.C20876o2.e
        /* JADX INFO: renamed from: a */
        public C20766k0 mo132664a(C20766k0 c20766k0) {
            C20766k0 c20766k0Mo131277f = c20766k0.mo131277f(C20368V0.m131467a(AbstractC20603e.m131990a((AbstractC20603e) this.f148248a.f148774a)));
            c20766k0Mo131277f.f147792h = this.f148248a.f148775b.mo130226a();
            return c20766k0Mo131277f;
        }
    }

    @VisibleForTesting
    C20849n2(C20346U3 c20346u3, Context context, @NonNull C21118x1 c21118x1, @NonNull C21124x7 c21124x7, @NonNull C20584d7 c20584d7) {
        this.f148235b = c21118x1;
        this.f148234a = context;
        this.f148237d = new C20521b0(c20346u3);
        this.f148239f = c21124x7;
        this.f148240g = c20584d7;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    private C20066Im m132631a(@NonNull C20768k2 c20768k2) {
        return AbstractC21193zm.m133546b(c20768k2.m131342b().m129857c());
    }

    /* JADX INFO: renamed from: a */
    private Future<Void> m132632a(C20876o2.f fVar) {
        fVar.m132708a().m132438a(this.f148238e);
        return this.f148241h.queueReport(fVar);
    }

    /* JADX INFO: renamed from: a */
    public Context m132633a() {
        return this.f148234a;
    }

    /* JADX INFO: renamed from: a */
    public Future<Void> m132634a(@NonNull C20346U3 c20346u3) {
        return this.f148241h.queuePauseUserSession(c20346u3);
    }

    /* JADX INFO: renamed from: a */
    public Future<Void> m132635a(C20766k0 c20766k0, C20768k2 c20768k2, Map<String, Object> map) {
        EnumC20767k1 enumC20767k1 = EnumC20767k1.EVENT_TYPE_UNDEFINED;
        this.f148235b.m133366f();
        C20876o2.f fVar = new C20876o2.f(c20766k0, c20768k2);
        if (!C20345U2.m131424b(map)) {
            fVar.m132709a(new a(map, c20768k2));
        }
        return m132632a(fVar);
    }

    /* JADX INFO: renamed from: a */
    public void m132636a(IMetricaService iMetricaService, C20766k0 c20766k0, C20768k2 c20768k2) throws RemoteException {
        iMetricaService.reportData(c20766k0.m132415b(c20768k2.m132441c()));
        C20983s1 c20983s1 = this.f148236c;
        if (c20983s1 == null || c20983s1.f145419b.mo131836f()) {
            this.f148235b.m133367g();
        }
    }

    /* JADX INFO: renamed from: a */
    void m132637a(@NonNull InterfaceC19980Fb interfaceC19980Fb, @NonNull C20768k2 c20768k2) {
        for (C21020tb<C20283Rf, InterfaceC19992Fn> c21020tb : interfaceC19980Fb.toProto()) {
            C20292S c20292s = new C20292S(m132631a(c20768k2));
            c20292s.f147789e = EnumC20767k1.EVENT_TYPE_SEND_ECOMMERCE_EVENT.m132437b();
            m132632a(new C20876o2.f(c20292s, c20768k2).m132709a(new e(this, c21020tb)));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m132638a(@NonNull ResultReceiverC20010Gg resultReceiverC20010Gg) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.yandex.metrica.impl.referrer.common.ReferrerResultReceiver", resultReceiverC20010Gg);
        int i3 = AbstractC21193zm.f149410e;
        C20066Im c20066ImM130544g = C20066Im.m130544g();
        List<Integer> list = C20069J0.f145440i;
        m132641a(new C20292S("", "", EnumC20767k1.EVENT_TYPE_REQUEST_REFERRER.m132437b(), 0, c20066ImM130544g).m132418c(bundle), this.f148237d);
    }

    /* JADX INFO: renamed from: a */
    void m132639a(InterfaceC20112Ki interfaceC20112Ki) {
        this.f148238e = interfaceC20112Ki;
        this.f148237d.m132438a(interfaceC20112Ki);
    }

    /* JADX INFO: renamed from: a */
    void m132640a(@NonNull C20509ag c20509ag, @NonNull C20768k2 c20768k2) {
        C20766k0 c20766k0 = new C20766k0();
        c20766k0.f147789e = EnumC20767k1.EVENT_TYPE_SEND_USER_PROFILE.m132437b();
        m132632a(new C20876o2.f(c20766k0, c20768k2).m132709a(new b(this, c20509ag)));
    }

    /* JADX INFO: renamed from: a */
    void m132641a(C20766k0 c20766k0, C20768k2 c20768k2) {
        if (C20069J0.m130582f(c20766k0.f147789e)) {
            c20766k0.m132419c(c20768k2.f147858c.m130389a());
        }
        m132635a(c20766k0, c20768k2, (Map<String, Object>) null);
    }

    /* JADX INFO: renamed from: a */
    void m132642a(@NonNull C20908p7 c20908p7, @NonNull C20768k2 c20768k2) {
        this.f148235b.m133366f();
        C20876o2.f fVarM131923a = this.f148240g.m131923a(c20908p7, c20768k2);
        fVarM131923a.m132708a().m132438a(this.f148238e);
        this.f148241h.sendCrash(fVarM131923a);
    }

    /* JADX INFO: renamed from: a */
    void m132643a(@NonNull C20930q2 c20930q2, @NonNull C20768k2 c20768k2) {
        C20292S c20292s = new C20292S(m132631a(c20768k2));
        c20292s.f147789e = EnumC20767k1.EVENT_TYPE_SEND_REVENUE_EVENT.m132437b();
        m132632a(new C20876o2.f(c20292s, c20768k2).m132709a(new d(this, c20930q2)));
    }

    /* JADX INFO: renamed from: a */
    void m132644a(@Nullable C20983s1 c20983s1) {
        this.f148236c = c20983s1;
    }

    /* JADX INFO: renamed from: a */
    void m132645a(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3) {
        if (C20345U2.m131418a(bool)) {
            this.f148237d.m131342b().m129863t(bool.booleanValue());
        }
        if (C20345U2.m131418a(bool2)) {
            this.f148237d.m131342b().m129841D(bool2.booleanValue());
        }
        if (C20345U2.m131418a(bool3)) {
            this.f148237d.m131342b().m129860j(bool3.booleanValue());
        }
        C20766k0 c20766k0 = new C20766k0();
        c20766k0.f147789e = EnumC20767k1.EVENT_TYPE_UPDATE_PRE_ACTIVATION_CONFIG.m132437b();
        m132641a(c20766k0, this.f148237d);
    }

    /* JADX INFO: renamed from: a */
    public void m132646a(String str) {
        this.f148237d.m131341a().m131429a(str);
    }

    /* JADX INFO: renamed from: a */
    void m132647a(@Nullable String str, C20768k2 c20768k2) {
        try {
            m132641a(C20069J0.m130578c(C20368V0.m131467a(AbstractC20603e.m131990a(this.f148239f.mo130024b(new C20126L7(str == null ? new byte[0] : str.getBytes(C16907C.UTF8_NAME), new C20101K7(EnumC20201O7.USER, null))))), m132631a(c20768k2)), c20768k2);
        } catch (UnsupportedEncodingException unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m132648a(String str, String str2, C20768k2 c20768k2) {
        C20766k0 c20766k0 = new C20766k0();
        c20766k0.f147789e = EnumC20767k1.EVENT_TYPE_APP_ENVIRONMENT_UPDATED.m132437b();
        m132632a(new C20876o2.f(c20766k0.m132414a(str, str2), c20768k2));
    }

    /* JADX INFO: renamed from: a */
    public void m132649a(List<String> list) {
        this.f148237d.m131341a().m131430a(list);
    }

    /* JADX INFO: renamed from: a */
    public void m132650a(@NonNull List<String> list, @NonNull ResultReceiver resultReceiver, @Nullable Map<String, String> map) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.yandex.metrica.impl.IdentifiersData", new C20632f1(list, map, resultReceiver));
        EnumC20767k1 enumC20767k1 = EnumC20767k1.EVENT_TYPE_STARTUP;
        int i3 = AbstractC21193zm.f149410e;
        C20066Im c20066ImM130544g = C20066Im.m130544g();
        List<Integer> list2 = C20069J0.f145440i;
        m132641a(new C20292S("", "", enumC20767k1.m132437b(), 0, c20066ImM130544g).m132418c(bundle), this.f148237d);
    }

    /* JADX INFO: renamed from: a */
    public void m132651a(Map<String, String> map) {
        this.f148237d.m131341a().m131431a(map);
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public InterfaceC21215k m132652b() {
        return this.f148241h;
    }

    /* JADX INFO: renamed from: b */
    public Future<Void> m132653b(@NonNull C20346U3 c20346u3) {
        return this.f148241h.queueResumeUserSession(c20346u3);
    }

    /* JADX INFO: renamed from: b */
    public void m132654b(C20768k2 c20768k2) {
        C20233Pe c20233Pe = c20768k2.f147859d;
        String strM132443e = c20768k2.m132443e();
        C20066Im c20066ImM132631a = m132631a(c20768k2);
        List<Integer> list = C20069J0.f145440i;
        JSONObject jSONObject = new JSONObject();
        if (c20233Pe != null) {
            c20233Pe.m130960a(jSONObject);
        }
        m132641a(new C20292S(jSONObject.toString(), "", EnumC20767k1.EVENT_TYPE_ACTIVATION.m132437b(), 0, c20066ImM132631a).mo131275d(strM132443e), c20768k2);
    }

    /* JADX INFO: renamed from: b */
    void m132655b(@NonNull C20908p7 c20908p7, C20768k2 c20768k2) {
        this.f148235b.m133366f();
        m132632a(this.f148240g.m131923a(c20908p7, c20768k2));
    }

    /* JADX INFO: renamed from: b */
    public void m132656b(String str) {
        this.f148237d.m131341a().m131434b(str);
    }

    /* JADX INFO: renamed from: b */
    void m132657b(@Nullable String str, @NonNull C20768k2 c20768k2) {
        m132632a(new C20876o2.f(C20292S.m131265a(str, m132631a(c20768k2)), c20768k2).m132709a(new c(this, str)));
    }

    /* JADX INFO: renamed from: c */
    public C21118x1 m132658c() {
        return this.f148235b;
    }

    /* JADX INFO: renamed from: c */
    public void m132659c(C20768k2 c20768k2) {
        C20766k0 c20766k0 = new C20766k0();
        c20766k0.f147789e = EnumC20767k1.EVENT_TYPE_APP_ENVIRONMENT_CLEARED.m132437b();
        m132632a(new C20876o2.f(c20766k0, c20768k2));
    }

    /* JADX INFO: renamed from: d */
    void m132660d() {
        this.f148235b.m133367g();
    }

    /* JADX INFO: renamed from: e */
    void m132661e() {
        this.f148235b.m133366f();
    }

    /* JADX INFO: renamed from: f */
    public void m132662f() {
        this.f148235b.m133360a();
    }

    /* JADX INFO: renamed from: g */
    public void m132663g() {
        this.f148235b.m133363c();
    }
}
