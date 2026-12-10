package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.u4 */
/* JADX INFO: loaded from: classes7.dex */
public class C21040u4 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20003G9 f148841a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20052I8 f148842b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private C21069v6 f148843c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private C21017t8 f148844d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final C20816ln f148845e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final C19843A f148846f;

    /* JADX INFO: renamed from: g */
    @NonNull
    private final C20716i4 f148847g;

    /* JADX INFO: renamed from: h */
    @NonNull
    private a f148848h;

    /* JADX INFO: renamed from: i */
    @NonNull
    private final InterfaceC20216Om f148849i;

    /* JADX INFO: renamed from: j */
    private final int f148850j;

    /* JADX INFO: renamed from: k */
    private long f148851k;

    /* JADX INFO: renamed from: l */
    private long f148852l;

    /* JADX INFO: renamed from: m */
    private int f148853m;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.u4$a */
    /* JADX INFO: loaded from: classes2.dex */
    public interface a {
    }

    @VisibleForTesting
    public C21040u4(@NonNull C20003G9 c20003g9, @NonNull C20052I8 c20052i8, @NonNull C21069v6 c21069v6, @NonNull C21017t8 c21017t8, @NonNull C19843A c19843a, @NonNull C20816ln c20816ln, int i3, @NonNull a aVar, @NonNull C20716i4 c20716i4, @NonNull InterfaceC20216Om interfaceC20216Om) {
        this.f148841a = c20003g9;
        this.f148842b = c20052i8;
        this.f148843c = c21069v6;
        this.f148844d = c21017t8;
        this.f148846f = c19843a;
        this.f148845e = c20816ln;
        this.f148850j = i3;
        this.f148847g = c20716i4;
        this.f148849i = interfaceC20216Om;
        this.f148848h = aVar;
        this.f148851k = c20003g9.m130341b(0L);
        this.f148852l = c20003g9.m130356k();
        this.f148853m = c20003g9.m130351h();
    }

    /* JADX INFO: renamed from: a */
    public long m133084a() {
        return this.f148852l;
    }

    /* JADX INFO: renamed from: a */
    public void m133085a(C20766k0 c20766k0) {
        this.f148843c.m133150c(c20766k0);
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public void m133086a(@NonNull C20766k0 c20766k0, @NonNull C21096w6 c21096w6) {
        if (TextUtils.isEmpty(c20766k0.m132432o())) {
            c20766k0.mo131276e(this.f148841a.m130358m());
        }
        c20766k0.mo131275d(this.f148841a.m130357l());
        c20766k0.m132413a(Integer.valueOf(this.f148842b.m130470g()));
        this.f148844d.m133030a(this.f148845e.m132609a(c20766k0).mo132131a(c20766k0), c20766k0.m132431n(), c21096w6, this.f148846f.m130012a(), this.f148847g);
        ((C20662g4.a) this.f148848h).f147437a.m132612g();
    }

    /* JADX INFO: renamed from: b */
    public void m133087b() {
        int i3 = this.f148850j;
        this.f148853m = i3;
        this.f148841a.m130338a(i3).m130433c();
    }

    /* JADX INFO: renamed from: b */
    public void m133088b(C20766k0 c20766k0) {
        m133086a(c20766k0, this.f148843c.m133149b(c20766k0));
    }

    /* JADX INFO: renamed from: c */
    public void m133089c(C20766k0 c20766k0) {
        m133086a(c20766k0, this.f148843c.m133149b(c20766k0));
        int i3 = this.f148850j;
        this.f148853m = i3;
        this.f148841a.m130338a(i3).m130433c();
    }

    /* JADX INFO: renamed from: c */
    public boolean m133090c() {
        return this.f148853m < this.f148850j;
    }

    /* JADX INFO: renamed from: d */
    public void m133091d(C20766k0 c20766k0) {
        m133086a(c20766k0, this.f148843c.m133149b(c20766k0));
        long jMo130850b = this.f148849i.mo130850b();
        this.f148851k = jMo130850b;
        this.f148841a.m130342c(jMo130850b).m130433c();
    }

    /* JADX INFO: renamed from: d */
    public boolean m133092d() {
        return this.f148849i.mo130850b() - this.f148851k > C20988s6.f148609a;
    }

    /* JADX INFO: renamed from: e */
    public void m133093e(C20766k0 c20766k0) {
        m133086a(c20766k0, this.f148843c.m133149b(c20766k0));
        long jMo130850b = this.f148849i.mo130850b();
        this.f148852l = jMo130850b;
        this.f148841a.m130346e(jMo130850b).m130433c();
    }

    /* JADX INFO: renamed from: f */
    public void m133094f(@NonNull C20766k0 c20766k0) {
        m133086a(c20766k0, this.f148843c.m133152f(c20766k0));
    }
}
