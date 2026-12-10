package com.iab.omid.library.unity3d.internal;

import android.content.Context;
import android.os.Handler;
import com.iab.omid.library.unity3d.adsession.C12858a;
import com.iab.omid.library.unity3d.devicevolume.C12862b;
import com.iab.omid.library.unity3d.devicevolume.C12864d;
import com.iab.omid.library.unity3d.devicevolume.C12865e;
import com.iab.omid.library.unity3d.devicevolume.InterfaceC12863c;
import com.iab.omid.library.unity3d.walking.TreeWalker;
import java.util.Iterator;

/* JADX INFO: renamed from: com.iab.omid.library.unity3d.internal.h */
/* JADX INFO: loaded from: classes.dex */
public class C12873h implements C12869d.a, InterfaceC12863c {

    /* JADX INFO: renamed from: f */
    private static C12873h f95214f;

    /* JADX INFO: renamed from: a */
    private float f95215a = 0.0f;

    /* JADX INFO: renamed from: b */
    private final C12865e f95216b;

    /* JADX INFO: renamed from: c */
    private final C12862b f95217c;

    /* JADX INFO: renamed from: d */
    private C12864d f95218d;

    /* JADX INFO: renamed from: e */
    private C12868c f95219e;

    public C12873h(C12865e c12865e, C12862b c12862b) {
        this.f95216b = c12865e;
        this.f95217c = c12862b;
    }

    /* JADX INFO: renamed from: a */
    private C12868c m90464a() {
        if (this.f95219e == null) {
            this.f95219e = C12868c.m90425c();
        }
        return this.f95219e;
    }

    /* JADX INFO: renamed from: c */
    public static C12873h m90465c() {
        if (f95214f == null) {
            f95214f = new C12873h(new C12865e(), new C12862b());
        }
        return f95214f;
    }

    @Override // com.iab.omid.library.unity3d.devicevolume.InterfaceC12863c
    /* JADX INFO: renamed from: a */
    public void mo90409a(float f3) {
        this.f95215a = f3;
        Iterator<C12858a> it = m90464a().m90426a().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().m90479a(f3);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m90466a(Context context) {
        this.f95218d = this.f95216b.m90415a(new Handler(), context, this.f95217c.m90408a(), this);
    }

    @Override // com.iab.omid.library.unity3d.internal.C12869d.a
    /* JADX INFO: renamed from: a */
    public void mo90419a(boolean z2) {
        if (z2) {
            TreeWalker.getInstance().m90573h();
        } else {
            TreeWalker.getInstance().m90572g();
        }
    }

    /* JADX INFO: renamed from: b */
    public float m90467b() {
        return this.f95215a;
    }

    /* JADX INFO: renamed from: d */
    public void m90468d() {
        C12867b.m90422g().m90435a(this);
        C12867b.m90422g().m90438e();
        TreeWalker.getInstance().m90573h();
        this.f95218d.m90413c();
    }

    /* JADX INFO: renamed from: e */
    public void m90469e() {
        TreeWalker.getInstance().m90574j();
        C12867b.m90422g().m90439f();
        this.f95218d.m90414d();
    }
}
