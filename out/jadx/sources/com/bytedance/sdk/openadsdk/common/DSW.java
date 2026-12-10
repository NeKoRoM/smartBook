package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.openadsdk.core.p176wN.C6826wN;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;

/* JADX INFO: loaded from: classes7.dex */
public class DSW extends LinearLayout {
    public DSW(Context context) {
        super(context);
        YFl();
    }

    private static ImageView YFl(Context context, float f3, float f4, float f5, float f6) {
        com.bytedance.sdk.openadsdk.core.p176wN.AlY alY = new com.bytedance.sdk.openadsdk.core.p176wN.AlY(context);
        alY.setClickable(true);
        alY.setFocusable(true);
        alY.setPadding(C6957GS.m60090tN(context, f5), C6957GS.m60090tN(context, f6), C6957GS.m60090tN(context, f5), C6957GS.m60090tN(context, f6));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(C6957GS.m60090tN(context, 40.0f), C6957GS.m60090tN(context, 44.0f));
        if (f3 > 0.0f) {
            layoutParams.leftMargin = C6957GS.m60090tN(context, f3);
        }
        if (f4 > 0.0f) {
            layoutParams.rightMargin = C6957GS.m60090tN(context, f4);
        }
        alY.setLayoutParams(layoutParams);
        return alY;
    }

    private void YFl() {
        Context context = getContext();
        setId(C6956GA.ZLB);
        setLayoutParams(new ViewGroup.LayoutParams(-1, C6957GS.m60090tN(context, 44.5f)));
        setBackgroundColor(-1);
        setClickable(true);
        setFocusable(true);
        setOrientation(1);
        View view = new View(context);
        view.setBackgroundColor(Color.parseColor("#1F161823"));
        addView(view, new LinearLayout.LayoutParams(-1, C6957GS.m60090tN(context, 0.5f)));
        C6826wN c6826wN = new C6826wN(context);
        c6826wN.setOrientation(0);
        addView(c6826wN, new LinearLayout.LayoutParams(-1, C6957GS.m60090tN(context, 44.0f)));
        ImageView imageViewYFl = YFl(context, 16.0f, 0.0f, 14.75f, 12.5f);
        imageViewYFl.setId(C6956GA.f67460UT);
        imageViewYFl.setImageResource(C6133qO.AlY(context, "tt_ad_arrow_backward"));
        c6826wN.addView(imageViewYFl);
        View view2 = new View(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, 0);
        layoutParams.weight = 1.0f;
        c6826wN.addView(view2, layoutParams);
        ImageView imageViewYFl2 = YFl(context, 8.0f, 0.0f, 14.75f, 12.5f);
        imageViewYFl2.setId(C6956GA.DjU);
        imageViewYFl2.setImageResource(C6133qO.AlY(context, "tt_ad_arrow_forward"));
        c6826wN.addView(imageViewYFl2);
        View view3 = new View(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, 0);
        layoutParams2.weight = 1.0f;
        c6826wN.addView(view3, layoutParams2);
        ImageView imageViewYFl3 = YFl(context, 8.0f, 0.0f, 10.0f, 12.0f);
        imageViewYFl3.setId(C6956GA.f67464YP);
        imageViewYFl3.setImageResource(C6133qO.AlY(context, "tt_ad_refresh"));
        c6826wN.addView(imageViewYFl3);
        View view4 = new View(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, 0);
        layoutParams3.weight = 1.0f;
        c6826wN.addView(view4, layoutParams3);
        ImageView imageViewYFl4 = YFl(context, 0.0f, 16.0f, 9.0f, 11.0f);
        imageViewYFl4.setId(C6956GA.f67504rE);
        imageViewYFl4.setImageResource(C6133qO.AlY(context, "tt_ad_link"));
        c6826wN.addView(imageViewYFl4);
    }
}
