package com.yandex.mobile.ads.impl;

import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C22346r implements g40 {

    /* JADX INFO: renamed from: a */
    private final C22415s f157522a = new C22415s();

    /* JADX INFO: renamed from: b */
    private final ca1 f157523b = new ca1(2786);

    /* JADX INFO: renamed from: c */
    private boolean f157524c;

    static {
        new k40() { // from class: com.yandex.mobile.ads.impl.ds2
            @Override // com.yandex.mobile.ads.impl.k40
            /* JADX INFO: renamed from: a */
            public final g40[] mo134005a() {
                return C22346r.m140210a();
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
    public static /* synthetic */ g40[] m140210a() {
        return new g40[]{new C22346r()};
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final int mo134116a(h40 h40Var, od1 od1Var) throws IOException {
        int i3 = ((C21435cx) h40Var).read(this.f157523b.m134762c(), 0, 2786);
        if (i3 == -1) {
            return -1;
        }
        this.f157523b.m134766e(0);
        this.f157523b.m134764d(i3);
        if (!this.f157524c) {
            this.f157522a.mo133893a(4, 0L);
            this.f157524c = true;
        }
        this.f157522a.mo133894a(this.f157523b);
        return 0;
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final void mo134117a(long j3, long j4) {
        this.f157524c = false;
        this.f157522a.mo133892a();
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final void mo134118a(i40 i40Var) {
        this.f157522a.mo133895a(i40Var, new g02.C21638d(Integer.MIN_VALUE, 0, 1));
        i40Var.mo135628a();
        i40Var.mo135629a(new lq1.C22017b(C16907C.TIME_UNSET, 0L));
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final boolean mo134119a(h40 h40Var) throws IOException {
        C21435cx c21435cx;
        ca1 ca1Var = new ca1(10);
        int i3 = 0;
        while (true) {
            c21435cx = (C21435cx) h40Var;
            c21435cx.mo135105b(ca1Var.m134762c(), 0, 10, false);
            ca1Var.m134766e(0);
            if (ca1Var.m134785w() != 4801587) {
                break;
            }
            ca1Var.m134768f(3);
            int iM134781s = ca1Var.m134781s();
            i3 += iM134781s + 10;
            c21435cx.m135100a(false, iM134781s);
        }
        c21435cx.mo135108c();
        c21435cx.m135100a(false, i3);
        int i4 = i3;
        while (true) {
            int i5 = 0;
            while (true) {
                c21435cx.mo135105b(ca1Var.m134762c(), 0, 6, false);
                ca1Var.m134766e(0);
                if (ca1Var.m134788z() != 2935) {
                    break;
                }
                i5++;
                if (i5 >= 4) {
                    return true;
                }
                int iM140910a = C22473t.m140910a(ca1Var.m134762c());
                if (iM140910a == -1) {
                    return false;
                }
                c21435cx.m135100a(false, iM140910a - 6);
            }
            c21435cx.mo135108c();
            i4++;
            if (i4 - i3 >= 8192) {
                return false;
            }
            c21435cx.m135100a(false, i4);
        }
    }

    @Override // com.yandex.mobile.ads.impl.g40
    public final void release() {
    }
}
