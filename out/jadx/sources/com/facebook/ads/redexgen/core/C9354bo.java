package com.facebook.ads.redexgen.core;

import android.os.Handler;
import com.facebook.ads.AdSize;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.protocol.AdPlacementType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bo */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9354bo implements InterfaceC8269K8 {
    public static byte[] A0E;
    public static String[] A0F = {"gvO2SkJ6judPPNAAbU10EdMFrysfMOoq", "C8fayNw08H03MAMa0MYSKK0pyo1qSvcR", "zD", "tQ435k35SGtCPZ", "PU5xmRYaUesfDikXgdcM0c", "Sj", "IzP0LuOvX3krWKzZjoX9w767Mf8waFqk", "fiC8qpcDm8TluoxAfEpO8PomLrdxugFO"};
    public InterfaceC71901x A00;
    public C75808W A01;
    public String A02;
    public boolean A03;
    public final int A04;
    public final Handler A05;
    public final AdSize A06;
    public final C71250u A07;
    public final C9237Zs A08;
    public final InterfaceC8208J7 A09;
    public final EnumC8246Jl A0A;
    public final C8270K9 A0B;
    public final Runnable A0C;
    public final String A0D;

    public static String A03(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0E, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 81);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A0E = new byte[]{-47, -46, -125, -45, -49, -60, -58, -56, -48, -56, -47, -41, -125, -52, -47, -125, -43, -56, -42, -45, -46, -47, -42, -56};
    }

    static {
        A05();
        AbstractC8387M5.A02();
    }

    public C9354bo(C9237Zs c9237Zs, String str, EnumC8246Jl enumC8246Jl, AdSize adSize, int i3) {
        this.A08 = c9237Zs;
        this.A0D = str;
        this.A0A = enumC8246Jl;
        this.A06 = adSize;
        this.A04 = i3;
        this.A0B = new C8270K9(this.A08);
        this.A0B.A0Q(this);
        this.A07 = new C71250u();
        this.A03 = true;
        this.A05 = new Handler();
        this.A0C = new C7998Ff(this);
        this.A09 = c9237Zs.A09();
        DynamicLoaderFactory.makeLoader(this.A08).getInitApi().onAdLoadInvoked(this.A08);
    }

    private List<C9396cU> A04() {
        C75808W c75808w = this.A01;
        ArrayList arrayList = new ArrayList(c75808w.A02());
        for (C75788U c75788uA04 = c75808w.A04(); c75788uA04 != null; c75788uA04 = c75808w.A04()) {
            InterfaceC71200p interfaceC71200pA00 = this.A07.A00(this.A08, AdPlacementType.NATIVE);
            if (interfaceC71200pA00 != null && interfaceC71200pA00.A82() == AdPlacementType.NATIVE) {
                C9396cU nativeAdapter = (C9396cU) interfaceC71200pA00;
                nativeAdapter.A0L(this.A08, new C7999Fg(this, arrayList, nativeAdapter), this.A09, new C71871u(c75788uA04.A04(), c75808w.A05(), this.A0D, c75808w.A05().A0C()), C9007W7.A0K());
            }
        }
        return arrayList;
    }

    public final void A06() {
        this.A03 = false;
        this.A05.removeCallbacks(this.A0C);
    }

    public final void A07() {
        try {
            this.A0B.A0P(new C8267K6(this.A08, this.A0D, this.A06 != null ? new C8361Lf(this.A06.getWidth(), this.A06.getHeight()) : null, this.A0A, this.A04, new C8251Jq(this.A08, null, null, null), AbstractC8367Ll.A01(C8187Im.A0L(this.A08)), this.A02, null, new C9347bh()));
        } catch (C8243Jh e3) {
            ABs(C8242Jg.A02(e3));
        }
    }

    public final void A08(InterfaceC71901x interfaceC71901x) {
        this.A00 = interfaceC71901x;
    }

    public final void A09(String str) {
        this.A02 = str;
    }

    public final boolean A0A() {
        return this.A01 == null || this.A01.A0H();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8269K8
    public final void ABs(C8242Jg c8242Jg) {
        if (this.A03) {
            this.A05.postDelayed(this.A0C, 1800000L);
        }
        if (this.A00 != null) {
            this.A00.ABs(c8242Jg);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8269K8
    public final void ADj(C8994Vu c8994Vu) {
        C75808W c75808wA00 = c8994Vu.A00();
        if (c75808wA00 != null) {
            if (this.A03) {
                long jA0A = c75808wA00.A05().A0A();
                if (jA0A == 0) {
                    jA0A = 1800000;
                }
                this.A05.postDelayed(this.A0C, jA0A);
            }
            this.A01 = c75808wA00;
            List<C9396cU> listA04 = A04();
            if (this.A00 != null) {
                boolean zIsEmpty = listA04.isEmpty();
                String[] strArr = A0F;
                if (strArr[7].charAt(9) == strArr[6].charAt(9)) {
                    throw new RuntimeException();
                }
                A0F[0] = "Ma8ASQR7F1ZvPn5hHoXinNcVvjUetiuh";
                if (zIsEmpty) {
                    this.A00.ABs(C8242Jg.A01(AdErrorType.NO_FILL, A03(0, 0, 63)));
                    return;
                } else {
                    this.A00.ACq(listA04);
                    return;
                }
            }
            return;
        }
        throw new IllegalStateException(A03(0, 24, 18));
    }
}
