package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Wg */
/* JADX INFO: loaded from: classes9.dex */
public class C20409Wg implements C20359Ug.a {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Set<InterfaceC19960Eg> f146656a;

    /* JADX INFO: renamed from: b */
    private boolean f146657b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private C19985Fg f146658c;

    public C20409Wg() {
        this(C20219P0.m130902i().m130918o());
    }

    @VisibleForTesting
    C20409Wg(@NonNull C20359Ug c20359Ug) {
        this.f146656a = new HashSet();
        c20359Ug.m131453a(new C20510ah(this));
        c20359Ug.m131454b();
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m131566a(@NonNull InterfaceC19960Eg interfaceC19960Eg) {
        this.f146656a.add(interfaceC19960Eg);
        if (this.f146657b) {
            interfaceC19960Eg.mo130177a(this.f146658c);
            this.f146656a.remove(interfaceC19960Eg);
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.C20359Ug.a
    /* JADX INFO: renamed from: a */
    public synchronized void mo131455a(@Nullable C19985Fg c19985Fg) {
        try {
            this.f146658c = c19985Fg;
            this.f146657b = true;
            Iterator<InterfaceC19960Eg> it = this.f146656a.iterator();
            while (it.hasNext()) {
                it.next().mo130177a(this.f146658c);
            }
            this.f146656a.clear();
        } catch (Throwable th) {
            throw th;
        }
    }
}
