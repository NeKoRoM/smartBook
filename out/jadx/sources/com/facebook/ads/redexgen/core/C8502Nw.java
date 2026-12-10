package com.facebook.ads.redexgen.core;

import android.widget.RelativeLayout;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nw */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8502Nw extends RelativeLayout {
    public static InterfaceC8409MR A05;
    public static byte[] A06;
    public static final int A07;
    public static final int A08;
    public static final int A09;
    public AbstractC9284ad A00;
    public C9237Zs A01;
    public C726238 A02;
    public C8935Uw A03;
    public C8535OT A04;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 60);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A06 = new byte[]{2, 32, 51, 46, 52, 50, 36, 45, 97, Ascii.f52489SI, 32, 53, 40, 55, 36, 97, 55, 40, 36, 54, 97, 32, 37, 36, 49, 53, 36, 51, 97, 40, 50, 47, 102, 53, 97, 34, 51, 36, 32, 53, 36, 37, 97, 49, 51, 46, 49, 36, 51, 45, 56, 67, 65, 74, 65, 86, 77, 71};
    }

    static {
        A02();
        A08 = (int) (AbstractC8345LP.A02 * 8.0f);
        A07 = A08 * 10;
        A09 = (int) (AbstractC8345LP.A02 * 15.0f);
        A05 = new C8934Uv();
    }

    public C8502Nw(C9237Zs c9237Zs) {
        super(c9237Zs);
        this.A01 = c9237Zs;
        this.A02 = new C726238(c9237Zs);
        AbstractC8385M3.A0K(this.A02);
        this.A00 = new C7981FM();
        this.A00.A0G(this.A02);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        addView(this.A02, layoutParams);
    }

    private ArrayList<C8650QK> A01(AbstractC9379cD abstractC9379cD) {
        if (abstractC9379cD == null) {
            return new ArrayList<>();
        }
        List<C71461F> listA1W = abstractC9379cD.A1W();
        ArrayList<C8650QK> arrayList = new ArrayList<>(listA1W.size());
        for (int i3 = 0; i3 < listA1W.size(); i3++) {
            arrayList.add(new C8650QK(i3, listA1W.size(), listA1W.get(i3)));
        }
        return arrayList;
    }

    public final void A04() {
        this.A02.setAdapter(null);
    }

    public final void A05(C9007W7 c9007w7, int i3) {
        ArrayList<C8650QK> arrayListA01 = A01(c9007w7.A0z());
        this.A02.setCardsInfo(arrayListA01);
        this.A03 = new C8935Uw(this.A01, arrayListA01, c9007w7.A0z(), this.A01.A01().A09(), c9007w7, A05, c9007w7.A0z().A1U(), this.A02.getCarouselCardBehaviorHelper(), null);
        this.A02.setAdapter(this.A03);
        if (i3 == 0) {
            i3 = AbstractC8345LP.A03.widthPixels;
        }
        this.A03.A0F(i3 - A07, 16, 0);
        this.A03.A06();
        setupDotsLayout(c9007w7, arrayListA01);
    }

    public final void A06(C8738Rk c8738Rk) {
        if (this.A03 != null) {
            this.A03.A0G(c8738Rk);
        } else {
            this.A01.A07().AA0(A00(51, 7, 24), AbstractC75628E.A1v, new C75638F(A00(0, 51, 125)));
        }
        this.A02.A1y(c8738Rk);
    }

    public static InterfaceC8409MR getDummyListener() {
        return A05;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        if (z2 && this.A03 != null) {
            this.A03.A0F((i5 - i3) - A07, 16, 0);
        }
        super.onLayout(z2, i3, i4, i5, i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUpLayoutForCardAtIndex(int i3) {
        if (this.A04 != null) {
            this.A04.A00(i3);
        }
    }

    private void setupDotsLayout(C9007W7 c9007w7, ArrayList<C8650QK> arrayList) {
        this.A02.getCarouselCardBehaviorHelper().A0Y(new C8933Uu(this));
        this.A04 = new C8535OT(this.A01, c9007w7.A0z().A1O().A01(), arrayList.size());
        AbstractC8385M3.A0K(this.A04);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(3, this.A02.getId());
        layoutParams.setMargins(0, A09, 0, 0);
        addView(this.A04, layoutParams);
    }
}
