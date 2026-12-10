package com.google.android.material.transition;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.ShapeAppearancePathProvider;

/* JADX INFO: loaded from: classes11.dex */
class MaskEvaluator {

    /* JADX INFO: renamed from: a */
    private final Path f85221a = new Path();

    /* JADX INFO: renamed from: b */
    private final Path f85222b = new Path();

    /* JADX INFO: renamed from: c */
    private final Path f85223c = new Path();

    /* JADX INFO: renamed from: d */
    private final ShapeAppearancePathProvider f85224d = ShapeAppearancePathProvider.m77662k();

    /* JADX INFO: renamed from: e */
    private ShapeAppearanceModel f85225e;

    MaskEvaluator() {
    }

    /* JADX INFO: renamed from: a */
    void m78723a(Canvas canvas) {
        if (Build.VERSION.SDK_INT >= 23) {
            canvas.clipPath(this.f85221a);
        } else {
            canvas.clipPath(this.f85222b);
            canvas.clipPath(this.f85223c, Region.Op.UNION);
        }
    }

    /* JADX INFO: renamed from: b */
    void m78724b(float f3, ShapeAppearanceModel shapeAppearanceModel, ShapeAppearanceModel shapeAppearanceModel2, RectF rectF, RectF rectF2, RectF rectF3, MaterialContainerTransform.ProgressThresholds progressThresholds) {
        ShapeAppearanceModel shapeAppearanceModelM78791p = TransitionUtils.m78791p(shapeAppearanceModel, shapeAppearanceModel2, rectF, rectF3, progressThresholds.m78742d(), progressThresholds.m78741c(), f3);
        this.f85225e = shapeAppearanceModelM78791p;
        this.f85224d.m77666d(shapeAppearanceModelM78791p, 1.0f, rectF2, this.f85222b);
        this.f85224d.m77666d(this.f85225e, 1.0f, rectF3, this.f85223c);
        if (Build.VERSION.SDK_INT >= 23) {
            this.f85221a.op(this.f85222b, this.f85223c, Path.Op.UNION);
        }
    }

    /* JADX INFO: renamed from: c */
    ShapeAppearanceModel m78725c() {
        return this.f85225e;
    }

    /* JADX INFO: renamed from: d */
    Path m78726d() {
        return this.f85221a;
    }
}
