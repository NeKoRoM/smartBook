package com.google.android.material.shape;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import androidx.annotation.RestrictTo;
import com.google.android.material.canvas.CanvasCompat;

/* JADX INFO: loaded from: classes11.dex */
@RestrictTo
public abstract class ShapeableDelegate {

    /* JADX INFO: renamed from: a */
    boolean f84408a;

    /* JADX INFO: renamed from: b */
    boolean f84409b;

    /* JADX INFO: renamed from: c */
    ShapeAppearanceModel f84410c;

    /* JADX INFO: renamed from: d */
    RectF f84411d;

    /* JADX INFO: renamed from: e */
    final Path f84412e;

    /* JADX INFO: renamed from: c */
    private boolean m77725c() {
        RectF rectF = this.f84411d;
        return rectF.left <= rectF.right && rectF.top <= rectF.bottom;
    }

    /* JADX INFO: renamed from: j */
    private void m77726j() {
        if (!m77725c() || this.f84410c == null) {
            return;
        }
        ShapeAppearancePathProvider.m77662k().m77666d(this.f84410c, 1.0f, this.f84411d, this.f84412e);
    }

    /* JADX INFO: renamed from: a */
    abstract void mo77727a(View view);

    /* JADX INFO: renamed from: b */
    public boolean m77728b() {
        return this.f84408a;
    }

    /* JADX INFO: renamed from: d */
    public void m77729d(Canvas canvas, CanvasCompat.CanvasOperation canvasOperation) {
        if (!mo77734i() || this.f84412e.isEmpty()) {
            canvasOperation.mo75372a(canvas);
            return;
        }
        canvas.save();
        canvas.clipPath(this.f84412e);
        canvasOperation.mo75372a(canvas);
        canvas.restore();
    }

    /* JADX INFO: renamed from: e */
    public void m77730e(View view, RectF rectF) {
        this.f84411d = rectF;
        m77726j();
        mo77727a(view);
    }

    /* JADX INFO: renamed from: f */
    public void m77731f(View view, ShapeAppearanceModel shapeAppearanceModel) {
        this.f84410c = shapeAppearanceModel;
        m77726j();
        mo77727a(view);
    }

    /* JADX INFO: renamed from: g */
    public void m77732g(View view, boolean z2) {
        if (z2 != this.f84408a) {
            this.f84408a = z2;
            mo77727a(view);
        }
    }

    /* JADX INFO: renamed from: h */
    public void m77733h(View view, boolean z2) {
        this.f84409b = z2;
        mo77727a(view);
    }

    /* JADX INFO: renamed from: i */
    abstract boolean mo77734i();
}
