package com.facebook.ads.redexgen.core;

import android.os.Bundle;
import com.facebook.ads.AdExperienceType;
import com.facebook.ads.InterfaceC7041Ad;
import com.facebook.ads.RewardData;
import com.facebook.ads.RewardedVideoAd;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fc */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7995Fc extends AbstractC9348bi {
    public static String[] A02 = {"eAQfPHHoyWilLfBxOFaJj1G06pGOxPq", "94FVrmFRVghPmyms9ar5cFWRdDurlkVe", "0NqQX4CUu3LD8PHaDMvmRAbh4clEtoM7", "DpSRaNejvtQ52XA7I6oeLqqk6ldlwRKU", "AVeirdKHq7BiC91JmOFjEM59wAwHTkmS", "1THCMBeh6DIPctxeAaB65wntvUu4aFha", "yEsJBiLTEnojRHdtAiiv5fZXbmAhiMSc", "YuG6RWvr5fcVmyx3SnaQUPOafyGz2fG"};
    public C9338bY A00;
    public final C9328bO A01;

    public C7995Fc(C9328bO c9328bO, String str) {
        super(c9328bO.A0B, str, A00(c9328bO));
        this.A01 = c9328bO;
    }

    public static C9327bN A00(C9328bO c9328bO) {
        return new C9327bN(c9328bO);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC9348bi
    public final void A08() {
        if (super.A01.A01) {
            this.A05.A5S();
        }
        if (this.A00 != null) {
            this.A00.destroy();
        }
        super.A00.AGM(EnumC71921z.A03);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC9348bi
    public final void A09() {
        this.A00 = new C9338bY(this.A01, this, A04());
        this.A00.A0J(this.A01.A05, this.A01.A02, this.A01.A08);
    }

    public final void A0D(InterfaceC7041Ad interfaceC7041Ad, String str, AdExperienceType adExperienceType, boolean z2) {
        if (super.A00.A5z()) {
            return;
        }
        this.A01.A02(interfaceC7041Ad);
        if (this.A00 != null) {
            this.A00.A0J(str, adExperienceType, z2);
            return;
        }
        this.A01.A05 = str;
        this.A01.A02 = adExperienceType;
        this.A01.A08 = z2;
        if (AbstractC8190Ip.A07(this.A02) && AbstractC8190Ip.A09(this.A02)) {
            A05();
        } else {
            A09();
        }
    }

    public final void A0E(RewardData rewardData) {
        this.A01.A03 = rewardData;
        if (super.A01.A01) {
            super.A01.A0F(2003, AbstractC72132K.A00(new Bundle(), rewardData));
        } else if (this.A00 != null) {
            this.A00.A0I(rewardData);
        }
    }

    public final boolean A0F() {
        if (this.A00 != null) {
            return this.A00.A0K();
        }
        return this.A01.A01 > 0 && C8376Lu.A00() > this.A01.A01;
    }

    public final boolean A0G() {
        if (this.A00 != null) {
            return this.A00.A0L();
        }
        return super.A00.A6J() == EnumC71921z.A05;
    }

    public final boolean A0H(InterfaceC7041Ad interfaceC7041Ad, RewardedVideoAd.RewardedVideoShowAdConfig rewardedVideoShowAdConfig) {
        int iA00 = ((C743961) rewardedVideoShowAdConfig).A00();
        long jA01 = ((C743961) rewardedVideoShowAdConfig).A01();
        if (super.A00.A60()) {
            return false;
        }
        this.A01.A02(interfaceC7041Ad);
        String[] strArr = A02;
        String str = strArr[7];
        String str2 = strArr[0];
        int length = str.length();
        int appOrientation = str2.length();
        if (length == appOrientation) {
            String[] strArr2 = A02;
            strArr2[5] = "m9KaRECdYgffkM0tCirP5ynC5R03VfN7";
            strArr2[6] = "WVyWW47u948M29zNqYDy5rdzHxlGG88k";
            if (super.A01.A01) {
                A0A(iA00);
                return true;
            }
            C9338bY c9338bY = this.A00;
            String[] strArr3 = A02;
            String str3 = strArr3[2];
            String str4 = strArr3[1];
            int iCharAt = str3.charAt(27);
            int appOrientation2 = str4.charAt(27);
            if (iCharAt != appOrientation2) {
                String[] strArr4 = A02;
                strArr4[7] = "SVQKcBS7FHKRAHC3EplGepZBNeGcwFJ";
                strArr4[0] = "IfCkczTPSOxE6DmqSLPQVuiWAstWVdL";
                if (c9338bY != null) {
                    return this.A00.A0M(iA00, jA01);
                }
                this.A00 = new C9338bY(this.A01, this, A04());
                this.A00.A0M(iA00, jA01);
                return false;
            }
        }
        throw new RuntimeException();
    }
}
