package com.davemorrissey.labs.subscaleview;

import android.graphics.PointF;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class ImageViewState implements Serializable {

    /* JADX INFO: renamed from: b */
    private final float f68190b;

    /* JADX INFO: renamed from: c */
    private final float f68191c;

    /* JADX INFO: renamed from: d */
    private final float f68192d;

    /* JADX INFO: renamed from: f */
    private final int f68193f;

    public ImageViewState(float f3, PointF pointF, int i3) {
        this.f68190b = f3;
        this.f68191c = pointF.x;
        this.f68192d = pointF.y;
        this.f68193f = i3;
    }

    /* JADX INFO: renamed from: a */
    public PointF m60654a() {
        return new PointF(this.f68191c, this.f68192d);
    }

    /* JADX INFO: renamed from: b */
    public int m60655b() {
        return this.f68193f;
    }

    /* JADX INFO: renamed from: c */
    public float m60656c() {
        return this.f68190b;
    }
}
