package com.google.android.material.carousel;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes12.dex */
public class FullScreenCarouselStrategy extends CarouselStrategy {
    @Override // com.google.android.material.carousel.CarouselStrategy
    /* JADX INFO: renamed from: g */
    KeylineState mo75544g(Carousel carousel, View view) {
        float fMo75452b;
        int i3;
        int i4;
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        if (carousel.mo75453f()) {
            fMo75452b = carousel.mo75454p();
            i3 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            i4 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        } else {
            fMo75452b = carousel.mo75452b();
            i3 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
            i4 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        }
        float f3 = i3 + i4;
        return CarouselStrategyHelper.m75550e(view.getContext(), f3, fMo75452b, new Arrangement(0, 0.0f, 0.0f, 0.0f, 0, 0.0f, 0, Math.min(fMo75452b + f3, fMo75452b), 1, fMo75452b));
    }
}
