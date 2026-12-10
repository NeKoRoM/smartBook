package com.iab.omid.library.ironsrc.internal;

import android.content.Context;
import android.os.Handler;
import com.iab.omid.library.ironsrc.adsession.C12761a;
import com.iab.omid.library.ironsrc.devicevolume.C12765b;
import com.iab.omid.library.ironsrc.devicevolume.C12767d;
import com.iab.omid.library.ironsrc.devicevolume.C12768e;
import com.iab.omid.library.ironsrc.devicevolume.InterfaceC12766c;
import com.iab.omid.library.ironsrc.walking.TreeWalker;
import java.util.Iterator;

/* JADX INFO: renamed from: com.iab.omid.library.ironsrc.internal.h */
/* JADX INFO: loaded from: classes3.dex */
public class C12776h implements C12772d.a, InterfaceC12766c {

    /* JADX INFO: renamed from: f */
    private static C12776h f94953f;

    /* JADX INFO: renamed from: a */
    private float f94954a = 0.0f;

    /* JADX INFO: renamed from: b */
    private final C12768e f94955b;

    /* JADX INFO: renamed from: c */
    private final C12765b f94956c;

    /* JADX INFO: renamed from: d */
    private C12767d f94957d;

    /* JADX INFO: renamed from: e */
    private C12771c f94958e;

    public C12776h(C12768e c12768e, C12765b c12765b) {
        this.f94955b = c12768e;
        this.f94956c = c12765b;
    }

    /* JADX INFO: renamed from: a */
    private C12771c m89977a() {
        if (this.f94958e == null) {
            this.f94958e = C12771c.m89937c();
        }
        return this.f94958e;
    }

    /* JADX INFO: renamed from: c */
    public static C12776h m89978c() {
        if (f94953f == null) {
            f94953f = new C12776h(new C12768e(), new C12765b());
        }
        return f94953f;
    }

    @Override // com.iab.omid.library.ironsrc.devicevolume.InterfaceC12766c
    /* JADX INFO: renamed from: a */
    public void mo89921a(float f3) {
        this.f94954a = f3;
        Iterator<C12761a> it = m89977a().m89938a().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().m89992a(f3);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m89979a(Context context) {
        this.f94957d = this.f94955b.m89927a(new Handler(), context, this.f94956c.m89920a(), this);
    }

    @Override // com.iab.omid.library.ironsrc.internal.C12772d.a
    /* JADX INFO: renamed from: a */
    public void mo89931a(boolean z2) {
        if (z2) {
            TreeWalker.getInstance().m90086h();
        } else {
            TreeWalker.getInstance().m90085g();
        }
    }

    /* JADX INFO: renamed from: b */
    public float m89980b() {
        return this.f94954a;
    }

    /* JADX INFO: renamed from: d */
    public void m89981d() {
        C12770b.m89934g().m89947a(this);
        C12770b.m89934g().m89950e();
        TreeWalker.getInstance().m90086h();
        this.f94957d.m89925c();
    }

    /* JADX INFO: renamed from: e */
    public void m89982e() {
        TreeWalker.getInstance().m90087j();
        C12770b.m89934g().m89951f();
        this.f94957d.m89926d();
    }
}
