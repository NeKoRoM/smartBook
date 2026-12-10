package androidx.viewpager2.widget;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
final class CompositeOnPageChangeCallback extends ViewPager2.OnPageChangeCallback {

    /* JADX INFO: renamed from: d */
    private final List f48230d;

    CompositeOnPageChangeCallback(int i3) {
        this.f48230d = new ArrayList(i3);
    }

    /* JADX INFO: renamed from: c */
    private void m41364c(ConcurrentModificationException concurrentModificationException) {
        throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", concurrentModificationException);
    }

    /* JADX INFO: renamed from: a */
    void m41365a(ViewPager2.OnPageChangeCallback onPageChangeCallback) {
        this.f48230d.add(onPageChangeCallback);
    }

    /* JADX INFO: renamed from: b */
    void m41366b(ViewPager2.OnPageChangeCallback onPageChangeCallback) {
        this.f48230d.remove(onPageChangeCallback);
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageScrollStateChanged(int i3) {
        try {
            Iterator it = this.f48230d.iterator();
            while (it.hasNext()) {
                ((ViewPager2.OnPageChangeCallback) it.next()).onPageScrollStateChanged(i3);
            }
        } catch (ConcurrentModificationException e3) {
            m41364c(e3);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageScrolled(int i3, float f3, int i4) {
        try {
            Iterator it = this.f48230d.iterator();
            while (it.hasNext()) {
                ((ViewPager2.OnPageChangeCallback) it.next()).onPageScrolled(i3, f3, i4);
            }
        } catch (ConcurrentModificationException e3) {
            m41364c(e3);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageSelected(int i3) {
        try {
            Iterator it = this.f48230d.iterator();
            while (it.hasNext()) {
                ((ViewPager2.OnPageChangeCallback) it.next()).onPageSelected(i3);
            }
        } catch (ConcurrentModificationException e3) {
            m41364c(e3);
        }
    }
}
