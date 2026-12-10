package com.yandex.div.evaluable.function;

import com.yandex.div.evaluable.types.Color;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m150671d2 = {"Lcom/yandex/div/evaluable/function/ColorAlphaComponentSetter;", "Lcom/yandex/div/evaluable/function/ColorComponentSetter;", "<init>", "()V", "", "h", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "name", "div-evaluable"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class ColorAlphaComponentSetter extends ColorComponentSetter {

    /* JADX INFO: renamed from: g */
    public static final ColorAlphaComponentSetter f134501g = new ColorAlphaComponentSetter();

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private static final String name = "setColorAlpha";

    private ColorAlphaComponentSetter() {
        super(new Function2<Color, Double, Color>() { // from class: com.yandex.div.evaluable.function.ColorAlphaComponentSetter.1
            /* JADX INFO: renamed from: b */
            public final int m122963b(int i3, double d3) {
                return Color.INSTANCE.m123114a(ColorFunctionsKt.m122969d(d3), Color.m123111i(i3), Color.m123109g(i3), Color.m123104b(i3));
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return Color.m123105c(m122963b(((Color) obj).getValue(), ((Number) obj2).doubleValue()));
            }
        });
    }

    @Override // com.yandex.div.evaluable.Function
    /* JADX INFO: renamed from: f */
    public String getName() {
        return name;
    }
}
