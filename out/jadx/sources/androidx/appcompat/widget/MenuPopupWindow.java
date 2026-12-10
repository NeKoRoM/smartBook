package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.transition.Transition;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.ListMenuItemView;
import androidx.appcompat.view.menu.MenuAdapter;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes8.dex */
@RestrictTo
public class MenuPopupWindow extends ListPopupWindow implements MenuItemHoverListener {

    /* JADX INFO: renamed from: M */
    private static Method f3318M;

    /* JADX INFO: renamed from: L */
    private MenuItemHoverListener f3319L;

    /* JADX INFO: loaded from: classes6.dex */
    @RequiresApi
    static class Api23Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m1667a(PopupWindow popupWindow, Transition transition) {
            popupWindow.setEnterTransition(transition);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static void m1668b(PopupWindow popupWindow, Transition transition) {
            popupWindow.setExitTransition(transition);
        }
    }

    @RequiresApi
    static class Api29Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m1669a(PopupWindow popupWindow, boolean z2) {
            popupWindow.setTouchModal(z2);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @RestrictTo
    public static class MenuDropDownListView extends DropDownListView {

        /* JADX INFO: renamed from: p */
        final int f3320p;

        /* JADX INFO: renamed from: q */
        final int f3321q;

        /* JADX INFO: renamed from: r */
        private MenuItemHoverListener f3322r;

        /* JADX INFO: renamed from: s */
        private MenuItem f3323s;

        /* JADX INFO: loaded from: classes11.dex */
        @RequiresApi
        static class Api17Impl {
            @DoNotInline
            /* JADX INFO: renamed from: a */
            static int m1670a(Configuration configuration) {
                return configuration.getLayoutDirection();
            }
        }

        public MenuDropDownListView(Context context, boolean z2) {
            super(context, z2);
            if (1 == Api17Impl.m1670a(context.getResources().getConfiguration())) {
                this.f3320p = 21;
                this.f3321q = 22;
            } else {
                this.f3320p = 22;
                this.f3321q = 21;
            }
        }

        @Override // androidx.appcompat.widget.DropDownListView
        /* JADX INFO: renamed from: f */
        public /* bridge */ /* synthetic */ int mo1602f(int i3, int i4, int i5, int i6, int i7) {
            return super.mo1602f(i3, i4, i5, i6, i7);
        }

        @Override // androidx.appcompat.widget.DropDownListView
        /* JADX INFO: renamed from: g */
        public /* bridge */ /* synthetic */ boolean mo1603g(MotionEvent motionEvent, int i3) {
            return super.mo1603g(motionEvent, i3);
        }

        @Override // androidx.appcompat.widget.DropDownListView, android.view.ViewGroup, android.view.View
        public /* bridge */ /* synthetic */ boolean hasFocus() {
            return super.hasFocus();
        }

        @Override // androidx.appcompat.widget.DropDownListView, android.view.View
        public /* bridge */ /* synthetic */ boolean hasWindowFocus() {
            return super.hasWindowFocus();
        }

        @Override // androidx.appcompat.widget.DropDownListView, android.view.View
        public /* bridge */ /* synthetic */ boolean isFocused() {
            return super.isFocused();
        }

        @Override // androidx.appcompat.widget.DropDownListView, android.view.View
        public /* bridge */ /* synthetic */ boolean isInTouchMode() {
            return super.isInTouchMode();
        }

        @Override // androidx.appcompat.widget.DropDownListView, android.view.View
        public boolean onHoverEvent(MotionEvent motionEvent) {
            MenuAdapter menuAdapter;
            int headersCount;
            int iPointToPosition;
            int i3;
            if (this.f3322r != null) {
                ListAdapter adapter = getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    menuAdapter = (MenuAdapter) headerViewListAdapter.getWrappedAdapter();
                } else {
                    menuAdapter = (MenuAdapter) adapter;
                    headersCount = 0;
                }
                MenuItemImpl item = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i3 = iPointToPosition - headersCount) < 0 || i3 >= menuAdapter.getCount()) ? null : menuAdapter.getItem(i3);
                MenuItem menuItem = this.f3323s;
                if (menuItem != item) {
                    MenuBuilder menuBuilderM1081b = menuAdapter.m1081b();
                    if (menuItem != null) {
                        this.f3322r.mo1064i(menuBuilderM1081b, menuItem);
                    }
                    this.f3323s = item;
                    if (item != null) {
                        this.f3322r.mo1063d(menuBuilderM1081b, item);
                    }
                }
            }
            return super.onHoverEvent(motionEvent);
        }

        @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
        public boolean onKeyDown(int i3, KeyEvent keyEvent) {
            ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
            if (listMenuItemView != null && i3 == this.f3320p) {
                if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            }
            if (listMenuItemView == null || i3 != this.f3321q) {
                return super.onKeyDown(i3, keyEvent);
            }
            setSelection(-1);
            ListAdapter adapter = getAdapter();
            (adapter instanceof HeaderViewListAdapter ? (MenuAdapter) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (MenuAdapter) adapter).m1081b().m1125e(false);
            return true;
        }

        @Override // androidx.appcompat.widget.DropDownListView, android.widget.AbsListView, android.view.View
        public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
            return super.onTouchEvent(motionEvent);
        }

        public void setHoverListener(MenuItemHoverListener menuItemHoverListener) {
            this.f3322r = menuItemHoverListener;
        }

        @Override // androidx.appcompat.widget.DropDownListView, android.widget.AbsListView
        public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
            super.setSelector(drawable);
        }
    }

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                f3318M = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    public MenuPopupWindow(Context context, AttributeSet attributeSet, int i3, int i4) {
        super(context, attributeSet, i3, i4);
    }

    /* JADX INFO: renamed from: R */
    public void m1663R(Object obj) {
        if (Build.VERSION.SDK_INT >= 23) {
            Api23Impl.m1667a(this.f3285H, (Transition) obj);
        }
    }

    /* JADX INFO: renamed from: S */
    public void m1664S(Object obj) {
        if (Build.VERSION.SDK_INT >= 23) {
            Api23Impl.m1668b(this.f3285H, (Transition) obj);
        }
    }

    /* JADX INFO: renamed from: T */
    public void m1665T(MenuItemHoverListener menuItemHoverListener) {
        this.f3319L = menuItemHoverListener;
    }

    /* JADX INFO: renamed from: U */
    public void m1666U(boolean z2) {
        if (Build.VERSION.SDK_INT > 28) {
            Api29Impl.m1669a(this.f3285H, z2);
            return;
        }
        Method method = f3318M;
        if (method != null) {
            try {
                method.invoke(this.f3285H, Boolean.valueOf(z2));
            } catch (Exception unused) {
                Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
            }
        }
    }

    @Override // androidx.appcompat.widget.MenuItemHoverListener
    /* JADX INFO: renamed from: d */
    public void mo1063d(MenuBuilder menuBuilder, MenuItem menuItem) {
        MenuItemHoverListener menuItemHoverListener = this.f3319L;
        if (menuItemHoverListener != null) {
            menuItemHoverListener.mo1063d(menuBuilder, menuItem);
        }
    }

    @Override // androidx.appcompat.widget.MenuItemHoverListener
    /* JADX INFO: renamed from: i */
    public void mo1064i(MenuBuilder menuBuilder, MenuItem menuItem) {
        MenuItemHoverListener menuItemHoverListener = this.f3319L;
        if (menuItemHoverListener != null) {
            menuItemHoverListener.mo1064i(menuBuilder, menuItem);
        }
    }

    @Override // androidx.appcompat.widget.ListPopupWindow
    /* JADX INFO: renamed from: r */
    DropDownListView mo1651r(Context context, boolean z2) {
        MenuDropDownListView menuDropDownListView = new MenuDropDownListView(context, z2);
        menuDropDownListView.setHoverListener(this);
        return menuDropDownListView;
    }
}
