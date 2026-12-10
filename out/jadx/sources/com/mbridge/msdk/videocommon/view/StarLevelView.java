package com.mbridge.msdk.videocommon.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.mbridge.msdk.foundation.tools.C16526x;

/* JADX INFO: loaded from: classes9.dex */
public class StarLevelView extends LinearLayout {
    public StarLevelView(Context context) {
        super(context);
        setOrientation(0);
    }

    public StarLevelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOrientation(0);
    }

    @SuppressLint({"NewApi"})
    public StarLevelView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        setOrientation(0);
    }

    public void initScore(double d3) {
        for (int i3 = 0; i3 < ((int) d3); i3++) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(C16526x.m113181a(getContext(), "mbridge_video_common_full_star", "drawable"));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            if (i3 != 0) {
                layoutParams.setMargins(5, 0, 5, 0);
            }
            addView(imageView, layoutParams);
        }
        int i4 = (int) (50.0d - (d3 * 10.0d));
        if (i4 <= 0) {
            return;
        }
        if (i4 > 1 && i4 < 10) {
            if (i4 <= 0 || i4 >= 5) {
                ImageView imageView2 = new ImageView(getContext());
                imageView2.setImageResource(C16526x.m113181a(getContext(), "mbridge_video_common_full_star", "drawable"));
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams2.setMargins(5, 0, 5, 0);
                addView(imageView2, layoutParams2);
            } else {
                ImageView imageView3 = new ImageView(getContext());
                imageView3.setImageResource(C16526x.m113181a(getContext(), "mbridge_video_common_full_star", "drawable"));
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams3.setMargins(5, 0, 5, 0);
                addView(imageView3, layoutParams3);
            }
        }
        int i5 = i4 / 10;
        if (i5 >= 1) {
            int i6 = i4 % (i5 * 10);
            if (i6 > 0 && i6 < 5) {
                ImageView imageView4 = new ImageView(getContext());
                imageView4.setImageResource(C16526x.m113181a(getContext(), "mbridge_video_common_full_while_star", "drawable"));
                LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams4.setMargins(5, 0, 5, 0);
                addView(imageView4, layoutParams4);
            } else if (i6 >= 5 && i6 <= 9) {
                ImageView imageView5 = new ImageView(getContext());
                imageView5.setImageResource(C16526x.m113181a(getContext(), "mbridge_video_common_half_star", "drawable"));
                LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams5.setMargins(5, 0, 5, 0);
                addView(imageView5, layoutParams5);
            }
            for (int i7 = 0; i7 < i5; i7++) {
                ImageView imageView6 = new ImageView(getContext());
                imageView6.setImageResource(C16526x.m113181a(getContext(), "mbridge_video_common_full_while_star", "drawable"));
                LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams6.setMargins(5, 0, 5, 0);
                addView(imageView6, layoutParams6);
            }
        }
    }
}
