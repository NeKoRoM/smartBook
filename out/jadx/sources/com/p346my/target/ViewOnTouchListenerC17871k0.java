package com.p346my.target;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.p346my.target.common.views.StarsRatingView;
import com.p346my.target.nativeads.constants.NativeAdColor;
import java.util.HashMap;

/* JADX INFO: renamed from: com.my.target.k0 */
/* JADX INFO: loaded from: classes13.dex */
public class ViewOnTouchListenerC17871k0 extends FrameLayout implements View.OnTouchListener {

    /* JADX INFO: renamed from: a */
    public final TextView f128343a;

    /* JADX INFO: renamed from: b */
    public final TextView f128344b;

    /* JADX INFO: renamed from: c */
    public final TextView f128345c;

    /* JADX INFO: renamed from: d */
    public final LinearLayout f128346d;

    /* JADX INFO: renamed from: e */
    public final LinearLayout f128347e;

    /* JADX INFO: renamed from: f */
    public final TextView f128348f;

    /* JADX INFO: renamed from: g */
    public final StarsRatingView f128349g;

    /* JADX INFO: renamed from: h */
    public final TextView f128350h;

    /* JADX INFO: renamed from: i */
    public final C17881ka f128351i;

    /* JADX INFO: renamed from: j */
    public final boolean f128352j;

    /* JADX INFO: renamed from: k */
    public final HashMap f128353k;

    /* JADX INFO: renamed from: l */
    public String f128354l;

    /* JADX INFO: renamed from: m */
    public View.OnClickListener f128355m;

    public ViewOnTouchListenerC17871k0(Context context, C17881ka c17881ka, boolean z2) {
        super(context);
        this.f128353k = new HashMap();
        TextView textView = new TextView(context);
        this.f128343a = textView;
        this.f128344b = new TextView(context);
        TextView textView2 = new TextView(context);
        this.f128345c = textView2;
        this.f128346d = new LinearLayout(context);
        TextView textView3 = new TextView(context);
        this.f128348f = textView3;
        StarsRatingView starsRatingView = new StarsRatingView(context);
        this.f128349g = starsRatingView;
        TextView textView4 = new TextView(context);
        this.f128350h = textView4;
        this.f128347e = new LinearLayout(context);
        C17881ka.m117172b(textView, "title_text");
        C17881ka.m117172b(textView2, "description_text");
        C17881ka.m117172b(textView3, "disclaimer_text");
        C17881ka.m117172b(starsRatingView, "stars_view");
        C17881ka.m117172b(textView4, "votes_text");
        this.f128351i = c17881ka;
        this.f128352j = z2;
    }

    /* JADX INFO: renamed from: a */
    public void m117097a(C18100x0 c18100x0, View.OnClickListener onClickListener) {
        HashMap map;
        TextView textView;
        boolean z2;
        if (c18100x0.f129443m) {
            setOnClickListener(onClickListener);
            C17881ka.m117161a(this, -1, NativeAdColor.BACKGROUND_TOUCH);
            return;
        }
        this.f128355m = onClickListener;
        this.f128343a.setOnTouchListener(this);
        this.f128344b.setOnTouchListener(this);
        this.f128345c.setOnTouchListener(this);
        this.f128349g.setOnTouchListener(this);
        this.f128350h.setOnTouchListener(this);
        setOnTouchListener(this);
        this.f128353k.put(this.f128343a, Boolean.valueOf(c18100x0.f129431a));
        if ("store".equals(this.f128354l)) {
            map = this.f128353k;
            textView = this.f128344b;
            z2 = c18100x0.f129441k;
        } else {
            map = this.f128353k;
            textView = this.f128344b;
            z2 = c18100x0.f129440j;
        }
        map.put(textView, Boolean.valueOf(z2));
        this.f128353k.put(this.f128345c, Boolean.valueOf(c18100x0.f129432b));
        this.f128353k.put(this.f128349g, Boolean.valueOf(c18100x0.f129435e));
        this.f128353k.put(this.f128350h, Boolean.valueOf(c18100x0.f129436f));
        this.f128353k.put(this, Boolean.valueOf(c18100x0.f129442l));
    }

    /* JADX INFO: renamed from: a */
    public void m117098a(boolean z2) {
        int iM117183b;
        int iM117183b2;
        this.f128347e.setOrientation(1);
        this.f128347e.setGravity(1);
        this.f128343a.setGravity(1);
        this.f128343a.setTextColor(-16777216);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        layoutParams.leftMargin = this.f128351i.m117183b(8);
        layoutParams.rightMargin = this.f128351i.m117183b(8);
        this.f128343a.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 1;
        this.f128344b.setLayoutParams(layoutParams2);
        this.f128344b.setLines(1);
        this.f128344b.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        this.f128345c.setGravity(1);
        this.f128345c.setTextColor(-16777216);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        if (z2) {
            this.f128345c.setTextSize(2, 12.0f);
            this.f128345c.setLines(2);
            this.f128345c.setEllipsize(TextUtils.TruncateAt.END);
            layoutParams3.topMargin = 0;
            layoutParams3.leftMargin = this.f128351i.m117183b(4);
            iM117183b = this.f128351i.m117183b(4);
        } else {
            this.f128345c.setTextSize(2, 16.0f);
            layoutParams3.topMargin = this.f128351i.m117183b(8);
            layoutParams3.leftMargin = this.f128351i.m117183b(16);
            iM117183b = this.f128351i.m117183b(16);
        }
        layoutParams3.rightMargin = iM117183b;
        layoutParams3.gravity = 1;
        this.f128345c.setLayoutParams(layoutParams3);
        this.f128346d.setOrientation(0);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 1;
        this.f128346d.setLayoutParams(layoutParams4);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(this.f128351i.m117183b(73), this.f128351i.m117183b(12));
        layoutParams5.topMargin = this.f128351i.m117183b(4);
        layoutParams5.rightMargin = this.f128351i.m117183b(4);
        this.f128349g.setLayoutParams(layoutParams5);
        this.f128350h.setTextColor(NativeAdColor.STANDARD_GREY);
        this.f128350h.setTextSize(2, 14.0f);
        this.f128348f.setTextColor(NativeAdColor.STANDARD_GREY);
        this.f128348f.setGravity(1);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams6.gravity = 1;
        if (z2) {
            layoutParams6.leftMargin = this.f128351i.m117183b(4);
            iM117183b2 = this.f128351i.m117183b(4);
        } else {
            layoutParams6.leftMargin = this.f128351i.m117183b(16);
            iM117183b2 = this.f128351i.m117183b(16);
        }
        layoutParams6.rightMargin = iM117183b2;
        layoutParams6.gravity = 1;
        this.f128348f.setLayoutParams(layoutParams6);
        FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams7.gravity = 17;
        addView(this.f128347e, layoutParams7);
        this.f128347e.addView(this.f128343a);
        this.f128347e.addView(this.f128344b);
        this.f128347e.addView(this.f128346d);
        this.f128347e.addView(this.f128345c);
        this.f128347e.addView(this.f128348f);
        this.f128346d.addView(this.f128349g);
        this.f128346d.addView(this.f128350h);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.f128353k.containsKey(view)) {
            return false;
        }
        if (!((Boolean) this.f128353k.get(view)).booleanValue()) {
            return true;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            setBackgroundColor(NativeAdColor.BACKGROUND_TOUCH);
        } else if (action == 1) {
            setBackgroundColor(-1);
            View.OnClickListener onClickListener = this.f128355m;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        } else if (action == 3) {
            setBackgroundColor(-1);
        }
        return true;
    }

    public void setBanner(@NonNull C17720b4 c17720b4) {
        TextView textView;
        int i3;
        float f3;
        this.f128354l = c17720b4.getNavigationType();
        this.f128343a.setText(c17720b4.getTitle());
        this.f128345c.setText(c17720b4.getDescription());
        this.f128349g.setRating(c17720b4.getRating());
        this.f128350h.setText(String.valueOf(c17720b4.getVotes()));
        if ("store".equals(c17720b4.getNavigationType())) {
            C17881ka.m117172b(this.f128344b, "category_text");
            String category = c17720b4.getCategory();
            String subCategory = c17720b4.getSubCategory();
            String str = "";
            if (!TextUtils.isEmpty(category)) {
                str = "" + category;
            }
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(subCategory)) {
                str = str + ", ";
            }
            if (!TextUtils.isEmpty(subCategory)) {
                str = str + subCategory;
            }
            if (TextUtils.isEmpty(str)) {
                this.f128344b.setVisibility(8);
            } else {
                this.f128344b.setText(str);
                this.f128344b.setVisibility(0);
            }
            this.f128346d.setVisibility(0);
            this.f128346d.setGravity(16);
            if (c17720b4.getRating() > 0.0f) {
                this.f128349g.setVisibility(0);
                if (c17720b4.getVotes() > 0) {
                    this.f128350h.setVisibility(0);
                }
                textView = this.f128344b;
                i3 = -3355444;
            } else {
                this.f128349g.setVisibility(8);
            }
            this.f128350h.setVisibility(8);
            textView = this.f128344b;
            i3 = -3355444;
        } else {
            C17881ka.m117172b(this.f128344b, "domain_text");
            this.f128346d.setVisibility(8);
            this.f128344b.setText(c17720b4.getDomain());
            this.f128346d.setVisibility(8);
            textView = this.f128344b;
            i3 = -16733198;
        }
        textView.setTextColor(i3);
        if (TextUtils.isEmpty(c17720b4.getDisclaimer())) {
            this.f128348f.setVisibility(8);
        } else {
            this.f128348f.setVisibility(0);
            this.f128348f.setText(c17720b4.getDisclaimer());
        }
        if (this.f128352j) {
            this.f128343a.setTextSize(2, 32.0f);
            this.f128345c.setTextSize(2, 24.0f);
            f3 = 18.0f;
            this.f128348f.setTextSize(2, 18.0f);
        } else {
            this.f128343a.setTextSize(2, 20.0f);
            f3 = 16.0f;
            this.f128345c.setTextSize(2, 16.0f);
            this.f128348f.setTextSize(2, 14.0f);
        }
        this.f128344b.setTextSize(2, f3);
    }
}
