package com.apm.insight.p022b;

import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.apm.insight.runtime.C4017g;
import com.apm.insight.runtime.C4031u;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.List;
import okhttp3.internal.http2.Settings;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.apm.insight.b.h */
/* JADX INFO: loaded from: classes8.dex */
public class C3910h {

    /* JADX INFO: renamed from: b */
    public static boolean f51936b = false;

    /* JADX INFO: renamed from: t */
    private static int f51937t = 2;

    /* JADX INFO: renamed from: a */
    c f51938a;

    /* JADX INFO: renamed from: c */
    private int f51939c;

    /* JADX INFO: renamed from: d */
    private volatile int f51940d;

    /* JADX INFO: renamed from: e */
    private int f51941e;

    /* JADX INFO: renamed from: f */
    private int f51942f;

    /* JADX INFO: renamed from: g */
    private f f51943g;

    /* JADX INFO: renamed from: h */
    private b f51944h;

    /* JADX INFO: renamed from: i */
    private long f51945i;

    /* JADX INFO: renamed from: j */
    private long f51946j;

    /* JADX INFO: renamed from: k */
    private int f51947k;

    /* JADX INFO: renamed from: l */
    private long f51948l;

    /* JADX INFO: renamed from: m */
    private String f51949m;

    /* JADX INFO: renamed from: n */
    private String f51950n;

    /* JADX INFO: renamed from: o */
    private AbstractC3907e f51951o;

    /* JADX INFO: renamed from: p */
    private volatile boolean f51952p;

    /* JADX INFO: renamed from: q */
    private boolean f51953q;

    /* JADX INFO: renamed from: r */
    private final C4031u f51954r;

    /* JADX INFO: renamed from: s */
    private volatile boolean f51955s;

    /* JADX INFO: renamed from: u */
    private Runnable f51956u;

    /* JADX INFO: renamed from: com.apm.insight.b.h$a */
    /* JADX INFO: loaded from: classes9.dex */
    private static class a {

        /* JADX INFO: renamed from: a */
        long f51965a;

        /* JADX INFO: renamed from: b */
        long f51966b;

        /* JADX INFO: renamed from: c */
        long f51967c;

        /* JADX INFO: renamed from: d */
        boolean f51968d;

        /* JADX INFO: renamed from: e */
        int f51969e;

        /* JADX INFO: renamed from: f */
        StackTraceElement[] f51970f;

        private a() {
        }

        /* JADX INFO: renamed from: a */
        void m44504a() {
            this.f51965a = -1L;
            this.f51966b = -1L;
            this.f51967c = -1L;
            this.f51969e = -1;
            this.f51970f = null;
        }
    }

    /* JADX INFO: renamed from: com.apm.insight.b.h$b */
    /* JADX INFO: loaded from: classes5.dex */
    private static class b {

        /* JADX INFO: renamed from: a */
        final int f51971a;

        /* JADX INFO: renamed from: b */
        a f51972b;

        /* JADX INFO: renamed from: c */
        final List<a> f51973c;

        /* JADX INFO: renamed from: d */
        private int f51974d = 0;

        public b(int i3) {
            this.f51971a = i3;
            this.f51973c = new ArrayList(i3);
        }

        /* JADX INFO: renamed from: a */
        a m44505a() {
            a aVar = this.f51972b;
            if (aVar == null) {
                return new a();
            }
            this.f51972b = null;
            return aVar;
        }

        /* JADX INFO: renamed from: a */
        void m44506a(a aVar) {
            int size;
            int size2 = this.f51973c.size();
            int i3 = this.f51971a;
            if (size2 < i3) {
                this.f51973c.add(aVar);
                size = this.f51973c.size();
            } else {
                int i4 = this.f51974d % i3;
                this.f51974d = i4;
                a aVar2 = this.f51973c.set(i4, aVar);
                aVar2.m44504a();
                this.f51972b = aVar2;
                size = this.f51974d + 1;
            }
            this.f51974d = size;
        }
    }

    /* JADX INFO: renamed from: com.apm.insight.b.h$c */
    /* JADX INFO: loaded from: classes.dex */
    public interface c {
    }

    /* JADX INFO: renamed from: com.apm.insight.b.h$d */
    /* JADX INFO: loaded from: classes2.dex */
    public static class d {

        /* JADX INFO: renamed from: a */
        long f51975a;

        /* JADX INFO: renamed from: b */
        long f51976b;

        /* JADX INFO: renamed from: c */
        long f51977c;

        /* JADX INFO: renamed from: d */
        long f51978d;

        /* JADX INFO: renamed from: e */
        long f51979e;
    }

    /* JADX INFO: renamed from: com.apm.insight.b.h$e */
    /* JADX INFO: loaded from: classes2.dex */
    public static class e {

        /* JADX INFO: renamed from: a */
        public long f51980a;

        /* JADX INFO: renamed from: b */
        long f51981b;

        /* JADX INFO: renamed from: c */
        long f51982c;

        /* JADX INFO: renamed from: d */
        int f51983d;

        /* JADX INFO: renamed from: e */
        int f51984e;

        /* JADX INFO: renamed from: f */
        long f51985f;

        /* JADX INFO: renamed from: g */
        long f51986g;

        /* JADX INFO: renamed from: h */
        String f51987h;

        /* JADX INFO: renamed from: i */
        public String f51988i;

        /* JADX INFO: renamed from: j */
        String f51989j;

        /* JADX INFO: renamed from: k */
        d f51990k;

        /* JADX INFO: renamed from: a */
        private void m44507a(JSONObject jSONObject) throws JSONException {
            jSONObject.put("block_uuid", this.f51989j);
            jSONObject.put("sblock_uuid", this.f51989j);
            jSONObject.put("belong_frame", this.f51990k != null);
            d dVar = this.f51990k;
            if (dVar != null) {
                jSONObject.put("vsyncDelayTime", this.f51982c - (dVar.f51975a / 1000000));
                jSONObject.put("doFrameTime", (this.f51990k.f51976b / 1000000) - this.f51982c);
                d dVar2 = this.f51990k;
                jSONObject.put("inputHandlingTime", (dVar2.f51977c / 1000000) - (dVar2.f51976b / 1000000));
                d dVar3 = this.f51990k;
                jSONObject.put("animationsTime", (dVar3.f51978d / 1000000) - (dVar3.f51977c / 1000000));
                d dVar4 = this.f51990k;
                jSONObject.put("performTraversalsTime", (dVar4.f51979e / 1000000) - (dVar4.f51978d / 1000000));
                jSONObject.put("drawTime", this.f51981b - (this.f51990k.f51979e / 1000000));
            }
        }

        /* JADX INFO: renamed from: a */
        public JSONObject m44508a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, C3910h.m44485a(this.f51987h));
                jSONObject.put("cpuDuration", this.f51986g);
                jSONObject.put(IronSourceConstants.EVENTS_DURATION, this.f51985f);
                jSONObject.put("type", this.f51983d);
                jSONObject.put("count", this.f51984e);
                jSONObject.put("messageCount", this.f51984e);
                jSONObject.put("lastDuration", this.f51981b - this.f51982c);
                jSONObject.put("start", this.f51980a);
                jSONObject.put(TtmlNode.END, this.f51981b);
                m44507a(jSONObject);
            } catch (JSONException e3) {
                e3.printStackTrace();
            }
            return jSONObject;
        }

        /* JADX INFO: renamed from: b */
        void m44509b() {
            this.f51983d = -1;
            this.f51984e = -1;
            this.f51985f = -1L;
            this.f51987h = null;
            this.f51989j = null;
            this.f51990k = null;
            this.f51988i = null;
        }
    }

    /* JADX INFO: renamed from: com.apm.insight.b.h$f */
    /* JADX INFO: loaded from: classes9.dex */
    private static class f {

        /* JADX INFO: renamed from: a */
        int f51991a;

        /* JADX INFO: renamed from: b */
        int f51992b;

        /* JADX INFO: renamed from: c */
        e f51993c;

        /* JADX INFO: renamed from: d */
        List<e> f51994d = new ArrayList();

        f(int i3) {
            this.f51991a = i3;
        }

        /* JADX INFO: renamed from: a */
        e m44510a(int i3) {
            e eVar = this.f51993c;
            if (eVar != null) {
                eVar.f51983d = i3;
                this.f51993c = null;
                return eVar;
            }
            e eVar2 = new e();
            eVar2.f51983d = i3;
            return eVar2;
        }

        /* JADX INFO: renamed from: a */
        List<e> m44511a() {
            ArrayList arrayList = new ArrayList();
            int i3 = 0;
            if (this.f51994d.size() == this.f51991a) {
                for (int i4 = this.f51992b; i4 < this.f51994d.size(); i4++) {
                    arrayList.add(this.f51994d.get(i4));
                }
                while (i3 < this.f51992b - 1) {
                    arrayList.add(this.f51994d.get(i3));
                    i3++;
                }
            } else {
                while (i3 < this.f51994d.size()) {
                    arrayList.add(this.f51994d.get(i3));
                    i3++;
                }
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: a */
        void m44512a(e eVar) {
            int size;
            int size2 = this.f51994d.size();
            int i3 = this.f51991a;
            if (size2 < i3) {
                this.f51994d.add(eVar);
                size = this.f51994d.size();
            } else {
                int i4 = this.f51992b % i3;
                this.f51992b = i4;
                e eVar2 = this.f51994d.set(i4, eVar);
                eVar2.m44509b();
                this.f51993c = eVar2;
                size = this.f51992b + 1;
            }
            this.f51992b = size;
        }
    }

    public C3910h(int i3) {
        this(i3, false);
    }

    public C3910h(int i3, boolean z2) {
        this.f51939c = 0;
        this.f51940d = 0;
        this.f51941e = 100;
        this.f51942f = 200;
        this.f51945i = -1L;
        this.f51946j = -1L;
        this.f51947k = -1;
        this.f51948l = -1L;
        this.f51952p = false;
        this.f51953q = false;
        this.f51955s = false;
        this.f51956u = new Runnable() { // from class: com.apm.insight.b.h.2

            /* JADX INFO: renamed from: c */
            private long f51960c;

            /* JADX INFO: renamed from: b */
            private long f51959b = 0;

            /* JADX INFO: renamed from: d */
            private int f51961d = -1;

            /* JADX INFO: renamed from: e */
            private int f51962e = 0;

            /* JADX INFO: renamed from: f */
            private int f51963f = 0;

            @Override // java.lang.Runnable
            public void run() {
                long jUptimeMillis = SystemClock.uptimeMillis();
                a aVarM44505a = C3910h.this.f51944h.m44505a();
                if (this.f51961d == C3910h.this.f51940d) {
                    this.f51962e++;
                } else {
                    this.f51962e = 0;
                    this.f51963f = 0;
                    this.f51960c = jUptimeMillis;
                }
                this.f51961d = C3910h.this.f51940d;
                int i4 = this.f51962e;
                if (i4 > 0 && i4 - this.f51963f >= C3910h.f51937t && this.f51959b != 0 && jUptimeMillis - this.f51960c > 700 && C3910h.this.f51955s) {
                    aVarM44505a.f51970f = Looper.getMainLooper().getThread().getStackTrace();
                    this.f51963f = this.f51962e;
                }
                aVarM44505a.f51968d = C3910h.this.f51955s;
                aVarM44505a.f51967c = (jUptimeMillis - this.f51959b) - 300;
                aVarM44505a.f51965a = jUptimeMillis;
                long jUptimeMillis2 = SystemClock.uptimeMillis();
                this.f51959b = jUptimeMillis2;
                aVarM44505a.f51966b = jUptimeMillis2 - jUptimeMillis;
                aVarM44505a.f51969e = C3910h.this.f51940d;
                C3910h.this.f51954r.m45467a(C3910h.this.f51956u, 300L);
                C3910h.this.f51944h.m44506a(aVarM44505a);
            }
        };
        this.f51938a = new c() { // from class: com.apm.insight.b.h.1
        };
        if (!z2 && !f51936b) {
            this.f51954r = null;
            return;
        }
        C4031u c4031u = new C4031u("looper_monitor");
        this.f51954r = c4031u;
        c4031u.m45468b();
        this.f51944h = new b(300);
        c4031u.m45467a(this.f51956u, 300L);
    }

    /* JADX INFO: renamed from: a */
    private static long m44482a(int i3) {
        if (i3 < 0) {
            return 0L;
        }
        try {
            return C4017g.m45338a(i3);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m44485a(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return "unknown message";
        }
        try {
            String[] strArrSplit = str.split(StringUtils.PROCESS_POSTFIX_DELIMITER);
            String str3 = strArrSplit.length == 2 ? strArrSplit[1] : "";
            if (str.contains("{") && str.contains("}")) {
                str2 = str.split("\\{")[0];
                try {
                    str = str2 + str.split("\\}")[1];
                } catch (Throwable unused) {
                    return str2;
                }
            } else {
                str2 = str;
            }
            if (str.contains("@")) {
                String[] strArrSplit2 = str.split("@");
                if (strArrSplit2.length > 1) {
                    str = strArrSplit2[0];
                }
            }
            if (str.contains("(") && str.contains(")") && !str.endsWith(" null")) {
                String[] strArrSplit3 = str.split("\\(");
                if (strArrSplit3.length > 1) {
                    str = strArrSplit3[1];
                }
                str = str.replace(")", "");
            }
            if (str.startsWith(" ")) {
                str = str.replace(" ", "");
            }
            return str + str3;
        } catch (Throwable unused2) {
            return str;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m44486a(int i3, long j3, String str) {
        m44487a(i3, j3, str, true);
    }

    /* JADX INFO: renamed from: a */
    private void m44487a(int i3, long j3, String str, boolean z2) {
        this.f51953q = true;
        e eVarM44510a = this.f51943g.m44510a(i3);
        eVarM44510a.f51985f = j3 - this.f51945i;
        if (z2) {
            long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
            eVarM44510a.f51986g = jCurrentThreadTimeMillis - this.f51948l;
            this.f51948l = jCurrentThreadTimeMillis;
        } else {
            eVarM44510a.f51986g = -1L;
        }
        eVarM44510a.f51984e = this.f51939c;
        eVarM44510a.f51987h = str;
        eVarM44510a.f51988i = this.f51949m;
        eVarM44510a.f51980a = this.f51945i;
        eVarM44510a.f51981b = j3;
        eVarM44510a.f51982c = this.f51946j;
        this.f51943g.m44512a(eVarM44510a);
        this.f51939c = 0;
        this.f51945i = j3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m44489a(boolean z2, long j3) {
        C3910h c3910h;
        String str;
        boolean z3;
        int i3;
        int i4 = this.f51940d + 1;
        this.f51940d = i4;
        this.f51940d = i4 & Settings.DEFAULT_INITIAL_WINDOW_SIZE;
        this.f51953q = false;
        if (this.f51945i < 0) {
            this.f51945i = j3;
        }
        if (this.f51946j < 0) {
            this.f51946j = j3;
        }
        if (this.f51947k < 0) {
            this.f51947k = Process.myTid();
            this.f51948l = SystemClock.currentThreadTimeMillis();
        }
        long j4 = j3 - this.f51945i;
        int i5 = this.f51942f;
        if (j4 > i5) {
            long j5 = this.f51946j;
            if (j3 - j5 > i5) {
                if (!z2) {
                    if (this.f51939c == 0) {
                        str = this.f51950n;
                        z3 = true;
                        i3 = 8;
                    } else {
                        c3910h = this;
                        c3910h.m44487a(9, j5, this.f51949m, false);
                        str = this.f51950n;
                        z3 = true;
                        i3 = 8;
                    }
                    c3910h.m44487a(i3, j3, str, z3);
                } else if (this.f51939c == 0) {
                    m44486a(1, j3, "no message running");
                } else {
                    m44486a(9, j5, this.f51949m);
                    str = "no message running";
                    z3 = false;
                    i3 = 1;
                }
                c3910h = this;
                c3910h.m44487a(i3, j3, str, z3);
            } else {
                m44486a(9, j3, this.f51950n);
            }
        }
        this.f51946j = j3;
    }

    /* JADX INFO: renamed from: e */
    private void m44497e() {
        this.f51941e = 100;
        this.f51942f = 300;
    }

    /* JADX INFO: renamed from: f */
    static /* synthetic */ int m44498f(C3910h c3910h) {
        int i3 = c3910h.f51939c;
        c3910h.f51939c = i3 + 1;
        return i3;
    }

    /* JADX INFO: renamed from: a */
    public e m44500a(long j3) {
        e eVar = new e();
        eVar.f51987h = this.f51950n;
        eVar.f51988i = this.f51949m;
        eVar.f51985f = j3 - this.f51946j;
        eVar.f51986g = m44482a(this.f51947k) - this.f51948l;
        eVar.f51984e = this.f51939c;
        return eVar;
    }

    /* JADX INFO: renamed from: a */
    public void m44501a() {
        if (this.f51952p) {
            return;
        }
        this.f51952p = true;
        m44497e();
        this.f51943g = new f(this.f51941e);
        this.f51951o = new AbstractC3907e() { // from class: com.apm.insight.b.h.3
            @Override // com.apm.insight.p022b.AbstractC3907e
            /* JADX INFO: renamed from: a */
            public void mo44471a(String str) {
                C3910h.this.f51955s = true;
                C3910h.this.f51950n = str;
                super.mo44471a(str);
                C3910h.this.m44489a(true, AbstractC3907e.f51927a);
            }

            @Override // com.apm.insight.p022b.AbstractC3907e
            /* JADX INFO: renamed from: a */
            public boolean mo44472a() {
                return true;
            }

            @Override // com.apm.insight.p022b.AbstractC3907e
            /* JADX INFO: renamed from: b */
            public void mo44473b(String str) {
                super.mo44473b(str);
                C3910h.m44498f(C3910h.this);
                C3910h.this.m44489a(false, AbstractC3907e.f51927a);
                C3910h c3910h = C3910h.this;
                c3910h.f51949m = c3910h.f51950n;
                C3910h.this.f51950n = "no message running";
                C3910h.this.f51955s = false;
            }
        };
        C3911i.m44513a();
        C3911i.m44514a(this.f51951o);
        C3913k.m44524a(C3913k.m44525a());
    }

    /* JADX INFO: renamed from: b */
    void m44502b() {
        m44501a();
    }

    /* JADX INFO: renamed from: c */
    public JSONArray m44503c() {
        JSONArray jSONArray = new JSONArray();
        try {
            List<e> listM44511a = this.f51943g.m44511a();
            if (listM44511a == null) {
                return jSONArray;
            }
            int i3 = 0;
            for (e eVar : listM44511a) {
                if (eVar != null) {
                    i3++;
                    jSONArray.put(eVar.m44508a().put("id", i3));
                }
            }
        } catch (Throwable unused) {
        }
        return jSONArray;
    }
}
