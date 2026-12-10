package com.google.android.material.transition;

import android.graphics.RectF;

/* JADX INFO: loaded from: classes4.dex */
class FitModeEvaluators {

    /* JADX INFO: renamed from: a */
    private static final FitModeEvaluator f85213a = new FitModeEvaluator() { // from class: com.google.android.material.transition.FitModeEvaluators.1
        @Override // com.google.android.material.transition.FitModeEvaluator
        /* JADX INFO: renamed from: a */
        public FitModeResult mo78718a(float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
            float fM78789n = TransitionUtils.m78789n(f6, f8, f4, f5, f3, true);
            float f10 = fM78789n / f6;
            float f11 = fM78789n / f8;
            return new FitModeResult(f10, f11, fM78789n, f7 * f10, fM78789n, f9 * f11);
        }

        @Override // com.google.android.material.transition.FitModeEvaluator
        /* JADX INFO: renamed from: b */
        public boolean mo78719b(FitModeResult fitModeResult) {
            return fitModeResult.f85218d > fitModeResult.f85220f;
        }

        @Override // com.google.android.material.transition.FitModeEvaluator
        /* JADX INFO: renamed from: c */
        public void mo78720c(RectF rectF, float f3, FitModeResult fitModeResult) {
            rectF.bottom -= Math.abs(fitModeResult.f85220f - fitModeResult.f85218d) * f3;
        }
    };

    /* JADX INFO: renamed from: b */
    private static final FitModeEvaluator f85214b = new FitModeEvaluator() { // from class: com.google.android.material.transition.FitModeEvaluators.2
        @Override // com.google.android.material.transition.FitModeEvaluator
        /* JADX INFO: renamed from: a */
        public FitModeResult mo78718a(float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
            float fM78789n = TransitionUtils.m78789n(f7, f9, f4, f5, f3, true);
            float f10 = fM78789n / f7;
            float f11 = fM78789n / f9;
            return new FitModeResult(f10, f11, f6 * f10, fM78789n, f8 * f11, fM78789n);
        }

        @Override // com.google.android.material.transition.FitModeEvaluator
        /* JADX INFO: renamed from: b */
        public boolean mo78719b(FitModeResult fitModeResult) {
            return fitModeResult.f85217c > fitModeResult.f85219e;
        }

        @Override // com.google.android.material.transition.FitModeEvaluator
        /* JADX INFO: renamed from: c */
        public void mo78720c(RectF rectF, float f3, FitModeResult fitModeResult) {
            float fAbs = (Math.abs(fitModeResult.f85219e - fitModeResult.f85217c) / 2.0f) * f3;
            rectF.left += fAbs;
            rectF.right -= fAbs;
        }
    };

    /* JADX INFO: renamed from: a */
    static FitModeEvaluator m78721a(int i3, boolean z2, RectF rectF, RectF rectF2) {
        if (i3 == 0) {
            return m78722b(z2, rectF, rectF2) ? f85213a : f85214b;
        }
        if (i3 == 1) {
            return f85213a;
        }
        if (i3 == 2) {
            return f85214b;
        }
        throw new IllegalArgumentException("Invalid fit mode: " + i3);
    }

    /* JADX INFO: renamed from: b */
    private static boolean m78722b(boolean z2, RectF rectF, RectF rectF2) {
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        float fWidth2 = rectF2.width();
        float fHeight2 = rectF2.height();
        float f3 = (fHeight2 * fWidth) / fWidth2;
        float f4 = (fWidth2 * fHeight) / fWidth;
        if (z2) {
            if (f3 < fHeight) {
                return false;
            }
        } else if (f4 < fHeight2) {
            return false;
        }
        return true;
    }
}
