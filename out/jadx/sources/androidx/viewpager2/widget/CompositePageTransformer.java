package androidx.viewpager2.widget;

import android.view.View;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class CompositePageTransformer implements ViewPager2.PageTransformer {

    /* JADX INFO: renamed from: a */
    private final List f48231a;

    @Override // androidx.viewpager2.widget.ViewPager2.PageTransformer
    /* JADX INFO: renamed from: a */
    public void mo41367a(View view, float f3) {
        Iterator it = this.f48231a.iterator();
        while (it.hasNext()) {
            ((ViewPager2.PageTransformer) it.next()).mo41367a(view, f3);
        }
    }
}
