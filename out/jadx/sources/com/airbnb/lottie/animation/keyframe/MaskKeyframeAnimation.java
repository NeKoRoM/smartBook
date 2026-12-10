package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.model.content.Mask;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class MaskKeyframeAnimation {

    /* JADX INFO: renamed from: a */
    private final List f51283a;

    /* JADX INFO: renamed from: b */
    private final List f51284b;

    /* JADX INFO: renamed from: c */
    private final List f51285c;

    public MaskKeyframeAnimation(List list) {
        this.f51285c = list;
        this.f51283a = new ArrayList(list.size());
        this.f51284b = new ArrayList(list.size());
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.f51283a.add(((Mask) list.get(i3)).m43991b().mo43944m());
            this.f51284b.add(((Mask) list.get(i3)).m43992c().mo43944m());
        }
    }

    /* JADX INFO: renamed from: a */
    public List m43878a() {
        return this.f51283a;
    }

    /* JADX INFO: renamed from: b */
    public List m43879b() {
        return this.f51285c;
    }

    /* JADX INFO: renamed from: c */
    public List m43880c() {
        return this.f51284b;
    }
}
