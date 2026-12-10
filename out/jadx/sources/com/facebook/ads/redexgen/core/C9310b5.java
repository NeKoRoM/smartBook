package com.facebook.ads.redexgen.core;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.b5 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9310b5 implements InterfaceC72673D {
    public static String[] A02 = {"gru2Lda4S7GCbNBLtOIdQEnlbYeRFwfL", "XnGCgKT7Pg2", "mKUX8sgZfunspLF5wjmFH8sDBtb3K48d", "jKk7kH4cQGBiDg5TKe33YqGV3AsPygQR", "TZdQK9usf81OKXIWMb61JsmxOZFMnA3k", "eyC2dzaRwXiJKVGsgdgz1meLL5sRgImY", "S4mkNNYHIh7xNNZ0OEskqLhCY0hDyySt", "ZXfiglEYlIOoTIuj216uQxYNuz12aQjw"};
    public final Rect A00 = new Rect();
    public final /* synthetic */ C72963h A01;

    public C9310b5(C72963h c72963h) {
        this.A01 = c72963h;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72673D
    public final C72993k ABA(View view, C72993k c72993k) {
        C72993k c72993kA06 = AbstractC72833T.A06(view, c72993k);
        if (c72993kA06.A07()) {
            return c72993kA06;
        }
        Rect rect = this.A00;
        rect.left = c72993kA06.A03();
        rect.top = c72993kA06.A05();
        rect.right = c72993kA06.A04();
        rect.bottom = c72993kA06.A02();
        int count = this.A01.getChildCount();
        for (int i3 = 0; i3 < count; i3++) {
            C72993k c72993kA05 = AbstractC72833T.A05(this.A01.getChildAt(i3), c72993kA06);
            rect.left = Math.min(c72993kA05.A03(), rect.left);
            rect.top = Math.min(c72993kA05.A05(), rect.top);
            rect.right = Math.min(c72993kA05.A04(), rect.right);
            rect.bottom = Math.min(c72993kA05.A02(), rect.bottom);
        }
        int i4 = rect.left;
        int i5 = rect.top;
        int i6 = rect.right;
        int i7 = rect.bottom;
        if (A02[1].length() != 11) {
            throw new RuntimeException();
        }
        String[] strArr = A02;
        strArr[6] = "4mRHs0uPE72ppwyI9I2NgTpzqE63n9j5";
        strArr[2] = "Zp0DshFYJF7gm0rY227qRNMYobzVhEjB";
        C72993k applied = c72993kA06.A06(i4, i5, i6, i7);
        return applied;
    }
}
