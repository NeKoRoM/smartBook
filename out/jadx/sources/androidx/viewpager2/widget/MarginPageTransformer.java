package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public final class MarginPageTransformer implements ViewPager2.PageTransformer {

    /* JADX INFO: renamed from: a */
    private final int f48235a;

    /* JADX INFO: renamed from: b */
    private ViewPager2 m41369b(View view) {
        ViewParent parent = view.getParent();
        ViewParent parent2 = parent.getParent();
        if ((parent instanceof RecyclerView) && (parent2 instanceof ViewPager2)) {
            return (ViewPager2) parent2;
        }
        throw new IllegalStateException("Expected the page view to be managed by a ViewPager2 instance.");
    }

    @Override // androidx.viewpager2.widget.ViewPager2.PageTransformer
    /* JADX INFO: renamed from: a */
    public void mo41367a(View view, float f3) {
        ViewPager2 viewPager2M41369b = m41369b(view);
        float f4 = this.f48235a * f3;
        if (viewPager2M41369b.getOrientation() != 0) {
            view.setTranslationY(f4);
            return;
        }
        if (viewPager2M41369b.m41396e()) {
            f4 = -f4;
        }
        view.setTranslationX(f4);
    }
}
