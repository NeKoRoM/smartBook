package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.monetization.ads.exo.metadata.Metadata;
import com.monetization.ads.exo.metadata.mp4.MotionPhotoMetadata;
import java.io.IOException;

/* JADX INFO: loaded from: classes14.dex */
public final class cm0 implements g40 {

    /* JADX INFO: renamed from: b */
    private i40 f151068b;

    /* JADX INFO: renamed from: c */
    private int f151069c;

    /* JADX INFO: renamed from: d */
    private int f151070d;

    /* JADX INFO: renamed from: e */
    private int f151071e;

    /* JADX INFO: renamed from: g */
    @Nullable
    private MotionPhotoMetadata f151073g;

    /* JADX INFO: renamed from: h */
    private h40 f151074h;

    /* JADX INFO: renamed from: i */
    private ov1 f151075i;

    /* JADX INFO: renamed from: j */
    @Nullable
    private ax0 f151076j;

    /* JADX INFO: renamed from: a */
    private final ca1 f151067a = new ca1(6);

    /* JADX INFO: renamed from: f */
    private long f151072f = -1;

    /* JADX INFO: renamed from: a */
    private void m134971a() {
        i40 i40Var = this.f151068b;
        i40Var.getClass();
        i40Var.mo135627a(1024, 4).mo136066a(new k80.C21912a().m138028b().m138021a(new Metadata(new Metadata.Entry[0])).m138026a());
        i40 i40Var2 = this.f151068b;
        i40Var2.getClass();
        i40Var2.mo135628a();
        this.f151068b.mo135629a(new lq1.C22017b(C16907C.TIME_UNSET, 0L));
        this.f151069c = 6;
    }

    /* JADX WARN: Code duplicated, block: B:80:0x0182  */
    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final int mo134116a(h40 h40Var, od1 od1Var) throws IOException {
        String strM134779q;
        MotionPhotoMetadata motionPhotoMetadata;
        yw0 yw0VarM134877a;
        long j3;
        int i3 = this.f151069c;
        long j4 = -1;
        if (i3 == 0) {
            this.f151067a.m134761c(2);
            ((C21435cx) h40Var).mo135101a(this.f151067a.m134762c(), 0, 2, false);
            int iM134788z = this.f151067a.m134788z();
            this.f151070d = iM134788z;
            if (iM134788z == 65498) {
                if (this.f151072f != -1) {
                    this.f151069c = 4;
                    return 0;
                }
                m134971a();
                return 0;
            }
            if ((iM134788z >= 65488 && iM134788z <= 65497) || iM134788z == 65281) {
                return 0;
            }
            this.f151069c = 1;
            return 0;
        }
        if (i3 == 1) {
            this.f151067a.m134761c(2);
            ((C21435cx) h40Var).mo135101a(this.f151067a.m134762c(), 0, 2, false);
            this.f151071e = this.f151067a.m134788z() - 2;
            this.f151069c = 2;
            return 0;
        }
        if (i3 != 2) {
            if (i3 != 4) {
                if (i3 != 5) {
                    if (i3 == 6) {
                        return -1;
                    }
                    throw new IllegalStateException();
                }
                if (this.f151075i == null || h40Var != this.f151074h) {
                    this.f151074h = h40Var;
                    this.f151075i = new ov1((C21435cx) h40Var, this.f151072f);
                }
                ax0 ax0Var = this.f151076j;
                ax0Var.getClass();
                int iMo134116a = ax0Var.mo134116a(this.f151075i, od1Var);
                if (iMo134116a == 1) {
                    od1Var.f156251a += this.f151072f;
                }
                return iMo134116a;
            }
            C21435cx c21435cx = (C21435cx) h40Var;
            long jMo135097a = c21435cx.mo135097a();
            long j5 = this.f151072f;
            if (jMo135097a != j5) {
                od1Var.f156251a = j5;
                return 1;
            }
            if (c21435cx.mo135105b(this.f151067a.m134762c(), 0, 1, true)) {
                c21435cx.mo135108c();
                if (this.f151076j == null) {
                    this.f151076j = new ax0();
                }
                ov1 ov1Var = new ov1(c21435cx, this.f151072f);
                this.f151075i = ov1Var;
                if (this.f151076j.mo134119a(ov1Var)) {
                    ax0 ax0Var2 = this.f151076j;
                    long j6 = this.f151072f;
                    i40 i40Var = this.f151068b;
                    i40Var.getClass();
                    ax0Var2.mo134118a(new pv1(j6, i40Var));
                    MotionPhotoMetadata motionPhotoMetadata2 = this.f151073g;
                    motionPhotoMetadata2.getClass();
                    Metadata.Entry[] entryArr = {motionPhotoMetadata2};
                    i40 i40Var2 = this.f151068b;
                    i40Var2.getClass();
                    i40Var2.mo135627a(1024, 4).mo136066a(new k80.C21912a().m138028b().m138021a(new Metadata(entryArr)).m138026a());
                    this.f151069c = 5;
                } else {
                    m134971a();
                }
            } else {
                m134971a();
            }
            return 0;
        }
        if (this.f151070d == 65505) {
            ca1 ca1Var = new ca1(this.f151071e);
            C21435cx c21435cx2 = (C21435cx) h40Var;
            c21435cx2.mo135101a(ca1Var.m134762c(), 0, this.f151071e, false);
            if (this.f151073g == null && "http://ns.adobe.com/xap/1.0/".equals(ca1Var.m134779q()) && (strM134779q = ca1Var.m134779q()) != null) {
                long jMo135102b = c21435cx2.mo135102b();
                if (jMo135102b == -1 || (yw0VarM134877a = cd2.m134877a(strM134779q)) == null || yw0VarM134877a.f161598b.size() < 2) {
                    motionPhotoMetadata = null;
                } else {
                    int size = yw0VarM134877a.f161598b.size() - 1;
                    long j7 = -1;
                    long j8 = -1;
                    long j9 = -1;
                    long j10 = -1;
                    boolean z2 = false;
                    while (size >= 0) {
                        yw0.C22862a c22862a = yw0VarM134877a.f161598b.get(size);
                        boolean zEquals = MimeTypes.VIDEO_MP4.equals(c22862a.f161599a) | z2;
                        if (size == 0) {
                            jMo135102b -= c22862a.f161601c;
                            j3 = 0;
                        } else {
                            j3 = jMo135102b - c22862a.f161600b;
                        }
                        long j11 = jMo135102b;
                        jMo135102b = j3;
                        if (!zEquals || jMo135102b == j11) {
                            z2 = zEquals;
                        } else {
                            j10 = j11 - jMo135102b;
                            j9 = jMo135102b;
                            z2 = false;
                        }
                        if (size == 0) {
                            j7 = jMo135102b;
                            j8 = j11;
                        }
                        size--;
                        j4 = -1;
                    }
                    long j12 = j4;
                    if (j9 == j12 || j10 == j12 || j7 == j12 || j8 == j12) {
                        motionPhotoMetadata = null;
                    } else {
                        motionPhotoMetadata = new MotionPhotoMetadata(j7, j8, yw0VarM134877a.f161597a, j9, j10);
                    }
                }
                this.f151073g = motionPhotoMetadata;
                if (motionPhotoMetadata != null) {
                    this.f151072f = motionPhotoMetadata.f127567e;
                }
            }
        } else {
            ((C21435cx) h40Var).mo135098a(this.f151071e);
        }
        this.f151069c = 0;
        return 0;
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final void mo134117a(long j3, long j4) {
        if (j3 == 0) {
            this.f151069c = 0;
            this.f151076j = null;
        } else if (this.f151069c == 5) {
            ax0 ax0Var = this.f151076j;
            ax0Var.getClass();
            ax0Var.mo134117a(j3, j4);
        }
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final void mo134118a(i40 i40Var) {
        this.f151068b = i40Var;
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final boolean mo134119a(h40 h40Var) throws IOException {
        C21435cx c21435cx = (C21435cx) h40Var;
        this.f151067a.m134761c(2);
        c21435cx.mo135105b(this.f151067a.m134762c(), 0, 2, false);
        if (this.f151067a.m134788z() != 65496) {
            return false;
        }
        this.f151067a.m134761c(2);
        c21435cx.mo135105b(this.f151067a.m134762c(), 0, 2, false);
        int iM134788z = this.f151067a.m134788z();
        this.f151070d = iM134788z;
        if (iM134788z == 65504) {
            this.f151067a.m134761c(2);
            c21435cx.mo135105b(this.f151067a.m134762c(), 0, 2, false);
            c21435cx.m135100a(false, this.f151067a.m134788z() - 2);
            this.f151067a.m134761c(2);
            c21435cx.mo135105b(this.f151067a.m134762c(), 0, 2, false);
            this.f151070d = this.f151067a.m134788z();
        }
        if (this.f151070d != 65505) {
            return false;
        }
        c21435cx.m135100a(false, 2);
        this.f151067a.m134761c(6);
        c21435cx.mo135105b(this.f151067a.m134762c(), 0, 6, false);
        return this.f151067a.m134784v() == 1165519206 && this.f151067a.m134788z() == 0;
    }

    @Override // com.yandex.mobile.ads.impl.g40
    public final void release() {
    }
}
