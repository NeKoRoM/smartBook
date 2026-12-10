package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.C21201p;
import com.yandex.metrica.IIdentifierCallback;
import com.yandex.metrica.impl.interact.CellularNetworkInfo;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sg */
/* JADX INFO: loaded from: classes9.dex */
public class C20998sg {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C21025tg f148639a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final InterfaceExecutorC21005sn f148640b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20836mg f148641c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final InterfaceC21060uo<Context> f148642d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final InterfaceC21060uo<String> f148643e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final C20241Pm f148644f;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sg$a */
    /* JADX INFO: loaded from: classes10.dex */
    class a extends AbstractRunnableC20116Km {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f148645a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ IIdentifierCallback f148646b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ List f148647c;

        a(Context context, IIdentifierCallback iIdentifierCallback, List list) {
            this.f148645a = context;
            this.f148646b = iIdentifierCallback;
            this.f148647c = list;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractRunnableC20116Km
        /* JADX INFO: renamed from: a */
        public void mo130669a() throws Exception {
            C21025tg c21025tg = C20998sg.this.f148639a;
            Context context = this.f148645a;
            c21025tg.getClass();
            C20796l3.m132537a(context).m132556a(this.f148646b, this.f148647c);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sg$b */
    /* JADX INFO: loaded from: classes11.dex */
    class b extends AbstractCallableC20091Jm<String> {
        b() {
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractCallableC20091Jm
        /* JADX INFO: renamed from: a */
        public String mo130622a() throws Exception {
            C20998sg.this.f148639a.getClass();
            C20796l3 c20796l3M132551k = C20796l3.m132551k();
            if (c20796l3M132551k == null) {
                return null;
            }
            return c20796l3M132551k.m132564e().mo132020a();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sg$c */
    /* JADX INFO: loaded from: classes.dex */
    class c extends AbstractCallableC20091Jm<Boolean> {
        c() {
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractCallableC20091Jm
        /* JADX INFO: renamed from: a */
        public Boolean mo130622a() throws Exception {
            C20998sg.this.f148639a.getClass();
            C20796l3 c20796l3M132551k = C20796l3.m132551k();
            if (c20796l3M132551k == null) {
                return null;
            }
            return c20796l3M132551k.m132564e().mo132023b();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sg$d */
    /* JADX INFO: loaded from: classes14.dex */
    class d extends AbstractRunnableC20116Km {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f148651a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f148652b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f148653c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Map f148654d;

        d(int i3, String str, String str2, Map map) {
            this.f148651a = i3;
            this.f148652b = str;
            this.f148653c = str2;
            this.f148654d = map;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractRunnableC20116Km
        /* JADX INFO: renamed from: a */
        public void mo130669a() throws Exception {
            C20998sg.m132927b(C20998sg.this).mo130549a(this.f148651a, this.f148652b, this.f148653c, this.f148654d);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sg$e */
    /* JADX INFO: loaded from: classes4.dex */
    class e extends AbstractRunnableC20116Km {
        e() {
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractRunnableC20116Km
        /* JADX INFO: renamed from: a */
        public void mo130669a() throws Exception {
            C20998sg.m132927b(C20998sg.this).sendEventsBuffer();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sg$f */
    /* JADX INFO: loaded from: classes11.dex */
    class f extends AbstractRunnableC20116Km {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ boolean f148657a;

        f(boolean z2) {
            this.f148657a = z2;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractRunnableC20116Km
        /* JADX INFO: renamed from: a */
        public void mo130669a() throws Exception {
            C21025tg c21025tg = C20998sg.this.f148639a;
            boolean z2 = this.f148657a;
            c21025tg.getClass();
            C20796l3.m132543b(z2);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sg$g */
    /* JADX INFO: loaded from: classes10.dex */
    class g extends AbstractRunnableC20116Km {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C21201p.Ucc f148659a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ boolean f148660b;

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sg$g$a */
        /* JADX INFO: loaded from: classes9.dex */
        class a implements InterfaceC20215Ol {
            a() {
            }

            @Override // com.yandex.metrica.impl.p356ob.InterfaceC20215Ol
            public void onError(@NonNull String str) {
                g.this.f148659a.onError(str);
            }

            @Override // com.yandex.metrica.impl.p356ob.InterfaceC20215Ol
            public void onResult(@NonNull JSONObject jSONObject) {
                g.this.f148659a.onResult(jSONObject);
            }
        }

        g(C21201p.Ucc ucc, boolean z2) {
            this.f148659a = ucc;
            this.f148660b = z2;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractRunnableC20116Km
        /* JADX INFO: renamed from: a */
        public void mo130669a() throws Exception {
            C20998sg.m132927b(C20998sg.this).mo130659a(new a(), this.f148660b);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sg$h */
    /* JADX INFO: loaded from: classes11.dex */
    class h extends AbstractRunnableC20116Km {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f148663a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f148664b;

        h(Context context, Map map) {
            this.f148663a = context;
            this.f148664b = map;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractRunnableC20116Km
        /* JADX INFO: renamed from: a */
        public void mo130669a() throws Exception {
            C21025tg c21025tg = C20998sg.this.f148639a;
            Context context = this.f148663a;
            c21025tg.getClass();
            C20796l3.m132537a(context).m132557a(this.f148664b);
        }
    }

    public C20998sg(@NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull C21025tg c21025tg) {
        this(interfaceExecutorC21005sn, c21025tg, new C20836mg(c21025tg), new C20979ro(new C20952qo("Context")), new C20979ro(new C20952qo("Event name")), new C20241Pm());
    }

    public C20998sg(@NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull C21025tg c21025tg, @NonNull C20836mg c20836mg, @NonNull InterfaceC21060uo<Context> interfaceC21060uo, @NonNull InterfaceC21060uo<String> interfaceC21060uo2, @NonNull C20241Pm c20241Pm) {
        this.f148639a = c21025tg;
        this.f148640b = interfaceExecutorC21005sn;
        this.f148641c = c20836mg;
        this.f148642d = interfaceC21060uo;
        this.f148643e = interfaceC21060uo2;
        this.f148644f = c20241Pm;
    }

    /* JADX INFO: renamed from: b */
    static InterfaceC20343U0 m132927b(C20998sg c20998sg) {
        c20998sg.f148639a.getClass();
        return C20796l3.m132551k().m132563d().m133001b();
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public String m132928a(Context context) {
        this.f148642d.mo130566a(context);
        return this.f148644f.m130975a(context) ? new CellularNetworkInfo(context).getCelluralInfo() : "";
    }

    /* JADX INFO: renamed from: a */
    public void m132929a(int i3, @NonNull String str, @Nullable String str2, @Nullable Map<String, String> map) {
        this.f148641c.mo130566a(null);
        this.f148643e.mo130566a(str);
        ((C20978rn) this.f148640b).execute(new d(i3, str, str2, map));
    }

    /* JADX INFO: renamed from: a */
    public void m132930a(@NonNull Context context, @NonNull IIdentifierCallback iIdentifierCallback, @NonNull List<String> list) {
        this.f148642d.mo130566a(context);
        ((C20978rn) this.f148640b).execute(new a(context, iIdentifierCallback, list));
    }

    /* JADX INFO: renamed from: a */
    public void m132931a(@NonNull Context context, @Nullable Map<String, Object> map) {
        this.f148642d.mo130566a(context);
        ((C20978rn) this.f148640b).execute(new h(context, map));
    }

    /* JADX INFO: renamed from: a */
    public void m132932a(@NonNull Context context, boolean z2) {
        this.f148642d.mo130566a(context);
        ((C20978rn) this.f148640b).execute(new f(z2));
    }

    /* JADX INFO: renamed from: a */
    public void m132933a(@NonNull C21201p.Ucc ucc, boolean z2) {
        this.f148639a.getClass();
        if (!C20796l3.m132549i()) {
            ucc.onError("Main API key is not activated");
            return;
        }
        ((C20978rn) this.f148640b).execute(new g(ucc, z2));
    }

    /* JADX INFO: renamed from: a */
    public boolean m132934a() {
        this.f148639a.getClass();
        return C20796l3.m132548h();
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public String m132935b(@NonNull Context context) {
        this.f148642d.mo130566a(context);
        this.f148639a.getClass();
        return C20796l3.m132537a(context).m132561c();
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public Future<String> m132936b() {
        return ((C20978rn) this.f148640b).m132896a(new b());
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public String m132937c(@NonNull Context context) {
        this.f148642d.mo130566a(context);
        return context.getPackageName();
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public Future<Boolean> m132938c() {
        return ((C20978rn) this.f148640b).m132896a(new c());
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public String m132939d(@NonNull Context context) {
        this.f148642d.mo130566a(context);
        this.f148639a.getClass();
        return C20796l3.m132537a(context).m132553a();
    }

    /* JADX INFO: renamed from: d */
    public void m132940d() {
        this.f148641c.mo130566a(null);
        ((C20978rn) this.f148640b).execute(new e());
    }
}
