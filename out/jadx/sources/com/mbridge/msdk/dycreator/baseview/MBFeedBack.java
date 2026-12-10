package com.mbridge.msdk.dycreator.baseview;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16526x;
import com.mbridge.msdk.widget.FeedBackButton;

/* JADX INFO: loaded from: classes10.dex */
public class MBFeedBack extends MBTextView {
    public static String FEEDBACK_BTN_BACKGROUND_COLOR_STR = "#60000000";

    public MBFeedBack(Context context) {
        super(context);
        m111738a();
    }

    public MBFeedBack(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m111738a();
    }

    public MBFeedBack(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        m111738a();
    }

    /* JADX INFO: renamed from: a */
    private void m111738a() {
        setText(C16526x.m113181a(getContext(), "mbridge_cm_feedback_btn_text", "string"));
        Context context = getContext();
        int iM113019a = C16494ak.m113019a(context, 13.0f);
        setPadding(iM113019a, 0, iM113019a, 0);
        setTextIsSelectable(false);
        setGravity(17);
        setBackgroundColor(Color.parseColor(FEEDBACK_BTN_BACKGROUND_COLOR_STR));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(C16494ak.m113019a(context, 20.0f));
        gradientDrawable.setColor(Color.parseColor(FeedBackButton.FEEDBACK_BTN_BACKGROUND_COLOR_STR));
        setBackground(gradientDrawable);
        setTextColor(-1);
    }
}
