package com.facebook.ads.redexgen.core;

import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.XW */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9094XW {
    public InterfaceC7792C0 A02;
    public Object A03;
    public String A04;
    public boolean A05;
    public final InterfaceC8077Gy A06;
    public int A01 = -1;
    public int A00 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;

    public C9094XW(InterfaceC8077Gy interfaceC8077Gy) {
        this.A06 = interfaceC8077Gy;
    }

    public final C9094XW A00(String str) {
        AbstractC8120Hf.A04(!this.A05);
        this.A04 = str;
        return this;
    }

    public final C7880DQ A01(Uri uri) {
        this.A05 = true;
        if (this.A02 == null) {
            this.A02 = new C9174Yr();
        }
        return new C7880DQ(uri, this.A06, this.A02, this.A01, this.A04, this.A00, this.A03);
    }
}
