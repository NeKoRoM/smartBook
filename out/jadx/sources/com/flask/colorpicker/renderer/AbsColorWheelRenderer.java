package com.flask.colorpicker.renderer;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public abstract class AbsColorWheelRenderer implements ColorWheelRenderer {

    /* JADX INFO: renamed from: a */
    protected ColorWheelRenderOption f72589a;

    /* JADX INFO: renamed from: b */
    protected List f72590b = new ArrayList();

    @Override // com.flask.colorpicker.renderer.ColorWheelRenderer
    /* JADX INFO: renamed from: a */
    public ColorWheelRenderOption mo66549a() {
        if (this.f72589a == null) {
            this.f72589a = new ColorWheelRenderOption();
        }
        return this.f72589a;
    }

    @Override // com.flask.colorpicker.renderer.ColorWheelRenderer
    /* JADX INFO: renamed from: b */
    public void mo66550b(ColorWheelRenderOption colorWheelRenderOption) {
        this.f72589a = colorWheelRenderOption;
        this.f72590b.clear();
    }

    @Override // com.flask.colorpicker.renderer.ColorWheelRenderer
    /* JADX INFO: renamed from: c */
    public List mo66551c() {
        return this.f72590b;
    }

    /* JADX INFO: renamed from: e */
    protected int m66552e(float f3, float f4) {
        return Math.max(1, (int) ((3.063052912151454d / Math.asin(f4 / f3)) + 0.5d));
    }

    /* JADX INFO: renamed from: f */
    protected int m66553f() {
        return Math.round(this.f72589a.f72595e * 255.0f);
    }
}
