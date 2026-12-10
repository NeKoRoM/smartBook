package com.google.android.material.carousel;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.math.MathUtils;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes10.dex */
public class HeroCarouselStrategy extends CarouselStrategy {

    /* JADX INFO: renamed from: d */
    private static final int[] f82707d = {1};

    /* JADX INFO: renamed from: e */
    private static final int[] f82708e = {0, 1};

    /* JADX INFO: renamed from: c */
    private int f82709c;

    @Override // com.google.android.material.carousel.CarouselStrategy
    /* JADX INFO: renamed from: g */
    KeylineState mo75544g(Carousel carousel, View view) {
        int i3;
        int iMo75452b = carousel.mo75452b();
        if (carousel.mo75453f()) {
            iMo75452b = carousel.mo75454p();
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        float f3 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        float measuredWidth = view.getMeasuredWidth() * 2;
        if (carousel.mo75453f()) {
            f3 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            measuredWidth = view.getMeasuredHeight() * 2;
        }
        float fM75541d = m75541d() + f3;
        float fMax = Math.max(m75540c() + f3, fM75541d);
        float f4 = iMo75452b;
        float fMin = Math.min(measuredWidth + f3, f4);
        float fM27401a = MathUtils.m27401a((measuredWidth / 3.0f) + f3, fM75541d + f3, fMax + f3);
        float f5 = (fMin + fM27401a) / 2.0f;
        int[] iArr = f82707d;
        int[] iArr2 = f4 < 2.0f * fM75541d ? new int[]{0} : iArr;
        int iMax = (int) Math.max(1.0d, Math.floor((f4 - (CarouselStrategyHelper.m75554i(iArr) * fMax)) / fMin));
        int iCeil = (((int) Math.ceil(f4 / fMin)) - iMax) + 1;
        int[] iArr3 = new int[iCeil];
        for (int i4 = 0; i4 < iCeil; i4++) {
            iArr3[i4] = iMax + i4;
        }
        int i5 = carousel.mo75455s() == 1 ? 1 : 0;
        Arrangement arrangementM75447c = Arrangement.m75447c(f4, fM27401a, fM75541d, fMax, i5 != 0 ? CarouselStrategy.m75538a(iArr2) : iArr2, f5, i5 != 0 ? CarouselStrategy.m75538a(f82708e) : f82708e, fMin, iArr3);
        this.f82709c = arrangementM75447c.m75451e();
        if (arrangementM75447c.m75451e() > carousel.getItemCount()) {
            arrangementM75447c = Arrangement.m75447c(f4, fM27401a, fM75541d, fMax, iArr2, f5, f82708e, fMin, iArr3);
            i3 = 0;
        } else {
            i3 = i5;
        }
        return CarouselStrategyHelper.m75549d(view.getContext(), f3, f4, arrangementM75447c, i3);
    }

    @Override // com.google.android.material.carousel.CarouselStrategy
    /* JADX INFO: renamed from: h */
    boolean mo75545h(Carousel carousel, int i3) {
        if (carousel.mo75455s() == 1) {
            if (i3 < this.f82709c && carousel.getItemCount() >= this.f82709c) {
                return true;
            }
            if (i3 >= this.f82709c && carousel.getItemCount() < this.f82709c) {
                return true;
            }
        }
        return false;
    }
}
