package com.yandex.mobile.ads.impl;

import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.util.Map;
import okhttp3.internal.http2.Http2;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.u */
/* JADX INFO: loaded from: classes14.dex */
public final class C22532u implements g40 {

    /* JADX INFO: renamed from: a */
    private final C22597v f159039a = new C22597v();

    /* JADX INFO: renamed from: b */
    private final ca1 f159040b = new ca1(Http2.INITIAL_MAX_FRAME_SIZE);

    /* JADX INFO: renamed from: c */
    private boolean f159041c;

    static {
        new k40() { // from class: com.yandex.mobile.ads.impl.yt2
            @Override // com.yandex.mobile.ads.impl.k40
            /* JADX INFO: renamed from: a */
            public final g40[] mo134005a() {
                return C22532u.m141258a();
            }

            @Override // com.yandex.mobile.ads.impl.k40
            /* JADX INFO: renamed from: a */
            public /* synthetic */ g40[] mo134006a(Uri uri, Map map) {
                return gm2.m136768a(this, uri, map);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ g40[] m141258a() {
        return new g40[]{new C22532u()};
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final int mo134116a(h40 h40Var, od1 od1Var) throws IOException {
        int i3 = ((C21435cx) h40Var).read(this.f159040b.m134762c(), 0, Http2.INITIAL_MAX_FRAME_SIZE);
        if (i3 == -1) {
            return -1;
        }
        this.f159040b.m134766e(0);
        this.f159040b.m134764d(i3);
        if (!this.f159041c) {
            this.f159039a.mo133893a(4, 0L);
            this.f159041c = true;
        }
        this.f159039a.mo133894a(this.f159040b);
        return 0;
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final void mo134117a(long j3, long j4) {
        this.f159041c = false;
        this.f159039a.mo133892a();
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final void mo134118a(i40 i40Var) {
        this.f159039a.mo133895a(i40Var, new g02.C21638d(Integer.MIN_VALUE, 0, 1));
        i40Var.mo135628a();
        i40Var.mo135629a(new lq1.C22017b(C16907C.TIME_UNSET, 0L));
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final boolean mo134119a(h40 h40Var) throws IOException {
        C21435cx c21435cx;
        int i3;
        ca1 ca1Var = new ca1(10);
        int i4 = 0;
        while (true) {
            c21435cx = (C21435cx) h40Var;
            c21435cx.mo135105b(ca1Var.m134762c(), 0, 10, false);
            ca1Var.m134766e(0);
            if (ca1Var.m134785w() != 4801587) {
                break;
            }
            ca1Var.m134768f(3);
            int iM134781s = ca1Var.m134781s();
            i4 += iM134781s + 10;
            c21435cx.m135100a(false, iM134781s);
        }
        c21435cx.mo135108c();
        c21435cx.m135100a(false, i4);
        int i5 = i4;
        while (true) {
            int i6 = 0;
            while (true) {
                int i7 = 7;
                c21435cx.mo135105b(ca1Var.m134762c(), 0, 7, false);
                ca1Var.m134766e(0);
                int iM134788z = ca1Var.m134788z();
                if (iM134788z == 44096 || iM134788z == 44097) {
                    i6++;
                    if (i6 >= 4) {
                        return true;
                    }
                    byte[] bArrM134762c = ca1Var.m134762c();
                    if (bArrM134762c.length < 7) {
                        i3 = -1;
                    } else {
                        int i8 = ((bArrM134762c[2] & 255) << 8) | (bArrM134762c[3] & 255);
                        if (i8 == 65535) {
                            i8 = ((bArrM134762c[4] & 255) << 16) | ((bArrM134762c[5] & 255) << 8) | (bArrM134762c[6] & 255);
                        } else {
                            i7 = 4;
                        }
                        if (iM134788z == 44097) {
                            i7 += 2;
                        }
                        i3 = i8 + i7;
                    }
                    if (i3 == -1) {
                        return false;
                    }
                    c21435cx.m135100a(false, i3 - 7);
                }
            }
            c21435cx.mo135108c();
            i5++;
            if (i5 - i4 >= 8192) {
                return false;
            }
            c21435cx.m135100a(false, i5);
        }
    }

    @Override // com.yandex.mobile.ads.impl.g40
    public final void release() {
    }
}
