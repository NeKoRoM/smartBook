package com.yandex.div.internal.widget.indicator.animations;

import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.internal.widget.indicator.IndicatorParams;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Style;", TtmlNode.TAG_STYLE, "Lcom/yandex/div/internal/widget/indicator/animations/IndicatorAnimator;", "a", "(Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Style;)Lcom/yandex/div/internal/widget/indicator/animations/IndicatorAnimator;", "div_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class IndicatorAnimatorKt {

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f135998a;

        static {
            int[] iArr = new int[IndicatorParams.Animation.values().length];
            try {
                iArr[IndicatorParams.Animation.SCALE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IndicatorParams.Animation.WORM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IndicatorParams.Animation.SLIDER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f135998a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final IndicatorAnimator m123856a(IndicatorParams.Style style) {
        Intrinsics.m151744j(style, "style");
        int i3 = WhenMappings.f135998a[style.getAnimation().ordinal()];
        if (i3 == 1) {
            return new ScaleIndicatorAnimator(style);
        }
        if (i3 == 2) {
            return new WormIndicatorAnimator(style);
        }
        if (i3 == 3) {
            return new SliderIndicatorAnimator(style);
        }
        throw new NoWhenBranchMatchedException();
    }
}
