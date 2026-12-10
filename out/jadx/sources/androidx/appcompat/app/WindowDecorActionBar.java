package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.ActionBarPolicy;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.appcompat.view.ViewPropertyAnimatorCompatSet;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.DecorToolbar;
import androidx.appcompat.widget.ScrollingTabContainerView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.ViewPropertyAnimatorListener;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;
import androidx.core.view.ViewPropertyAnimatorUpdateListener;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo
public class WindowDecorActionBar extends ActionBar implements ActionBarOverlayLayout.ActionBarVisibilityCallback {

    /* JADX INFO: renamed from: F */
    private static final Interpolator f2426F = new AccelerateInterpolator();

    /* JADX INFO: renamed from: G */
    private static final Interpolator f2427G = new DecelerateInterpolator();

    /* JADX INFO: renamed from: A */
    private boolean f2428A;

    /* JADX INFO: renamed from: B */
    boolean f2429B;

    /* JADX INFO: renamed from: a */
    Context f2433a;

    /* JADX INFO: renamed from: b */
    private Context f2434b;

    /* JADX INFO: renamed from: c */
    private Activity f2435c;

    /* JADX INFO: renamed from: d */
    ActionBarOverlayLayout f2436d;

    /* JADX INFO: renamed from: e */
    ActionBarContainer f2437e;

    /* JADX INFO: renamed from: f */
    DecorToolbar f2438f;

    /* JADX INFO: renamed from: g */
    ActionBarContextView f2439g;

    /* JADX INFO: renamed from: h */
    View f2440h;

    /* JADX INFO: renamed from: i */
    ScrollingTabContainerView f2441i;

    /* JADX INFO: renamed from: k */
    private TabImpl f2443k;

    /* JADX INFO: renamed from: m */
    private boolean f2445m;

    /* JADX INFO: renamed from: n */
    ActionModeImpl f2446n;

    /* JADX INFO: renamed from: o */
    ActionMode f2447o;

    /* JADX INFO: renamed from: p */
    ActionMode.Callback f2448p;

    /* JADX INFO: renamed from: q */
    private boolean f2449q;

    /* JADX INFO: renamed from: s */
    private boolean f2451s;

    /* JADX INFO: renamed from: v */
    boolean f2454v;

    /* JADX INFO: renamed from: w */
    boolean f2455w;

    /* JADX INFO: renamed from: x */
    private boolean f2456x;

    /* JADX INFO: renamed from: z */
    ViewPropertyAnimatorCompatSet f2458z;

    /* JADX INFO: renamed from: j */
    private ArrayList f2442j = new ArrayList();

    /* JADX INFO: renamed from: l */
    private int f2444l = -1;

    /* JADX INFO: renamed from: r */
    private ArrayList f2450r = new ArrayList();

    /* JADX INFO: renamed from: t */
    private int f2452t = 0;

    /* JADX INFO: renamed from: u */
    boolean f2453u = true;

    /* JADX INFO: renamed from: y */
    private boolean f2457y = true;

    /* JADX INFO: renamed from: C */
    final ViewPropertyAnimatorListener f2430C = new ViewPropertyAnimatorListenerAdapter() { // from class: androidx.appcompat.app.WindowDecorActionBar.1
        @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        /* JADX INFO: renamed from: b */
        public void mo724b(View view) {
            View view2;
            WindowDecorActionBar windowDecorActionBar = WindowDecorActionBar.this;
            if (windowDecorActionBar.f2453u && (view2 = windowDecorActionBar.f2440h) != null) {
                view2.setTranslationY(0.0f);
                WindowDecorActionBar.this.f2437e.setTranslationY(0.0f);
            }
            WindowDecorActionBar.this.f2437e.setVisibility(8);
            WindowDecorActionBar.this.f2437e.setTransitioning(false);
            WindowDecorActionBar windowDecorActionBar2 = WindowDecorActionBar.this;
            windowDecorActionBar2.f2458z = null;
            windowDecorActionBar2.m831C();
            ActionBarOverlayLayout actionBarOverlayLayout = WindowDecorActionBar.this.f2436d;
            if (actionBarOverlayLayout != null) {
                ViewCompat.m27950s0(actionBarOverlayLayout);
            }
        }
    };

    /* JADX INFO: renamed from: D */
    final ViewPropertyAnimatorListener f2431D = new ViewPropertyAnimatorListenerAdapter() { // from class: androidx.appcompat.app.WindowDecorActionBar.2
        @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        /* JADX INFO: renamed from: b */
        public void mo724b(View view) {
            WindowDecorActionBar windowDecorActionBar = WindowDecorActionBar.this;
            windowDecorActionBar.f2458z = null;
            windowDecorActionBar.f2437e.requestLayout();
        }
    };

    /* JADX INFO: renamed from: E */
    final ViewPropertyAnimatorUpdateListener f2432E = new ViewPropertyAnimatorUpdateListener() { // from class: androidx.appcompat.app.WindowDecorActionBar.3
        @Override // androidx.core.view.ViewPropertyAnimatorUpdateListener
        /* JADX INFO: renamed from: a */
        public void mo844a(View view) {
            ((View) WindowDecorActionBar.this.f2437e.getParent()).invalidate();
        }
    };

    /* JADX INFO: loaded from: classes10.dex */
    @RestrictTo
    public class ActionModeImpl extends ActionMode implements MenuBuilder.Callback {

        /* JADX INFO: renamed from: d */
        private final Context f2462d;

        /* JADX INFO: renamed from: f */
        private final MenuBuilder f2463f;

        /* JADX INFO: renamed from: g */
        private ActionMode.Callback f2464g;

        /* JADX INFO: renamed from: h */
        private WeakReference f2465h;

        public ActionModeImpl(Context context, ActionMode.Callback callback) {
            this.f2462d = context;
            this.f2464g = callback;
            MenuBuilder menuBuilderM1114W = new MenuBuilder(context).m1114W(1);
            this.f2463f = menuBuilderM1114W;
            menuBuilderM1114W.mo1113V(this);
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        /* JADX INFO: renamed from: a */
        public boolean mo699a(MenuBuilder menuBuilder, MenuItem menuItem) {
            ActionMode.Callback callback = this.f2464g;
            if (callback != null) {
                return callback.mo730b(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        /* JADX INFO: renamed from: b */
        public void mo700b(MenuBuilder menuBuilder) {
            if (this.f2464g == null) {
                return;
            }
            mo851k();
            WindowDecorActionBar.this.f2439g.mo1210g();
        }

        @Override // androidx.appcompat.view.ActionMode
        /* JADX INFO: renamed from: c */
        public void mo845c() {
            WindowDecorActionBar windowDecorActionBar = WindowDecorActionBar.this;
            if (windowDecorActionBar.f2446n != this) {
                return;
            }
            if (WindowDecorActionBar.m822B(windowDecorActionBar.f2454v, windowDecorActionBar.f2455w, false)) {
                this.f2464g.mo732d(this);
            } else {
                WindowDecorActionBar windowDecorActionBar2 = WindowDecorActionBar.this;
                windowDecorActionBar2.f2447o = this;
                windowDecorActionBar2.f2448p = this.f2464g;
            }
            this.f2464g = null;
            WindowDecorActionBar.this.m830A(false);
            WindowDecorActionBar.this.f2439g.m1218h();
            WindowDecorActionBar windowDecorActionBar3 = WindowDecorActionBar.this;
            windowDecorActionBar3.f2436d.setHideOnContentScrollEnabled(windowDecorActionBar3.f2429B);
            WindowDecorActionBar.this.f2446n = null;
        }

        @Override // androidx.appcompat.view.ActionMode
        /* JADX INFO: renamed from: d */
        public View mo846d() {
            WeakReference weakReference = this.f2465h;
            if (weakReference != null) {
                return (View) weakReference.get();
            }
            return null;
        }

        @Override // androidx.appcompat.view.ActionMode
        /* JADX INFO: renamed from: e */
        public Menu mo847e() {
            return this.f2463f;
        }

        @Override // androidx.appcompat.view.ActionMode
        /* JADX INFO: renamed from: f */
        public MenuInflater mo848f() {
            return new SupportMenuInflater(this.f2462d);
        }

        @Override // androidx.appcompat.view.ActionMode
        /* JADX INFO: renamed from: g */
        public CharSequence mo849g() {
            return WindowDecorActionBar.this.f2439g.getSubtitle();
        }

        @Override // androidx.appcompat.view.ActionMode
        /* JADX INFO: renamed from: i */
        public CharSequence mo850i() {
            return WindowDecorActionBar.this.f2439g.getTitle();
        }

        @Override // androidx.appcompat.view.ActionMode
        /* JADX INFO: renamed from: k */
        public void mo851k() {
            if (WindowDecorActionBar.this.f2446n != this) {
                return;
            }
            this.f2463f.m1130h0();
            try {
                this.f2464g.mo731c(this, this.f2463f);
            } finally {
                this.f2463f.m1128g0();
            }
        }

        @Override // androidx.appcompat.view.ActionMode
        /* JADX INFO: renamed from: l */
        public boolean mo852l() {
            return WindowDecorActionBar.this.f2439g.m1220k();
        }

        @Override // androidx.appcompat.view.ActionMode
        /* JADX INFO: renamed from: m */
        public void mo853m(View view) {
            WindowDecorActionBar.this.f2439g.setCustomView(view);
            this.f2465h = new WeakReference(view);
        }

        @Override // androidx.appcompat.view.ActionMode
        /* JADX INFO: renamed from: n */
        public void mo854n(int i3) {
            mo855o(WindowDecorActionBar.this.f2433a.getResources().getString(i3));
        }

        @Override // androidx.appcompat.view.ActionMode
        /* JADX INFO: renamed from: o */
        public void mo855o(CharSequence charSequence) {
            WindowDecorActionBar.this.f2439g.setSubtitle(charSequence);
        }

        @Override // androidx.appcompat.view.ActionMode
        /* JADX INFO: renamed from: q */
        public void mo856q(int i3) {
            mo857r(WindowDecorActionBar.this.f2433a.getResources().getString(i3));
        }

        @Override // androidx.appcompat.view.ActionMode
        /* JADX INFO: renamed from: r */
        public void mo857r(CharSequence charSequence) {
            WindowDecorActionBar.this.f2439g.setTitle(charSequence);
        }

        @Override // androidx.appcompat.view.ActionMode
        /* JADX INFO: renamed from: s */
        public void mo858s(boolean z2) {
            super.mo858s(z2);
            WindowDecorActionBar.this.f2439g.setTitleOptional(z2);
        }

        /* JADX INFO: renamed from: t */
        public boolean m859t() {
            this.f2463f.m1130h0();
            try {
                return this.f2464g.mo729a(this, this.f2463f);
            } finally {
                this.f2463f.m1128g0();
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @RestrictTo
    public class TabImpl extends ActionBar.Tab {

        /* JADX INFO: renamed from: a */
        private ActionBar.TabListener f2467a;

        /* JADX INFO: renamed from: b */
        private Drawable f2468b;

        /* JADX INFO: renamed from: c */
        private CharSequence f2469c;

        /* JADX INFO: renamed from: d */
        private CharSequence f2470d;

        /* JADX INFO: renamed from: e */
        private int f2471e;

        /* JADX INFO: renamed from: f */
        private View f2472f;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ WindowDecorActionBar f2473g;

        @Override // androidx.appcompat.app.ActionBar.Tab
        /* JADX INFO: renamed from: a */
        public CharSequence mo530a() {
            return this.f2470d;
        }

        @Override // androidx.appcompat.app.ActionBar.Tab
        /* JADX INFO: renamed from: b */
        public View mo531b() {
            return this.f2472f;
        }

        @Override // androidx.appcompat.app.ActionBar.Tab
        /* JADX INFO: renamed from: c */
        public Drawable mo532c() {
            return this.f2468b;
        }

        @Override // androidx.appcompat.app.ActionBar.Tab
        /* JADX INFO: renamed from: d */
        public int mo533d() {
            return this.f2471e;
        }

        @Override // androidx.appcompat.app.ActionBar.Tab
        /* JADX INFO: renamed from: e */
        public CharSequence mo534e() {
            return this.f2469c;
        }

        @Override // androidx.appcompat.app.ActionBar.Tab
        /* JADX INFO: renamed from: f */
        public void mo535f() {
            this.f2473g.m835J(this);
        }

        /* JADX INFO: renamed from: g */
        public ActionBar.TabListener m860g() {
            return this.f2467a;
        }
    }

    public WindowDecorActionBar(Activity activity, boolean z2) {
        this.f2435c = activity;
        View decorView = activity.getWindow().getDecorView();
        m825I(decorView);
        if (z2) {
            return;
        }
        this.f2440h = decorView.findViewById(R.id.content);
    }

    public WindowDecorActionBar(Dialog dialog) {
        m825I(dialog.getWindow().getDecorView());
    }

    /* JADX INFO: renamed from: B */
    static boolean m822B(boolean z2, boolean z3, boolean z4) {
        if (z4) {
            return true;
        }
        return (z2 || z3) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: F */
    private DecorToolbar m823F(View view) {
        if (view instanceof DecorToolbar) {
            return (DecorToolbar) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Can't make a decor toolbar out of ");
        sb.append(view != 0 ? view.getClass().getSimpleName() : "null");
        throw new IllegalStateException(sb.toString());
    }

    /* JADX INFO: renamed from: H */
    private void m824H() {
        if (this.f2456x) {
            this.f2456x = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f2436d;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            m829Q(false);
        }
    }

    /* JADX INFO: renamed from: I */
    private void m825I(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(androidx.appcompat.R.id.f1807q);
        this.f2436d = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f2438f = m823F(view.findViewById(androidx.appcompat.R.id.f1791a));
        this.f2439g = (ActionBarContextView) view.findViewById(androidx.appcompat.R.id.f1796f);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(androidx.appcompat.R.id.f1793c);
        this.f2437e = actionBarContainer;
        DecorToolbar decorToolbar = this.f2438f;
        if (decorToolbar == null || this.f2439g == null || actionBarContainer == null) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f2433a = decorToolbar.getContext();
        boolean z2 = (this.f2438f.mo1572o() & 4) != 0;
        if (z2) {
            this.f2445m = true;
        }
        ActionBarPolicy actionBarPolicyM957b = ActionBarPolicy.m957b(this.f2433a);
        mo523v(actionBarPolicyM957b.m958a() || z2);
        m826M(actionBarPolicyM957b.m963g());
        TypedArray typedArrayObtainStyledAttributes = this.f2433a.obtainStyledAttributes(null, androidx.appcompat.R.styleable.f1992a, androidx.appcompat.R.attr.f1676c, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(androidx.appcompat.R.styleable.f2046k, false)) {
            m838N(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(androidx.appcompat.R.styleable.f2036i, 0);
        if (dimensionPixelSize != 0) {
            m837L(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: M */
    private void m826M(boolean z2) {
        this.f2451s = z2;
        if (z2) {
            this.f2437e.setTabContainer(null);
            this.f2438f.mo1579v(this.f2441i);
        } else {
            this.f2438f.mo1579v(null);
            this.f2437e.setTabContainer(this.f2441i);
        }
        boolean z3 = m834G() == 2;
        ScrollingTabContainerView scrollingTabContainerView = this.f2441i;
        if (scrollingTabContainerView != null) {
            if (z3) {
                scrollingTabContainerView.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.f2436d;
                if (actionBarOverlayLayout != null) {
                    ViewCompat.m27950s0(actionBarOverlayLayout);
                }
            } else {
                scrollingTabContainerView.setVisibility(8);
            }
        }
        this.f2438f.mo1570m(!this.f2451s && z3);
        this.f2436d.setHasNonEmbeddedTabs(!this.f2451s && z3);
    }

    /* JADX INFO: renamed from: O */
    private boolean m827O() {
        return ViewCompat.m27910Z(this.f2437e);
    }

    /* JADX INFO: renamed from: P */
    private void m828P() {
        if (this.f2456x) {
            return;
        }
        this.f2456x = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.f2436d;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setShowingForActionMode(true);
        }
        m829Q(false);
    }

    /* JADX INFO: renamed from: Q */
    private void m829Q(boolean z2) {
        if (m822B(this.f2454v, this.f2455w, this.f2456x)) {
            if (this.f2457y) {
                return;
            }
            this.f2457y = true;
            m833E(z2);
            return;
        }
        if (this.f2457y) {
            this.f2457y = false;
            m832D(z2);
        }
    }

    /* JADX INFO: renamed from: A */
    public void m830A(boolean z2) {
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompatMo1576s;
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompatMo1209f;
        if (z2) {
            m828P();
        } else {
            m824H();
        }
        if (!m827O()) {
            if (z2) {
                this.f2438f.setVisibility(4);
                this.f2439g.setVisibility(0);
                return;
            } else {
                this.f2438f.setVisibility(0);
                this.f2439g.setVisibility(8);
                return;
            }
        }
        if (z2) {
            viewPropertyAnimatorCompatMo1209f = this.f2438f.mo1576s(4, 100L);
            viewPropertyAnimatorCompatMo1576s = this.f2439g.mo1209f(0, 200L);
        } else {
            viewPropertyAnimatorCompatMo1576s = this.f2438f.mo1576s(0, 200L);
            viewPropertyAnimatorCompatMo1209f = this.f2439g.mo1209f(8, 100L);
        }
        ViewPropertyAnimatorCompatSet viewPropertyAnimatorCompatSet = new ViewPropertyAnimatorCompatSet();
        viewPropertyAnimatorCompatSet.m994d(viewPropertyAnimatorCompatMo1209f, viewPropertyAnimatorCompatMo1576s);
        viewPropertyAnimatorCompatSet.m998h();
    }

    /* JADX INFO: renamed from: C */
    void m831C() {
        ActionMode.Callback callback = this.f2448p;
        if (callback != null) {
            callback.mo732d(this.f2447o);
            this.f2447o = null;
            this.f2448p = null;
        }
    }

    /* JADX INFO: renamed from: D */
    public void m832D(boolean z2) {
        View view;
        ViewPropertyAnimatorCompatSet viewPropertyAnimatorCompatSet = this.f2458z;
        if (viewPropertyAnimatorCompatSet != null) {
            viewPropertyAnimatorCompatSet.m991a();
        }
        if (this.f2452t != 0 || (!this.f2428A && !z2)) {
            this.f2430C.mo724b(null);
            return;
        }
        this.f2437e.setAlpha(1.0f);
        this.f2437e.setTransitioning(true);
        ViewPropertyAnimatorCompatSet viewPropertyAnimatorCompatSet2 = new ViewPropertyAnimatorCompatSet();
        float f3 = -this.f2437e.getHeight();
        if (z2) {
            int[] iArr = {0, 0};
            this.f2437e.getLocationInWindow(iArr);
            f3 -= iArr[1];
        }
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompatM28133m = ViewCompat.m27921e(this.f2437e).m28133m(f3);
        viewPropertyAnimatorCompatM28133m.m28131k(this.f2432E);
        viewPropertyAnimatorCompatSet2.m993c(viewPropertyAnimatorCompatM28133m);
        if (this.f2453u && (view = this.f2440h) != null) {
            viewPropertyAnimatorCompatSet2.m993c(ViewCompat.m27921e(view).m28133m(f3));
        }
        viewPropertyAnimatorCompatSet2.m996f(f2426F);
        viewPropertyAnimatorCompatSet2.m995e(250L);
        viewPropertyAnimatorCompatSet2.m997g(this.f2430C);
        this.f2458z = viewPropertyAnimatorCompatSet2;
        viewPropertyAnimatorCompatSet2.m998h();
    }

    /* JADX INFO: renamed from: E */
    public void m833E(boolean z2) {
        View view;
        View view2;
        ViewPropertyAnimatorCompatSet viewPropertyAnimatorCompatSet = this.f2458z;
        if (viewPropertyAnimatorCompatSet != null) {
            viewPropertyAnimatorCompatSet.m991a();
        }
        this.f2437e.setVisibility(0);
        if (this.f2452t == 0 && (this.f2428A || z2)) {
            this.f2437e.setTranslationY(0.0f);
            float f3 = -this.f2437e.getHeight();
            if (z2) {
                int[] iArr = {0, 0};
                this.f2437e.getLocationInWindow(iArr);
                f3 -= iArr[1];
            }
            this.f2437e.setTranslationY(f3);
            ViewPropertyAnimatorCompatSet viewPropertyAnimatorCompatSet2 = new ViewPropertyAnimatorCompatSet();
            ViewPropertyAnimatorCompat viewPropertyAnimatorCompatM28133m = ViewCompat.m27921e(this.f2437e).m28133m(0.0f);
            viewPropertyAnimatorCompatM28133m.m28131k(this.f2432E);
            viewPropertyAnimatorCompatSet2.m993c(viewPropertyAnimatorCompatM28133m);
            if (this.f2453u && (view2 = this.f2440h) != null) {
                view2.setTranslationY(f3);
                viewPropertyAnimatorCompatSet2.m993c(ViewCompat.m27921e(this.f2440h).m28133m(0.0f));
            }
            viewPropertyAnimatorCompatSet2.m996f(f2427G);
            viewPropertyAnimatorCompatSet2.m995e(250L);
            viewPropertyAnimatorCompatSet2.m997g(this.f2431D);
            this.f2458z = viewPropertyAnimatorCompatSet2;
            viewPropertyAnimatorCompatSet2.m998h();
        } else {
            this.f2437e.setAlpha(1.0f);
            this.f2437e.setTranslationY(0.0f);
            if (this.f2453u && (view = this.f2440h) != null) {
                view.setTranslationY(0.0f);
            }
            this.f2431D.mo724b(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f2436d;
        if (actionBarOverlayLayout != null) {
            ViewCompat.m27950s0(actionBarOverlayLayout);
        }
    }

    /* JADX INFO: renamed from: G */
    public int m834G() {
        return this.f2438f.mo1567j();
    }

    /* JADX INFO: renamed from: J */
    public void m835J(ActionBar.Tab tab) {
        if (m834G() != 2) {
            this.f2444l = tab != null ? tab.mo533d() : -1;
            return;
        }
        FragmentTransaction fragmentTransactionM31140o = (!(this.f2435c instanceof FragmentActivity) || this.f2438f.mo1577t().isInEditMode()) ? null : ((FragmentActivity) this.f2435c).getSupportFragmentManager().m31024q().m31140o();
        TabImpl tabImpl = this.f2443k;
        if (tabImpl != tab) {
            this.f2441i.setTabSelected(tab != null ? tab.mo533d() : -1);
            TabImpl tabImpl2 = this.f2443k;
            if (tabImpl2 != null) {
                tabImpl2.m860g().m538c(this.f2443k, fragmentTransactionM31140o);
            }
            TabImpl tabImpl3 = (TabImpl) tab;
            this.f2443k = tabImpl3;
            if (tabImpl3 != null) {
                tabImpl3.m860g().m536a(this.f2443k, fragmentTransactionM31140o);
            }
        } else if (tabImpl != null) {
            tabImpl.m860g().m537b(this.f2443k, fragmentTransactionM31140o);
            this.f2441i.m1715a(tab.mo533d());
        }
        if (fragmentTransactionM31140o == null || fragmentTransactionM31140o.mo30764q()) {
            return;
        }
        fragmentTransactionM31140o.mo30758j();
    }

    /* JADX INFO: renamed from: K */
    public void m836K(int i3, int i4) {
        int iMo1572o = this.f2438f.mo1572o();
        if ((i4 & 4) != 0) {
            this.f2445m = true;
        }
        this.f2438f.mo1566i((i3 & i4) | ((~i4) & iMo1572o));
    }

    /* JADX INFO: renamed from: L */
    public void m837L(float f3) {
        ViewCompat.m27869E0(this.f2437e, f3);
    }

    /* JADX INFO: renamed from: N */
    public void m838N(boolean z2) {
        if (z2 && !this.f2436d.m1248w()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        }
        this.f2429B = z2;
        this.f2436d.setHideOnContentScrollEnabled(z2);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.ActionBarVisibilityCallback
    /* JADX INFO: renamed from: a */
    public void mo839a() {
        if (this.f2455w) {
            this.f2455w = false;
            m829Q(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.ActionBarVisibilityCallback
    /* JADX INFO: renamed from: b */
    public void mo840b() {
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.ActionBarVisibilityCallback
    /* JADX INFO: renamed from: c */
    public void mo841c() {
        if (this.f2455w) {
            return;
        }
        this.f2455w = true;
        m829Q(true);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.ActionBarVisibilityCallback
    /* JADX INFO: renamed from: d */
    public void mo842d() {
        ViewPropertyAnimatorCompatSet viewPropertyAnimatorCompatSet = this.f2458z;
        if (viewPropertyAnimatorCompatSet != null) {
            viewPropertyAnimatorCompatSet.m991a();
            this.f2458z = null;
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.ActionBarVisibilityCallback
    /* JADX INFO: renamed from: e */
    public void mo843e(boolean z2) {
        this.f2453u = z2;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: g */
    public boolean mo508g() {
        DecorToolbar decorToolbar = this.f2438f;
        if (decorToolbar == null || !decorToolbar.mo1565h()) {
            return false;
        }
        this.f2438f.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: h */
    public void mo509h(boolean z2) {
        if (z2 == this.f2449q) {
            return;
        }
        this.f2449q = z2;
        int size = this.f2450r.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((ActionBar.OnMenuVisibilityListener) this.f2450r.get(i3)).m528a(z2);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: i */
    public int mo510i() {
        return this.f2438f.mo1572o();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: j */
    public Context mo511j() {
        if (this.f2434b == null) {
            TypedValue typedValue = new TypedValue();
            this.f2433a.getTheme().resolveAttribute(androidx.appcompat.R.attr.f1680g, typedValue, true);
            int i3 = typedValue.resourceId;
            if (i3 != 0) {
                this.f2434b = new ContextThemeWrapper(this.f2433a, i3);
            } else {
                this.f2434b = this.f2433a;
            }
        }
        return this.f2434b;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: l */
    public void mo513l(Configuration configuration) {
        m826M(ActionBarPolicy.m957b(this.f2433a).m963g());
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: n */
    public boolean mo515n(int i3, KeyEvent keyEvent) {
        Menu menuMo847e;
        ActionModeImpl actionModeImpl = this.f2446n;
        if (actionModeImpl == null || (menuMo847e = actionModeImpl.mo847e()) == null) {
            return false;
        }
        menuMo847e.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuMo847e.performShortcut(i3, keyEvent, 0);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.ActionBarVisibilityCallback
    public void onWindowVisibilityChanged(int i3) {
        this.f2452t = i3;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: q */
    public void mo518q(boolean z2) {
        if (this.f2445m) {
            return;
        }
        mo519r(z2);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: r */
    public void mo519r(boolean z2) {
        m836K(z2 ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: s */
    public void mo520s(int i3) {
        this.f2438f.mo1568k(i3);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: t */
    public void mo521t(int i3) {
        this.f2438f.mo1581x(i3);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: u */
    public void mo522u(Drawable drawable) {
        this.f2438f.mo1574q(drawable);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: v */
    public void mo523v(boolean z2) {
        this.f2438f.mo1578u(z2);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: w */
    public void mo524w(boolean z2) {
        ViewPropertyAnimatorCompatSet viewPropertyAnimatorCompatSet;
        this.f2428A = z2;
        if (z2 || (viewPropertyAnimatorCompatSet = this.f2458z) == null) {
            return;
        }
        viewPropertyAnimatorCompatSet.m991a();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: x */
    public void mo525x(CharSequence charSequence) {
        this.f2438f.setTitle(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: y */
    public void mo526y(CharSequence charSequence) {
        this.f2438f.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: z */
    public ActionMode mo527z(ActionMode.Callback callback) {
        ActionModeImpl actionModeImpl = this.f2446n;
        if (actionModeImpl != null) {
            actionModeImpl.mo845c();
        }
        this.f2436d.setHideOnContentScrollEnabled(false);
        this.f2439g.m1221l();
        ActionModeImpl actionModeImpl2 = new ActionModeImpl(this.f2439g.getContext(), callback);
        if (!actionModeImpl2.m859t()) {
            return null;
        }
        this.f2446n = actionModeImpl2;
        actionModeImpl2.mo851k();
        this.f2439g.m1219i(actionModeImpl2);
        m830A(true);
        return actionModeImpl2;
    }
}
