package com.google.android.material.divider;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.R;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;

/* JADX INFO: loaded from: classes2.dex */
public class MaterialDivider extends View {

    /* JADX INFO: renamed from: h */
    private static final int f83337h = R.style.f81577P;

    /* JADX INFO: renamed from: b */
    private final MaterialShapeDrawable f83338b;

    /* JADX INFO: renamed from: c */
    private int f83339c;

    /* JADX INFO: renamed from: d */
    private int f83340d;

    /* JADX INFO: renamed from: f */
    private int f83341f;

    /* JADX INFO: renamed from: g */
    private int f83342g;

    public MaterialDivider(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.f81188Q);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialDivider(Context context, AttributeSet attributeSet, int i3) {
        int i4 = f83337h;
        super(MaterialThemeOverlay.m78534c(context, attributeSet, i3, i4), attributeSet, i3);
        Context context2 = getContext();
        this.f83338b = new MaterialShapeDrawable();
        TypedArray typedArrayM77018i = ThemeEnforcement.m77018i(context2, attributeSet, R.styleable.f81693H4, i3, i4, new int[0]);
        this.f83339c = typedArrayM77018i.getDimensionPixelSize(R.styleable.f81737L4, getResources().getDimensionPixelSize(R.dimen.f81336T));
        this.f83341f = typedArrayM77018i.getDimensionPixelOffset(R.styleable.f81726K4, 0);
        this.f83342g = typedArrayM77018i.getDimensionPixelOffset(R.styleable.f81715J4, 0);
        setDividerColor(MaterialResources.m77339a(context2, typedArrayM77018i, R.styleable.f81704I4).getDefaultColor());
        typedArrayM77018i.recycle();
    }

    public int getDividerColor() {
        return this.f83340d;
    }

    @Px
    public int getDividerInsetEnd() {
        return this.f83342g;
    }

    @Px
    public int getDividerInsetStart() {
        return this.f83341f;
    }

    public int getDividerThickness() {
        return this.f83339c;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int width;
        int i3;
        super.onDraw(canvas);
        boolean z2 = ViewCompat.m27870F(this) == 1;
        int i4 = z2 ? this.f83342g : this.f83341f;
        if (z2) {
            width = getWidth();
            i3 = this.f83341f;
        } else {
            width = getWidth();
            i3 = this.f83342g;
        }
        this.f83338b.setBounds(i4, 0, width - i3, getBottom() - getTop());
        this.f83338b.draw(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
        int mode = View.MeasureSpec.getMode(i4);
        int measuredHeight = getMeasuredHeight();
        if (mode == Integer.MIN_VALUE || mode == 0) {
            int i5 = this.f83339c;
            if (i5 > 0 && measuredHeight != i5) {
                measuredHeight = i5;
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
    }

    public void setDividerColor(@ColorInt int i3) {
        if (this.f83340d != i3) {
            this.f83340d = i3;
            this.f83338b.m77560a0(ColorStateList.valueOf(i3));
            invalidate();
        }
    }

    public void setDividerColorResource(@ColorRes int i3) {
        setDividerColor(ContextCompat.getColor(getContext(), i3));
    }

    public void setDividerInsetEnd(@Px int i3) {
        this.f83342g = i3;
    }

    public void setDividerInsetEndResource(@DimenRes int i3) {
        setDividerInsetEnd(getContext().getResources().getDimensionPixelOffset(i3));
    }

    public void setDividerInsetStart(@Px int i3) {
        this.f83341f = i3;
    }

    public void setDividerInsetStartResource(@DimenRes int i3) {
        setDividerInsetStart(getContext().getResources().getDimensionPixelOffset(i3));
    }

    public void setDividerThickness(@Px int i3) {
        if (this.f83339c != i3) {
            this.f83339c = i3;
            requestLayout();
        }
    }

    public void setDividerThicknessResource(@DimenRes int i3) {
        setDividerThickness(getContext().getResources().getDimensionPixelSize(i3));
    }
}
