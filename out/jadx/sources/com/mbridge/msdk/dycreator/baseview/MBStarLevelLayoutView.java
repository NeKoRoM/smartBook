package com.mbridge.msdk.dycreator.baseview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16526x;

/* JADX INFO: loaded from: classes8.dex */
public class MBStarLevelLayoutView extends MBLinearLayout {
    public MBStarLevelLayoutView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void setRating(int i3) {
        try {
            removeAllViews();
            if (i3 == 0) {
                i3 = 5;
            }
            for (int i4 = 0; i4 < 5; i4++) {
                ImageView imageView = new ImageView(getContext());
                ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                if (i4 < i3) {
                    imageView.setImageResource(C16526x.m113181a(C16315c.m112030m().m111984c(), "mbridge_download_message_dialog_star_sel", "drawable"));
                } else {
                    imageView.setImageResource(C16526x.m113181a(C16315c.m112030m().m111984c(), "mbridge_download_message_dilaog_star_nor", "drawable"));
                }
                addView(imageView, layoutParams);
            }
        } catch (Exception e3) {
            C16489af.m112967b("MBStarLevelLayoutView", e3.getMessage());
        }
    }
}
