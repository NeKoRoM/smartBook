package com.google.android.material.carousel;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes13.dex */
abstract class CarouselOrientationHelper {

    /* JADX INFO: renamed from: a */
    final int f82698a;

    private CarouselOrientationHelper(int i3) {
        this.f82698a = i3;
    }

    /* JADX INFO: renamed from: b */
    private static CarouselOrientationHelper m75515b(final CarouselLayoutManager carouselLayoutManager) {
        return new CarouselOrientationHelper(0) { // from class: com.google.android.material.carousel.CarouselOrientationHelper.2
            @Override // com.google.android.material.carousel.CarouselOrientationHelper
            /* JADX INFO: renamed from: a */
            public void mo75518a(RectF rectF, RectF rectF2, RectF rectF3) {
                float f3 = rectF2.left;
                float f4 = rectF3.left;
                if (f3 < f4 && rectF2.right > f4) {
                    float f5 = f4 - f3;
                    rectF.left += f5;
                    rectF2.left += f5;
                }
                float f6 = rectF2.right;
                float f7 = rectF3.right;
                if (f6 <= f7 || rectF2.left >= f7) {
                    return;
                }
                float f8 = f6 - f7;
                rectF.right = Math.max(rectF.right - f8, rectF.left);
                rectF2.right = Math.max(rectF2.right - f8, rectF2.left);
            }

            @Override // com.google.android.material.carousel.CarouselOrientationHelper
            /* JADX INFO: renamed from: e */
            public float mo75519e(RecyclerView.LayoutParams layoutParams) {
                return ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            }

            @Override // com.google.android.material.carousel.CarouselOrientationHelper
            /* JADX INFO: renamed from: f */
            public RectF mo75520f(float f3, float f4, float f5, float f6) {
                return new RectF(f6, 0.0f, f4 - f6, f3);
            }

            @Override // com.google.android.material.carousel.CarouselOrientationHelper
            /* JADX INFO: renamed from: g */
            int mo75521g() {
                return carouselLayoutManager.getHeight() - carouselLayoutManager.getPaddingBottom();
            }

            @Override // com.google.android.material.carousel.CarouselOrientationHelper
            /* JADX INFO: renamed from: h */
            int mo75522h() {
                return carouselLayoutManager.m75513y0() ? mo75523i() : mo75524j();
            }

            @Override // com.google.android.material.carousel.CarouselOrientationHelper
            /* JADX INFO: renamed from: i */
            int mo75523i() {
                return 0;
            }

            @Override // com.google.android.material.carousel.CarouselOrientationHelper
            /* JADX INFO: renamed from: j */
            int mo75524j() {
                return carouselLayoutManager.getWidth();
            }

            @Override // com.google.android.material.carousel.CarouselOrientationHelper
            /* JADX INFO: renamed from: k */
            int mo75525k() {
                return carouselLayoutManager.m75513y0() ? mo75524j() : mo75523i();
            }

            @Override // com.google.android.material.carousel.CarouselOrientationHelper
            /* JADX INFO: renamed from: l */
            int mo75526l() {
                return carouselLayoutManager.getPaddingTop();
            }

            @Override // com.google.android.material.carousel.CarouselOrientationHelper
            /* JADX INFO: renamed from: m */
            public void mo75527m(View view, int i3, int i4) {
                int iMo75526l = mo75526l();
                carouselLayoutManager.layoutDecoratedWithMargins(view, i3, iMo75526l, i4, iMo75526l + m75531p(view));
            }

            @Override // com.google.android.material.carousel.CarouselOrientationHelper
            /* JADX INFO: renamed from: n */
            public void mo75528n(RectF rectF, RectF rectF2, RectF rectF3) {
                if (rectF2.right <= rectF3.left) {
                    float fFloor = ((float) Math.floor(rectF.right)) - 1.0f;
                    rectF.right = fFloor;
                    rectF.left = Math.min(rectF.left, fFloor);
                }
                if (rectF2.left >= rectF3.right) {
                    float fCeil = ((float) Math.ceil(rectF.left)) + 1.0f;
                    rectF.left = fCeil;
                    rectF.right = Math.max(fCeil, rectF.right);
                }
            }

            @Override // com.google.android.material.carousel.CarouselOrientationHelper
            /* JADX INFO: renamed from: o */
            public void mo75529o(View view, Rect rect, float f3, float f4) {
                view.offsetLeftAndRight((int) (f4 - (rect.left + f3)));
            }

            /* JADX INFO: renamed from: p */
            int m75531p(View view) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                return carouselLayoutManager.getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            }
        };
    }

    /* JADX INFO: renamed from: c */
    static CarouselOrientationHelper m75516c(CarouselLayoutManager carouselLayoutManager, int i3) {
        if (i3 == 0) {
            return m75515b(carouselLayoutManager);
        }
        if (i3 == 1) {
            return m75517d(carouselLayoutManager);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    /* JADX INFO: renamed from: d */
    private static CarouselOrientationHelper m75517d(final CarouselLayoutManager carouselLayoutManager) {
        return new CarouselOrientationHelper(1) { // from class: com.google.android.material.carousel.CarouselOrientationHelper.1
            @Override // com.google.android.material.carousel.CarouselOrientationHelper
            /* JADX INFO: renamed from: a */
            public void mo75518a(RectF rectF, RectF rectF2, RectF rectF3) {
                float f3 = rectF2.top;
                float f4 = rectF3.top;
                if (f3 < f4 && rectF2.bottom > f4) {
                    float f5 = f4 - f3;
                    rectF.top += f5;
                    rectF3.top += f5;
                }
                float f6 = rectF2.bottom;
                float f7 = rectF3.bottom;
                if (f6 <= f7 || rectF2.top >= f7) {
                    return;
                }
                float f8 = f6 - f7;
                rectF.bottom = Math.max(rectF.bottom - f8, rectF.top);
                rectF2.bottom = Math.max(rectF2.bottom - f8, rectF2.top);
            }

            @Override // com.google.android.material.carousel.CarouselOrientationHelper
            /* JADX INFO: renamed from: e */
            public float mo75519e(RecyclerView.LayoutParams layoutParams) {
                return ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            }

            @Override // com.google.android.material.carousel.CarouselOrientationHelper
            /* JADX INFO: renamed from: f */
            public RectF mo75520f(float f3, float f4, float f5, float f6) {
                return new RectF(0.0f, f5, f4, f3 - f5);
            }

            @Override // com.google.android.material.carousel.CarouselOrientationHelper
            /* JADX INFO: renamed from: g */
            int mo75521g() {
                return carouselLayoutManager.getHeight();
            }

            @Override // com.google.android.material.carousel.CarouselOrientationHelper
            /* JADX INFO: renamed from: h */
            int mo75522h() {
                return mo75521g();
            }

            @Override // com.google.android.material.carousel.CarouselOrientationHelper
            /* JADX INFO: renamed from: i */
            int mo75523i() {
                return carouselLayoutManager.getPaddingLeft();
            }

            @Override // com.google.android.material.carousel.CarouselOrientationHelper
            /* JADX INFO: renamed from: j */
            int mo75524j() {
                return carouselLayoutManager.getWidth() - carouselLayoutManager.getPaddingRight();
            }

            @Override // com.google.android.material.carousel.CarouselOrientationHelper
            /* JADX INFO: renamed from: k */
            int mo75525k() {
                return mo75526l();
            }

            @Override // com.google.android.material.carousel.CarouselOrientationHelper
            /* JADX INFO: renamed from: l */
            int mo75526l() {
                return 0;
            }

            @Override // com.google.android.material.carousel.CarouselOrientationHelper
            /* JADX INFO: renamed from: m */
            public void mo75527m(View view, int i3, int i4) {
                int iMo75523i = mo75523i();
                carouselLayoutManager.layoutDecoratedWithMargins(view, iMo75523i, i3, iMo75523i + m75530p(view), i4);
            }

            @Override // com.google.android.material.carousel.CarouselOrientationHelper
            /* JADX INFO: renamed from: n */
            public void mo75528n(RectF rectF, RectF rectF2, RectF rectF3) {
                if (rectF2.bottom <= rectF3.top) {
                    float fFloor = ((float) Math.floor(rectF.bottom)) - 1.0f;
                    rectF.bottom = fFloor;
                    rectF.top = Math.min(rectF.top, fFloor);
                }
                if (rectF2.top >= rectF3.bottom) {
                    float fCeil = ((float) Math.ceil(rectF.top)) + 1.0f;
                    rectF.top = fCeil;
                    rectF.bottom = Math.max(fCeil, rectF.bottom);
                }
            }

            @Override // com.google.android.material.carousel.CarouselOrientationHelper
            /* JADX INFO: renamed from: o */
            public void mo75529o(View view, Rect rect, float f3, float f4) {
                view.offsetTopAndBottom((int) (f4 - (rect.top + f3)));
            }

            /* JADX INFO: renamed from: p */
            int m75530p(View view) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                return carouselLayoutManager.getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            }
        };
    }

    /* JADX INFO: renamed from: a */
    abstract void mo75518a(RectF rectF, RectF rectF2, RectF rectF3);

    /* JADX INFO: renamed from: e */
    abstract float mo75519e(RecyclerView.LayoutParams layoutParams);

    /* JADX INFO: renamed from: f */
    abstract RectF mo75520f(float f3, float f4, float f5, float f6);

    /* JADX INFO: renamed from: g */
    abstract int mo75521g();

    /* JADX INFO: renamed from: h */
    abstract int mo75522h();

    /* JADX INFO: renamed from: i */
    abstract int mo75523i();

    /* JADX INFO: renamed from: j */
    abstract int mo75524j();

    /* JADX INFO: renamed from: k */
    abstract int mo75525k();

    /* JADX INFO: renamed from: l */
    abstract int mo75526l();

    /* JADX INFO: renamed from: m */
    abstract void mo75527m(View view, int i3, int i4);

    /* JADX INFO: renamed from: n */
    abstract void mo75528n(RectF rectF, RectF rectF2, RectF rectF3);

    /* JADX INFO: renamed from: o */
    abstract void mo75529o(View view, Rect rect, float f3, float f4);
}
