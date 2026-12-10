package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.mb */
/* JADX INFO: loaded from: classes4.dex */
public class C20831mb implements InterfaceC20804lb<C19880Bb> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20858nb f148211a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20723ib f148212b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20366Un f148213c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C20966rb f148214d;

    public C20831mb() {
        this(new C20858nb(), new C20723ib(), new C20366Un(100), new C20966rb());
    }

    @VisibleForTesting
    C20831mb(@NonNull C20858nb c20858nb, @NonNull C20723ib c20723ib, @NonNull C20366Un c20366Un, @NonNull C20966rb c20966rb) {
        this.f148211a = c20858nb;
        this.f148212b = c20723ib;
        this.f148213c = c20366Un;
        this.f148214d = c20966rb;
    }

    /* JADX INFO: renamed from: a */
    private C20283Rf m132617a(@NonNull C20283Rf c20283Rf) {
        C20283Rf c20283Rf2 = new C20283Rf();
        c20283Rf2.f146087b = c20283Rf.f146087b;
        C20283Rf.h hVar = new C20283Rf.h();
        c20283Rf2.f146092g = hVar;
        hVar.f146112b = new C20283Rf.f();
        C20283Rf.f fVar = c20283Rf2.f146092g.f146112b;
        C20283Rf.f fVar2 = c20283Rf.f146092g.f146112b;
        fVar.f146105c = fVar2.f146105c;
        fVar.f146104b = fVar2.f146104b;
        fVar.f146108f = fVar2.f146108f;
        fVar.f146106d = fVar2.f146106d;
        return c20283Rf2;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a */
    public Object mo130023a(@NonNull List<C21020tb<C20283Rf, InterfaceC19992Fn>> list) {
        throw new UnsupportedOperationException();
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: b */
    public List<C21020tb<C20283Rf, InterfaceC19992Fn>> mo130024b(@NonNull Object obj) {
        C21020tb<C20283Rf.i, InterfaceC19992Fn> c21020tbMo130024b;
        C19880Bb c19880Bb = (C19880Bb) obj;
        C20283Rf c20283Rf = new C20283Rf();
        c20283Rf.f146087b = c19880Bb.f144881b;
        c20283Rf.f146092g = new C20283Rf.h();
        C19905Cb c19905Cb = c19880Bb.f144882c;
        C20283Rf.f fVar = new C20283Rf.f();
        fVar.f146104b = C20196O2.m130864c(c19905Cb.f144934a);
        C20267Qn<String, InterfaceC19992Fn> c20267QnMo131264a = this.f148213c.mo131264a(c19905Cb.f144935b);
        fVar.f146105c = C20196O2.m130864c(c20267QnMo131264a.f146042a);
        fVar.f146108f = c19905Cb.f144936c.size();
        Map<String, String> map = c19905Cb.f144937d;
        if (map != null) {
            c21020tbMo130024b = this.f148211a.mo130024b(map);
            fVar.f146106d = c21020tbMo130024b.f148774a;
        } else {
            c21020tbMo130024b = null;
        }
        c20283Rf.f146092g.f146112b = fVar;
        InterfaceC19992Fn interfaceC19992FnM130225a = C19967En.m130225a(c20267QnMo131264a, c21020tbMo130024b);
        List<C19855Ab> list = c19905Cb.f144936c;
        ArrayList arrayList = new ArrayList();
        this.f148214d.getClass();
        int iM131804a = c20283Rf.f146087b != new C20283Rf().f146087b ? C20520b.m131804a(1, c20283Rf.f146087b) : 0;
        C20283Rf.q qVar = c20283Rf.f146088c;
        if (qVar != null) {
            iM131804a += C20520b.m131806a(2, qVar);
        }
        C20283Rf.o oVar = c20283Rf.f146089d;
        if (oVar != null) {
            iM131804a += C20520b.m131806a(3, oVar);
        }
        C20283Rf.p pVar = c20283Rf.f146090e;
        int i3 = 4;
        if (pVar != null) {
            iM131804a += C20520b.m131806a(4, pVar);
        }
        C20283Rf.b bVar = c20283Rf.f146091f;
        if (bVar != null) {
            iM131804a += C20520b.m131806a(5, bVar);
        }
        C20283Rf.h hVar = c20283Rf.f146092g;
        if (hVar != null) {
            iM131804a += C20520b.m131806a(6, hVar);
        }
        ArrayList arrayList2 = new ArrayList();
        C20283Rf c20283RfM132617a = m132617a(c20283Rf);
        InterfaceC19992Fn interfaceC19992FnM130225a2 = interfaceC19992FnM130225a;
        int i4 = iM131804a;
        int i5 = 0;
        while (i5 < list.size()) {
            C19855Ab c19855Ab = list.get(i5);
            C20283Rf.g gVar = new C20283Rf.g();
            gVar.f146110b = i5;
            C21020tb<C20283Rf.c, InterfaceC19992Fn> c21020tbMo130024b2 = this.f148212b.mo130024b(c19855Ab);
            gVar.f146111c = c21020tbMo130024b2.f148774a;
            this.f148214d.getClass();
            int iM131817c = C20520b.m131817c(i3);
            int iM131811a = C20520b.m131811a(gVar);
            int iM131814b = iM131817c + iM131811a + ((iM131811a & (-128)) == 0 ? 0 : C20520b.m131814b(iM131811a));
            if (arrayList2.size() != 0 && i4 + iM131814b > 204800) {
                c20283RfM132617a.f146092g.f146112b.f146107e = (C20283Rf.g[]) arrayList2.toArray(new C20283Rf.g[arrayList2.size()]);
                ArrayList arrayList3 = new ArrayList();
                arrayList.add(new C21020tb(c20283RfM132617a, interfaceC19992FnM130225a2));
                interfaceC19992FnM130225a2 = interfaceC19992FnM130225a;
                i4 = iM131804a;
                c20283RfM132617a = m132617a(c20283Rf);
                arrayList2 = arrayList3;
            }
            arrayList2.add(gVar);
            interfaceC19992FnM130225a2 = C19967En.m130225a(interfaceC19992FnM130225a2, c21020tbMo130024b2);
            i4 += iM131814b;
            i5++;
            i3 = 4;
        }
        c20283RfM132617a.f146092g.f146112b.f146107e = (C20283Rf.g[]) arrayList2.toArray(new C20283Rf.g[arrayList2.size()]);
        arrayList.add(new C21020tb(c20283RfM132617a, interfaceC19992FnM130225a2));
        return arrayList;
    }
}
