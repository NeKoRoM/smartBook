package com.google.android.material.transition;

/* JADX INFO: loaded from: classes7.dex */
class FadeModeEvaluators {

    /* JADX INFO: renamed from: a */
    private static final FadeModeEvaluator f85190a = new FadeModeEvaluator() { // from class: com.google.android.material.transition.FadeModeEvaluators.1
        @Override // com.google.android.material.transition.FadeModeEvaluator
        /* JADX INFO: renamed from: a */
        public FadeModeResult mo78710a(float f3, float f4, float f5, float f6) {
            return FadeModeResult.m78712a(255, TransitionUtils.m78790o(0, 255, f4, f5, f3));
        }
    };

    /* JADX INFO: renamed from: b */
    private static final FadeModeEvaluator f85191b = new FadeModeEvaluator() { // from class: com.google.android.material.transition.FadeModeEvaluators.2
        @Override // com.google.android.material.transition.FadeModeEvaluator
        /* JADX INFO: renamed from: a */
        public FadeModeResult mo78710a(float f3, float f4, float f5, float f6) {
            return FadeModeResult.m78713b(TransitionUtils.m78790o(255, 0, f4, f5, f3), 255);
        }
    };

    /* JADX INFO: renamed from: c */
    private static final FadeModeEvaluator f85192c = new FadeModeEvaluator() { // from class: com.google.android.material.transition.FadeModeEvaluators.3
        @Override // com.google.android.material.transition.FadeModeEvaluator
        /* JADX INFO: renamed from: a */
        public FadeModeResult mo78710a(float f3, float f4, float f5, float f6) {
            return FadeModeResult.m78713b(TransitionUtils.m78790o(255, 0, f4, f5, f3), TransitionUtils.m78790o(0, 255, f4, f5, f3));
        }
    };

    /* JADX INFO: renamed from: d */
    private static final FadeModeEvaluator f85193d = new FadeModeEvaluator() { // from class: com.google.android.material.transition.FadeModeEvaluators.4
        @Override // com.google.android.material.transition.FadeModeEvaluator
        /* JADX INFO: renamed from: a */
        public FadeModeResult mo78710a(float f3, float f4, float f5, float f6) {
            float f7 = ((f5 - f4) * f6) + f4;
            return FadeModeResult.m78713b(TransitionUtils.m78790o(255, 0, f4, f7, f3), TransitionUtils.m78790o(0, 255, f7, f5, f3));
        }
    };

    /* JADX INFO: renamed from: a */
    static FadeModeEvaluator m78711a(int i3, boolean z2) {
        if (i3 == 0) {
            return z2 ? f85190a : f85191b;
        }
        if (i3 == 1) {
            return z2 ? f85191b : f85190a;
        }
        if (i3 == 2) {
            return f85192c;
        }
        if (i3 == 3) {
            return f85193d;
        }
        throw new IllegalArgumentException("Invalid fade mode: " + i3);
    }
}
