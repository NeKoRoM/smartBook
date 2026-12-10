package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Si */
/* JADX INFO: loaded from: classes10.dex */
public class C20311Si {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20553c4 f146277a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final InterfaceC20237Pi f146278b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20262Qi.b f146279c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private volatile C20096K2 f146280d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private C20012Gi f146281e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final InterfaceC20216Om f146282f;

    /* JADX INFO: renamed from: g */
    @NonNull
    private final C20243Q f146283g;

    /* JADX INFO: renamed from: h */
    @NonNull
    private final C20973ri f146284h;

    /* JADX INFO: renamed from: i */
    @NonNull
    private final C19972F3 f146285i;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Si$a */
    /* JADX INFO: loaded from: classes9.dex */
    class a implements Function0<C20243Q> {
        a() {
        }

        @Override // kotlin.jvm.functions.Function0
        public Object invoke() {
            return C20311Si.this.f146283g;
        }
    }

    @VisibleForTesting
    C20311Si(@NonNull Context context, @NonNull C20553c4 c20553c4, @NonNull InterfaceC20237Pi interfaceC20237Pi, @NonNull C20262Qi.b bVar, @NonNull C20262Qi c20262Qi, @NonNull C21058um c21058um, @NonNull C20012Gi c20012Gi, @NonNull InterfaceC20216Om interfaceC20216Om, @NonNull C20243Q c20243q, @NonNull C20973ri c20973ri, @NonNull C19963Ej c19963Ej, @NonNull C19972F3 c19972f3) {
        this.f146277a = c20553c4;
        this.f146278b = interfaceC20237Pi;
        this.f146279c = bVar;
        this.f146281e = c20012Gi;
        this.f146282f = interfaceC20216Om;
        this.f146283g = c20243q;
        this.f146284h = c20973ri;
        this.f146285i = c19972f3;
        m131300a(c21058um, c19963Ej, c20262Qi);
    }

    private C20311Si(@NonNull Context context, @NonNull C20553c4 c20553c4, @NonNull C20783kh.b bVar, @NonNull InterfaceC20237Pi interfaceC20237Pi, @NonNull C20262Qi.b bVar2, @NonNull C20262Qi c20262Qi, @NonNull C21058um c21058um, @NonNull InterfaceC20216Om interfaceC20216Om, @NonNull C20243Q c20243q, @NonNull C20973ri c20973ri, @NonNull C19972F3 c19972f3) {
        this(context, c20553c4, interfaceC20237Pi, bVar2, c20262Qi, c21058um, new C20012Gi(new C20783kh.c(context, c20553c4.m131879b()), c20262Qi, bVar), interfaceC20216Om, c20243q, c20973ri, C19988Fj.m130316a(context).m130317a(context, new C20088Jj(bVar2)), c19972f3);
    }

    private C20311Si(@NonNull Context context, @NonNull C20553c4 c20553c4, @NonNull C20783kh.b bVar, @NonNull InterfaceC20237Pi interfaceC20237Pi, @NonNull C20262Qi.b bVar2, @NonNull C21058um c21058um, @NonNull InterfaceC20216Om interfaceC20216Om, @NonNull C20243Q c20243q, @NonNull C20973ri c20973ri, @NonNull C19972F3 c19972f3) {
        this(context, c20553c4, bVar, interfaceC20237Pi, bVar2, bVar2.m131124a(), c21058um, interfaceC20216Om, c20243q, c20973ri, c19972f3);
    }

    public C20311Si(@NonNull Context context, @NonNull String str, @NonNull C20783kh.b bVar, @NonNull InterfaceC20237Pi interfaceC20237Pi) {
        this(context, new C20446Y3(str), bVar, interfaceC20237Pi, new C20262Qi.b(context), new C21058um(context), new C20191Nm(), C20219P0.m130902i().m130909e(), new C20973ri(), C19972F3.m130230a());
    }

    /* JADX INFO: renamed from: a */
    private void m131299a(@NonNull C20262Qi c20262Qi) {
        ArrayList arrayList;
        InterfaceC20237Pi interfaceC20237Pi = this.f146278b;
        String strM131879b = this.f146277a.m131879b();
        C19987Fi.a aVar = (C19987Fi.a) interfaceC20237Pi;
        synchronized (C19987Fi.this.f145184b) {
            try {
                C19987Fi.this.f145185c = c20262Qi;
                Collection collectionM131740a = C19987Fi.this.f145183a.m131740a(strM131879b);
                arrayList = collectionM131740a == null ? new ArrayList() : new ArrayList(collectionM131740a);
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC20137Li) it.next()).mo130719a(c20262Qi);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m131300a(@NonNull C21058um c21058um, @NonNull C19963Ej c19963Ej, @NonNull C20262Qi c20262Qi) {
        C20262Qi.a aVarM131049a = c20262Qi.m131049a();
        if (!C20212Oi.m130891a(c20262Qi.m131047V())) {
            aVarM131049a = aVarM131049a.m131123l(c19963Ej.m130220a().f147420a);
        }
        String strM133134a = c21058um.m133134a();
        if (!C20212Oi.m130891a(c20262Qi.m131057i())) {
            aVarM131049a = aVarM131049a.m131105c(strM133134a).m131110e("");
        }
        if (!C20212Oi.m130891a(c20262Qi.m131058j())) {
            aVarM131049a = aVarM131049a.m131108d(strM133134a);
        }
        C20262Qi c20262QiM131097a = aVarM131049a.m131097a();
        m131301b(c20262QiM131097a);
        m131299a(c20262QiM131097a);
    }

    /* JADX INFO: renamed from: b */
    private synchronized void m131301b(@NonNull C20262Qi c20262Qi) {
        this.f146281e.m132121a(c20262Qi);
        this.f146279c.m131125a(c20262Qi);
        C20219P0.m130902i().m130905a(c20262Qi);
        this.f146285i.m130232a((C20022H3) new C20097K3(this.f146277a.m131879b(), c20262Qi));
    }

    @NonNull
    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    protected C20262Qi m131302a(@NonNull C21082vj c21082vj, @NonNull C20783kh c20783kh, @Nullable Long l2) {
        String strM133494c = C21166ym.m133494c(c20783kh.m132502D());
        Map<String, String> mapM130935b = c20783kh.m132501C().m130935b();
        String strM133279n = c21082vj.m133279n();
        String strM131063o = this.f146281e.m132126d().m131063o();
        if (!C21166ym.m133498d(C21166ym.m133473a(strM133279n))) {
            strM133279n = C21166ym.m133498d(C21166ym.m133473a(strM131063o)) ? strM131063o : null;
        }
        String strM131057i = this.f146281e.m132126d().m131057i();
        if (TextUtils.isEmpty(strM131057i)) {
            strM131057i = c21082vj.m133274i();
        }
        C20262Qi c20262QiM132126d = this.f146281e.m132126d();
        C20262Qi.a aVarM131118i = new C20262Qi.a(new C20286Ri.b(c21082vj.m133262e())).m131105c(strM131057i).m131110e(c21082vj.m133271h()).m131103c(this.f146282f.mo130850b()).m131108d(c20262QiM132126d.m131058j()).m131123l(c20262QiM132126d.m131047V()).m131114g(c21082vj.m133280o()).m131106c(c21082vj.m133215F()).m131101b(c20783kh.m132509K()).m131119i(c21082vj.m133289x()).m131111e(c21082vj.m133283r()).m131120j(c21082vj.m133288w()).m131122k(c21082vj.m133212C()).m131093a(c21082vj.m133259d()).m131094a(c21082vj.m133275j()).m131115g(c21082vj.m133285t()).m131095a(c21082vj.m133268g()).m131112f(strM133279n).m131118i(strM133494c);
        this.f146284h.getClass();
        Map<String, String> mapM133473a = C21166ym.m133473a(strM133279n);
        C20262Qi.a aVarM131096a = aVarM131118i.m131107c(C20345U2.m131424b(mapM130935b) ? C20345U2.m131424b(mapM133473a) : mapM133473a.equals(mapM130935b)).m131116h(C21166ym.m133494c(mapM130935b)).m131080a(c21082vj.m133213D()).m131109d(c21082vj.m133282q()).m131079a(c21082vj.m133223N()).m131121j(c21082vj.m133290y()).m131100b(c21082vj.m133265f()).m131076a(c21082vj.m133287v()).m131117h(c21082vj.m133286u()).m131078a(c21082vj.m133211B()).m131084a(c21082vj.m133216G()).m131096a(true);
        Long lValueOf = Long.valueOf((System.currentTimeMillis() / 1000) * 1000);
        if (l2 != null) {
            lValueOf = l2;
        }
        return aVarM131096a.m131098b(lValueOf.longValue()).m131075a(this.f146281e.m132124b().m132512a(l2.longValue())).m131102b(false).m131092a(c21082vj.m133281p()).m131077a(c21082vj.m133210A()).m131087a(c21082vj.m133220K()).m131099b(c21082vj.m133219J()).m131104c(c21082vj.m133221L()).m131082a(c21082vj.m133218I()).m131085a(c21082vj.m133217H()).m131090a(c21082vj.m133255c()).m131086a(c21082vj.m133276k()).m131113f(c21082vj.m133284s()).m131089a(c21082vj.m133251b()).m131088a(c21082vj.m133225a()).m131081a(c21082vj.m133277l()).m131091a(c21082vj.m133278m()).m131083a(c21082vj.m133214E()).m131097a();
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public C20553c4 m131303a() {
        return this.f146277a;
    }

    /* JADX INFO: renamed from: a */
    public void m131304a(@NonNull EnumC20037Hi enumC20037Hi) {
        ArrayList arrayList;
        synchronized (this) {
            this.f146280d = null;
        }
        InterfaceC20237Pi interfaceC20237Pi = this.f146278b;
        String strM131879b = this.f146277a.m131879b();
        C20262Qi c20262QiM132126d = this.f146281e.m132126d();
        C19987Fi.a aVar = (C19987Fi.a) interfaceC20237Pi;
        synchronized (C19987Fi.this.f145184b) {
            try {
                Collection collectionM131740a = C19987Fi.this.f145183a.m131740a(strM131879b);
                arrayList = collectionM131740a == null ? new ArrayList() : new ArrayList(collectionM131740a);
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC20137Li) it.next()).mo130718a(enumC20037Hi, c20262QiM132126d);
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m131305a(@NonNull C20783kh.b bVar) {
        boolean z2;
        try {
            this.f146281e.m130378a(bVar);
            C20783kh c20783khM132124b = this.f146281e.m132124b();
            if (c20783khM132124b.m132510L()) {
                List<String> listM132506H = c20783khM132124b.m132506H();
                boolean z3 = true;
                C20262Qi.a aVarM131101b = null;
                if (!C20345U2.m131423b(listM132506H) || C20345U2.m131423b(c20783khM132124b.m132509K())) {
                    z2 = false;
                } else {
                    aVarM131101b = this.f146281e.m132126d().m131049a().m131101b((List<String>) null);
                    z2 = true;
                }
                if (C20345U2.m131423b(listM132506H) || C20345U2.m131419a(listM132506H, c20783khM132124b.m132509K())) {
                    z3 = z2;
                } else {
                    aVarM131101b = this.f146281e.m132126d().m131049a().m131101b(listM132506H);
                }
                if (z3) {
                    C20262Qi c20262QiM131097a = aVarM131101b.m131097a();
                    m131301b(c20262QiM131097a);
                    m131299a(c20262QiM131097a);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    /* JADX INFO: renamed from: a */
    public void m131306a(@NonNull C21082vj c21082vj, @NonNull C20783kh c20783kh, @Nullable Map<String, List<String>> map) {
        Long lValueOf;
        C20262Qi c20262QiM131302a;
        synchronized (this) {
            if (C20345U2.m131424b(map)) {
                lValueOf = null;
            } else {
                List<String> list = map.get("Date");
                if (C20345U2.m131423b(list)) {
                    lValueOf = null;
                } else {
                    try {
                        lValueOf = Long.valueOf(new SimpleDateFormat("E, d MMM yyyy HH:mm:ss z", Locale.US).parse(list.get(0)).getTime());
                    } catch (Throwable unused) {
                        lValueOf = null;
                    }
                }
            }
            if (lValueOf == null) {
                lValueOf = 0L;
            }
            C20141Lm.m130726c().m130727a(lValueOf.longValue(), c21082vj.m133222M());
            c20262QiM131302a = m131302a(c21082vj, c20783kh, lValueOf);
            synchronized (this) {
                this.f146280d = null;
            }
            m131299a(c20262QiM131302a);
        }
        m131301b(c20262QiM131302a);
        m131299a(c20262QiM131302a);
    }

    /* JADX INFO: renamed from: a */
    public synchronized boolean m131307a(@Nullable List<String> list, @NonNull Map<String, String> map) {
        return !C20212Oi.m130890a(this.f146281e.m132126d(), list, map, new a());
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public synchronized C20096K2 m131308b() {
        try {
            if (!m131310d()) {
                return null;
            }
            if (this.f146280d == null) {
                this.f146280d = new C20096K2(this, this.f146281e.m132124b());
            }
            return this.f146280d;
        } catch (Throwable th) {
            throw th;
        }
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public C20262Qi m131309c() {
        return this.f146281e.m132126d();
    }

    /* JADX INFO: renamed from: d */
    public synchronized boolean m131310d() {
        boolean zM130892b;
        C20262Qi c20262QiM132126d = this.f146281e.m132126d();
        zM130892b = C20212Oi.m130892b(c20262QiM132126d);
        if (!zM130892b) {
            boolean zM130889a = C20212Oi.m130889a(c20262QiM132126d);
            zM130892b = (!zM130889a || this.f146284h.m132890a(this.f146281e.m132124b().m132502D(), c20262QiM132126d, this.f146283g)) ? !zM130889a : true;
        }
        return zM130892b;
    }
}
