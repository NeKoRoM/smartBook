package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gb */
/* JADX INFO: loaded from: classes4.dex */
public class C20669gb implements InterfaceC20614ea<C21155yb, C21020tb<C20283Rf.a, InterfaceC19992Fn>> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20777kb f147461a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20366Un f147462b;

    public C20669gb() {
        this(new C20777kb(), new C20366Un(20));
    }

    @VisibleForTesting
    C20669gb(@NonNull C20777kb c20777kb, @NonNull C20366Un c20366Un) {
        this.f147461a = c20777kb;
        this.f147462b = c20366Un;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C21020tb<C20283Rf.a, InterfaceC19992Fn> mo130024b(@NonNull C21155yb c21155yb) {
        C20283Rf.a aVar = new C20283Rf.a();
        aVar.f146095c = this.f147461a.mo130024b(c21155yb.f149259a);
        C20267Qn<String, InterfaceC19992Fn> c20267QnMo131264a = this.f147462b.mo131264a(c21155yb.f149260b);
        aVar.f146094b = C20196O2.m130864c(c20267QnMo131264a.f146042a);
        return new C21020tb<>(aVar, C19967En.m130225a(c20267QnMo131264a));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a */
    public C21155yb mo130023a(@NonNull C21020tb<C20283Rf.a, InterfaceC19992Fn> c21020tb) {
        throw new UnsupportedOperationException();
    }
}
