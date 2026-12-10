package com.yandex.metrica.impl.p356ob;

import android.util.Pair;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.za */
/* JADX INFO: loaded from: classes3.dex */
public class C21181za implements InterfaceC20614ea {

    /* JADX INFO: renamed from: a */
    private static final Map<Integer, C19887Bi.a> f149368a = Collections.unmodifiableMap(new a());

    /* JADX INFO: renamed from: b */
    private static final Map<C19887Bi.a, Integer> f149369b = Collections.unmodifiableMap(new b());

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.za$a */
    class a extends HashMap<Integer, C19887Bi.a> {
        a() {
            put(1, C19887Bi.a.WIFI);
            put(2, C19887Bi.a.CELL);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.za$b */
    /* JADX INFO: loaded from: classes8.dex */
    class b extends HashMap<C19887Bi.a, Integer> {
        b() {
            put(C19887Bi.a.WIFI, 1);
            put(C19887Bi.a.CELL, 2);
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C19887Bi mo130023a(@NonNull C20782kg.n nVar) {
        String str = nVar.f148021b;
        String str2 = nVar.f148022c;
        String str3 = nVar.f148023d;
        C20782kg.n.a[] aVarArr = nVar.f148024e;
        ArrayList arrayList = new ArrayList(aVarArr.length);
        for (C20782kg.n.a aVar : aVarArr) {
            arrayList.add(new Pair(aVar.f148028b, aVar.f148029c));
        }
        Long lValueOf = Long.valueOf(nVar.f148025f);
        int[] iArr = nVar.f148026g;
        ArrayList arrayList2 = new ArrayList(iArr.length);
        for (int i3 : iArr) {
            arrayList2.add(f149368a.get(Integer.valueOf(i3)));
        }
        return new C19887Bi(str, str2, str3, arrayList, lValueOf, arrayList2);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20782kg.n mo130024b(@NonNull C19887Bi c19887Bi) {
        C20782kg.n nVar = new C20782kg.n();
        nVar.f148021b = c19887Bi.f144894a;
        nVar.f148022c = c19887Bi.f144895b;
        nVar.f148023d = c19887Bi.f144896c;
        List<Pair<String, String>> list = c19887Bi.f144897d;
        C20782kg.n.a[] aVarArr = new C20782kg.n.a[list.size()];
        int i3 = 0;
        for (Pair<String, String> pair : list) {
            C20782kg.n.a aVar = new C20782kg.n.a();
            aVar.f148028b = (String) pair.first;
            aVar.f148029c = (String) pair.second;
            aVarArr[i3] = aVar;
            i3++;
        }
        nVar.f148024e = aVarArr;
        Long l2 = c19887Bi.f144898e;
        nVar.f148025f = l2 == null ? 0L : l2.longValue();
        List<C19887Bi.a> list2 = c19887Bi.f144899f;
        int[] iArr = new int[list2.size()];
        for (int i4 = 0; i4 < list2.size(); i4++) {
            iArr[i4] = f149369b.get(list2.get(i4)).intValue();
        }
        nVar.f148026g = iArr;
        return nVar;
    }
}
