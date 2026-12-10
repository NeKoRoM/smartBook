package com.applovin.impl;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.util.Consumer;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.network.C5052a;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinErrorCodes;
import com.json.C13371cr;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.d4 */
/* JADX INFO: loaded from: classes.dex */
public class C4276d4 {

    /* JADX INFO: renamed from: e */
    private static final List f53789e = Arrays.asList("5.0/i", "4.0/ad", "1.0/mediate");

    /* JADX INFO: renamed from: a */
    private final C5018j f53790a;

    /* JADX INFO: renamed from: b */
    private final C5030n f53791b;

    /* JADX INFO: renamed from: c */
    private final C4288dg f53792c;

    /* JADX INFO: renamed from: d */
    private d f53793d;

    /* JADX INFO: renamed from: com.applovin.impl.d4$b */
    /* JADX INFO: loaded from: classes13.dex */
    public static class b {

        /* JADX INFO: renamed from: a */
        private long f53794a;

        /* JADX INFO: renamed from: b */
        private long f53795b;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m47076a(long j3) {
            this.f53794a = j3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public void m47078b(long j3) {
            this.f53795b = j3;
        }

        /* JADX INFO: renamed from: a */
        public long m47080a() {
            return this.f53794a;
        }

        /* JADX INFO: renamed from: b */
        public long m47081b() {
            return this.f53795b;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.d4$c */
    /* JADX INFO: loaded from: classes7.dex */
    private class c implements Consumer {

        /* JADX INFO: renamed from: a */
        private final String f53796a;

        /* JADX INFO: renamed from: b */
        private final C5052a f53797b;

        /* JADX INFO: renamed from: c */
        private final String f53798c;

        /* JADX INFO: renamed from: d */
        private final Object f53799d;

        /* JADX INFO: renamed from: e */
        private final boolean f53800e;

        /* JADX INFO: renamed from: f */
        private final b f53801f;

        /* JADX INFO: renamed from: g */
        private final e f53802g;

        private c(String str, C5052a c5052a, String str2, Object obj, boolean z2, b bVar, e eVar) {
            this.f53796a = str;
            this.f53797b = c5052a;
            this.f53798c = str2;
            this.f53799d = obj;
            this.f53800e = z2;
            this.f53801f = bVar;
            this.f53802g = eVar;
        }

        @Override // androidx.core.util.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(C4288dg.d dVar) {
            int i3;
            long jM47329e = dVar.m47329e();
            Object objM47067a = null;
            int iM47063a = 0;
            try {
                int iM47327c = dVar.m47327c();
                try {
                    if (iM47327c <= 0) {
                        C4276d4.this.m47072a(this.f53798c, this.f53796a, iM47327c, jM47329e, (Throwable) null);
                        this.f53802g.mo47088a(this.f53796a, iM47327c, null, null);
                        return;
                    }
                    if (iM47327c < 200 || iM47327c >= 400) {
                        this.f53802g.mo47088a(this.f53796a, iM47327c, null, null);
                        return;
                    }
                    b bVar = this.f53801f;
                    if (bVar != null) {
                        bVar.m47076a(jM47329e);
                    }
                    C4276d4.this.m47071a(this.f53798c, this.f53796a, iM47327c, jM47329e);
                    byte[] bArrM47328d = dVar.m47328d();
                    if (AbstractC5325yp.m54276f(C5018j.m51984m()) && (!this.f53800e || AbstractC5207vi.m53185b(bArrM47328d) != AbstractC5207vi.a.V2)) {
                        C4276d4.this.f53790a.m52079q().m51923a(bArrM47328d != null ? new String(dVar.m47328d(), Charset.forName(C16907C.UTF8_NAME)) : "", this.f53796a, this.f53797b.m52263b() != null ? this.f53797b.m52263b().toString() : "");
                    }
                    if (bArrM47328d == null) {
                        this.f53802g.mo47089a(this.f53796a, this.f53799d, iM47327c);
                        return;
                    }
                    String str = new String(dVar.m47328d(), Charset.forName(C16907C.UTF8_NAME));
                    b bVar2 = this.f53801f;
                    if (bVar2 != null) {
                        bVar2.m47078b(bArrM47328d.length);
                        if (this.f53797b.m52280r()) {
                            C4276d4.this.f53793d = new d(this.f53797b.m52268f(), bArrM47328d.length, jM47329e);
                        }
                    }
                    if (this.f53800e) {
                        String strM53187b = AbstractC5207vi.m53187b(bArrM47328d, C4276d4.this.f53790a.m52043a0(), C4276d4.this.f53790a);
                        if (strM53187b == null) {
                            HashMap map = new HashMap(2);
                            map.put("request", StringUtils.getHostAndPath(this.f53796a));
                            map.put(C13371cr.f99728n, str);
                            C4276d4.this.f53790a.m52096z().trackEvent("rdf", map);
                        }
                        str = strM53187b;
                    }
                    try {
                        this.f53802g.mo47089a(this.f53796a, C4276d4.this.m47067a(str, this.f53799d), iM47327c);
                    } catch (Throwable th) {
                        String str2 = "Unable to parse response from " + StringUtils.getHostAndPath(this.f53796a) + " because of " + th.getClass().getName() + " : " + th.getMessage();
                        C5030n unused = C4276d4.this.f53791b;
                        if (C5030n.m52216a()) {
                            C4276d4.this.f53791b.m52228a("ConnectionManager", str2, th);
                        }
                        C4276d4.this.f53790a.m51996C().m46810c(C4207ba.f53311n);
                        C4276d4.this.f53790a.m51997D().m49518a("ConnectionManager", "failedToParseResponse", th, CollectionUtils.hashMap("url", StringUtils.getHostAndPath(this.f53796a)));
                        this.f53802g.mo47088a(this.f53796a, AppLovinErrorCodes.INVALID_RESPONSE, str2, null);
                    }
                } catch (MalformedURLException e3) {
                    e = e3;
                    i3 = iM47327c;
                    if (this.f53799d != null) {
                        C4276d4.this.m47072a(this.f53798c, this.f53796a, i3, jM47329e, e);
                        this.f53802g.mo47088a(this.f53796a, -901, e.getMessage(), null);
                    } else {
                        C4276d4.this.m47071a(this.f53798c, this.f53796a, i3, jM47329e);
                        this.f53802g.mo47089a(this.f53796a, this.f53799d, -901);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    iM47063a = iM47327c;
                    if (((Boolean) C4276d4.this.f53790a.m52027a(C5097sj.f59030q)).booleanValue()) {
                        iM47063a = dVar.m47326b();
                    }
                    if (iM47063a == 0) {
                        iM47063a = C4276d4.this.m47063a(th);
                    }
                    int i4 = iM47063a;
                    try {
                        byte[] bArrM47330f = dVar.m47330f();
                        String str3 = new String(bArrM47330f);
                        if (bArrM47330f != null) {
                            if (this.f53800e) {
                                str3 = AbstractC5207vi.m53187b(bArrM47330f, C4276d4.this.f53790a.m52043a0(), C4276d4.this.f53790a);
                            }
                            objM47067a = C4276d4.this.m47067a(str3, this.f53799d);
                        }
                    } catch (Throwable unused2) {
                    }
                    C4276d4.this.m47072a(this.f53798c, this.f53796a, i4, jM47329e, th);
                    this.f53802g.mo47088a(this.f53796a, i4, th.getMessage(), objM47067a);
                }
            } catch (MalformedURLException e4) {
                e = e4;
                i3 = 0;
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.d4$d */
    /* JADX INFO: loaded from: classes9.dex */
    public static class d {

        /* JADX INFO: renamed from: a */
        private final long f53804a = System.currentTimeMillis();

        /* JADX INFO: renamed from: b */
        private final String f53805b;

        /* JADX INFO: renamed from: c */
        private final long f53806c;

        /* JADX INFO: renamed from: d */
        private final long f53807d;

        public d(String str, long j3, long j4) {
            this.f53805b = str;
            this.f53806c = j3;
            this.f53807d = j4;
        }

        /* JADX INFO: renamed from: a */
        public long m47083a() {
            return this.f53807d;
        }

        /* JADX INFO: renamed from: a */
        protected boolean m47084a(Object obj) {
            return obj instanceof d;
        }

        /* JADX INFO: renamed from: b */
        public long m47085b() {
            return this.f53806c;
        }

        /* JADX INFO: renamed from: c */
        public long m47086c() {
            return this.f53804a;
        }

        /* JADX INFO: renamed from: d */
        public String m47087d() {
            return this.f53805b;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (!dVar.m47084a(this) || m47086c() != dVar.m47086c() || m47085b() != dVar.m47085b() || m47083a() != dVar.m47083a()) {
                return false;
            }
            String strM47087d = m47087d();
            String strM47087d2 = dVar.m47087d();
            return strM47087d != null ? strM47087d.equals(strM47087d2) : strM47087d2 == null;
        }

        public int hashCode() {
            long jM47086c = m47086c();
            long jM47085b = m47085b();
            int i3 = ((((int) (jM47086c ^ (jM47086c >>> 32))) + 59) * 59) + ((int) (jM47085b ^ (jM47085b >>> 32)));
            long jM47083a = m47083a();
            String strM47087d = m47087d();
            return (((i3 * 59) + ((int) ((jM47083a >>> 32) ^ jM47083a))) * 59) + (strM47087d == null ? 43 : strM47087d.hashCode());
        }

        public String toString() {
            return "ConnectionManager.RequestMeasurement(timestampMillis=" + m47086c() + ", urlHostAndPathString=" + m47087d() + ", responseSizeBytes=" + m47085b() + ", connectionTimeMillis=" + m47083a() + ")";
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.d4$e */
    /* JADX INFO: loaded from: classes3.dex */
    public interface e {
        /* JADX INFO: renamed from: a */
        void mo47088a(String str, int i3, String str2, Object obj);

        /* JADX INFO: renamed from: a */
        void mo47089a(String str, Object obj, int i3);
    }

    public C4276d4(C5018j c5018j) {
        this.f53790a = c5018j;
        this.f53791b = c5018j.m52003I();
        C4288dg c4288dg = new C4288dg(c5018j);
        this.f53792c = c4288dg;
        c4288dg.m47292a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public int m47063a(Throwable th) {
        if (th instanceof UnknownHostException) {
            return -1009;
        }
        if (th instanceof SocketTimeoutException) {
            return -1001;
        }
        if (th instanceof IOException) {
            return -100;
        }
        return th instanceof JSONException ? -104 : -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public Object m47067a(String str, Object obj) {
        if (obj == null) {
            return str;
        }
        if (str != null && str.length() >= 3) {
            if (obj instanceof JSONObject) {
                return new JSONObject(str);
            }
            if (obj instanceof C4337es) {
                return C4374fs.m48136a(str, this.f53790a);
            }
            if (obj instanceof String) {
                return str;
            }
            if (C5030n.m52216a()) {
                this.f53791b.m52230b("ConnectionManager", "Failed to process response of type '" + obj.getClass().getName() + "'");
            }
        }
        return obj;
    }

    /* JADX INFO: renamed from: a */
    private String m47068a(String str) {
        return "#" + str.hashCode() + " \"" + StringUtils.getHostAndPath(str) + "\"";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m47071a(String str, String str2, int i3, long j3) {
        if (C5030n.m52216a()) {
            this.f53791b.m52231d("ConnectionManager", "Successful " + str + " returned " + i3 + " in " + (j3 / 1000.0f) + " s over " + AbstractC4313e4.m47474g(this.f53790a) + " to " + m47068a(str2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m47072a(String str, String str2, int i3, long j3, Throwable th) {
        if (C5030n.m52216a()) {
            this.f53791b.m52228a("ConnectionManager", "Failed " + str + " returned " + i3 + " in " + (j3 / 1000.0f) + " s over " + AbstractC4313e4.m47474g(this.f53790a) + " to " + m47068a(str2), th);
        }
    }

    /* JADX INFO: renamed from: a */
    public d m47074a() {
        return this.f53793d;
    }

    /* JADX WARN: Code duplicated, block: B:85:0x024d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x024f A[Catch: all -> 0x0175, TryCatch #1 {all -> 0x0175, blocks: (B:45:0x0129, B:47:0x0139, B:51:0x0165, B:50:0x0161, B:54:0x017a, B:57:0x019f, B:59:0x01bb, B:65:0x01dd, B:81:0x0235, B:84:0x0244, B:86:0x024f, B:67:0x01e1, B:70:0x01e9, B:76:0x0201, B:78:0x0207, B:79:0x0221, B:61:0x01ca, B:87:0x0252, B:89:0x0258, B:90:0x026c, B:72:0x01fa), top: B:107:0x0129, inners: #2 }] */
    /* JADX INFO: renamed from: a */
    public void m47075a(C5052a c5052a, b bVar, e eVar) {
        byte[] bytes;
        byte[] bArrM54242a;
        if (c5052a == null) {
            throw new IllegalArgumentException("No request specified");
        }
        String strM52268f = c5052a.m52268f();
        String strM52270h = c5052a.m52270h();
        if (strM52268f == null) {
            throw new IllegalArgumentException("No endpoint specified");
        }
        if (strM52270h == null) {
            throw new IllegalArgumentException("No method specified");
        }
        if (eVar == null) {
            throw new IllegalArgumentException("No callback specified");
        }
        if (!strM52268f.toLowerCase().startsWith("http")) {
            String str = "Requested postback submission to non HTTP endpoint " + strM52268f + "; skipping...";
            C5030n.m52223h("ConnectionManager", str);
            eVar.mo47088a(strM52268f, AppLovinErrorCodes.INVALID_URL, str, null);
            return;
        }
        if (((Boolean) this.f53790a.m52027a(C5097sj.f58880W2)).booleanValue() && !strM52268f.contains("https://")) {
            this.f53790a.m52003I();
            if (C5030n.m52216a()) {
                this.f53790a.m52003I().m52234k("ConnectionManager", "Plaintext HTTP operation requested; upgrading to HTTPS due to universal SSL setting...");
            }
            strM52268f = strM52268f.replace("http://", "https://");
        }
        HashMap map = new HashMap(2);
        boolean zM52275m = c5052a.m52275m();
        AbstractC5207vi.a aVarM53191a = ((Boolean) this.f53790a.m52027a(C5097sj.f58940e5)).booleanValue() ? AbstractC5207vi.a.m53191a(((Integer) this.f53790a.m52027a(C5097sj.f58917b5)).intValue()) : c5052a.m52267e();
        long jM54198a = AbstractC5325yp.m54198a(this.f53790a);
        if ((c5052a.m52271i() != null && !c5052a.m52271i().isEmpty()) || c5052a.m52265c() > 0) {
            Map mapM52271i = c5052a.m52271i();
            Boolean bool = (Boolean) this.f53790a.m52027a(C5097sj.f58986k3);
            if (mapM52271i != null && c5052a.m52265c() > 0) {
                mapM52271i.put("current_retry_attempt", String.valueOf(c5052a.m52265c()));
            }
            if (zM52275m) {
                String strM54210a = AbstractC5325yp.m54210a(mapM52271i, bool.booleanValue());
                String strM53186b = AbstractC5207vi.m53186b(strM54210a, jM54198a, aVarM53191a, this.f53790a.m52043a0(), this.f53790a);
                if (StringUtils.isValidString(strM54210a) && TextUtils.isEmpty(strM53186b)) {
                    map.put("query", strM54210a);
                }
                strM52268f = StringUtils.appendQueryParameter(strM52268f, TtmlNode.TAG_P, strM53186b);
            } else {
                strM52268f = StringUtils.appendQueryParameters(strM52268f, mapM52271i, bool.booleanValue());
            }
        }
        String str2 = strM52268f;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            Boolean boolEndsWith = StringUtils.endsWith(StringUtils.getHostAndPath(str2), f53789e);
            if (C5030n.m52216a()) {
                C5030n c5030n = this.f53791b;
                StringBuilder sb = new StringBuilder();
                sb.append("Sending ");
                sb.append(strM52270h);
                sb.append(" request to id=#");
                sb.append(str2.hashCode());
                sb.append(" \"");
                sb.append(boolEndsWith.booleanValue() ? str2 : StringUtils.getHostAndPath(str2));
                sb.append("\"...");
                c5030n.m52231d("ConnectionManager", sb.toString());
            }
            C4288dg.c.a aVarM47316a = new C4288dg.c.a().m47318a(str2).m47324b(strM52270h).m47320a(c5052a.m52269g()).m47316a(c5052a.m52274l());
            if (c5052a.m52263b() != null) {
                if (zM52275m) {
                    bytes = AbstractC5207vi.m53180a(c5052a.m52263b().toString(), jM54198a, aVarM53191a, this.f53790a.m52043a0(), this.f53790a);
                    if (bytes == null) {
                        map.put("body", c5052a.m52263b().toString());
                    }
                } else {
                    bytes = c5052a.m52263b().toString().getBytes(C16907C.UTF8_NAME);
                }
                byte[] bArr = bytes;
                if (!(zM52275m && aVarM53191a == AbstractC5207vi.a.V2) && c5052a.m52277o() && bArr != null && bArr.length > ((Integer) this.f53790a.m52027a(C5097sj.f59092x5)).intValue()) {
                    try {
                        bArrM54242a = AbstractC5325yp.m54242a(bArr);
                    } catch (Throwable th) {
                        if (C5030n.m52216a()) {
                            this.f53791b.m52228a("ConnectionManager", "Failed to gzip POST body for request " + m47068a(str2), th);
                        }
                        this.f53790a.m51997D().m49518a("ConnectionManager", "gzip", th, CollectionUtils.hashMap("url", StringUtils.getHostAndPath(str2)));
                        bArrM54242a = null;
                    }
                    aVarM47316a.m47319a("Content-Type", "application/json; charset=utf-8");
                    if (!c5052a.m52277o() && bArrM54242a != null) {
                        aVarM47316a.m47319a("Content-Encoding", "gzip");
                        aVarM47316a.m47322a(bArrM54242a);
                    } else if (bArr != null) {
                        aVarM47316a.m47322a(bArr);
                    }
                } else {
                    bArrM54242a = null;
                    aVarM47316a.m47319a("Content-Type", "application/json; charset=utf-8");
                    if (!c5052a.m52277o()) {
                        if (bArr != null) {
                            aVarM47316a.m47322a(bArr);
                        }
                    } else if (bArr != null) {
                        aVarM47316a.m47322a(bArr);
                    }
                }
                m47072a(strM52270h, str2, 0, SystemClock.elapsedRealtime() - jElapsedRealtime, th);
                eVar.mo47088a(str2, 0, th.getMessage(), null);
                return;
            }
            if (!map.isEmpty()) {
                map.put("request", StringUtils.getHostAndPath(str2));
                this.f53790a.m52096z().trackEvent("ref", map);
            }
            try {
                this.f53792c.m47293a(aVarM47316a.m47317a(new c(str2, c5052a, strM52270h, c5052a.m52266d(), zM52275m, bVar, eVar)).m47321a(this.f53790a.m52066i0().m52705c()).m47323a());
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
