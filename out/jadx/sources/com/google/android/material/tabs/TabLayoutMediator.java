package com.google.android.material.tabs;

import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes13.dex */
public final class TabLayoutMediator {

    /* JADX INFO: renamed from: a */
    private final TabLayout f84761a;

    /* JADX INFO: renamed from: b */
    private final ViewPager2 f84762b;

    /* JADX INFO: renamed from: c */
    private final boolean f84763c;

    /* JADX INFO: renamed from: d */
    private final boolean f84764d;

    /* JADX INFO: renamed from: e */
    private final TabConfigurationStrategy f84765e;

    /* JADX INFO: renamed from: f */
    private RecyclerView.Adapter f84766f;

    /* JADX INFO: renamed from: g */
    private boolean f84767g;

    /* JADX INFO: renamed from: h */
    private TabLayoutOnPageChangeCallback f84768h;

    /* JADX INFO: renamed from: i */
    private TabLayout.OnTabSelectedListener f84769i;

    /* JADX INFO: renamed from: j */
    private RecyclerView.AdapterDataObserver f84770j;

    /* JADX INFO: loaded from: classes8.dex */
    private class PagerAdapterObserver extends RecyclerView.AdapterDataObserver {
        PagerAdapterObserver() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            TabLayoutMediator.this.m78170b();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int i3, int i4) {
            TabLayoutMediator.this.m78170b();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int i3, int i4, Object obj) {
            TabLayoutMediator.this.m78170b();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeInserted(int i3, int i4) {
            TabLayoutMediator.this.m78170b();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeMoved(int i3, int i4, int i5) {
            TabLayoutMediator.this.m78170b();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeRemoved(int i3, int i4) {
            TabLayoutMediator.this.m78170b();
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public interface TabConfigurationStrategy {
        /* JADX INFO: renamed from: a */
        void mo78171a(TabLayout.Tab tab, int i3);
    }

    /* JADX INFO: loaded from: classes.dex */
    private static class TabLayoutOnPageChangeCallback extends ViewPager2.OnPageChangeCallback {

        /* JADX INFO: renamed from: d */
        private final WeakReference f84772d;

        /* JADX INFO: renamed from: e */
        private int f84773e;

        /* JADX INFO: renamed from: f */
        private int f84774f;

        TabLayoutOnPageChangeCallback(TabLayout tabLayout) {
            this.f84772d = new WeakReference(tabLayout);
            m78172a();
        }

        /* JADX INFO: renamed from: a */
        void m78172a() {
            this.f84774f = 0;
            this.f84773e = 0;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrollStateChanged(int i3) {
            this.f84773e = this.f84774f;
            this.f84774f = i3;
            TabLayout tabLayout = (TabLayout) this.f84772d.get();
            if (tabLayout != null) {
                tabLayout.m78103V(this.f84774f);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrolled(int i3, float f3, int i4) {
            TabLayout tabLayout = (TabLayout) this.f84772d.get();
            if (tabLayout != null) {
                int i5 = this.f84774f;
                tabLayout.m78100P(i3, f3, i5 != 2 || this.f84773e == 1, (i5 == 2 && this.f84773e == 0) ? false : true, false);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageSelected(int i3) {
            TabLayout tabLayout = (TabLayout) this.f84772d.get();
            if (tabLayout == null || tabLayout.getSelectedTabPosition() == i3 || i3 >= tabLayout.getTabCount()) {
                return;
            }
            int i4 = this.f84774f;
            tabLayout.m78096L(tabLayout.m78088B(i3), i4 == 0 || (i4 == 2 && this.f84773e == 0));
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    private static class ViewPagerOnTabSelectedListener implements TabLayout.OnTabSelectedListener {

        /* JADX INFO: renamed from: a */
        private final ViewPager2 f84775a;

        /* JADX INFO: renamed from: b */
        private final boolean f84776b;

        ViewPagerOnTabSelectedListener(ViewPager2 viewPager2, boolean z2) {
            this.f84775a = viewPager2;
            this.f84776b = z2;
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        /* JADX INFO: renamed from: a */
        public void mo78111a(TabLayout.Tab tab) {
            this.f84775a.m41401l(tab.m78131g(), this.f84776b);
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        /* JADX INFO: renamed from: b */
        public void mo78112b(TabLayout.Tab tab) {
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        /* JADX INFO: renamed from: c */
        public void mo78113c(TabLayout.Tab tab) {
        }
    }

    public TabLayoutMediator(TabLayout tabLayout, ViewPager2 viewPager2, TabConfigurationStrategy tabConfigurationStrategy) {
        this(tabLayout, viewPager2, true, tabConfigurationStrategy);
    }

    public TabLayoutMediator(TabLayout tabLayout, ViewPager2 viewPager2, boolean z2, TabConfigurationStrategy tabConfigurationStrategy) {
        this(tabLayout, viewPager2, z2, true, tabConfigurationStrategy);
    }

    public TabLayoutMediator(TabLayout tabLayout, ViewPager2 viewPager2, boolean z2, boolean z3, TabConfigurationStrategy tabConfigurationStrategy) {
        this.f84761a = tabLayout;
        this.f84762b = viewPager2;
        this.f84763c = z2;
        this.f84764d = z3;
        this.f84765e = tabConfigurationStrategy;
    }

    /* JADX INFO: renamed from: a */
    public void m78169a() {
        if (this.f84767g) {
            throw new IllegalStateException("TabLayoutMediator is already attached");
        }
        RecyclerView.Adapter adapter = this.f84762b.getAdapter();
        this.f84766f = adapter;
        if (adapter == null) {
            throw new IllegalStateException("TabLayoutMediator attached before ViewPager2 has an adapter");
        }
        this.f84767g = true;
        TabLayoutOnPageChangeCallback tabLayoutOnPageChangeCallback = new TabLayoutOnPageChangeCallback(this.f84761a);
        this.f84768h = tabLayoutOnPageChangeCallback;
        this.f84762b.m41398h(tabLayoutOnPageChangeCallback);
        ViewPagerOnTabSelectedListener viewPagerOnTabSelectedListener = new ViewPagerOnTabSelectedListener(this.f84762b, this.f84764d);
        this.f84769i = viewPagerOnTabSelectedListener;
        this.f84761a.m78105h(viewPagerOnTabSelectedListener);
        if (this.f84763c) {
            PagerAdapterObserver pagerAdapterObserver = new PagerAdapterObserver();
            this.f84770j = pagerAdapterObserver;
            this.f84766f.registerAdapterDataObserver(pagerAdapterObserver);
        }
        m78170b();
        this.f84761a.m78098N(this.f84762b.getCurrentItem(), 0.0f, true);
    }

    /* JADX INFO: renamed from: b */
    void m78170b() {
        this.f84761a.m78093H();
        RecyclerView.Adapter adapter = this.f84766f;
        if (adapter != null) {
            int itemCount = adapter.getItemCount();
            for (int i3 = 0; i3 < itemCount; i3++) {
                TabLayout.Tab tabM78090E = this.f84761a.m78090E();
                this.f84765e.mo78171a(tabM78090E, i3);
                this.f84761a.m78108k(tabM78090E, false);
            }
            if (itemCount > 0) {
                int iMin = Math.min(this.f84762b.getCurrentItem(), this.f84761a.getTabCount() - 1);
                if (iMin != this.f84761a.getSelectedTabPosition()) {
                    TabLayout tabLayout = this.f84761a;
                    tabLayout.m78095K(tabLayout.m78088B(iMin));
                }
            }
        }
    }
}
