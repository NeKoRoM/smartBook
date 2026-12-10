package com.yandex.metrica.impl.p356ob;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.p6 */
/* JADX INFO: loaded from: classes5.dex */
public class C20907p6 {

    /* JADX INFO: renamed from: a */
    private final C20635f4 f148367a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC21123x6 f148368b;

    /* JADX INFO: renamed from: c */
    private final C20961r6 f148369c;

    /* JADX INFO: renamed from: d */
    private long f148370d;

    /* JADX INFO: renamed from: e */
    private long f148371e;

    /* JADX INFO: renamed from: f */
    private AtomicLong f148372f;

    /* JADX INFO: renamed from: g */
    private boolean f148373g;

    /* JADX INFO: renamed from: h */
    private volatile a f148374h;

    /* JADX INFO: renamed from: i */
    private long f148375i;

    /* JADX INFO: renamed from: j */
    private long f148376j;

    /* JADX INFO: renamed from: k */
    private C20191Nm f148377k;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.p6$a */
    static class a {

        /* JADX INFO: renamed from: a */
        private final String f148378a;

        /* JADX INFO: renamed from: b */
        private final String f148379b;

        /* JADX INFO: renamed from: c */
        private final String f148380c;

        /* JADX INFO: renamed from: d */
        private final String f148381d;

        /* JADX INFO: renamed from: e */
        private final String f148382e;

        /* JADX INFO: renamed from: f */
        private final int f148383f;

        /* JADX INFO: renamed from: g */
        private final int f148384g;

        a(JSONObject jSONObject) {
            this.f148378a = jSONObject.optString("analyticsSdkVersionName", null);
            this.f148379b = jSONObject.optString("kitBuildNumber", null);
            this.f148380c = jSONObject.optString("appVer", null);
            this.f148381d = jSONObject.optString("appBuild", null);
            this.f148382e = jSONObject.optString("osVer", null);
            this.f148383f = jSONObject.optInt("osApiLev", -1);
            this.f148384g = jSONObject.optInt("attribution_id", 0);
        }

        /* JADX INFO: renamed from: a */
        boolean m132764a(C20756jh c20756jh) {
            c20756jh.getClass();
            return TextUtils.equals("5.0.0", this.f148378a) && TextUtils.equals("45001354", this.f148379b) && TextUtils.equals(c20756jh.m131962f(), this.f148380c) && TextUtils.equals(c20756jh.m131954b(), this.f148381d) && TextUtils.equals(c20756jh.m131972p(), this.f148382e) && this.f148383f == c20756jh.m131971o() && this.f148384g == c20756jh.m132316D();
        }

        public String toString() {
            return "SessionRequestParams{mKitVersionName='" + this.f148378a + "', mKitBuildNumber='" + this.f148379b + "', mAppVersion='" + this.f148380c + "', mAppBuild='" + this.f148381d + "', mOsVersion='" + this.f148382e + "', mApiLevel=" + this.f148383f + ", mAttributionId=" + this.f148384g + '}';
        }
    }

    C20907p6(C20635f4 c20635f4, InterfaceC21123x6 interfaceC21123x6, C20961r6 c20961r6, C20191Nm c20191Nm) {
        this.f148367a = c20635f4;
        this.f148368b = interfaceC21123x6;
        this.f148369c = c20961r6;
        this.f148377k = c20191Nm;
        m132752g();
    }

    /* JADX INFO: renamed from: a */
    private boolean m132751a() {
        if (this.f148374h == null) {
            synchronized (this) {
                if (this.f148374h == null) {
                    try {
                        String asString = this.f148367a.m132092i().m133024a(this.f148370d, this.f148369c.m132849a()).getAsString("report_request_parameters");
                        if (!TextUtils.isEmpty(asString)) {
                            this.f148374h = new a(new JSONObject(asString));
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        a aVar = this.f148374h;
        if (aVar != null) {
            return aVar.m132764a(this.f148367a.m132096m());
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    private void m132752g() {
        C20961r6 c20961r6 = this.f148369c;
        this.f148377k.getClass();
        this.f148371e = c20961r6.m132848a(SystemClock.elapsedRealtime());
        this.f148370d = this.f148369c.m132852c(-1L);
        this.f148372f = new AtomicLong(this.f148369c.m132851b(0L));
        this.f148373g = this.f148369c.m132850a(true);
        long jM132854e = this.f148369c.m132854e(0L);
        this.f148375i = jM132854e;
        this.f148376j = this.f148369c.m132853d(jM132854e - this.f148371e);
    }

    /* JADX INFO: renamed from: a */
    long m132753a(long j3) {
        InterfaceC21123x6 interfaceC21123x6 = this.f148368b;
        long seconds = TimeUnit.MILLISECONDS.toSeconds(j3 - this.f148371e);
        this.f148376j = seconds;
        ((C21150y6) interfaceC21123x6).m133418b(seconds);
        return this.f148376j;
    }

    /* JADX INFO: renamed from: a */
    public void m132754a(boolean z2) {
        if (this.f148373g != z2) {
            this.f148373g = z2;
            ((C21150y6) this.f148368b).m133416a(z2).m133419b();
        }
    }

    /* JADX INFO: renamed from: b */
    long m132755b() {
        return Math.max(this.f148375i - TimeUnit.MILLISECONDS.toSeconds(this.f148371e), this.f148376j);
    }

    /* JADX INFO: renamed from: b */
    boolean m132756b(long j3) {
        boolean z2 = this.f148370d >= 0;
        boolean zM132751a = m132751a();
        this.f148377k.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j4 = this.f148375i;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return z2 && zM132751a && !(((timeUnit.toSeconds(jElapsedRealtime) > j4 ? 1 : (timeUnit.toSeconds(jElapsedRealtime) == j4 ? 0 : -1)) < 0) || ((timeUnit.toSeconds(j3) - j4) > ((long) this.f148369c.m132847a(this.f148367a.m132096m().m132327O())) ? 1 : ((timeUnit.toSeconds(j3) - j4) == ((long) this.f148369c.m132847a(this.f148367a.m132096m().m132327O())) ? 0 : -1)) >= 0 || (timeUnit.toSeconds(j3 - this.f148371e) > C20988s6.f148610b ? 1 : (timeUnit.toSeconds(j3 - this.f148371e) == C20988s6.f148610b ? 0 : -1)) >= 0);
    }

    /* JADX INFO: renamed from: c */
    public long m132757c() {
        return this.f148370d;
    }

    /* JADX INFO: renamed from: c */
    void m132758c(long j3) {
        InterfaceC21123x6 interfaceC21123x6 = this.f148368b;
        long seconds = TimeUnit.MILLISECONDS.toSeconds(j3);
        this.f148375i = seconds;
        ((C21150y6) interfaceC21123x6).m133424e(seconds).m133419b();
    }

    /* JADX INFO: renamed from: d */
    long m132759d() {
        return this.f148376j;
    }

    /* JADX INFO: renamed from: e */
    long m132760e() {
        long andIncrement = this.f148372f.getAndIncrement();
        ((C21150y6) this.f148368b).m133420c(this.f148372f.get()).m133419b();
        return andIncrement;
    }

    /* JADX INFO: renamed from: f */
    protected EnumC21177z6 m132761f() {
        return this.f148369c.m132849a();
    }

    /* JADX INFO: renamed from: h */
    boolean m132762h() {
        return this.f148373g && this.f148370d > 0;
    }

    /* JADX INFO: renamed from: i */
    synchronized void m132763i() {
        ((C21150y6) this.f148368b).m133417a();
        this.f148374h = null;
    }

    public String toString() {
        return "Session{mId=" + this.f148370d + ", mInitTime=" + this.f148371e + ", mCurrentReportId=" + this.f148372f + ", mSessionRequestParams=" + this.f148374h + ", mSleepStartSeconds=" + this.f148375i + '}';
    }
}
