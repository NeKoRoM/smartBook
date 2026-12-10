package androidx.appcompat.view.menu;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo
public class ListMenuPresenter implements MenuPresenter, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: b */
    Context f2754b;

    /* JADX INFO: renamed from: c */
    LayoutInflater f2755c;

    /* JADX INFO: renamed from: d */
    MenuBuilder f2756d;

    /* JADX INFO: renamed from: f */
    ExpandedMenuView f2757f;

    /* JADX INFO: renamed from: g */
    int f2758g;

    /* JADX INFO: renamed from: h */
    int f2759h;

    /* JADX INFO: renamed from: i */
    int f2760i;

    /* JADX INFO: renamed from: j */
    private MenuPresenter.Callback f2761j;

    /* JADX INFO: renamed from: k */
    MenuAdapter f2762k;

    /* JADX INFO: renamed from: l */
    private int f2763l;

    /* JADX INFO: loaded from: classes14.dex */
    private class MenuAdapter extends BaseAdapter {

        /* JADX INFO: renamed from: b */
        private int f2764b = -1;

        public MenuAdapter() {
            m1078a();
        }

        /* JADX INFO: renamed from: a */
        void m1078a() {
            MenuItemImpl menuItemImplM1141x = ListMenuPresenter.this.f2756d.m1141x();
            if (menuItemImplM1141x != null) {
                ArrayList arrayListM1095B = ListMenuPresenter.this.f2756d.m1095B();
                int size = arrayListM1095B.size();
                for (int i3 = 0; i3 < size; i3++) {
                    if (((MenuItemImpl) arrayListM1095B.get(i3)) == menuItemImplM1141x) {
                        this.f2764b = i3;
                        return;
                    }
                }
            }
            this.f2764b = -1;
        }

        @Override // android.widget.Adapter
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MenuItemImpl getItem(int i3) {
            ArrayList arrayListM1095B = ListMenuPresenter.this.f2756d.m1095B();
            int i4 = i3 + ListMenuPresenter.this.f2758g;
            int i5 = this.f2764b;
            if (i5 >= 0 && i4 >= i5) {
                i4++;
            }
            return (MenuItemImpl) arrayListM1095B.get(i4);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = ListMenuPresenter.this.f2756d.m1095B().size() - ListMenuPresenter.this.f2758g;
            return this.f2764b < 0 ? size : size - 1;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i3) {
            return i3;
        }

        @Override // android.widget.Adapter
        public View getView(int i3, View view, ViewGroup viewGroup) {
            if (view == null) {
                ListMenuPresenter listMenuPresenter = ListMenuPresenter.this;
                view = listMenuPresenter.f2755c.inflate(listMenuPresenter.f2760i, viewGroup, false);
            }
            ((MenuView.ItemView) view).mo1016k(getItem(i3), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            m1078a();
            super.notifyDataSetChanged();
        }
    }

    public ListMenuPresenter(int i3, int i4) {
        this.f2760i = i3;
        this.f2759h = i4;
    }

    public ListMenuPresenter(Context context, int i3) {
        this(i3, 0);
        this.f2754b = context;
        this.f2755c = LayoutInflater.from(context);
    }

    /* JADX INFO: renamed from: a */
    public ListAdapter m1074a() {
        if (this.f2762k == null) {
            this.f2762k = new MenuAdapter();
        }
        return this.f2762k;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: b */
    public void mo1021b(MenuBuilder menuBuilder, boolean z2) {
        MenuPresenter.Callback callback = this.f2761j;
        if (callback != null) {
            callback.mo727b(menuBuilder, z2);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: c */
    public boolean mo1022c(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: d */
    public Parcelable mo1051d() {
        if (this.f2757f == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        m1077n(bundle);
        return bundle;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: e */
    public void mo1023e(boolean z2) {
        MenuAdapter menuAdapter = this.f2762k;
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
    /* JADX INFO: renamed from: g */
    public boolean mo1025g(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public int getId() {
        return this.f2763l;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: h */
    public void mo1026h(Context context, MenuBuilder menuBuilder) {
        if (this.f2759h != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, this.f2759h);
            this.f2754b = contextThemeWrapper;
            this.f2755c = LayoutInflater.from(contextThemeWrapper);
        } else if (this.f2754b != null) {
            this.f2754b = context;
            if (this.f2755c == null) {
                this.f2755c = LayoutInflater.from(context);
            }
        }
        this.f2756d = menuBuilder;
        MenuAdapter menuAdapter = this.f2762k;
        if (menuAdapter != null) {
            menuAdapter.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: i */
    public void mo1027i(MenuPresenter.Callback callback) {
        this.f2761j = callback;
    }

    /* JADX INFO: renamed from: j */
    public MenuView m1075j(ViewGroup viewGroup) {
        if (this.f2757f == null) {
            this.f2757f = (ExpandedMenuView) this.f2755c.inflate(R.layout.f1825i, viewGroup, false);
            if (this.f2762k == null) {
                this.f2762k = new MenuAdapter();
            }
            this.f2757f.setAdapter((ListAdapter) this.f2762k);
            this.f2757f.setOnItemClickListener(this);
        }
        return this.f2757f;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: k */
    public void mo1053k(Parcelable parcelable) {
        m1076m((Bundle) parcelable);
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: l */
    public boolean mo1029l(SubMenuBuilder subMenuBuilder) {
        if (!subMenuBuilder.hasVisibleItems()) {
            return false;
        }
        new MenuDialogHelper(subMenuBuilder).m1145d(null);
        MenuPresenter.Callback callback = this.f2761j;
        if (callback == null) {
            return true;
        }
        callback.mo728c(subMenuBuilder);
        return true;
    }

    /* JADX INFO: renamed from: m */
    public void m1076m(Bundle bundle) {
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.f2757f.restoreHierarchyState(sparseParcelableArray);
        }
    }

    /* JADX INFO: renamed from: n */
    public void m1077n(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.f2757f;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i3, long j3) {
        this.f2756d.m1107O(this.f2762k.getItem(i3), this, 0);
    }
}
