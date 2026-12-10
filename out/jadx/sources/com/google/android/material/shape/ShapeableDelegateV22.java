package com.google.android.material.shape;

import android.graphics.Outline;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes4.dex */
@RequiresApi
class ShapeableDelegateV22 extends ShapeableDelegate {

    /* JADX INFO: renamed from: f */
    private boolean f84413f;

    /* JADX INFO: renamed from: g */
    private float f84414g;

    /* JADX INFO: renamed from: l */
    private float m77736l() {
        RectF rectF;
        ShapeAppearanceModel shapeAppearanceModel = this.f84410c;
        if (shapeAppearanceModel == null || (rectF = this.f84411d) == null) {
            return 0.0f;
        }
        return shapeAppearanceModel.f84329f.mo77508a(rectF);
    }

    @DoNotInline
    /* JADX INFO: renamed from: m */
    private void m77737m(View view) {
        view.setOutlineProvider(new ViewOutlineProvider() { // from class: com.google.android.material.shape.ShapeableDelegateV22.1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view2, Outline outline) {
                ShapeableDelegateV22 shapeableDelegateV22 = ShapeableDelegateV22.this;
                if (shapeableDelegateV22.f84410c == null || shapeableDelegateV22.f84411d.isEmpty()) {
                    return;
                }
                ShapeableDelegateV22 shapeableDelegateV23 = ShapeableDelegateV22.this;
                RectF rectF = shapeableDelegateV23.f84411d;
                outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, shapeableDelegateV23.f84414g);
            }
        });
    }

    /* JADX INFO: renamed from: n */
    private boolean m77738n() {
        ShapeAppearanceModel shapeAppearanceModel;
        if (this.f84411d.isEmpty() || (shapeAppearanceModel = this.f84410c) == null) {
            return false;
        }
        return shapeAppearanceModel.m77614u(this.f84411d);
    }

    /* JADX INFO: renamed from: o */
    private boolean m77739o() {
        ShapeAppearanceModel shapeAppearanceModel;
        if (!this.f84411d.isEmpty() && (shapeAppearanceModel = this.f84410c) != null && this.f84409b && !shapeAppearanceModel.m77614u(this.f84411d) && m77740p(this.f84410c)) {
            float fMo77508a = this.f84410c.m77611r().mo77508a(this.f84411d);
            float fMo77508a2 = this.f84410c.m77613t().mo77508a(this.f84411d);
            float fMo77508a3 = this.f84410c.m77604j().mo77508a(this.f84411d);
            float fMo77508a4 = this.f84410c.m77606l().mo77508a(this.f84411d);
            if (fMo77508a == 0.0f && fMo77508a3 == 0.0f && fMo77508a2 == fMo77508a4) {
                RectF rectF = this.f84411d;
                rectF.set(rectF.left - fMo77508a2, rectF.top, rectF.right, rectF.bottom);
                this.f84414g = fMo77508a2;
                return true;
            }
            if (fMo77508a == 0.0f && fMo77508a2 == 0.0f && fMo77508a3 == fMo77508a4) {
                RectF rectF2 = this.f84411d;
                rectF2.set(rectF2.left, rectF2.top - fMo77508a3, rectF2.right, rectF2.bottom);
                this.f84414g = fMo77508a3;
                return true;
            }
            if (fMo77508a2 == 0.0f && fMo77508a4 == 0.0f && fMo77508a == fMo77508a3) {
                RectF rectF3 = this.f84411d;
                rectF3.set(rectF3.left, rectF3.top, rectF3.right + fMo77508a, rectF3.bottom);
                this.f84414g = fMo77508a;
                return true;
            }
            if (fMo77508a3 == 0.0f && fMo77508a4 == 0.0f && fMo77508a == fMo77508a2) {
                RectF rectF4 = this.f84411d;
                rectF4.set(rectF4.left, rectF4.top, rectF4.right, rectF4.bottom + fMo77508a);
                this.f84414g = fMo77508a;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: p */
    private static boolean m77740p(ShapeAppearanceModel shapeAppearanceModel) {
        return (shapeAppearanceModel.m77610q() instanceof RoundedCornerTreatment) && (shapeAppearanceModel.m77612s() instanceof RoundedCornerTreatment) && (shapeAppearanceModel.m77603i() instanceof RoundedCornerTreatment) && (shapeAppearanceModel.m77605k() instanceof RoundedCornerTreatment);
    }

    @Override // com.google.android.material.shape.ShapeableDelegate
    /* JADX INFO: renamed from: a */
    void mo77727a(View view) {
        this.f84414g = m77736l();
        this.f84413f = m77738n() || m77739o();
        view.setClipToOutline(!mo77734i());
        if (mo77734i()) {
            view.invalidate();
        } else {
            view.invalidateOutline();
        }
    }

    @Override // com.google.android.material.shape.ShapeableDelegate
    /* JADX INFO: renamed from: i */
    boolean mo77734i() {
        return !this.f84413f || this.f84408a;
    }
}
