package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.billing_interface.C19802a;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.s3 */
/* JADX INFO: loaded from: classes11.dex */
public class C20985s3 implements InterfaceC20614ea<C20958r3, C20565cg> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C21039u3 f148606a;

    public C20985s3() {
        this(new C21039u3());
    }

    @VisibleForTesting
    C20985s3(@NonNull C21039u3 c21039u3) {
        this.f148606a = c21039u3;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a */
    public C20958r3 mo130023a(@NonNull C20565cg c20565cg) {
        C20565cg c20565cg2 = c20565cg;
        ArrayList arrayList = new ArrayList(c20565cg2.f147139b.length);
        for (C20565cg.a aVar : c20565cg2.f147139b) {
            arrayList.add(this.f148606a.mo130023a(aVar));
        }
        return new C20958r3(arrayList, c20565cg2.f147140c);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: b */
    public C20565cg mo130024b(@NonNull C20958r3 c20958r3) {
        C20958r3 c20958r4 = c20958r3;
        C20565cg c20565cg = new C20565cg();
        c20565cg.f147139b = new C20565cg.a[c20958r4.f148532a.size()];
        Iterator<C19802a> it = c20958r4.f148532a.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            c20565cg.f147139b[i3] = this.f148606a.mo130024b(it.next());
            i3++;
        }
        c20565cg.f147140c = c20958r4.f148533b;
        return c20565cg;
    }
}
