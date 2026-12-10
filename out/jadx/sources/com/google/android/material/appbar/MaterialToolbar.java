package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.Menu;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.R;
import com.google.android.material.drawable.DrawableUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ToolbarUtils;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.MaterialShapeUtils;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;

/* JADX INFO: loaded from: classes7.dex */
public class MaterialToolbar extends Toolbar {

    /* JADX INFO: renamed from: e0 */
    private static final int f82268e0 = R.style.f81583V;

    /* JADX INFO: renamed from: f0 */
    private static final ImageView.ScaleType[] f82269f0 = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* JADX INFO: renamed from: W */
    private Integer f82270W;

    /* JADX INFO: renamed from: a0 */
    private boolean f82271a0;

    /* JADX INFO: renamed from: b0 */
    private boolean f82272b0;

    /* JADX INFO: renamed from: c0 */
    private ImageView.ScaleType f82273c0;

    /* JADX INFO: renamed from: d0 */
    private Boolean f82274d0;

    public MaterialToolbar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.f81175F0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialToolbar(Context context, AttributeSet attributeSet, int i3) {
        int i4 = f82268e0;
        super(MaterialThemeOverlay.m78534c(context, attributeSet, i3, i4), attributeSet, i3);
        Context context2 = getContext();
        TypedArray typedArrayM77018i = ThemeEnforcement.m77018i(context2, attributeSet, R.styleable.f81946f5, i3, i4, new int[0]);
        if (typedArrayM77018i.hasValue(R.styleable.f81979i5)) {
            setNavigationIconTint(typedArrayM77018i.getColor(R.styleable.f81979i5, -1));
        }
        this.f82271a0 = typedArrayM77018i.getBoolean(R.styleable.f82001k5, false);
        this.f82272b0 = typedArrayM77018i.getBoolean(R.styleable.f81990j5, false);
        int i5 = typedArrayM77018i.getInt(R.styleable.f81968h5, -1);
        if (i5 >= 0) {
            ImageView.ScaleType[] scaleTypeArr = f82269f0;
            if (i5 < scaleTypeArr.length) {
                this.f82273c0 = scaleTypeArr[i5];
            }
        }
        if (typedArrayM77018i.hasValue(R.styleable.f81957g5)) {
            this.f82274d0 = Boolean.valueOf(typedArrayM77018i.getBoolean(R.styleable.f81957g5, false));
        }
        typedArrayM77018i.recycle();
        m74875T(context2);
    }

    /* JADX INFO: renamed from: S */
    private Pair m74874S(TextView textView, TextView textView2) {
        int measuredWidth = getMeasuredWidth();
        int i3 = measuredWidth / 2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = measuredWidth - getPaddingRight();
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8 && childAt != textView && childAt != textView2) {
                if (childAt.getRight() < i3 && childAt.getRight() > paddingLeft) {
                    paddingLeft = childAt.getRight();
                }
                if (childAt.getLeft() > i3 && childAt.getLeft() < paddingRight) {
                    paddingRight = childAt.getLeft();
                }
            }
        }
        return new Pair(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
    }

    /* JADX INFO: renamed from: T */
    private void m74875T(Context context) {
        Drawable background = getBackground();
        ColorStateList colorStateListValueOf = background == null ? ColorStateList.valueOf(0) : DrawableUtils.m76552g(background);
        if (colorStateListValueOf != null) {
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
            materialShapeDrawable.m77560a0(colorStateListValueOf);
            materialShapeDrawable.m77553P(context);
            materialShapeDrawable.m77559Z(ViewCompat.m27963z(this));
            ViewCompat.m27861A0(this, materialShapeDrawable);
        }
    }

    /* JADX INFO: renamed from: U */
    private void m74876U(View view, Pair pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = view.getMeasuredWidth();
        int i3 = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i4 = measuredWidth2 + i3;
        int iMax = Math.max(Math.max(((Integer) pair.first).intValue() - i3, 0), Math.max(i4 - ((Integer) pair.second).intValue(), 0));
        if (iMax > 0) {
            i3 += iMax;
            i4 -= iMax;
            view.measure(View.MeasureSpec.makeMeasureSpec(i4 - i3, 1073741824), view.getMeasuredHeightAndState());
        }
        view.layout(i3, view.getTop(), i4, view.getBottom());
    }

    /* JADX INFO: renamed from: V */
    private void m74877V() {
        if (this.f82271a0 || this.f82272b0) {
            TextView textViewM77027h = ToolbarUtils.m77027h(this);
            TextView textViewM77025f = ToolbarUtils.m77025f(this);
            if (textViewM77027h == null && textViewM77025f == null) {
                return;
            }
            Pair pairM74874S = m74874S(textViewM77027h, textViewM77025f);
            if (this.f82271a0 && textViewM77027h != null) {
                m74876U(textViewM77027h, pairM74874S);
            }
            if (!this.f82272b0 || textViewM77025f == null) {
                return;
            }
            m74876U(textViewM77025f, pairM74874S);
        }
    }

    /* JADX INFO: renamed from: W */
    private Drawable m74878W(Drawable drawable) {
        if (drawable == null || this.f82270W == null) {
            return drawable;
        }
        Drawable drawableM27199r = DrawableCompat.m27199r(drawable.mutate());
        DrawableCompat.m27195n(drawableM27199r, this.f82270W.intValue());
        return drawableM27199r;
    }

    /* JADX INFO: renamed from: X */
    private void m74879X() {
        ImageView imageViewM77023d = ToolbarUtils.m77023d(this);
        if (imageViewM77023d != null) {
            Boolean bool = this.f82274d0;
            if (bool != null) {
                imageViewM77023d.setAdjustViewBounds(bool.booleanValue());
            }
            ImageView.ScaleType scaleType = this.f82273c0;
            if (scaleType != null) {
                imageViewM77023d.setScaleType(scaleType);
            }
        }
    }

    @Nullable
    public ImageView.ScaleType getLogoScaleType() {
        return this.f82273c0;
    }

    @Nullable
    @ColorInt
    public Integer getNavigationIconTint() {
        return this.f82270W;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        MaterialShapeUtils.m77590e(this);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        super.onLayout(z2, i3, i4, i5, i6);
        m74877V();
        m74879X();
    }

    @Override // android.view.View
    @RequiresApi
    public void setElevation(float f3) {
        super.setElevation(f3);
        MaterialShapeUtils.m77589d(this, f3);
    }

    public void setLogoAdjustViewBounds(boolean z2) {
        Boolean bool = this.f82274d0;
        if (bool == null || bool.booleanValue() != z2) {
            this.f82274d0 = Boolean.valueOf(z2);
            requestLayout();
        }
    }

    public void setLogoScaleType(@NonNull ImageView.ScaleType scaleType) {
        if (this.f82273c0 != scaleType) {
            this.f82273c0 = scaleType;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(@Nullable Drawable drawable) {
        super.setNavigationIcon(m74878W(drawable));
    }

    public void setNavigationIconTint(@ColorInt int i3) {
        this.f82270W = Integer.valueOf(i3);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitleCentered(boolean z2) {
        if (this.f82272b0 != z2) {
            this.f82272b0 = z2;
            requestLayout();
        }
    }

    public void setTitleCentered(boolean z2) {
        if (this.f82271a0 != z2) {
            this.f82271a0 = z2;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    /* JADX INFO: renamed from: x */
    public void mo1895x(int i3) {
        Menu menu = getMenu();
        boolean z2 = menu instanceof MenuBuilder;
        if (z2) {
            ((MenuBuilder) menu).m1130h0();
        }
        super.mo1895x(i3);
        if (z2) {
            ((MenuBuilder) menu).m1128g0();
        }
    }
}
