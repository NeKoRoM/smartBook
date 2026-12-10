package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.audio.Ac3Util;
import com.google.android.exoplayer2.util.Assertions;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class TrueHdSampleRechunker {

    /* JADX INFO: renamed from: a */
    private final byte[] f75327a = new byte[10];

    /* JADX INFO: renamed from: b */
    private boolean f75328b;

    /* JADX INFO: renamed from: c */
    private int f75329c;

    /* JADX INFO: renamed from: d */
    private long f75330d;

    /* JADX INFO: renamed from: e */
    private int f75331e;

    /* JADX INFO: renamed from: f */
    private int f75332f;

    /* JADX INFO: renamed from: g */
    private int f75333g;

    /* JADX INFO: renamed from: a */
    public void m69379a(TrackOutput trackOutput, TrackOutput.CryptoData cryptoData) {
        if (this.f75329c > 0) {
            trackOutput.mo69333e(this.f75330d, this.f75331e, this.f75332f, this.f75333g, cryptoData);
            this.f75329c = 0;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m69380b() {
        this.f75328b = false;
        this.f75329c = 0;
    }

    /* JADX INFO: renamed from: c */
    public void m69381c(TrackOutput trackOutput, long j3, int i3, int i4, int i5, TrackOutput.CryptoData cryptoData) {
        Assertions.m73589h(this.f75333g <= i4 + i5, "TrueHD chunk samples must be contiguous in the sample queue.");
        if (this.f75328b) {
            int i6 = this.f75329c;
            int i7 = i6 + 1;
            this.f75329c = i7;
            if (i6 == 0) {
                this.f75330d = j3;
                this.f75331e = i3;
                this.f75332f = 0;
            }
            this.f75332f += i4;
            this.f75333g = i5;
            if (i7 >= 16) {
                m69379a(trackOutput, cryptoData);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m69382d(ExtractorInput extractorInput) {
        if (this.f75328b) {
            return;
        }
        extractorInput.peekFully(this.f75327a, 0, 10);
        extractorInput.resetPeekPosition();
        if (Ac3Util.m68658j(this.f75327a) == 0) {
            return;
        }
        this.f75328b = true;
    }
}
