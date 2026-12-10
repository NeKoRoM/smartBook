package com.facebook.ads.redexgen.core;

import android.graphics.PointF;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.FM */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7981FM extends AbstractC9284ad {
    public static String[] A02 = {"ZvwGPtqIyq", "yiAZi4T0ry", "MW2e2TOPDP9pjEe4rTD", "HlrRgmhjIEURNOsi3rdB558cP", "dU7euze3hj2U1ev62XjIRTQ2vrQriAnf", "8gl08jl5gi3EpiFcU", "SXjkVQ4wGxN0zpwvt09Xfw5qzXSeRw0d", "Y5nQdyuIxyo1Orqk0oN6DnQ8XCev4LBn"};
    public AbstractC73484Y A00;
    public AbstractC73484Y A01;

    private int A00(AbstractC73644o abstractC73644o, View view, AbstractC73484Y abstractC73484Y) {
        int containerCenter;
        int iA0F = abstractC73484Y.A0F(view) + (abstractC73484Y.A0D(view) / 2);
        if (abstractC73644o.A1T()) {
            int iA0A = abstractC73484Y.A0A();
            int childCenter = abstractC73484Y.A0B();
            containerCenter = iA0A + (childCenter / 2);
        } else {
            int childCenter2 = abstractC73484Y.A06();
            containerCenter = childCenter2 / 2;
        }
        return iA0F - containerCenter;
    }

    private View A01(AbstractC73644o abstractC73644o, AbstractC73484Y abstractC73484Y) {
        int i3;
        int iA0W = abstractC73644o.A0W();
        if (iA0W == 0) {
            return null;
        }
        View view = null;
        if (abstractC73644o.A1T()) {
            int iA0A = abstractC73484Y.A0A();
            int childCount = abstractC73484Y.A0B();
            i3 = iA0A + (childCount / 2);
        } else {
            int childCount2 = abstractC73484Y.A06();
            i3 = childCount2 / 2;
        }
        int i4 = Integer.MAX_VALUE;
        for (int i5 = 0; i5 < iA0W; i5++) {
            View viewA0t = abstractC73644o.A0t(i5);
            int iA0F = abstractC73484Y.A0F(viewA0t);
            int childCount3 = abstractC73484Y.A0D(viewA0t);
            int childCount4 = Math.abs((iA0F + (childCount3 / 2)) - i3);
            if (childCount4 < i4) {
                i4 = childCount4;
                String[] strArr = A02;
                String str = strArr[0];
                String str2 = strArr[1];
                int length = str.length();
                int childCount5 = str2.length();
                if (length != childCount5) {
                    throw new RuntimeException();
                }
                A02[5] = "j4bRVUHHACnikA";
                view = viewA0t;
            }
        }
        return view;
    }

    private View A02(AbstractC73644o abstractC73644o, AbstractC73484Y abstractC73484Y) {
        int iA0W = abstractC73644o.A0W();
        if (iA0W == 0) {
            return null;
        }
        View view = null;
        int i3 = Integer.MAX_VALUE;
        if (A02[7].charAt(21) == '9') {
            throw new RuntimeException();
        }
        A02[7] = "DwjJFjjR1ioErHTPj2QZ0AbXqU5bWHnc";
        for (int childCount = 0; childCount < iA0W; childCount++) {
            View viewA0t = abstractC73644o.A0t(childCount);
            int iA0F = abstractC73484Y.A0F(viewA0t);
            if (iA0F < i3) {
                i3 = iA0F;
                view = viewA0t;
            }
        }
        return view;
    }

    private AbstractC73484Y A03(AbstractC73644o abstractC73644o) {
        if (this.A00 == null || this.A00.A02 != abstractC73644o) {
            this.A00 = AbstractC73484Y.A00(abstractC73644o);
        }
        return this.A00;
    }

    private AbstractC73484Y A04(AbstractC73644o abstractC73644o) {
        if (this.A01 == null || this.A01.A02 != abstractC73644o) {
            this.A01 = AbstractC73484Y.A01(abstractC73644o);
        }
        return this.A01;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.ads.redexgen.core.AbstractC9284ad
    public final int A0C(AbstractC73644o abstractC73644o, int i3, int i4) {
        int iA0p;
        int centerPosition;
        int iA0Z = abstractC73644o.A0Z();
        if (iA0Z == 0) {
            return -1;
        }
        View viewA02 = null;
        if (abstractC73644o.A21()) {
            viewA02 = A02(abstractC73644o, A04(abstractC73644o));
        } else if (abstractC73644o.A20()) {
            viewA02 = A02(abstractC73644o, A03(abstractC73644o));
        }
        if (viewA02 == null || (iA0p = abstractC73644o.A0p(viewA02)) == -1) {
            return -1;
        }
        if (abstractC73644o.A20()) {
            centerPosition = i3 > 0 ? 1 : 0;
        } else {
            centerPosition = i4 > 0 ? 1 : 0;
        }
        boolean z2 = false;
        if (abstractC73644o instanceof InterfaceC737650) {
            int itemCount = iA0Z - 1;
            PointF pointFA4k = ((InterfaceC737650) abstractC73644o).A4k(itemCount);
            if (pointFA4k != null) {
                z2 = pointFA4k.x < 0.0f || pointFA4k.y < 0.0f;
            }
        }
        if (z2) {
            return centerPosition != 0 ? iA0p - 1 : iA0p;
        }
        return centerPosition != 0 ? iA0p + 1 : iA0p;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC9284ad
    public final View A0D(AbstractC73644o abstractC73644o) {
        if (abstractC73644o.A21()) {
            return A01(abstractC73644o, A04(abstractC73644o));
        }
        if (abstractC73644o.A20()) {
            View viewA01 = A01(abstractC73644o, A03(abstractC73644o));
            if (A02[4].charAt(24) != 'v') {
                throw new RuntimeException();
            }
            A02[5] = "ku3zp";
            return viewA01;
        }
        return null;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC9284ad
    public final C9298as A0E(AbstractC73644o abstractC73644o) {
        if (!(abstractC73644o instanceof InterfaceC737650)) {
            return null;
        }
        return new C7982FN(this, super.A00.getContext());
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC9284ad
    public final int[] A0H(AbstractC73644o abstractC73644o, View view) {
        int[] iArr = new int[2];
        if (abstractC73644o.A20()) {
            iArr[0] = A00(abstractC73644o, view, A03(abstractC73644o));
        } else {
            iArr[0] = 0;
        }
        if (abstractC73644o.A21()) {
            iArr[1] = A00(abstractC73644o, view, A04(abstractC73644o));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }
}
