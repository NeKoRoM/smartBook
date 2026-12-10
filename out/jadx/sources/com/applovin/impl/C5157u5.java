package com.applovin.impl;

import android.content.Context;
import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.RawResourceDataSource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.u5 */
/* JADX INFO: loaded from: classes6.dex */
public final class C5157u5 implements InterfaceC4425h5 {

    /* JADX INFO: renamed from: a */
    private final Context f59402a;

    /* JADX INFO: renamed from: b */
    private final List f59403b = new ArrayList();

    /* JADX INFO: renamed from: c */
    private final InterfaceC4425h5 f59404c;

    /* JADX INFO: renamed from: d */
    private InterfaceC4425h5 f59405d;

    /* JADX INFO: renamed from: e */
    private InterfaceC4425h5 f59406e;

    /* JADX INFO: renamed from: f */
    private InterfaceC4425h5 f59407f;

    /* JADX INFO: renamed from: g */
    private InterfaceC4425h5 f59408g;

    /* JADX INFO: renamed from: h */
    private InterfaceC4425h5 f59409h;

    /* JADX INFO: renamed from: i */
    private InterfaceC4425h5 f59410i;

    /* JADX INFO: renamed from: j */
    private InterfaceC4425h5 f59411j;

    /* JADX INFO: renamed from: k */
    private InterfaceC4425h5 f59412k;

    /* JADX INFO: renamed from: com.applovin.impl.u5$a */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class a implements InterfaceC4425h5.a {

        /* JADX INFO: renamed from: a */
        private final Context f59413a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC4425h5.a f59414b;

        /* JADX INFO: renamed from: c */
        private InterfaceC5287xo f59415c;

        public a(Context context) {
            this(context, new C4239c6.b());
        }

        public a(Context context, InterfaceC4425h5.a aVar) {
            this.f59413a = context.getApplicationContext();
            this.f59414b = aVar;
        }

        @Override // com.applovin.impl.InterfaceC4425h5.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C5157u5 mo46791a() {
            C5157u5 c5157u5 = new C5157u5(this.f59413a, this.f59414b.mo46791a());
            InterfaceC5287xo interfaceC5287xo = this.f59415c;
            if (interfaceC5287xo != null) {
                c5157u5.mo45733a(interfaceC5287xo);
            }
            return c5157u5;
        }
    }

    public C5157u5(Context context, InterfaceC4425h5 interfaceC4425h5) {
        this.f59402a = context.getApplicationContext();
        this.f59404c = (InterfaceC4425h5) AbstractC4198b1.m46363a(interfaceC4425h5);
    }

    /* JADX INFO: renamed from: a */
    private void m52834a(InterfaceC4425h5 interfaceC4425h5) {
        for (int i3 = 0; i3 < this.f59403b.size(); i3++) {
            interfaceC4425h5.mo45733a((InterfaceC5287xo) this.f59403b.get(i3));
        }
    }

    /* JADX INFO: renamed from: a */
    private void m52835a(InterfaceC4425h5 interfaceC4425h5, InterfaceC5287xo interfaceC5287xo) {
        if (interfaceC4425h5 != null) {
            interfaceC4425h5.mo45733a(interfaceC5287xo);
        }
    }

    /* JADX INFO: renamed from: g */
    private InterfaceC4425h5 m52836g() {
        if (this.f59406e == null) {
            C4234c1 c4234c1 = new C4234c1(this.f59402a);
            this.f59406e = c4234c1;
            m52834a(c4234c1);
        }
        return this.f59406e;
    }

    /* JADX INFO: renamed from: h */
    private InterfaceC4425h5 m52837h() {
        if (this.f59407f == null) {
            C4900r4 c4900r4 = new C4900r4(this.f59402a);
            this.f59407f = c4900r4;
            m52834a(c4900r4);
        }
        return this.f59407f;
    }

    /* JADX INFO: renamed from: i */
    private InterfaceC4425h5 m52838i() {
        if (this.f59410i == null) {
            C4388g5 c4388g5 = new C4388g5();
            this.f59410i = c4388g5;
            m52834a(c4388g5);
        }
        return this.f59410i;
    }

    /* JADX INFO: renamed from: j */
    private InterfaceC4425h5 m52839j() {
        if (this.f59405d == null) {
            C4787o8 c4787o8 = new C4787o8();
            this.f59405d = c4787o8;
            m52834a(c4787o8);
        }
        return this.f59405d;
    }

    /* JADX INFO: renamed from: k */
    private InterfaceC4425h5 m52840k() {
        if (this.f59411j == null) {
            C4585li c4585li = new C4585li(this.f59402a);
            this.f59411j = c4585li;
            m52834a(c4585li);
        }
        return this.f59411j;
    }

    /* JADX INFO: renamed from: l */
    private InterfaceC4425h5 m52841l() {
        if (this.f59408g == null) {
            try {
                InterfaceC4425h5 interfaceC4425h5 = (InterfaceC4425h5) Class.forName("com.applovin.exoplayer2.ext.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                this.f59408g = interfaceC4425h5;
                m52834a(interfaceC4425h5);
            } catch (ClassNotFoundException unused) {
                AbstractC4791oc.m50452d("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e3) {
                throw new RuntimeException("Error instantiating RTMP extension", e3);
            }
            if (this.f59408g == null) {
                this.f59408g = this.f59404c;
            }
        }
        return this.f59408g;
    }

    /* JADX INFO: renamed from: m */
    private InterfaceC4425h5 m52842m() {
        if (this.f59409h == null) {
            C4767np c4767np = new C4767np();
            this.f59409h = c4767np;
            m52834a(c4767np);
        }
        return this.f59409h;
    }

    @Override // com.applovin.impl.InterfaceC4351f5
    /* JADX INFO: renamed from: a */
    public int mo45800a(byte[] bArr, int i3, int i4) {
        return ((InterfaceC4425h5) AbstractC4198b1.m46363a(this.f59412k)).mo45800a(bArr, i3, i4);
    }

    @Override // com.applovin.impl.InterfaceC4425h5
    /* JADX INFO: renamed from: a */
    public long mo46749a(C4535k5 c4535k5) {
        AbstractC4198b1.m46369b(this.f59412k == null);
        String scheme = c4535k5.f55699a.getScheme();
        if (AbstractC5288xp.m53945a(c4535k5.f55699a)) {
            String path = c4535k5.f55699a.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                this.f59412k = m52839j();
            } else {
                this.f59412k = m52836g();
            }
        } else if ("asset".equals(scheme)) {
            this.f59412k = m52836g();
        } else if ("content".equals(scheme)) {
            this.f59412k = m52837h();
        } else if ("rtmp".equals(scheme)) {
            this.f59412k = m52841l();
        } else if ("udp".equals(scheme)) {
            this.f59412k = m52842m();
        } else if ("data".equals(scheme)) {
            this.f59412k = m52838i();
        } else if (RawResourceDataSource.RAW_RESOURCE_SCHEME.equals(scheme) || "android.resource".equals(scheme)) {
            this.f59412k = m52840k();
        } else {
            this.f59412k = this.f59404c;
        }
        return this.f59412k.mo46749a(c4535k5);
    }

    @Override // com.applovin.impl.InterfaceC4425h5
    /* JADX INFO: renamed from: a */
    public void mo45733a(InterfaceC5287xo interfaceC5287xo) {
        AbstractC4198b1.m46363a(interfaceC5287xo);
        this.f59404c.mo45733a(interfaceC5287xo);
        this.f59403b.add(interfaceC5287xo);
        m52835a(this.f59405d, interfaceC5287xo);
        m52835a(this.f59406e, interfaceC5287xo);
        m52835a(this.f59407f, interfaceC5287xo);
        m52835a(this.f59408g, interfaceC5287xo);
        m52835a(this.f59409h, interfaceC5287xo);
        m52835a(this.f59410i, interfaceC5287xo);
        m52835a(this.f59411j, interfaceC5287xo);
    }

    @Override // com.applovin.impl.InterfaceC4425h5
    /* JADX INFO: renamed from: c */
    public Uri mo46750c() {
        InterfaceC4425h5 interfaceC4425h5 = this.f59412k;
        if (interfaceC4425h5 == null) {
            return null;
        }
        return interfaceC4425h5.mo46750c();
    }

    @Override // com.applovin.impl.InterfaceC4425h5
    public void close() {
        InterfaceC4425h5 interfaceC4425h5 = this.f59412k;
        if (interfaceC4425h5 != null) {
            try {
                interfaceC4425h5.close();
            } finally {
                this.f59412k = null;
            }
        }
    }

    @Override // com.applovin.impl.InterfaceC4425h5
    /* JADX INFO: renamed from: e */
    public Map mo45737e() {
        InterfaceC4425h5 interfaceC4425h5 = this.f59412k;
        return interfaceC4425h5 == null ? Collections.emptyMap() : interfaceC4425h5.mo45737e();
    }
}
