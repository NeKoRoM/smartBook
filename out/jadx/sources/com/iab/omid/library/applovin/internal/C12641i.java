package com.iab.omid.library.applovin.internal;

import android.content.Context;
import android.os.Handler;
import com.iab.omid.library.applovin.adsession.C12625a;
import com.iab.omid.library.applovin.devicevolume.C12629b;
import com.iab.omid.library.applovin.devicevolume.C12631d;
import com.iab.omid.library.applovin.devicevolume.C12632e;
import com.iab.omid.library.applovin.devicevolume.InterfaceC12630c;
import com.iab.omid.library.applovin.walking.TreeWalker;
import java.util.Iterator;

/* JADX INFO: renamed from: com.iab.omid.library.applovin.internal.i */
/* JADX INFO: loaded from: classes4.dex */
public class C12641i implements C12636d.a, InterfaceC12630c {

    /* JADX INFO: renamed from: f */
    private static C12641i f94587f;

    /* JADX INFO: renamed from: a */
    private float f94588a = 0.0f;

    /* JADX INFO: renamed from: b */
    private final C12632e f94589b;

    /* JADX INFO: renamed from: c */
    private final C12629b f94590c;

    /* JADX INFO: renamed from: d */
    private C12631d f94591d;

    /* JADX INFO: renamed from: e */
    private C12635c f94592e;

    public C12641i(C12632e c12632e, C12629b c12629b) {
        this.f94589b = c12632e;
        this.f94590c = c12629b;
    }

    /* JADX INFO: renamed from: a */
    private C12635c m89295a() {
        if (this.f94592e == null) {
            this.f94592e = C12635c.m89249c();
        }
        return this.f94592e;
    }

    /* JADX INFO: renamed from: c */
    public static C12641i m89296c() {
        if (f94587f == null) {
            f94587f = new C12641i(new C12632e(), new C12629b());
        }
        return f94587f;
    }

    @Override // com.iab.omid.library.applovin.devicevolume.InterfaceC12630c
    /* JADX INFO: renamed from: a */
    public void mo89233a(float f3) {
        this.f94588a = f3;
        Iterator<C12625a> it = m89295a().m89250a().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().m89310a(f3);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m89297a(Context context) {
        this.f94591d = this.f94589b.m89239a(new Handler(), context, this.f94590c.m89232a(), this);
    }

    @Override // com.iab.omid.library.applovin.internal.C12636d.a
    /* JADX INFO: renamed from: a */
    public void mo89243a(boolean z2) {
        if (z2) {
            TreeWalker.getInstance().m89407h();
        } else {
            TreeWalker.getInstance().m89406g();
        }
    }

    /* JADX INFO: renamed from: b */
    public float m89298b() {
        return this.f94588a;
    }

    /* JADX INFO: renamed from: d */
    public void m89299d() {
        C12634b.m89246g().m89259a(this);
        C12634b.m89246g().m89262e();
        TreeWalker.getInstance().m89407h();
        this.f94591d.m89237c();
    }

    /* JADX INFO: renamed from: e */
    public void m89300e() {
        TreeWalker.getInstance().m89408j();
        C12634b.m89246g().m89263f();
        this.f94591d.m89238d();
    }
}
