package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.view.ViewCompat;
import com.google.android.material.R;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.RelativeCornerSize;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes11.dex */
class RadialViewGroup extends ConstraintLayout {

    /* JADX INFO: renamed from: b */
    private final Runnable f85078b;

    /* JADX INFO: renamed from: c */
    private int f85079c;

    /* JADX INFO: renamed from: d */
    private MaterialShapeDrawable f85080d;

    public RadialViewGroup(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        LayoutInflater.from(context).inflate(R.layout.f81493p, this);
        ViewCompat.m27861A0(this, m78596m());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.f81871Y5, i3, 0);
        this.f85079c = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.f81881Z5, 0);
        this.f85078b = new Runnable() { // from class: com.google.android.material.timepicker.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f85134b.mo78557t();
            }
        };
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: k */
    private void m78595k(List list, ConstraintSet constraintSet, int i3) {
        Iterator it = list.iterator();
        float size = 0.0f;
        while (it.hasNext()) {
            constraintSet.m26182u(((View) it.next()).getId(), R.id.f81425c, i3, size);
            size += 360.0f / list.size();
        }
    }

    /* JADX INFO: renamed from: m */
    private Drawable m78596m() {
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
        this.f85080d = materialShapeDrawable;
        materialShapeDrawable.m77558Y(new RelativeCornerSize(0.5f));
        this.f85080d.m77560a0(ColorStateList.valueOf(-1));
        return this.f85080d;
    }

    /* JADX INFO: renamed from: s */
    private static boolean m78597s(View view) {
        return "skip".equals(view.getTag());
    }

    /* JADX INFO: renamed from: u */
    private void m78598u() {
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.f85078b);
            handler.post(this.f85078b);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i3, layoutParams);
        if (view.getId() == -1) {
            view.setId(ViewCompat.m27943p());
        }
        m78598u();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        mo78557t();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        m78598u();
    }

    /* JADX INFO: renamed from: p */
    int m78599p(int i3) {
        return i3 == 2 ? Math.round(this.f85079c * 0.66f) : this.f85079c;
    }

    /* JADX INFO: renamed from: q */
    public int m78600q() {
        return this.f85079c;
    }

    /* JADX INFO: renamed from: r */
    public void mo78556r(int i3) {
        this.f85079c = i3;
        mo78557t();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i3) {
        this.f85080d.m77560a0(ColorStateList.valueOf(i3));
    }

    /* JADX INFO: renamed from: t */
    protected void mo78557t() {
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.m26177p(this);
        HashMap map = new HashMap();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getId() != R.id.f81425c && !m78597s(childAt)) {
                int i4 = (Integer) childAt.getTag(R.id.f81449o);
                if (i4 == null) {
                    i4 = 1;
                }
                if (!map.containsKey(i4)) {
                    map.put(i4, new ArrayList());
                }
                ((List) map.get(i4)).add(childAt);
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            m78595k((List) entry.getValue(), constraintSet, m78599p(((Integer) entry.getKey()).intValue()));
        }
        constraintSet.m26171i(this);
    }
}
