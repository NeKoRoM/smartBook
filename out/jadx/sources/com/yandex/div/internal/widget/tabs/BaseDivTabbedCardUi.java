package com.yandex.div.internal.widget.tabs;

import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.collection.ArrayMap;
import androidx.core.view.ViewCompat;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.yandex.div.core.font.DivTypefaceProvider;
import com.yandex.div.core.util.ViewsKt;
import com.yandex.div.internal.Assert;
import com.yandex.div.internal.Log;
import com.yandex.div.internal.core.ExpressionSubscriber;
import com.yandex.div.internal.util.Views;
import com.yandex.div.internal.viewpool.ViewPool;
import com.yandex.div.internal.widget.tabs.BaseDivTabbedCardUi.Input.TabBase;
import com.yandex.div.json.expressions.ExpressionResolver;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes11.dex */
public abstract class BaseDivTabbedCardUi<TAB_DATA extends Input.TabBase<ACTION>, TAB_VIEW, ACTION> {

    /* JADX INFO: renamed from: a */
    private final ViewPool f136122a;

    /* JADX INFO: renamed from: b */
    private final View f136123b;

    /* JADX INFO: renamed from: c */
    private final AbstractTabBar f136124c;

    /* JADX INFO: renamed from: d */
    private final BaseTabTitleBarHost f136125d;

    /* JADX INFO: renamed from: e */
    protected final ScrollableViewPager f136126e;

    /* JADX INFO: renamed from: f */
    private HeightCalculatorFactory f136127f;

    /* JADX INFO: renamed from: g */
    private final ViewPagerFixedSizeLayout f136128g;

    /* JADX INFO: renamed from: h */
    private ViewPagerFixedSizeLayout.HeightCalculator f136129h;

    /* JADX INFO: renamed from: k */
    private final String f136132k;

    /* JADX INFO: renamed from: l */
    private final String f136133l;

    /* JADX INFO: renamed from: m */
    private final ActiveTabClickListener f136134m;

    /* JADX INFO: renamed from: i */
    private final Map f136130i = new ArrayMap();

    /* JADX INFO: renamed from: j */
    private final Map f136131j = new ArrayMap();

    /* JADX INFO: renamed from: n */
    private final PagerAdapter f136135n = new PagerAdapter() { // from class: com.yandex.div.internal.widget.tabs.BaseDivTabbedCardUi.1

        /* JADX INFO: renamed from: a */
        private SparseArray f136139a;

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i3, Object obj) {
            if (ViewsKt.m120822f(BaseDivTabbedCardUi.this.f136126e)) {
                i3 = (getCount() - i3) - 1;
            }
            ViewGroup viewGroup2 = (ViewGroup) obj;
            ((Binding) BaseDivTabbedCardUi.this.f136130i.remove(viewGroup2)).m124000c();
            BaseDivTabbedCardUi.this.f136131j.remove(Integer.valueOf(i3));
            Log.m123252a("BaseDivTabbedCardUi", "destroyItem pos " + i3);
            viewGroup.removeView(viewGroup2);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            if (BaseDivTabbedCardUi.this.f136137p == null) {
                return 0;
            }
            return BaseDivTabbedCardUi.this.f136137p.mo122247a().size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(Object obj) {
            return -2;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i3) {
            ViewGroup viewGroup2;
            if (ViewsKt.m120822f(BaseDivTabbedCardUi.this.f136126e)) {
                i3 = (getCount() - i3) - 1;
            }
            Log.m123252a("BaseDivTabbedCardUi", "instantiateItem pos " + i3);
            Binding binding = (Binding) BaseDivTabbedCardUi.this.f136131j.get(Integer.valueOf(i3));
            if (binding != null) {
                viewGroup2 = binding.f136142a;
                Assert.m123217f(binding.f136142a.getParent());
            } else {
                ViewGroup viewGroup3 = (ViewGroup) BaseDivTabbedCardUi.this.f136122a.mo123570b(BaseDivTabbedCardUi.this.f136133l);
                Binding binding2 = new Binding(viewGroup3, (Input.TabBase) BaseDivTabbedCardUi.this.f136137p.mo122247a().get(i3), i3);
                BaseDivTabbedCardUi.this.f136131j.put(Integer.valueOf(i3), binding2);
                viewGroup2 = viewGroup3;
                binding = binding2;
            }
            viewGroup.addView(viewGroup2);
            BaseDivTabbedCardUi.this.f136130i.put(viewGroup2, binding);
            if (i3 == BaseDivTabbedCardUi.this.f136126e.getCurrentItem()) {
                binding.m123999b();
            }
            SparseArray<Parcelable> sparseArray = this.f136139a;
            if (sparseArray != null) {
                viewGroup2.restoreHierarchyState(sparseArray);
            }
            return viewGroup2;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View view, Object obj) {
            return obj == view;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void restoreState(Parcelable parcelable, ClassLoader classLoader) {
            if (!(parcelable instanceof Bundle)) {
                this.f136139a = null;
                return;
            }
            Bundle bundle = (Bundle) parcelable;
            bundle.setClassLoader(getClass().getClassLoader());
            this.f136139a = bundle.getSparseParcelableArray("div_tabs_child_states");
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Parcelable saveState() {
            SparseArray<Parcelable> sparseArray = new SparseArray<>(BaseDivTabbedCardUi.this.f136130i.size());
            Iterator it = BaseDivTabbedCardUi.this.f136130i.keySet().iterator();
            while (it.hasNext()) {
                ((ViewGroup) it.next()).saveHierarchyState(sparseArray);
            }
            Bundle bundle = new Bundle();
            bundle.putSparseParcelableArray("div_tabs_child_states", sparseArray);
            return bundle;
        }
    };

    /* JADX INFO: renamed from: o */
    private boolean f136136o = false;

    /* JADX INFO: renamed from: p */
    private Input f136137p = null;

    /* JADX INFO: renamed from: q */
    private boolean f136138q = false;

    /* JADX INFO: loaded from: classes5.dex */
    public interface AbstractTabBar<ACTION> {

        /* JADX INFO: loaded from: classes7.dex */
        public interface Host<ACTION> {
            /* JADX INFO: renamed from: a */
            void mo123996a(Object obj, int i3);

            /* JADX INFO: renamed from: b */
            void mo123997b(int i3, boolean z2);
        }

        /* JADX INFO: renamed from: a */
        void mo123991a(int i3);

        /* JADX INFO: renamed from: b */
        void mo123992b(int i3);

        /* JADX INFO: renamed from: c */
        void mo123993c(List list, int i3, ExpressionResolver expressionResolver, ExpressionSubscriber expressionSubscriber);

        /* JADX INFO: renamed from: d */
        void mo123994d(int i3, float f3);

        /* JADX INFO: renamed from: e */
        void mo123995e(ViewPool viewPool, String str);

        ViewPager.OnPageChangeListener getCustomPageChangeListener();

        void setHost(Host host);

        void setTypefaceProvider(DivTypefaceProvider divTypefaceProvider);
    }

    /* JADX INFO: loaded from: classes10.dex */
    public interface ActiveTabClickListener<ACTION> {
        /* JADX INFO: renamed from: a */
        void mo122239a(Object obj, int i3);
    }

    /* JADX INFO: loaded from: classes7.dex */
    private class BaseTabTitleBarHost implements AbstractTabBar.Host<ACTION> {
        private BaseTabTitleBarHost() {
        }

        @Override // com.yandex.div.internal.widget.tabs.BaseDivTabbedCardUi.AbstractTabBar.Host
        /* JADX INFO: renamed from: a */
        public void mo123996a(Object obj, int i3) {
            BaseDivTabbedCardUi.this.f136134m.mo122239a(obj, i3);
        }

        @Override // com.yandex.div.internal.widget.tabs.BaseDivTabbedCardUi.AbstractTabBar.Host
        /* JADX INFO: renamed from: b */
        public void mo123997b(int i3, boolean z2) {
            if (z2) {
                BaseDivTabbedCardUi.this.f136136o = true;
            }
            BaseDivTabbedCardUi.this.f136126e.setCurrentItem(i3);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private class Binding {

        /* JADX INFO: renamed from: a */
        private final ViewGroup f136142a;

        /* JADX INFO: renamed from: b */
        private final Input.TabBase f136143b;

        /* JADX INFO: renamed from: c */
        private final int f136144c;

        /* JADX INFO: renamed from: d */
        private Object f136145d;

        private Binding(ViewGroup viewGroup, Input.TabBase tabBase, int i3) {
            this.f136142a = viewGroup;
            this.f136143b = tabBase;
            this.f136144c = i3;
        }

        /* JADX INFO: renamed from: b */
        void m123999b() {
            if (this.f136145d != null) {
                return;
            }
            this.f136145d = BaseDivTabbedCardUi.this.mo122183o(this.f136142a, this.f136143b, this.f136144c);
        }

        /* JADX INFO: renamed from: c */
        void m124000c() {
            Object obj = this.f136145d;
            if (obj == null) {
                return;
            }
            BaseDivTabbedCardUi.this.mo122184x(obj);
            this.f136145d = null;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private class DataBindingTransformer implements ViewPager.PageTransformer {
        private DataBindingTransformer() {
        }

        @Override // androidx.viewpager.widget.ViewPager.PageTransformer
        /* JADX INFO: renamed from: a */
        public void mo41317a(View view, float f3) {
            Binding binding;
            if (!BaseDivTabbedCardUi.this.f136138q && f3 > -1.0f && f3 < 1.0f && (binding = (Binding) BaseDivTabbedCardUi.this.f136130i.get(view)) != null) {
                binding.m123999b();
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public interface Input<TAB extends TabBase> {

        /* JADX INFO: loaded from: classes13.dex */
        public interface SimpleTab<ITM, ACTION> extends TabBase<ACTION> {
        }

        /* JADX INFO: loaded from: classes12.dex */
        public interface TabBase<ACTION> {
            /* JADX INFO: renamed from: a */
            Integer mo122167a();

            /* JADX INFO: renamed from: b */
            Object mo122168b();

            /* JADX INFO: renamed from: c */
            Integer mo122169c();

            String getTitle();
        }

        /* JADX INFO: renamed from: a */
        List mo122247a();
    }

    /* JADX INFO: loaded from: classes4.dex */
    private class PagerChangeListener implements ViewPager.OnPageChangeListener {

        /* JADX INFO: renamed from: a */
        int f136148a;

        private PagerChangeListener() {
            this.f136148a = 0;
        }

        /* JADX INFO: renamed from: a */
        private void m124001a(int i3) {
            if (BaseDivTabbedCardUi.this.f136129h == null || BaseDivTabbedCardUi.this.f136128g == null) {
                return;
            }
            BaseDivTabbedCardUi.this.f136129h.mo123966d(i3, 0.0f);
            BaseDivTabbedCardUi.this.f136128g.requestLayout();
        }

        /* JADX INFO: renamed from: e */
        private void m124002e(int i3, float f3) {
            if (BaseDivTabbedCardUi.this.f136128g == null || BaseDivTabbedCardUi.this.f136129h == null) {
                return;
            }
            BaseDivTabbedCardUi.this.f136129h.mo123966d(i3, f3);
            if (BaseDivTabbedCardUi.this.f136128g.m124138a(i3, f3)) {
                if (!BaseDivTabbedCardUi.this.f136128g.isInLayout()) {
                    BaseDivTabbedCardUi.this.f136128g.requestLayout();
                    return;
                }
                ViewPagerFixedSizeLayout viewPagerFixedSizeLayout = BaseDivTabbedCardUi.this.f136128g;
                final ViewPagerFixedSizeLayout viewPagerFixedSizeLayout2 = BaseDivTabbedCardUi.this.f136128g;
                Objects.requireNonNull(viewPagerFixedSizeLayout2);
                viewPagerFixedSizeLayout.post(new Runnable() { // from class: com.yandex.div.internal.widget.tabs.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        viewPagerFixedSizeLayout2.requestLayout();
                    }
                });
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        /* JADX INFO: renamed from: b */
        public void mo41264b(int i3) {
            if (BaseDivTabbedCardUi.this.f136129h == null) {
                BaseDivTabbedCardUi.this.f136126e.requestLayout();
            } else if (this.f136148a == 0) {
                m124001a(i3);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        /* JADX INFO: renamed from: c */
        public void mo41265c(int i3, float f3, int i4) {
            if (this.f136148a != 0) {
                m124002e(i3, f3);
            }
            if (BaseDivTabbedCardUi.this.f136136o) {
                return;
            }
            BaseDivTabbedCardUi.this.f136124c.mo123994d(i3, f3);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        /* JADX INFO: renamed from: d */
        public void mo41266d(int i3) {
            this.f136148a = i3;
            if (i3 == 0) {
                int currentItem = BaseDivTabbedCardUi.this.f136126e.getCurrentItem();
                m124001a(currentItem);
                if (!BaseDivTabbedCardUi.this.f136136o) {
                    BaseDivTabbedCardUi.this.f136124c.mo123992b(currentItem);
                }
                BaseDivTabbedCardUi.this.f136136o = false;
            }
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static class TabbedCardConfig {

        /* JADX INFO: renamed from: a */
        private final int f136150a;

        /* JADX INFO: renamed from: b */
        private final int f136151b;

        /* JADX INFO: renamed from: c */
        private final int f136152c;

        /* JADX INFO: renamed from: d */
        private final boolean f136153d;

        /* JADX INFO: renamed from: e */
        private final boolean f136154e;

        /* JADX INFO: renamed from: f */
        private final String f136155f;

        /* JADX INFO: renamed from: g */
        private final String f136156g;

        public TabbedCardConfig(int i3, int i4, int i5, boolean z2, boolean z3, String str, String str2) {
            this.f136150a = i3;
            this.f136151b = i4;
            this.f136152c = i5;
            this.f136153d = z2;
            this.f136154e = z3;
            this.f136155f = str;
            this.f136156g = str2;
        }

        /* JADX INFO: renamed from: a */
        int m124003a() {
            return this.f136152c;
        }

        /* JADX INFO: renamed from: b */
        int m124004b() {
            return this.f136151b;
        }

        /* JADX INFO: renamed from: c */
        int m124005c() {
            return this.f136150a;
        }

        /* JADX INFO: renamed from: d */
        String m124006d() {
            return this.f136155f;
        }

        /* JADX INFO: renamed from: e */
        String m124007e() {
            return this.f136156g;
        }

        /* JADX INFO: renamed from: f */
        boolean m124008f() {
            return this.f136154e;
        }

        /* JADX INFO: renamed from: g */
        boolean m124009g() {
            return this.f136153d;
        }
    }

    public BaseDivTabbedCardUi(ViewPool viewPool, View view, TabbedCardConfig tabbedCardConfig, HeightCalculatorFactory heightCalculatorFactory, TabTextStyleProvider tabTextStyleProvider, ViewPager.OnPageChangeListener onPageChangeListener, ActiveTabClickListener activeTabClickListener) {
        this.f136122a = viewPool;
        this.f136123b = view;
        this.f136127f = heightCalculatorFactory;
        this.f136134m = activeTabClickListener;
        BaseTabTitleBarHost baseTabTitleBarHost = new BaseTabTitleBarHost();
        this.f136125d = baseTabTitleBarHost;
        String strM124006d = tabbedCardConfig.m124006d();
        this.f136132k = strM124006d;
        this.f136133l = tabbedCardConfig.m124007e();
        AbstractTabBar abstractTabBar = (AbstractTabBar) Views.m123568a(view, tabbedCardConfig.m124005c());
        this.f136124c = abstractTabBar;
        abstractTabBar.setHost(baseTabTitleBarHost);
        abstractTabBar.setTypefaceProvider(tabTextStyleProvider.getTypefaceProvider());
        abstractTabBar.mo123995e(viewPool, strM124006d);
        ScrollableViewPager scrollableViewPager = (ScrollableViewPager) Views.m123568a(view, tabbedCardConfig.m124004b());
        this.f136126e = scrollableViewPager;
        ViewCompat.m27883L0(scrollableViewPager, scrollableViewPager.getResources().getConfiguration().getLayoutDirection());
        scrollableViewPager.setAdapter(null);
        scrollableViewPager.mo41306g();
        scrollableViewPager.mo41303c(new PagerChangeListener());
        ViewPager.OnPageChangeListener customPageChangeListener = abstractTabBar.getCustomPageChangeListener();
        if (customPageChangeListener != null) {
            scrollableViewPager.mo41303c(customPageChangeListener);
        }
        if (onPageChangeListener != null) {
            scrollableViewPager.mo41303c(onPageChangeListener);
        }
        scrollableViewPager.setScrollEnabled(tabbedCardConfig.m124009g());
        scrollableViewPager.setEdgeScrollEnabled(tabbedCardConfig.m124008f());
        scrollableViewPager.m41298S(false, new DataBindingTransformer());
        this.f136128g = (ViewPagerFixedSizeLayout) Views.m123568a(view, tabbedCardConfig.m124003a());
        m123985r();
    }

    /* JADX INFO: renamed from: p */
    private int m123983p(int i3, Input input) {
        if (input == null) {
            return -1;
        }
        return Math.min(i3, input.mo122247a().size() - 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public int m123984q() {
        Input input = this.f136137p;
        if (input == null) {
            return 0;
        }
        return input.mo122247a().size();
    }

    /* JADX INFO: renamed from: r */
    private void m123985r() {
        if (this.f136128g == null) {
            return;
        }
        ViewPagerFixedSizeLayout.HeightCalculator heightCalculatorMo122249a = this.f136127f.mo122249a((ViewGroup) this.f136122a.mo123570b(this.f136133l), new HeightCalculatorFactory.MeasureTabHeightFn() { // from class: com.yandex.div.internal.widget.tabs.b
            @Override // com.yandex.div.internal.widget.tabs.HeightCalculatorFactory.MeasureTabHeightFn
            /* JADX INFO: renamed from: a */
            public final int mo124100a(ViewGroup viewGroup, int i3, int i4, int i5) {
                return this.f136290a.m123986s(viewGroup, i3, i4, i5);
            }
        }, new HeightCalculatorFactory.GetTabCountFn() { // from class: com.yandex.div.internal.widget.tabs.c
            @Override // com.yandex.div.internal.widget.tabs.HeightCalculatorFactory.GetTabCountFn
            public final int apply() {
                return this.f136291a.m123984q();
            }
        });
        this.f136129h = heightCalculatorMo122249a;
        this.f136128g.setHeightCalculator(heightCalculatorMo122249a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public int m123986s(ViewGroup viewGroup, int i3, int i4, int i5) {
        ViewGroup viewGroup2;
        int measuredHeight;
        if (this.f136137p == null) {
            return -1;
        }
        ViewPagerFixedSizeLayout viewPagerFixedSizeLayout = this.f136128g;
        boolean z2 = false;
        int i6 = viewPagerFixedSizeLayout != null ? viewPagerFixedSizeLayout.get_collapsiblePaddingBottom() : 0;
        List listMo122247a = this.f136137p.mo122247a();
        if (i5 >= 0 && i5 < listMo122247a.size()) {
            z2 = true;
        }
        Assert.m123220i("Tab index is out ouf bounds!", z2);
        Input.TabBase tabBase = (Input.TabBase) listMo122247a.get(i5);
        Integer numMo122167a = tabBase.mo122167a();
        if (numMo122167a != null) {
            measuredHeight = numMo122167a.intValue();
        } else {
            Binding binding = (Binding) this.f136131j.get(Integer.valueOf(i5));
            if (binding == null) {
                viewGroup2 = (ViewGroup) this.f136122a.mo123570b(this.f136133l);
                Binding binding2 = new Binding(viewGroup2, tabBase, i5);
                this.f136131j.put(Integer.valueOf(i5), binding2);
                binding = binding2;
            } else {
                viewGroup2 = binding.f136142a;
            }
            binding.m123999b();
            viewGroup2.forceLayout();
            viewGroup2.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), m123987u(i4, tabBase));
            measuredHeight = viewGroup2.getMeasuredHeight();
        }
        return measuredHeight + i6;
    }

    /* JADX INFO: renamed from: u */
    private int m123987u(int i3, Input.TabBase tabBase) {
        return tabBase.mo122169c().intValue() == -1 ? i3 : View.MeasureSpec.makeMeasureSpec(0, 0);
    }

    /* JADX INFO: renamed from: o */
    protected abstract Object mo122183o(ViewGroup viewGroup, Input.TabBase tabBase, int i3);

    /* JADX INFO: renamed from: t */
    public void m123988t() {
        Log.m123252a("BaseDivTabbedCardUi", "requestViewPagerLayout");
        ViewPagerFixedSizeLayout.HeightCalculator heightCalculator = this.f136129h;
        if (heightCalculator != null) {
            heightCalculator.mo123965b();
        }
        ViewPagerFixedSizeLayout viewPagerFixedSizeLayout = this.f136128g;
        if (viewPagerFixedSizeLayout != null) {
            viewPagerFixedSizeLayout.requestLayout();
        }
    }

    /* JADX INFO: renamed from: v */
    public void m123989v(Input input, ExpressionResolver expressionResolver, ExpressionSubscriber expressionSubscriber) {
        int iM123983p = m123983p(this.f136126e.getCurrentItem(), input);
        this.f136131j.clear();
        this.f136137p = input;
        if (this.f136126e.getAdapter() != null) {
            this.f136138q = true;
            try {
                this.f136135n.notifyDataSetChanged();
                this.f136138q = false;
            } catch (Throwable th) {
                this.f136138q = false;
                throw th;
            }
        }
        List listEmptyList = input == null ? Collections.emptyList() : input.mo122247a();
        this.f136124c.mo123993c(listEmptyList, iM123983p, expressionResolver, expressionSubscriber);
        if (this.f136126e.getAdapter() == null) {
            this.f136126e.setAdapter(this.f136135n);
        } else if (!listEmptyList.isEmpty() && iM123983p != -1) {
            this.f136126e.setCurrentItem(iM123983p);
            this.f136124c.mo123991a(iM123983p);
        }
        m123988t();
    }

    /* JADX INFO: renamed from: w */
    public void m123990w(Set set) {
        this.f136126e.setDisabledScrollPages(set);
    }

    /* JADX INFO: renamed from: x */
    protected abstract void mo122184x(Object obj);
}
