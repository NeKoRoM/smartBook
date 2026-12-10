package com.flask.colorpicker.builder;

import com.flask.colorpicker.ColorPickerView;
import com.flask.colorpicker.renderer.ColorWheelRenderer;
import com.flask.colorpicker.renderer.FlowerColorWheelRenderer;
import com.flask.colorpicker.renderer.SimpleColorWheelRenderer;

/* JADX INFO: loaded from: classes5.dex */
public class ColorWheelRendererBuilder {

    /* JADX INFO: renamed from: com.flask.colorpicker.builder.ColorWheelRendererBuilder$1 */
    /* JADX INFO: loaded from: classes10.dex */
    static /* synthetic */ class C96271 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f72587a;

        static {
            int[] iArr = new int[ColorPickerView.WHEEL_TYPE.values().length];
            f72587a = iArr;
            try {
                iArr[ColorPickerView.WHEEL_TYPE.CIRCLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f72587a[ColorPickerView.WHEEL_TYPE.FLOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static ColorWheelRenderer m66539a(ColorPickerView.WHEEL_TYPE wheel_type) {
        int i3 = C96271.f72587a[wheel_type.ordinal()];
        if (i3 == 1) {
            return new SimpleColorWheelRenderer();
        }
        if (i3 == 2) {
            return new FlowerColorWheelRenderer();
        }
        throw new IllegalArgumentException("wrong WHEEL_TYPE");
    }
}
