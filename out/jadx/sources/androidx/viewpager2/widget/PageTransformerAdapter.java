package androidx.viewpager2.widget;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Locale;

/* JADX INFO: loaded from: classes11.dex */
final class PageTransformerAdapter extends ViewPager2.OnPageChangeCallback {

    /* JADX INFO: renamed from: d */
    private final LinearLayoutManager f48236d;

    /* JADX INFO: renamed from: e */
    private ViewPager2.PageTransformer f48237e;

    PageTransformerAdapter(LinearLayoutManager linearLayoutManager) {
        this.f48236d = linearLayoutManager;
    }

    /* JADX INFO: renamed from: a */
    ViewPager2.PageTransformer m41370a() {
        return this.f48237e;
    }

    /* JADX INFO: renamed from: b */
    void m41371b(ViewPager2.PageTransformer pageTransformer) {
        this.f48237e = pageTransformer;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageScrollStateChanged(int i3) {
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageScrolled(int i3, float f3, int i4) {
        if (this.f48237e == null) {
            return;
        }
        float f4 = -f3;
        for (int i5 = 0; i5 < this.f48236d.getChildCount(); i5++) {
            View childAt = this.f48236d.getChildAt(i5);
            if (childAt == null) {
                throw new IllegalStateException(String.format(Locale.US, "LayoutManager returned a null child at pos %d/%d while transforming pages", Integer.valueOf(i5), Integer.valueOf(this.f48236d.getChildCount())));
            }
            this.f48237e.mo41367a(childAt, (this.f48236d.getPosition(childAt) - i3) + f4);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageSelected(int i3) {
    }
}
