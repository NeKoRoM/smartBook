package com.google.android.exoplayer2.decoder;

import android.media.MediaCodec;
import androidx.annotation.RequiresApi;
import androidx.media3.decoder.AbstractC2570c;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class CryptoInfo {

    /* JADX INFO: renamed from: a */
    public byte[] f75006a;

    /* JADX INFO: renamed from: b */
    public byte[] f75007b;

    /* JADX INFO: renamed from: c */
    public int f75008c;

    /* JADX INFO: renamed from: d */
    public int[] f75009d;

    /* JADX INFO: renamed from: e */
    public int[] f75010e;

    /* JADX INFO: renamed from: f */
    public int f75011f;

    /* JADX INFO: renamed from: g */
    public int f75012g;

    /* JADX INFO: renamed from: h */
    public int f75013h;

    /* JADX INFO: renamed from: i */
    private final MediaCodec.CryptoInfo f75014i;

    /* JADX INFO: renamed from: j */
    private final PatternHolderV24 f75015j;

    @RequiresApi
    private static final class PatternHolderV24 {

        /* JADX INFO: renamed from: a */
        private final MediaCodec.CryptoInfo f75016a;

        /* JADX INFO: renamed from: b */
        private final MediaCodec.CryptoInfo.Pattern f75017b;

        private PatternHolderV24(MediaCodec.CryptoInfo cryptoInfo) {
            this.f75016a = cryptoInfo;
            this.f75017b = AbstractC2570c.m33394a(0, 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public void m69057b(int i3, int i4) {
            this.f75017b.set(i3, i4);
            this.f75016a.setPattern(this.f75017b);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CryptoInfo() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.f75014i = cryptoInfo;
        this.f75015j = Util.f80617a >= 24 ? new PatternHolderV24(cryptoInfo) : null;
    }

    /* JADX INFO: renamed from: a */
    public MediaCodec.CryptoInfo m69053a() {
        return this.f75014i;
    }

    /* JADX INFO: renamed from: b */
    public void m69054b(int i3) {
        if (i3 == 0) {
            return;
        }
        if (this.f75009d == null) {
            int[] iArr = new int[1];
            this.f75009d = iArr;
            this.f75014i.numBytesOfClearData = iArr;
        }
        int[] iArr2 = this.f75009d;
        iArr2[0] = iArr2[0] + i3;
    }

    /* JADX INFO: renamed from: c */
    public void m69055c(int i3, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2, int i4, int i5, int i6) {
        this.f75011f = i3;
        this.f75009d = iArr;
        this.f75010e = iArr2;
        this.f75007b = bArr;
        this.f75006a = bArr2;
        this.f75008c = i4;
        this.f75012g = i5;
        this.f75013h = i6;
        MediaCodec.CryptoInfo cryptoInfo = this.f75014i;
        cryptoInfo.numSubSamples = i3;
        cryptoInfo.numBytesOfClearData = iArr;
        cryptoInfo.numBytesOfEncryptedData = iArr2;
        cryptoInfo.key = bArr;
        cryptoInfo.iv = bArr2;
        cryptoInfo.mode = i4;
        if (Util.f80617a >= 24) {
            ((PatternHolderV24) Assertions.m73586e(this.f75015j)).m69057b(i5, i6);
        }
    }
}
