package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.mbridge.msdk.out.reveue.MBridgeRevenueParamsEntity;
import com.yandex.metrica.C19817i;
import com.yandex.metrica.C21199l;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.l2 */
/* JADX INFO: loaded from: classes12.dex */
public class C20795l2 implements InterfaceC20418X0 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private Context f148112a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private C20346U3 f148113b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private C20849n2 f148114c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private Handler f148115d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private C20062Ii f148116e;

    /* JADX INFO: renamed from: f */
    private Map<String, InterfaceC20393W0> f148117f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC21060uo<String> f148118g;

    /* JADX INFO: renamed from: h */
    private final List<String> f148119h;

    public C20795l2(@NonNull Context context, @NonNull C20346U3 c20346u3, @NonNull C20849n2 c20849n2, @NonNull Handler handler, @NonNull C20062Ii c20062Ii) {
        HashMap map = new HashMap();
        this.f148117f = map;
        this.f148118g = new C20979ro(new C21114wo(map));
        this.f148119h = Arrays.asList("20799a27-fa80-4b36-b2db-0f8141f24180", "0e5e9c33-f8c3-4568-86c5-2e4f57523f72");
        this.f148112a = context;
        this.f148113b = c20346u3;
        this.f148114c = c20849n2;
        this.f148115d = handler;
        this.f148116e = c20062Ii;
    }

    /* JADX INFO: renamed from: a */
    private void m132533a(@NonNull AbstractC20068J abstractC20068J) {
        abstractC20068J.m130551a(new C20794l1(this.f148115d, abstractC20068J));
        abstractC20068J.f145419b.m132438a(this.f148116e);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20418X0
    @NonNull
    /* JADX INFO: renamed from: a */
    public synchronized InterfaceC20522b1 mo130843a(@NonNull C21199l c21199l) {
        InterfaceC20393W0 interfaceC20393W0;
        InterfaceC20393W0 interfaceC20393W1 = this.f148117f.get(c21199l.apiKey);
        interfaceC20393W0 = interfaceC20393W1;
        if (interfaceC20393W1 == null) {
            C20793l0 c20793l0 = new C20793l0(this.f148112a, this.f148113b, c21199l, this.f148114c);
            m132533a(c20793l0);
            c20793l0.m130555a(c21199l.errorEnvironment);
            c20793l0.m130565f();
            interfaceC20393W0 = c20793l0;
        }
        return interfaceC20393W0;
    }

    @NonNull
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public C20983s1 m132534a(@NonNull C21199l c21199l, boolean z2, @NonNull C19978F9 c19978f9) {
        this.f148118g.mo130566a(c21199l.apiKey);
        Context context = this.f148112a;
        C20346U3 c20346u3 = this.f148113b;
        C20983s1 c20983s1 = new C20983s1(context, c20346u3, c21199l, this.f148114c, new C20275R7(context, c20346u3), this.f148116e, new C20295S2(this, "20799a27-fa80-4b36-b2db-0f8141f24180"), new C20295S2(this, "0e5e9c33-f8c3-4568-86c5-2e4f57523f72"), c19978f9, new C19910Cg(), C20442Y.m131616g(), new C20094K0(context));
        m132533a(c20983s1);
        if (z2) {
            c20983s1.f145426i.m132659c(c20983s1.f145419b);
        }
        Map map = c21199l.f149439h;
        if (!C20345U2.m131424b(map)) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                if (!TextUtils.isEmpty(str)) {
                    c20983s1.f145426i.m132648a(str, str2, c20983s1.f145419b);
                } else if (c20983s1.f145420c.m133570c()) {
                    c20983s1.f145420c.m133569c("Invalid App Environment (key,value) pair: (%s,%s).", str, str2);
                }
            }
        }
        c20983s1.m130555a(c21199l.errorEnvironment);
        c20983s1.m130565f();
        this.f148114c.m132644a(c20983s1);
        this.f148117f.put(c21199l.apiKey, c20983s1);
        return c20983s1;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20418X0
    @NonNull
    /* JADX INFO: renamed from: b */
    public synchronized InterfaceC20393W0 mo130844b(@NonNull C19817i c19817i) {
        InterfaceC20393W0 interfaceC20393W0;
        try {
            InterfaceC20393W0 interfaceC20393W1 = this.f148117f.get(c19817i.apiKey);
            interfaceC20393W0 = interfaceC20393W1;
            if (interfaceC20393W1 == null) {
                if (!this.f148119h.contains(c19817i.apiKey)) {
                    this.f148116e.m130540g();
                }
                C21037u1 c21037u1 = new C21037u1(this.f148112a, this.f148113b, c19817i, this.f148114c);
                m132533a(c21037u1);
                c21037u1.m130565f();
                this.f148117f.put(c19817i.apiKey, c21037u1);
                interfaceC20393W0 = c21037u1;
            }
        } catch (Throwable th) {
            throw th;
        }
        return interfaceC20393W0;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20443Y0
    @NonNull
    /* JADX INFO: renamed from: b */
    public InterfaceC20418X0 mo130845b() {
        return this;
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m132535c(@NonNull C19817i c19817i) {
        try {
            if (this.f148117f.containsKey(c19817i.apiKey)) {
                C20066Im c20066ImM133546b = AbstractC21193zm.m133546b(c19817i.apiKey);
                if (c20066ImM133546b.m133570c()) {
                    c20066ImM133546b.m133569c("Reporter with apiKey=%s already exists.", c19817i.apiKey);
                }
            } else {
                mo130844b(c19817i);
                Log.i(MBridgeRevenueParamsEntity.ATTRIBUTION_PLATFORM_APP_METRICA, "Activate reporter with APIKey " + C20345U2.m131405a(c19817i.apiKey));
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
