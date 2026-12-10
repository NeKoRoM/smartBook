package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.json.mediationsdk.metadata.C13781a;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sb */
/* JADX INFO: loaded from: classes8.dex */
public class C20993sb implements InterfaceC20614ea<C20005Gb, C21020tb<C20283Rf.m, InterfaceC19992Fn>> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C21047ub f148623a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20366Un f148624b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20366Un f148625c;

    public C20993sb() {
        this(new C21047ub(), new C20366Un(100), new C20366Un(C13781a.f101803n));
    }

    @VisibleForTesting
    C20993sb(@NonNull C21047ub c21047ub, @NonNull C20366Un c20366Un, @NonNull C20366Un c20366Un2) {
        this.f148623a = c21047ub;
        this.f148624b = c20366Un;
        this.f148625c = c20366Un2;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C21020tb<C20283Rf.m, InterfaceC19992Fn> mo130024b(@NonNull C20005Gb c20005Gb) {
        C21020tb<C20283Rf.n, InterfaceC19992Fn> c21020tbMo130024b;
        C20283Rf.m mVar = new C20283Rf.m();
        C20267Qn<String, InterfaceC19992Fn> c20267QnMo131264a = this.f148624b.mo131264a(c20005Gb.f145260a);
        mVar.f146129b = C20196O2.m130864c(c20267QnMo131264a.f146042a);
        C20267Qn<String, InterfaceC19992Fn> c20267QnMo131264a2 = this.f148625c.mo131264a(c20005Gb.f145261b);
        mVar.f146130c = C20196O2.m130864c(c20267QnMo131264a2.f146042a);
        C20030Hb c20030Hb = c20005Gb.f145262c;
        if (c20030Hb != null) {
            c21020tbMo130024b = this.f148623a.mo130024b(c20030Hb);
            mVar.f146131d = c21020tbMo130024b.f148774a;
        } else {
            c21020tbMo130024b = null;
        }
        return new C21020tb<>(mVar, C19967En.m130225a(c20267QnMo131264a, c20267QnMo131264a2, c21020tbMo130024b));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a */
    public C20005Gb mo130023a(@NonNull C21020tb<C20283Rf.m, InterfaceC19992Fn> c21020tb) {
        throw new UnsupportedOperationException();
    }
}
