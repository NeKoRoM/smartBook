package com.p346my.target;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.p346my.target.common.views.StarsRatingView;
import com.p346my.target.nativeads.constants.NativeAdColor;
import java.util.HashMap;

/* JADX INFO: renamed from: com.my.target.o0 */
/* JADX INFO: loaded from: classes7.dex */
public class ViewOnTouchListenerC17952o0 extends ViewGroup implements View.OnTouchListener {

    /* JADX INFO: renamed from: a */
    public final C17995q9 f128680a;

    /* JADX INFO: renamed from: b */
    public final TextView f128681b;

    /* JADX INFO: renamed from: c */
    public final TextView f128682c;

    /* JADX INFO: renamed from: d */
    public final Button f128683d;

    /* JADX INFO: renamed from: e */
    public final C17881ka f128684e;

    /* JADX INFO: renamed from: f */
    public final StarsRatingView f128685f;

    /* JADX INFO: renamed from: g */
    public final TextView f128686g;

    /* JADX INFO: renamed from: h */
    public final HashMap f128687h;

    /* JADX INFO: renamed from: i */
    public final boolean f128688i;

    /* JADX INFO: renamed from: j */
    public View.OnClickListener f128689j;

    /* JADX INFO: renamed from: k */
    public View.OnClickListener f128690k;

    /* JADX INFO: renamed from: l */
    public int f128691l;

    /* JADX INFO: renamed from: m */
    public int f128692m;

    /* JADX INFO: renamed from: n */
    public int f128693n;

    public ViewOnTouchListenerC17952o0(boolean z2, Context context) {
        super(context);
        this.f128687h = new HashMap();
        this.f128688i = z2;
        this.f128684e = C17881ka.m117180e(context);
        this.f128680a = new C17995q9(context);
        this.f128681b = new TextView(context);
        this.f128682c = new TextView(context);
        this.f128683d = new Button(context);
        this.f128685f = new StarsRatingView(context);
        this.f128686g = new TextView(context);
        m117490a();
    }

    /* JADX INFO: renamed from: a */
    public final void m117490a() {
        StarsRatingView starsRatingView;
        C17881ka c17881ka;
        int i3;
        C17881ka.m117164a(this, 0, 0, -3355444, this.f128684e.m117183b(1), 0);
        this.f128692m = this.f128684e.m117183b(2);
        this.f128693n = this.f128684e.m117183b(12);
        this.f128683d.setPadding(this.f128684e.m117183b(15), this.f128684e.m117183b(10), this.f128684e.m117183b(15), this.f128684e.m117183b(10));
        this.f128683d.setMinimumWidth(this.f128684e.m117183b(100));
        this.f128683d.setTransformationMethod(null);
        this.f128683d.setSingleLine();
        if (this.f128688i) {
            this.f128683d.setTextSize(20.0f);
        } else {
            this.f128683d.setTextSize(18.0f);
        }
        Button button = this.f128683d;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        button.setEllipsize(truncateAt);
        this.f128683d.setElevation(this.f128684e.m117183b(2));
        this.f128691l = this.f128684e.m117183b(12);
        C17881ka.m117171b(this.f128683d, -16733198, -16746839, this.f128684e.m117183b(2));
        this.f128683d.setTextColor(-1);
        if (this.f128688i) {
            this.f128681b.setTextSize(20.0f);
        } else {
            this.f128681b.setTextSize(18.0f);
        }
        this.f128681b.setTextColor(-16777216);
        this.f128681b.setTypeface(null, 1);
        this.f128681b.setLines(1);
        this.f128681b.setEllipsize(truncateAt);
        this.f128682c.setTextColor(-7829368);
        this.f128682c.setLines(2);
        if (this.f128688i) {
            this.f128682c.setTextSize(20.0f);
        } else {
            this.f128682c.setTextSize(18.0f);
        }
        this.f128682c.setEllipsize(truncateAt);
        if (this.f128688i) {
            starsRatingView = this.f128685f;
            c17881ka = this.f128684e;
            i3 = 24;
        } else {
            starsRatingView = this.f128685f;
            c17881ka = this.f128684e;
            i3 = 18;
        }
        starsRatingView.setStarSize(c17881ka.m117183b(i3));
        this.f128685f.setStarsPadding(this.f128684e.m117183b(4));
        C17881ka.m117172b(this, "card_view");
        C17881ka.m117172b(this.f128681b, "card_title_text");
        C17881ka.m117172b(this.f128682c, "card_description_text");
        C17881ka.m117172b(this.f128686g, "card_domain_text");
        C17881ka.m117172b(this.f128683d, "card_cta_button");
        C17881ka.m117172b(this.f128685f, "card_stars_view");
        C17881ka.m117172b(this.f128680a, "card_image");
        addView(this.f128680a);
        addView(this.f128682c);
        addView(this.f128681b);
        addView(this.f128683d);
        addView(this.f128685f);
        addView(this.f128686g);
    }

    /* JADX INFO: renamed from: a */
    public final void m117491a(int i3, int i4, boolean z2, int i5) {
        int i6 = this.f128692m * 2;
        int i7 = i4 - i6;
        int i8 = i3 - i6;
        if (z2) {
            this.f128681b.measure(View.MeasureSpec.makeMeasureSpec(i3, i5), View.MeasureSpec.makeMeasureSpec(i7, Integer.MIN_VALUE));
            this.f128682c.measure(0, 0);
            this.f128685f.measure(0, 0);
            this.f128686g.measure(0, 0);
            this.f128683d.measure(0, 0);
            return;
        }
        this.f128681b.measure(View.MeasureSpec.makeMeasureSpec(i8 - (this.f128693n * 2), i5), View.MeasureSpec.makeMeasureSpec(i7, Integer.MIN_VALUE));
        this.f128682c.measure(View.MeasureSpec.makeMeasureSpec(i8 - (this.f128693n * 2), i5), View.MeasureSpec.makeMeasureSpec(i7, Integer.MIN_VALUE));
        this.f128685f.measure(View.MeasureSpec.makeMeasureSpec(i8, i5), View.MeasureSpec.makeMeasureSpec(i7, Integer.MIN_VALUE));
        this.f128686g.measure(View.MeasureSpec.makeMeasureSpec(i8, i5), View.MeasureSpec.makeMeasureSpec(i7, Integer.MIN_VALUE));
        this.f128683d.measure(View.MeasureSpec.makeMeasureSpec(i8 - (this.f128693n * 2), i5), View.MeasureSpec.makeMeasureSpec(i7 - (this.f128693n * 2), Integer.MIN_VALUE));
    }

    /* JADX INFO: renamed from: a */
    public void m117492a(View.OnClickListener onClickListener, C18100x0 c18100x0, View.OnClickListener onClickListener2) {
        this.f128689j = onClickListener;
        this.f128690k = onClickListener2;
        if (onClickListener == null || c18100x0 == null) {
            super.setOnClickListener(null);
            this.f128683d.setOnClickListener(null);
            return;
        }
        setOnTouchListener(this);
        this.f128680a.setOnTouchListener(this);
        this.f128681b.setOnTouchListener(this);
        this.f128682c.setOnTouchListener(this);
        this.f128685f.setOnTouchListener(this);
        this.f128686g.setOnTouchListener(this);
        this.f128683d.setOnTouchListener(this);
        boolean z2 = true;
        this.f128687h.put(this.f128680a, Boolean.valueOf(c18100x0.f129434d || c18100x0.f129443m));
        this.f128687h.put(this, Boolean.valueOf(c18100x0.f129442l || c18100x0.f129443m));
        this.f128687h.put(this.f128681b, Boolean.valueOf(c18100x0.f129431a || c18100x0.f129443m));
        this.f128687h.put(this.f128682c, Boolean.valueOf(c18100x0.f129432b || c18100x0.f129443m));
        this.f128687h.put(this.f128685f, Boolean.valueOf(c18100x0.f129435e || c18100x0.f129443m));
        this.f128687h.put(this.f128686g, Boolean.valueOf(c18100x0.f129440j || c18100x0.f129443m));
        HashMap map = this.f128687h;
        Button button = this.f128683d;
        if (!c18100x0.f129437g && !c18100x0.f129443m) {
            z2 = false;
        }
        map.put(button, Boolean.valueOf(z2));
    }

    @NonNull
    public Button getCtaButtonView() {
        return this.f128683d;
    }

    @NonNull
    public TextView getDescriptionTextView() {
        return this.f128682c;
    }

    @NonNull
    public TextView getDomainTextView() {
        return this.f128686g;
    }

    @NonNull
    public StarsRatingView getRatingView() {
        return this.f128685f;
    }

    @NonNull
    public C17995q9 getSmartImageView() {
        return this.f128680a;
    }

    @NonNull
    public TextView getTitleTextView() {
        return this.f128681b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        int i7 = (i5 - i3) - (this.f128692m * 2);
        boolean z3 = !this.f128688i && getResources().getConfiguration().orientation == 2;
        C17995q9 c17995q9 = this.f128680a;
        c17995q9.layout(0, 0, c17995q9.getMeasuredWidth(), this.f128680a.getMeasuredHeight());
        if (z3) {
            this.f128681b.setTypeface(null, 1);
            this.f128681b.layout(0, this.f128680a.getBottom(), i7, this.f128680a.getBottom() + this.f128681b.getMeasuredHeight());
            C17881ka.m117161a(this, 0, 0);
            this.f128682c.layout(0, 0, 0, 0);
            this.f128683d.layout(0, 0, 0, 0);
            this.f128685f.layout(0, 0, 0, 0);
            this.f128686g.layout(0, 0, 0, 0);
            return;
        }
        this.f128681b.setTypeface(null, 0);
        C17881ka.m117164a(this, 0, 0, -3355444, this.f128684e.m117183b(1), 0);
        this.f128681b.layout(this.f128692m + this.f128693n, this.f128680a.getBottom(), this.f128681b.getMeasuredWidth() + this.f128692m + this.f128693n, this.f128680a.getBottom() + this.f128681b.getMeasuredHeight());
        this.f128682c.layout(this.f128692m + this.f128693n, this.f128681b.getBottom(), this.f128682c.getMeasuredWidth() + this.f128692m + this.f128693n, this.f128681b.getBottom() + this.f128682c.getMeasuredHeight());
        int measuredWidth = (i7 - this.f128683d.getMeasuredWidth()) / 2;
        Button button = this.f128683d;
        button.layout(measuredWidth, (i6 - button.getMeasuredHeight()) - this.f128693n, this.f128683d.getMeasuredWidth() + measuredWidth, i6 - this.f128693n);
        int measuredWidth2 = (i7 - this.f128685f.getMeasuredWidth()) / 2;
        this.f128685f.layout(measuredWidth2, (this.f128683d.getTop() - this.f128693n) - this.f128685f.getMeasuredHeight(), this.f128685f.getMeasuredWidth() + measuredWidth2, this.f128683d.getTop() - this.f128693n);
        int measuredWidth3 = (i7 - this.f128686g.getMeasuredWidth()) / 2;
        this.f128686g.layout(measuredWidth3, (this.f128683d.getTop() - this.f128686g.getMeasuredHeight()) - this.f128693n, this.f128686g.getMeasuredWidth() + measuredWidth3, this.f128683d.getTop() - this.f128693n);
    }

    @Override // android.view.View
    public void onMeasure(int i3, int i4) {
        int measuredHeight;
        int measuredHeight2;
        int size = View.MeasureSpec.getSize(i3);
        int size2 = View.MeasureSpec.getSize(i4);
        boolean z2 = !this.f128688i && getResources().getConfiguration().orientation == 2;
        m117491a(size, size2, z2, size != 0 ? Integer.MIN_VALUE : 0);
        if (z2) {
            measuredHeight = size2 - this.f128681b.getMeasuredHeight();
            measuredHeight2 = this.f128692m;
        } else {
            measuredHeight = (((size2 - this.f128683d.getMeasuredHeight()) - (this.f128691l * 2)) - Math.max(this.f128685f.getMeasuredHeight(), this.f128686g.getMeasuredHeight())) - this.f128682c.getMeasuredHeight();
            measuredHeight2 = this.f128681b.getMeasuredHeight();
        }
        int i5 = measuredHeight - measuredHeight2;
        if (i5 <= size) {
            size = i5;
        }
        this.f128680a.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size, 1073741824));
        setMeasuredDimension(size, size2);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0058 A[PHI: r11
      0x0058: PHI (r11v8 android.widget.Button) = (r11v4 android.widget.Button), (r11v9 android.widget.Button) binds: [B:26:0x0056, B:13:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x005c  */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        Button button;
        if (!this.f128687h.containsKey(view)) {
            return false;
        }
        boolean zBooleanValue = ((Boolean) this.f128687h.get(view)).booleanValue();
        view.setClickable(zBooleanValue);
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                if (this.f128689j != null) {
                    boolean zEquals = Boolean.TRUE.equals(this.f128687h.get(this.f128683d));
                    View.OnClickListener onClickListener = this.f128690k;
                    if (onClickListener != null && view == this.f128683d && zEquals) {
                        onClickListener.onClick(view);
                    } else {
                        this.f128689j.onClick(view);
                    }
                }
                if (zBooleanValue) {
                    button = this.f128683d;
                    if (view == button) {
                        button.setPressed(false);
                    } else {
                        C17881ka.m117164a(this, 0, 0, -3355444, this.f128684e.m117183b(1), 0);
                    }
                }
            } else if (action == 3 && zBooleanValue) {
                button = this.f128683d;
                if (view == button) {
                    button.setPressed(false);
                } else {
                    C17881ka.m117164a(this, 0, 0, -3355444, this.f128684e.m117183b(1), 0);
                }
            }
        } else if (zBooleanValue) {
            Button button2 = this.f128683d;
            if (view == button2) {
                button2.setPressed(true);
            } else {
                setBackgroundColor(NativeAdColor.BACKGROUND_TOUCH);
            }
        }
        return true;
    }
}
