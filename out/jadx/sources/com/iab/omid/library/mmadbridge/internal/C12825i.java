package com.iab.omid.library.mmadbridge.internal;

import android.content.Context;
import android.os.Handler;
import com.iab.omid.library.mmadbridge.adsession.C12809a;
import com.iab.omid.library.mmadbridge.devicevolume.C12813b;
import com.iab.omid.library.mmadbridge.devicevolume.C12815d;
import com.iab.omid.library.mmadbridge.devicevolume.C12816e;
import com.iab.omid.library.mmadbridge.devicevolume.InterfaceC12814c;
import com.iab.omid.library.mmadbridge.walking.TreeWalker;
import java.util.Iterator;

/* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.internal.i */
/* JADX INFO: loaded from: classes6.dex */
public class C12825i implements C12820d.a, InterfaceC12814c {

    /* JADX INFO: renamed from: f */
    private static C12825i f95080f;

    /* JADX INFO: renamed from: a */
    private float f95081a = 0.0f;

    /* JADX INFO: renamed from: b */
    private final C12816e f95082b;

    /* JADX INFO: renamed from: c */
    private final C12813b f95083c;

    /* JADX INFO: renamed from: d */
    private C12815d f95084d;

    /* JADX INFO: renamed from: e */
    private C12819c f95085e;

    public C12825i(C12816e c12816e, C12813b c12813b) {
        this.f95082b = c12816e;
        this.f95083c = c12813b;
    }

    /* JADX INFO: renamed from: a */
    private C12819c m90216a() {
        if (this.f95085e == null) {
            this.f95085e = C12819c.m90169c();
        }
        return this.f95085e;
    }

    /* JADX INFO: renamed from: c */
    public static C12825i m90217c() {
        if (f95080f == null) {
            f95080f = new C12825i(new C12816e(), new C12813b());
        }
        return f95080f;
    }

    @Override // com.iab.omid.library.mmadbridge.devicevolume.InterfaceC12814c
    /* JADX INFO: renamed from: a */
    public void mo90153a(float f3) {
        this.f95081a = f3;
        Iterator<C12809a> it = m90216a().m90170a().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().m90237a(f3);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m90218a(Context context) {
        this.f95084d = this.f95082b.m90159a(new Handler(), context, this.f95083c.m90152a(), this);
    }

    @Override // com.iab.omid.library.mmadbridge.internal.C12820d.a
    /* JADX INFO: renamed from: a */
    public void mo90163a(boolean z2) {
        if (z2) {
            TreeWalker.getInstance().m90338h();
        } else {
            TreeWalker.getInstance().m90337g();
        }
    }

    /* JADX INFO: renamed from: b */
    public float m90219b() {
        return this.f95081a;
    }

    /* JADX INFO: renamed from: d */
    public void m90220d() {
        C12818b.m90166g().m90179a(this);
        C12818b.m90166g().m90182e();
        TreeWalker.getInstance().m90338h();
        this.f95084d.m90157c();
    }

    /* JADX INFO: renamed from: e */
    public void m90221e() {
        TreeWalker.getInstance().m90339j();
        C12818b.m90166g().m90183f();
        this.f95084d.m90158d();
    }
}
