package com.facebook.ads.redexgen.core;

import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.A1 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7671A1 {
    public final int A00;
    public final long A01;
    public final long A02;
    public final AbstractC7692AM A03;
    public final C7952Et A04;
    public final TrackGroupArray A05;
    public final C8068Gp A06;
    public final Object A07;
    public final boolean A08;
    public volatile long A09;
    public volatile long A0A;

    public C7671A1(AbstractC7692AM abstractC7692AM, long j3, TrackGroupArray trackGroupArray, C8068Gp c8068Gp) {
        this(abstractC7692AM, null, new C7952Et(0), j3, C16907C.TIME_UNSET, 1, false, trackGroupArray, c8068Gp);
    }

    public C7671A1(AbstractC7692AM abstractC7692AM, Object obj, C7952Et c7952Et, long j3, long j4, int i3, boolean z2, TrackGroupArray trackGroupArray, C8068Gp c8068Gp) {
        this.A03 = abstractC7692AM;
        this.A07 = obj;
        this.A04 = c7952Et;
        this.A02 = j3;
        this.A01 = j4;
        this.A0A = j3;
        this.A09 = j3;
        this.A00 = i3;
        this.A08 = z2;
        this.A05 = trackGroupArray;
        this.A06 = c8068Gp;
    }

    public static void A00(C7671A1 c7671a1, C7671A1 c7671a2) {
        c7671a2.A0A = c7671a1.A0A;
        c7671a2.A09 = c7671a1.A09;
    }

    public final C7671A1 A01(int i3) {
        C7671A1 c7671a1 = new C7671A1(this.A03, this.A07, this.A04.A00(i3), this.A02, this.A01, this.A00, this.A08, this.A05, this.A06);
        A00(this, c7671a1);
        return c7671a1;
    }

    public final C7671A1 A02(int i3) {
        C7671A1 playbackInfo = new C7671A1(this.A03, this.A07, this.A04, this.A02, this.A01, i3, this.A08, this.A05, this.A06);
        A00(this, playbackInfo);
        return playbackInfo;
    }

    public final C7671A1 A03(AbstractC7692AM abstractC7692AM, Object obj) {
        C7671A1 playbackInfo = new C7671A1(abstractC7692AM, obj, this.A04, this.A02, this.A01, this.A00, this.A08, this.A05, this.A06);
        A00(this, playbackInfo);
        return playbackInfo;
    }

    public final C7671A1 A04(C7952Et c7952Et, long j3, long j4) {
        long j5 = j4;
        AbstractC7692AM abstractC7692AM = this.A03;
        Object obj = this.A07;
        if (!c7952Et.A01()) {
            j5 = C16907C.TIME_UNSET;
        }
        return new C7671A1(abstractC7692AM, obj, c7952Et, j3, j5, this.A00, this.A08, this.A05, this.A06);
    }

    public final C7671A1 A05(TrackGroupArray trackGroupArray, C8068Gp c8068Gp) {
        C7671A1 playbackInfo = new C7671A1(this.A03, this.A07, this.A04, this.A02, this.A01, this.A00, this.A08, trackGroupArray, c8068Gp);
        A00(this, playbackInfo);
        return playbackInfo;
    }

    public final C7671A1 A06(boolean z2) {
        C7671A1 playbackInfo = new C7671A1(this.A03, this.A07, this.A04, this.A02, this.A01, this.A00, z2, this.A05, this.A06);
        A00(this, playbackInfo);
        return playbackInfo;
    }
}
