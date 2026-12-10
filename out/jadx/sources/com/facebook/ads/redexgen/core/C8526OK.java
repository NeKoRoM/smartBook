package com.facebook.ads.redexgen.core;

import android.content.res.Configuration;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.OK */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8526OK extends RelativeLayout {
    public static String[] A06 = {"5SHdRwFrRc5I045mD2ED8hkR", "u607MEARHNz8UhlPP1yTj4t381pEaF91", "vukf6ONNN7udfcALTJGLQQCjk2MRvNqz", "", "LcpvFkzcfh74Tt7JU5VGWxCVkX9ufVQR", "0vcUNZ0oTZNrvLONhpGozykOOsxw8rlk", "", "YDZhxKGTPmLilHONF7GF9MvjPIJLKPZP"};
    public final int A00;
    public final LinearLayout A01;
    public final C9377cB A02;
    public final C9237Zs A03;
    public final InterfaceC8208J7 A04;
    public final InterfaceC8409MR A05;

    public C8526OK(C9237Zs c9237Zs, C9377cB c9377cB, InterfaceC8208J7 interfaceC8208J7, InterfaceC8409MR interfaceC8409MR, int i3, int i4) {
        super(c9237Zs);
        this.A03 = c9237Zs;
        this.A02 = c9377cB;
        this.A04 = interfaceC8208J7;
        this.A05 = interfaceC8409MR;
        this.A00 = i3;
        this.A01 = new LinearLayout(c9237Zs);
        A00();
        addView(this.A01, new FrameLayout.LayoutParams(-1, -1));
        setLayoutOrientation(i4);
    }

    private void A00() {
        int i3 = 0;
        while (true) {
            int iA1K = this.A02.A1K();
            String[] strArr = A06;
            String str = strArr[2];
            String str2 = strArr[4];
            int iCharAt = str.charAt(18);
            int i4 = str2.charAt(18);
            if (iCharAt == i4) {
                throw new RuntimeException();
            }
            A06[7] = "iNncIzrUEB4NW29LDzlz6YUCQOx5Utak";
            if (i3 < iA1K) {
                C8925Um c8925Um = new C8925Um(this.A03, this.A02.A1N(i3), this.A04, this.A05);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
                layoutParams.weight = 1.0f;
                int i5 = C8925Um.A0C;
                int i6 = C8925Um.A0C;
                int i7 = C8925Um.A0C;
                int i8 = C8925Um.A0C;
                layoutParams.setMargins(i5, i6, i7, i8);
                c8925Um.setLayoutParams(layoutParams);
                this.A01.addView(c8925Um);
                i3++;
            } else {
                return;
            }
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        setLayoutOrientation(configuration.orientation);
    }

    private void setLayoutOrientation(int i3) {
        if (i3 != 1) {
            this.A01.setOrientation(0);
            this.A01.setPadding(0, this.A00, 0, (int) (((double) this.A00) * 0.25d));
        } else {
            this.A01.setOrientation(1);
            this.A01.setPadding(0, (int) (((double) this.A00) * 1.5d), 0, this.A00);
        }
    }
}
