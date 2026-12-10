package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.collections.CollectionsKt;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Gj */
/* JADX INFO: loaded from: classes9.dex */
public final class C23497Gj {

    /* JADX INFO: renamed from: a */
    public final C24123g5 f163286a;

    /* JADX INFO: renamed from: b */
    public final C23904Xj f163287b;

    /* JADX INFO: renamed from: c */
    public final C23569Jj f163288c;

    /* JADX INFO: renamed from: d */
    public long f163289d;

    /* JADX INFO: renamed from: e */
    public long f163290e;

    /* JADX INFO: renamed from: f */
    public AtomicLong f163291f;

    /* JADX INFO: renamed from: g */
    public boolean f163292g;

    /* JADX INFO: renamed from: h */
    public volatile C23856Vj f163293h;

    /* JADX INFO: renamed from: i */
    public long f163294i;

    /* JADX INFO: renamed from: j */
    public long f163295j;

    /* JADX INFO: renamed from: k */
    public final SystemTimeProvider f163296k;

    public C23497Gj(C24123g5 c24123g5, C23904Xj c23904Xj, C23569Jj c23569Jj, SystemTimeProvider systemTimeProvider) {
        this.f163286a = c24123g5;
        this.f163287b = c23904Xj;
        this.f163288c = c23569Jj;
        this.f163296k = systemTimeProvider;
        m144202a();
    }

    /* JADX INFO: renamed from: a */
    public final void m144202a() {
        C23569Jj c23569Jj = this.f163288c;
        long jElapsedRealtime = this.f163296k.elapsedRealtime();
        Long l2 = c23569Jj.f163466c;
        if (l2 != null) {
            jElapsedRealtime = l2.longValue();
        }
        this.f163290e = jElapsedRealtime;
        Long l3 = this.f163288c.f163465b;
        this.f163289d = l3 == null ? -1L : l3.longValue();
        Long l4 = this.f163288c.f163468e;
        this.f163291f = new AtomicLong(l4 == null ? 0L : l4.longValue());
        Boolean bool = this.f163288c.f163469f;
        this.f163292g = bool == null ? true : bool.booleanValue();
        Long l5 = this.f163288c.f163470g;
        long jLongValue = l5 != null ? l5.longValue() : 0L;
        this.f163294i = jLongValue;
        C23569Jj c23569Jj2 = this.f163288c;
        long jLongValue2 = jLongValue - this.f163290e;
        Long l6 = c23569Jj2.f163471h;
        if (l6 != null) {
            jLongValue2 = l6.longValue();
        }
        this.f163295j = jLongValue2;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0134  */
    /* JADX INFO: renamed from: a */
    public final boolean m144203a(long j3) {
        boolean z2;
        boolean z3;
        boolean z4 = this.f163289d >= 0;
        if (this.f163293h == null) {
            synchronized (this) {
                if (this.f163293h == null) {
                    try {
                        String asString = this.f163286a.f164842f.m144335a(this.f163289d, this.f163288c.f163464a).getAsString("report_request_parameters");
                        if (!TextUtils.isEmpty(asString)) {
                            this.f163293h = new C23856Vj(new JSONObject(asString));
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        C23856Vj c23856Vj = this.f163293h;
        if (c23856Vj != null) {
            C23446Eg c23446Eg = (C23446Eg) this.f163286a.f164848l.m145868a();
            List listQ = CollectionsKt.m151045q(Boolean.valueOf(TextUtils.equals(c23446Eg.getAnalyticsSdkVersionName(), c23856Vj.f163965a)), Boolean.valueOf(TextUtils.equals(c23446Eg.getAnalyticsSdkBuildNumber(), c23856Vj.f163966b)), Boolean.valueOf(TextUtils.equals(c23446Eg.getAppVersion(), c23856Vj.f163967c)), Boolean.valueOf(TextUtils.equals(c23446Eg.getAppBuildNumber(), c23856Vj.f163968d)), Boolean.valueOf(TextUtils.equals(c23446Eg.getOsVersion(), c23856Vj.f163969e)), Boolean.valueOf(c23856Vj.f163970f == c23446Eg.getOsApiLevel()), Boolean.valueOf(c23856Vj.f163971g == c23446Eg.f163192s));
            if (!(listQ instanceof Collection) || !listQ.isEmpty()) {
                Iterator it = listQ.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (!((Boolean) it.next()).booleanValue()) {
                            z2 = false;
                        }
                    }
                }
            }
            z2 = true;
        } else {
            z2 = false;
        }
        long jElapsedRealtime = this.f163296k.elapsedRealtime();
        long j4 = this.f163294i;
        boolean z5 = jElapsedRealtime < j4;
        long j5 = j3 - j4;
        long j6 = j3 - this.f163290e;
        if (z5) {
            z3 = true;
        } else {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            C23569Jj c23569Jj = this.f163288c;
            int iIntValue = ((C23446Eg) this.f163286a.f164848l.m145868a()).f163180g;
            Integer num = c23569Jj.f163467d;
            if (num != null) {
                iIntValue = num.intValue();
            }
            if (j5 >= timeUnit.toMillis(iIntValue) || j6 >= timeUnit.toMillis(AbstractC23593Kj.f163503a)) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        return z4 && z2 && !z3;
    }

    public final String toString() {
        return "Session{id=" + this.f163289d + ", creationTime=" + this.f163290e + ", currentReportId=" + this.f163291f + ", sessionRequestParams=" + this.f163293h + ", sleepStart=" + this.f163294i + '}';
    }
}
