package com.yandex.mobile.ads.impl;

import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rb */
/* JADX INFO: loaded from: classes14.dex */
public final class C22364rb implements g40 {

    /* JADX INFO: renamed from: p */
    private static final int[] f157606p;

    /* JADX INFO: renamed from: q */
    private static final int[] f157607q;

    /* JADX INFO: renamed from: r */
    private static final byte[] f157608r;

    /* JADX INFO: renamed from: s */
    private static final byte[] f157609s;

    /* JADX INFO: renamed from: t */
    private static final int f157610t;

    /* JADX INFO: renamed from: c */
    private boolean f157613c;

    /* JADX INFO: renamed from: d */
    private long f157614d;

    /* JADX INFO: renamed from: e */
    private int f157615e;

    /* JADX INFO: renamed from: f */
    private int f157616f;

    /* JADX INFO: renamed from: g */
    private boolean f157617g;

    /* JADX INFO: renamed from: h */
    private long f157618h;

    /* JADX INFO: renamed from: j */
    private int f157620j;

    /* JADX INFO: renamed from: k */
    private long f157621k;

    /* JADX INFO: renamed from: l */
    private i40 f157622l;

    /* JADX INFO: renamed from: m */
    private ty1 f157623m;

    /* JADX INFO: renamed from: n */
    private lq1 f157624n;

    /* JADX INFO: renamed from: o */
    private boolean f157625o;

    /* JADX INFO: renamed from: b */
    private final int f157612b = 0;

    /* JADX INFO: renamed from: a */
    private final byte[] f157611a = new byte[1];

    /* JADX INFO: renamed from: i */
    private int f157619i = -1;

    static {
        new k40() { // from class: com.yandex.mobile.ads.impl.fs2
            @Override // com.yandex.mobile.ads.impl.k40
            /* JADX INFO: renamed from: a */
            public final g40[] mo134005a() {
                return C22364rb.m140284a();
            }

            @Override // com.yandex.mobile.ads.impl.k40
            /* JADX INFO: renamed from: a */
            public /* synthetic */ g40[] mo134006a(Uri uri, Map map) {
                return gm2.m136768a(this, uri, map);
            }
        };
        f157606p = new int[]{13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
        int[] iArr = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        f157607q = iArr;
        f157608r = u12.m141318c("#!AMR\n");
        f157609s = u12.m141318c("#!AMR-WB\n");
        f157610t = iArr[8];
    }

    /* JADX INFO: renamed from: a */
    private int m140283a(C21435cx c21435cx) throws IOException {
        boolean z2;
        c21435cx.mo135108c();
        c21435cx.mo135105b(this.f157611a, 0, 1, false);
        byte b3 = this.f157611a[0];
        if ((b3 & 131) > 0) {
            throw ga1.m136630a("Invalid padding bits for frame header " + ((int) b3), (Exception) null);
        }
        int i3 = (b3 >> 3) & 15;
        if (i3 >= 0 && i3 <= 15 && (((z2 = this.f157613c) && (i3 < 10 || i3 > 13)) || (!z2 && (i3 < 12 || i3 > 14)))) {
            return z2 ? f157607q[i3] : f157606p[i3];
        }
        StringBuilder sb = new StringBuilder("Illegal AMR ");
        sb.append(this.f157613c ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i3);
        throw ga1.m136630a(sb.toString(), (Exception) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static g40[] m140284a() {
        return new g40[]{new C22364rb()};
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00cc  */
    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final int mo134116a(h40 h40Var, od1 od1Var) throws IOException {
        int i3;
        int i4;
        int iMo136067b;
        int i5;
        if (this.f157623m == null) {
            throw new IllegalStateException();
        }
        int i6 = u12.f159069a;
        C21435cx c21435cx = (C21435cx) h40Var;
        if (c21435cx.mo135097a() == 0) {
            byte[] bArr = f157608r;
            c21435cx.mo135108c();
            byte[] bArr2 = new byte[bArr.length];
            c21435cx.mo135105b(bArr2, 0, bArr.length, false);
            if (Arrays.equals(bArr2, bArr)) {
                this.f157613c = false;
                c21435cx.mo135098a(bArr.length);
            } else {
                byte[] bArr3 = f157609s;
                c21435cx.mo135108c();
                byte[] bArr4 = new byte[bArr3.length];
                c21435cx.mo135105b(bArr4, 0, bArr3.length, false);
                if (!Arrays.equals(bArr4, bArr3)) {
                    throw ga1.m136630a("Could not find AMR header.", (Exception) null);
                }
                this.f157613c = true;
                c21435cx.mo135098a(bArr3.length);
            }
        }
        if (!this.f157625o) {
            this.f157625o = true;
            boolean z2 = this.f157613c;
            this.f157623m.mo136066a(new k80.C21912a().m138037e(z2 ? MimeTypes.AUDIO_AMR_WB : MimeTypes.AUDIO_AMR_NB).m138040h(f157610t).m138032c(1).m138044l(z2 ? 16000 : 8000).m138026a());
        }
        if (this.f157616f == 0) {
            try {
                int iM140283a = m140283a((C21435cx) h40Var);
                this.f157615e = iM140283a;
                this.f157616f = iM140283a;
                if (this.f157619i == -1) {
                    this.f157618h = c21435cx.mo135097a();
                    this.f157619i = this.f157615e;
                }
                if (this.f157619i == this.f157615e) {
                    this.f157620j++;
                }
                iMo136067b = this.f157623m.mo136067b(h40Var, this.f157616f, true);
                if (iMo136067b == -1) {
                    i3 = -1;
                } else {
                    i5 = this.f157616f - iMo136067b;
                    this.f157616f = i5;
                    if (i5 <= 0) {
                        this.f157623m.mo136065a(this.f157621k + this.f157614d, 1, this.f157615e, 0, null);
                        this.f157614d += 20000;
                    }
                    i3 = 0;
                }
            } catch (EOFException unused) {
            }
        } else {
            iMo136067b = this.f157623m.mo136067b(h40Var, this.f157616f, true);
            if (iMo136067b == -1) {
                i3 = -1;
            } else {
                i5 = this.f157616f - iMo136067b;
                this.f157616f = i5;
                if (i5 <= 0) {
                    this.f157623m.mo136065a(this.f157621k + this.f157614d, 1, this.f157615e, 0, null);
                    this.f157614d += 20000;
                }
                i3 = 0;
            }
        }
        long jMo135102b = c21435cx.mo135102b();
        if (!this.f157617g) {
            int i7 = this.f157612b;
            if ((i7 & 1) == 0 || jMo135102b == -1 || !((i4 = this.f157619i) == -1 || i4 == this.f157615e)) {
                lq1.C22017b c22017b = new lq1.C22017b(C16907C.TIME_UNSET, 0L);
                this.f157624n = c22017b;
                this.f157622l.mo135629a(c22017b);
                this.f157617g = true;
            } else if (this.f157620j >= 20 || i3 == -1) {
                C21948kp c21948kp = new C21948kp((int) ((((long) i4) * 8000000) / 20000), i4, jMo135102b, this.f157618h, (i7 & 2) != 0);
                this.f157624n = c21948kp;
                this.f157622l.mo135629a(c21948kp);
                this.f157617g = true;
            }
        }
        return i3;
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final void mo134117a(long j3, long j4) {
        this.f157614d = 0L;
        this.f157615e = 0;
        this.f157616f = 0;
        if (j3 != 0) {
            lq1 lq1Var = this.f157624n;
            if (lq1Var instanceof C21948kp) {
                this.f157621k = ((C21948kp) lq1Var).m138298c(j3);
                return;
            }
        }
        this.f157621k = 0L;
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final void mo134118a(i40 i40Var) {
        this.f157622l = i40Var;
        this.f157623m = i40Var.mo135627a(0, 1);
        i40Var.mo135628a();
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final boolean mo134119a(h40 h40Var) throws IOException {
        C21435cx c21435cx = (C21435cx) h40Var;
        byte[] bArr = f157608r;
        c21435cx.mo135108c();
        byte[] bArr2 = new byte[bArr.length];
        c21435cx.mo135105b(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.f157613c = false;
            c21435cx.mo135098a(bArr.length);
        } else {
            byte[] bArr3 = f157609s;
            c21435cx.mo135108c();
            byte[] bArr4 = new byte[bArr3.length];
            c21435cx.mo135105b(bArr4, 0, bArr3.length, false);
            if (!Arrays.equals(bArr4, bArr3)) {
                return false;
            }
            this.f157613c = true;
            c21435cx.mo135098a(bArr3.length);
        }
        return true;
    }

    @Override // com.yandex.mobile.ads.impl.g40
    public final void release() {
    }
}
