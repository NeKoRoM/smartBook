package com.yandex.mobile.ads.impl;

import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.monetization.ads.exo.metadata.Metadata;
import java.util.ArrayList;
import java.util.Arrays;
import okio.Utf8;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: loaded from: classes11.dex */
final class k91 extends vv1 {

    /* JADX INFO: renamed from: o */
    private static final byte[] f154554o = {79, 112, 117, 115, 72, 101, 97, 100};

    /* JADX INFO: renamed from: p */
    private static final byte[] f154555p = {79, 112, 117, 115, 84, 97, 103, 115};

    /* JADX INFO: renamed from: n */
    private boolean f154556n;

    k91() {
    }

    /* JADX INFO: renamed from: b */
    public static boolean m138106b(ca1 ca1Var) {
        byte[] bArr = f154554o;
        if (ca1Var.m134753a() < 8) {
            return false;
        }
        int iM134763d = ca1Var.m134763d();
        byte[] bArr2 = new byte[8];
        ca1Var.m134758a(bArr2, 0, 8);
        ca1Var.m134766e(iM134763d);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // com.yandex.mobile.ads.impl.vv1
    /* JADX INFO: renamed from: a */
    protected final long mo135341a(ca1 ca1Var) {
        int i3;
        int i4;
        byte[] bArrM134762c = ca1Var.m134762c();
        byte b3 = bArrM134762c[0];
        int i5 = b3 & 255;
        int i6 = b3 & 3;
        if (i6 != 0) {
            i3 = 2;
            if (i6 != 1 && i6 != 2) {
                i3 = bArrM134762c[1] & Utf8.REPLACEMENT_BYTE;
            }
        } else {
            i3 = 1;
        }
        int i7 = i5 >> 3;
        int i8 = i7 & 3;
        if (i7 >= 16) {
            i4 = 2500 << i8;
        } else if (i7 >= 12) {
            i4 = 10000 << (i7 & 1);
        } else {
            i4 = i8 == 3 ? MBridgeCommon.DEFAULT_LOAD_TIMEOUT : 10000 << i8;
        }
        return m142248b(((long) i3) * ((long) i4));
    }

    @Override // com.yandex.mobile.ads.impl.vv1
    /* JADX INFO: renamed from: a */
    protected final void mo135342a(boolean z2) {
        super.mo135342a(z2);
        if (z2) {
            this.f154556n = false;
        }
    }

    @Override // com.yandex.mobile.ads.impl.vv1
    @EnsuresNonNullIf
    /* JADX INFO: renamed from: a */
    protected final boolean mo135343a(ca1 ca1Var, long j3, vv1.C22657a c22657a) throws ga1 {
        byte[] bArr = f154554o;
        if (ca1Var.m134753a() >= 8) {
            int iM134763d = ca1Var.m134763d();
            byte[] bArr2 = new byte[8];
            ca1Var.m134758a(bArr2, 0, 8);
            ca1Var.m134766e(iM134763d);
            if (Arrays.equals(bArr2, bArr)) {
                byte[] bArrCopyOf = Arrays.copyOf(ca1Var.m134762c(), ca1Var.m134765e());
                int i3 = bArrCopyOf[9] & 255;
                ArrayList arrayListM138502a = l91.m138502a(bArrCopyOf);
                if (c22657a.f160323a != null) {
                    return true;
                }
                c22657a.f160323a = new k80.C21912a().m138037e(MimeTypes.AUDIO_OPUS).m138032c(i3).m138044l(48000).m138024a(arrayListM138502a).m138026a();
                return true;
            }
        }
        byte[] bArr3 = f154555p;
        if (ca1Var.m134753a() >= 8) {
            int iM134763d2 = ca1Var.m134763d();
            byte[] bArr4 = new byte[8];
            ca1Var.m134758a(bArr4, 0, 8);
            ca1Var.m134766e(iM134763d2);
            if (Arrays.equals(bArr4, bArr3)) {
                if (c22657a.f160323a == null) {
                    throw new IllegalStateException();
                }
                if (this.f154556n) {
                    return true;
                }
                this.f154556n = true;
                ca1Var.m134768f(8);
                Metadata metadataM135749a = eb2.m135749a(yf0.m143222b(eb2.m135750a(ca1Var, false, false).f151883a));
                if (metadataM135749a == null) {
                    return true;
                }
                c22657a.f160323a = c22657a.f160323a.m137954a().m138021a(metadataM135749a.m116244a(c22657a.f160323a.f154453k)).m138026a();
                return true;
            }
        }
        if (c22657a.f160323a != null) {
            return false;
        }
        throw new IllegalStateException();
    }
}
