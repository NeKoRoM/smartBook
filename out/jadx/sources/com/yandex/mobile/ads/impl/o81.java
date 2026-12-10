package com.yandex.mobile.ads.impl;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.facebook.ads.AdError;
import com.mbridge.msdk.foundation.download.Command;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class o81 extends AbstractC21736hi {

    /* JADX INFO: renamed from: e */
    private final InterfaceC21803il.a f156202e;

    /* JADX INFO: renamed from: f */
    private final qd0 f156203f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private final String f156204g;

    /* JADX INFO: renamed from: h */
    @Nullable
    private final C22253pk f156205h;

    /* JADX INFO: renamed from: i */
    @Nullable
    private final qd0 f156206i;

    /* JADX INFO: renamed from: j */
    @Nullable
    private vd1<String> f156207j;

    /* JADX INFO: renamed from: k */
    @Nullable
    private ik1 f156208k;

    /* JADX INFO: renamed from: l */
    @Nullable
    private InputStream f156209l;

    /* JADX INFO: renamed from: m */
    private boolean f156210m;

    /* JADX INFO: renamed from: n */
    private long f156211n;

    /* JADX INFO: renamed from: o */
    private long f156212o;

    static {
        b30.m134178a("goog.exo.okhttp");
    }

    public o81(k81 k81Var, @Nullable String str, @Nullable qd0 qd0Var) {
        super(true);
        this.f156202e = (InterfaceC21803il.a) C21988le.m138527a(k81Var);
        this.f156204g = str;
        this.f156205h = null;
        this.f156206i = qd0Var;
        this.f156207j = null;
        this.f156203f = new qd0();
    }

    /* JADX INFO: renamed from: a */
    private void m139384a(long j3) throws nd0 {
        if (j3 == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j3 > 0) {
            try {
                int iMin = (int) Math.min(j3, 4096);
                InputStream inputStream = this.f156209l;
                int i3 = u12.f159069a;
                int i4 = inputStream.read(bArr, 0, iMin);
                if (Thread.currentThread().isInterrupted()) {
                    throw new InterruptedIOException();
                }
                if (i4 == -1) {
                    throw new nd0(AdError.REMOTE_ADS_SERVICE_ERROR);
                }
                j3 -= (long) i4;
                m137024c(i4);
            } catch (IOException e3) {
                if (!(e3 instanceof nd0)) {
                    throw new nd0(2000);
                }
                throw ((nd0) e3);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private int m139385c(byte[] bArr, int i3, int i4) throws IOException {
        if (i4 == 0) {
            return 0;
        }
        long j3 = this.f156211n;
        if (j3 != -1) {
            long j4 = j3 - this.f156212o;
            if (j4 == 0) {
                return -1;
            }
            i4 = (int) Math.min(i4, j4);
        }
        InputStream inputStream = this.f156209l;
        int i5 = u12.f159069a;
        int i6 = inputStream.read(bArr, i3, i4);
        if (i6 == -1) {
            return -1;
        }
        this.f156212o += (long) i6;
        m137024c(i6);
        return i6;
    }

    /* JADX INFO: renamed from: f */
    private void m139386f() {
        ik1 ik1Var = this.f156208k;
        if (ik1Var != null) {
            mk1 mk1VarM137504a = ik1Var.m137504a();
            mk1VarM137504a.getClass();
            v12.m141843a((Closeable) mk1VarM137504a.mo138617c());
            this.f156208k = null;
        }
        this.f156209l = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    /* JADX INFO: renamed from: a */
    public final long mo135066a(C21884jt c21884jt) throws nd0 {
        be0 be0VarM134375a;
        String string;
        long j3 = 0;
        this.f156212o = 0L;
        this.f156211n = 0L;
        m137023b(c21884jt);
        long j4 = c21884jt.f154285f;
        long j5 = c21884jt.f154286g;
        String string2 = c21884jt.f154280a.toString();
        Intrinsics.m151744j(string2, "<this>");
        try {
            Intrinsics.m151744j(string2, "<this>");
            be0VarM134375a = new be0.C21333a().m134374a(null, string2).m134375a();
        } catch (IllegalArgumentException unused) {
            be0VarM134375a = null;
        }
        if (be0VarM134375a == null) {
            throw new nd0("Malformed URL", 1004);
        }
        lj1.C22008a c22008aM138602a = new lj1.C22008a().m138602a(be0VarM134375a);
        C22253pk c22253pk = this.f156205h;
        if (c22253pk != null) {
            c22008aM138602a.m138607a(c22253pk);
        }
        HashMap map = new HashMap();
        qd0 qd0Var = this.f156206i;
        if (qd0Var != null) {
            map.putAll(qd0Var.m140038a());
        }
        map.putAll(this.f156203f.m140038a());
        map.putAll(c21884jt.f154284e);
        for (Map.Entry entry : map.entrySet()) {
            c22008aM138602a.m138610b((String) entry.getKey(), (String) entry.getValue());
        }
        int i3 = ce0.f150945c;
        if (j4 == 0 && j5 == -1) {
            string = null;
        } else {
            StringBuilder sb = new StringBuilder("bytes=");
            sb.append(j4);
            sb.append("-");
            if (j5 != -1) {
                sb.append((j4 + j5) - 1);
            }
            string = sb.toString();
        }
        if (string != null) {
            c22008aM138602a.m138609a(Command.HTTP_HEADER_RANGE, string);
        }
        String str = this.f156204g;
        if (str != null) {
            c22008aM138602a.m138609a("User-Agent", str);
        }
        if ((c21884jt.f154288i & 1) != 1) {
            c22008aM138602a.m138609a("Accept-Encoding", "identity");
        }
        byte[] bArr = c21884jt.f154283d;
        c22008aM138602a.m138604a(C21884jt.m137832a(c21884jt.f154282c), bArr != null ? oj1.m139486a(bArr) : c21884jt.f154282c == 2 ? oj1.m139486a(u12.f159074f) : null);
        oh1 oh1VarMo137537a = this.f156202e.mo137537a(c22008aM138602a.m138606a());
        try {
            dr1 dr1VarM135540b = dr1.m135540b();
            oh1VarMo137537a.m139445a(new n81(dr1VarM135540b));
            try {
                ik1 ik1Var = (ik1) dr1VarM135540b.get();
                this.f156208k = ik1Var;
                mk1 mk1VarM137504a = ik1Var.m137504a();
                mk1VarM137504a.getClass();
                this.f156209l = mk1VarM137504a.mo138617c().inputStream();
                int iM137507d = ik1Var.m137507d();
                if (!ik1Var.m137511h()) {
                    if (iM137507d == 416) {
                        if (c21884jt.f154285f == ce0.m134880a(ik1Var.m137510g().m139096a("Content-Range"))) {
                            this.f156210m = true;
                            m137025c(c21884jt);
                            long j6 = c21884jt.f154286g;
                            if (j6 != -1) {
                                return j6;
                            }
                            return 0L;
                        }
                    }
                    try {
                        InputStream inputStream = this.f156209l;
                        inputStream.getClass();
                        int i4 = u12.f159069a;
                        byte[] bArr2 = new byte[4096];
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        while (true) {
                            int i5 = inputStream.read(bArr2);
                            if (i5 == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr2, 0, i5);
                        }
                        byteArrayOutputStream.toByteArray();
                    } catch (IOException unused2) {
                        int i6 = u12.f159069a;
                    }
                    TreeMap treeMapM139099c = ik1Var.m137510g().m139099c();
                    m139386f();
                    throw new pd0(iM137507d, iM137507d == 416 ? new C21626ft(AdError.REMOTE_ADS_SERVICE_ERROR) : null, treeMapM139099c);
                }
                ks0 ks0VarMo138616b = mk1VarM137504a.mo138616b();
                String string3 = ks0VarMo138616b != null ? ks0VarMo138616b.toString() : "";
                vd1<String> vd1Var = this.f156207j;
                if (vd1Var != null && !vd1Var.apply(string3)) {
                    m139386f();
                    throw new od0(string3);
                }
                if (iM137507d == 200) {
                    long j7 = c21884jt.f154285f;
                    if (j7 != 0) {
                        j3 = j7;
                    }
                }
                long j8 = c21884jt.f154286g;
                if (j8 != -1) {
                    this.f156211n = j8;
                } else {
                    long jMo138615a = mk1VarM137504a.mo138615a();
                    this.f156211n = jMo138615a != -1 ? jMo138615a - j3 : -1L;
                }
                this.f156210m = true;
                m137025c(c21884jt);
                try {
                    m139384a(j3);
                    return this.f156211n;
                } catch (nd0 e3) {
                    m139386f();
                    throw e3;
                }
            } catch (InterruptedException unused3) {
                oh1VarMo137537a.m139442a();
                throw new InterruptedIOException();
            } catch (ExecutionException e4) {
                throw new IOException(e4);
            }
        } catch (IOException e5) {
            throw nd0.m139116a(e5, 1);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    public final void close() {
        if (this.f156210m) {
            this.f156210m = false;
            m137026e();
            m139386f();
        }
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21736hi, com.yandex.mobile.ads.impl.InterfaceC21568et
    public final Map<String, List<String>> getResponseHeaders() {
        ik1 ik1Var = this.f156208k;
        return ik1Var == null ? Collections.emptyMap() : ik1Var.m137510g().m139099c();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    @Nullable
    public final Uri getUri() {
        ik1 ik1Var = this.f156208k;
        if (ik1Var == null) {
            return null;
        }
        return Uri.parse(ik1Var.m137518o().m138601g().toString());
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21369bt
    public final int read(byte[] bArr, int i3, int i4) throws nd0 {
        try {
            return m139385c(bArr, i3, i4);
        } catch (IOException e3) {
            int i5 = u12.f159069a;
            throw nd0.m139116a(e3, 2);
        }
    }
}
