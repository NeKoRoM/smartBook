package com.google.android.material.carousel;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes9.dex */
public final class UncontainedCarouselStrategy extends CarouselStrategy {
    /* JADX INFO: renamed from: i */
    private float m75611i(float f3, float f4, float f5) {
        float fMax = Math.max(1.5f * f5, f3);
        float f6 = 0.85f * f4;
        if (fMax > f6) {
            fMax = Math.max(f6, f5 * 1.2f);
        }
        return Math.min(f4, fMax);
    }

    /* JADX INFO: renamed from: j */
    private KeylineState m75612j(float f3, float f4, float f5, int i3, float f6, float f7, float f8) {
        float fMin = Math.min(f7, f5);
        float fM75539b = CarouselStrategy.m75539b(fMin, f5, f4);
        float fM75539b2 = CarouselStrategy.m75539b(f6, f5, f4);
        float f9 = f6 / 2.0f;
        float f10 = (f8 + 0.0f) - f9;
        float f11 = f10 + f9;
        float f12 = fMin / 2.0f;
        float f13 = (i3 * f5) + f11;
        KeylineState.Builder builderM75578h = new KeylineState.Builder(f5, f3).m75571a((f10 - f9) - f12, fM75539b, fMin).m75573c(f10, fM75539b2, f6, false).m75578h((f5 / 2.0f) + f11, 0.0f, f5, i3, true);
        builderM75578h.m75573c(f9 + f13, fM75539b2, f6, false);
        builderM75578h.m75571a(f13 + f6 + f12, fM75539b, fMin);
        return builderM75578h.m75579i();
    }

    /* JADX INFO: renamed from: k */
    private KeylineState m75613k(Context context, float f3, float f4, float f5, int i3, float f6, int i4, float f7) {
        float fMin = Math.min(f7, f5);
        float fMax = Math.max(fMin, 0.5f * f6);
        float fM75539b = CarouselStrategy.m75539b(fMax, f5, f3);
        float fM75539b2 = CarouselStrategy.m75539b(fMin, f5, f3);
        float fM75539b3 = CarouselStrategy.m75539b(f6, f5, f3);
        float f8 = (i3 * f5) + 0.0f;
        KeylineState.Builder builderM75578h = new KeylineState.Builder(f5, f4).m75571a(0.0f - (fMax / 2.0f), fM75539b, fMax).m75578h(f5 / 2.0f, 0.0f, f5, i3, true);
        if (i4 > 0) {
            float f9 = (f6 / 2.0f) + f8;
            f8 += f6;
            builderM75578h.m75573c(f9, fM75539b3, f6, false);
        }
        builderM75578h.m75571a(f8 + (CarouselStrategyHelper.m75551f(context) / 2.0f), fM75539b2, fMin);
        return builderM75578h.m75579i();
    }

    @Override // com.google.android.material.carousel.CarouselStrategy
    /* JADX INFO: renamed from: f */
    boolean mo75543f() {
        return false;
    }

    @Override // com.google.android.material.carousel.CarouselStrategy
    /* JADX INFO: renamed from: g */
    KeylineState mo75544g(Carousel carousel, View view) {
        float f3;
        float fMo75454p = carousel.mo75453f() ? carousel.mo75454p() : carousel.mo75452b();
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        float f4 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        float measuredHeight = view.getMeasuredHeight();
        if (carousel.mo75453f()) {
            float f5 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            measuredHeight = view.getMeasuredWidth();
            f3 = f5;
        } else {
            f3 = f4;
        }
        float f6 = measuredHeight + f3;
        float fM75551f = CarouselStrategyHelper.m75551f(view.getContext()) + f3;
        float fM75551f2 = CarouselStrategyHelper.m75551f(view.getContext()) + f3;
        int iMax = Math.max(1, (int) Math.floor(fMo75454p / f6));
        float f7 = fMo75454p - (iMax * f6);
        if (carousel.mo75455s() == 1) {
            float f8 = f7 / 2.0f;
            return m75612j(fMo75454p, f3, f6, iMax, Math.max(Math.min(3.0f * f8, f6), m75541d() + f3), fM75551f2, f8);
        }
        return m75613k(view.getContext(), f3, fMo75454p, f6, iMax, m75611i(fM75551f, f6, f7), f7 > 0.0f ? 1 : 0, fM75551f2);
    }
}
