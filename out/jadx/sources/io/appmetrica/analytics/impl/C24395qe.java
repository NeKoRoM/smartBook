package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Set;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.qe */
/* JADX INFO: loaded from: classes11.dex */
public final class C24395qe extends AbstractC23997bd implements InterfaceC24586xn {

    /* JADX INFO: renamed from: d */
    public static final C24369pe f165581d = new C24369pe("LOCATION_TRACKING_ENABLED", null);

    /* JADX INFO: renamed from: e */
    public static final C24369pe f165582e = new C24369pe("PREF_KEY_OFFSET", null);

    /* JADX INFO: renamed from: f */
    public static final C24369pe f165583f = new C24369pe("UNCHECKED_TIME", null);

    /* JADX INFO: renamed from: g */
    public static final C24369pe f165584g = new C24369pe("STATISTICS_RESTRICTED_IN_MAIN", null);

    /* JADX INFO: renamed from: h */
    public static final C24369pe f165585h = new C24369pe("LAST_IDENTITY_LIGHT_SEND_TIME", null);

    /* JADX INFO: renamed from: i */
    public static final C24369pe f165586i = new C24369pe("NEXT_REPORT_SEND_ATTEMPT_NUMBER", null);

    /* JADX INFO: renamed from: j */
    public static final C24369pe f165587j = new C24369pe("NEXT_LOCATION_SEND_ATTEMPT_NUMBER", null);

    /* JADX INFO: renamed from: k */
    public static final C24369pe f165588k = new C24369pe("NEXT_STARTUP_SEND_ATTEMPT_NUMBER", null);

    /* JADX INFO: renamed from: l */
    public static final C24369pe f165589l = new C24369pe("LAST_REPORT_SEND_ATTEMPT_TIME", null);

    /* JADX INFO: renamed from: m */
    public static final C24369pe f165590m = new C24369pe("LAST_LOCATION_SEND_ATTEMPT_TIME", null);

    /* JADX INFO: renamed from: n */
    public static final C24369pe f165591n = new C24369pe("LAST_STARTUP_SEND_ATTEMPT_TIME", null);

    /* JADX INFO: renamed from: o */
    public static final C24369pe f165592o = new C24369pe("SATELLITE_PRELOAD_INFO_CHECKED", null);

    /* JADX INFO: renamed from: p */
    public static final C24369pe f165593p = new C24369pe("SATELLITE_CLIDS_CHECKED", null);

    /* JADX INFO: renamed from: q */
    public static final C24369pe f165594q = new C24369pe("VITAL_DATA", null);

    /* JADX INFO: renamed from: r */
    public static final C24369pe f165595r = new C24369pe("LAST_KOTLIN_VERSION_SEND_TIME", null);

    public C24395qe(InterfaceC23440Ea interfaceC23440Ea) {
        super(interfaceC23440Ea);
    }

    /* JADX INFO: renamed from: a */
    public final int m145713a(@NonNull EnumC24342od enumC24342od, int i3) {
        C24369pe c24369pe;
        int iOrdinal = enumC24342od.ordinal();
        if (iOrdinal == 0) {
            c24369pe = f165586i;
        } else if (iOrdinal != 1) {
            c24369pe = iOrdinal != 2 ? null : f165588k;
        } else {
            c24369pe = f165587j;
        }
        if (c24369pe == null) {
            return i3;
        }
        return this.f165477a.getInt(c24369pe.f165528b, i3);
    }

    /* JADX INFO: renamed from: a */
    public final long m145714a(int i3) {
        return this.f165477a.getLong(f165582e.f165528b, i3);
    }

    /* JADX INFO: renamed from: a */
    public final long m145715a(long j3) {
        return this.f165477a.getLong(f165585h.f165528b, j3);
    }

    /* JADX INFO: renamed from: a */
    public final long m145716a(@NonNull EnumC24342od enumC24342od, long j3) {
        C24369pe c24369pe;
        int iOrdinal = enumC24342od.ordinal();
        if (iOrdinal == 0) {
            c24369pe = f165589l;
        } else if (iOrdinal != 1) {
            c24369pe = iOrdinal != 2 ? null : f165591n;
        } else {
            c24369pe = f165590m;
        }
        if (c24369pe == null) {
            return j3;
        }
        return this.f165477a.getLong(c24369pe.f165528b, j3);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24586xn
    @Nullable
    /* JADX INFO: renamed from: a */
    public final String mo144782a() {
        return this.f165477a.getString(f165594q.f165528b, null);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24586xn
    /* JADX INFO: renamed from: a */
    public final void mo144783a(@NonNull String str) {
        m145627b(f165594q.f165528b, str).m145629b();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m145717a(boolean z2) {
        return this.f165477a.getBoolean(f165583f.f165528b, z2);
    }

    /* JADX INFO: renamed from: b */
    public final C24395qe m145718b(long j3) {
        return (C24395qe) m145626b(f165585h.f165528b, j3);
    }

    /* JADX INFO: renamed from: b */
    public final C24395qe m145719b(@NonNull EnumC24342od enumC24342od, int i3) {
        C24369pe c24369pe;
        int iOrdinal = enumC24342od.ordinal();
        if (iOrdinal == 0) {
            c24369pe = f165586i;
        } else if (iOrdinal != 1) {
            c24369pe = iOrdinal != 2 ? null : f165588k;
        } else {
            c24369pe = f165587j;
        }
        return c24369pe != null ? (C24395qe) m145625b(c24369pe.f165528b, i3) : this;
    }

    /* JADX INFO: renamed from: b */
    public final C24395qe m145720b(@NonNull EnumC24342od enumC24342od, long j3) {
        C24369pe c24369pe;
        int iOrdinal = enumC24342od.ordinal();
        if (iOrdinal == 0) {
            c24369pe = f165589l;
        } else if (iOrdinal != 1) {
            c24369pe = iOrdinal != 2 ? null : f165591n;
        } else {
            c24369pe = f165590m;
        }
        return c24369pe != null ? (C24395qe) m145626b(c24369pe.f165528b, j3) : this;
    }

    /* JADX INFO: renamed from: b */
    public final C24395qe m145721b(boolean z2) {
        return (C24395qe) m145628b(f165584g.f165528b, z2);
    }

    /* JADX INFO: renamed from: c */
    public final C24395qe m145722c(long j3) {
        return (C24395qe) m145626b(f165595r.f165528b, j3);
    }

    /* JADX INFO: renamed from: c */
    public final C24395qe m145723c(boolean z2) {
        return (C24395qe) m145628b(f165583f.f165528b, z2);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC24343oe
    @NonNull
    /* JADX INFO: renamed from: c */
    public final Set<String> mo145577c() {
        return this.f165477a.mo144097a();
    }

    /* JADX INFO: renamed from: d */
    public final C24395qe m145724d(long j3) {
        return (C24395qe) m145626b(f165582e.f165528b, j3);
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final Boolean m145725d() {
        C24369pe c24369pe = f165584g;
        if (!this.f165477a.mo144098a(c24369pe.f165528b)) {
            return null;
        }
        return Boolean.valueOf(this.f165477a.getBoolean(c24369pe.f165528b, true));
    }

    /* JADX INFO: renamed from: d */
    public final void m145726d(boolean z2) {
        m145628b(f165581d.f165528b, z2).m145629b();
    }

    /* JADX INFO: renamed from: e */
    public final boolean m145727e() {
        return this.f165477a.getBoolean(f165581d.f165528b, false);
    }

    /* JADX INFO: renamed from: f */
    public final long m145728f() {
        return this.f165477a.getLong(f165595r.f165528b, 0L);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC23997bd
    @NonNull
    /* JADX INFO: renamed from: f */
    public final String mo144940f(@NonNull String str) {
        return new C24369pe(str, null).f165528b;
    }

    /* JADX INFO: renamed from: g */
    public final C24395qe m145729g() {
        return (C24395qe) m145628b(f165593p.f165528b, true);
    }

    /* JADX INFO: renamed from: h */
    public final C24395qe m145730h() {
        return (C24395qe) m145628b(f165592o.f165528b, true);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m145731i() {
        return this.f165477a.getBoolean(f165592o.f165528b, false);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m145732j() {
        return this.f165477a.getBoolean(f165593p.f165528b, false);
    }
}
