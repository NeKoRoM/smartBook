package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ya */
/* JADX INFO: loaded from: classes2.dex */
public class C21154ya implements InterfaceC20614ea {

    /* JADX INFO: renamed from: a */
    private static final Map<Integer, C20523b2.d> f149257a = Collections.unmodifiableMap(new a());

    /* JADX INFO: renamed from: b */
    private static final Map<C20523b2.d, Integer> f149258b = Collections.unmodifiableMap(new b());

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ya$a */
    /* JADX INFO: loaded from: classes12.dex */
    class a extends HashMap<Integer, C20523b2.d> {
        a() {
            put(1, C20523b2.d.WIFI);
            put(2, C20523b2.d.CELL);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ya$b */
    /* JADX INFO: loaded from: classes5.dex */
    class b extends HashMap<C20523b2.d, Integer> {
        b() {
            put(C20523b2.d.WIFI, 1);
            put(C20523b2.d.CELL, 2);
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a */
    public Object mo130023a(@NonNull Object obj) {
        C20701hg c20701hg = (C20701hg) obj;
        ArrayList arrayList = new ArrayList();
        C20701hg.a[] aVarArr = c20701hg.f147534b;
        int length = aVarArr.length;
        boolean z2 = false;
        int i3 = 0;
        while (i3 < length) {
            C20701hg.a aVar = aVarArr[i3];
            String str = aVar.f147537b;
            String str2 = aVar.f147538c;
            String str3 = aVar.f147539d;
            C20701hg.a.C28385a[] c28385aArr = aVar.f147540e;
            C20490Zm c20490Zm = new C20490Zm(z2);
            int length2 = c28385aArr.length;
            int i4 = 0;
            while (i4 < length2) {
                C20701hg.a.C28385a c28385a = c28385aArr[i4];
                c20490Zm.m131741a(c28385a.f147544b, c28385a.f147545c);
                i4++;
                aVarArr = aVarArr;
            }
            C20701hg.a[] aVarArr2 = aVarArr;
            long j3 = aVar.f147541f;
            int[] iArr = aVar.f147542g;
            ArrayList arrayList2 = new ArrayList(iArr.length);
            int length3 = iArr.length;
            int i5 = 0;
            while (i5 < length3) {
                arrayList2.add(f149257a.get(Integer.valueOf(iArr[i5])));
                i5++;
                iArr = iArr;
                length = length;
            }
            arrayList.add(new C20809lg.e.a(str, str2, str3, c20490Zm, j3, arrayList2));
            i3++;
            aVarArr = aVarArr2;
            z2 = false;
        }
        return new C20809lg.e(arrayList, Arrays.asList(c20701hg.f147535c));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: b */
    public Object mo130024b(@NonNull Object obj) {
        C20809lg.e eVar = (C20809lg.e) obj;
        C20701hg c20701hg = new C20701hg();
        Set<String> setM132589a = eVar.m132589a();
        c20701hg.f147535c = (String[]) setM132589a.toArray(new String[((HashSet) setM132589a).size()]);
        List<C20809lg.e.a> listM132591b = eVar.m132591b();
        C20701hg.a[] aVarArr = new C20701hg.a[listM132591b.size()];
        for (int i3 = 0; i3 < listM132591b.size(); i3++) {
            C20809lg.e.a aVar = listM132591b.get(i3);
            C20701hg.a aVar2 = new C20701hg.a();
            aVar2.f147537b = aVar.f148167a;
            aVar2.f147538c = aVar.f148168b;
            C20701hg.a.C28385a[] c28385aArr = new C20701hg.a.C28385a[aVar.f148170d.m131746c()];
            int i4 = 0;
            for (Map.Entry<String, ? extends Collection<String>> entry : aVar.f148170d.m131742a()) {
                for (String str : entry.getValue()) {
                    C20701hg.a.C28385a c28385a = new C20701hg.a.C28385a();
                    c28385a.f147544b = entry.getKey();
                    c28385a.f147545c = str;
                    c28385aArr[i4] = c28385a;
                    i4++;
                }
            }
            aVar2.f147540e = c28385aArr;
            aVar2.f147539d = aVar.f148169c;
            aVar2.f147541f = aVar.f148171e;
            List<C20523b2.d> list = aVar.f148172f;
            int[] iArr = new int[list.size()];
            for (int i5 = 0; i5 < list.size(); i5++) {
                iArr[i5] = f149258b.get(list.get(i5)).intValue();
            }
            aVar2.f147542g = iArr;
            aVarArr[i3] = aVar2;
        }
        c20701hg.f147534b = aVarArr;
        return c20701hg;
    }
}
