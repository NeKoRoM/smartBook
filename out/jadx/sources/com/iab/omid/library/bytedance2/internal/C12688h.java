package com.iab.omid.library.bytedance2.internal;

import android.content.Context;
import android.os.Handler;
import com.iab.omid.library.bytedance2.adsession.C12673a;
import com.iab.omid.library.bytedance2.devicevolume.C12677b;
import com.iab.omid.library.bytedance2.devicevolume.C12679d;
import com.iab.omid.library.bytedance2.devicevolume.C12680e;
import com.iab.omid.library.bytedance2.devicevolume.InterfaceC12678c;
import com.iab.omid.library.bytedance2.walking.TreeWalker;
import java.util.Iterator;

/* JADX INFO: renamed from: com.iab.omid.library.bytedance2.internal.h */
/* JADX INFO: loaded from: classes13.dex */
public class C12688h implements InterfaceC12678c, C12684d.a {

    /* JADX INFO: renamed from: f */
    private static C12688h f94715f;

    /* JADX INFO: renamed from: a */
    private float f94716a = 0.0f;

    /* JADX INFO: renamed from: b */
    private final C12680e f94717b;

    /* JADX INFO: renamed from: c */
    private final C12677b f94718c;

    /* JADX INFO: renamed from: d */
    private C12679d f94719d;

    /* JADX INFO: renamed from: e */
    private C12683c f94720e;

    public C12688h(C12680e c12680e, C12677b c12677b) {
        this.f94717b = c12680e;
        this.f94718c = c12677b;
    }

    /* JADX INFO: renamed from: a */
    private C12683c m89533a() {
        if (this.f94720e == null) {
            this.f94720e = C12683c.m89493c();
        }
        return this.f94720e;
    }

    /* JADX INFO: renamed from: c */
    public static C12688h m89534c() {
        if (f94715f == null) {
            f94715f = new C12688h(new C12680e(), new C12677b());
        }
        return f94715f;
    }

    @Override // com.iab.omid.library.bytedance2.devicevolume.InterfaceC12678c
    /* JADX INFO: renamed from: a */
    public void mo89477a(float f3) {
        this.f94716a = f3;
        Iterator<C12673a> it = m89533a().m89494a().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().m89548a(f3);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m89535a(Context context) {
        this.f94719d = this.f94717b.m89483a(new Handler(), context, this.f94718c.m89476a(), this);
    }

    @Override // com.iab.omid.library.bytedance2.internal.C12684d.a
    /* JADX INFO: renamed from: a */
    public void mo89487a(boolean z2) {
        if (z2) {
            TreeWalker.getInstance().m89642h();
        } else {
            TreeWalker.getInstance().m89641g();
        }
    }

    /* JADX INFO: renamed from: b */
    public float m89536b() {
        return this.f94716a;
    }

    /* JADX INFO: renamed from: d */
    public void m89537d() {
        C12682b.m89490g().m89503a(this);
        C12682b.m89490g().m89506e();
        TreeWalker.getInstance().m89642h();
        this.f94719d.m89481c();
    }

    /* JADX INFO: renamed from: e */
    public void m89538e() {
        TreeWalker.getInstance().m89643j();
        C12682b.m89490g().m89507f();
        this.f94719d.m89482d();
    }
}
