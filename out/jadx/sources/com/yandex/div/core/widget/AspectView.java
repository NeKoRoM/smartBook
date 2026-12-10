package com.yandex.div.core.widget;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.properties.ReadWriteProperty;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\b\b`\u0018\u0000 \b2\u00020\u0001:\u0001\tR\u001c\u0010\u0007\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, m150671d2 = {"Lcom/yandex/div/core/widget/AspectView;", "", "", "getAspectRatio", "()F", "setAspectRatio", "(F)V", "aspectRatio", "x8", "Companion", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public interface AspectView {

    /* JADX INFO: renamed from: x8, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f134216a;

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/yandex/div/core/widget/AspectView$Companion;", "", "<init>", "()V", "Lkotlin/properties/ReadWriteProperty;", "Landroid/view/View;", "", "a", "()Lkotlin/properties/ReadWriteProperty;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f134216a = new Companion();

        private Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final ReadWriteProperty m122577a() {
            return ViewsKt.m122726c(Float.valueOf(0.0f), new Function1<Float, Float>() { // from class: com.yandex.div.core.widget.AspectView$Companion$aspectRatioProperty$1
                /* JADX INFO: renamed from: b */
                public final Float m122578b(float f3) {
                    return Float.valueOf(RangesKt.m151902c(f3, 0.0f));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return m122578b(((Number) obj).floatValue());
                }
            });
        }
    }

    void setAspectRatio(float f3);
}
