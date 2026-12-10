package com.yandex.metrica.impl.p356ob;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.uiaccessor.InterfaceC21219b;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nl */
/* JADX INFO: loaded from: classes5.dex */
class C20868nl implements InterfaceC20571cm {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final InterfaceC21219b f148283a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20599dm.a f148284b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final InterfaceC20761jm f148285c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C20734im f148286d;

    C20868nl(@NonNull InterfaceC20365Um<Activity> interfaceC20365Um, @NonNull InterfaceC20761jm interfaceC20761jm) {
        this(new C20599dm.a(), interfaceC20365Um, interfaceC20761jm, new C20652fl(), new C20734im());
    }

    @VisibleForTesting
    C20868nl(@NonNull C20599dm.a aVar, @NonNull InterfaceC20365Um<Activity> interfaceC20365Um, @NonNull InterfaceC20761jm interfaceC20761jm, @NonNull C20652fl c20652fl, @NonNull C20734im c20734im) {
        this.f148284b = aVar;
        this.f148285c = interfaceC20761jm;
        this.f148283a = c20652fl.m132130a(interfaceC20365Um);
        this.f148286d = c20734im;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20515am
    /* JADX INFO: renamed from: a */
    public void mo130443a(long j3, @NonNull Activity activity, @NonNull C20015Gl c20015Gl, @NonNull List<C20414Wl> list, @NonNull C20065Il c20065Il, @NonNull C20570cl c20570cl) {
        C20115Kl c20115Kl;
        C20115Kl c20115Kl2;
        if (c20065Il.f145407b && (c20115Kl2 = c20065Il.f145411f) != null) {
            this.f148285c.mo130667b(this.f148286d.m131313a(activity, c20015Gl, c20115Kl2, c20570cl.m131893b(), j3));
        }
        if (!c20065Il.f145409d || (c20115Kl = c20065Il.f145413h) == null) {
            return;
        }
        this.f148285c.mo130664a(this.f148286d.m131313a(activity, c20015Gl, c20115Kl, c20570cl.m131895d(), j3));
    }

    /* JADX INFO: renamed from: a */
    public void m132688a(@NonNull Activity activity) {
        try {
            this.f148283a.unsubscribe(activity);
        } catch (Throwable unused) {
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20571cm
    /* JADX INFO: renamed from: a */
    public void mo130846a(@NonNull Activity activity, long j3) {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20571cm
    /* JADX INFO: renamed from: a */
    public void mo130847a(@NonNull Activity activity, boolean z2) {
        if (z2) {
            return;
        }
        try {
            this.f148283a.subscribe(activity);
        } catch (Throwable unused) {
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20515am
    /* JADX INFO: renamed from: a */
    public void mo130444a(@NonNull Throwable th, @NonNull C20543bm c20543bm) {
        this.f148284b.getClass();
        new C20599dm(c20543bm, C20211Oh.m130885a()).m131985a("ui_parsing", th);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20515am
    /* JADX INFO: renamed from: a */
    public boolean mo130445a(@NonNull C20065Il c20065Il) {
        return false;
    }
}
