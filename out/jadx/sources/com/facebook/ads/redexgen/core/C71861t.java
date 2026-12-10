package com.facebook.ads.redexgen.core;

import com.facebook.ads.AdExperienceType;
import com.facebook.ads.CacheFlag;
import com.facebook.ads.RewardData;
import com.facebook.ads.internal.protocol.AdPlacementType;
import java.util.EnumSet;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1t */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C71861t {
    public static String[] A0E = {"e4QKd0vFJKlBfNQUlIHhfqQvs", "ktN6BUw9VrN2JTOHJ8TIrrXahMZ3fTmV", "DLbbL7kcZ5O", "9b4HlLYHdUSJ33wbgi9UrYdebMHGJs2L", "z1qfKPKzPcrrDsrmM", "3k9SvbOHIOGx0S2BWPTRCyg1cNUtQJE0", "0GDGJhxXKJqU0yOd0NeRuUkLVmalwgCj", "KW1MjCrhBg"};
    public int A00;
    public long A01;
    public RewardData A02;
    public EnumC8227JQ A03;
    public String A04;
    public String A05;
    public boolean A06;
    public final InterfaceC75868d A07;
    public final EnumC8244Jj A08;
    public final EnumC8246Jl A09;
    public final String A0A;
    public final EnumSet<CacheFlag> A0B;
    public final int A0C;
    public final AdPlacementType A0D;

    public C71861t(String str, EnumC8246Jl enumC8246Jl, AdPlacementType adPlacementType, EnumC8244Jj enumC8244Jj, int i3, InterfaceC75868d interfaceC75868d) {
        this(str, enumC8246Jl, adPlacementType, enumC8244Jj, i3, EnumSet.of(CacheFlag.NONE), interfaceC75868d);
    }

    public C71861t(String str, EnumC8246Jl enumC8246Jl, AdPlacementType adPlacementType, EnumC8244Jj enumC8244Jj, int i3, EnumSet<CacheFlag> cacheFlags, InterfaceC75868d interfaceC75868d) {
        this.A0A = str;
        this.A0D = adPlacementType;
        this.A08 = enumC8244Jj;
        this.A0C = i3;
        this.A0B = cacheFlags;
        this.A09 = enumC8246Jl;
        this.A00 = -1;
        this.A07 = interfaceC75868d;
    }

    public final C8267K6 A00(C9237Zs c9237Zs, C8251Jq c8251Jq, AdExperienceType adExperienceType) {
        return new C8267K6(c9237Zs, this.A0A, this.A08 != null ? new C8361Lf(this.A08.A04(), this.A08.A03()) : null, this.A09, this.A0C, c8251Jq, AbstractC8367Ll.A01(C8187Im.A0L(c9237Zs)), this.A04, adExperienceType != null ? adExperienceType.getAdExperienceType() : null, this.A07);
    }

    public final Set<AdPlacementType> A01() {
        LinkedHashSet linkedHashSet = new LinkedHashSet(2);
        if (this.A0D == AdPlacementType.BANNER && this.A09 == EnumC8246Jl.A0D) {
            linkedHashSet.add(AdPlacementType.BANNER);
            AdPlacementType adPlacementType = AdPlacementType.MEDIUM_RECTANGLE;
            String[] strArr = A0E;
            if (strArr[4].length() == strArr[0].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0E;
            strArr2[4] = "dJCx3L7RUa0HYA9jO";
            strArr2[0] = "pYtnX6DZAplUTv76Lm34k0kqX";
            linkedHashSet.add(adPlacementType);
            return linkedHashSet;
        }
        if (this.A0D != null) {
            linkedHashSet.add(this.A0D);
            return linkedHashSet;
        }
        if (this.A08 == null) {
            linkedHashSet.add(AdPlacementType.NATIVE);
            return linkedHashSet;
        }
        if (this.A08 == EnumC8244Jj.A08) {
            linkedHashSet.add(AdPlacementType.INTERSTITIAL);
            return linkedHashSet;
        }
        linkedHashSet.add(AdPlacementType.BANNER);
        return linkedHashSet;
    }

    public final void A02(int i3) {
        this.A00 = i3;
    }

    public final void A03(long j3) {
        this.A01 = j3;
    }

    public final void A04(RewardData rewardData) {
        this.A02 = rewardData;
    }

    public final void A05(EnumC8227JQ enumC8227JQ) {
        this.A03 = enumC8227JQ;
    }

    public final void A06(String str) {
        this.A04 = str;
    }

    public final void A07(String str) {
        this.A05 = str;
    }

    public final void A08(boolean z2) {
        this.A06 = z2;
    }
}
