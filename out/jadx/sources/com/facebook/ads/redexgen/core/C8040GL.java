package com.facebook.ads.redexgen.core;

import android.content.res.Resources;
import android.widget.LinearLayout;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.facebook.ads.internal.settings.AdInternalSettings;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.GL */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8040GL<NativeViewabilityLogger> implements InterfaceC9407cf {
    public static byte[] A0J;
    public static String[] A0K = {"NhwOmA8H17maQr2Thm3XPPVG1xwEsLhZ", "rranxCubAcBFDRhPr2LDrxoK3htxcyeL", "LmhV8", "ZLGOK7uKxyyp5W3sNEqoBEODv8zXcPE1", "dNK0bBZMrDk2YJmjrhSzlk1RMTFmUAsD", "q33l17MPfjO0fzYSahPh7EE95Ux5x03H", "4VfBn9Mh4W5rafl7A4va0uDeREUgOp63", "NLrbv196ww605txiYhOndsfSQjY"};
    public static final String A0L;
    public InterfaceC71280x A00;
    public C71290y A01;
    public C9387cL A02;
    public C8006Fn A03;
    public C7941Ei A04;
    public InterfaceC8208J7 A05;
    public EnumC8244Jj A06;
    public InterfaceC8507O1 A08;
    public C8928Up A09;
    public C7755BN A0A;
    public AbstractC8737Rj A0B;
    public C8738Rk A0C;
    public String A0E;
    public final String A0I = UUID.randomUUID().toString();
    public boolean A0F = false;
    public boolean A0G = false;
    public boolean A0H = false;
    public C8377Lv A07 = new C8377Lv();
    public Boolean A0D = false;

    public static String A08(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0J, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 106);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0B() {
        A0J = new byte[]{Ascii.f52483FS, 40, 38, -25, Ascii.f52492US, Ascii.SUB, Ascii.f52483FS, Ascii.f52488RS, Ascii.ESC, 40, 40, 36, -25, Ascii.SUB, Ascii.f52484GS, 44, -25, Ascii.ESC, Ascii.SUB, 39, 39, Ascii.f52488RS, 43, -25, Ascii.f52483FS, 37, 34, Ascii.f52483FS, 36, Ascii.f52488RS, Ascii.f52484GS, -15, -30, -11, -15, -84, -27, -15, -22, -23, -21, -22, -36, -93, -82};
    }

    static {
        A0B();
        A0L = C8040GL.class.getSimpleName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.GL != com.facebook.ads.internal.adapters.FacebookBannerAdapter<NativeViewabilityLogger> */
    public void A0A() {
        if (this.A00 != null && this.A0A != null && this.A03 != null && this.A03.A19()) {
            this.A00.ABO(this, this.A0A);
        }
        if (this.A00 != null) {
            boolean z2 = this.A0F;
            if (A0K[1].charAt(21) == 'I') {
                throw new RuntimeException();
            }
            String[] strArr = A0K;
            strArr[6] = "pcQhCrMOoUvf1wSUiS8eXhj7G6bioSrh";
            strArr[4] = "JWZBC7ZhFf7k7YrTz5pa22tV9NT1Mc4w";
            if (z2 && (this.A0G || !this.A0H)) {
                InterfaceC71280x interfaceC71280x = this.A00;
                if (A0K[3].charAt(25) != 'G') {
                    A0K[3] = "irPj8aYnTZH6GsdLYSbTyVfXBLXHQnPh";
                    interfaceC71280x.ABO(this, this.A09);
                } else {
                    A0K[3] = "5PA9hoTjlgD01Tr6eTkR8jxCvDfXc2RO";
                    interfaceC71280x.ABO(this, this.A09);
                }
            }
        }
        this.A04.A0E().A44(this.A00 != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.GL != com.facebook.ads.internal.adapters.FacebookBannerAdapter<NativeViewabilityLogger> */
    public void A0C(int i3, C75818X c75818x) {
        C9404cc c9404cc = new C9404cc(this);
        this.A0A = new C7755BN(this.A04, this.A05, c9404cc, this.A03, A08(0, 31, 79), 2, this.A07);
        this.A0B = new C9403cb(this);
        this.A0C = new C8738Rk(this.A0A, c75818x.A04(), c75818x.A09(), true, new WeakReference(this.A0B), this.A04);
        this.A0C.A0W(this.A03.A0O());
        this.A0C.A0X(this.A03.A0P());
        this.A0A.setVisibility(0);
        this.A04.getResources();
        this.A0A.setLayoutParams(new LinearLayout.LayoutParams(-1, i3));
        this.A0A.AGz();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.GL != com.facebook.ads.internal.adapters.FacebookBannerAdapter<NativeViewabilityLogger> */
    private void A0F(C75818X c75818x, JSONObject jSONObject, EnumC8244Jj enumC8244Jj) {
        this.A0G = false;
        C9389cN c9389cNA00 = C9389cN.A00(this.A04, jSONObject);
        this.A0E = c9389cNA00.A6r();
        if (AbstractC71170l.A06(this.A04, c9389cNA00, this.A05)) {
            this.A04.A0E().A4g();
            this.A00.ACN(this, C8242Jg.A00(AdErrorType.NO_FILL));
            return;
        }
        this.A08 = new C8043GO(this, c9389cNA00);
        this.A09 = new C8928Up(this.A04, (WeakReference<InterfaceC8507O1>) new WeakReference(this.A08), c75818x.A04(), A6r());
        this.A09.A0G(c75818x.A07(), c75818x.A08());
        AbstractC71230s impressionHelper = new C9402ca(this);
        this.A02 = new C9387cL(this.A04, this.A05, this.A09, this.A09.getViewabilityChecker(), impressionHelper, enumC8244Jj);
        this.A02.A08(c9389cNA00);
        this.A09.loadDataWithBaseURL(AbstractC8510O4.A01(AdInternalSettings.getUrlPrefix()), c9389cNA00.A04(), A08(31, 9, 19), A08(40, 5, 12), null);
        this.A0F = true;
        A0A();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0053 A[PHI: r1
      0x0053: PHI (r1v13 int) = (r1v10 int), (r1v17 int) binds: [B:20:0x0079, B:12:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:15:0x005f  */
    /* JADX WARN: Code duplicated, block: B:17:0x0062  */
    /* JADX WARN: Code duplicated, block: B:23:0x007e  */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.GL != com.facebook.ads.internal.adapters.FacebookBannerAdapter<NativeViewabilityLogger> */
    private void A0G(EnumC8244Jj enumC8244Jj, C75818X c75818x) {
        int i3;
        int bannerHeight;
        if (this.A03 != null) {
            InterfaceC8208J7 interfaceC8208J7 = this.A05;
            if (A0K[1].charAt(21) == 'I') {
                throw new RuntimeException();
            }
            String[] strArr = A0K;
            strArr[6] = "0asQ5nS3mEJJFXqECkaJp8czAINd5ojj";
            strArr[4] = "wkfCN0fAVUFan65EWCqz3ffd3K2ZXjjS";
            if (interfaceC8208J7 == null) {
                return;
            }
            int iA03 = enumC8244Jj.A03();
            if (A0K[3].charAt(25) != 'G') {
                A0K[5] = "7AAzPingpmVfFCqSXKHauNoNKo9Xv93Z";
                i3 = (int) (iA03 * Resources.getSystem().getDisplayMetrics().density);
                if (C8187Im.A26(this.A04)) {
                    bannerHeight = C744365.A0A(this.A03.A0o()) ? 1 : 0;
                }
                if (bannerHeight == 0) {
                    A0C(i3, c75818x);
                } else {
                    new C744365(new C74786f(this.A04), this.A03.A0o(), this.A03.A0c(), this.A03.A0l(), true, new C9406ce(this, i3, c75818x, this)).A0B();
                }
            }
            i3 = (int) (iA03 * Resources.getSystem().getDisplayMetrics().density);
            if (C8187Im.A26(this.A04)) {
                if (C744365.A0A(this.A03.A0o())) {
                }
            }
            if (bannerHeight == 0) {
                A0C(i3, c75818x);
            } else {
                new C744365(new C74786f(this.A04), this.A03.A0o(), this.A03.A0c(), this.A03.A0l(), true, new C9406ce(this, i3, c75818x, this)).A0B();
            }
            if (bannerHeight == 0) {
                A0C(i3, c75818x);
            } else {
                new C744365(new C74786f(this.A04), this.A03.A0o(), this.A03.A0c(), this.A03.A0l(), true, new C9406ce(this, i3, c75818x, this)).A0B();
            }
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.GL != com.facebook.ads.internal.adapters.FacebookBannerAdapter<NativeViewabilityLogger> */
    @Override // com.facebook.ads.redexgen.core.InterfaceC71200p
    public final String A6r() {
        return this.A0E;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.GL != com.facebook.ads.internal.adapters.FacebookBannerAdapter<NativeViewabilityLogger> */
    @Override // com.facebook.ads.redexgen.core.InterfaceC71200p
    public final AdPlacementType A82() {
        if (C8187Im.A14(this.A04)) {
            EnumC8244Jj enumC8244Jj = this.A06;
            String[] strArr = A0K;
            if (strArr[2].length() == strArr[7].length()) {
                throw new RuntimeException();
            }
            A0K[0] = "gRyzGCsQg6apk2eHBZ3N290V4KDgGwY2";
            if (enumC8244Jj != null && this.A06 == EnumC8244Jj.A09) {
                return AdPlacementType.MEDIUM_RECTANGLE;
            }
        }
        return AdPlacementType.BANNER;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.GL != com.facebook.ads.internal.adapters.FacebookBannerAdapter<NativeViewabilityLogger> */
    @Override // com.facebook.ads.redexgen.core.InterfaceC9407cf
    public final void A9p(C7941Ei c7941Ei, InterfaceC8208J7 interfaceC8208J7, EnumC8244Jj enumC8244Jj, InterfaceC71280x interfaceC71280x, JSONObject jSONObject, C75818X c75818x) {
        c7941Ei.A0E().A43();
        this.A04 = c7941Ei;
        this.A05 = interfaceC8208J7;
        this.A00 = interfaceC71280x;
        this.A06 = enumC8244Jj;
        this.A0H = C8187Im.A1e(this.A04.getApplicationContext());
        this.A03 = C8006Fn.A02(jSONObject, this.A04);
        if (this.A03.A19()) {
            A0G(enumC8244Jj, c75818x);
        } else {
            A0F(c75818x, jSONObject, enumC8244Jj);
        }
        this.A01 = new C71290y(this.A04, this.A0I, this, interfaceC71280x);
        this.A01.A02();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.GL != com.facebook.ads.internal.adapters.FacebookBannerAdapter<NativeViewabilityLogger> */
    @Override // com.facebook.ads.redexgen.core.InterfaceC71200p
    public final boolean AH5() {
        return true;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.GL != com.facebook.ads.internal.adapters.FacebookBannerAdapter<NativeViewabilityLogger> */
    @Override // com.facebook.ads.redexgen.core.InterfaceC71200p
    public final void onDestroy() {
        this.A04.A0E().A41(this.A09 != null);
        if (this.A09 != null) {
            this.A09.destroy();
            this.A09 = null;
            this.A08 = null;
        }
        if (this.A01 != null) {
            this.A01.A03();
        }
    }
}
