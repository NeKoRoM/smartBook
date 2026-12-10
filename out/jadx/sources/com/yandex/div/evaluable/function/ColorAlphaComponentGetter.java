package com.yandex.div.evaluable.function;

import com.yandex.div.evaluable.types.Color;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m150671d2 = {"Lcom/yandex/div/evaluable/function/ColorAlphaComponentGetter;", "Lcom/yandex/div/evaluable/function/ColorComponentGetter;", "<init>", "()V", "", "h", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "name", "div-evaluable"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class ColorAlphaComponentGetter extends ColorComponentGetter {

    /* JADX INFO: renamed from: g */
    public static final ColorAlphaComponentGetter f134498g = new ColorAlphaComponentGetter();

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private static final String name = "getColorAlpha";

    private ColorAlphaComponentGetter() {
        super(new Function1<Color, Integer>() { // from class: com.yandex.div.evaluable.function.ColorAlphaComponentGetter.1
            /* JADX INFO: renamed from: b */
            public final Integer m122962b(int i3) {
                return Integer.valueOf(Color.m123103a(i3));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m122962b(((Color) obj).getValue());
            }
        });
    }

    @Override // com.yandex.div.evaluable.Function
    /* JADX INFO: renamed from: f */
    public String getName() {
        return name;
    }
}
