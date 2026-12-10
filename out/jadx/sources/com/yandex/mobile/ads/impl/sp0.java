package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public final class sp0 implements xr0, xr0.InterfaceC22778a {

    /* JADX INFO: renamed from: b */
    public final ds0.C21498b f158418b;

    /* JADX INFO: renamed from: c */
    private final long f158419c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC22307qb f158420d;

    /* JADX INFO: renamed from: e */
    private ds0 f158421e;

    /* JADX INFO: renamed from: f */
    private xr0 f158422f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private xr0.InterfaceC22778a f158423g;

    /* JADX INFO: renamed from: h */
    private boolean f158424h;

    /* JADX INFO: renamed from: i */
    private long f158425i = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.sp0$a */
    public interface InterfaceC22457a {
        /* JADX INFO: renamed from: a */
        void m140809a(ds0.C21498b c21498b);

        /* JADX INFO: renamed from: a */
        void m140810a(ds0.C21498b c21498b, IOException iOException);
    }

    public sp0(ds0.C21498b c21498b, InterfaceC22307qb interfaceC22307qb, long j3) {
        this.f158418b = c21498b;
        this.f158420d = interfaceC22307qb;
        this.f158419c = j3;
    }

    /* JADX INFO: renamed from: a */
    public final long m140800a() {
        return this.f158425i;
    }

    @Override // com.yandex.mobile.ads.impl.xr0
    /* JADX INFO: renamed from: a */
    public final long mo140801a(long j3, mq1 mq1Var) {
        xr0 xr0Var = this.f158422f;
        int i3 = u12.f159069a;
        return xr0Var.mo140801a(j3, mq1Var);
    }

    @Override // com.yandex.mobile.ads.impl.xr0
    /* JADX INFO: renamed from: a */
    public final long mo140802a(o30[] o30VarArr, boolean[] zArr, wm1[] wm1VarArr, boolean[] zArr2, long j3) {
        long j4;
        long j5 = this.f158425i;
        if (j5 == C16907C.TIME_UNSET || j3 != this.f158419c) {
            j4 = j3;
        } else {
            this.f158425i = C16907C.TIME_UNSET;
            j4 = j5;
        }
        xr0 xr0Var = this.f158422f;
        int i3 = u12.f159069a;
        return xr0Var.mo140802a(o30VarArr, zArr, wm1VarArr, zArr2, j4);
    }

    /* JADX INFO: renamed from: a */
    public final void m140803a(long j3) {
        this.f158425i = j3;
    }

    /* JADX INFO: renamed from: a */
    public final void m140804a(ds0.C21498b c21498b) {
        long j3 = this.f158419c;
        long j4 = this.f158425i;
        if (j4 != C16907C.TIME_UNSET) {
            j3 = j4;
        }
        ds0 ds0Var = this.f158421e;
        ds0Var.getClass();
        xr0 xr0VarMo135544a = ds0Var.mo135544a(c21498b, this.f158420d, j3);
        this.f158422f = xr0VarMo135544a;
        if (this.f158423g != null) {
            xr0VarMo135544a.mo140806a(this, j3);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m140805a(ds0 ds0Var) {
        if (this.f158421e != null) {
            throw new IllegalStateException();
        }
        this.f158421e = ds0Var;
    }

    @Override // com.yandex.mobile.ads.impl.tq1.InterfaceC22518a
    /* JADX INFO: renamed from: a */
    public final void mo133766a(tq1 tq1Var) {
        xr0.InterfaceC22778a interfaceC22778a = this.f158423g;
        int i3 = u12.f159069a;
        interfaceC22778a.mo133766a(this);
    }

    @Override // com.yandex.mobile.ads.impl.xr0
    /* JADX INFO: renamed from: a */
    public final void mo140806a(xr0.InterfaceC22778a interfaceC22778a, long j3) {
        this.f158423g = interfaceC22778a;
        xr0 xr0Var = this.f158422f;
        if (xr0Var != null) {
            long j4 = this.f158419c;
            long j5 = this.f158425i;
            if (j5 != C16907C.TIME_UNSET) {
                j4 = j5;
            }
            xr0Var.mo140806a(this, j4);
        }
    }

    @Override // com.yandex.mobile.ads.impl.xr0.InterfaceC22778a
    /* JADX INFO: renamed from: a */
    public final void mo133767a(xr0 xr0Var) {
        xr0.InterfaceC22778a interfaceC22778a = this.f158423g;
        int i3 = u12.f159069a;
        interfaceC22778a.mo133767a((xr0) this);
    }

    /* JADX INFO: renamed from: b */
    public final long m140807b() {
        return this.f158419c;
    }

    /* JADX INFO: renamed from: c */
    public final void m140808c() {
        if (this.f158422f != null) {
            ds0 ds0Var = this.f158421e;
            ds0Var.getClass();
            ds0Var.mo135551a(this.f158422f);
        }
    }

    @Override // com.yandex.mobile.ads.impl.tq1
    public final boolean continueLoading(long j3) {
        xr0 xr0Var = this.f158422f;
        return xr0Var != null && xr0Var.continueLoading(j3);
    }

    @Override // com.yandex.mobile.ads.impl.xr0
    public final void discardBuffer(long j3, boolean z2) {
        xr0 xr0Var = this.f158422f;
        int i3 = u12.f159069a;
        xr0Var.discardBuffer(j3, z2);
    }

    @Override // com.yandex.mobile.ads.impl.tq1
    public final long getBufferedPositionUs() {
        xr0 xr0Var = this.f158422f;
        int i3 = u12.f159069a;
        return xr0Var.getBufferedPositionUs();
    }

    @Override // com.yandex.mobile.ads.impl.tq1
    public final long getNextLoadPositionUs() {
        xr0 xr0Var = this.f158422f;
        int i3 = u12.f159069a;
        return xr0Var.getNextLoadPositionUs();
    }

    @Override // com.yandex.mobile.ads.impl.xr0
    public final sy1 getTrackGroups() {
        xr0 xr0Var = this.f158422f;
        int i3 = u12.f159069a;
        return xr0Var.getTrackGroups();
    }

    @Override // com.yandex.mobile.ads.impl.tq1
    public final boolean isLoading() {
        xr0 xr0Var = this.f158422f;
        return xr0Var != null && xr0Var.isLoading();
    }

    @Override // com.yandex.mobile.ads.impl.xr0
    public final void maybeThrowPrepareError() throws IOException {
        xr0 xr0Var = this.f158422f;
        if (xr0Var != null) {
            xr0Var.maybeThrowPrepareError();
            return;
        }
        ds0 ds0Var = this.f158421e;
        if (ds0Var != null) {
            ds0Var.maybeThrowSourceInfoRefreshError();
        }
    }

    @Override // com.yandex.mobile.ads.impl.xr0
    public final long readDiscontinuity() {
        xr0 xr0Var = this.f158422f;
        int i3 = u12.f159069a;
        return xr0Var.readDiscontinuity();
    }

    @Override // com.yandex.mobile.ads.impl.tq1
    public final void reevaluateBuffer(long j3) {
        xr0 xr0Var = this.f158422f;
        int i3 = u12.f159069a;
        xr0Var.reevaluateBuffer(j3);
    }

    @Override // com.yandex.mobile.ads.impl.xr0
    public final long seekToUs(long j3) {
        xr0 xr0Var = this.f158422f;
        int i3 = u12.f159069a;
        return xr0Var.seekToUs(j3);
    }
}
