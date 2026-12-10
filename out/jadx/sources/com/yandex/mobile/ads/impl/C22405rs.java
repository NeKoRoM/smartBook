package com.yandex.mobile.ads.impl;

import android.media.MediaCodec;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.media3.decoder.AbstractC2570c;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rs */
/* JADX INFO: loaded from: classes8.dex */
public final class C22405rs {

    /* JADX INFO: renamed from: a */
    @Nullable
    public byte[] f157965a;

    /* JADX INFO: renamed from: b */
    @Nullable
    public byte[] f157966b;

    /* JADX INFO: renamed from: c */
    public int f157967c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public int[] f157968d;

    /* JADX INFO: renamed from: e */
    @Nullable
    public int[] f157969e;

    /* JADX INFO: renamed from: f */
    public int f157970f;

    /* JADX INFO: renamed from: g */
    public int f157971g;

    /* JADX INFO: renamed from: h */
    public int f157972h;

    /* JADX INFO: renamed from: i */
    private final MediaCodec.CryptoInfo f157973i;

    /* JADX INFO: renamed from: j */
    @Nullable
    private final a f157974j;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rs$a */
    /* JADX INFO: loaded from: classes2.dex */
    @RequiresApi
    private static final class a {

        /* JADX INFO: renamed from: a */
        private final MediaCodec.CryptoInfo f157975a;

        /* JADX INFO: renamed from: b */
        private final MediaCodec.CryptoInfo.Pattern f157976b;

        private a(MediaCodec.CryptoInfo cryptoInfo) {
            this.f157975a = cryptoInfo;
            this.f157976b = AbstractC2570c.m33394a(0, 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m140491a(int i3, int i4) {
            this.f157976b.set(i3, i4);
            this.f157975a.setPattern(this.f157976b);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C22405rs() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.f157973i = cryptoInfo;
        this.f157974j = u12.f159069a >= 24 ? new a(cryptoInfo) : null;
    }

    /* JADX INFO: renamed from: a */
    public final MediaCodec.CryptoInfo m140488a() {
        return this.f157973i;
    }

    /* JADX INFO: renamed from: a */
    public final void m140489a(int i3) {
        if (i3 == 0) {
            return;
        }
        if (this.f157968d == null) {
            int[] iArr = new int[1];
            this.f157968d = iArr;
            this.f157973i.numBytesOfClearData = iArr;
        }
        int[] iArr2 = this.f157968d;
        iArr2[0] = iArr2[0] + i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m140490a(int i3, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2, int i4, int i5, int i6) {
        this.f157970f = i3;
        this.f157968d = iArr;
        this.f157969e = iArr2;
        this.f157966b = bArr;
        this.f157965a = bArr2;
        this.f157967c = i4;
        this.f157971g = i5;
        this.f157972h = i6;
        MediaCodec.CryptoInfo cryptoInfo = this.f157973i;
        cryptoInfo.numSubSamples = i3;
        cryptoInfo.numBytesOfClearData = iArr;
        cryptoInfo.numBytesOfEncryptedData = iArr2;
        cryptoInfo.key = bArr;
        cryptoInfo.iv = bArr2;
        cryptoInfo.mode = i4;
        if (u12.f159069a >= 24) {
            a aVar = this.f157974j;
            aVar.getClass();
            aVar.m140491a(i5, i6);
        }
    }
}
