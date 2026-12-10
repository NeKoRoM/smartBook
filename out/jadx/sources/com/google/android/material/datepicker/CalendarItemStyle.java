package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.widget.TextView;
import androidx.core.util.Preconditions;
import androidx.core.view.ViewCompat;
import com.google.android.material.R;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;

/* JADX INFO: loaded from: classes14.dex */
final class CalendarItemStyle {

    /* JADX INFO: renamed from: a */
    private final Rect f83144a;

    /* JADX INFO: renamed from: b */
    private final ColorStateList f83145b;

    /* JADX INFO: renamed from: c */
    private final ColorStateList f83146c;

    /* JADX INFO: renamed from: d */
    private final ColorStateList f83147d;

    /* JADX INFO: renamed from: e */
    private final int f83148e;

    /* JADX INFO: renamed from: f */
    private final ShapeAppearanceModel f83149f;

    private CalendarItemStyle(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i3, ShapeAppearanceModel shapeAppearanceModel, Rect rect) {
        Preconditions.m27667e(rect.left);
        Preconditions.m27667e(rect.top);
        Preconditions.m27667e(rect.right);
        Preconditions.m27667e(rect.bottom);
        this.f83144a = rect;
        this.f83145b = colorStateList2;
        this.f83146c = colorStateList;
        this.f83147d = colorStateList3;
        this.f83148e = i3;
        this.f83149f = shapeAppearanceModel;
    }

    /* JADX INFO: renamed from: a */
    static CalendarItemStyle m76312a(Context context, int i3) {
        Preconditions.m27664b(i3 != 0, "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i3, R.styleable.f81879Z3);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.f81890a4, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.f81912c4, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.f81901b4, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.f81923d4, 0));
        ColorStateList colorStateListM77339a = MaterialResources.m77339a(context, typedArrayObtainStyledAttributes, R.styleable.f81934e4);
        ColorStateList colorStateListM77339a2 = MaterialResources.m77339a(context, typedArrayObtainStyledAttributes, R.styleable.f81989j4);
        ColorStateList colorStateListM77339a3 = MaterialResources.m77339a(context, typedArrayObtainStyledAttributes, R.styleable.f81967h4);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.f81978i4, 0);
        ShapeAppearanceModel shapeAppearanceModelM77641m = ShapeAppearanceModel.m77595b(context, typedArrayObtainStyledAttributes.getResourceId(R.styleable.f81945f4, 0), typedArrayObtainStyledAttributes.getResourceId(R.styleable.f81956g4, 0)).m77641m();
        typedArrayObtainStyledAttributes.recycle();
        return new CalendarItemStyle(colorStateListM77339a, colorStateListM77339a2, colorStateListM77339a3, dimensionPixelSize, shapeAppearanceModelM77641m, rect);
    }

    /* JADX INFO: renamed from: b */
    int m76313b() {
        return this.f83144a.bottom;
    }

    /* JADX INFO: renamed from: c */
    int m76314c() {
        return this.f83144a.top;
    }

    /* JADX INFO: renamed from: d */
    void m76315d(TextView textView) {
        m76316e(textView, null, null);
    }

    /* JADX INFO: renamed from: e */
    void m76316e(TextView textView, ColorStateList colorStateList, ColorStateList colorStateList2) {
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
        MaterialShapeDrawable materialShapeDrawable2 = new MaterialShapeDrawable();
        materialShapeDrawable.setShapeAppearanceModel(this.f83149f);
        materialShapeDrawable2.setShapeAppearanceModel(this.f83149f);
        if (colorStateList == null) {
            colorStateList = this.f83146c;
        }
        materialShapeDrawable.m77560a0(colorStateList);
        materialShapeDrawable.m77571k0(this.f83148e, this.f83147d);
        if (colorStateList2 == null) {
            colorStateList2 = this.f83145b;
        }
        textView.setTextColor(colorStateList2);
        RippleDrawable rippleDrawable = new RippleDrawable(this.f83145b.withAlpha(30), materialShapeDrawable, materialShapeDrawable2);
        Rect rect = this.f83144a;
        ViewCompat.m27861A0(textView, new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom));
    }
}
