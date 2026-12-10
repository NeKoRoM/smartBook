package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.X9 */
/* JADX INFO: loaded from: classes14.dex */
public class C20427X9 implements InterfaceC20614ea<C20507ae, C20537bg> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20503aa f146738a;

    public C20427X9() {
        this(new C20503aa());
    }

    @VisibleForTesting
    C20427X9(@NonNull C20503aa c20503aa) {
        this.f146738a = c20503aa;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a */
    public C20507ae mo130023a(@NonNull C20537bg c20537bg) {
        C20537bg c20537bg2 = c20537bg;
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            C20537bg.b[] bVarArr = c20537bg2.f147095b;
            if (i4 >= bVarArr.length) {
                break;
            }
            C20537bg.b bVar = bVarArr[i4];
            arrayList.add(new C20726ie(bVar.f147101b, bVar.f147102c));
            i4++;
        }
        C20537bg.a aVar = c20537bg2.f147096c;
        C20018H c20018hMo130023a = aVar != null ? this.f146738a.mo130023a(aVar) : null;
        ArrayList arrayList2 = new ArrayList();
        while (true) {
            String[] strArr = c20537bg2.f147097d;
            if (i3 >= strArr.length) {
                return new C20507ae(arrayList, c20018hMo130023a, arrayList2);
            }
            arrayList2.add(strArr[i3]);
            i3++;
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: b */
    public C20537bg mo130024b(@NonNull C20507ae c20507ae) {
        C20507ae c20507ae2 = c20507ae;
        C20537bg c20537bg = new C20537bg();
        c20537bg.f147095b = new C20537bg.b[c20507ae2.f147006a.size()];
        int i3 = 0;
        int i4 = 0;
        for (C20726ie c20726ie : c20507ae2.f147006a) {
            C20537bg.b[] bVarArr = c20537bg.f147095b;
            C20537bg.b bVar = new C20537bg.b();
            bVar.f147101b = c20726ie.f147605a;
            bVar.f147102c = c20726ie.f147606b;
            bVarArr[i4] = bVar;
            i4++;
        }
        C20018H c20018h = c20507ae2.f147007b;
        if (c20018h != null) {
            c20537bg.f147096c = this.f146738a.mo130024b(c20018h);
        }
        c20537bg.f147097d = new String[c20507ae2.f147008c.size()];
        Iterator<String> it = c20507ae2.f147008c.iterator();
        while (it.hasNext()) {
            c20537bg.f147097d[i3] = it.next();
            i3++;
        }
        return c20537bg;
    }
}
