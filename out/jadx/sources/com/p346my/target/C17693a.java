package com.p346my.target;

import android.R;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.util.StateSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.p346my.target.common.models.ImageData;

/* JADX INFO: renamed from: com.my.target.a */
/* JADX INFO: loaded from: classes7.dex */
public class C17693a extends LinearLayout {

    /* JADX INFO: renamed from: a */
    public final TextView f127834a;

    /* JADX INFO: renamed from: b */
    public final C17995q9 f127835b;

    public C17693a(Context context) {
        super(context);
        TextView textView = new TextView(context);
        this.f127834a = textView;
        C17995q9 c17995q9 = new C17995q9(context);
        this.f127835b = c17995q9;
        C17881ka c17881kaM117180e = C17881ka.m117180e(context);
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{-1157627904, -1157627904});
        gradientDrawable.setStroke(c17881kaM117180e.m117182a(1.0f), -1157627904);
        gradientDrawable.setCornerRadius(c17881kaM117180e.m117182a(10.0f));
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{-1157627904, -1157627904});
        gradientDrawable2.setStroke(c17881kaM117180e.m117182a(1.0f), -1157627904);
        gradientDrawable2.setCornerRadius(c17881kaM117180e.m117182a(10.0f));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, gradientDrawable2);
        stateListDrawable.addState(StateSet.WILD_CARD, gradientDrawable);
        int iM117183b = c17881kaM117180e.m117183b(6);
        int iM117183b2 = c17881kaM117180e.m117183b(12);
        textView.setTextColor(-1);
        textView.setTextSize(18.0f);
        textView.setMaxLines(5);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        int iM117156a = C17881ka.m117156a(32, context);
        setPadding(iM117183b2, iM117183b, iM117183b2, iM117183b);
        setBackgroundDrawable(stateListDrawable);
        setGravity(16);
        setOrientation(0);
        C17881ka.m117172b(c17995q9, "ctc_icon");
        addView(c17995q9, iM117156a, iM117156a);
        C17881ka.m117172b(textView, "ctc_text");
        addView(textView, new LinearLayout.LayoutParams(-2, -2));
    }

    /* JADX INFO: renamed from: a */
    public void m116394a(String str, ImageData imageData) {
        this.f127834a.setText(str);
        this.f127835b.setImageData(imageData);
        ((LinearLayout.LayoutParams) this.f127834a.getLayoutParams()).leftMargin = imageData == null ? 0 : C17881ka.m117156a(4, getContext()) * 2;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }
}
