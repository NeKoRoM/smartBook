package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.VO */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8963VO extends AbstractC8520OE {
    public final TextView A00;
    public final TextView A01;
    public static final int A02 = (int) (AbstractC8345LP.A02 * 36.0f);
    public static final int A05 = (int) (AbstractC8345LP.A02 * 4.0f);
    public static final int A03 = (int) (AbstractC8345LP.A02 * 8.0f);
    public static final int A04 = (int) (AbstractC8345LP.A02 * 4.0f);

    public C8963VO(C9237Zs c9237Zs, int i3, C71551O c71551o, boolean z2, String str, InterfaceC8208J7 interfaceC8208J7, InterfaceC8409MR interfaceC8409MR, C8738Rk c8738Rk, C8377Lv c8377Lv, C71601T c71601t) {
        super(c9237Zs, i3, c71551o, z2, str, interfaceC8208J7, interfaceC8409MR, c8738Rk, c8377Lv, c71601t, false, "");
        setOrientation(0);
        setPadding(A05, A05, A05, A05);
        this.A01 = A02(-16448251, 13, true);
        this.A00 = A02(-10131605, 12, false);
        this.A06.addView(A01(i3), new LinearLayout.LayoutParams(-1, -2));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.weight = 1.0f;
        addView(this.A06, layoutParams);
        this.A08.setPadding(A03, 0, A03, 0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, A02);
        layoutParams2.gravity = 17;
        addView(this.A08, layoutParams2);
    }

    private LinearLayout A01(int i3) {
        LinearLayout linearLayout = new LinearLayout(this.A07);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(A04, 0, A04, 0);
        linearLayout.addView(this.A01, AbstractC8520OE.A0B);
        linearLayout.addView(this.A00, AbstractC8520OE.A0B);
        LinearLayout linearLayout2 = new LinearLayout(this.A07);
        linearLayout2.setOrientation(0);
        linearLayout2.addView(this.A09, new LinearLayout.LayoutParams(i3, i3));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 16;
        linearLayout2.addView(linearLayout, layoutParams);
        return linearLayout2;
    }

    private TextView A02(int i3, int i4, boolean z2) {
        TextView textView = new TextView(this.A07);
        textView.setTextColor(i3);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        AbstractC8385M3.A0Y(textView, z2, i4);
        return textView;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8520OE
    public final void A0C() {
        super.A0C();
        this.A01.setOnClickListener(this.A05);
        this.A00.setOnClickListener(this.A05);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8520OE
    public final void A0D(int i3) {
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8520OE
    public void setInfo(C71531M c71531m, C71561P c71561p, String str, String str2, InterfaceC8355LZ interfaceC8355LZ, InterfaceC8522OG interfaceC8522OG) {
        super.setInfo(c71531m, c71561p, str, str2, interfaceC8355LZ, interfaceC8522OG);
        this.A01.setText(c71531m.A08());
        this.A00.setText(c71531m.A07());
        if (TextUtils.isEmpty(c71561p.A04())) {
            AbstractC8385M3.A0H(this.A08);
        }
    }
}
