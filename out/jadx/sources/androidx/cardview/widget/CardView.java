package androidx.cardview.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;

/* JADX INFO: loaded from: classes5.dex */
public class CardView extends FrameLayout {

    /* JADX INFO: renamed from: j */
    private static final int[] f3843j = {R.attr.colorBackground};

    /* JADX INFO: renamed from: k */
    private static final CardViewImpl f3844k;

    /* JADX INFO: renamed from: b */
    private boolean f3845b;

    /* JADX INFO: renamed from: c */
    private boolean f3846c;

    /* JADX INFO: renamed from: d */
    int f3847d;

    /* JADX INFO: renamed from: f */
    int f3848f;

    /* JADX INFO: renamed from: g */
    final Rect f3849g;

    /* JADX INFO: renamed from: h */
    final Rect f3850h;

    /* JADX INFO: renamed from: i */
    private final CardViewDelegate f3851i;

    static {
        CardViewApi21Impl cardViewApi21Impl = new CardViewApi21Impl();
        f3844k = cardViewApi21Impl;
        cardViewApi21Impl.mo2131n();
    }

    public CardView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, androidx.cardview.R.attr.f3822a);
    }

    public CardView(Context context, AttributeSet attributeSet, int i3) {
        ColorStateList colorStateListValueOf;
        super(context, attributeSet, i3);
        Rect rect = new Rect();
        this.f3849g = rect;
        this.f3850h = new Rect();
        CardViewDelegate cardViewDelegate = new CardViewDelegate() { // from class: androidx.cardview.widget.CardView.1

            /* JADX INFO: renamed from: a */
            private Drawable f3852a;

            @Override // androidx.cardview.widget.CardViewDelegate
            /* JADX INFO: renamed from: a */
            public void mo2124a(int i4, int i5, int i6, int i7) {
                CardView.this.f3850h.set(i4, i5, i6, i7);
                CardView cardView = CardView.this;
                Rect rect2 = cardView.f3849g;
                CardView.super.setPadding(i4 + rect2.left, i5 + rect2.top, i6 + rect2.right, i7 + rect2.bottom);
            }

            @Override // androidx.cardview.widget.CardViewDelegate
            /* JADX INFO: renamed from: b */
            public boolean mo2125b() {
                return CardView.this.getUseCompatPadding();
            }

            @Override // androidx.cardview.widget.CardViewDelegate
            /* JADX INFO: renamed from: c */
            public void mo2126c(int i4, int i5) {
                CardView cardView = CardView.this;
                if (i4 > cardView.f3847d) {
                    CardView.super.setMinimumWidth(i4);
                }
                CardView cardView2 = CardView.this;
                if (i5 > cardView2.f3848f) {
                    CardView.super.setMinimumHeight(i5);
                }
            }

            @Override // androidx.cardview.widget.CardViewDelegate
            /* JADX INFO: renamed from: d */
            public void mo2127d(Drawable drawable) {
                this.f3852a = drawable;
                CardView.this.setBackgroundDrawable(drawable);
            }

            @Override // androidx.cardview.widget.CardViewDelegate
            /* JADX INFO: renamed from: e */
            public Drawable mo2128e() {
                return this.f3852a;
            }

            @Override // androidx.cardview.widget.CardViewDelegate
            /* JADX INFO: renamed from: f */
            public boolean mo2129f() {
                return CardView.this.getPreventCornerOverlap();
            }

            @Override // androidx.cardview.widget.CardViewDelegate
            /* JADX INFO: renamed from: g */
            public View mo2130g() {
                return CardView.this;
            }
        };
        this.f3851i = cardViewDelegate;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.cardview.R.styleable.f3829a, i3, androidx.cardview.R.style.f3828a);
        if (typedArrayObtainStyledAttributes.hasValue(androidx.cardview.R.styleable.f3832d)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(androidx.cardview.R.styleable.f3832d);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(f3843j);
            int color = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            colorStateListValueOf = ColorStateList.valueOf(fArr[2] > 0.5f ? getResources().getColor(androidx.cardview.R.color.f3824b) : getResources().getColor(androidx.cardview.R.color.f3823a));
        }
        ColorStateList colorStateList = colorStateListValueOf;
        float dimension = typedArrayObtainStyledAttributes.getDimension(androidx.cardview.R.styleable.f3833e, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(androidx.cardview.R.styleable.f3834f, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(androidx.cardview.R.styleable.f3835g, 0.0f);
        this.f3845b = typedArrayObtainStyledAttributes.getBoolean(androidx.cardview.R.styleable.f3837i, false);
        this.f3846c = typedArrayObtainStyledAttributes.getBoolean(androidx.cardview.R.styleable.f3836h, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(androidx.cardview.R.styleable.f3838j, 0);
        rect.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(androidx.cardview.R.styleable.f3840l, dimensionPixelSize);
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(androidx.cardview.R.styleable.f3842n, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(androidx.cardview.R.styleable.f3841m, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(androidx.cardview.R.styleable.f3839k, dimensionPixelSize);
        float f3 = dimension2 > dimension3 ? dimension2 : dimension3;
        this.f3847d = typedArrayObtainStyledAttributes.getDimensionPixelSize(androidx.cardview.R.styleable.f3830b, 0);
        this.f3848f = typedArrayObtainStyledAttributes.getDimensionPixelSize(androidx.cardview.R.styleable.f3831c, 0);
        typedArrayObtainStyledAttributes.recycle();
        f3844k.mo2145l(cardViewDelegate, context, colorStateList, dimension, dimension2, f3);
    }

    @NonNull
    public ColorStateList getCardBackgroundColor() {
        return f3844k.mo2143j(this.f3851i);
    }

    public float getCardElevation() {
        return f3844k.mo2137d(this.f3851i);
    }

    @Px
    public int getContentPaddingBottom() {
        return this.f3849g.bottom;
    }

    @Px
    public int getContentPaddingLeft() {
        return this.f3849g.left;
    }

    @Px
    public int getContentPaddingRight() {
        return this.f3849g.right;
    }

    @Px
    public int getContentPaddingTop() {
        return this.f3849g.top;
    }

    public float getMaxCardElevation() {
        return f3844k.mo2135b(this.f3851i);
    }

    public boolean getPreventCornerOverlap() {
        return this.f3846c;
    }

    public float getRadius() {
        return f3844k.mo2134a(this.f3851i);
    }

    public boolean getUseCompatPadding() {
        return this.f3845b;
    }

    /* JADX INFO: renamed from: h */
    public void m2123h(int i3, int i4, int i5, int i6) {
        this.f3849g.set(i3, i4, i5, i6);
        f3844k.mo2138e(this.f3851i);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i3, int i4) {
        CardViewImpl cardViewImpl = f3844k;
        if (cardViewImpl instanceof CardViewApi21Impl) {
            super.onMeasure(i3, i4);
            return;
        }
        int mode = View.MeasureSpec.getMode(i3);
        if (mode == Integer.MIN_VALUE || mode == 1073741824) {
            i3 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(cardViewImpl.mo2139f(this.f3851i)), View.MeasureSpec.getSize(i3)), mode);
        }
        int mode2 = View.MeasureSpec.getMode(i4);
        if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
            i4 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(cardViewImpl.mo2136c(this.f3851i)), View.MeasureSpec.getSize(i4)), mode2);
        }
        super.onMeasure(i3, i4);
    }

    public void setCardBackgroundColor(@ColorInt int i3) {
        f3844k.mo2147o(this.f3851i, ColorStateList.valueOf(i3));
    }

    public void setCardBackgroundColor(@Nullable ColorStateList colorStateList) {
        f3844k.mo2147o(this.f3851i, colorStateList);
    }

    public void setCardElevation(float f3) {
        f3844k.mo2142i(this.f3851i, f3);
    }

    public void setMaxCardElevation(float f3) {
        f3844k.mo2140g(this.f3851i, f3);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i3) {
        this.f3848f = i3;
        super.setMinimumHeight(i3);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i3) {
        this.f3847d = i3;
        super.setMinimumWidth(i3);
    }

    @Override // android.view.View
    public void setPadding(int i3, int i4, int i5, int i6) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i3, int i4, int i5, int i6) {
    }

    public void setPreventCornerOverlap(boolean z2) {
        if (z2 != this.f3846c) {
            this.f3846c = z2;
            f3844k.mo2144k(this.f3851i);
        }
    }

    public void setRadius(float f3) {
        f3844k.mo2141h(this.f3851i, f3);
    }

    public void setUseCompatPadding(boolean z2) {
        if (this.f3845b != z2) {
            this.f3845b = z2;
            f3844k.mo2146m(this.f3851i);
        }
    }
}
