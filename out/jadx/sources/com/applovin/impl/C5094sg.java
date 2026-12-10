package com.applovin.impl;

import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.applovin.impl.sg */
/* JADX INFO: loaded from: classes3.dex */
final class C5094sg extends AbstractC4404gl {

    /* JADX INFO: renamed from: o */
    private static final byte[] f58709o = {79, 112, 117, 115, 72, 101, 97, 100};

    /* JADX INFO: renamed from: n */
    private boolean f58710n;

    C5094sg() {
    }

    /* JADX INFO: renamed from: a */
    private long m52512a(byte[] bArr) {
        int i3;
        int i4;
        byte b3 = bArr[0];
        int i5 = b3 & 255;
        int i6 = b3 & 3;
        if (i6 != 0) {
            i3 = 2;
            if (i6 != 1 && i6 != 2) {
                i3 = bArr[1] & Utf8.REPLACEMENT_BYTE;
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
        return ((long) i3) * ((long) i4);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m52513b(C4177ah c4177ah) {
        int iM46076a = c4177ah.m46076a();
        byte[] bArr = f58709o;
        if (iM46076a < bArr.length) {
            return false;
        }
        byte[] bArr2 = new byte[bArr.length];
        c4177ah.m46083a(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // com.applovin.impl.AbstractC4404gl
    /* JADX INFO: renamed from: a */
    protected long mo47698a(C4177ah c4177ah) {
        return m48301b(m52512a(c4177ah.m46087c()));
    }

    @Override // com.applovin.impl.AbstractC4404gl
    /* JADX INFO: renamed from: a */
    protected void mo47699a(boolean z2) {
        super.mo47699a(z2);
        if (z2) {
            this.f58710n = false;
        }
    }

    @Override // com.applovin.impl.AbstractC4404gl
    /* JADX INFO: renamed from: a */
    protected boolean mo47700a(C4177ah c4177ah, long j3, AbstractC4404gl.b bVar) {
        if (this.f58710n) {
            AbstractC4198b1.m46363a(bVar.f54760a);
            boolean z2 = c4177ah.m46098j() == 1332770163;
            c4177ah.m46093f(0);
            return z2;
        }
        byte[] bArrCopyOf = Arrays.copyOf(c4177ah.m46087c(), c4177ah.m46090e());
        bVar.f54760a = new C4318e9.b().m47560f(MimeTypes.AUDIO_OPUS).m47553c(AbstractC5131tg.m52650b(bArrCopyOf)).m47568n(48000).m47547a(AbstractC5131tg.m52648a(bArrCopyOf)).m47549a();
        this.f58710n = true;
        return true;
    }
}
