package com.mbridge.msdk.tracker.network.toolbox;

import android.os.SystemClock;
import android.text.TextUtils;
import com.json.C13293am;
import com.json.C14330zk;
import com.mbridge.msdk.tracker.network.AbstractC17144ad;
import com.mbridge.msdk.tracker.network.AbstractC17179u;
import com.mbridge.msdk.tracker.network.C17140a;
import com.mbridge.msdk.tracker.network.C17141aa;
import com.mbridge.msdk.tracker.network.C17142ab;
import com.mbridge.msdk.tracker.network.C17143ac;
import com.mbridge.msdk.tracker.network.C17145ae;
import com.mbridge.msdk.tracker.network.C17148d;
import com.mbridge.msdk.tracker.network.C17152h;
import com.mbridge.msdk.tracker.network.C17160p;
import com.mbridge.msdk.tracker.network.C17161q;
import com.mbridge.msdk.tracker.network.C17162r;
import com.mbridge.msdk.tracker.network.C17163s;
import com.mbridge.msdk.tracker.network.InterfaceC17146b;
import com.mbridge.msdk.tracker.network.InterfaceC17158n;
import com.mbridge.msdk.tracker.network.InterfaceC17184z;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.tracker.network.toolbox.b */
/* JADX INFO: loaded from: classes9.dex */
public final class C17166b implements InterfaceC17158n {

    /* JADX INFO: renamed from: a */
    protected final C17167c f125645a;

    /* JADX INFO: renamed from: b */
    private final AbstractC17165a f125646b;

    public C17166b(AbstractC17165a abstractC17165a) {
        this(abstractC17165a, new C17167c(4096));
    }

    private C17166b(AbstractC17165a abstractC17165a, C17167c c17167c) {
        this.f125646b = abstractC17165a;
        this.f125645a = c17167c;
    }

    /* JADX INFO: renamed from: a */
    private static void m114730a(C17161q c17161q, int i3, Exception exc) {
        if (c17161q != null) {
            try {
                c17161q.m114707a(exc);
                c17161q.m114712b(i3);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static C17161q m114731b(AbstractC17179u<?> abstractC17179u) {
        if (abstractC17179u == null) {
            return null;
        }
        try {
            if (!abstractC17179u.mo113934d() || TextUtils.isEmpty(abstractC17179u.m114777k())) {
                return null;
            }
            C17161q c17161q = new C17161q(abstractC17179u.m114772f(), abstractC17179u.m114775i() == 0 ? C13293am.f99294a : C13293am.f99295b);
            c17161q.m114720d("queue");
            c17161q.m114717c(abstractC17179u.m114770d("local_id"));
            c17161q.m114714b(abstractC17179u.m114770d("ad_type"));
            c17161q.m114699a(abstractC17179u.m114788v());
            abstractC17179u.m114759a(c17161q);
            return c17161q;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:102:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:104:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:106:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:140:0x01f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x01aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x01aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x01aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x01ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x01e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:0x01e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x012f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0131  */
    /* JADX WARN: Code duplicated, block: B:78:0x0139  */
    /* JADX WARN: Code duplicated, block: B:79:0x0148  */
    /* JADX WARN: Code duplicated, block: B:81:0x014c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x014e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0167  */
    /* JADX WARN: Code duplicated, block: B:86:0x017d  */
    /* JADX WARN: Code duplicated, block: B:93:0x0197  */
    /* JADX WARN: Code duplicated, block: B:95:0x019b  */
    /* JADX WARN: Code duplicated, block: B:97:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:99:0x01ab  */
    @Override // com.mbridge.msdk.tracker.network.InterfaceC17158n
    /* JADX INFO: renamed from: a */
    public final C17162r mo114682a(AbstractC17179u<?> abstractC17179u) throws AbstractC17144ad {
        C17171g c17171gMo112845a;
        byte[] bArr;
        byte[] bArr2;
        int i3;
        C17173i.a aVar;
        int iM114742a;
        C17162r c17162r;
        C17141aa c17141aa;
        InterfaceC17184z interfaceC17184zMo113930b;
        Map<String, String> mapEmptyMap;
        Object objValueOf;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C17161q c17161qM114731b = m114731b(abstractC17179u);
        do {
            Collections.emptyList();
            try {
                InterfaceC17146b.a aVarM114779m = abstractC17179u.m114779m();
                if (aVarM114779m == null) {
                    mapEmptyMap = Collections.emptyMap();
                } else {
                    HashMap map = new HashMap();
                    String str = aVarM114779m.f125558b;
                    if (str != null) {
                        map.put("If-None-Match", str);
                    }
                    long j3 = aVarM114779m.f125560d;
                    if (j3 > 0) {
                        map.put("If-Modified-Since", C17170f.m114738a(j3));
                    }
                    mapEmptyMap = map;
                }
                c17171gMo112845a = this.f125646b.mo112845a(abstractC17179u, mapEmptyMap);
                try {
                    int iM114742a2 = c17171gMo112845a.m114742a();
                    if (c17161qM114731b != null) {
                        try {
                            c17161qM114731b.m114698a(iM114742a2);
                        } catch (Exception unused) {
                        }
                    }
                    List<C17152h> listM114743b = c17171gMo112845a.m114743b();
                    if (iM114742a2 == 304) {
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                        InterfaceC17146b.a aVarM114779m2 = abstractC17179u.m114779m();
                        return aVarM114779m2 == null ? new C17162r(304, null, true, jElapsedRealtime2, listM114743b) : new C17162r(304, aVarM114779m2.f125557a, true, jElapsedRealtime2, C17170f.m114740a(listM114743b, aVarM114779m2));
                    }
                    InputStream inputStreamM114745d = c17171gMo112845a.m114745d();
                    byte[] bArrM114751a = inputStreamM114745d != null ? C17173i.m114751a(inputStreamM114745d, c17171gMo112845a.m114744c(), this.f125645a, c17161qM114731b) : new byte[0];
                    try {
                        long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                        if (jElapsedRealtime3 > 3000) {
                            try {
                                Long lValueOf = Long.valueOf(jElapsedRealtime3);
                                if (bArrM114751a != null) {
                                    try {
                                        objValueOf = Integer.valueOf(bArrM114751a.length);
                                    } catch (IOException e3) {
                                        e = e3;
                                        bArr = bArrM114751a;
                                        if (TextUtils.equals(e.getMessage(), "timeout")) {
                                            i3 = 3;
                                        } else {
                                            i3 = 2;
                                        }
                                        m114730a(c17161qM114731b, i3, e);
                                        if (e instanceof SocketTimeoutException) {
                                            aVar = new C17173i.a("socket", new C17142ab());
                                        } else {
                                            if (!(e instanceof MalformedURLException)) {
                                                throw new C17140a("Bad URL " + abstractC17179u.m114777k());
                                            }
                                            if (c17171gMo112845a != null) {
                                                iM114742a = c17171gMo112845a.m114742a();
                                                C17145ae.m114662c("Unexpected response code %d for %s", Integer.valueOf(iM114742a), abstractC17179u.m114777k());
                                                if (bArr != null) {
                                                    c17162r = new C17162r(iM114742a, bArr, false, SystemClock.elapsedRealtime() - jElapsedRealtime, c17171gMo112845a.m114743b());
                                                    if (iM114742a < 400) {
                                                    }
                                                    c17141aa = new C17141aa(c17162r);
                                                    c17141aa.m114654a(iM114742a);
                                                    if (iM114742a >= 500) {
                                                        throw c17141aa;
                                                    }
                                                    if (iM114742a <= 599) {
                                                        throw c17141aa;
                                                    }
                                                    if (abstractC17179u.m114785s()) {
                                                        throw c17141aa;
                                                    }
                                                    aVar = new C17173i.a(C14330zk.f104882a, c17141aa);
                                                } else {
                                                    C17160p c17160p = new C17160p();
                                                    c17160p.m114654a(iM114742a);
                                                    aVar = new C17173i.a("network", c17160p);
                                                }
                                            } else {
                                                if (abstractC17179u.m114786t()) {
                                                    throw new C17163s(e);
                                                }
                                                aVar = new C17173i.a("connection", new C17163s());
                                            }
                                        }
                                        if (abstractC17179u != null) {
                                            throw new C17143ac("request is null when retrying");
                                        }
                                        interfaceC17184zMo113930b = abstractC17179u.mo113930b();
                                        if (interfaceC17184zMo113930b != null) {
                                            throw aVar.f125661b;
                                        }
                                    }
                                } else {
                                    objValueOf = "null";
                                }
                                Integer numValueOf = Integer.valueOf(iM114742a2);
                                Integer numValueOf2 = Integer.valueOf(abstractC17179u.mo113930b().mo114669c());
                                Object[] objArr = new Object[5];
                                objArr[0] = abstractC17179u;
                                objArr[1] = lValueOf;
                                objArr[2] = objValueOf;
                                try {
                                    objArr[3] = numValueOf;
                                    objArr[4] = numValueOf2;
                                    C17145ae.m114661b("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", objArr);
                                } catch (IOException e4) {
                                    e = e4;
                                    bArr = bArrM114751a;
                                    if (TextUtils.equals(e.getMessage(), "timeout")) {
                                        i3 = 3;
                                    } else {
                                        i3 = 2;
                                    }
                                    m114730a(c17161qM114731b, i3, e);
                                    if (e instanceof SocketTimeoutException) {
                                        aVar = new C17173i.a("socket", new C17142ab());
                                    } else {
                                        if (!(e instanceof MalformedURLException)) {
                                            throw new C17140a("Bad URL " + abstractC17179u.m114777k());
                                        }
                                        if (c17171gMo112845a != null) {
                                            iM114742a = c17171gMo112845a.m114742a();
                                            C17145ae.m114662c("Unexpected response code %d for %s", Integer.valueOf(iM114742a), abstractC17179u.m114777k());
                                            if (bArr != null) {
                                                c17162r = new C17162r(iM114742a, bArr, false, SystemClock.elapsedRealtime() - jElapsedRealtime, c17171gMo112845a.m114743b());
                                                if (iM114742a < 400 && iM114742a <= 499) {
                                                    C17148d c17148d = new C17148d(c17162r);
                                                    c17148d.m114654a(iM114742a);
                                                    throw c17148d;
                                                }
                                                c17141aa = new C17141aa(c17162r);
                                                c17141aa.m114654a(iM114742a);
                                                if (iM114742a >= 500) {
                                                    throw c17141aa;
                                                }
                                                if (iM114742a <= 599) {
                                                    throw c17141aa;
                                                }
                                                if (abstractC17179u.m114785s()) {
                                                    throw c17141aa;
                                                }
                                                aVar = new C17173i.a(C14330zk.f104882a, c17141aa);
                                            } else {
                                                C17160p c17160p2 = new C17160p();
                                                c17160p2.m114654a(iM114742a);
                                                aVar = new C17173i.a("network", c17160p2);
                                            }
                                        } else {
                                            if (abstractC17179u.m114786t()) {
                                                throw new C17163s(e);
                                            }
                                            aVar = new C17173i.a("connection", new C17163s());
                                        }
                                    }
                                    if (abstractC17179u != null) {
                                        throw new C17143ac("request is null when retrying");
                                    }
                                    interfaceC17184zMo113930b = abstractC17179u.mo113930b();
                                    if (interfaceC17184zMo113930b != null) {
                                        throw aVar.f125661b;
                                    }
                                }
                            } catch (IOException e5) {
                                e = e5;
                            }
                        }
                        try {
                            if (iM114742a2 < 200 || iM114742a2 > 299) {
                                throw new IOException();
                            }
                            try {
                                m114730a(c17161qM114731b, 1, null);
                                return new C17162r(iM114742a2, bArrM114751a, false, SystemClock.elapsedRealtime() - jElapsedRealtime, listM114743b);
                            } catch (IOException e6) {
                                e = e6;
                                bArr2 = bArrM114751a;
                                bArr = bArr2;
                                if (TextUtils.equals(e.getMessage(), "timeout")) {
                                    i3 = 3;
                                } else {
                                    i3 = 2;
                                }
                                m114730a(c17161qM114731b, i3, e);
                                if (e instanceof SocketTimeoutException) {
                                    aVar = new C17173i.a("socket", new C17142ab());
                                } else {
                                    if (!(e instanceof MalformedURLException)) {
                                        throw new C17140a("Bad URL " + abstractC17179u.m114777k());
                                    }
                                    if (c17171gMo112845a != null) {
                                        iM114742a = c17171gMo112845a.m114742a();
                                        C17145ae.m114662c("Unexpected response code %d for %s", Integer.valueOf(iM114742a), abstractC17179u.m114777k());
                                        if (bArr != null) {
                                            c17162r = new C17162r(iM114742a, bArr, false, SystemClock.elapsedRealtime() - jElapsedRealtime, c17171gMo112845a.m114743b());
                                            if (iM114742a < 400) {
                                            }
                                            c17141aa = new C17141aa(c17162r);
                                            c17141aa.m114654a(iM114742a);
                                            if (iM114742a >= 500) {
                                                throw c17141aa;
                                            }
                                            if (iM114742a <= 599) {
                                                throw c17141aa;
                                            }
                                            if (abstractC17179u.m114785s()) {
                                                throw c17141aa;
                                            }
                                            aVar = new C17173i.a(C14330zk.f104882a, c17141aa);
                                        } else {
                                            C17160p c17160p3 = new C17160p();
                                            c17160p3.m114654a(iM114742a);
                                            aVar = new C17173i.a("network", c17160p3);
                                        }
                                    } else {
                                        if (abstractC17179u.m114786t()) {
                                            throw new C17163s(e);
                                        }
                                        aVar = new C17173i.a("connection", new C17163s());
                                    }
                                }
                                if (abstractC17179u != null) {
                                    throw new C17143ac("request is null when retrying");
                                }
                                interfaceC17184zMo113930b = abstractC17179u.mo113930b();
                                if (interfaceC17184zMo113930b != null) {
                                    throw aVar.f125661b;
                                }
                            }
                        } catch (IOException e7) {
                            e = e7;
                        }
                    } catch (IOException e8) {
                        e = e8;
                        bArr2 = bArrM114751a;
                    }
                } catch (IOException e9) {
                    e = e9;
                    bArr = null;
                    if (TextUtils.equals(e.getMessage(), "timeout")) {
                        i3 = 3;
                    } else {
                        i3 = 2;
                    }
                    m114730a(c17161qM114731b, i3, e);
                    if (e instanceof SocketTimeoutException) {
                        aVar = new C17173i.a("socket", new C17142ab());
                    } else {
                        if (!(e instanceof MalformedURLException)) {
                            throw new C17140a("Bad URL " + abstractC17179u.m114777k());
                        }
                        if (c17171gMo112845a != null) {
                            iM114742a = c17171gMo112845a.m114742a();
                            C17145ae.m114662c("Unexpected response code %d for %s", Integer.valueOf(iM114742a), abstractC17179u.m114777k());
                            if (bArr != null) {
                                c17162r = new C17162r(iM114742a, bArr, false, SystemClock.elapsedRealtime() - jElapsedRealtime, c17171gMo112845a.m114743b());
                                if (iM114742a < 400) {
                                }
                                c17141aa = new C17141aa(c17162r);
                                c17141aa.m114654a(iM114742a);
                                if (iM114742a >= 500) {
                                    throw c17141aa;
                                }
                                if (iM114742a <= 599) {
                                    throw c17141aa;
                                }
                                if (abstractC17179u.m114785s()) {
                                    throw c17141aa;
                                }
                                aVar = new C17173i.a(C14330zk.f104882a, c17141aa);
                            } else {
                                C17160p c17160p4 = new C17160p();
                                c17160p4.m114654a(iM114742a);
                                aVar = new C17173i.a("network", c17160p4);
                            }
                        } else {
                            if (abstractC17179u.m114786t()) {
                                throw new C17163s(e);
                            }
                            aVar = new C17173i.a("connection", new C17163s());
                        }
                    }
                    if (abstractC17179u != null) {
                        throw new C17143ac("request is null when retrying");
                    }
                    interfaceC17184zMo113930b = abstractC17179u.mo113930b();
                    if (interfaceC17184zMo113930b != null) {
                        throw aVar.f125661b;
                    }
                }
            } catch (IOException e10) {
                e = e10;
                c17171gMo112845a = null;
            }
        } while (interfaceC17184zMo113930b.mo114667a(aVar.f125661b));
        throw aVar.f125661b;
    }
}
