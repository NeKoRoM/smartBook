package com.group_ib.sdk;

/* JADX INFO: renamed from: com.group_ib.sdk.t0 */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AbstractC12595t0 {

    /* JADX INFO: renamed from: a */
    public final MobileSdkService f94432a;

    /* JADX INFO: renamed from: b */
    public final int f94433b;

    /* JADX INFO: renamed from: c */
    public final long f94434c;

    /* JADX INFO: renamed from: d */
    public long f94435d;

    public AbstractC12595t0(MobileSdkService mobileSdkService, int i3, long j3) {
        this.f94432a = mobileSdkService;
        this.f94433b = i3;
        this.f94434c = j3;
        this.f94435d = -j3;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo88982a(C12568m1 c12568m1);

    /* JADX INFO: renamed from: b */
    public boolean mo89150b(int i3) {
        return (i3 & this.f94433b) != 0 && System.currentTimeMillis() > this.f94435d + this.f94434c;
    }
}
