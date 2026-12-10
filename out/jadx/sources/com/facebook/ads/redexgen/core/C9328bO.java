package com.facebook.ads.redexgen.core;

import com.facebook.ads.AdExperienceType;
import com.facebook.ads.InterfaceC7041Ad;
import com.facebook.ads.RewardData;
import com.facebook.ads.RewardedVideoAdListener;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bO */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9328bO implements InterfaceC75277f {
    public int A00 = -1;
    public long A01 = -1;
    public AdExperienceType A02;
    public RewardData A03;
    public RewardedVideoAdListener A04;
    public String A05;
    public String A06;
    public String A07;
    public boolean A08;
    public InterfaceC7041Ad A09;
    public WeakReference<InterfaceC7041Ad> A0A;
    public final C9237Zs A0B;
    public final InterfaceC75868d A0C;
    public final String A0D;

    public C9328bO(C9237Zs c9237Zs, String str, InterfaceC7041Ad interfaceC7041Ad, InterfaceC75868d interfaceC75868d) {
        this.A0B = c9237Zs;
        this.A0D = str;
        this.A09 = interfaceC7041Ad;
        this.A0A = new WeakReference<>(interfaceC7041Ad);
        this.A0C = interfaceC75868d;
        c9237Zs.A0M(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.InterfaceC75277f
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final RewardedVideoAdListener A6I() {
        return this.A04;
    }

    public final C9237Zs A01() {
        return this.A0B;
    }

    public final void A02(InterfaceC7041Ad interfaceC7041Ad) {
        if (interfaceC7041Ad == null && !C8187Im.A0r(this.A0B)) {
            return;
        }
        this.A09 = interfaceC7041Ad;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC75277f
    public final InterfaceC7041Ad A6E() {
        return this.A09 != null ? this.A09 : this.A0A.get();
    }
}
