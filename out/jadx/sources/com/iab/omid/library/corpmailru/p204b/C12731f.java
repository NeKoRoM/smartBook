package com.iab.omid.library.corpmailru.p204b;

import android.content.Context;
import android.os.Handler;
import com.iab.omid.library.corpmailru.adsession.C12724a;
import com.iab.omid.library.corpmailru.p203a.C12720b;
import com.iab.omid.library.corpmailru.p203a.C12722d;
import com.iab.omid.library.corpmailru.p203a.C12723e;
import com.iab.omid.library.corpmailru.p203a.InterfaceC12721c;
import com.iab.omid.library.corpmailru.walking.TreeWalker;
import java.util.Iterator;

/* JADX INFO: renamed from: com.iab.omid.library.corpmailru.b.f */
/* JADX INFO: loaded from: classes3.dex */
public class C12731f implements InterfaceC12721c, C12727b.a {

    /* JADX INFO: renamed from: a */
    private static C12731f f94827a;

    /* JADX INFO: renamed from: b */
    private float f94828b = 0.0f;

    /* JADX INFO: renamed from: c */
    private final C12723e f94829c;

    /* JADX INFO: renamed from: d */
    private final C12720b f94830d;

    /* JADX INFO: renamed from: e */
    private C12722d f94831e;

    /* JADX INFO: renamed from: f */
    private C12726a f94832f;

    public C12731f(C12723e c12723e, C12720b c12720b) {
        this.f94829c = c12723e;
        this.f94830d = c12720b;
    }

    /* JADX INFO: renamed from: a */
    public static C12731f m89750a() {
        if (f94827a == null) {
            f94827a = new C12731f(new C12723e(), new C12720b());
        }
        return f94827a;
    }

    /* JADX INFO: renamed from: e */
    private C12726a m89751e() {
        if (this.f94832f == null) {
            this.f94832f = C12726a.m89710a();
        }
        return this.f94832f;
    }

    @Override // com.iab.omid.library.corpmailru.p203a.InterfaceC12721c
    /* JADX INFO: renamed from: a */
    public void mo89680a(float f3) {
        this.f94828b = f3;
        Iterator<C12724a> it = m89751e().m89714c().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().m89812a(f3);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m89752a(Context context) {
        this.f94831e = this.f94829c.m89686a(new Handler(), context, this.f94830d.m89679a(), this);
    }

    @Override // com.iab.omid.library.corpmailru.p204b.C12727b.a
    /* JADX INFO: renamed from: a */
    public void mo89725a(boolean z2) {
        if (z2) {
            TreeWalker.getInstance().m89851a();
        } else {
            TreeWalker.getInstance().m89853c();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m89753b() {
        C12727b.m89717a().m89721a(this);
        C12727b.m89717a().m89722b();
        TreeWalker.getInstance().m89851a();
        this.f94831e.m89684a();
    }

    /* JADX INFO: renamed from: c */
    public void m89754c() {
        TreeWalker.getInstance().m89852b();
        C12727b.m89717a().m89723c();
        this.f94831e.m89685b();
    }

    /* JADX INFO: renamed from: d */
    public float m89755d() {
        return this.f94828b;
    }
}
