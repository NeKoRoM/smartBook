package com.airbnb.lottie.model.content;

import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.animatable.AnimatableShapeValue;

/* JADX INFO: loaded from: classes.dex */
public class Mask {

    /* JADX INFO: renamed from: a */
    private final MaskMode f51445a;

    /* JADX INFO: renamed from: b */
    private final AnimatableShapeValue f51446b;

    /* JADX INFO: renamed from: c */
    private final AnimatableIntegerValue f51447c;

    /* JADX INFO: renamed from: d */
    private final boolean f51448d;

    /* JADX INFO: loaded from: classes11.dex */
    public enum MaskMode {
        MASK_MODE_ADD,
        MASK_MODE_SUBTRACT,
        MASK_MODE_INTERSECT,
        MASK_MODE_NONE
    }

    public Mask(MaskMode maskMode, AnimatableShapeValue animatableShapeValue, AnimatableIntegerValue animatableIntegerValue, boolean z2) {
        this.f51445a = maskMode;
        this.f51446b = animatableShapeValue;
        this.f51447c = animatableIntegerValue;
        this.f51448d = z2;
    }

    /* JADX INFO: renamed from: a */
    public MaskMode m43990a() {
        return this.f51445a;
    }

    /* JADX INFO: renamed from: b */
    public AnimatableShapeValue m43991b() {
        return this.f51446b;
    }

    /* JADX INFO: renamed from: c */
    public AnimatableIntegerValue m43992c() {
        return this.f51447c;
    }

    /* JADX INFO: renamed from: d */
    public boolean m43993d() {
        return this.f51448d;
    }
}
