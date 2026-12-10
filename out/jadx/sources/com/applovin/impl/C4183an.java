package com.applovin.impl;

import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.applovin.impl.an */
/* JADX INFO: loaded from: classes5.dex */
public class C4183an extends AbstractRunnableC5321yl {

    /* JADX INFO: renamed from: h */
    private final WeakReference f53148h;

    /* JADX INFO: renamed from: i */
    private final Object f53149i;

    protected C4183an(C4364fi c4364fi, Object obj, String str, C5018j c5018j) {
        super(str, c5018j);
        this.f53148h = new WeakReference(c4364fi);
        this.f53149i = obj;
    }

    /* JADX INFO: renamed from: a */
    public static void m46234a(long j3, C4364fi c4364fi, Object obj, String str, C5018j c5018j) {
        if (j3 <= 0) {
            return;
        }
        c5018j.m52066i0().m52700a(new C4183an(c4364fi, obj, str, c5018j), C5137tm.b.TIMEOUT, j3);
    }

    @Override // java.lang.Runnable
    public void run() {
        C4364fi c4364fi = (C4364fi) this.f53148h.get();
        if (c4364fi == null || c4364fi.m48042c()) {
            return;
        }
        this.f60696a.m52003I();
        if (C5030n.m52216a()) {
            this.f60696a.m52003I().m52231d(this.f60697b, "Attempting to timeout pending task " + c4364fi.m48041b() + " with " + this.f53149i);
        }
        c4364fi.m48035a(this.f53149i);
    }
}
