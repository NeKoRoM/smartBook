package com.yandex.div.internal.widget.tabs;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.ViewPager;
import com.yandex.div.core.font.DivTypefaceProvider;
import com.yandex.div.core.view2.divs.tabs.DivTabsBinderKt;
import com.yandex.div.internal.core.ExpressionSubscriber;
import com.yandex.div.internal.viewpool.PseudoViewPool;
import com.yandex.div.internal.viewpool.ViewFactory;
import com.yandex.div.internal.viewpool.ViewPool;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivTabs;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class TabTitlesLayoutView<ACTION> extends BaseIndicatorTabLayout implements BaseDivTabbedCardUi.AbstractTabBar<ACTION> {

    /* JADX INFO: renamed from: K */
    private BaseDivTabbedCardUi.AbstractTabBar.Host f136256K;

    /* JADX INFO: renamed from: L */
    private List f136257L;

    /* JADX INFO: renamed from: M */
    private final PseudoViewPool f136258M;

    /* JADX INFO: renamed from: N */
    private ViewPool f136259N;

    /* JADX INFO: renamed from: O */
    private String f136260O;

    /* JADX INFO: renamed from: P */
    private DivTabs.TabTitleStyle f136261P;

    /* JADX INFO: renamed from: Q */
    private OnScrollChangedListener f136262Q;

    /* JADX INFO: renamed from: R */
    private boolean f136263R;

    /* JADX INFO: loaded from: classes.dex */
    public interface OnScrollChangedListener {
        /* JADX INFO: renamed from: a */
        void mo122248a();
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static class TabViewFactory implements ViewFactory<TabView> {

        /* JADX INFO: renamed from: a */
        private final Context f136265a;

        public TabViewFactory(Context context) {
            this.f136265a = context;
        }

        @Override // com.yandex.div.internal.viewpool.ViewFactory
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public TabView mo121310a() {
            return new TabView(this.f136265a);
        }
    }

    public TabTitlesLayoutView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f136263R = false;
        setTabMode(0);
        setTabIndicatorHeight(0);
        setOnTabSelectedListener(new BaseIndicatorTabLayout.OnTabSelectedListener() { // from class: com.yandex.div.internal.widget.tabs.TabTitlesLayoutView.1
            @Override // com.yandex.div.internal.widget.tabs.BaseIndicatorTabLayout.OnTabSelectedListener
            /* JADX INFO: renamed from: a */
            public void mo124050a(BaseIndicatorTabLayout.Tab tab) {
                if (TabTitlesLayoutView.this.f136256K == null) {
                    return;
                }
                int iM124092f = tab.m124092f();
                if (TabTitlesLayoutView.this.f136257L != null) {
                    BaseDivTabbedCardUi.Input.TabBase tabBase = (BaseDivTabbedCardUi.Input.TabBase) TabTitlesLayoutView.this.f136257L.get(iM124092f);
                    Object objMo122168b = tabBase == null ? null : tabBase.mo122168b();
                    if (objMo122168b != null) {
                        TabTitlesLayoutView.this.f136256K.mo123996a(objMo122168b, iM124092f);
                    }
                }
            }

            @Override // com.yandex.div.internal.widget.tabs.BaseIndicatorTabLayout.OnTabSelectedListener
            /* JADX INFO: renamed from: b */
            public void mo124051b(BaseIndicatorTabLayout.Tab tab) {
            }

            @Override // com.yandex.div.internal.widget.tabs.BaseIndicatorTabLayout.OnTabSelectedListener
            /* JADX INFO: renamed from: c */
            public void mo124052c(BaseIndicatorTabLayout.Tab tab) {
                if (TabTitlesLayoutView.this.f136256K == null) {
                    return;
                }
                TabTitlesLayoutView.this.f136256K.mo123997b(tab.m124092f(), false);
            }
        });
        PseudoViewPool pseudoViewPool = new PseudoViewPool();
        this.f136258M = pseudoViewPool;
        pseudoViewPool.mo123569a("TabTitlesLayoutView.TAB_HEADER", new TabViewFactory(getContext()), 0);
        this.f136259N = pseudoViewPool;
        this.f136260O = "TabTitlesLayoutView.TAB_HEADER";
    }

    /* JADX INFO: renamed from: U */
    private void m124121U(TabView tabView, ExpressionResolver expressionResolver, ExpressionSubscriber expressionSubscriber) {
        DivTabs.TabTitleStyle tabTitleStyle = this.f136261P;
        if (tabTitleStyle == null) {
            return;
        }
        DivTabsBinderKt.m122231g(tabView, tabTitleStyle, expressionResolver, expressionSubscriber);
    }

    /* JADX INFO: renamed from: V */
    public void m124122V(int i3, int i4, int i5, int i6) {
        m124043P(i5, i3);
        setSelectedTabIndicatorColor(i4);
        setTabBackgroundColor(i6);
    }

    @Override // com.yandex.div.internal.widget.tabs.BaseDivTabbedCardUi.AbstractTabBar
    /* JADX INFO: renamed from: a */
    public void mo123991a(int i3) {
        m124038H(i3);
    }

    @Override // com.yandex.div.internal.widget.tabs.BaseDivTabbedCardUi.AbstractTabBar
    /* JADX INFO: renamed from: b */
    public void mo123992b(int i3) {
        m124038H(i3);
    }

    @Override // com.yandex.div.internal.widget.tabs.BaseDivTabbedCardUi.AbstractTabBar
    /* JADX INFO: renamed from: c */
    public void mo123993c(List list, int i3, ExpressionResolver expressionResolver, ExpressionSubscriber expressionSubscriber) {
        this.f136257L = list;
        m124037F();
        int size = list.size();
        if (i3 < 0 || i3 >= size) {
            i3 = 0;
        }
        int i4 = 0;
        while (i4 < size) {
            BaseIndicatorTabLayout.Tab tabM124097l = m124034B().m124097l(((BaseDivTabbedCardUi.Input.TabBase) list.get(i4)).getTitle());
            m124121U(tabM124097l.m124093g(), expressionResolver, expressionSubscriber);
            m124045l(tabM124097l, i4 == i3);
            i4++;
        }
    }

    @Override // com.yandex.div.internal.widget.tabs.BaseDivTabbedCardUi.AbstractTabBar
    /* JADX INFO: renamed from: d */
    public void mo123994d(int i3, float f3) {
    }

    @Override // com.yandex.div.internal.widget.tabs.BaseIndicatorTabLayout, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (motionEvent.getAction() == 0) {
            this.f136263R = true;
        }
        return zDispatchTouchEvent;
    }

    @Override // com.yandex.div.internal.widget.tabs.BaseDivTabbedCardUi.AbstractTabBar
    /* JADX INFO: renamed from: e */
    public void mo123995e(ViewPool viewPool, String str) {
        this.f136259N = viewPool;
        this.f136260O = str;
    }

    @Override // com.yandex.div.internal.widget.tabs.BaseDivTabbedCardUi.AbstractTabBar
    @Nullable
    public ViewPager.OnPageChangeListener getCustomPageChangeListener() {
        BaseIndicatorTabLayout.TabLayoutOnPageChangeListener pageChangeListener = getPageChangeListener();
        pageChangeListener.m124098a();
        return pageChangeListener;
    }

    @Override // com.yandex.div.internal.widget.tabs.BaseIndicatorTabLayout, android.view.View
    protected void onScrollChanged(int i3, int i4, int i5, int i6) {
        super.onScrollChanged(i3, i4, i5, i6);
        OnScrollChangedListener onScrollChangedListener = this.f136262Q;
        if (onScrollChangedListener == null || !this.f136263R) {
            return;
        }
        onScrollChangedListener.mo122248a();
        this.f136263R = false;
    }

    @Override // com.yandex.div.internal.widget.tabs.BaseDivTabbedCardUi.AbstractTabBar
    public void setHost(@NonNull BaseDivTabbedCardUi.AbstractTabBar.Host<ACTION> host) {
        this.f136256K = host;
    }

    public void setOnScrollChangedListener(@Nullable OnScrollChangedListener onScrollChangedListener) {
        this.f136262Q = onScrollChangedListener;
    }

    public void setTabTitleStyle(@Nullable DivTabs.TabTitleStyle tabTitleStyle) {
        this.f136261P = tabTitleStyle;
    }

    @Override // com.yandex.div.internal.widget.tabs.BaseDivTabbedCardUi.AbstractTabBar
    public void setTypefaceProvider(@NonNull DivTypefaceProvider divTypefaceProvider) {
        m124046r(divTypefaceProvider);
    }

    @Override // com.yandex.div.internal.widget.tabs.BaseIndicatorTabLayout
    /* JADX INFO: renamed from: x */
    protected TabView mo124047x(Context context) {
        return (TabView) this.f136259N.mo123570b(this.f136260O);
    }
}
