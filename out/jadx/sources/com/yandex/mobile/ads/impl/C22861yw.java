package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.json.C14170v8;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.RawResourceDataSource;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yw */
/* JADX INFO: loaded from: classes14.dex */
public final class C22861yw implements InterfaceC21568et {

    /* JADX INFO: renamed from: a */
    private final Context f161584a;

    /* JADX INFO: renamed from: b */
    private final ArrayList f161585b = new ArrayList();

    /* JADX INFO: renamed from: c */
    private final InterfaceC21568et f161586c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private j70 f161587d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private C22625ve f161588e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private C22392rp f161589f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private InterfaceC21568et f161590g;

    /* JADX INFO: renamed from: h */
    @Nullable
    private q02 f161591h;

    /* JADX INFO: renamed from: i */
    @Nullable
    private C21431ct f161592i;

    /* JADX INFO: renamed from: j */
    @Nullable
    private hh1 f161593j;

    /* JADX INFO: renamed from: k */
    @Nullable
    private InterfaceC21568et f161594k;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yw$a */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class a implements InterfaceC21568et.a {

        /* JADX INFO: renamed from: a */
        private final Context f161595a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC21568et.a f161596b;

        public a(Context context, InterfaceC21568et.a aVar) {
            this.f161595a = context.getApplicationContext();
            this.f161596b = aVar;
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC21568et.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC21568et mo135984a() {
            return new C22861yw(this.f161595a, this.f161596b.mo135984a());
        }
    }

    public C22861yw(Context context, InterfaceC21568et interfaceC21568et) {
        this.f161584a = context.getApplicationContext();
        this.f161586c = (InterfaceC21568et) C21988le.m138527a(interfaceC21568et);
    }

    /* JADX INFO: renamed from: a */
    private void m143353a(InterfaceC21568et interfaceC21568et) {
        for (int i3 = 0; i3 < this.f161585b.size(); i3++) {
            interfaceC21568et.mo135983a((uz1) this.f161585b.get(i3));
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    /* JADX INFO: renamed from: a */
    public final long mo135066a(C21884jt c21884jt) throws IOException {
        if (this.f161594k != null) {
            throw new IllegalStateException();
        }
        String scheme = c21884jt.f154280a.getScheme();
        Uri uri = c21884jt.f154280a;
        int i3 = u12.f159069a;
        String scheme2 = uri.getScheme();
        if (TextUtils.isEmpty(scheme2) || C14170v8.h.f104164b.equals(scheme2)) {
            String path = c21884jt.f154280a.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.f161587d == null) {
                    j70 j70Var = new j70();
                    this.f161587d = j70Var;
                    m143353a(j70Var);
                }
                this.f161594k = this.f161587d;
            } else {
                if (this.f161588e == null) {
                    C22625ve c22625ve = new C22625ve(this.f161584a);
                    this.f161588e = c22625ve;
                    m143353a(c22625ve);
                }
                this.f161594k = this.f161588e;
            }
        } else if ("asset".equals(scheme)) {
            if (this.f161588e == null) {
                C22625ve c22625ve2 = new C22625ve(this.f161584a);
                this.f161588e = c22625ve2;
                m143353a(c22625ve2);
            }
            this.f161594k = this.f161588e;
        } else if ("content".equals(scheme)) {
            if (this.f161589f == null) {
                C22392rp c22392rp = new C22392rp(this.f161584a);
                this.f161589f = c22392rp;
                m143353a(c22392rp);
            }
            this.f161594k = this.f161589f;
        } else if ("rtmp".equals(scheme)) {
            if (this.f161590g == null) {
                try {
                    InterfaceC21568et interfaceC21568et = (InterfaceC21568et) Class.forName("com.monetization.ads.exo.ext.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                    this.f161590g = interfaceC21568et;
                    m143353a(interfaceC21568et);
                } catch (ClassNotFoundException unused) {
                    oo0.m139506d("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                } catch (Exception e3) {
                    throw new RuntimeException("Error instantiating RTMP extension", e3);
                }
                if (this.f161590g == null) {
                    this.f161590g = this.f161586c;
                }
            }
            this.f161594k = this.f161590g;
        } else if ("udp".equals(scheme)) {
            if (this.f161591h == null) {
                q02 q02Var = new q02(0);
                this.f161591h = q02Var;
                m143353a(q02Var);
            }
            this.f161594k = this.f161591h;
        } else if ("data".equals(scheme)) {
            if (this.f161592i == null) {
                C21431ct c21431ct = new C21431ct();
                this.f161592i = c21431ct;
                m143353a(c21431ct);
            }
            this.f161594k = this.f161592i;
        } else if (RawResourceDataSource.RAW_RESOURCE_SCHEME.equals(scheme) || "android.resource".equals(scheme)) {
            if (this.f161593j == null) {
                hh1 hh1Var = new hh1(this.f161584a);
                this.f161593j = hh1Var;
                m143353a(hh1Var);
            }
            this.f161594k = this.f161593j;
        } else {
            this.f161594k = this.f161586c;
        }
        return this.f161594k.mo135066a(c21884jt);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    /* JADX INFO: renamed from: a */
    public final void mo135983a(uz1 uz1Var) {
        uz1Var.getClass();
        this.f161586c.mo135983a(uz1Var);
        this.f161585b.add(uz1Var);
        j70 j70Var = this.f161587d;
        if (j70Var != null) {
            j70Var.mo135983a(uz1Var);
        }
        C22625ve c22625ve = this.f161588e;
        if (c22625ve != null) {
            c22625ve.mo135983a(uz1Var);
        }
        C22392rp c22392rp = this.f161589f;
        if (c22392rp != null) {
            c22392rp.mo135983a(uz1Var);
        }
        InterfaceC21568et interfaceC21568et = this.f161590g;
        if (interfaceC21568et != null) {
            interfaceC21568et.mo135983a(uz1Var);
        }
        q02 q02Var = this.f161591h;
        if (q02Var != null) {
            q02Var.mo135983a(uz1Var);
        }
        C21431ct c21431ct = this.f161592i;
        if (c21431ct != null) {
            c21431ct.mo135983a(uz1Var);
        }
        hh1 hh1Var = this.f161593j;
        if (hh1Var != null) {
            hh1Var.mo135983a(uz1Var);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    public final void close() throws IOException {
        InterfaceC21568et interfaceC21568et = this.f161594k;
        if (interfaceC21568et != null) {
            try {
                interfaceC21568et.close();
            } finally {
                this.f161594k = null;
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    public final Map<String, List<String>> getResponseHeaders() {
        InterfaceC21568et interfaceC21568et = this.f161594k;
        return interfaceC21568et == null ? Collections.emptyMap() : interfaceC21568et.getResponseHeaders();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    @Nullable
    public final Uri getUri() {
        InterfaceC21568et interfaceC21568et = this.f161594k;
        if (interfaceC21568et == null) {
            return null;
        }
        return interfaceC21568et.getUri();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21369bt
    public final int read(byte[] bArr, int i3, int i4) throws IOException {
        InterfaceC21568et interfaceC21568et = this.f161594k;
        interfaceC21568et.getClass();
        return interfaceC21568et.read(bArr, i3, i4);
    }
}
