package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.OB */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC8517OB {
    public static void A00(View view, boolean z2, View.OnClickListener onClickListener) {
        if (!z2) {
            view.setOnClickListener(onClickListener);
        } else {
            if (!z2) {
                return;
            }
            ViewOnClickListenerC8516OA viewOnClickListenerC8516OA = new ViewOnClickListenerC8516OA(onClickListener);
            view.setOnClickListener(viewOnClickListenerC8516OA);
            view.setOnTouchListener(new ViewOnTouchListenerC8515O9(viewOnClickListenerC8516OA));
        }
    }
}
