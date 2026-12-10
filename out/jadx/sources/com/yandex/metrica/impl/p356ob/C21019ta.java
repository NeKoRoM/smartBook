package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ta */
/* JADX INFO: loaded from: classes3.dex */
public class C21019ta implements InterfaceC20614ea {
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20725id mo130023a(@NonNull C20782kg.k.b bVar) {
        C20143M.b.a aVar;
        C19943E.a aVar2;
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        if (bVar.f148013b.length != 0) {
            int i4 = 0;
            while (true) {
                int[] iArr = bVar.f148013b;
                if (i4 >= iArr.length) {
                    break;
                }
                int i5 = iArr[i4];
                if (i5 == 0) {
                    aVar = C20143M.b.a.NONE;
                } else if (i5 == 1) {
                    aVar = C20143M.b.a.USB;
                } else if (i5 != 2) {
                    aVar = i5 != 3 ? C20143M.b.a.UNKNOWN : C20143M.b.a.AC;
                } else {
                    aVar = C20143M.b.a.WIRELESS;
                }
                arrayList.add(aVar);
                i4++;
            }
        } else {
            arrayList.addAll(Arrays.asList(C20143M.b.a.values()));
        }
        ArrayList arrayList2 = new ArrayList();
        if (bVar.f148014c.length != 0) {
            while (true) {
                int[] iArr2 = bVar.f148014c;
                if (i3 >= iArr2.length) {
                    break;
                }
                int i6 = iArr2[i3];
                if (i6 != 0) {
                    aVar2 = i6 != 2 ? C19943E.a.UNKNOWN : C19943E.a.VISIBLE;
                } else {
                    aVar2 = C19943E.a.BACKGROUND;
                }
                arrayList2.add(aVar2);
                i3++;
            }
        } else {
            arrayList2.addAll(Arrays.asList(C19943E.a.values()));
        }
        return new C20725id(arrayList, arrayList2);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20782kg.k.b mo130024b(@NonNull C20725id c20725id) {
        C20782kg.k.b bVar = new C20782kg.k.b();
        bVar.f148013b = new int[c20725id.f147603a.size()];
        Iterator<C20143M.b.a> it = c20725id.f147603a.iterator();
        int i3 = 0;
        while (true) {
            int i4 = 3;
            if (!it.hasNext()) {
                break;
            }
            C20143M.b.a next = it.next();
            int[] iArr = bVar.f148013b;
            int iOrdinal = next.ordinal();
            if (iOrdinal == 1) {
                i4 = 0;
            } else if (iOrdinal == 2) {
                i4 = 1;
            } else if (iOrdinal == 3) {
                i4 = 2;
            } else if (iOrdinal != 4) {
                i4 = 4;
            }
            iArr[i3] = i4;
            i3++;
        }
        bVar.f148014c = new int[c20725id.f147604b.size()];
        int i5 = 0;
        for (C19943E.a aVar : c20725id.f147604b) {
            int[] iArr2 = bVar.f148014c;
            int iOrdinal2 = aVar.ordinal();
            iArr2[i5] = iOrdinal2 != 1 ? iOrdinal2 != 2 ? 3 : 2 : 0;
            i5++;
        }
        return bVar;
    }
}
