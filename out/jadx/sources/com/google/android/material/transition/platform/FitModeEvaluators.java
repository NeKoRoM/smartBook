package com.google.android.material.transition.platform;

import android.graphics.RectF;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes7.dex */
@RequiresApi
class FitModeEvaluators {

    /* JADX INFO: renamed from: a */
    private static final FitModeEvaluator f85366a = new FitModeEvaluator() { // from class: com.google.android.material.transition.platform.FitModeEvaluators.1
        @Override // com.google.android.material.transition.platform.FitModeEvaluator
        /* JADX INFO: renamed from: a */
        public FitModeResult mo78808a(float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
            float fM78892o = TransitionUtils.m78892o(f6, f8, f4, f5, f3, true);
            float f10 = fM78892o / f6;
            float f11 = fM78892o / f8;
            return new FitModeResult(f10, f11, fM78892o, f7 * f10, fM78892o, f9 * f11);
        }

        @Override // com.google.android.material.transition.platform.FitModeEvaluator
        /* JADX INFO: renamed from: b */
        public boolean mo78809b(FitModeResult fitModeResult) {
            return fitModeResult.f85371d > fitModeResult.f85373f;
        }

        @Override // com.google.android.material.transition.platform.FitModeEvaluator
        /* JADX INFO: renamed from: c */
        public void mo78810c(RectF rectF, float f3, FitModeResult fitModeResult) {
            rectF.bottom -= Math.abs(fitModeResult.f85373f - fitModeResult.f85371d) * f3;
        }
    };

    /* JADX INFO: renamed from: b */
    private static final FitModeEvaluator f85367b = new FitModeEvaluator() { // from class: com.google.android.material.transition.platform.FitModeEvaluators.2
        @Override // com.google.android.material.transition.platform.FitModeEvaluator
        /* JADX INFO: renamed from: a */
        public FitModeResult mo78808a(float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
            float fM78892o = TransitionUtils.m78892o(f7, f9, f4, f5, f3, true);
            float f10 = fM78892o / f7;
            float f11 = fM78892o / f9;
            return new FitModeResult(f10, f11, f6 * f10, fM78892o, f8 * f11, fM78892o);
        }

        @Override // com.google.android.material.transition.platform.FitModeEvaluator
        /* JADX INFO: renamed from: b */
        public boolean mo78809b(FitModeResult fitModeResult) {
            return fitModeResult.f85370c > fitModeResult.f85372e;
        }

        @Override // com.google.android.material.transition.platform.FitModeEvaluator
        /* JADX INFO: renamed from: c */
        public void mo78810c(RectF rectF, float f3, FitModeResult fitModeResult) {
            float fAbs = (Math.abs(fitModeResult.f85372e - fitModeResult.f85370c) / 2.0f) * f3;
            rectF.left += fAbs;
            rectF.right -= fAbs;
        }
    };

    /* JADX INFO: renamed from: a */
    static FitModeEvaluator m78811a(int i3, boolean z2, RectF rectF, RectF rectF2) {
        if (i3 == 0) {
            return m78812b(z2, rectF, rectF2) ? f85366a : f85367b;
        }
        if (i3 == 1) {
            return f85366a;
        }
        if (i3 == 2) {
            return f85367b;
        }
        throw new IllegalArgumentException("Invalid fit mode: " + i3);
    }

    /* JADX INFO: renamed from: b */
    private static boolean m78812b(boolean z2, RectF rectF, RectF rectF2) {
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
