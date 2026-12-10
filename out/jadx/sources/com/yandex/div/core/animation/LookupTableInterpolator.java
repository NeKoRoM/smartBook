package com.yandex.div.core.animation;

import android.view.animation.Interpolator;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\t\b \u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, m150671d2 = {"Lcom/yandex/div/core/animation/LookupTableInterpolator;", "Landroid/view/animation/Interpolator;", "", "values", "<init>", "([F)V", "", "input", "getInterpolation", "(F)F", "a", "[F", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "stepSize", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public abstract class LookupTableInterpolator implements Interpolator {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final float[] values;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final float stepSize;

    public LookupTableInterpolator(float[] values) {
        Intrinsics.m151744j(values, "values");
        this.values = values;
        this.stepSize = 1.0f / ArraysKt.m151002t0(values);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float input) {
        if (input <= 0.0f) {
            return 0.0f;
        }
        if (input >= 1.0f) {
            return 1.0f;
        }
        int iH = RangesKt.m151907h((int) (ArraysKt.m151002t0(this.values) * input), this.values.length - 2);
        float f3 = this.stepSize;
        float f4 = (input - (iH * f3)) / f3;
        float[] fArr = this.values;
        float f5 = fArr[iH];
        return f5 + (f4 * (fArr[iH + 1] - f5));
    }
}
