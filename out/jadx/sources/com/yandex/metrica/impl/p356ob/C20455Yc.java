package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Yc */
/* JADX INFO: loaded from: classes.dex */
public class C20455Yc implements C20143M.c, C19943E.b {

    /* JADX INFO: renamed from: a */
    @NonNull
    private List<C20405Wc> f146828a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20143M f146829b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20590dd f146830c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C19943E f146831d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private volatile C20355Uc f146832e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final Set<InterfaceC20380Vc> f146833f;

    /* JADX INFO: renamed from: g */
    private final Object f146834g;

    public C20455Yc(@NonNull Context context) {
        this(C20219P0.m130902i().m130908d(), C20590dd.m131930a(context), new C20262Qi.b(context), C20219P0.m130902i().m130907c());
    }

    @VisibleForTesting
    C20455Yc(@NonNull C20143M c20143m, @NonNull C20590dd c20590dd, @NonNull C20262Qi.b bVar, @NonNull C19943E c19943e) {
        this.f146833f = new HashSet();
        this.f146834g = new Object();
        this.f146829b = c20143m;
        this.f146830c = c20590dd;
        this.f146831d = c19943e;
        this.f146828a = bVar.m131124a().m131072x();
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private C20355Uc m131654a() {
        C19943E.a aVarM130198c = this.f146831d.m130198c();
        C20143M.b.a aVarM130741b = this.f146829b.m130741b();
        for (C20405Wc c20405Wc : this.f146828a) {
            if (c20405Wc.f146642b.f147603a.contains(aVarM130741b) && c20405Wc.f146642b.f147604b.contains(aVarM130198c)) {
                return c20405Wc.f146641a;
            }
        }
        return null;
    }

    @AnyThread
    /* JADX INFO: renamed from: d */
    private void m131655d() {
        C20355Uc c20355UcM131654a = m131654a();
        if (C20345U2.m131419a(this.f146832e, c20355UcM131654a)) {
            return;
        }
        this.f146830c.m131936a(c20355UcM131654a);
        this.f146832e = c20355UcM131654a;
        C20355Uc c20355Uc = this.f146832e;
        Iterator<InterfaceC20380Vc> it = this.f146833f.iterator();
        while (it.hasNext()) {
            it.next().mo131480a(c20355Uc);
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.C19943E.b
    /* JADX INFO: renamed from: a */
    public synchronized void mo130200a(@NonNull C19943E.a aVar) {
        m131655d();
    }

    @Override // com.yandex.metrica.impl.p356ob.C20143M.c
    /* JADX INFO: renamed from: a */
    public synchronized void mo130744a(@NonNull C20143M.b.a aVar) {
        m131655d();
    }

    @AnyThread
    /* JADX INFO: renamed from: a */
    public synchronized void m131656a(@NonNull C20262Qi c20262Qi) {
        this.f146828a = c20262Qi.m131072x();
        this.f146832e = m131654a();
        this.f146830c.m131935a(c20262Qi, this.f146832e);
        C20355Uc c20355Uc = this.f146832e;
        Iterator<InterfaceC20380Vc> it = this.f146833f.iterator();
        while (it.hasNext()) {
            it.next().mo131480a(c20355Uc);
        }
    }

    @AnyThread
    /* JADX INFO: renamed from: a */
    public synchronized void m131657a(@NonNull InterfaceC20380Vc interfaceC20380Vc) {
        this.f146833f.add(interfaceC20380Vc);
    }

    /* JADX INFO: renamed from: b */
    public void m131658b() {
        synchronized (this.f146834g) {
            this.f146829b.m130740a(this);
            this.f146831d.m130193a(this);
        }
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m131659c() {
        m131655d();
    }
}
