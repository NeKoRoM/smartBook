package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ib */
/* JADX INFO: loaded from: classes4.dex */
public class C20723ib implements InterfaceC20614ea<C19855Ab, C21020tb<C20283Rf.c, InterfaceC19992Fn>> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20912pb f147592a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20777kb f147593b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20885ob f147594c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C20993sb f147595d;

    public C20723ib() {
        this(new C20912pb(), new C20777kb(), new C20885ob(), new C20993sb());
    }

    @VisibleForTesting
    C20723ib(@NonNull C20912pb c20912pb, @NonNull C20777kb c20777kb, @NonNull C20885ob c20885ob, @NonNull C20993sb c20993sb) {
        this.f147592a = c20912pb;
        this.f147593b = c20777kb;
        this.f147594c = c20885ob;
        this.f147595d = c20993sb;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C21020tb<C20283Rf.c, InterfaceC19992Fn> mo130024b(@NonNull C19855Ab c19855Ab) {
        C21020tb<C20283Rf.m, InterfaceC19992Fn> c21020tbMo130024b;
        C20283Rf.c cVar = new C20283Rf.c();
        C21020tb<C20283Rf.k, InterfaceC19992Fn> c21020tbMo130024b2 = this.f147592a.mo130024b(c19855Ab.f144799a);
        cVar.f146097b = c21020tbMo130024b2.f148774a;
        cVar.f146099d = this.f147593b.mo130024b(c19855Ab.f144800b);
        C21020tb<C20283Rf.j, InterfaceC19992Fn> c21020tbMo130024b3 = this.f147594c.mo130024b(c19855Ab.f144801c);
        cVar.f146100e = c21020tbMo130024b3.f148774a;
        C20005Gb c20005Gb = c19855Ab.f144802d;
        if (c20005Gb != null) {
            c21020tbMo130024b = this.f147595d.mo130024b(c20005Gb);
            cVar.f146098c = c21020tbMo130024b.f148774a;
        } else {
            c21020tbMo130024b = null;
        }
        return new C21020tb<>(cVar, C19967En.m130225a(c21020tbMo130024b2, c21020tbMo130024b3, c21020tbMo130024b));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a */
    public C19855Ab mo130023a(@NonNull C21020tb<C20283Rf.c, InterfaceC19992Fn> c21020tb) {
        throw new UnsupportedOperationException();
    }
}
