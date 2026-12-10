package com.p346my.target;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.p346my.target.common.models.ImageData;
import com.p346my.target.common.views.StarsRatingView;
import com.p346my.target.nativeads.constants.NativeAdColor;
import com.p346my.target.nativeads.views.MediaAdView;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.my.target.v7 */
/* JADX INFO: loaded from: classes13.dex */
public class C18075v7 extends ViewGroup {

    /* JADX INFO: renamed from: a */
    public final TextView f129325a;

    /* JADX INFO: renamed from: b */
    public final C17847ia f129326b;

    /* JADX INFO: renamed from: c */
    public final TextView f129327c;

    /* JADX INFO: renamed from: d */
    public final LinearLayout f129328d;

    /* JADX INFO: renamed from: e */
    public final StarsRatingView f129329e;

    /* JADX INFO: renamed from: f */
    public final TextView f129330f;

    /* JADX INFO: renamed from: g */
    public final TextView f129331g;

    /* JADX INFO: renamed from: h */
    public final Button f129332h;

    /* JADX INFO: renamed from: i */
    public final C17995q9 f129333i;

    /* JADX INFO: renamed from: j */
    public final C17881ka f129334j;

    /* JADX INFO: renamed from: k */
    public final int f129335k;

    /* JADX INFO: renamed from: l */
    public final int f129336l;

    /* JADX INFO: renamed from: m */
    public final int f129337m;

    /* JADX INFO: renamed from: com.my.target.v7$a */
    /* JADX INFO: loaded from: classes14.dex */
    public class a implements Animator.AnimatorListener {
        public a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C18075v7.this.f129327c.setVisibility(8);
            C18075v7.this.f129325a.setVisibility(8);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.my.target.v7$b */
    /* JADX INFO: loaded from: classes2.dex */
    public class b implements Animator.AnimatorListener {
        public b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (C18075v7.this.f129328d.isEnabled()) {
                C18075v7.this.f129328d.setVisibility(8);
            }
            if (C18075v7.this.f129331g.isEnabled()) {
                C18075v7.this.f129331g.setVisibility(8);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public C18075v7(Context context, C17881ka c17881ka) {
        super(context);
        this.f129334j = c17881ka;
        Button button = new Button(context);
        this.f129332h = button;
        C17881ka.m117172b(button, "cta_button");
        C17995q9 c17995q9 = new C17995q9(context);
        this.f129333i = c17995q9;
        C17881ka.m117172b(c17995q9, "icon_image");
        this.f129326b = new C17847ia(context);
        TextView textView = new TextView(context);
        this.f129325a = textView;
        C17881ka.m117172b(textView, "description_text");
        TextView textView2 = new TextView(context);
        this.f129327c = textView2;
        C17881ka.m117172b(textView2, "disclaimer_text");
        this.f129328d = new LinearLayout(context);
        StarsRatingView starsRatingView = new StarsRatingView(context);
        this.f129329e = starsRatingView;
        C17881ka.m117172b(starsRatingView, "stars_view");
        TextView textView3 = new TextView(context);
        this.f129330f = textView3;
        C17881ka.m117172b(textView3, "votes_text");
        TextView textView4 = new TextView(context);
        this.f129331g = textView4;
        C17881ka.m117172b(textView4, "domain_text");
        this.f129335k = c17881ka.m117183b(16);
        this.f129337m = c17881ka.m117183b(8);
        this.f129336l = c17881ka.m117183b(64);
    }

    /* JADX INFO: renamed from: a */
    public void m118071a() {
        setBackgroundColor(1711276032);
        this.f129325a.setTextColor(-2236963);
        TextView textView = this.f129325a;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        this.f129331g.setTextColor(NativeAdColor.STANDARD_GREY);
        this.f129331g.setVisibility(8);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(0);
        gradientDrawable.setStroke(1, -3355444);
        this.f129327c.setPadding(this.f129334j.m117183b(4), this.f129334j.m117183b(4), this.f129334j.m117183b(4), this.f129334j.m117183b(4));
        this.f129327c.setBackgroundDrawable(gradientDrawable);
        this.f129327c.setTextSize(2, 12.0f);
        this.f129327c.setTextColor(-3355444);
        this.f129327c.setVisibility(8);
        this.f129328d.setOrientation(0);
        this.f129328d.setGravity(16);
        this.f129328d.setVisibility(8);
        this.f129330f.setTextColor(NativeAdColor.STANDARD_GREY);
        this.f129330f.setGravity(16);
        this.f129330f.setTextSize(2, 14.0f);
        this.f129332h.setPadding(this.f129334j.m117183b(15), 0, this.f129334j.m117183b(15), 0);
        this.f129332h.setMinimumWidth(this.f129334j.m117183b(100));
        this.f129332h.setTransformationMethod(null);
        this.f129332h.setTextSize(2, 22.0f);
        this.f129332h.setMaxEms(10);
        this.f129332h.setSingleLine();
        this.f129332h.setEllipsize(truncateAt);
        C17888l0 rightBorderedView = this.f129326b.getRightBorderedView();
        rightBorderedView.m117202a(1, -7829368);
        rightBorderedView.setPadding(this.f129334j.m117183b(2), 0, 0, 0);
        rightBorderedView.setTextColor(MediaAdView.COLOR_PLACEHOLDER_GRAY);
        rightBorderedView.m117203a(1, MediaAdView.COLOR_PLACEHOLDER_GRAY, this.f129334j.m117183b(3));
        rightBorderedView.setBackgroundColor(1711276032);
        this.f129329e.setStarSize(this.f129334j.m117183b(12));
        this.f129328d.addView(this.f129329e);
        this.f129328d.addView(this.f129330f);
        this.f129328d.setVisibility(8);
        this.f129331g.setVisibility(8);
        addView(this.f129326b);
        addView(this.f129328d);
        addView(this.f129331g);
        addView(this.f129325a);
        addView(this.f129327c);
        addView(this.f129333i);
        addView(this.f129332h);
    }

    /* JADX INFO: renamed from: a */
    public final void m118072a(int i3, View... viewArr) {
        int height = this.f129333i.getHeight();
        int height2 = getHeight();
        int width = this.f129332h.getWidth();
        int height3 = this.f129332h.getHeight();
        int width2 = this.f129333i.getWidth();
        this.f129333i.setPivotX(0.0f);
        this.f129333i.setPivotY(height / 2.0f);
        this.f129332h.setPivotX(width);
        this.f129332h.setPivotY(height3 / 2.0f);
        float f3 = height2 * 0.3f;
        ArrayList arrayList = new ArrayList();
        Button button = this.f129332h;
        Property property = View.SCALE_X;
        arrayList.add(ObjectAnimator.ofFloat(button, (Property<Button, Float>) property, 0.7f));
        Button button2 = this.f129332h;
        Property property2 = View.SCALE_Y;
        arrayList.add(ObjectAnimator.ofFloat(button2, (Property<Button, Float>) property2, 0.7f));
        arrayList.add(ObjectAnimator.ofFloat(this.f129333i, (Property<C17995q9, Float>) property, 0.7f));
        arrayList.add(ObjectAnimator.ofFloat(this.f129333i, (Property<C17995q9, Float>) property2, 0.7f));
        TextView textView = this.f129325a;
        Property property3 = View.ALPHA;
        arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property3, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.f129327c, (Property<TextView, Float>) property3, 0.0f));
        if (this.f129328d.isEnabled()) {
            arrayList.add(ObjectAnimator.ofFloat(this.f129328d, (Property<LinearLayout, Float>) property3, 1.0f));
        }
        arrayList.add(ObjectAnimator.ofFloat(this, (Property<C18075v7, Float>) property3, 0.6f));
        float f4 = -(width2 * 0.3f);
        C17847ia c17847ia = this.f129326b;
        Property property4 = View.TRANSLATION_X;
        arrayList.add(ObjectAnimator.ofFloat(c17847ia, (Property<C17847ia, Float>) property4, f4));
        arrayList.add(ObjectAnimator.ofFloat(this.f129328d, (Property<LinearLayout, Float>) property4, f4));
        arrayList.add(ObjectAnimator.ofFloat(this.f129331g, (Property<TextView, Float>) property4, f4));
        arrayList.add(ObjectAnimator.ofFloat(this.f129325a, (Property<TextView, Float>) property4, f4));
        arrayList.add(ObjectAnimator.ofFloat(this.f129327c, (Property<TextView, Float>) property4, f4));
        Property property5 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(this, (Property<C18075v7, Float>) property5, f3));
        float f5 = (-f3) / 2.0f;
        arrayList.add(ObjectAnimator.ofFloat(this.f129332h, (Property<Button, Float>) property5, f5));
        arrayList.add(ObjectAnimator.ofFloat(this.f129333i, (Property<C17995q9, Float>) property5, f5));
        for (View view : viewArr) {
            arrayList.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, f3));
        }
        if (this.f129328d.isEnabled()) {
            this.f129328d.setVisibility(0);
        }
        if (this.f129331g.isEnabled()) {
            this.f129331g.setVisibility(0);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.addListener(new a());
        animatorSet.playTogether(arrayList);
        animatorSet.setDuration(i3);
        animatorSet.start();
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m118073a(InterfaceC18026s7 interfaceC18026s7, View view) {
        interfaceC18026s7.onBannerClick(view, view == this.f129332h ? 2 : 1);
    }

    /* JADX INFO: renamed from: a */
    public void m118074a(C18100x0 c18100x0, final InterfaceC18026s7 interfaceC18026s7) {
        View view;
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.my.target.we
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f129421b.m118073a(interfaceC18026s7, view2);
            }
        };
        if (c18100x0.f129443m) {
            setOnClickListener(onClickListener);
            view = this.f129332h;
        } else {
            if (c18100x0.f129437g) {
                this.f129332h.setOnClickListener(onClickListener);
            } else {
                this.f129332h.setEnabled(false);
            }
            if (c18100x0.f129442l) {
                setOnClickListener(onClickListener);
            } else {
                setOnClickListener(null);
            }
            if (c18100x0.f129431a) {
                this.f129326b.getLeftText().setOnClickListener(onClickListener);
            } else {
                this.f129326b.getLeftText().setOnClickListener(null);
            }
            if (c18100x0.f129438h) {
                this.f129326b.getRightBorderedView().setOnClickListener(onClickListener);
            } else {
                this.f129326b.getRightBorderedView().setOnClickListener(null);
            }
            if (c18100x0.f129433c) {
                this.f129333i.setOnClickListener(onClickListener);
            } else {
                this.f129333i.setOnClickListener(null);
            }
            if (c18100x0.f129432b) {
                this.f129325a.setOnClickListener(onClickListener);
            } else {
                this.f129325a.setOnClickListener(null);
            }
            if (c18100x0.f129435e) {
                this.f129329e.setOnClickListener(onClickListener);
            } else {
                this.f129329e.setOnClickListener(null);
            }
            if (c18100x0.f129436f) {
                this.f129330f.setOnClickListener(onClickListener);
            } else {
                this.f129330f.setOnClickListener(null);
            }
            if (!c18100x0.f129440j) {
                this.f129331g.setOnClickListener(null);
                return;
            }
            view = this.f129331g;
        }
        view.setOnClickListener(onClickListener);
    }

    /* JADX INFO: renamed from: a */
    public void m118075a(View... viewArr) {
        if (getVisibility() == 0) {
            m118072a(300, viewArr);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m118076b(View... viewArr) {
        if (getVisibility() == 0) {
            m118078d(viewArr);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m118077c(View... viewArr) {
        ArrayList arrayList = new ArrayList();
        Button button = this.f129332h;
        Property property = View.SCALE_Y;
        arrayList.add(ObjectAnimator.ofFloat(button, (Property<Button, Float>) property, 1.0f));
        Button button2 = this.f129332h;
        Property property2 = View.SCALE_X;
        arrayList.add(ObjectAnimator.ofFloat(button2, (Property<Button, Float>) property2, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.f129333i, (Property<C17995q9, Float>) property, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.f129333i, (Property<C17995q9, Float>) property2, 1.0f));
        TextView textView = this.f129325a;
        Property property3 = View.ALPHA;
        arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property3, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.f129327c, (Property<TextView, Float>) property3, 1.0f));
        if (this.f129328d.isEnabled()) {
            arrayList.add(ObjectAnimator.ofFloat(this.f129328d, (Property<LinearLayout, Float>) property3, 0.0f));
        }
        arrayList.add(ObjectAnimator.ofFloat(this, (Property<C18075v7, Float>) property3, 1.0f));
        C17847ia c17847ia = this.f129326b;
        Property property4 = View.TRANSLATION_X;
        arrayList.add(ObjectAnimator.ofFloat(c17847ia, (Property<C17847ia, Float>) property4, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.f129328d, (Property<LinearLayout, Float>) property4, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.f129331g, (Property<TextView, Float>) property4, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.f129325a, (Property<TextView, Float>) property4, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.f129327c, (Property<TextView, Float>) property4, 0.0f));
        Property property5 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(this, (Property<C18075v7, Float>) property5, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.f129332h, (Property<Button, Float>) property5, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.f129333i, (Property<C17995q9, Float>) property5, 0.0f));
        for (View view : viewArr) {
            arrayList.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, 0.0f));
        }
        if (!TextUtils.isEmpty(this.f129327c.getText().toString())) {
            this.f129327c.setVisibility(0);
        }
        this.f129325a.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.addListener(new b());
        animatorSet.setDuration(300L);
        animatorSet.start();
    }

    /* JADX INFO: renamed from: d */
    public final void m118078d(View... viewArr) {
        m118072a(0, viewArr);
    }

    /* JADX INFO: renamed from: e */
    public void m118079e(View... viewArr) {
        m118077c(viewArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int measuredHeight2 = this.f129333i.getMeasuredHeight();
        int measuredWidth2 = this.f129333i.getMeasuredWidth();
        int i7 = (measuredHeight - measuredHeight2) / 2;
        C17995q9 c17995q9 = this.f129333i;
        int i8 = this.f129335k;
        c17995q9.layout(i8, i7, i8 + measuredWidth2, measuredHeight2 + i7);
        int measuredWidth3 = this.f129332h.getMeasuredWidth();
        int measuredHeight3 = this.f129332h.getMeasuredHeight();
        int i9 = (measuredHeight - measuredHeight3) / 2;
        int i10 = this.f129335k;
        this.f129332h.layout((measuredWidth - measuredWidth3) - i10, i9, measuredWidth - i10, measuredHeight3 + i9);
        int i11 = this.f129335k;
        int i12 = measuredWidth2 + i11 + i11;
        C17847ia c17847ia = this.f129326b;
        c17847ia.layout(i12, this.f129337m, c17847ia.getMeasuredWidth() + i12, this.f129337m + this.f129326b.getMeasuredHeight());
        this.f129328d.layout(i12, this.f129326b.getBottom(), this.f129328d.getMeasuredWidth() + i12, this.f129326b.getBottom() + this.f129328d.getMeasuredHeight());
        this.f129331g.layout(i12, this.f129326b.getBottom(), this.f129331g.getMeasuredWidth() + i12, this.f129326b.getBottom() + this.f129331g.getMeasuredHeight());
        this.f129325a.layout(i12, this.f129326b.getBottom(), this.f129325a.getMeasuredWidth() + i12, this.f129326b.getBottom() + this.f129325a.getMeasuredHeight());
        this.f129327c.layout(i12, this.f129325a.getBottom(), this.f129327c.getMeasuredWidth() + i12, this.f129325a.getBottom() + this.f129327c.getMeasuredHeight());
    }

    @Override // android.view.View
    public void onMeasure(int i3, int i4) {
        int size = View.MeasureSpec.getSize(i3);
        int size2 = View.MeasureSpec.getSize(i4) / 4;
        int i5 = size - (this.f129335k * 2);
        int i6 = size2 - (this.f129337m * 2);
        int iMin = Math.min(i6, this.f129336l);
        this.f129333i.measure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), View.MeasureSpec.makeMeasureSpec(iMin, 1073741824));
        this.f129332h.measure(View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(iMin - (this.f129337m * 2), 1073741824));
        int measuredWidth = ((i5 - this.f129333i.getMeasuredWidth()) - this.f129332h.getMeasuredWidth()) - (this.f129335k * 2);
        this.f129326b.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i6, Integer.MIN_VALUE));
        this.f129328d.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i6, Integer.MIN_VALUE));
        this.f129331g.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i6, Integer.MIN_VALUE));
        this.f129325a.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i6 - this.f129326b.getMeasuredHeight(), Integer.MIN_VALUE));
        this.f129327c.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i6, Integer.MIN_VALUE));
        int measuredHeight = this.f129326b.getMeasuredHeight() + Math.max(this.f129325a.getMeasuredHeight(), this.f129328d.getMeasuredHeight()) + (this.f129337m * 2);
        if (this.f129327c.getVisibility() == 0) {
            measuredHeight += this.f129327c.getMeasuredHeight();
        }
        setMeasuredDimension(size, Math.max(this.f129332h.getMeasuredHeight(), Math.max(this.f129333i.getMeasuredHeight(), measuredHeight)) + (this.f129337m * 2));
    }

    public void setBanner(@NonNull C17720b4 c17720b4) {
        this.f129326b.getLeftText().setText(c17720b4.getTitle());
        this.f129325a.setText(c17720b4.getDescription());
        String disclaimer = c17720b4.getDisclaimer();
        if (TextUtils.isEmpty(disclaimer)) {
            this.f129327c.setVisibility(8);
        } else {
            this.f129327c.setVisibility(0);
            this.f129327c.setText(disclaimer);
        }
        ImageData icon = c17720b4.getIcon();
        if (icon != null) {
            this.f129333i.setVisibility(0);
            this.f129333i.setImageData(icon);
        } else {
            this.f129333i.setVisibility(8);
        }
        this.f129332h.setText(c17720b4.getCtaText());
        if ("".equals(c17720b4.getAgeRestrictions())) {
            this.f129326b.getRightBorderedView().setVisibility(8);
        } else {
            this.f129326b.getRightBorderedView().setText(c17720b4.getAgeRestrictions());
        }
        C17881ka.m117171b(this.f129332h, -16733198, -16746839, this.f129334j.m117183b(2));
        this.f129332h.setTextColor(-1);
        if ("store".equals(c17720b4.getNavigationType())) {
            if (c17720b4.getVotes() == 0 || c17720b4.getRating() <= 0.0f) {
                this.f129328d.setEnabled(false);
                this.f129328d.setVisibility(8);
            } else {
                this.f129328d.setEnabled(true);
                this.f129329e.setRating(c17720b4.getRating());
                this.f129330f.setText(String.valueOf(c17720b4.getVotes()));
            }
            this.f129331g.setEnabled(false);
        } else {
            String domain = c17720b4.getDomain();
            if (TextUtils.isEmpty(domain)) {
                this.f129331g.setEnabled(false);
                this.f129331g.setVisibility(8);
            } else {
                this.f129331g.setEnabled(true);
                this.f129331g.setText(domain);
            }
            this.f129328d.setEnabled(false);
        }
        if (c17720b4.getVideoBanner() == null || !c17720b4.getVideoBanner().isAutoPlay()) {
            this.f129328d.setVisibility(8);
            this.f129331g.setVisibility(8);
        }
    }
}
