package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.menu.ActionMenuItem;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;

/* JADX INFO: loaded from: classes10.dex */
@RestrictTo
public class ToolbarWidgetWrapper implements DecorToolbar {

    /* JADX INFO: renamed from: a */
    Toolbar f3557a;

    /* JADX INFO: renamed from: b */
    private int f3558b;

    /* JADX INFO: renamed from: c */
    private View f3559c;

    /* JADX INFO: renamed from: d */
    private View f3560d;

    /* JADX INFO: renamed from: e */
    private Drawable f3561e;

    /* JADX INFO: renamed from: f */
    private Drawable f3562f;

    /* JADX INFO: renamed from: g */
    private Drawable f3563g;

    /* JADX INFO: renamed from: h */
    private boolean f3564h;

    /* JADX INFO: renamed from: i */
    CharSequence f3565i;

    /* JADX INFO: renamed from: j */
    private CharSequence f3566j;

    /* JADX INFO: renamed from: k */
    private CharSequence f3567k;

    /* JADX INFO: renamed from: l */
    Window.Callback f3568l;

    /* JADX INFO: renamed from: m */
    boolean f3569m;

    /* JADX INFO: renamed from: n */
    private ActionMenuPresenter f3570n;

    /* JADX INFO: renamed from: o */
    private int f3571o;

    /* JADX INFO: renamed from: p */
    private int f3572p;

    /* JADX INFO: renamed from: q */
    private Drawable f3573q;

    public ToolbarWidgetWrapper(Toolbar toolbar, boolean z2) {
        this(toolbar, z2, R.string.f1839a, R.drawable.f1756n);
    }

    public ToolbarWidgetWrapper(Toolbar toolbar, boolean z2, int i3, int i4) {
        Drawable drawable;
        this.f3571o = 0;
        this.f3572p = 0;
        this.f3557a = toolbar;
        this.f3565i = toolbar.getTitle();
        this.f3566j = toolbar.getSubtitle();
        this.f3564h = this.f3565i != null;
        this.f3563g = toolbar.getNavigationIcon();
        TintTypedArray tintTypedArrayM1830v = TintTypedArray.m1830v(toolbar.getContext(), null, R.styleable.f1992a, R.attr.f1676c, 0);
        this.f3573q = tintTypedArrayM1830v.m1837g(R.styleable.f2051l);
        if (z2) {
            CharSequence charSequenceM1846p = tintTypedArrayM1830v.m1846p(R.styleable.f2081r);
            if (!TextUtils.isEmpty(charSequenceM1846p)) {
                setTitle(charSequenceM1846p);
            }
            CharSequence charSequenceM1846p2 = tintTypedArrayM1830v.m1846p(R.styleable.f2071p);
            if (!TextUtils.isEmpty(charSequenceM1846p2)) {
                m1914E(charSequenceM1846p2);
            }
            Drawable drawableM1837g = tintTypedArrayM1830v.m1837g(R.styleable.f2061n);
            if (drawableM1837g != null) {
                m1912C(drawableM1837g);
            }
            Drawable drawableM1837g2 = tintTypedArrayM1830v.m1837g(R.styleable.f2056m);
            if (drawableM1837g2 != null) {
                setIcon(drawableM1837g2);
            }
            if (this.f3563g == null && (drawable = this.f3573q) != null) {
                mo1574q(drawable);
            }
            mo1566i(tintTypedArrayM1830v.m1841k(R.styleable.f2031h, 0));
            int iM1844n = tintTypedArrayM1830v.m1844n(R.styleable.f2026g, 0);
            if (iM1844n != 0) {
                m1910A(LayoutInflater.from(this.f3557a.getContext()).inflate(iM1844n, (ViewGroup) this.f3557a, false));
                mo1566i(this.f3558b | 16);
            }
            int iM1843m = tintTypedArrayM1830v.m1843m(R.styleable.f2041j, 0);
            if (iM1843m > 0) {
                ViewGroup.LayoutParams layoutParams = this.f3557a.getLayoutParams();
                layoutParams.height = iM1843m;
                this.f3557a.setLayoutParams(layoutParams);
            }
            int iM1835e = tintTypedArrayM1830v.m1835e(R.styleable.f2021f, -1);
            int iM1835e2 = tintTypedArrayM1830v.m1835e(R.styleable.f2016e, -1);
            if (iM1835e >= 0 || iM1835e2 >= 0) {
                this.f3557a.m1878J(Math.max(iM1835e, 0), Math.max(iM1835e2, 0));
            }
            int iM1844n2 = tintTypedArrayM1830v.m1844n(R.styleable.f2086s, 0);
            if (iM1844n2 != 0) {
                Toolbar toolbar2 = this.f3557a;
                toolbar2.m1882N(toolbar2.getContext(), iM1844n2);
            }
            int iM1844n3 = tintTypedArrayM1830v.m1844n(R.styleable.f2076q, 0);
            if (iM1844n3 != 0) {
                Toolbar toolbar3 = this.f3557a;
                toolbar3.m1881M(toolbar3.getContext(), iM1844n3);
            }
            int iM1844n4 = tintTypedArrayM1830v.m1844n(R.styleable.f2066o, 0);
            if (iM1844n4 != 0) {
                this.f3557a.setPopupTheme(iM1844n4);
            }
        } else {
            this.f3558b = m1909z();
        }
        tintTypedArrayM1830v.m1850w();
        m1911B(i3);
        this.f3567k = this.f3557a.getNavigationContentDescription();
        this.f3557a.setNavigationOnClickListener(new View.OnClickListener() { // from class: androidx.appcompat.widget.ToolbarWidgetWrapper.1

            /* JADX INFO: renamed from: b */
            final ActionMenuItem f3574b;

            {
                this.f3574b = new ActionMenuItem(ToolbarWidgetWrapper.this.f3557a.getContext(), 0, android.R.id.home, 0, 0, ToolbarWidgetWrapper.this.f3565i);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ToolbarWidgetWrapper toolbarWidgetWrapper = ToolbarWidgetWrapper.this;
                Window.Callback callback = toolbarWidgetWrapper.f3568l;
                if (callback == null || !toolbarWidgetWrapper.f3569m) {
                    return;
                }
                callback.onMenuItemSelected(0, this.f3574b);
            }
        });
    }

    /* JADX INFO: renamed from: F */
    private void m1905F(CharSequence charSequence) {
        this.f3565i = charSequence;
        if ((this.f3558b & 8) != 0) {
            this.f3557a.setTitle(charSequence);
            if (this.f3564h) {
                ViewCompat.m27964z0(this.f3557a.getRootView(), charSequence);
            }
        }
    }

    /* JADX INFO: renamed from: G */
    private void m1906G() {
        if ((this.f3558b & 4) != 0) {
            if (TextUtils.isEmpty(this.f3567k)) {
                this.f3557a.setNavigationContentDescription(this.f3572p);
            } else {
                this.f3557a.setNavigationContentDescription(this.f3567k);
            }
        }
    }

    /* JADX INFO: renamed from: H */
    private void m1907H() {
        if ((this.f3558b & 4) == 0) {
            this.f3557a.setNavigationIcon((Drawable) null);
            return;
        }
        Toolbar toolbar = this.f3557a;
        Drawable drawable = this.f3563g;
        if (drawable == null) {
            drawable = this.f3573q;
        }
        toolbar.setNavigationIcon(drawable);
    }

    /* JADX INFO: renamed from: I */
    private void m1908I() {
        Drawable drawable;
        int i3 = this.f3558b;
        if ((i3 & 2) == 0) {
            drawable = null;
        } else if ((i3 & 1) == 0 || (drawable = this.f3562f) == null) {
            drawable = this.f3561e;
        }
        this.f3557a.setLogo(drawable);
    }

    /* JADX INFO: renamed from: z */
    private int m1909z() {
        if (this.f3557a.getNavigationIcon() == null) {
            return 11;
        }
        this.f3573q = this.f3557a.getNavigationIcon();
        return 15;
    }

    /* JADX INFO: renamed from: A */
    public void m1910A(View view) {
        View view2 = this.f3560d;
        if (view2 != null && (this.f3558b & 16) != 0) {
            this.f3557a.removeView(view2);
        }
        this.f3560d = view;
        if (view == null || (this.f3558b & 16) == 0) {
            return;
        }
        this.f3557a.addView(view);
    }

    /* JADX INFO: renamed from: B */
    public void m1911B(int i3) {
        if (i3 == this.f3572p) {
            return;
        }
        this.f3572p = i3;
        if (TextUtils.isEmpty(this.f3557a.getNavigationContentDescription())) {
            mo1568k(this.f3572p);
        }
    }

    /* JADX INFO: renamed from: C */
    public void m1912C(Drawable drawable) {
        this.f3562f = drawable;
        m1908I();
    }

    /* JADX INFO: renamed from: D */
    public void m1913D(CharSequence charSequence) {
        this.f3567k = charSequence;
        m1906G();
    }

    /* JADX INFO: renamed from: E */
    public void m1914E(CharSequence charSequence) {
        this.f3566j = charSequence;
        if ((this.f3558b & 8) != 0) {
            this.f3557a.setSubtitle(charSequence);
        }
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: a */
    public boolean mo1558a() {
        return this.f3557a.m1886d();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: b */
    public boolean mo1559b() {
        return this.f3557a.m1883Q();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: c */
    public boolean mo1560c() {
        return this.f3557a.m1876B();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public void collapseActionView() {
        this.f3557a.m1887e();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: d */
    public boolean mo1561d() {
        return this.f3557a.m1894w();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: e */
    public void mo1562e(Menu menu, MenuPresenter.Callback callback) {
        if (this.f3570n == null) {
            ActionMenuPresenter actionMenuPresenter = new ActionMenuPresenter(this.f3557a.getContext());
            this.f3570n = actionMenuPresenter;
            actionMenuPresenter.m1036s(R.id.f1797g);
        }
        this.f3570n.mo1027i(callback);
        this.f3557a.m1879K((MenuBuilder) menu, this.f3570n);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: f */
    public void mo1563f() {
        this.f3569m = true;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: g */
    public boolean mo1564g() {
        return this.f3557a.m1875A();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public Context getContext() {
        return this.f3557a.getContext();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public CharSequence getTitle() {
        return this.f3557a.getTitle();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: h */
    public boolean mo1565h() {
        return this.f3557a.m1893v();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: i */
    public void mo1566i(int i3) {
        View view;
        int i4 = this.f3558b ^ i3;
        this.f3558b = i3;
        if (i4 != 0) {
            if ((i4 & 4) != 0) {
                if ((i3 & 4) != 0) {
                    m1906G();
                }
                m1907H();
            }
            if ((i4 & 3) != 0) {
                m1908I();
            }
            if ((i4 & 8) != 0) {
                if ((i3 & 8) != 0) {
                    this.f3557a.setTitle(this.f3565i);
                    this.f3557a.setSubtitle(this.f3566j);
                } else {
                    this.f3557a.setTitle((CharSequence) null);
                    this.f3557a.setSubtitle((CharSequence) null);
                }
            }
            if ((i4 & 16) == 0 || (view = this.f3560d) == null) {
                return;
            }
            if ((i3 & 16) != 0) {
                this.f3557a.addView(view);
            } else {
                this.f3557a.removeView(view);
            }
        }
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: j */
    public int mo1567j() {
        return this.f3571o;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: k */
    public void mo1568k(int i3) {
        m1913D(i3 == 0 ? null : getContext().getString(i3));
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: l */
    public void mo1569l() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: m */
    public void mo1570m(boolean z2) {
        this.f3557a.setCollapsible(z2);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: n */
    public void mo1571n() {
        this.f3557a.m1888f();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: o */
    public int mo1572o() {
        return this.f3558b;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: p */
    public void mo1573p() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: q */
    public void mo1574q(Drawable drawable) {
        this.f3563g = drawable;
        m1907H();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: r */
    public Menu mo1575r() {
        return this.f3557a.getMenu();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: s */
    public ViewPropertyAnimatorCompat mo1576s(final int i3, long j3) {
        return ViewCompat.m27921e(this.f3557a).m28124b(i3 == 0 ? 1.0f : 0.0f).m28127f(j3).m28129h(new ViewPropertyAnimatorListenerAdapter() { // from class: androidx.appcompat.widget.ToolbarWidgetWrapper.2

            /* JADX INFO: renamed from: a */
            private boolean f3576a = false;

            @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
            /* JADX INFO: renamed from: a */
            public void mo1211a(View view) {
                this.f3576a = true;
            }

            @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
            /* JADX INFO: renamed from: b */
            public void mo724b(View view) {
                if (this.f3576a) {
                    return;
                }
                ToolbarWidgetWrapper.this.f3557a.setVisibility(i3);
            }

            @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
            /* JADX INFO: renamed from: c */
            public void mo725c(View view) {
                ToolbarWidgetWrapper.this.f3557a.setVisibility(0);
            }
        });
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public void setIcon(int i3) {
        setIcon(i3 != 0 ? AppCompatResources.m875b(getContext(), i3) : null);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public void setIcon(Drawable drawable) {
        this.f3561e = drawable;
        m1908I();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public void setTitle(CharSequence charSequence) {
        this.f3564h = true;
        m1905F(charSequence);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public void setVisibility(int i3) {
        this.f3557a.setVisibility(i3);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public void setWindowCallback(Window.Callback callback) {
        this.f3568l = callback;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public void setWindowTitle(CharSequence charSequence) {
        if (this.f3564h) {
            return;
        }
        m1905F(charSequence);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: t */
    public ViewGroup mo1577t() {
        return this.f3557a;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: u */
    public void mo1578u(boolean z2) {
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: v */
    public void mo1579v(ScrollingTabContainerView scrollingTabContainerView) {
        View view = this.f3559c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f3557a;
            if (parent == toolbar) {
                toolbar.removeView(this.f3559c);
            }
        }
        this.f3559c = scrollingTabContainerView;
        if (scrollingTabContainerView == null || this.f3571o != 2) {
            return;
        }
        this.f3557a.addView(scrollingTabContainerView, 0);
        Toolbar.LayoutParams layoutParams = (Toolbar.LayoutParams) this.f3559c.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).width = -2;
        ((ViewGroup.MarginLayoutParams) layoutParams).height = -2;
        layoutParams.f2126a = 8388691;
        scrollingTabContainerView.setAllowCollapse(true);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: w */
    public void mo1580w(int i3) {
        m1912C(i3 != 0 ? AppCompatResources.m875b(getContext(), i3) : null);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: x */
    public void mo1581x(int i3) {
        mo1574q(i3 != 0 ? AppCompatResources.m875b(getContext(), i3) : null);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: y */
    public void mo1582y(MenuPresenter.Callback callback, MenuBuilder.Callback callback2) {
        this.f3557a.m1880L(callback, callback2);
    }
}
