package com.yandex.mobile.ads.impl;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.CallSuper;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public abstract class kj1<T> implements Comparable<kj1<T>> {

    /* JADX INFO: renamed from: b */
    private final ta2.C22491a f154676b;

    /* JADX INFO: renamed from: c */
    private final int f154677c;

    /* JADX INFO: renamed from: d */
    private final String f154678d;

    /* JADX INFO: renamed from: e */
    private final int f154679e;

    /* JADX INFO: renamed from: f */
    private final Object f154680f;

    /* JADX INFO: renamed from: g */
    @Nullable
    @GuardedBy
    private kk1.InterfaceC21938a f154681g;

    /* JADX INFO: renamed from: h */
    private Integer f154682h;

    /* JADX INFO: renamed from: i */
    private wj1 f154683i;

    /* JADX INFO: renamed from: j */
    private boolean f154684j;

    /* JADX INFO: renamed from: k */
    @GuardedBy
    private boolean f154685k;

    /* JADX INFO: renamed from: l */
    @GuardedBy
    private boolean f154686l;

    /* JADX INFO: renamed from: m */
    private boolean f154687m;

    /* JADX INFO: renamed from: n */
    private boolean f154688n;

    /* JADX INFO: renamed from: o */
    private al1 f154689o;

    /* JADX INFO: renamed from: p */
    @Nullable
    private InterfaceC22194ok.a f154690p;

    /* JADX INFO: renamed from: q */
    private Object f154691q;

    /* JADX INFO: renamed from: r */
    @GuardedBy
    private InterfaceC21936b f154692r;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.kj1$a */
    final class RunnableC21935a implements Runnable {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f154693b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ long f154694c;

        RunnableC21935a(String str, long j3) {
            this.f154693b = str;
            this.f154694c = j3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            kj1.this.f154676b.m141034a(this.f154693b, this.f154694c);
            kj1 kj1Var = kj1.this;
            kj1Var.f154676b.m141033a(kj1Var.toString());
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.kj1$b */
    interface InterfaceC21936b {
    }

    public kj1(int i3, String str, @Nullable kk1.InterfaceC21938a interfaceC21938a) {
        this.f154676b = ta2.C22491a.f158707c ? new ta2.C22491a() : null;
        this.f154680f = new Object();
        this.f154684j = true;
        this.f154685k = false;
        this.f154686l = false;
        this.f154687m = false;
        this.f154688n = false;
        this.f154690p = null;
        this.f154677c = i3;
        this.f154678d = str;
        this.f154681g = interfaceC21938a;
        m138242a(new C22468sx());
        this.f154679e = m138236b(str);
    }

    /* JADX INFO: renamed from: b */
    private static int m138236b(String str) {
        Uri uri;
        String host;
        if (TextUtils.isEmpty(str) || (uri = Uri.parse(str)) == null || (host = uri.getHost()) == null) {
            return 0;
        }
        return host.hashCode();
    }

    /* JADX INFO: renamed from: a */
    protected abstract kk1<T> mo134636a(d71 d71Var);

    @CallSuper
    /* JADX INFO: renamed from: a */
    public void mo134637a() {
        synchronized (this.f154680f) {
            this.f154685k = true;
            this.f154681g = null;
        }
    }

    /* JADX INFO: renamed from: a */
    final void m138237a(int i3) {
        wj1 wj1Var = this.f154683i;
        if (wj1Var != null) {
            wj1Var.m142444a(this, i3);
        }
    }

    /* JADX INFO: renamed from: a */
    final void m138238a(InterfaceC21936b interfaceC21936b) {
        synchronized (this.f154680f) {
            this.f154692r = interfaceC21936b;
        }
    }

    /* JADX INFO: renamed from: a */
    final void m138239a(kk1<?> kk1Var) {
        InterfaceC21936b interfaceC21936b;
        synchronized (this.f154680f) {
            interfaceC21936b = this.f154692r;
        }
        if (interfaceC21936b != null) {
            ((fb2) interfaceC21936b).m136130a(this, kk1Var);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m138240a(InterfaceC22194ok.a aVar) {
        this.f154690p = aVar;
    }

    /* JADX INFO: renamed from: a */
    public final void m138241a(sa2 sa2Var) {
        kk1.InterfaceC21938a interfaceC21938a;
        synchronized (this.f154680f) {
            interfaceC21938a = this.f154681g;
        }
        if (interfaceC21938a != null) {
            interfaceC21938a.mo133953a(sa2Var);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m138242a(C22468sx c22468sx) {
        this.f154689o = c22468sx;
    }

    /* JADX INFO: renamed from: a */
    public final void m138243a(wj1 wj1Var) {
        this.f154683i = wj1Var;
    }

    /* JADX INFO: renamed from: a */
    protected abstract void mo134638a(T t2);

    /* JADX INFO: renamed from: a */
    public final void m138244a(String str) {
        if (ta2.C22491a.f158707c) {
            this.f154676b.m141034a(str, Thread.currentThread().getId());
        }
    }

    /* JADX INFO: renamed from: b */
    protected sa2 mo134657b(sa2 sa2Var) {
        return sa2Var;
    }

    /* JADX INFO: renamed from: b */
    public final void m138245b(int i3) {
        this.f154682h = Integer.valueOf(i3);
    }

    /* JADX INFO: renamed from: b */
    public final void m138246b(Object obj) {
        this.f154691q = obj;
    }

    /* JADX INFO: renamed from: b */
    public byte[] mo138247b() throws C21478dg {
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final InterfaceC22194ok.a m138248c() {
        return this.f154690p;
    }

    /* JADX INFO: renamed from: c */
    final void m138249c(String str) {
        wj1 wj1Var = this.f154683i;
        if (wj1Var != null) {
            wj1Var.m142446b(this);
        }
        if (ta2.C22491a.f158707c) {
            long id = Thread.currentThread().getId();
            if (Looper.myLooper() != Looper.getMainLooper()) {
                new Handler(Looper.getMainLooper()).post(new RunnableC21935a(str, id));
            } else {
                this.f154676b.m141034a(str, id);
                this.f154676b.m141033a(toString());
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        kj1 kj1Var = (kj1) obj;
        int iMo137439g = mo137439g();
        int iMo137439g2 = kj1Var.mo137439g();
        return iMo137439g == iMo137439g2 ? this.f154682h.intValue() - kj1Var.f154682h.intValue() : C21393c8.m134737a(iMo137439g2) - C21393c8.m134737a(iMo137439g);
    }

    /* JADX INFO: renamed from: d */
    public final String m138250d() {
        String strMo138256l = mo138256l();
        int i3 = this.f154677c;
        if (i3 == 0 || i3 == -1) {
            return strMo138256l;
        }
        return Integer.toString(i3) + '-' + strMo138256l;
    }

    /* JADX INFO: renamed from: e */
    public Map<String, String> mo135231e() throws C21478dg {
        return Collections.emptyMap();
    }

    /* JADX INFO: renamed from: f */
    public final int m138251f() {
        return this.f154677c;
    }

    /* JADX INFO: renamed from: g */
    public int mo137439g() {
        return 2;
    }

    /* JADX INFO: renamed from: h */
    public final al1 m138252h() {
        return this.f154689o;
    }

    /* JADX INFO: renamed from: i */
    public final Object m138253i() {
        return this.f154691q;
    }

    /* JADX INFO: renamed from: j */
    public final int m138254j() {
        return this.f154689o.mo134012a();
    }

    /* JADX INFO: renamed from: k */
    public final int m138255k() {
        return this.f154679e;
    }

    /* JADX INFO: renamed from: l */
    public String mo138256l() {
        return this.f154678d;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m138257m() {
        boolean z2;
        synchronized (this.f154680f) {
            z2 = this.f154686l;
        }
        return z2;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m138258n() {
        boolean z2;
        synchronized (this.f154680f) {
            z2 = this.f154685k;
        }
        return z2;
    }

    /* JADX INFO: renamed from: o */
    public final void m138259o() {
        synchronized (this.f154680f) {
            this.f154686l = true;
        }
    }

    /* JADX INFO: renamed from: p */
    final void m138260p() {
        InterfaceC21936b interfaceC21936b;
        synchronized (this.f154680f) {
            interfaceC21936b = this.f154692r;
        }
        if (interfaceC21936b != null) {
            ((fb2) interfaceC21936b).m136132b(this);
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m138261q() {
        this.f154684j = false;
    }

    /* JADX INFO: renamed from: r */
    public final void m138262r() {
        this.f154688n = true;
    }

    /* JADX INFO: renamed from: s */
    public final void m138263s() {
        this.f154687m = true;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m138264t() {
        return this.f154684j;
    }

    public final String toString() {
        String str = "0x" + Integer.toHexString(this.f154679e);
        StringBuilder sb = new StringBuilder();
        sb.append(m138258n() ? "[X] " : "[ ] ");
        sb.append(mo138256l());
        sb.append(" ");
        sb.append(str);
        sb.append(" ");
        sb.append(mj1.m138900a(mo137439g()));
        sb.append(" ");
        sb.append(this.f154682h);
        return sb.toString();
    }

    /* JADX INFO: renamed from: u */
    public final boolean m138265u() {
        return this.f154688n;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m138266v() {
        return this.f154687m;
    }
}
