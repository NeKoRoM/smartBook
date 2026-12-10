package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.R;
import androidx.appcompat.widget.MenuItemHoverListener;
import androidx.appcompat.widget.MenuPopupWindow;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
final class CascadingMenuPopup extends MenuPopup implements MenuPresenter, View.OnKeyListener, PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: D */
    private static final int f2697D = R.layout.f1823g;

    /* JADX INFO: renamed from: A */
    ViewTreeObserver f2698A;

    /* JADX INFO: renamed from: B */
    private PopupWindow.OnDismissListener f2699B;

    /* JADX INFO: renamed from: C */
    boolean f2700C;

    /* JADX INFO: renamed from: c */
    private final Context f2701c;

    /* JADX INFO: renamed from: d */
    private final int f2702d;

    /* JADX INFO: renamed from: f */
    private final int f2703f;

    /* JADX INFO: renamed from: g */
    private final int f2704g;

    /* JADX INFO: renamed from: h */
    private final boolean f2705h;

    /* JADX INFO: renamed from: i */
    final Handler f2706i;

    /* JADX INFO: renamed from: q */
    private View f2714q;

    /* JADX INFO: renamed from: r */
    View f2715r;

    /* JADX INFO: renamed from: t */
    private boolean f2717t;

    /* JADX INFO: renamed from: u */
    private boolean f2718u;

    /* JADX INFO: renamed from: v */
    private int f2719v;

    /* JADX INFO: renamed from: w */
    private int f2720w;

    /* JADX INFO: renamed from: y */
    private boolean f2722y;

    /* JADX INFO: renamed from: z */
    private MenuPresenter.Callback f2723z;

    /* JADX INFO: renamed from: j */
    private final List f2707j = new ArrayList();

    /* JADX INFO: renamed from: k */
    final List f2708k = new ArrayList();

    /* JADX INFO: renamed from: l */
    final ViewTreeObserver.OnGlobalLayoutListener f2709l = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: androidx.appcompat.view.menu.CascadingMenuPopup.1
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!CascadingMenuPopup.this.mo1050a() || CascadingMenuPopup.this.f2708k.size() <= 0 || ((CascadingMenuInfo) CascadingMenuPopup.this.f2708k.get(0)).f2731a.m1629A()) {
                return;
            }
            View view = CascadingMenuPopup.this.f2715r;
            if (view == null || !view.isShown()) {
                CascadingMenuPopup.this.dismiss();
                return;
            }
            Iterator it = CascadingMenuPopup.this.f2708k.iterator();
            while (it.hasNext()) {
                ((CascadingMenuInfo) it.next()).f2731a.show();
            }
        }
    };

    /* JADX INFO: renamed from: m */
    private final View.OnAttachStateChangeListener f2710m = new View.OnAttachStateChangeListener() { // from class: androidx.appcompat.view.menu.CascadingMenuPopup.2
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = CascadingMenuPopup.this.f2698A;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    CascadingMenuPopup.this.f2698A = view.getViewTreeObserver();
                }
                CascadingMenuPopup cascadingMenuPopup = CascadingMenuPopup.this;
                cascadingMenuPopup.f2698A.removeGlobalOnLayoutListener(cascadingMenuPopup.f2709l);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    };

    /* JADX INFO: renamed from: n */
    private final MenuItemHoverListener f2711n = new MenuItemHoverListener() { // from class: androidx.appcompat.view.menu.CascadingMenuPopup.3
        @Override // androidx.appcompat.widget.MenuItemHoverListener
        /* JADX INFO: renamed from: d */
        public void mo1063d(final MenuBuilder menuBuilder, final MenuItem menuItem) {
            CascadingMenuPopup.this.f2706i.removeCallbacksAndMessages(null);
            int size = CascadingMenuPopup.this.f2708k.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    i3 = -1;
                    break;
                } else if (menuBuilder == ((CascadingMenuInfo) CascadingMenuPopup.this.f2708k.get(i3)).f2732b) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 == -1) {
                return;
            }
            int i4 = i3 + 1;
            final CascadingMenuInfo cascadingMenuInfo = i4 < CascadingMenuPopup.this.f2708k.size() ? (CascadingMenuInfo) CascadingMenuPopup.this.f2708k.get(i4) : null;
            CascadingMenuPopup.this.f2706i.postAtTime(new Runnable() { // from class: androidx.appcompat.view.menu.CascadingMenuPopup.3.1
                @Override // java.lang.Runnable
                public void run() {
                    CascadingMenuInfo cascadingMenuInfo2 = cascadingMenuInfo;
                    if (cascadingMenuInfo2 != null) {
                        CascadingMenuPopup.this.f2700C = true;
                        cascadingMenuInfo2.f2732b.m1125e(false);
                        CascadingMenuPopup.this.f2700C = false;
                    }
                    if (menuItem.isEnabled() && menuItem.hasSubMenu()) {
                        menuBuilder.m1106N(menuItem, 4);
                    }
                }
            }, menuBuilder, SystemClock.uptimeMillis() + 200);
        }

        @Override // androidx.appcompat.widget.MenuItemHoverListener
        /* JADX INFO: renamed from: i */
        public void mo1064i(MenuBuilder menuBuilder, MenuItem menuItem) {
            CascadingMenuPopup.this.f2706i.removeCallbacksAndMessages(menuBuilder);
        }
    };

    /* JADX INFO: renamed from: o */
    private int f2712o = 0;

    /* JADX INFO: renamed from: p */
    private int f2713p = 0;

    /* JADX INFO: renamed from: x */
    private boolean f2721x = false;

    /* JADX INFO: renamed from: s */
    private int f2716s = m1047E();

    /* JADX INFO: loaded from: classes4.dex */
    private static class CascadingMenuInfo {

        /* JADX INFO: renamed from: a */
        public final MenuPopupWindow f2731a;

        /* JADX INFO: renamed from: b */
        public final MenuBuilder f2732b;

        /* JADX INFO: renamed from: c */
        public final int f2733c;

        public CascadingMenuInfo(MenuPopupWindow menuPopupWindow, MenuBuilder menuBuilder, int i3) {
            this.f2731a = menuPopupWindow;
            this.f2732b = menuBuilder;
            this.f2733c = i3;
        }

        /* JADX INFO: renamed from: a */
        public ListView m1065a() {
            return this.f2731a.mo1052j();
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface HorizPosition {
    }

    public CascadingMenuPopup(Context context, View view, int i3, int i4, boolean z2) {
        this.f2701c = context;
        this.f2714q = view;
        this.f2703f = i3;
        this.f2704g = i4;
        this.f2705h = z2;
        Resources resources = context.getResources();
        this.f2702d = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.f1712d));
        this.f2706i = new Handler();
    }

    /* JADX INFO: renamed from: A */
    private MenuPopupWindow m1043A() {
        MenuPopupWindow menuPopupWindow = new MenuPopupWindow(this.f2701c, null, this.f2703f, this.f2704g);
        menuPopupWindow.m1665T(this.f2711n);
        menuPopupWindow.m1638K(this);
        menuPopupWindow.m1637J(this);
        menuPopupWindow.m1630C(this.f2714q);
        menuPopupWindow.m1633F(this.f2713p);
        menuPopupWindow.m1636I(true);
        menuPopupWindow.m1635H(2);
        return menuPopupWindow;
    }

    /* JADX INFO: renamed from: B */
    private int m1044B(MenuBuilder menuBuilder) {
        int size = this.f2708k.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (menuBuilder == ((CascadingMenuInfo) this.f2708k.get(i3)).f2732b) {
                return i3;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: C */
    private MenuItem m1045C(MenuBuilder menuBuilder, MenuBuilder menuBuilder2) {
        int size = menuBuilder.size();
        for (int i3 = 0; i3 < size; i3++) {
            MenuItem item = menuBuilder.getItem(i3);
            if (item.hasSubMenu() && menuBuilder2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: D */
    private View m1046D(CascadingMenuInfo cascadingMenuInfo, MenuBuilder menuBuilder) {
        MenuAdapter menuAdapter;
        int headersCount;
        int firstVisiblePosition;
        MenuItem menuItemM1045C = m1045C(cascadingMenuInfo.f2732b, menuBuilder);
        if (menuItemM1045C == null) {
            return null;
        }
        ListView listViewM1065a = cascadingMenuInfo.m1065a();
        ListAdapter adapter = listViewM1065a.getAdapter();
        int i3 = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            headersCount = headerViewListAdapter.getHeadersCount();
            menuAdapter = (MenuAdapter) headerViewListAdapter.getWrappedAdapter();
        } else {
            menuAdapter = (MenuAdapter) adapter;
            headersCount = 0;
        }
        int count = menuAdapter.getCount();
        while (true) {
            if (i3 >= count) {
                i3 = -1;
                break;
            }
            if (menuItemM1045C == menuAdapter.getItem(i3)) {
                break;
            }
            i3++;
        }
        if (i3 != -1 && (firstVisiblePosition = (i3 + headersCount) - listViewM1065a.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < listViewM1065a.getChildCount()) {
            return listViewM1065a.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    /* JADX INFO: renamed from: E */
    private int m1047E() {
        return ViewCompat.m27870F(this.f2714q) == 1 ? 0 : 1;
    }

    /* JADX INFO: renamed from: F */
    private int m1048F(int i3) {
        List list = this.f2708k;
        ListView listViewM1065a = ((CascadingMenuInfo) list.get(list.size() - 1)).m1065a();
        int[] iArr = new int[2];
        listViewM1065a.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.f2715r.getWindowVisibleDisplayFrame(rect);
        if (this.f2716s == 1) {
            return (iArr[0] + listViewM1065a.getWidth()) + i3 > rect.right ? 0 : 1;
        }
        return iArr[0] - i3 < 0 ? 1 : 0;
    }

    /* JADX INFO: renamed from: G */
    private void m1049G(MenuBuilder menuBuilder) {
        CascadingMenuInfo cascadingMenuInfo;
        View viewM1046D;
        int i3;
        int i4;
        int i5;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f2701c);
        MenuAdapter menuAdapter = new MenuAdapter(menuBuilder, layoutInflaterFrom, this.f2705h, f2697D);
        if (!mo1050a() && this.f2721x) {
            menuAdapter.m1083d(true);
        } else if (mo1050a()) {
            menuAdapter.m1083d(MenuPopup.m1183y(menuBuilder));
        }
        int iM1182p = MenuPopup.m1182p(menuAdapter, null, this.f2701c, this.f2702d);
        MenuPopupWindow menuPopupWindowM1043A = m1043A();
        menuPopupWindowM1043A.mo1446o(menuAdapter);
        menuPopupWindowM1043A.m1632E(iM1182p);
        menuPopupWindowM1043A.m1633F(this.f2713p);
        if (this.f2708k.size() > 0) {
            List list = this.f2708k;
            cascadingMenuInfo = (CascadingMenuInfo) list.get(list.size() - 1);
            viewM1046D = m1046D(cascadingMenuInfo, menuBuilder);
        } else {
            cascadingMenuInfo = null;
            viewM1046D = null;
        }
        if (viewM1046D != null) {
            menuPopupWindowM1043A.m1666U(false);
            menuPopupWindowM1043A.m1663R(null);
            int iM1048F = m1048F(iM1182p);
            boolean z2 = iM1048F == 1;
            this.f2716s = iM1048F;
            if (Build.VERSION.SDK_INT >= 26) {
                menuPopupWindowM1043A.m1630C(viewM1046D);
                i4 = 0;
                i3 = 0;
            } else {
                int[] iArr = new int[2];
                this.f2714q.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                viewM1046D.getLocationOnScreen(iArr2);
                if ((this.f2713p & 7) == 5) {
                    iArr[0] = iArr[0] + this.f2714q.getWidth();
                    iArr2[0] = iArr2[0] + viewM1046D.getWidth();
                }
                i3 = iArr2[0] - iArr[0];
                i4 = iArr2[1] - iArr[1];
            }
            if ((this.f2713p & 5) == 5) {
                if (z2) {
                    i5 = i3 + iM1182p;
                } else {
                    iM1182p = viewM1046D.getWidth();
                    i5 = i3 - iM1182p;
                }
            } else if (z2) {
                iM1182p = viewM1046D.getWidth();
                i5 = i3 + iM1182p;
            } else {
                i5 = i3 - iM1182p;
            }
            menuPopupWindowM1043A.m1649l(i5);
            menuPopupWindowM1043A.m1640M(true);
            menuPopupWindowM1043A.m1646e(i4);
        } else {
            if (this.f2717t) {
                menuPopupWindowM1043A.m1649l(this.f2719v);
            }
            if (this.f2718u) {
                menuPopupWindowM1043A.m1646e(this.f2720w);
            }
            menuPopupWindowM1043A.m1634G(m1185o());
        }
        this.f2708k.add(new CascadingMenuInfo(menuPopupWindowM1043A, menuBuilder, this.f2716s));
        menuPopupWindowM1043A.show();
        ListView listViewMo1052j = menuPopupWindowM1043A.mo1052j();
        listViewMo1052j.setOnKeyListener(this);
        if (cascadingMenuInfo == null && this.f2722y && menuBuilder.m1143z() != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(R.layout.f1830n, (ViewGroup) listViewMo1052j, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(menuBuilder.m1143z());
            listViewMo1052j.addHeaderView(frameLayout, null, false);
            menuPopupWindowM1043A.show();
        }
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    /* JADX INFO: renamed from: a */
    public boolean mo1050a() {
        return this.f2708k.size() > 0 && ((CascadingMenuInfo) this.f2708k.get(0)).f2731a.mo1050a();
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: b */
    public void mo1021b(MenuBuilder menuBuilder, boolean z2) {
        int iM1044B = m1044B(menuBuilder);
        if (iM1044B < 0) {
            return;
        }
        int i3 = iM1044B + 1;
        if (i3 < this.f2708k.size()) {
            ((CascadingMenuInfo) this.f2708k.get(i3)).f2732b.m1125e(false);
        }
        CascadingMenuInfo cascadingMenuInfo = (CascadingMenuInfo) this.f2708k.remove(iM1044B);
        cascadingMenuInfo.f2732b.m1108Q(this);
        if (this.f2700C) {
            cascadingMenuInfo.f2731a.m1664S(null);
            cascadingMenuInfo.f2731a.m1631D(0);
        }
        cascadingMenuInfo.f2731a.dismiss();
        int size = this.f2708k.size();
        if (size > 0) {
            this.f2716s = ((CascadingMenuInfo) this.f2708k.get(size - 1)).f2733c;
        } else {
            this.f2716s = m1047E();
        }
        if (size != 0) {
            if (z2) {
                ((CascadingMenuInfo) this.f2708k.get(0)).f2732b.m1125e(false);
                return;
            }
            return;
        }
        dismiss();
        MenuPresenter.Callback callback = this.f2723z;
        if (callback != null) {
            callback.mo727b(menuBuilder, true);
        }
        ViewTreeObserver viewTreeObserver = this.f2698A;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f2698A.removeGlobalOnLayoutListener(this.f2709l);
            }
            this.f2698A = null;
        }
        this.f2715r.removeOnAttachStateChangeListener(this.f2710m);
        this.f2699B.onDismiss();
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: d */
    public Parcelable mo1051d() {
        return null;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public void dismiss() {
        int size = this.f2708k.size();
        if (size > 0) {
            CascadingMenuInfo[] cascadingMenuInfoArr = (CascadingMenuInfo[]) this.f2708k.toArray(new CascadingMenuInfo[size]);
            for (int i3 = size - 1; i3 >= 0; i3--) {
                CascadingMenuInfo cascadingMenuInfo = cascadingMenuInfoArr[i3];
                if (cascadingMenuInfo.f2731a.mo1050a()) {
                    cascadingMenuInfo.f2731a.dismiss();
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: e */
    public void mo1023e(boolean z2) {
        Iterator it = this.f2708k.iterator();
        while (it.hasNext()) {
            MenuPopup.m1184z(((CascadingMenuInfo) it.next()).m1065a().getAdapter()).notifyDataSetChanged();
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
        this.f2723z = callback;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    /* JADX INFO: renamed from: j */
    public ListView mo1052j() {
        if (this.f2708k.isEmpty()) {
            return null;
        }
        List list = this.f2708k;
        return ((CascadingMenuInfo) list.get(list.size() - 1)).m1065a();
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: k */
    public void mo1053k(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: l */
    public boolean mo1029l(SubMenuBuilder subMenuBuilder) {
        for (CascadingMenuInfo cascadingMenuInfo : this.f2708k) {
            if (subMenuBuilder == cascadingMenuInfo.f2732b) {
                cascadingMenuInfo.m1065a().requestFocus();
                return true;
            }
        }
        if (!subMenuBuilder.hasVisibleItems()) {
            return false;
        }
        mo1054m(subMenuBuilder);
        MenuPresenter.Callback callback = this.f2723z;
        if (callback != null) {
            callback.mo728c(subMenuBuilder);
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* JADX INFO: renamed from: m */
    public void mo1054m(MenuBuilder menuBuilder) {
        menuBuilder.m1121c(this, this.f2701c);
        if (mo1050a()) {
            m1049G(menuBuilder);
        } else {
            this.f2707j.add(menuBuilder);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* JADX INFO: renamed from: n */
    protected boolean mo1055n() {
        return false;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        CascadingMenuInfo cascadingMenuInfo;
        int size = this.f2708k.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                cascadingMenuInfo = null;
                break;
            }
            cascadingMenuInfo = (CascadingMenuInfo) this.f2708k.get(i3);
            if (!cascadingMenuInfo.f2731a.mo1050a()) {
                break;
            } else {
                i3++;
            }
        }
        if (cascadingMenuInfo != null) {
            cascadingMenuInfo.f2732b.m1125e(false);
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
        if (this.f2714q != view) {
            this.f2714q = view;
            this.f2713p = GravityCompat.m27752b(this.f2712o, ViewCompat.m27870F(view));
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* JADX INFO: renamed from: s */
    public void mo1057s(boolean z2) {
        this.f2721x = z2;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public void show() {
        if (mo1050a()) {
            return;
        }
        Iterator it = this.f2707j.iterator();
        while (it.hasNext()) {
            m1049G((MenuBuilder) it.next());
        }
        this.f2707j.clear();
        View view = this.f2714q;
        this.f2715r = view;
        if (view != null) {
            boolean z2 = this.f2698A == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f2698A = viewTreeObserver;
            if (z2) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f2709l);
            }
            this.f2715r.addOnAttachStateChangeListener(this.f2710m);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* JADX INFO: renamed from: t */
    public void mo1058t(int i3) {
        if (this.f2712o != i3) {
            this.f2712o = i3;
            this.f2713p = GravityCompat.m27752b(i3, ViewCompat.m27870F(this.f2714q));
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* JADX INFO: renamed from: u */
    public void mo1059u(int i3) {
        this.f2717t = true;
        this.f2719v = i3;
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* JADX INFO: renamed from: v */
    public void mo1060v(PopupWindow.OnDismissListener onDismissListener) {
        this.f2699B = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* JADX INFO: renamed from: w */
    public void mo1061w(boolean z2) {
        this.f2722y = z2;
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* JADX INFO: renamed from: x */
    public void mo1062x(int i3) {
        this.f2718u = true;
        this.f2720w = i3;
    }
}
