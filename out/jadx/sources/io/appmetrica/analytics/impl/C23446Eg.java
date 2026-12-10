package io.appmetrica.analytics.impl;

import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Eg */
/* JADX INFO: loaded from: classes5.dex */
public final class C23446Eg extends C23746R5 {

    /* JADX INFO: renamed from: d */
    public boolean f163177d;

    /* JADX INFO: renamed from: e */
    public Location f163178e;

    /* JADX INFO: renamed from: f */
    public boolean f163179f;

    /* JADX INFO: renamed from: g */
    public int f163180g;

    /* JADX INFO: renamed from: h */
    public int f163181h;

    /* JADX INFO: renamed from: i */
    public boolean f163182i;

    /* JADX INFO: renamed from: j */
    public int f163183j;

    /* JADX INFO: renamed from: k */
    public Boolean f163184k;

    /* JADX INFO: renamed from: l */
    public InterfaceC23371Bg f163185l;

    /* JADX INFO: renamed from: m */
    public final InterfaceC23421Dg f163186m;

    /* JADX INFO: renamed from: n */
    public String f163187n;

    /* JADX INFO: renamed from: o */
    public boolean f163188o;

    /* JADX INFO: renamed from: p */
    public boolean f163189p;

    /* JADX INFO: renamed from: q */
    public String f163190q;

    /* JADX INFO: renamed from: r */
    public List f163191r;

    /* JADX INFO: renamed from: s */
    public int f163192s;

    /* JADX INFO: renamed from: t */
    public long f163193t;

    /* JADX INFO: renamed from: u */
    public long f163194u;

    /* JADX INFO: renamed from: v */
    public boolean f163195v;

    /* JADX INFO: renamed from: w */
    public long f163196w;

    /* JADX INFO: renamed from: x */
    public List f163197x;

    public C23446Eg(C24123g5 c24123g5) {
        this.f163186m = c24123g5;
    }

    /* JADX INFO: renamed from: a */
    public final void m144110a(int i3) {
        this.f163192s = i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m144111a(long j3) {
        this.f163196w = j3;
    }

    /* JADX INFO: renamed from: a */
    public final void m144112a(Location location) {
        this.f163178e = location;
    }

    /* JADX INFO: renamed from: a */
    public final void m144113a(@Nullable Boolean bool, @NonNull InterfaceC23371Bg interfaceC23371Bg) {
        this.f163184k = bool;
        this.f163185l = interfaceC23371Bg;
    }

    /* JADX INFO: renamed from: a */
    public final void m144114a(@NonNull List<String> list) {
        this.f163197x = list;
    }

    /* JADX INFO: renamed from: a */
    public final void m144115a(boolean z2) {
        this.f163195v = z2;
    }

    /* JADX INFO: renamed from: b */
    public final void m144116b(int i3) {
        this.f163181h = i3;
    }

    /* JADX INFO: renamed from: b */
    public final void m144117b(long j3) {
        this.f163193t = j3;
    }

    /* JADX INFO: renamed from: b */
    public final void m144118b(List<String> list) {
        this.f163191r = list;
    }

    /* JADX INFO: renamed from: b */
    public final void m144119b(boolean z2) {
        this.f163189p = z2;
    }

    /* JADX INFO: renamed from: c */
    public final String m144120c() {
        return this.f163187n;
    }

    /* JADX INFO: renamed from: c */
    public final void m144121c(int i3) {
        this.f163183j = i3;
    }

    /* JADX INFO: renamed from: c */
    public final void m144122c(long j3) {
        this.f163194u = j3;
    }

    /* JADX INFO: renamed from: c */
    public final void m144123c(boolean z2) {
        this.f163179f = z2;
    }

    /* JADX INFO: renamed from: d */
    public final int m144124d() {
        return this.f163192s;
    }

    /* JADX INFO: renamed from: d */
    public final void m144125d(int i3) {
        this.f163180g = i3;
    }

    /* JADX INFO: renamed from: d */
    public final void m144126d(boolean z2) {
        this.f163177d = z2;
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public final List<String> m144127e() {
        return this.f163197x;
    }

    /* JADX INFO: renamed from: e */
    public final void m144128e(boolean z2) {
        this.f163182i = z2;
    }

    /* JADX INFO: renamed from: f */
    public final void m144129f(boolean z2) {
        this.f163188o = z2;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m144130f() {
        return this.f163195v;
    }

    @NonNull
    /* JADX INFO: renamed from: g */
    public final String m144131g() {
        return (String) WrapUtils.getOrDefault(this.f163190q, "");
    }

    /* JADX INFO: renamed from: h */
    public final boolean m144132h() {
        return this.f163185l.mo143953a(this.f163184k);
    }

    /* JADX INFO: renamed from: i */
    public final int m144133i() {
        return this.f163181h;
    }

    /* JADX INFO: renamed from: j */
    public final Location m144134j() {
        return this.f163178e;
    }

    /* JADX INFO: renamed from: k */
    public final long m144135k() {
        return this.f163196w;
    }

    /* JADX INFO: renamed from: l */
    public final int m144136l() {
        return this.f163183j;
    }

    /* JADX INFO: renamed from: m */
    public final long m144137m() {
        return this.f163193t;
    }

    /* JADX INFO: renamed from: n */
    public final long m144138n() {
        return this.f163194u;
    }

    /* JADX INFO: renamed from: o */
    public final List<String> m144139o() {
        return this.f163191r;
    }

    /* JADX INFO: renamed from: p */
    public final int m144140p() {
        return this.f163180g;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m144141q() {
        return this.f163189p;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m144142r() {
        return this.f163179f;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m144143s() {
        return this.f163177d;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m144144t() {
        return this.f163188o;
    }

    @Override // io.appmetrica.analytics.impl.C23746R5, io.appmetrica.analytics.networktasks.internal.BaseRequestConfig
    public final String toString() {
        return "ReportRequestConfig{mLocationTracking=" + this.f163177d + ", mManualLocation=" + this.f163178e + ", mFirstActivationAsUpdate=" + this.f163179f + ", mSessionTimeout=" + this.f163180g + ", mDispatchPeriod=" + this.f163181h + ", mLogEnabled=" + this.f163182i + ", mMaxReportsCount=" + this.f163183j + ", dataSendingEnabledFromArguments=" + this.f163184k + ", dataSendingStrategy=" + this.f163185l + ", mPreloadInfoSendingStrategy=" + this.f163186m + ", mApiKey='" + this.f163187n + "', mPermissionsCollectingEnabled=" + this.f163188o + ", mFeaturesCollectingEnabled=" + this.f163189p + ", mClidsFromStartupResponse='" + this.f163190q + "', mReportHosts=" + this.f163191r + ", mAttributionId=" + this.f163192s + ", mPermissionsCollectingIntervalSeconds=" + this.f163193t + ", mPermissionsForceSendIntervalSeconds=" + this.f163194u + ", mClidsFromClientMatchClidsFromStartupRequest=" + this.f163195v + ", mMaxReportsInDbCount=" + this.f163196w + ", mCertificates=" + this.f163197x + "} " + super.toString();
    }

    /* JADX INFO: renamed from: u */
    public final boolean m144145u() {
        return isIdentifiersValid() && !AbstractC24168hn.m145266a((Collection) this.f163191r) && this.f163195v;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m144146v() {
        return ((C24123g5) this.f163186m).m145163B();
    }
}
