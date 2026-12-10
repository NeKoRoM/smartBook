package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_StaticSessionData_DeviceData extends StaticSessionData.DeviceData {

    /* JADX INFO: renamed from: a */
    private final int f89809a;

    /* JADX INFO: renamed from: b */
    private final String f89810b;

    /* JADX INFO: renamed from: c */
    private final int f89811c;

    /* JADX INFO: renamed from: d */
    private final long f89812d;

    /* JADX INFO: renamed from: e */
    private final long f89813e;

    /* JADX INFO: renamed from: f */
    private final boolean f89814f;

    /* JADX INFO: renamed from: g */
    private final int f89815g;

    /* JADX INFO: renamed from: h */
    private final String f89816h;

    /* JADX INFO: renamed from: i */
    private final String f89817i;

    AutoValue_StaticSessionData_DeviceData(int i3, String str, int i4, long j3, long j4, boolean z2, int i5, String str2, String str3) {
        this.f89809a = i3;
        if (str == null) {
            throw new NullPointerException("Null model");
        }
        this.f89810b = str;
        this.f89811c = i4;
        this.f89812d = j3;
        this.f89813e = j4;
        this.f89814f = z2;
        this.f89815g = i5;
        if (str2 == null) {
            throw new NullPointerException("Null manufacturer");
        }
        this.f89816h = str2;
        if (str3 == null) {
            throw new NullPointerException("Null modelClass");
        }
        this.f89817i = str3;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.DeviceData
    /* JADX INFO: renamed from: a */
    public int mo83441a() {
        return this.f89809a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.DeviceData
    /* JADX INFO: renamed from: b */
    public int mo83442b() {
        return this.f89811c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.DeviceData
    /* JADX INFO: renamed from: d */
    public long mo83443d() {
        return this.f89813e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.DeviceData
    /* JADX INFO: renamed from: e */
    public boolean mo83444e() {
        return this.f89814f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StaticSessionData.DeviceData)) {
            return false;
        }
        StaticSessionData.DeviceData deviceData = (StaticSessionData.DeviceData) obj;
        return this.f89809a == deviceData.mo83441a() && this.f89810b.equals(deviceData.mo83446g()) && this.f89811c == deviceData.mo83442b() && this.f89812d == deviceData.mo83449j() && this.f89813e == deviceData.mo83443d() && this.f89814f == deviceData.mo83444e() && this.f89815g == deviceData.mo83448i() && this.f89816h.equals(deviceData.mo83445f()) && this.f89817i.equals(deviceData.mo83447h());
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.DeviceData
    /* JADX INFO: renamed from: f */
    public String mo83445f() {
        return this.f89816h;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.DeviceData
    /* JADX INFO: renamed from: g */
    public String mo83446g() {
        return this.f89810b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.DeviceData
    /* JADX INFO: renamed from: h */
    public String mo83447h() {
        return this.f89817i;
    }

    public int hashCode() {
        int iHashCode = (((((this.f89809a ^ 1000003) * 1000003) ^ this.f89810b.hashCode()) * 1000003) ^ this.f89811c) * 1000003;
        long j3 = this.f89812d;
        int i3 = (iHashCode ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003;
        long j4 = this.f89813e;
        return ((((((((i3 ^ ((int) (j4 ^ (j4 >>> 32)))) * 1000003) ^ (this.f89814f ? 1231 : 1237)) * 1000003) ^ this.f89815g) * 1000003) ^ this.f89816h.hashCode()) * 1000003) ^ this.f89817i.hashCode();
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.DeviceData
    /* JADX INFO: renamed from: i */
    public int mo83448i() {
        return this.f89815g;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.DeviceData
    /* JADX INFO: renamed from: j */
    public long mo83449j() {
        return this.f89812d;
    }

    public String toString() {
        return "DeviceData{arch=" + this.f89809a + ", model=" + this.f89810b + ", availableProcessors=" + this.f89811c + ", totalRam=" + this.f89812d + ", diskSpace=" + this.f89813e + ", isEmulator=" + this.f89814f + ", state=" + this.f89815g + ", manufacturer=" + this.f89816h + ", modelClass=" + this.f89817i + "}";
    }
}
