package com.facebook.ads.redexgen.core;

import android.os.Bundle;
import com.facebook.ads.CacheFlag;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.RewardData;
import com.json.C14244x8;
import java.util.EnumSet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fd */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7996Fd extends AbstractC9348bi {
    public static final InterfaceC719825 A02 = new C9335bV();
    public C9341bb A00;
    public final C9337bX A01;

    public C7996Fd(C9337bX c9337bX, String str) {
        super(c9337bX.A05(), str, A02.A53(c9337bX));
        this.A01 = c9337bX;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC9348bi
    public final void A08() {
        if (this.A00 != null) {
            this.A00.destroy();
        }
        super.A00.AGM(EnumC71921z.A03);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC9348bi
    public final void A09() {
        this.A00 = new C9341bb(this.A01, this, A04());
        this.A00.A0G(this.A01.A0B(), this.A01.A07());
    }

    public final void A0D(InterstitialAd interstitialAd, EnumSet<CacheFlag> cacheFlags, String str) {
        if (super.A00.A5z()) {
            return;
        }
        this.A01.A0D(interstitialAd);
        if (this.A00 != null) {
            this.A00.A0G(cacheFlags, str);
            return;
        }
        this.A01.A0K(cacheFlags);
        this.A01.A0H(str);
        if (AbstractC8190Ip.A07(this.A02) && AbstractC8190Ip.A08(this.A02)) {
            A05();
        } else {
            A09();
        }
    }

    public final void A0E(RewardData rewardData) {
        this.A01.A0F(rewardData);
        if (super.A01.A01) {
            super.A01.A0F(C14244x8.f104564i, AbstractC72132K.A00(new Bundle(), rewardData));
        }
    }

    public final boolean A0F() {
        if (this.A00 != null) {
            return this.A00.A0H();
        }
        return this.A01.A00() > 0 && C8376Lu.A00() > this.A01.A00();
    }

    public final boolean A0G() {
        if (this.A00 != null) {
            return this.A00.A0I();
        }
        return super.A00.A6J() == EnumC71921z.A05;
    }

    public final boolean A0H(InterstitialAd interstitialAd, InterstitialAd.InterstitialShowAdConfig interstitialShowAdConfig) {
        if (super.A00.A60()) {
            return false;
        }
        this.A01.A0D(interstitialAd);
        if (super.A01.A01) {
            A0A(-1);
            return true;
        }
        if (this.A00 != null) {
            return this.A00.A0J();
        }
        this.A00 = new C9341bb(this.A01, this, A04());
        this.A00.A0J();
        return false;
    }
}
