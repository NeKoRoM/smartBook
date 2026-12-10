package com.p346my.target;

import android.util.LruCache;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.my.target.v6 */
/* JADX INFO: loaded from: classes11.dex */
public class C18074v6 extends AbstractC17985q {

    /* JADX INFO: renamed from: c */
    public static final LruCache f129323c = new LruCache(10);

    /* JADX INFO: renamed from: b */
    public final ArrayList f129324b = new ArrayList();

    /* JADX INFO: renamed from: d */
    public static LruCache m118066d() {
        return f129323c;
    }

    /* JADX INFO: renamed from: f */
    public static C18074v6 m118067f() {
        return new C18074v6();
    }

    @Override // com.p346my.target.AbstractC17985q
    /* JADX INFO: renamed from: a */
    public int mo116565a() {
        return this.f129324b.size();
    }

    /* JADX INFO: renamed from: a */
    public void m118068a(C17843i6 c17843i6) {
        this.f129324b.add(c17843i6);
        f129323c.put(c17843i6.getId(), c17843i6.getId());
    }

    /* JADX INFO: renamed from: c */
    public List m118069c() {
        return new ArrayList(this.f129324b);
    }

    /* JADX INFO: renamed from: e */
    public C17843i6 m118070e() {
        if (this.f129324b.size() > 0) {
            return (C17843i6) this.f129324b.get(0);
        }
        return null;
    }
}
