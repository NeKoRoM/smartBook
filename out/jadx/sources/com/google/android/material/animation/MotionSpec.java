package com.google.android.material.animation;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.util.Property;
import androidx.collection.SimpleArrayMap;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class MotionSpec {

    /* JADX INFO: renamed from: a */
    private final SimpleArrayMap f82184a = new SimpleArrayMap();

    /* JADX INFO: renamed from: b */
    private final SimpleArrayMap f82185b = new SimpleArrayMap();

    /* JADX INFO: renamed from: a */
    private static void m74734a(MotionSpec motionSpec, Animator animator) {
        if (animator instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            motionSpec.m74745l(objectAnimator.getPropertyName(), objectAnimator.getValues());
            motionSpec.m74746m(objectAnimator.getPropertyName(), MotionTiming.m74747b(objectAnimator));
        } else {
            throw new IllegalArgumentException("Animator must be an ObjectAnimator: " + animator);
        }
    }

    /* JADX INFO: renamed from: b */
    private PropertyValuesHolder[] m74735b(PropertyValuesHolder[] propertyValuesHolderArr) {
        PropertyValuesHolder[] propertyValuesHolderArr2 = new PropertyValuesHolder[propertyValuesHolderArr.length];
        for (int i3 = 0; i3 < propertyValuesHolderArr.length; i3++) {
            propertyValuesHolderArr2[i3] = propertyValuesHolderArr[i3].clone();
        }
        return propertyValuesHolderArr2;
    }

    /* JADX INFO: renamed from: c */
    public static MotionSpec m74736c(Context context, TypedArray typedArray, int i3) {
        int resourceId;
        if (!typedArray.hasValue(i3) || (resourceId = typedArray.getResourceId(i3, 0)) == 0) {
            return null;
        }
        return m74737d(context, resourceId);
    }

    /* JADX INFO: renamed from: d */
    public static MotionSpec m74737d(Context context, int i3) {
        try {
            Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, i3);
            if (animatorLoadAnimator instanceof AnimatorSet) {
                return m74738e(((AnimatorSet) animatorLoadAnimator).getChildAnimations());
            }
            if (animatorLoadAnimator == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(animatorLoadAnimator);
            return m74738e(arrayList);
        } catch (Exception e3) {
            Log.w("MotionSpec", "Can't load animation resource ID #0x" + Integer.toHexString(i3), e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    private static MotionSpec m74738e(List list) {
        MotionSpec motionSpec = new MotionSpec();
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            m74734a(motionSpec, (Animator) list.get(i3));
        }
        return motionSpec;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MotionSpec) {
            return this.f82184a.equals(((MotionSpec) obj).f82184a);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public ObjectAnimator m74739f(String str, Object obj, Property property) {
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(obj, m74740g(str));
        objectAnimatorOfPropertyValuesHolder.setProperty(property);
        m74741h(str).m74749a(objectAnimatorOfPropertyValuesHolder);
        return objectAnimatorOfPropertyValuesHolder;
    }

    /* JADX INFO: renamed from: g */
    public PropertyValuesHolder[] m74740g(String str) {
        if (m74743j(str)) {
            return m74735b((PropertyValuesHolder[]) this.f82185b.get(str));
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: h */
    public MotionTiming m74741h(String str) {
        if (m74744k(str)) {
            return (MotionTiming) this.f82184a.get(str);
        }
        throw new IllegalArgumentException();
    }

    public int hashCode() {
        return this.f82184a.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public long m74742i() {
        int size = this.f82184a.getSize();
        long jMax = 0;
        for (int i3 = 0; i3 < size; i3++) {
            MotionTiming motionTiming = (MotionTiming) this.f82184a.m2633k(i3);
            jMax = Math.max(jMax, motionTiming.m74750c() + motionTiming.m74751d());
        }
        return jMax;
    }

    /* JADX INFO: renamed from: j */
    public boolean m74743j(String str) {
        return this.f82185b.get(str) != null;
    }

    /* JADX INFO: renamed from: k */
    public boolean m74744k(String str) {
        return this.f82184a.get(str) != null;
    }

    /* JADX INFO: renamed from: l */
    public void m74745l(String str, PropertyValuesHolder[] propertyValuesHolderArr) {
        this.f82185b.put(str, propertyValuesHolderArr);
    }

    /* JADX INFO: renamed from: m */
    public void m74746m(String str, MotionTiming motionTiming) {
        this.f82184a.put(str, motionTiming);
    }

    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " timings: " + this.f82184a + "}\n";
    }
}
