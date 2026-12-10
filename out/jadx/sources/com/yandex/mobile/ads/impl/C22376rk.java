package com.yandex.mobile.ads.impl;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.facebook.ads.AdError;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rk */
/* JADX INFO: loaded from: classes10.dex */
public final class C22376rk implements InterfaceC21568et {

    /* JADX INFO: renamed from: a */
    private final InterfaceC22134nk f157775a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC21568et f157776b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final lx1 f157777c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC21568et f157778d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC22897zk f157779e;

    /* JADX INFO: renamed from: f */
    private final boolean f157780f;

    /* JADX INFO: renamed from: g */
    private final boolean f157781g;

    /* JADX INFO: renamed from: h */
    private final boolean f157782h;

    /* JADX INFO: renamed from: i */
    @Nullable
    private Uri f157783i;

    /* JADX INFO: renamed from: j */
    @Nullable
    private C21884jt f157784j;

    /* JADX INFO: renamed from: k */
    @Nullable
    private C21884jt f157785k;

    /* JADX INFO: renamed from: l */
    @Nullable
    private InterfaceC21568et f157786l;

    /* JADX INFO: renamed from: m */
    private long f157787m;

    /* JADX INFO: renamed from: n */
    private long f157788n;

    /* JADX INFO: renamed from: o */
    private long f157789o;

    /* JADX INFO: renamed from: p */
    @Nullable
    private C21281al f157790p;

    /* JADX INFO: renamed from: q */
    private boolean f157791q;

    /* JADX INFO: renamed from: r */
    private boolean f157792r;

    /* JADX INFO: renamed from: s */
    private long f157793s;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rk$a */
    public static final class a implements InterfaceC21568et.a {

        /* JADX INFO: renamed from: a */
        private InterfaceC22134nk f157794a;

        /* JADX INFO: renamed from: b */
        private j70.C21847b f157795b = new j70.C21847b();

        /* JADX INFO: renamed from: c */
        private InterfaceC22897zk f157796c = InterfaceC22897zk.f161941a;

        /* JADX INFO: renamed from: d */
        @Nullable
        private InterfaceC21568et.a f157797d;

        @Override // com.yandex.mobile.ads.impl.InterfaceC21568et.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC21568et mo135984a() {
            InterfaceC21568et.a aVar = this.f157797d;
            InterfaceC21568et interfaceC21568etMo135984a = aVar != null ? aVar.mo135984a() : null;
            InterfaceC22134nk interfaceC22134nk = this.f157794a;
            interfaceC22134nk.getClass();
            C22322qk c22322qkM140088a = interfaceC21568etMo135984a != null ? new C22322qk.b().m140087a(interfaceC22134nk).m140088a() : null;
            this.f157795b.getClass();
            return new C22376rk(interfaceC22134nk, interfaceC21568etMo135984a, new j70(), c22322qkM140088a, this.f157796c, 0, 0);
        }

        /* JADX INFO: renamed from: a */
        public final a m140357a(InterfaceC22134nk interfaceC22134nk) {
            this.f157794a = interfaceC22134nk;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m140358a(@Nullable C22861yw.a aVar) {
            this.f157797d = aVar;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final C22376rk m140359b() {
            InterfaceC21568et.a aVar = this.f157797d;
            InterfaceC21568et interfaceC21568etMo135984a = aVar != null ? aVar.mo135984a() : null;
            InterfaceC22134nk interfaceC22134nk = this.f157794a;
            interfaceC22134nk.getClass();
            C22322qk c22322qkM140088a = interfaceC21568etMo135984a != null ? new C22322qk.b().m140087a(interfaceC22134nk).m140088a() : null;
            this.f157795b.getClass();
            return new C22376rk(interfaceC22134nk, interfaceC21568etMo135984a, new j70(), c22322qkM140088a, this.f157796c, 1, -1000);
        }
    }

    private C22376rk(InterfaceC22134nk interfaceC22134nk, @Nullable InterfaceC21568et interfaceC21568et, j70 j70Var, @Nullable C22322qk c22322qk, @Nullable InterfaceC22897zk interfaceC22897zk, int i3, int i4) {
        this.f157775a = interfaceC22134nk;
        this.f157776b = j70Var;
        this.f157779e = interfaceC22897zk == null ? InterfaceC22897zk.f161941a : interfaceC22897zk;
        this.f157780f = (i3 & 1) != 0;
        this.f157781g = false;
        this.f157782h = false;
        if (interfaceC21568et != null) {
            this.f157778d = interfaceC21568et;
            this.f157777c = c22322qk != null ? new lx1(interfaceC21568et, c22322qk) : null;
        } else {
            this.f157778d = nb1.f155862a;
            this.f157777c = null;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m140352a(C21884jt c21884jt, boolean z2) throws IOException {
        C21281al c21281alMo139183e;
        C21884jt c21884jtM137841a;
        InterfaceC21568et interfaceC21568et;
        String str = c21884jt.f154287h;
        int i3 = u12.f159069a;
        if (this.f157792r) {
            c21281alMo139183e = null;
        } else if (this.f157780f) {
            try {
                c21281alMo139183e = this.f157775a.mo139183e(str, this.f157788n, this.f157789o);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException();
            }
        } else {
            c21281alMo139183e = this.f157775a.mo139181c(str, this.f157788n, this.f157789o);
        }
        if (c21281alMo139183e == null) {
            interfaceC21568et = this.f157778d;
            c21884jtM137841a = c21884jt.m137833a().m137843b(this.f157788n).m137836a(this.f157789o).m137841a();
        } else if (c21281alMo139183e.f149986e) {
            Uri uriFromFile = Uri.fromFile(c21281alMo139183e.f149987f);
            long j3 = c21281alMo139183e.f149984c;
            long j4 = this.f157788n - j3;
            long jMin = c21281alMo139183e.f149985d - j4;
            long j5 = this.f157789o;
            if (j5 != -1) {
                jMin = Math.min(jMin, j5);
            }
            c21884jtM137841a = c21884jt.m137833a().m137837a(uriFromFile).m137845c(j3).m137843b(j4).m137836a(jMin).m137841a();
            interfaceC21568et = this.f157776b;
        } else {
            long jMin2 = c21281alMo139183e.f149985d;
            if (jMin2 == -1) {
                jMin2 = this.f157789o;
            } else {
                long j6 = this.f157789o;
                if (j6 != -1) {
                    jMin2 = Math.min(jMin2, j6);
                }
            }
            c21884jtM137841a = c21884jt.m137833a().m137843b(this.f157788n).m137836a(jMin2).m137841a();
            interfaceC21568et = this.f157777c;
            if (interfaceC21568et == null) {
                interfaceC21568et = this.f157778d;
                this.f157775a.mo139180b(c21281alMo139183e);
                c21281alMo139183e = null;
            }
        }
        this.f157793s = (this.f157792r || interfaceC21568et != this.f157778d) ? Long.MAX_VALUE : this.f157788n + 102400;
        if (z2) {
            InterfaceC21568et interfaceC21568et2 = this.f157786l;
            InterfaceC21568et interfaceC21568et3 = this.f157778d;
            if (interfaceC21568et2 != interfaceC21568et3) {
                throw new IllegalStateException();
            }
            if (interfaceC21568et == interfaceC21568et3) {
                return;
            }
            try {
                m140353e();
            } catch (Throwable th) {
                if (c21281alMo139183e.f149986e) {
                    throw th;
                }
                this.f157775a.mo139180b(c21281alMo139183e);
                throw th;
            }
        }
        if (c21281alMo139183e != null && !c21281alMo139183e.f149986e) {
            this.f157790p = c21281alMo139183e;
        }
        this.f157786l = interfaceC21568et;
        this.f157785k = c21884jtM137841a;
        this.f157787m = 0L;
        long jMo135066a = interfaceC21568et.mo135066a(c21884jtM137841a);
        C22456sp c22456sp = new C22456sp();
        if (c21884jtM137841a.f154286g == -1 && jMo135066a != -1) {
            this.f157789o = jMo135066a;
            C22456sp.m140796a(c22456sp, this.f157788n + jMo135066a);
        }
        if (!m140354h()) {
            Uri uri = interfaceC21568et.getUri();
            this.f157783i = uri;
            C22456sp.m140797a(c22456sp, c21884jt.f154280a.equals(uri) ? null : this.f157783i);
        }
        if (this.f157786l == this.f157777c) {
            this.f157775a.mo139177a(str, c22456sp);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    private void m140353e() throws IOException {
        InterfaceC21568et interfaceC21568et = this.f157786l;
        if (interfaceC21568et == null) {
            return;
        }
        try {
            interfaceC21568et.close();
        } finally {
            this.f157785k = null;
            this.f157786l = null;
            C21281al c21281al = this.f157790p;
            if (c21281al != null) {
                this.f157775a.mo139180b(c21281al);
                this.f157790p = null;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    private boolean m140354h() {
        return this.f157786l == this.f157776b;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    /* JADX INFO: renamed from: a */
    public final long mo135066a(C21884jt c21884jt) throws IOException {
        try {
            String strMo141805a = this.f157779e.mo141805a(c21884jt);
            C21884jt c21884jtM137841a = c21884jt.m137833a().m137838a(strMo141805a).m137841a();
            this.f157784j = c21884jtM137841a;
            InterfaceC22134nk interfaceC22134nk = this.f157775a;
            Uri uri = c21884jtM137841a.f154280a;
            String strM142878c = interfaceC22134nk.mo139179b(strMo141805a).m142878c();
            Uri uri2 = strM142878c == null ? null : Uri.parse(strM142878c);
            if (uri2 != null) {
                uri = uri2;
            }
            this.f157783i = uri;
            this.f157788n = c21884jt.f154285f;
            boolean z2 = (this.f157781g && this.f157791q) || (this.f157782h && c21884jt.f154286g == -1);
            this.f157792r = z2;
            if (z2) {
                this.f157789o = -1L;
            } else {
                long jM142877b = this.f157775a.mo139179b(strMo141805a).m142877b();
                this.f157789o = jM142877b;
                if (jM142877b != -1) {
                    long j3 = jM142877b - c21884jt.f154285f;
                    this.f157789o = j3;
                    if (j3 < 0) {
                        throw new C21626ft(AdError.REMOTE_ADS_SERVICE_ERROR);
                    }
                }
            }
            long jMin = c21884jt.f154286g;
            if (jMin != -1) {
                long j4 = this.f157789o;
                if (j4 != -1) {
                    jMin = Math.min(j4, jMin);
                }
                this.f157789o = jMin;
            }
            long j5 = this.f157789o;
            if (j5 > 0 || j5 == -1) {
                m140352a(c21884jtM137841a, false);
            }
            long j6 = c21884jt.f154286g;
            return j6 != -1 ? j6 : this.f157789o;
        } catch (Throwable th) {
            if (m140354h() || (th instanceof InterfaceC22134nk.a)) {
                this.f157791q = true;
            }
            throw th;
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    /* JADX INFO: renamed from: a */
    public final void mo135983a(uz1 uz1Var) {
        uz1Var.getClass();
        this.f157776b.mo135983a(uz1Var);
        this.f157778d.mo135983a(uz1Var);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    public final void close() throws IOException {
        this.f157784j = null;
        this.f157783i = null;
        this.f157788n = 0L;
        try {
            m140353e();
        } catch (Throwable th) {
            if (m140354h() || (th instanceof InterfaceC22134nk.a)) {
                this.f157791q = true;
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: f */
    public final InterfaceC22134nk m140355f() {
        return this.f157775a;
    }

    /* JADX INFO: renamed from: g */
    public final InterfaceC22897zk m140356g() {
        return this.f157779e;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    public final Map<String, List<String>> getResponseHeaders() {
        return !m140354h() ? this.f157778d.getResponseHeaders() : Collections.emptyMap();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    @Nullable
    public final Uri getUri() {
        return this.f157783i;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x007f A[Catch: all -> 0x0029, TryCatch #0 {all -> 0x0029, blocks: (B:9:0x001d, B:11:0x0025, B:14:0x002b, B:16:0x003c, B:18:0x004d, B:19:0x0051, B:21:0x0057, B:23:0x005d, B:25:0x0063, B:27:0x006f, B:28:0x007f, B:34:0x008b), top: B:42:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0085  */
    /* JADX WARN: Code duplicated, block: B:32:0x0089  */
    @Override // com.yandex.mobile.ads.impl.InterfaceC21369bt
    public final int read(byte[] bArr, int i3, int i4) throws IOException {
        long j3;
        if (i4 == 0) {
            return 0;
        }
        if (this.f157789o == 0) {
            return -1;
        }
        C21884jt c21884jt = this.f157784j;
        c21884jt.getClass();
        C21884jt c21884jt2 = this.f157785k;
        c21884jt2.getClass();
        try {
            if (this.f157788n >= this.f157793s) {
                m140352a(c21884jt, true);
            }
            InterfaceC21568et interfaceC21568et = this.f157786l;
            interfaceC21568et.getClass();
            int i5 = interfaceC21568et.read(bArr, i3, i4);
            if (i5 != -1) {
                long j4 = i5;
                this.f157788n += j4;
                this.f157787m += j4;
                long j5 = this.f157789o;
                if (j5 != -1) {
                    this.f157789o = j5 - j4;
                }
            } else {
                if (m140354h()) {
                    j3 = this.f157789o;
                    if (j3 <= 0) {
                        if (j3 == -1) {
                        }
                    }
                    m140353e();
                    m140352a(c21884jt, false);
                    return read(bArr, i3, i4);
                }
                long j6 = c21884jt2.f154286g;
                if (j6 != -1 && this.f157787m >= j6) {
                    j3 = this.f157789o;
                    if (j3 <= 0) {
                        if (j3 == -1) {
                        }
                    }
                    m140353e();
                    m140352a(c21884jt, false);
                    return read(bArr, i3, i4);
                }
                String str = c21884jt.f154287h;
                int i6 = u12.f159069a;
                this.f157789o = 0L;
                if (this.f157786l == this.f157777c) {
                    C22456sp c22456sp = new C22456sp();
                    C22456sp.m140796a(c22456sp, this.f157788n);
                    this.f157775a.mo139177a(str, c22456sp);
                }
            }
            return i5;
        } catch (Throwable th) {
            if (m140354h() || (th instanceof InterfaceC22134nk.a)) {
                this.f157791q = true;
            }
            throw th;
        }
    }
}
