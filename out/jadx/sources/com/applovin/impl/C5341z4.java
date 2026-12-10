package com.applovin.impl;

import android.media.MediaCodec;
import androidx.media3.decoder.AbstractC2570c;

/* JADX INFO: renamed from: com.applovin.impl.z4 */
/* JADX INFO: loaded from: classes11.dex */
public final class C5341z4 {

    /* JADX INFO: renamed from: a */
    public byte[] f60819a;

    /* JADX INFO: renamed from: b */
    public byte[] f60820b;

    /* JADX INFO: renamed from: c */
    public int f60821c;

    /* JADX INFO: renamed from: d */
    public int[] f60822d;

    /* JADX INFO: renamed from: e */
    public int[] f60823e;

    /* JADX INFO: renamed from: f */
    public int f60824f;

    /* JADX INFO: renamed from: g */
    public int f60825g;

    /* JADX INFO: renamed from: h */
    public int f60826h;

    /* JADX INFO: renamed from: i */
    private final MediaCodec.CryptoInfo f60827i;

    /* JADX INFO: renamed from: j */
    private final b f60828j;

    /* JADX INFO: renamed from: com.applovin.impl.z4$b */
    /* JADX INFO: loaded from: classes2.dex */
    private static final class b {

        /* JADX INFO: renamed from: a */
        private final MediaCodec.CryptoInfo f60829a;

        /* JADX INFO: renamed from: b */
        private final MediaCodec.CryptoInfo.Pattern f60830b;

        private b(MediaCodec.CryptoInfo cryptoInfo) {
            this.f60829a = cryptoInfo;
            this.f60830b = AbstractC2570c.m33394a(0, 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m54373a(int i3, int i4) {
            this.f60830b.set(i3, i4);
            this.f60829a.setPattern(this.f60830b);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C5341z4() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.f60827i = cryptoInfo;
        this.f60828j = AbstractC5288xp.f60487a >= 24 ? new b(cryptoInfo) : null;
    }

    /* JADX INFO: renamed from: a */
    public MediaCodec.CryptoInfo m54370a() {
        return this.f60827i;
    }

    /* JADX INFO: renamed from: a */
    public void m54371a(int i3) {
        if (i3 == 0) {
            return;
        }
        if (this.f60822d == null) {
            int[] iArr = new int[1];
            this.f60822d = iArr;
            this.f60827i.numBytesOfClearData = iArr;
        }
        int[] iArr2 = this.f60822d;
        iArr2[0] = iArr2[0] + i3;
    }

    /* JADX INFO: renamed from: a */
    public void m54372a(int i3, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2, int i4, int i5, int i6) {
        this.f60824f = i3;
        this.f60822d = iArr;
        this.f60823e = iArr2;
        this.f60820b = bArr;
        this.f60819a = bArr2;
        this.f60821c = i4;
        this.f60825g = i5;
        this.f60826h = i6;
        MediaCodec.CryptoInfo cryptoInfo = this.f60827i;
        cryptoInfo.numSubSamples = i3;
        cryptoInfo.numBytesOfClearData = iArr;
        cryptoInfo.numBytesOfEncryptedData = iArr2;
        cryptoInfo.key = bArr;
        cryptoInfo.iv = bArr2;
        cryptoInfo.mode = i4;
        if (AbstractC5288xp.f60487a >= 24) {
            ((b) AbstractC4198b1.m46363a(this.f60828j)).m54373a(i5, i6);
        }
    }
}
