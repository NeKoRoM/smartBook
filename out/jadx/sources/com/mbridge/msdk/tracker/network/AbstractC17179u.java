package com.mbridge.msdk.tracker.network;

import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import com.json.C13832nb;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.tracker.network.toolbox.C17169e;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.tracker.network.u */
/* JADX INFO: loaded from: classes9.dex */
public abstract class AbstractC17179u<T> implements Comparable<AbstractC17179u<T>> {

    /* JADX INFO: renamed from: a */
    private InterfaceC17147c f125664a;

    /* JADX INFO: renamed from: b */
    private String f125665b;

    /* JADX INFO: renamed from: c */
    private volatile C17161q f125666c;

    /* JADX INFO: renamed from: d */
    private long f125667d;

    /* JADX INFO: renamed from: e */
    private Map<String, String> f125668e;

    /* JADX INFO: renamed from: f */
    private final C17145ae.a f125669f;

    /* JADX INFO: renamed from: g */
    private int f125670g;

    /* JADX INFO: renamed from: h */
    private final String f125671h;

    /* JADX INFO: renamed from: i */
    private final int f125672i;

    /* JADX INFO: renamed from: j */
    private final String f125673j;

    /* JADX INFO: renamed from: k */
    private final int f125674k;

    /* JADX INFO: renamed from: l */
    private final Object f125675l;

    /* JADX INFO: renamed from: m */
    private C17181w.a f125676m;

    /* JADX INFO: renamed from: n */
    private Integer f125677n;

    /* JADX INFO: renamed from: o */
    private C17180v f125678o;

    /* JADX INFO: renamed from: p */
    private boolean f125679p;

    /* JADX INFO: renamed from: q */
    private boolean f125680q;

    /* JADX INFO: renamed from: r */
    private boolean f125681r;

    /* JADX INFO: renamed from: s */
    private boolean f125682s;

    /* JADX INFO: renamed from: t */
    private boolean f125683t;

    /* JADX INFO: renamed from: u */
    private InterfaceC17184z f125684u;

    /* JADX INFO: renamed from: v */
    private InterfaceC17146b.a f125685v;

    /* JADX INFO: renamed from: w */
    private a f125686w;

    /* JADX INFO: renamed from: x */
    private long f125687x;

    /* JADX INFO: renamed from: com.mbridge.msdk.tracker.network.u$a */
    /* JADX INFO: loaded from: classes11.dex */
    interface a {
        /* JADX INFO: renamed from: a */
        void m114793a(AbstractC17179u<?> abstractC17179u);

        /* JADX INFO: renamed from: a */
        void m114794a(AbstractC17179u<?> abstractC17179u, C17181w<?> c17181w);
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.tracker.network.u$b */
    /* JADX INFO: loaded from: classes12.dex */
    public enum b {
        LOW,
        NORMAL,
        HIGH,
        IMMEDIATE
    }

    public AbstractC17179u(int i3, String str) {
        this(i3, str, 0);
    }

    public AbstractC17179u(int i3, String str, int i4) {
        this(i3, str, i4, "un_known");
    }

    public AbstractC17179u(int i3, String str, int i4, String str2) {
        Uri uri;
        String host;
        this.f125669f = null;
        this.f125675l = new Object();
        int iHashCode = 0;
        this.f125679p = false;
        this.f125680q = false;
        this.f125681r = false;
        this.f125682s = false;
        this.f125683t = false;
        this.f125685v = null;
        this.f125687x = 0L;
        this.f125670g = i3;
        this.f125671h = str;
        this.f125672i = i4;
        this.f125673j = str2;
        this.f125684u = new C17149e();
        if (!TextUtils.isEmpty(str) && (uri = Uri.parse(str)) != null && (host = uri.getHost()) != null) {
            iHashCode = host.hashCode();
        }
        this.f125674k = iHashCode;
        this.f125667d = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: renamed from: a */
    private byte[] m114756a(Map<String, String> map, String str) {
        StringBuilder sb = new StringBuilder();
        try {
            int i3 = 0;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                i3++;
                if (entry.getKey() != null) {
                    sb.append(URLEncoder.encode(entry.getKey(), str));
                    sb.append(C13832nb.f102278T);
                    sb.append(URLEncoder.encode(entry.getValue() == null ? "" : entry.getValue(), str));
                    if (i3 <= map.size() - 1) {
                        sb.append('&');
                    }
                }
            }
            return sb.toString().getBytes(str);
        } catch (UnsupportedEncodingException e3) {
            throw new RuntimeException("Encoding not supported: " + str, e3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final AbstractC17179u<?> m114757a(C17180v c17180v) {
        this.f125678o = c17180v;
        return this;
    }

    /* JADX INFO: renamed from: a */
    protected abstract C17181w<T> mo113922a(C17162r c17162r);

    /* JADX INFO: renamed from: a */
    protected Map<String, String> mo113923a() {
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m114758a(int i3) {
        this.f125670g = i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m114759a(C17161q c17161q) {
        this.f125666c = c17161q;
    }

    /* JADX INFO: renamed from: a */
    public final void m114760a(C17181w.a aVar) {
        this.f125676m = aVar;
    }

    /* JADX INFO: renamed from: a */
    final void m114761a(C17181w<?> c17181w) {
        a aVar;
        synchronized (this.f125675l) {
            aVar = this.f125686w;
        }
        if (aVar != null) {
            aVar.m114794a(this, c17181w);
        }
    }

    /* JADX INFO: renamed from: a */
    protected abstract void mo113926a(T t2);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final AbstractC17179u<?> m114762b(boolean z2) {
        this.f125679p = z2;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC17184z mo113930b() {
        return this.f125684u;
    }

    /* JADX INFO: renamed from: b */
    final void m114763b(int i3) {
        C17180v c17180v = this.f125678o;
        if (c17180v != null) {
            c17180v.m114803a(this, i3);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m114764b(AbstractC17144ad abstractC17144ad) {
        C17181w.a aVar;
        synchronized (this.f125675l) {
            aVar = this.f125676m;
        }
        if (aVar != null) {
            aVar.mo113925a(abstractC17144ad);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public final AbstractC17179u<?> m114765c(int i3) {
        this.f125677n = Integer.valueOf(i3);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public final AbstractC17179u<?> m114766c(boolean z2) {
        this.f125682s = z2;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public Map<String, String> mo113933c() {
        return Collections.emptyMap();
    }

    /* JADX INFO: renamed from: c */
    final void m114767c(String str) {
        C17180v c17180v = this.f125678o;
        if (c17180v != null) {
            c17180v.m114804b(this);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m114768c(String str, String str2) {
        if (this.f125668e == null) {
            this.f125668e = new HashMap();
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            this.f125668e.put(str, str2);
        } catch (Exception unused) {
        }
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(Object obj) {
        AbstractC17179u abstractC17179u = (AbstractC17179u) obj;
        b bVarMo114771e = mo114771e();
        b bVarMo114771e2 = abstractC17179u.mo114771e();
        return bVarMo114771e == bVarMo114771e2 ? this.f125677n.intValue() - abstractC17179u.f125677n.intValue() : bVarMo114771e2.ordinal() - bVarMo114771e.ordinal();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public final AbstractC17179u<?> m114769d(boolean z2) {
        this.f125683t = z2;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final String m114770d(String str) {
        if (this.f125668e != null && !TextUtils.isEmpty(str)) {
            try {
                return this.f125668e.get(str);
            } catch (Exception unused) {
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: d */
    public boolean mo113934d() {
        return false;
    }

    /* JADX INFO: renamed from: e */
    public b mo114771e() {
        return b.NORMAL;
    }

    /* JADX INFO: renamed from: f */
    public final String m114772f() {
        return this.f125673j;
    }

    /* JADX INFO: renamed from: g */
    public final long m114773g() {
        return SystemClock.elapsedRealtime() - this.f125667d;
    }

    /* JADX INFO: renamed from: h */
    public final int m114774h() {
        return this.f125672i;
    }

    /* JADX INFO: renamed from: i */
    public final int m114775i() {
        return this.f125670g;
    }

    /* JADX INFO: renamed from: j */
    public final int m114776j() {
        return this.f125674k;
    }

    /* JADX INFO: renamed from: k */
    public final String m114777k() {
        return this.f125671h;
    }

    /* JADX INFO: renamed from: l */
    public final String m114778l() {
        if (!TextUtils.isEmpty(this.f125665b)) {
            return this.f125665b;
        }
        if (this.f125664a == null) {
            this.f125664a = new C17169e();
        }
        String strMo114665a = this.f125664a.mo114665a(this);
        this.f125665b = strMo114665a;
        return strMo114665a;
    }

    /* JADX INFO: renamed from: m */
    public final InterfaceC17146b.a m114779m() {
        return this.f125685v;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m114780n() {
        boolean z2;
        synchronized (this.f125675l) {
            z2 = this.f125680q;
        }
        return z2;
    }

    /* JADX INFO: renamed from: o */
    public final String m114781o() {
        return "application/x-www-form-urlencoded; charset=" + C16907C.UTF8_NAME;
    }

    /* JADX INFO: renamed from: p */
    public final byte[] m114782p() {
        Map<String, String> mapMo113923a = mo113923a();
        if (mapMo113923a == null || mapMo113923a.size() <= 0) {
            this.f125687x = 0L;
            return null;
        }
        byte[] bArrM114756a = m114756a(mapMo113923a, C16907C.UTF8_NAME);
        this.f125687x = bArrM114756a.length;
        return bArrM114756a;
    }

    /* JADX INFO: renamed from: q */
    public final long m114783q() {
        return this.f125687x;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m114784r() {
        return this.f125679p;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m114785s() {
        return this.f125682s;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m114786t() {
        return this.f125683t;
    }

    public String toString() {
        String str = "0x" + Integer.toHexString(this.f125674k);
        StringBuilder sb = new StringBuilder();
        sb.append(m114780n() ? "[X] " : "[ ] ");
        sb.append(this.f125671h);
        sb.append(" ");
        sb.append(str);
        sb.append(" ");
        sb.append(mo114771e());
        sb.append(" ");
        sb.append(this.f125677n);
        return sb.toString();
    }

    /* JADX INFO: renamed from: u */
    public final int m114787u() {
        InterfaceC17184z interfaceC17184zMo113930b = mo113930b();
        if (interfaceC17184zMo113930b == null) {
            return 30000;
        }
        return interfaceC17184zMo113930b.mo114666a();
    }

    /* JADX INFO: renamed from: v */
    public final long m114788v() {
        InterfaceC17184z interfaceC17184zMo113930b = mo113930b();
        if (interfaceC17184zMo113930b == null) {
            return 30000L;
        }
        long jMo114668b = interfaceC17184zMo113930b.mo114668b();
        if (jMo114668b < 0) {
            return 30000L;
        }
        return jMo114668b;
    }

    /* JADX INFO: renamed from: w */
    public final void m114789w() {
        synchronized (this.f125675l) {
            this.f125681r = true;
        }
    }

    /* JADX INFO: renamed from: x */
    public final boolean m114790x() {
        boolean z2;
        synchronized (this.f125675l) {
            z2 = this.f125681r;
        }
        return z2;
    }

    /* JADX INFO: renamed from: y */
    final void m114791y() {
        a aVar;
        synchronized (this.f125675l) {
            aVar = this.f125686w;
        }
        if (aVar != null) {
            aVar.m114793a(this);
        }
    }

    /* JADX INFO: renamed from: z */
    public final C17161q m114792z() {
        return this.f125666c;
    }
}
