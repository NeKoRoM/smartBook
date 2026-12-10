package com.google.android.material.carousel;

import android.content.Context;
import com.google.android.material.R;

/* JADX INFO: loaded from: classes9.dex */
final class CarouselStrategyHelper {
    /* JADX INFO: renamed from: a */
    static float m75546a(float f3, float f4, int i3) {
        return f3 + (Math.max(0, i3 - 1) * f4);
    }

    /* JADX INFO: renamed from: b */
    static float m75547b(float f3, float f4, int i3) {
        return i3 > 0 ? f3 + (f4 / 2.0f) : f3;
    }

    /* JADX INFO: renamed from: c */
    static KeylineState m75548c(Context context, float f3, float f4, Arrangement arrangement) {
        float f5;
        float fMin = Math.min(m75551f(context) + f3, arrangement.f82671f);
        float f6 = fMin / 2.0f;
        float f7 = 0.0f - f6;
        float fM75547b = m75547b(0.0f, arrangement.f82667b, arrangement.f82668c);
        float fM75555j = m75555j(0.0f, m75546a(fM75547b, arrangement.f82667b, (int) Math.floor(arrangement.f82668c / 2.0f)), arrangement.f82667b, arrangement.f82668c);
        float fM75547b2 = m75547b(fM75555j, arrangement.f82670e, arrangement.f82669d);
        float fM75555j2 = m75555j(fM75555j, m75546a(fM75547b2, arrangement.f82670e, (int) Math.floor(arrangement.f82669d / 2.0f)), arrangement.f82670e, arrangement.f82669d);
        float fM75547b3 = m75547b(fM75555j2, arrangement.f82671f, arrangement.f82672g);
        float fM75555j3 = m75555j(fM75555j2, m75546a(fM75547b3, arrangement.f82671f, arrangement.f82672g), arrangement.f82671f, arrangement.f82672g);
        float fM75547b4 = m75547b(fM75555j3, arrangement.f82670e, arrangement.f82669d);
        float fM75547b5 = m75547b(m75555j(fM75555j3, m75546a(fM75547b4, arrangement.f82670e, (int) Math.ceil(arrangement.f82669d / 2.0f)), arrangement.f82670e, arrangement.f82669d), arrangement.f82667b, arrangement.f82668c);
        float f8 = f6 + f4;
        float fM75539b = CarouselStrategy.m75539b(fMin, arrangement.f82671f, f3);
        float fM75539b2 = CarouselStrategy.m75539b(arrangement.f82667b, arrangement.f82671f, f3);
        float fM75539b3 = CarouselStrategy.m75539b(arrangement.f82670e, arrangement.f82671f, f3);
        KeylineState.Builder builderM75571a = new KeylineState.Builder(arrangement.f82671f, f4).m75571a(f7, fM75539b, fMin);
        int i3 = arrangement.f82668c;
        if (i3 > 0) {
            builderM75571a.m75577g(fM75547b, fM75539b2, arrangement.f82667b, (int) Math.floor(i3 / 2.0f));
        }
        int i4 = arrangement.f82669d;
        if (i4 > 0) {
            builderM75571a.m75577g(fM75547b2, fM75539b3, arrangement.f82670e, (int) Math.floor(i4 / 2.0f));
        }
        builderM75571a.m75578h(fM75547b3, 0.0f, arrangement.f82671f, arrangement.f82672g, true);
        int i5 = arrangement.f82669d;
        if (i5 > 0) {
            f5 = 2.0f;
            builderM75571a.m75577g(fM75547b4, fM75539b3, arrangement.f82670e, (int) Math.ceil(i5 / 2.0f));
        } else {
            f5 = 2.0f;
        }
        int i6 = arrangement.f82668c;
        if (i6 > 0) {
            builderM75571a.m75577g(fM75547b5, fM75539b2, arrangement.f82667b, (int) Math.ceil(i6 / f5));
        }
        builderM75571a.m75571a(f8, fM75539b, fMin);
        return builderM75571a.m75579i();
    }

    /* JADX INFO: renamed from: d */
    static KeylineState m75549d(Context context, float f3, float f4, Arrangement arrangement, int i3) {
        return i3 == 1 ? m75548c(context, f3, f4, arrangement) : m75550e(context, f3, f4, arrangement);
    }

    /* JADX INFO: renamed from: e */
    static KeylineState m75550e(Context context, float f3, float f4, Arrangement arrangement) {
        float fMin = Math.min(m75551f(context) + f3, arrangement.f82671f);
        float f5 = fMin / 2.0f;
        float f6 = 0.0f - f5;
        float fM75547b = m75547b(0.0f, arrangement.f82671f, arrangement.f82672g);
        float fM75555j = m75555j(0.0f, m75546a(fM75547b, arrangement.f82671f, arrangement.f82672g), arrangement.f82671f, arrangement.f82672g);
        float fM75547b2 = m75547b(fM75555j, arrangement.f82670e, arrangement.f82669d);
        float fM75547b3 = m75547b(m75555j(fM75555j, fM75547b2, arrangement.f82670e, arrangement.f82669d), arrangement.f82667b, arrangement.f82668c);
        float f7 = f5 + f4;
        float fM75539b = CarouselStrategy.m75539b(fMin, arrangement.f82671f, f3);
        float fM75539b2 = CarouselStrategy.m75539b(arrangement.f82667b, arrangement.f82671f, f3);
        float fM75539b3 = CarouselStrategy.m75539b(arrangement.f82670e, arrangement.f82671f, f3);
        KeylineState.Builder builderM75578h = new KeylineState.Builder(arrangement.f82671f, f4).m75571a(f6, fM75539b, fMin).m75578h(fM75547b, 0.0f, arrangement.f82671f, arrangement.f82672g, true);
        if (arrangement.f82669d > 0) {
            builderM75578h.m75572b(fM75547b2, fM75539b3, arrangement.f82670e);
        }
        int i3 = arrangement.f82668c;
        if (i3 > 0) {
            builderM75578h.m75577g(fM75547b3, fM75539b2, arrangement.f82667b, i3);
        }
        builderM75578h.m75571a(f7, fM75539b, fMin);
        return builderM75578h.m75579i();
    }

    /* JADX INFO: renamed from: f */
    static float m75551f(Context context) {
        return context.getResources().getDimension(R.dimen.f81305B);
    }

    /* JADX INFO: renamed from: g */
    static float m75552g(Context context) {
        return context.getResources().getDimension(R.dimen.f81307C);
    }

    /* JADX INFO: renamed from: h */
    static float m75553h(Context context) {
        return context.getResources().getDimension(R.dimen.f81309D);
    }

    /* JADX INFO: renamed from: i */
    static int m75554i(int[] iArr) {
        int i3 = Integer.MIN_VALUE;
        for (int i4 : iArr) {
            if (i4 > i3) {
                i3 = i4;
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: j */
    static float m75555j(float f3, float f4, float f5, int i3) {
        return i3 > 0 ? f4 + (f5 / 2.0f) : f3;
    }
}
