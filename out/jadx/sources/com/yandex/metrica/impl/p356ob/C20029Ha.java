package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import com.json.C13977r8;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Ha */
/* JADX INFO: loaded from: classes4.dex */
public class C20029Ha implements InterfaceC20614ea<C20386Vi, C20782kg.s> {

    /* JADX INFO: renamed from: a */
    private static final EnumMap<C20386Vi.b, String> f145311a;

    /* JADX INFO: renamed from: b */
    private static final Map<String, C20386Vi.b> f145312b;

    static {
        EnumMap<C20386Vi.b, String> enumMap = new EnumMap<>(C20386Vi.b.class);
        f145311a = enumMap;
        HashMap map = new HashMap();
        f145312b = map;
        C20386Vi.b bVar = C20386Vi.b.WIFI;
        enumMap.put(bVar, C13977r8.f102826b);
        C20386Vi.b bVar2 = C20386Vi.b.CELL;
        enumMap.put(bVar2, "cell");
        map.put(C13977r8.f102826b, bVar);
        map.put("cell", bVar2);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public C20386Vi mo130023a(@NonNull C20782kg.s sVar) {
        C20782kg.t tVar = sVar.f148046b;
        C20386Vi.a aVar = tVar != null ? new C20386Vi.a(tVar.f148048b, tVar.f148049c) : null;
        C20782kg.t tVar2 = sVar.f148047c;
        return new C20386Vi(aVar, tVar2 != null ? new C20386Vi.a(tVar2.f148048b, tVar2.f148049c) : null);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20782kg.s mo130024b(@NonNull C20386Vi c20386Vi) {
        C20782kg.s sVar = new C20782kg.s();
        if (c20386Vi.f146579a != null) {
            C20782kg.t tVar = new C20782kg.t();
            sVar.f148046b = tVar;
            C20386Vi.a aVar = c20386Vi.f146579a;
            tVar.f148048b = aVar.f146581a;
            tVar.f148049c = aVar.f146582b;
        }
        if (c20386Vi.f146580b != null) {
            C20782kg.t tVar2 = new C20782kg.t();
            sVar.f148047c = tVar2;
            C20386Vi.a aVar2 = c20386Vi.f146580b;
            tVar2.f148048b = aVar2.f146581a;
            tVar2.f148049c = aVar2.f146582b;
        }
        return sVar;
    }
}
