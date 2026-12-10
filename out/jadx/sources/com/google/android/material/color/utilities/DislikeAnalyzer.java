package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes14.dex */
@RestrictTo
public final class DislikeAnalyzer {
    /* JADX INFO: renamed from: a */
    public static Hct m75958a(Hct hct) {
        return m75959b(hct) ? Hct.m75968a(hct.m75972d(), hct.m75971c(), 70.0d) : hct;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m75959b(Hct hct) {
        return ((((double) Math.round(hct.m75972d())) > 90.0d ? 1 : (((double) Math.round(hct.m75972d())) == 90.0d ? 0 : -1)) >= 0 && (((double) Math.round(hct.m75972d())) > 111.0d ? 1 : (((double) Math.round(hct.m75972d())) == 111.0d ? 0 : -1)) <= 0) && ((((double) Math.round(hct.m75971c())) > 16.0d ? 1 : (((double) Math.round(hct.m75971c())) == 16.0d ? 0 : -1)) > 0) && ((((double) Math.round(hct.m75973e())) > 65.0d ? 1 : (((double) Math.round(hct.m75973e())) == 65.0d ? 0 : -1)) < 0);
    }
}
