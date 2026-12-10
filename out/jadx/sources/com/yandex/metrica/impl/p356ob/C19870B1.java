package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.yandex.metrica.CounterConfiguration;
import com.yandex.metrica.MetricaService;
import com.yandex.metrica.YandexMetrica;
import java.io.File;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.B1 */
/* JADX INFO: loaded from: classes.dex */
public class C19870B1 implements InterfaceC21145y1 {

    /* JADX INFO: renamed from: A */
    @NonNull
    private final C21146y2 f144845A;

    /* JADX INFO: renamed from: a */
    @Nullable
    private C20262Qi f144846a;

    /* JADX INFO: renamed from: b */
    private boolean f144847b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final Context f144848c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private volatile MetricaService.InterfaceC19773e f144849d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final C20622ei f144850e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private C20686h1 f144851f;

    /* JADX INFO: renamed from: g */
    @NonNull
    private final C20119L0 f144852g;

    /* JADX INFO: renamed from: h */
    @NonNull
    private C19923D4 f144853h;

    /* JADX INFO: renamed from: i */
    @NonNull
    private final C20145M1 f144854i;

    /* JADX INFO: renamed from: j */
    @Nullable
    private C19932Dd f144855j;

    /* JADX INFO: renamed from: k */
    @NonNull
    private C20053I9 f144856k;

    /* JADX INFO: renamed from: l */
    @NonNull
    private C20633f2 f144857l;

    /* JADX INFO: renamed from: m */
    @NonNull
    private final C20194O0 f144858m;

    /* JADX INFO: renamed from: n */
    @NonNull
    private final C20642fb f144859n;

    /* JADX INFO: renamed from: o */
    @NonNull
    private final C19972F3 f144860o;

    /* JADX INFO: renamed from: p */
    @Nullable
    private C20001G7 f144861p;

    /* JADX INFO: renamed from: q */
    @NonNull
    private final InterfaceC20399W6 f144862q;

    /* JADX INFO: renamed from: r */
    @NonNull
    private final C20747j8 f144863r;

    /* JADX INFO: renamed from: s */
    @NonNull
    private final C19943E f144864s;

    /* JADX INFO: renamed from: t */
    @NonNull
    private final InterfaceExecutorC21005sn f144865t;

    /* JADX INFO: renamed from: u */
    @NonNull
    private final C20095K1 f144866u;

    /* JADX INFO: renamed from: v */
    @NonNull
    private InterfaceC20365Um<String> f144867v;

    /* JADX INFO: renamed from: w */
    @NonNull
    private InterfaceC20365Um<File> f144868w;

    /* JADX INFO: renamed from: x */
    @Nullable
    private InterfaceC20151M7<String> f144869x;

    /* JADX INFO: renamed from: y */
    private InterfaceExecutorC21005sn f144870y;

    /* JADX INFO: renamed from: z */
    @NonNull
    private C20660g2 f144871z;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.B1$a */
    /* JADX INFO: loaded from: classes10.dex */
    class a implements InterfaceC20365Um<File> {
        a() {
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20365Um
        @WorkerThread
        /* JADX INFO: renamed from: b */
        public void mo130081b(@NonNull File file) {
            C19870B1.this.m130075a(file);
        }
    }

    @MainThread
    public C19870B1(@NonNull Context context, @NonNull MetricaService.InterfaceC19773e interfaceC19773e) {
        this(context, interfaceC19773e, new C20073J4(context));
    }

    @MainThread
    @VisibleForTesting
    C19870B1(@NonNull Context context, @NonNull MetricaService.InterfaceC19773e interfaceC19773e, @NonNull C19923D4 c19923d4, @NonNull C20145M1 c20145m1, @NonNull C20119L0 c20119l0, @NonNull C20194O0 c20194o0, @NonNull C20642fb c20642fb, @NonNull C19972F3 c19972f3, @NonNull C20622ei c20622ei, @NonNull C19943E c19943e, @NonNull InterfaceC20399W6 interfaceC20399W6, @NonNull C20747j8 c20747j8, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn2, @NonNull C20095K1 c20095k1, @NonNull C21146y2 c21146y2) {
        this.f144847b = false;
        this.f144868w = new a();
        this.f144848c = context;
        this.f144849d = interfaceC19773e;
        this.f144853h = c19923d4;
        this.f144854i = c20145m1;
        this.f144852g = c20119l0;
        this.f144858m = c20194o0;
        this.f144859n = c20642fb;
        this.f144860o = c19972f3;
        this.f144850e = c20622ei;
        this.f144864s = c19943e;
        this.f144865t = interfaceExecutorC21005sn;
        this.f144870y = interfaceExecutorC21005sn2;
        this.f144866u = c20095k1;
        this.f144862q = interfaceC20399W6;
        this.f144863r = c20747j8;
        this.f144871z = new C20660g2(this, context);
        this.f144845A = c21146y2;
    }

    @MainThread
    private C19870B1(@NonNull Context context, @NonNull MetricaService.InterfaceC19773e interfaceC19773e, @NonNull C20073J4 c20073j4) {
        this(context, interfaceC19773e, new C19923D4(context, c20073j4), new C20145M1(), new C20119L0(), new C20194O0(), new C20642fb(context), C19972F3.m130230a(), new C20622ei(context), C20219P0.m130902i().m130907c(), C20219P0.m130902i().m130913j().m132693c(), C20747j8.m132300a(), C20219P0.m130902i().m130922s().m133554f(), C20219P0.m130902i().m130922s().m133549b(), new C20095K1(), C20219P0.m130902i().m130919p());
    }

    /* JADX INFO: renamed from: a */
    static void m130055a(C19870B1 c19870b1, Intent intent) {
        c19870b1.f144850e.m132033a();
        c19870b1.f144845A.m133410a(C21166ym.m133502f(intent.getStringExtra("screen_size")));
    }

    /* JADX INFO: renamed from: a */
    static void m130056a(C19870B1 c19870b1, C20262Qi c20262Qi) {
        c19870b1.f144846a = c20262Qi;
        C19900C6 c19900c6 = new C19900C6(c19870b1.f144848c);
        ((C20978rn) c19870b1.f144870y).execute(new RunnableC19845A1(c19870b1, c19900c6));
        C19932Dd c19932Dd = c19870b1.f144855j;
        if (c19932Dd != null) {
            c19932Dd.m130169a(c20262Qi);
        }
        c19870b1.f144851f.m132211a(c19870b1.f144846a.m131069u());
        c19870b1.f144859n.m132111a(c20262Qi);
        c19870b1.f144850e.m132037b(c20262Qi);
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    private void m130057a(@NonNull C20262Qi c20262Qi) {
        C19932Dd c19932Dd = this.f144855j;
        if (c19932Dd != null) {
            c19932Dd.m130169a(c20262Qi);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m130058b(Intent intent, int i3) {
        if (intent != null) {
            intent.getExtras().setClassLoader(CounterConfiguration.class.getClassLoader());
            if (intent.getData() != null) {
                Bundle extras = intent.getExtras();
                C20321T3 c20321t3 = new C20321T3(extras);
                if (!C20321T3.m131340a(c20321t3, this.f144848c)) {
                    C20766k0 c20766k0M132395a = C20766k0.m132395a(extras);
                    if (!((c20766k0M132395a.f147785a == null) | (EnumC20767k1.EVENT_TYPE_UNDEFINED.m132437b() == c20766k0M132395a.f147789e))) {
                        try {
                            this.f144857l.m132053a(C19898C4.m130124a(c20321t3), c20766k0M132395a, new C20421X3(c20321t3));
                        } catch (Throwable unused) {
                        }
                    }
                }
            }
        }
        this.f144849d.mo129872a(i3);
    }

    /* JADX INFO: renamed from: b */
    static void m130059b(C19870B1 c19870b1) {
        c19870b1.f144850e.m132036b();
    }

    /* JADX INFO: renamed from: b */
    static void m130060b(C19870B1 c19870b1, C20262Qi c20262Qi) {
        C19932Dd c19932Dd = c19870b1.f144855j;
        if (c19932Dd != null) {
            c19932Dd.m130169a(c20262Qi);
        }
    }

    @WorkerThread
    /* JADX INFO: renamed from: c */
    private Integer m130062c(@NonNull Bundle bundle) {
        C20346U3 c20346u3;
        bundle.setClassLoader(C20346U3.class.getClassLoader());
        String str = C20346U3.f146393c;
        try {
            c20346u3 = (C20346U3) bundle.getParcelable("PROCESS_CFG_OBJ");
        } catch (Throwable unused) {
            c20346u3 = null;
        }
        if (c20346u3 == null) {
            return null;
        }
        return c20346u3.m131439g();
    }

    /* JADX INFO: renamed from: d */
    static void m130063d(C19870B1 c19870b1) {
        C19932Dd c19932Dd = c19870b1.f144855j;
        if (c19932Dd != null) {
            c19932Dd.m130170a(c19870b1);
        }
    }

    /* JADX INFO: renamed from: e */
    static void m130064e(C19870B1 c19870b1) {
        C19932Dd c19932Dd = c19870b1.f144855j;
        if (c19932Dd != null) {
            c19932Dd.m130172b(c19870b1);
        }
    }

    /* JADX INFO: renamed from: g */
    static void m130066g(C19870B1 c19870b1) {
        if (c19870b1.f144846a != null) {
            C20219P0.m130902i().m130920q().m130183a(c19870b1.f144846a);
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20195O1
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public void mo130068a() {
        C20219P0.m130902i().m130903a().m133298a();
        if (this.f144847b) {
            C20902p1.m132740a(this.f144848c).m132744b(this.f144848c.getResources().getConfiguration());
        } else {
            this.f144856k = C20219P0.m130902i().m130924u();
            this.f144858m.m130859a(this.f144848c);
            C20219P0.m130902i().m130929z();
            C20141Lm.m130726c().m130729d();
            this.f144855j = new C19932Dd(C20590dd.m131930a(this.f144848c), C20524b3.m131844a(this.f144848c), this.f144856k);
            this.f144846a = new C20262Qi.b(this.f144848c).m131124a();
            C20219P0.m130902i().m130927x().m131715a(this.f144846a);
            this.f144854i.m130762b(new C19970F1(this));
            this.f144854i.m130763c(new C19995G1(this));
            this.f144854i.m130764d(new C20020H1(this));
            this.f144854i.m130765e(new C20045I1(this));
            this.f144854i.m130761a(new C20070J1(this));
            this.f144860o.m130234a(this, C20097K3.class, C20072J3.m130584a(new C19920D1(this)).m130587a(new C19895C1(this)).m130588a());
            C20219P0.m130902i().m130923t().m132021a(this.f144848c, this.f144846a);
            this.f144851f = new C20686h1(this.f144856k, this.f144846a.m131069u(), new C20191Nm(), new C20270R2(), C20211Oh.m130885a());
            C20262Qi c20262Qi = this.f144846a;
            if (c20262Qi != null) {
                this.f144850e.m132037b(c20262Qi);
            }
            m130057a(this.f144846a);
            C20095K1 c20095k1 = this.f144866u;
            Context context = this.f144848c;
            C19923D4 c19923d4 = this.f144853h;
            c20095k1.getClass();
            this.f144857l = new C20633f2(context, c19923d4, C20219P0.m130902i().m130922s().m133554f(), new C20119L0());
            YandexMetrica.getReporter(this.f144848c, "20799a27-fa80-4b36-b2db-0f8141f24180");
            File fileM130675a = this.f144852g.m130675a(this.f144848c, "appmetrica_crashes");
            if (fileM130675a != null) {
                C20095K1 c20095k2 = this.f144866u;
                InterfaceC20365Um<File> interfaceC20365Um = this.f144868w;
                c20095k2.getClass();
                this.f144861p = new C20001G7(fileM130675a, interfaceC20365Um);
                ((C20978rn) this.f144865t).execute(new RunnableC20556c7(this.f144848c, fileM130675a, this.f144868w));
                this.f144861p.m130336a();
            }
            if (C20345U2.m131417a(21)) {
                C20095K1 c20095k3 = this.f144866u;
                C20633f2 c20633f2 = this.f144857l;
                c20095k3.getClass();
                this.f144869x = new C20529b8(new C20585d8(c20633f2));
                this.f144867v = new C19945E1(this);
                if (this.f144863r.m132301b()) {
                    this.f144869x.mo130779a();
                    ((C20978rn) this.f144870y).m132899a(new RunnableC20855n8(), 1L, TimeUnit.MINUTES);
                }
            }
            C20219P0.m130902i().m130911g().m130940a(this.f144846a);
            this.f144847b = true;
        }
        if (C20345U2.m131417a(21)) {
            this.f144862q.mo131558a(this.f144867v);
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21145y1
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public void mo130069a(int i3, Bundle bundle) {
        this.f144871z.m132139a(i3, bundle);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20195O1
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public void mo130070a(Intent intent) {
        this.f144854i.mo130070a(intent);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20195O1
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public void mo130071a(Intent intent, int i3) {
        m130058b(intent, i3);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20195O1
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public void mo130072a(Intent intent, int i3, int i4) {
        m130058b(intent, i4);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21145y1
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public void mo130073a(@NonNull Bundle bundle) {
        Integer numM130062c = m130062c(bundle);
        if (numM130062c != null) {
            this.f144864s.m130197b(numM130062c.intValue());
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21145y1
    /* JADX INFO: renamed from: a */
    public void mo130074a(@NonNull MetricaService.InterfaceC19773e interfaceC19773e) {
        this.f144849d = interfaceC19773e;
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public void m130075a(@NonNull File file) {
        this.f144857l.m132056a(file);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21145y1
    @WorkerThread
    @Deprecated
    /* JADX INFO: renamed from: a */
    public void mo130076a(String str, int i3, String str2, Bundle bundle) {
        bundle.setClassLoader(CounterConfiguration.class.getClassLoader());
        this.f144857l.m132055a(new C20766k0(str2, str, i3, new C20191Nm()), bundle);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20195O1
    @MainThread
    /* JADX INFO: renamed from: b */
    public void mo130077b() {
        if (C20345U2.m131417a(21)) {
            this.f144862q.mo131559b(this.f144867v);
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20195O1
    @WorkerThread
    /* JADX INFO: renamed from: b */
    public void mo130078b(Intent intent) {
        this.f144854i.mo130078b(intent);
        if (intent != null) {
            String action = intent.getAction();
            Uri data = intent.getData();
            String encodedAuthority = data == null ? null : data.getEncodedAuthority();
            if ("com.yandex.metrica.IMetricaService".equals(action) && data != null && data.getPath().equals("/client")) {
                int i3 = Integer.parseInt(data.getQueryParameter("pid"));
                this.f144853h.m130156a(encodedAuthority, i3, data.getQueryParameter("psid"));
                this.f144864s.m130195a(i3);
            }
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21145y1
    @WorkerThread
    /* JADX INFO: renamed from: b */
    public void mo130079b(@NonNull Bundle bundle) {
        Integer numM130062c = m130062c(bundle);
        if (numM130062c != null) {
            this.f144864s.m130199c(numM130062c.intValue());
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20195O1
    @WorkerThread
    /* JADX INFO: renamed from: c */
    public void mo130080c(Intent intent) {
        this.f144854i.mo130080c(intent);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20195O1
    @WorkerThread
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        C20902p1.m132740a(this.f144848c).m132744b(configuration);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21145y1
    @WorkerThread
    public void reportData(Bundle bundle) {
        bundle.setClassLoader(CounterConfiguration.class.getClassLoader());
        this.f144851f.m132210a();
        this.f144857l.m132055a(C20766k0.m132395a(bundle), bundle);
    }
}
