package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import com.google.android.material.R;
import com.google.android.material.resources.MaterialAttributes;
import com.google.android.material.resources.MaterialResources;

/* JADX INFO: loaded from: classes2.dex */
final class CalendarStyle {

    /* JADX INFO: renamed from: a */
    final CalendarItemStyle f83150a;

    /* JADX INFO: renamed from: b */
    final CalendarItemStyle f83151b;

    /* JADX INFO: renamed from: c */
    final CalendarItemStyle f83152c;

    /* JADX INFO: renamed from: d */
    final CalendarItemStyle f83153d;

    /* JADX INFO: renamed from: e */
    final CalendarItemStyle f83154e;

    /* JADX INFO: renamed from: f */
    final CalendarItemStyle f83155f;

    /* JADX INFO: renamed from: g */
    final CalendarItemStyle f83156g;

    /* JADX INFO: renamed from: h */
    final Paint f83157h;

    CalendarStyle(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(MaterialAttributes.m77336d(context, R.attr.f81184M, MaterialCalendar.class.getCanonicalName()), R.styleable.f81779P3);
        this.f83150a = CalendarItemStyle.m76312a(context, typedArrayObtainStyledAttributes.getResourceId(R.styleable.f81819T3, 0));
        this.f83156g = CalendarItemStyle.m76312a(context, typedArrayObtainStyledAttributes.getResourceId(R.styleable.f81799R3, 0));
        this.f83151b = CalendarItemStyle.m76312a(context, typedArrayObtainStyledAttributes.getResourceId(R.styleable.f81809S3, 0));
        this.f83152c = CalendarItemStyle.m76312a(context, typedArrayObtainStyledAttributes.getResourceId(R.styleable.f81829U3, 0));
        ColorStateList colorStateListM77339a = MaterialResources.m77339a(context, typedArrayObtainStyledAttributes, R.styleable.f81839V3);
        this.f83153d = CalendarItemStyle.m76312a(context, typedArrayObtainStyledAttributes.getResourceId(R.styleable.f81859X3, 0));
        this.f83154e = CalendarItemStyle.m76312a(context, typedArrayObtainStyledAttributes.getResourceId(R.styleable.f81849W3, 0));
        this.f83155f = CalendarItemStyle.m76312a(context, typedArrayObtainStyledAttributes.getResourceId(R.styleable.f81869Y3, 0));
        Paint paint = new Paint();
        this.f83157h = paint;
        paint.setColor(colorStateListM77339a.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
