package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.R;
import androidx.appcompat.widget.MenuPopupWindow;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes10.dex */
final class StandardMenuPopup extends MenuPopup implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, MenuPresenter, View.OnKeyListener {

    /* JADX INFO: renamed from: x */
    private static final int f2861x = R.layout.f1831o;

    /* JADX INFO: renamed from: c */
    private final Context f2862c;

    /* JADX INFO: renamed from: d */
    private final MenuBuilder f2863d;

    /* JADX INFO: renamed from: f */
    private final MenuAdapter f2864f;

    /* JADX INFO: renamed from: g */
    private final boolean f2865g;

    /* JADX INFO: renamed from: h */
    private final int f2866h;

    /* JADX INFO: renamed from: i */
    private final int f2867i;

    /* JADX INFO: renamed from: j */
    private final int f2868j;

    /* JADX INFO: renamed from: k */
    final MenuPopupWindow f2869k;

    /* JADX INFO: renamed from: n */
    private PopupWindow.OnDismissListener f2872n;

    /* JADX INFO: renamed from: o */
    private View f2873o;

    /* JADX INFO: renamed from: p */
    View f2874p;

    /* JADX INFO: renamed from: q */
    private MenuPresenter.Callback f2875q;

    /* JADX INFO: renamed from: r */
    ViewTreeObserver f2876r;

    /* JADX INFO: renamed from: s */
    private boolean f2877s;

    /* JADX INFO: renamed from: t */
    private boolean f2878t;

    /* JADX INFO: renamed from: u */
    private int f2879u;

    /* JADX INFO: renamed from: w */
    private boolean f2881w;

    /* JADX INFO: renamed from: l */
    final ViewTreeObserver.OnGlobalLayoutListener f2870l = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: androidx.appcompat.view.menu.StandardMenuPopup.1
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!StandardMenuPopup.this.mo1050a() || StandardMenuPopup.this.f2869k.m1629A()) {
                return;
            }
            View view = StandardMenuPopup.this.f2874p;
            if (view == null || !view.isShown()) {
                StandardMenuPopup.this.dismiss();
            } else {
                StandardMenuPopup.this.f2869k.show();
            }
        }
    };

    /* JADX INFO: renamed from: m */
    private final View.OnAttachStateChangeListener f2871m = new View.OnAttachStateChangeListener() { // from class: androidx.appcompat.view.menu.StandardMenuPopup.2
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = StandardMenuPopup.this.f2876r;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    StandardMenuPopup.this.f2876r = view.getViewTreeObserver();
                }
                StandardMenuPopup standardMenuPopup = StandardMenuPopup.this;
                standardMenuPopup.f2876r.removeGlobalOnLayoutListener(standardMenuPopup.f2870l);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    };

    /* JADX INFO: renamed from: v */
    private int f2880v = 0;

    public StandardMenuPopup(Context context, MenuBuilder menuBuilder, View view, int i3, int i4, boolean z2) {
        this.f2862c = context;
        this.f2863d = menuBuilder;
        this.f2865g = z2;
        this.f2864f = new MenuAdapter(menuBuilder, LayoutInflater.from(context), z2, f2861x);
        this.f2867i = i3;
        this.f2868j = i4;
        Resources resources = context.getResources();
        this.f2866h = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.f1712d));
        this.f2873o = view;
        this.f2869k = new MenuPopupWindow(context, null, i3, i4);
        menuBuilder.m1121c(this, context);
    }

    /* JADX INFO: renamed from: A */
    private boolean m1202A() {
        View view;
        if (mo1050a()) {
            return true;
        }
        if (this.f2877s || (view = this.f2873o) == null) {
            return false;
        }
        this.f2874p = view;
        this.f2869k.m1637J(this);
        this.f2869k.m1638K(this);
        this.f2869k.m1636I(true);
        View view2 = this.f2874p;
        boolean z2 = this.f2876r == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f2876r = viewTreeObserver;
        if (z2) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f2870l);
        }
        view2.addOnAttachStateChangeListener(this.f2871m);
        this.f2869k.m1630C(view2);
        this.f2869k.m1633F(this.f2880v);
        if (!this.f2878t) {
            this.f2879u = MenuPopup.m1182p(this.f2864f, null, this.f2862c, this.f2866h);
            this.f2878t = true;
        }
        this.f2869k.m1632E(this.f2879u);
        this.f2869k.m1635H(2);
        this.f2869k.m1634G(m1185o());
        this.f2869k.show();
        ListView listViewMo1052j = this.f2869k.mo1052j();
        listViewMo1052j.setOnKeyListener(this);
        if (this.f2881w && this.f2863d.m1143z() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f2862c).inflate(R.layout.f1830n, (ViewGroup) listViewMo1052j, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            if (textView != null) {
                textView.setText(this.f2863d.m1143z());
            }
            frameLayout.setEnabled(false);
            listViewMo1052j.addHeaderView(frameLayout, null, false);
        }
        this.f2869k.mo1446o(this.f2864f);
        this.f2869k.show();
        return true;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    /* JADX INFO: renamed from: a */
    public boolean mo1050a() {
        return !this.f2877s && this.f2869k.mo1050a();
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: b */
    public void mo1021b(MenuBuilder menuBuilder, boolean z2) {
        if (menuBuilder != this.f2863d) {
            return;
        }
        dismiss();
        MenuPresenter.Callback callback = this.f2875q;
        if (callback != null) {
            callback.mo727b(menuBuilder, z2);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: d */
    public Parcelable mo1051d() {
        return null;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public void dismiss() {
        if (mo1050a()) {
            this.f2869k.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: e */
    public void mo1023e(boolean z2) {
        this.f2878t = false;
        MenuAdapter menuAdapter = this.f2864f;
        if (menuAdapter != null) {
            menuAdapter.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: f */
    public boolean mo1024f() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: i */
    public void mo1027i(MenuPresenter.Callback callback) {
        this.f2875q = callback;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    /* JADX INFO: renamed from: j */
    public ListView mo1052j() {
        return this.f2869k.mo1052j();
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: k */
    public void mo1053k(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: l */
    public boolean mo1029l(SubMenuBuilder subMenuBuilder) {
        if (subMenuBuilder.hasVisibleItems()) {
            MenuPopupHelper menuPopupHelper = new MenuPopupHelper(this.f2862c, subMenuBuilder, this.f2874p, this.f2865g, this.f2867i, this.f2868j);
            menuPopupHelper.m1197j(this.f2875q);
            menuPopupHelper.m1194g(MenuPopup.m1183y(subMenuBuilder));
            menuPopupHelper.m1196i(this.f2872n);
            this.f2872n = null;
            this.f2863d.m1125e(false);
            int iM1648k = this.f2869k.m1648k();
            int iM1647h = this.f2869k.m1647h();
            if ((Gravity.getAbsoluteGravity(this.f2880v, ViewCompat.m27870F(this.f2873o)) & 7) == 5) {
                iM1648k += this.f2873o.getWidth();
            }
            if (menuPopupHelper.m1200n(iM1648k, iM1647h)) {
                MenuPresenter.Callback callback = this.f2875q;
                if (callback == null) {
                    return true;
                }
                callback.mo728c(subMenuBuilder);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* JADX INFO: renamed from: m */
    public void mo1054m(MenuBuilder menuBuilder) {
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f2877s = true;
        this.f2863d.close();
        ViewTreeObserver viewTreeObserver = this.f2876r;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f2876r = this.f2874p.getViewTreeObserver();
            }
            this.f2876r.removeGlobalOnLayoutListener(this.f2870l);
            this.f2876r = null;
        }
        this.f2874p.removeOnAttachStateChangeListener(this.f2871m);
        PopupWindow.OnDismissListener onDismissListener = this.f2872n;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i3, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i3 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* JADX INFO: renamed from: q */
    public void mo1056q(View view) {
        this.f2873o = view;
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* JADX INFO: renamed from: s */
    public void mo1057s(boolean z2) {
        this.f2864f.m1083d(z2);
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public void show() {
        if (!m1202A()) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* JADX INFO: renamed from: t */
    public void mo1058t(int i3) {
        this.f2880v = i3;
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* JADX INFO: renamed from: u */
    public void mo1059u(int i3) {
        this.f2869k.m1649l(i3);
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* JADX INFO: renamed from: v */
    public void mo1060v(PopupWindow.OnDismissListener onDismissListener) {
        this.f2872n = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* JADX INFO: renamed from: w */
    public void mo1061w(boolean z2) {
        this.f2881w = z2;
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* JADX INFO: renamed from: x */
    public void mo1062x(int i3) {
        this.f2869k.m1646e(i3);
    }
}
