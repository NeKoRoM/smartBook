package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.TK */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8835TK extends AbstractC738256 implements InterfaceC8416MY {
    public C71601T A00;
    public AbstractC8737Rj A01;
    public C8738Rk A02;
    public C8738Rk A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final SparseBooleanArray A08;
    public final C9237Zs A09;
    public final AbstractC7757BP A0A;

    public C8835TK(AbstractC7757BP abstractC7757BP, SparseBooleanArray sparseBooleanArray, C8738Rk c8738Rk, int i3, int i4, int i5, int i6, C9237Zs c9237Zs, C71601T c71601t) {
        super(abstractC7757BP);
        this.A09 = c9237Zs;
        this.A0A = abstractC7757BP;
        this.A08 = sparseBooleanArray;
        this.A02 = c8738Rk;
        this.A04 = i3;
        this.A05 = i4;
        this.A06 = i5;
        this.A07 = i6;
        this.A00 = c71601t;
    }

    private void A0A(InterfaceC8208J7 interfaceC8208J7, C8377Lv c8377Lv, String str, C8650QK c8650qk) {
        if (this.A08.get(c8650qk.A02())) {
            return;
        }
        if (this.A03 != null) {
            this.A03.A0V();
            this.A03 = null;
        }
        this.A01 = new C8837TM(this, str, c8650qk, interfaceC8208J7, c8650qk.A04(), c8377Lv);
        this.A03 = new C8738Rk(this.A0A, 10, new WeakReference(this.A01), this.A09);
        this.A03.A0Y(false);
        this.A03.A0W(100);
        this.A03.A0X(100);
        this.A0A.setOnAssetsLoadedListener(new C8836TL(this, c8650qk));
    }

    public final void A0j(C8650QK c8650qk, InterfaceC8208J7 interfaceC8208J7, C74786f c74786f, C8377Lv c8377Lv, String str) {
        int iA02 = c8650qk.A02();
        this.A0A.setTag(-1593835536, Integer.valueOf(iA02));
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(this.A04, -2);
        int rightMargin = iA02 == 0 ? this.A05 : this.A06;
        int position = this.A07;
        marginLayoutParams.setMargins(rightMargin, 0, iA02 >= position + (-1) ? this.A05 : this.A06, 0);
        String imageUrl = c8650qk.A03().A0E().A07();
        String strA08 = c8650qk.A03().A0E().A08();
        this.A0A.setIsVideo(!TextUtils.isEmpty(strA08));
        if (this.A0A.A18()) {
            this.A0A.setVideoPlaceholderUrl(imageUrl);
            this.A0A.setVideoUrl(c74786f.A0S(strA08));
        } else {
            this.A0A.setImageUrl(imageUrl);
        }
        this.A0A.setLayoutParams(marginLayoutParams);
        this.A0A.setAdTitleAndDescription(c8650qk.A03().A0F().A08(), c8650qk.A03().A0F().A02());
        this.A0A.setCTAInfo(c8650qk.A03().A0G(), c8650qk.A04());
        this.A0A.A1B(c8650qk.A04());
        A0A(interfaceC8208J7, c8377Lv, str, c8650qk);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8416MY
    public final void AGH() {
        this.A0A.A13();
    }
}
