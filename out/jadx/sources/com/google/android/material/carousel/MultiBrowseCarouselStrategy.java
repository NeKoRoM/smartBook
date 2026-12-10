package com.google.android.material.carousel;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.math.MathUtils;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes10.dex */
public final class MultiBrowseCarouselStrategy extends CarouselStrategy {

    /* JADX INFO: renamed from: d */
    private static final int[] f82744d = {1};

    /* JADX INFO: renamed from: e */
    private static final int[] f82745e = {1, 0};

    /* JADX INFO: renamed from: c */
    private int f82746c = 0;

    @Override // com.google.android.material.carousel.CarouselStrategy
    /* JADX INFO: renamed from: g */
    KeylineState mo75544g(Carousel carousel, View view) {
        float fMo75452b = carousel.mo75452b();
        if (carousel.mo75453f()) {
            fMo75452b = carousel.mo75454p();
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        float f3 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        float measuredHeight = view.getMeasuredHeight();
        if (carousel.mo75453f()) {
            f3 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            measuredHeight = view.getMeasuredWidth();
        }
        float f4 = f3;
        float fM75541d = m75541d() + f4;
        float fMax = Math.max(m75540c() + f4, fM75541d);
        float fMin = Math.min(measuredHeight + f4, fMo75452b);
        float fM27401a = MathUtils.m27401a((measuredHeight / 3.0f) + f4, fM75541d + f4, fMax + f4);
        float f5 = (fMin + fM27401a) / 2.0f;
        int[] iArrM75538a = f82744d;
        if (fMo75452b < 2.0f * fM75541d) {
            iArrM75538a = new int[]{0};
        }
        int[] iArrM75538a2 = f82745e;
        if (carousel.mo75455s() == 1) {
            iArrM75538a = CarouselStrategy.m75538a(iArrM75538a);
            iArrM75538a2 = CarouselStrategy.m75538a(iArrM75538a2);
        }
        int[] iArr = iArrM75538a;
        int[] iArr2 = iArrM75538a2;
        int iMax = (int) Math.max(1.0d, Math.floor(((fMo75452b - (CarouselStrategyHelper.m75554i(iArr2) * f5)) - (CarouselStrategyHelper.m75554i(iArr) * fMax)) / fMin));
        int iCeil = (int) Math.ceil(fMo75452b / fMin);
        int i3 = (iCeil - iMax) + 1;
        int[] iArr3 = new int[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            iArr3[i4] = iCeil - i4;
        }
        Arrangement arrangementM75447c = Arrangement.m75447c(fMo75452b, fM27401a, fM75541d, fMax, iArr, f5, iArr2, fMin, iArr3);
        this.f82746c = arrangementM75447c.m75451e();
        if (m75609i(arrangementM75447c, carousel.getItemCount())) {
            arrangementM75447c = Arrangement.m75447c(fMo75452b, fM27401a, fM75541d, fMax, new int[]{arrangementM75447c.f82668c}, f5, new int[]{arrangementM75447c.f82669d}, fMin, new int[]{arrangementM75447c.f82672g});
        }
        return CarouselStrategyHelper.m75549d(view.getContext(), f4, fMo75452b, arrangementM75447c, carousel.mo75455s());
    }

    @Override // com.google.android.material.carousel.CarouselStrategy
    /* JADX INFO: renamed from: h */
    boolean mo75545h(Carousel carousel, int i3) {
        return (i3 < this.f82746c && carousel.getItemCount() >= this.f82746c) || (i3 >= this.f82746c && carousel.getItemCount() < this.f82746c);
    }

    /* JADX INFO: renamed from: i */
    boolean m75609i(Arrangement arrangement, int i3) {
        int iM75451e = arrangement.m75451e() - i3;
        boolean z2 = iM75451e > 0 && (arrangement.f82668c > 0 || arrangement.f82669d > 1);
        while (iM75451e > 0) {
            int i4 = arrangement.f82668c;
            if (i4 > 0) {
                arrangement.f82668c = i4 - 1;
            } else {
                int i5 = arrangement.f82669d;
                if (i5 > 1) {
                    arrangement.f82669d = i5 - 1;
                }
            }
            iM75451e--;
        }
        return z2;
    }
}
