package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.TR */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8842TR extends AbstractC738256 implements InterfaceC8416MY {
    public static String[] A08 = {"biNTtjxa0xULALtZEUOcP", "rMVpYr4hwZgX", "y0rebd1hOaNR", "snwXdVXwO66aPvNuuMD2", "jxkMgVVp1g5", "Dcah1JX", "lglxOXHbCZFpcLf1TWQPAMUDis4zLCZx", "n80A5ryznQOlcAJIvKv7FeLq2ck19EHB"};
    public C71601T A00;
    public AbstractC8737Rj A01;
    public C8738Rk A02;
    public C8738Rk A03;
    public final int A04;
    public final SparseBooleanArray A05;
    public final C9237Zs A06;
    public final C7767BZ A07;

    public C8842TR(C7767BZ c7767bz, SparseBooleanArray sparseBooleanArray, C8738Rk c8738Rk, int i3, C9237Zs c9237Zs, C71601T c71601t) {
        super(c7767bz);
        this.A06 = c9237Zs;
        this.A07 = c7767bz;
        this.A05 = sparseBooleanArray;
        this.A02 = c8738Rk;
        this.A04 = i3;
        this.A00 = c71601t;
    }

    private void A0A(InterfaceC8208J7 interfaceC8208J7, C8377Lv c8377Lv, String str, C8650QK c8650qk) {
        if (this.A05.get(c8650qk.A02())) {
            return;
        }
        if (this.A03 != null) {
            this.A03.A0V();
            String[] strArr = A08;
            if (strArr[1].length() != strArr[2].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A08;
            strArr2[3] = "sEemyGdXpNnP2WRBMWcD";
            strArr2[0] = "kawPFcVLuq3VyedHvbBIc";
            this.A03 = null;
        }
        this.A01 = new C8844TT(this, str, c8650qk, interfaceC8208J7, c8650qk.A04(), c8377Lv);
        this.A03 = new C8738Rk(this.A07, 10, new WeakReference(this.A01), this.A06);
        this.A03.A0Y(false);
        this.A03.A0W(100);
        this.A03.A0X(100);
        this.A07.setOnAssetsLoadedListener(new C8843TS(this, c8650qk));
    }

    public final void A0j(C8650QK c8650qk, InterfaceC8208J7 interfaceC8208J7, C74786f c74786f, C8377Lv c8377Lv, String str, int i3, int i4, int i5) {
        int iA02 = c8650qk.A02();
        this.A07.setTag(-1593835536, Integer.valueOf(iA02));
        this.A07.setupNativeCtaExtension(c8650qk);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(i3, -2);
        int rightMargin = iA02 == 0 ? i5 : i4;
        if (iA02 < this.A04 - 1) {
            i5 = i4;
        }
        String[] strArr = A08;
        if (strArr[1].length() != strArr[2].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A08;
        strArr2[1] = "ng4t5bAKqCWK";
        strArr2[2] = "n9xBZs9SEWUc";
        marginLayoutParams.setMargins(rightMargin, 0, i5, 0);
        String strA07 = c8650qk.A03().A0E().A07();
        String strA08 = c8650qk.A03().A0E().A08();
        this.A07.setIsVideo(!TextUtils.isEmpty(strA08));
        if (this.A07.A18()) {
            this.A07.setVideoPlaceholderUrl(strA07);
            this.A07.setVideoUrl(c74786f.A0S(strA08));
        } else {
            this.A07.setImageUrl(strA07);
        }
        this.A07.setLayoutParams(marginLayoutParams);
        this.A07.setCTAInfo(c8650qk.A03().A0G(), c8650qk.A04());
        this.A07.A19(c8650qk.A04());
        A0A(interfaceC8208J7, c8377Lv, str, c8650qk);
    }

    public final void A0k(C8738Rk c8738Rk) {
        this.A02 = c8738Rk;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8416MY
    public final void AGH() {
        this.A07.A13();
    }
}
