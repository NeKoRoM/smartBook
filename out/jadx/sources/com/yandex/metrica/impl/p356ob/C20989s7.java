package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.s7 */
/* JADX INFO: loaded from: classes14.dex */
public class C20989s7 implements InterfaceC20614ea<C20638f7, C20084Jf> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20962r7 f148611a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C21016t7 f148612b;

    public C20989s7() {
        this(new C20962r7(new C19926D7()), new C21016t7());
    }

    @VisibleForTesting
    C20989s7(@NonNull C20962r7 c20962r7, @NonNull C21016t7 c21016t7) {
        this.f148611a = c20962r7;
        this.f148612b = c21016t7;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20084Jf mo130024b(@NonNull C20638f7 c20638f7) {
        C20084Jf c20084Jf = new C20084Jf();
        c20084Jf.f145510b = this.f148611a.mo130024b(c20638f7.f147381a);
        String str = c20638f7.f147382b;
        if (str != null) {
            c20084Jf.f145511c = str;
        }
        c20084Jf.f145512d = this.f148612b.m131697a(c20638f7.f147383c);
        return c20084Jf;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a */
    public C20638f7 mo130023a(@NonNull C20084Jf c20084Jf) {
        throw new UnsupportedOperationException();
    }
}
