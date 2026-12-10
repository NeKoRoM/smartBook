package ru.yoomoney.sdk.auth.p464ui;

import android.graphics.Color;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a\u001c\u0010\u0004\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, m150671d2 = {"HSV_ARRAY_SIZE", "", "HSV_BRIGHTNESS_INDEX", "HSV_SATURATION_INDEX", "adjustSaturationAndBrightness", "saturationMultiplier", "", "brightnessMultiplier", "auth_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ColorUtilsKt {
    private static final int HSV_ARRAY_SIZE = 3;
    private static final int HSV_BRIGHTNESS_INDEX = 2;
    private static final int HSV_SATURATION_INDEX = 1;

    public static final int adjustSaturationAndBrightness(int i3, float f3, float f4) {
        float[] fArr = new float[3];
        Color.colorToHSV(i3, fArr);
        fArr[1] = fArr[1] * f3;
        fArr[2] = fArr[2] * f4;
        return Color.HSVToColor(fArr);
    }
}
