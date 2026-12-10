package com.google.android.material.animation;

import android.util.Property;
import android.view.ViewGroup;
import com.google.android.material.R;

/* JADX INFO: loaded from: classes11.dex */
public class ChildrenAlphaProperty extends Property<ViewGroup, Float> {

    /* JADX INFO: renamed from: a */
    public static final Property f82177a = new ChildrenAlphaProperty("childrenAlpha");

    private ChildrenAlphaProperty(String str) {
        super(Float.class, str);
    }

    @Override // android.util.Property
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Float get(ViewGroup viewGroup) {
        Float f3 = (Float) viewGroup.getTag(R.id.f81412R);
        return f3 != null ? f3 : Float.valueOf(1.0f);
    }

    @Override // android.util.Property
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void set(ViewGroup viewGroup, Float f3) {
        float fFloatValue = f3.floatValue();
        viewGroup.setTag(R.id.f81412R, f3);
        int childCount = viewGroup.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            viewGroup.getChildAt(i3).setAlpha(fFloatValue);
        }
    }
}
