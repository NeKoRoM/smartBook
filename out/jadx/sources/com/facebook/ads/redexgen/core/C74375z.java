package com.facebook.ads.redexgen.core;

import android.content.Context;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.AdError;
import com.facebook.ads.AdExperienceType;
import com.facebook.ads.ExtraHints;
import com.facebook.ads.InterfaceC7041Ad;
import com.facebook.ads.RewardData;
import com.facebook.ads.RewardedVideoAd;
import com.facebook.ads.RewardedVideoAdListener;
import com.facebook.ads.internal.api.RewardedVideoAdApi;
import com.facebook.ads.internal.context.Repairable;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.util.Arrays;
import java.util.UUID;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5z */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C74375z implements RewardedVideoAdApi, Repairable {
    public static byte[] A04;
    public static String[] A05 = {"k8yEFjaDDmJNEMKVrce3vEWkKDhb9GrD", "5HJZEEaowyWiZ6x5JcW91LnqKILZK9iv", "JCdbC5zohUOjfclxz", "cbOkRGwJ0he66t85Zev39Ck1DLyP", "QnWh1EoQaEskbAIVlUx7Y0ywxM6b", "GMmjAnpO", "8CCIVLGxcMAoQXrfALv1hDyohO9DfryR", "UYxyoZ6BjjTfNK3ar4eEie7WMpDsFwCV"};
    public final InterfaceC7041Ad A00;
    public final C9328bO A01;
    public final C7995Fc A02;
    public final C9237Zs A03;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 9);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A04 = new byte[]{120, 124, 121, 122, 45, 122, 123, Ascii.f52483FS, Ascii.SYN, Ascii.f52488RS, Ascii.f52481EM, 76, 73, 73, 75, 101, 102, 48, 53, 96, 103, 55, 102, 94, 121, 99, 114, 101, 121, 118, 123, 55, 114, 101, 101, 120, 101, 57, Ascii.f52484GS, 47, Ascii.CAN, 10, Ascii.f52483FS, Ascii.f52489SI, Ascii.f52481EM, Ascii.CAN, Ascii.f52481EM, 93, Ascii.f52493VT, Ascii.DC4, Ascii.f52481EM, Ascii.CAN, Ascii.DC2, 93, Ascii.f52483FS, Ascii.f52481EM, 93, Ascii.f52481EM, Ascii.CAN, Ascii.f52490SO, 9, Ascii.f52489SI, Ascii.DC2, 4, Ascii.CAN, Ascii.f52481EM, 105, 94, 76, 90, 73, 95, 94, 95, Ascii.ESC, 77, 82, 95, 94, 84, Ascii.ESC, 90, 95, Ascii.ESC, 87, 84, 90, 95, Ascii.ESC, 73, 94, 74, 78, 94, 72, 79, 94, 95, 59, Ascii.f52482FF, Ascii.f52488RS, 8, Ascii.ESC, Ascii.f52480CR, Ascii.f52482FF, Ascii.f52480CR, 73, Ascii.f52492US, 0, Ascii.f52480CR, Ascii.f52482FF, 6, 73, 8, Ascii.f52480CR, 73, Ascii.SUB, 1, 6, Ascii.f52488RS, 73, 10, 8, 5, 5, Ascii.f52482FF, Ascii.f52480CR, Ascii.DLE, 64, Ascii.SYN, Ascii.DLE, 71, Ascii.SYN, 68, 66, 67, 85, 82, 84, 73, 95, 73, 74, 68, 65, 100, 65, Ascii.SYN, Ascii.f52480CR, 10, Ascii.DC2};
    }

    static {
        A01();
    }

    public C74375z(Context context, String str, InterfaceC7041Ad interfaceC7041Ad) {
        this.A00 = interfaceC7041Ad;
        String string = UUID.randomUUID().toString();
        this.A03 = C74135b.A07(context, string);
        InterfaceC70980S interfaceC70980SA0E = this.A03.A0E();
        String adId = AdPlacementType.REWARDED_VIDEO.toString();
        interfaceC70980SA0E.A3E(adId, str);
        this.A01 = new C9328bO(this.A03, str, this.A00, new C9347bh());
        this.A03.A0N(this);
        this.A02 = new C7995Fc(this.A01, string);
    }

    @Override // com.facebook.ads.internal.api.RewardedVideoAdApi, com.facebook.ads.FullScreenAd
    /* JADX INFO: renamed from: A02, reason: merged with bridge method [inline-methods] */
    public final C743860 buildLoadAdConfig() {
        return new C743860(this);
    }

    @Override // com.facebook.ads.internal.api.RewardedVideoAdApi, com.facebook.ads.FullScreenAd
    /* JADX INFO: renamed from: A03, reason: merged with bridge method [inline-methods] */
    public final C743961 buildShowAdConfig() {
        return new C743961();
    }

    public final void A04() {
        if (C8187Im.A2B(this.A03)) {
            return;
        }
        this.A02.A08();
        this.A03.A0E().A3F();
    }

    public final void A05(RewardData rewardData) {
        this.A02.A0E(rewardData);
    }

    public final void A06(RewardedVideoAdListener rewardedVideoAdListener) {
        this.A01.A04 = rewardedVideoAdListener;
        this.A03.A0E().A37(rewardedVideoAdListener != null);
        String[] strArr = A05;
        if (strArr[1].charAt(24) != strArr[0].charAt(24)) {
            throw new RuntimeException();
        }
        A05[6] = "1SRpemADNZd8xb9i9fuLSYNF0AwY2Tu2";
    }

    public final void A07(String str, AdExperienceType adExperienceType, boolean z2) {
        if (str == null) {
            this.A03.A0E().A3B();
        } else {
            C9237Zs c9237Zs = this.A03;
            if (A05[6].charAt(25) == 'H') {
                throw new RuntimeException();
            }
            String[] strArr = A05;
            strArr[3] = "67CWYk6q7caxeYWX3cgidRuGJDEH";
            strArr[4] = "JzT9b8y5FiDfchRrDecE58hhFV9F";
            c9237Zs.A0E().A3A();
        }
        this.A02.A0D(this.A00, str, adExperienceType, z2);
        this.A03.A0E().A39();
    }

    public final boolean A08(RewardedVideoAd.RewardedVideoShowAdConfig rewardedVideoShowAdConfig) {
        this.A03.A0E().A3K();
        boolean zA0H = this.A02.A0H(this.A00, rewardedVideoShowAdConfig);
        this.A03.A0E().A3J(zA0H);
        return zA0H;
    }

    @Override // com.facebook.ads.internal.api.RewardedVideoAdApi, com.facebook.ads.InterfaceC7041Ad
    public final void destroy() {
        AbstractC8255Ju.A05(A00(TsExtractor.TS_STREAM_TYPE_SPLICE_INFO, 7, 47), A00(39, 27, 116), A00(127, 7, 122));
        A04();
    }

    public final void finalize() {
        this.A02.A07();
    }

    @Override // com.facebook.ads.internal.api.RewardedVideoAdApi, com.facebook.ads.InterfaceC7041Ad
    public final String getPlacementId() {
        return this.A01.A0D;
    }

    @Override // com.facebook.ads.internal.api.RewardedVideoAdApi
    public final int getVideoDuration() {
        return this.A01.A00;
    }

    @Override // com.facebook.ads.InterfaceC7041Ad
    public final boolean isAdInvalidated() {
        boolean zA0F = this.A02.A0F();
        this.A03.A0E().A5E(zA0F);
        return zA0F;
    }

    @Override // com.facebook.ads.internal.api.RewardedVideoAdApi
    public final boolean isAdLoaded() {
        return this.A02.A0G();
    }

    @Override // com.facebook.ads.internal.api.RewardedVideoAdApi, com.facebook.ads.InterfaceC7041Ad
    public final void loadAd() {
        AbstractC8255Ju.A05(A00(141, 6, 44), A00(66, 32, 50), A00(7, 8, 38));
        A07(null, null, true);
    }

    @Override // com.facebook.ads.internal.api.RewardedVideoAdApi
    public final void loadAd(RewardedVideoAd.RewardedVideoLoadAdConfig rewardedVideoLoadAdConfig) {
        ((C743860) rewardedVideoLoadAdConfig).A00();
    }

    @Override // com.facebook.ads.internal.context.Repairable
    public final void repair(Throwable th) {
        if (this.A01.A04 != null) {
            this.A01.A04.onError(this.A00, new AdError(2001, A00(23, 16, 30) + AbstractC8367Ll.A03(this.A01.A0B, th)));
        }
    }

    @Override // com.facebook.ads.internal.api.RewardedVideoAdApi, com.facebook.ads.InterfaceC7041Ad
    @Deprecated
    public final void setExtraHints(ExtraHints extraHints) {
        this.A01.A06 = extraHints.getHints();
        this.A01.A07 = extraHints.getMediationData();
    }

    @Override // com.facebook.ads.internal.api.RewardedVideoAdApi, com.facebook.ads.FullScreenAd
    public final boolean show() {
        AbstractC8255Ju.A05(A00(147, 4, 108), A00(98, 29, 96), A00(0, 7, 64));
        return A08(new C743961().withAppOrientation(-1).build());
    }

    @Override // com.facebook.ads.internal.api.RewardedVideoAdApi
    public final boolean show(RewardedVideoAd.RewardedVideoShowAdConfig rewardedVideoShowAdConfig) {
        AbstractC8255Ju.A05(A00(147, 4, 108), A00(98, 29, 96), A00(15, 8, 88));
        return A08(rewardedVideoShowAdConfig);
    }
}
