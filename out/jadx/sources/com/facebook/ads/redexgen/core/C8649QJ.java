package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.QJ */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8649QJ extends LinearLayout {
    public static final int A04 = (int) (AbstractC8345LP.A02 * 32.0f);
    public static final int A05 = (int) (AbstractC8345LP.A02 * 8.0f);
    public TextView A00;
    public TextView A01;
    public C8536OU A02;
    public final C9237Zs A03;

    public C8649QJ(C9237Zs c9237Zs) {
        super(c9237Zs);
        this.A03 = c9237Zs;
        A00(c9237Zs);
    }

    private final void A00(C9237Zs c9237Zs) {
        setGravity(16);
        this.A02 = new C8536OU(c9237Zs);
        this.A02.setFullCircleCorners(true);
        LinearLayout.LayoutParams pageImageViewParams = new LinearLayout.LayoutParams(A04, A04);
        pageImageViewParams.setMargins(0, 0, A05, 0);
        addView(this.A02, pageImageViewParams);
        LinearLayout pageInfoView = new LinearLayout(c9237Zs);
        pageInfoView.setOrientation(1);
        this.A00 = new TextView(c9237Zs);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        AbstractC8385M3.A0Y(this.A00, true, 16);
        this.A00.setEllipsize(TextUtils.TruncateAt.END);
        this.A00.setSingleLine(true);
        this.A01 = new TextView(c9237Zs);
        AbstractC8385M3.A0Y(this.A01, false, 14);
        pageInfoView.addView(this.A00);
        pageInfoView.addView(this.A01);
        addView(pageInfoView, layoutParams);
    }

    public final void A01() {
        this.A02.setImageBitmap(null);
        this.A00.setText("");
        this.A01.setText("");
    }

    public final void A02(int i3, int i4) {
        this.A00.setTextColor(i3);
        this.A01.setTextColor(i4);
    }

    public void setPageDetails(C71661Z c71661z) {
        AsyncTaskC8926Un asyncTaskC8926Un = new AsyncTaskC8926Un(this.A02, this.A03);
        asyncTaskC8926Un.A05(A04, A04);
        asyncTaskC8926Un.A07(c71661z.A01());
        this.A00.setText(c71661z.A02());
        this.A01.setText(c71661z.A03());
    }
}
