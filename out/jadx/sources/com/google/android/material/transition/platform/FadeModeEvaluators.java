package com.google.android.material.transition.platform;

import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes7.dex */
@RequiresApi
class FadeModeEvaluators {

    /* JADX INFO: renamed from: a */
    private static final FadeModeEvaluator f85343a = new FadeModeEvaluator() { // from class: com.google.android.material.transition.platform.FadeModeEvaluators.1
        @Override // com.google.android.material.transition.platform.FadeModeEvaluator
        /* JADX INFO: renamed from: a */
        public FadeModeResult mo78800a(float f3, float f4, float f5, float f6) {
            return FadeModeResult.m78802a(255, TransitionUtils.m78893p(0, 255, f4, f5, f3));
        }
    };

    /* JADX INFO: renamed from: b */
    private static final FadeModeEvaluator f85344b = new FadeModeEvaluator() { // from class: com.google.android.material.transition.platform.FadeModeEvaluators.2
        @Override // com.google.android.material.transition.platform.FadeModeEvaluator
        /* JADX INFO: renamed from: a */
        public FadeModeResult mo78800a(float f3, float f4, float f5, float f6) {
            return FadeModeResult.m78803b(TransitionUtils.m78893p(255, 0, f4, f5, f3), 255);
        }
    };

    /* JADX INFO: renamed from: c */
    private static final FadeModeEvaluator f85345c = new FadeModeEvaluator() { // from class: com.google.android.material.transition.platform.FadeModeEvaluators.3
        @Override // com.google.android.material.transition.platform.FadeModeEvaluator
        /* JADX INFO: renamed from: a */
        public FadeModeResult mo78800a(float f3, float f4, float f5, float f6) {
            return FadeModeResult.m78803b(TransitionUtils.m78893p(255, 0, f4, f5, f3), TransitionUtils.m78893p(0, 255, f4, f5, f3));
        }
    };

    /* JADX INFO: renamed from: d */
    private static final FadeModeEvaluator f85346d = new FadeModeEvaluator() { // from class: com.google.android.material.transition.platform.FadeModeEvaluators.4
        @Override // com.google.android.material.transition.platform.FadeModeEvaluator
        /* JADX INFO: renamed from: a */
        public FadeModeResult mo78800a(float f3, float f4, float f5, float f6) {
            float f7 = ((f5 - f4) * f6) + f4;
            return FadeModeResult.m78803b(TransitionUtils.m78893p(255, 0, f4, f7, f3), TransitionUtils.m78893p(0, 255, f7, f5, f3));
        }
    };

    /* JADX INFO: renamed from: a */
    static FadeModeEvaluator m78801a(int i3, boolean z2) {
        if (i3 == 0) {
            return z2 ? f85343a : f85344b;
        }
        if (i3 == 1) {
            return z2 ? f85344b : f85343a;
        }
        if (i3 == 2) {
            return f85345c;
        }
        if (i3 == 3) {
            return f85346d;
        }
        throw new IllegalArgumentException("Invalid fade mode: " + i3);
    }
}
