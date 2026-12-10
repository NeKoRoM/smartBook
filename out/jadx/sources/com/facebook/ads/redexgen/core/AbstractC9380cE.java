package com.facebook.ads.redexgen.core;

import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cE */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC9380cE extends AbstractC73524c<C8970VW> {
    public static String[] A05 = {"BofGdT", "Cb8B81bPHxSAbCDzy4", "tLXqRIVVg6Ax3ByQPtTHAjuCLXMkMIv2", "Awqy8gsEnlsE3SarczMGKLCzZdtyeG5w", "c95zYEegXXkMe1M4f4KrlDKZ96YYHdKl", "dzB1VPy83al1mBxHBTo", "7fXNgxpNBgLKECdM7L4CyN3WmxsqHAeT", "HUwJOtf8ZOX36MmDYBkOhN0MiSikj2Pg"};
    public static final int A06 = (int) (AbstractC8345LP.A02 * 4.0f);
    public InterfaceC71411A A00;
    public final List<C9007W7> A01;
    public final int A02;
    public final C9237Zs A03;
    public final AbstractC8737Rj A04 = new C9382cG(this);

    public AbstractC9380cE(C72663C c72663c, List<C9007W7> list, C9237Zs c9237Zs) {
        this.A03 = c9237Zs;
        this.A02 = c72663c.getChildSpacing();
        this.A01 = list;
    }

    private ViewGroup.MarginLayoutParams A02(int i3) {
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -1);
        int i4 = this.A02;
        if (i3 == 0) {
            i4 *= 2;
        }
        int size = this.A01.size() - 1;
        String[] strArr = A05;
        if (strArr[3].charAt(2) == strArr[4].charAt(2)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A05;
        strArr2[7] = "KlchvvVcsY9zV3e8wqzNtTZQscUuxnqD";
        strArr2[1] = "gQBYn2ao1l5plthpQQ";
        marginLayoutParams.setMargins(i4, 0, i3 >= size ? this.A02 * 2 : this.A02, 0);
        return marginLayoutParams;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73524c
    public final int A0E() {
        return this.A01.size();
    }

    public final void A0F(ImageView imageView, int i3) {
        C9007W7 c9007w7 = this.A01.get(i3);
        C8231JU adCoverImage = c9007w7.getAdCoverImage();
        if (adCoverImage != null) {
            AsyncTaskC8926Un asyncTaskC8926UnA04 = new AsyncTaskC8926Un(imageView, this.A03).A04();
            asyncTaskC8926UnA04.A06(new C9381cF(this, i3, c9007w7));
            asyncTaskC8926UnA04.A07(adCoverImage.getUrl());
        }
    }

    public final void A0G(InterfaceC71411A interfaceC71411A) {
        this.A00 = interfaceC71411A;
    }

    public void A0H(C8970VW c8970vw, int i3) {
        c8970vw.A0j().setLayoutParams(A02(i3));
    }
}
