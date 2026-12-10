package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.NW */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8476NW extends LinearLayout {
    public static final int A03 = (int) (AbstractC8345LP.A02 * 40.0f);
    public static final int A04 = (int) (AbstractC8345LP.A02 * 20.0f);
    public static final int A05 = (int) (AbstractC8345LP.A02 * 10.0f);
    public final C72252W A00;
    public final C9237Zs A01;
    public final InterfaceC8460NG A02;

    public C8476NW(C9237Zs c9237Zs, C72252W c72252w, InterfaceC8460NG interfaceC8460NG, EnumC8393MB enumC8393MB) {
        this(c9237Zs, c72252w, interfaceC8460NG, null, enumC8393MB);
    }

    public C8476NW(C9237Zs c9237Zs, C72252W c72252w, InterfaceC8460NG interfaceC8460NG, String str, EnumC8393MB enumC8393MB) {
        super(c9237Zs);
        this.A01 = c9237Zs;
        this.A00 = c72252w;
        this.A02 = interfaceC8460NG;
        setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        if (!TextUtils.isEmpty(str)) {
            View headerView = A01(str);
            headerView.setPadding(0, 0, 0, 0);
            View view = new View(getContext());
            view.setLayoutParams(new LinearLayout.LayoutParams(-1, 1));
            AbstractC8385M3.A0M(view, -10459280);
            addView(headerView, layoutParams);
            addView(view);
        }
        if (!TextUtils.isEmpty(this.A00.A03())) {
            View viewA00 = A00(enumC8393MB, this.A00.A03());
            viewA00.setPadding(0, A05, 0, A05);
            addView(viewA00, layoutParams);
        }
        C8482Nc c8482NcA03 = A03();
        c8482NcA03.setPadding(0, A05, 0, 0);
        addView(c8482NcA03, layoutParams);
    }

    private View A00(EnumC8393MB enumC8393MB, String str) {
        ImageView imageView = new ImageView(getContext());
        imageView.setColorFilter(-10459280);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(A04, A04);
        layoutParams.gravity = 16;
        imageView.setImageBitmap(AbstractC8394MC.A01(enumC8393MB));
        TextView textView = new TextView(getContext());
        AbstractC8385M3.A0Y(textView, true, 14);
        textView.setTextColor(-10459280);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        textView.setText(str);
        textView.setPadding(A05, 0, 0, 0);
        textView.setFocusable(true);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.addView(imageView, layoutParams);
        linearLayout.addView(textView, layoutParams2);
        return linearLayout;
    }

    private View A01(String str) {
        ImageView imageView = new ImageView(getContext());
        imageView.setColorFilter(-10459280);
        imageView.setImageBitmap(AbstractC8394MC.A01(EnumC8393MB.BACK_ARROW));
        imageView.setPadding(0, A05, A05 * 2, A05);
        LinearLayout.LayoutParams titleParams = new LinearLayout.LayoutParams(A03, A03);
        imageView.setOnClickListener(new ViewOnClickListenerC8474NU(this));
        TextView textView = new TextView(getContext());
        textView.setGravity(17);
        textView.setText(str);
        AbstractC8385M3.A0Y(textView, true, 16);
        textView.setTextColor(-14934495);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, 0, A03, 0);
        layoutParams.gravity = 17;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.addView(imageView, titleParams);
        linearLayout.addView(textView, layoutParams);
        return linearLayout;
    }

    private C8482Nc A03() {
        C8482Nc c8482Nc = new C8482Nc(this.A01);
        for (C72252W c72252w : this.A00.A05()) {
            C8462NI c8462ni = new C8462NI(this.A01);
            c8462ni.setData(c72252w.A04(), null);
            c8462ni.setOnClickListener(new ViewOnClickListenerC8475NV(this, c8462ni, c72252w));
            c8482Nc.addView(c8462ni);
        }
        return c8482Nc;
    }
}
