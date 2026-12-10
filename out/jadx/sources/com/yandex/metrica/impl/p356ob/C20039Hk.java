package com.yandex.metrica.impl.p356ob;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Hk */
/* JADX INFO: loaded from: classes3.dex */
class C20039Hk implements InterfaceC20515am {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20139Lk f145331a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C19978F9 f145332b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final InterfaceC20841ml f145333c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final a f145334d;

    /* JADX INFO: renamed from: e */
    private final boolean f145335e;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Hk$a */
    /* JADX INFO: loaded from: classes14.dex */
    static class a {
        a() {
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Hk$b */
    /* JADX INFO: loaded from: classes14.dex */
    static class b {
        b() {
        }
    }

    @VisibleForTesting
    C20039Hk(@NonNull C20139Lk c20139Lk, @NonNull C19978F9 c19978f9, boolean z2, @NonNull InterfaceC20841ml interfaceC20841ml, @NonNull a aVar) {
        this.f145331a = c20139Lk;
        this.f145332b = c19978f9;
        this.f145335e = z2;
        this.f145333c = interfaceC20841ml;
        this.f145334d = aVar;
    }

    /* JADX INFO: renamed from: b */
    private boolean m130442b(@NonNull C20065Il c20065Il) {
        if (!c20065Il.f145408c || c20065Il.f145412g == null) {
            return false;
        }
        return this.f145335e || this.f145332b.m130250a(false);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20515am
    /* JADX INFO: renamed from: a */
    public void mo130443a(long j3, @NonNull Activity activity, @NonNull C20015Gl c20015Gl, @NonNull List<C20414Wl> list, @NonNull C20065Il c20065Il, @NonNull C20570cl c20570cl) {
        if (m130442b(c20065Il)) {
            a aVar = this.f145334d;
            C20115Kl c20115Kl = c20065Il.f145412g;
            aVar.getClass();
            this.f145331a.m130722a((c20115Kl.f145557h ? new C20679gl() : new C20598dl(list)).m131313a(activity, c20015Gl, c20065Il.f145412g, c20570cl.m131892a(), j3));
            this.f145333c.onResult(this.f145331a.m130721a());
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20515am
    /* JADX INFO: renamed from: a */
    public void mo130444a(@NonNull Throwable th, @NonNull C20543bm c20543bm) {
        this.f145333c.onError("exception: " + th.getMessage());
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20515am
    /* JADX INFO: renamed from: a */
    public boolean mo130445a(@NonNull C20065Il c20065Il) {
        return m130442b(c20065Il) && !c20065Il.f145412g.f145557h;
    }
}
