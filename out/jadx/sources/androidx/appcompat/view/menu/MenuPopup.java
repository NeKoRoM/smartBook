package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Rect;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes11.dex */
public abstract class MenuPopup implements ShowableListMenu, MenuPresenter, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: b */
    private Rect f2846b;

    MenuPopup() {
    }

    /* JADX INFO: renamed from: p */
    protected static int m1182p(ListAdapter listAdapter, ViewGroup viewGroup, Context context, int i3) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = listAdapter.getCount();
        View view = null;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < count; i6++) {
            int itemViewType = listAdapter.getItemViewType(i6);
            if (itemViewType != i5) {
                view = null;
                i5 = itemViewType;
            }
            if (viewGroup == null) {
                viewGroup = new FrameLayout(context);
            }
            view = listAdapter.getView(i6, view, viewGroup);
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            int measuredWidth = view.getMeasuredWidth();
            if (measuredWidth >= i3) {
                return i3;
            }
            if (measuredWidth > i4) {
                i4 = measuredWidth;
            }
        }
        return i4;
    }

    /* JADX INFO: renamed from: y */
    protected static boolean m1183y(MenuBuilder menuBuilder) {
        int size = menuBuilder.size();
        for (int i3 = 0; i3 < size; i3++) {
            MenuItem item = menuBuilder.getItem(i3);
            if (item.isVisible() && item.getIcon() != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: z */
    protected static MenuAdapter m1184z(ListAdapter listAdapter) {
        return listAdapter instanceof HeaderViewListAdapter ? (MenuAdapter) ((HeaderViewListAdapter) listAdapter).getWrappedAdapter() : (MenuAdapter) listAdapter;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: c */
    public boolean mo1022c(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: g */
    public boolean mo1025g(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public int getId() {
        return 0;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: h */
    public void mo1026h(Context context, MenuBuilder menuBuilder) {
    }

    /* JADX INFO: renamed from: m */
    public abstract void mo1054m(MenuBuilder menuBuilder);

    /* JADX INFO: renamed from: n */
    protected boolean mo1055n() {
        return true;
    }

    /* JADX INFO: renamed from: o */
    public Rect m1185o() {
        return this.f2846b;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i3, long j3) {
        ListAdapter listAdapter = (ListAdapter) adapterView.getAdapter();
        m1184z(listAdapter).f2766b.m1107O((MenuItem) listAdapter.getItem(i3), this, mo1055n() ? 0 : 4);
    }

    /* JADX INFO: renamed from: q */
    public abstract void mo1056q(View view);

    /* JADX INFO: renamed from: r */
    public void m1186r(Rect rect) {
        this.f2846b = rect;
    }

    /* JADX INFO: renamed from: s */
    public abstract void mo1057s(boolean z2);

    /* JADX INFO: renamed from: t */
    public abstract void mo1058t(int i3);

    /* JADX INFO: renamed from: u */
    public abstract void mo1059u(int i3);

    /* JADX INFO: renamed from: v */
    public abstract void mo1060v(PopupWindow.OnDismissListener onDismissListener);

    /* JADX INFO: renamed from: w */
    public abstract void mo1061w(boolean z2);

    /* JADX INFO: renamed from: x */
    public abstract void mo1062x(int i3);
}
