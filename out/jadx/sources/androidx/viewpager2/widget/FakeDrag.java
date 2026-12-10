package androidx.viewpager2.widget;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes8.dex */
final class FakeDrag {

    /* JADX INFO: renamed from: a */
    private final ViewPager2 f48232a;

    /* JADX INFO: renamed from: b */
    private final ScrollEventAdapter f48233b;

    /* JADX INFO: renamed from: c */
    private final RecyclerView f48234c;

    FakeDrag(ViewPager2 viewPager2, ScrollEventAdapter scrollEventAdapter, RecyclerView recyclerView) {
        this.f48232a = viewPager2;
        this.f48233b = scrollEventAdapter;
        this.f48234c = recyclerView;
    }

    /* JADX INFO: renamed from: a */
    boolean m41368a() {
        return this.f48233b.m41382g();
    }
}
