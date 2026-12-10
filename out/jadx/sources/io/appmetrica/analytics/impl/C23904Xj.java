package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Xj */
/* JADX INFO: loaded from: classes4.dex */
public final class C23904Xj {

    /* JADX INFO: renamed from: d */
    public static final String f164151d = "SESSION_SLEEP_START";

    /* JADX INFO: renamed from: e */
    public static final String f164152e = "SESSION_LAST_EVENT_OFFSET";

    /* JADX INFO: renamed from: f */
    public static final String f164153f = "SESSION_ID";

    /* JADX INFO: renamed from: g */
    public static final String f164154g = "SESSION_COUNTER_ID";

    /* JADX INFO: renamed from: h */
    public static final String f164155h = "SESSION_INIT_TIME";

    /* JADX INFO: renamed from: i */
    public static final String f164156i = "SESSION_IS_ALIVE_REPORT_NEEDED";

    /* JADX INFO: renamed from: a */
    public final String f164157a;

    /* JADX INFO: renamed from: b */
    @NonNull
    protected final C24317ne f164158b;

    /* JADX INFO: renamed from: c */
    public C23968ab f164159c;

    public C23904Xj(@NonNull C24317ne c24317ne, @NonNull String str) {
        this.f164158b = c24317ne;
        this.f164157a = str;
        C23968ab c23968ab = new C23968ab();
        try {
            String strM145584h = c24317ne.m145584h(str);
            if (!TextUtils.isEmpty(strM145584h)) {
                c23968ab = new C23968ab(strM145584h);
            }
        } catch (Throwable unused) {
        }
        this.f164159c = c23968ab;
    }

    /* JADX INFO: renamed from: a */
    public final C23904Xj m144734a(long j3) {
        m144737a(f164155h, Long.valueOf(j3));
        return this;
    }

    /* JADX INFO: renamed from: a */
    public final C23904Xj m144735a(boolean z2) {
        m144737a(f164156i, Boolean.valueOf(z2));
        return this;
    }

    /* JADX INFO: renamed from: a */
    public final void m144736a() {
        this.f164159c = new C23968ab();
        m144739b();
    }

    /* JADX INFO: renamed from: a */
    public final void m144737a(String str, Object obj) {
        try {
            this.f164159c.put(str, obj);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public final C23904Xj m144738b(long j3) {
        m144737a(f164152e, Long.valueOf(j3));
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final void m144739b() {
        this.f164158b.m145579e(this.f164157a, this.f164159c.toString());
        this.f164158b.m145629b();
    }

    /* JADX INFO: renamed from: c */
    public final C23904Xj m144740c(long j3) {
        m144737a(f164154g, Long.valueOf(j3));
        return this;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final Long m144741c() {
        return this.f164159c.m144870a(f164155h);
    }

    /* JADX INFO: renamed from: d */
    public final C23904Xj m144742d(long j3) {
        m144737a(f164153f, Long.valueOf(j3));
        return this;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final Long m144743d() {
        return this.f164159c.m144870a(f164152e);
    }

    /* JADX INFO: renamed from: e */
    public final C23904Xj m144744e(long j3) {
        m144737a(f164151d, Long.valueOf(j3));
        return this;
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public final Long m144745e() {
        return this.f164159c.m144870a(f164154g);
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public final Long m144746f() {
        return this.f164159c.m144870a(f164153f);
    }

    @Nullable
    /* JADX INFO: renamed from: g */
    public final Long m144747g() {
        return this.f164159c.m144870a(f164151d);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m144748h() {
        return this.f164159c.length() > 0;
    }

    @Nullable
    /* JADX INFO: renamed from: i */
    public final Boolean m144749i() {
        C23968ab c23968ab = this.f164159c;
        c23968ab.getClass();
        try {
            return Boolean.valueOf(c23968ab.getBoolean(f164156i));
        } catch (Throwable unused) {
            return null;
        }
    }
}
