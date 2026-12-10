package com.google.android.material.transition.platform;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
import androidx.annotation.RequiresApi;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.ShapeAppearancePathProvider;

/* JADX INFO: loaded from: classes11.dex */
@RequiresApi
class MaskEvaluator {

    /* JADX INFO: renamed from: a */
    private final Path f85374a = new Path();

    /* JADX INFO: renamed from: b */
    private final Path f85375b = new Path();

    /* JADX INFO: renamed from: c */
    private final Path f85376c = new Path();

    /* JADX INFO: renamed from: d */
    private final ShapeAppearancePathProvider f85377d = ShapeAppearancePathProvider.m77662k();

    /* JADX INFO: renamed from: e */
    private ShapeAppearanceModel f85378e;

    MaskEvaluator() {
    }

    /* JADX INFO: renamed from: a */
    void m78813a(Canvas canvas) {
        if (Build.VERSION.SDK_INT >= 23) {
            canvas.clipPath(this.f85374a);
        } else {
            canvas.clipPath(this.f85375b);
            canvas.clipPath(this.f85376c, Region.Op.UNION);
        }
    }

    /* JADX INFO: renamed from: b */
    void m78814b(float f3, ShapeAppearanceModel shapeAppearanceModel, ShapeAppearanceModel shapeAppearanceModel2, RectF rectF, RectF rectF2, RectF rectF3, MaterialContainerTransform.ProgressThresholds progressThresholds) {
        ShapeAppearanceModel shapeAppearanceModelM78894q = TransitionUtils.m78894q(shapeAppearanceModel, shapeAppearanceModel2, rectF, rectF3, progressThresholds.m78833d(), progressThresholds.m78832c(), f3);
        this.f85378e = shapeAppearanceModelM78894q;
        this.f85377d.m77666d(shapeAppearanceModelM78894q, 1.0f, rectF2, this.f85375b);
        this.f85377d.m77666d(this.f85378e, 1.0f, rectF3, this.f85376c);
        if (Build.VERSION.SDK_INT >= 23) {
            this.f85374a.op(this.f85375b, this.f85376c, Path.Op.UNION);
        }
    }

    /* JADX INFO: renamed from: c */
    ShapeAppearanceModel m78815c() {
        return this.f85378e;
    }

    /* JADX INFO: renamed from: d */
    Path m78816d() {
        return this.f85374a;
    }
}
