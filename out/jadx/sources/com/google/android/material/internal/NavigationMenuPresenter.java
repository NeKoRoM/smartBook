package com.google.android.material.internal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.SubMenuBuilder;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate;
import com.google.android.material.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo
public class NavigationMenuPresenter implements MenuPresenter {

    /* JADX INFO: renamed from: A */
    boolean f83682A;

    /* JADX INFO: renamed from: B */
    private int f83683B;

    /* JADX INFO: renamed from: C */
    private int f83684C;

    /* JADX INFO: renamed from: D */
    int f83685D;

    /* JADX INFO: renamed from: E */
    private int f83686E;

    /* JADX INFO: renamed from: F */
    final View.OnClickListener f83687F;

    /* JADX INFO: renamed from: b */
    private NavigationMenuView f83688b;

    /* JADX INFO: renamed from: c */
    LinearLayout f83689c;

    /* JADX INFO: renamed from: d */
    private MenuPresenter.Callback f83690d;

    /* JADX INFO: renamed from: f */
    MenuBuilder f83691f;

    /* JADX INFO: renamed from: g */
    private int f83692g;

    /* JADX INFO: renamed from: h */
    NavigationMenuAdapter f83693h;

    /* JADX INFO: renamed from: i */
    LayoutInflater f83694i;

    /* JADX INFO: renamed from: j */
    int f83695j;

    /* JADX INFO: renamed from: k */
    ColorStateList f83696k;

    /* JADX INFO: renamed from: l */
    int f83697l;

    /* JADX INFO: renamed from: m */
    boolean f83698m;

    /* JADX INFO: renamed from: n */
    ColorStateList f83699n;

    /* JADX INFO: renamed from: o */
    ColorStateList f83700o;

    /* JADX INFO: renamed from: p */
    Drawable f83701p;

    /* JADX INFO: renamed from: q */
    RippleDrawable f83702q;

    /* JADX INFO: renamed from: r */
    int f83703r;

    /* JADX INFO: renamed from: s */
    int f83704s;

    /* JADX INFO: renamed from: t */
    int f83705t;

    /* JADX INFO: renamed from: u */
    int f83706u;

    /* JADX INFO: renamed from: v */
    int f83707v;

    /* JADX INFO: renamed from: w */
    int f83708w;

    /* JADX INFO: renamed from: x */
    int f83709x;

    /* JADX INFO: renamed from: y */
    int f83710y;

    /* JADX INFO: renamed from: z */
    boolean f83711z;

    /* JADX INFO: renamed from: com.google.android.material.internal.NavigationMenuPresenter$1 */
    /* JADX INFO: loaded from: classes13.dex */
    class ViewOnClickListenerC106891 implements View.OnClickListener {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ NavigationMenuPresenter f83712b;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean z2 = true;
            this.f83712b.m76935R(true);
            MenuItemImpl itemData = ((NavigationMenuItemView) view).getItemData();
            NavigationMenuPresenter navigationMenuPresenter = this.f83712b;
            boolean zM1107O = navigationMenuPresenter.f83691f.m1107O(itemData, navigationMenuPresenter, 0);
            if (itemData != null && itemData.isCheckable() && zM1107O) {
                this.f83712b.f83693h.m76962t(itemData);
            } else {
                z2 = false;
            }
            this.f83712b.m76935R(false);
            if (z2) {
                this.f83712b.mo1023e(false);
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static class HeaderViewHolder extends ViewHolder {
        public HeaderViewHolder(View view) {
            super(view);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private class NavigationMenuAdapter extends RecyclerView.Adapter<ViewHolder> {

        /* JADX INFO: renamed from: j */
        private final ArrayList f83713j;

        /* JADX INFO: renamed from: k */
        private MenuItemImpl f83714k;

        /* JADX INFO: renamed from: l */
        private boolean f83715l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ NavigationMenuPresenter f83716m;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public int m76951i(int i3) {
            int i4 = i3;
            for (int i5 = 0; i5 < i3; i5++) {
                if (this.f83716m.f83693h.getItemViewType(i5) == 2 || this.f83716m.f83693h.getItemViewType(i5) == 3) {
                    i4--;
                }
            }
            return i4;
        }

        /* JADX INFO: renamed from: j */
        private void m76952j(int i3, int i4) {
            while (i3 < i4) {
                ((NavigationMenuTextItem) this.f83713j.get(i3)).f83723b = true;
                i3++;
            }
        }

        /* JADX INFO: renamed from: q */
        private void m76953q() {
            if (this.f83715l) {
                return;
            }
            this.f83715l = true;
            this.f83713j.clear();
            this.f83713j.add(new NavigationMenuHeaderItem());
            int size = this.f83716m.f83691f.m1099G().size();
            int i3 = -1;
            boolean z2 = false;
            int size2 = 0;
            for (int i4 = 0; i4 < size; i4++) {
                MenuItemImpl menuItemImpl = (MenuItemImpl) this.f83716m.f83691f.m1099G().get(i4);
                if (menuItemImpl.isChecked()) {
                    m76962t(menuItemImpl);
                }
                if (menuItemImpl.isCheckable()) {
                    menuItemImpl.m1165t(false);
                }
                if (menuItemImpl.hasSubMenu()) {
                    SubMenu subMenu = menuItemImpl.getSubMenu();
                    if (subMenu.hasVisibleItems()) {
                        if (i4 != 0) {
                            this.f83713j.add(new NavigationMenuSeparatorItem(this.f83716m.f83685D, 0));
                        }
                        this.f83713j.add(new NavigationMenuTextItem(menuItemImpl));
                        int size3 = this.f83713j.size();
                        int size4 = subMenu.size();
                        boolean z3 = false;
                        for (int i5 = 0; i5 < size4; i5++) {
                            MenuItemImpl menuItemImpl2 = (MenuItemImpl) subMenu.getItem(i5);
                            if (menuItemImpl2.isVisible()) {
                                if (!z3 && menuItemImpl2.getIcon() != null) {
                                    z3 = true;
                                }
                                if (menuItemImpl2.isCheckable()) {
                                    menuItemImpl2.m1165t(false);
                                }
                                if (menuItemImpl.isChecked()) {
                                    m76962t(menuItemImpl);
                                }
                                this.f83713j.add(new NavigationMenuTextItem(menuItemImpl2));
                            }
                        }
                        if (z3) {
                            m76952j(size3, this.f83713j.size());
                        }
                    }
                } else {
                    int groupId = menuItemImpl.getGroupId();
                    if (groupId != i3) {
                        size2 = this.f83713j.size();
                        z2 = menuItemImpl.getIcon() != null;
                        if (i4 != 0) {
                            size2++;
                            ArrayList arrayList = this.f83713j;
                            int i6 = this.f83716m.f83685D;
                            arrayList.add(new NavigationMenuSeparatorItem(i6, i6));
                        }
                    } else if (!z2 && menuItemImpl.getIcon() != null) {
                        m76952j(size2, this.f83713j.size());
                        z2 = true;
                    }
                    NavigationMenuTextItem navigationMenuTextItem = new NavigationMenuTextItem(menuItemImpl);
                    navigationMenuTextItem.f83723b = z2;
                    this.f83713j.add(navigationMenuTextItem);
                    i3 = groupId;
                }
            }
            this.f83715l = false;
        }

        /* JADX INFO: renamed from: s */
        private void m76954s(View view, final int i3, final boolean z2) {
            ViewCompat.m27958w0(view, new AccessibilityDelegateCompat() { // from class: com.google.android.material.internal.NavigationMenuPresenter.NavigationMenuAdapter.1
                @Override // androidx.core.view.AccessibilityDelegateCompat
                /* JADX INFO: renamed from: g */
                public void mo20895g(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                    super.mo20895g(view2, accessibilityNodeInfoCompat);
                    accessibilityNodeInfoCompat.m28388s0(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.m28434a(NavigationMenuAdapter.this.m76951i(i3), 1, 1, 1, z2, view2.isSelected()));
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f83713j.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public long getItemId(int i3) {
            return i3;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int i3) {
            NavigationMenuItem navigationMenuItem = (NavigationMenuItem) this.f83713j.get(i3);
            if (navigationMenuItem instanceof NavigationMenuSeparatorItem) {
                return 2;
            }
            if (navigationMenuItem instanceof NavigationMenuHeaderItem) {
                return 3;
            }
            if (navigationMenuItem instanceof NavigationMenuTextItem) {
                return ((NavigationMenuTextItem) navigationMenuItem).m76967a().hasSubMenu() ? 1 : 0;
            }
            throw new RuntimeException("Unknown item type.");
        }

        /* JADX INFO: renamed from: k */
        public Bundle m76955k() {
            Bundle bundle = new Bundle();
            MenuItemImpl menuItemImpl = this.f83714k;
            if (menuItemImpl != null) {
                bundle.putInt("android:menu:checked", menuItemImpl.getItemId());
            }
            SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
            int size = this.f83713j.size();
            for (int i3 = 0; i3 < size; i3++) {
                NavigationMenuItem navigationMenuItem = (NavigationMenuItem) this.f83713j.get(i3);
                if (navigationMenuItem instanceof NavigationMenuTextItem) {
                    MenuItemImpl menuItemImplM76967a = ((NavigationMenuTextItem) navigationMenuItem).m76967a();
                    View actionView = menuItemImplM76967a != null ? menuItemImplM76967a.getActionView() : null;
                    if (actionView != null) {
                        ParcelableSparseArray parcelableSparseArray = new ParcelableSparseArray();
                        actionView.saveHierarchyState(parcelableSparseArray);
                        sparseArray.put(menuItemImplM76967a.getItemId(), parcelableSparseArray);
                    }
                }
            }
            bundle.putSparseParcelableArray("android:menu:action_views", sparseArray);
            return bundle;
        }

        /* JADX INFO: renamed from: l */
        public MenuItemImpl m76956l() {
            return this.f83714k;
        }

        /* JADX INFO: renamed from: m */
        int m76957m() {
            int i3 = 0;
            for (int i4 = 0; i4 < this.f83716m.f83693h.getItemCount(); i4++) {
                int itemViewType = this.f83716m.f83693h.getItemViewType(i4);
                if (itemViewType == 0 || itemViewType == 1) {
                    i3++;
                }
            }
            return i3;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(ViewHolder viewHolder, int i3) {
            int itemViewType = getItemViewType(i3);
            if (itemViewType != 0) {
                if (itemViewType != 1) {
                    if (itemViewType != 2) {
                        return;
                    }
                    NavigationMenuSeparatorItem navigationMenuSeparatorItem = (NavigationMenuSeparatorItem) this.f83713j.get(i3);
                    viewHolder.itemView.setPadding(this.f83716m.f83707v, navigationMenuSeparatorItem.m76966b(), this.f83716m.f83708w, navigationMenuSeparatorItem.m76965a());
                    return;
                }
                TextView textView = (TextView) viewHolder.itemView;
                textView.setText(((NavigationMenuTextItem) this.f83713j.get(i3)).m76967a().getTitle());
                TextViewCompat.m28767o(textView, this.f83716m.f83695j);
                textView.setPadding(this.f83716m.f83709x, textView.getPaddingTop(), this.f83716m.f83710y, textView.getPaddingBottom());
                ColorStateList colorStateList = this.f83716m.f83696k;
                if (colorStateList != null) {
                    textView.setTextColor(colorStateList);
                }
                m76954s(textView, i3, true);
                return;
            }
            NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) viewHolder.itemView;
            navigationMenuItemView.setIconTintList(this.f83716m.f83700o);
            navigationMenuItemView.setTextAppearance(this.f83716m.f83697l);
            ColorStateList colorStateList2 = this.f83716m.f83699n;
            if (colorStateList2 != null) {
                navigationMenuItemView.setTextColor(colorStateList2);
            }
            Drawable drawable = this.f83716m.f83701p;
            ViewCompat.m27861A0(navigationMenuItemView, drawable != null ? drawable.getConstantState().newDrawable() : null);
            RippleDrawable rippleDrawable = this.f83716m.f83702q;
            if (rippleDrawable != null) {
                navigationMenuItemView.setForeground(rippleDrawable.getConstantState().newDrawable());
            }
            NavigationMenuTextItem navigationMenuTextItem = (NavigationMenuTextItem) this.f83713j.get(i3);
            navigationMenuItemView.setNeedsEmptyIcon(navigationMenuTextItem.f83723b);
            NavigationMenuPresenter navigationMenuPresenter = this.f83716m;
            int i4 = navigationMenuPresenter.f83703r;
            int i5 = navigationMenuPresenter.f83704s;
            navigationMenuItemView.setPadding(i4, i5, i4, i5);
            navigationMenuItemView.setIconPadding(this.f83716m.f83705t);
            NavigationMenuPresenter navigationMenuPresenter2 = this.f83716m;
            if (navigationMenuPresenter2.f83711z) {
                navigationMenuItemView.setIconSize(navigationMenuPresenter2.f83706u);
            }
            navigationMenuItemView.setMaxLines(this.f83716m.f83683B);
            navigationMenuItemView.m76913l(navigationMenuTextItem.m76967a(), this.f83716m.f83698m);
            m76954s(navigationMenuItemView, i3, false);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i3) {
            if (i3 == 0) {
                NavigationMenuPresenter navigationMenuPresenter = this.f83716m;
                return new NormalViewHolder(navigationMenuPresenter.f83694i, viewGroup, navigationMenuPresenter.f83687F);
            }
            if (i3 == 1) {
                return new SubheaderViewHolder(this.f83716m.f83694i, viewGroup);
            }
            if (i3 == 2) {
                return new SeparatorViewHolder(this.f83716m.f83694i, viewGroup);
            }
            if (i3 != 3) {
                return null;
            }
            return new HeaderViewHolder(this.f83716m.f83689c);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void onViewRecycled(ViewHolder viewHolder) {
            if (viewHolder instanceof NormalViewHolder) {
                ((NavigationMenuItemView) viewHolder.itemView).m76914m();
            }
        }

        /* JADX INFO: renamed from: r */
        public void m76961r(Bundle bundle) {
            MenuItemImpl menuItemImplM76967a;
            View actionView;
            ParcelableSparseArray parcelableSparseArray;
            MenuItemImpl menuItemImplM76967a2;
            int i3 = bundle.getInt("android:menu:checked", 0);
            if (i3 != 0) {
                this.f83715l = true;
                int size = this.f83713j.size();
                for (int i4 = 0; i4 < size; i4++) {
                    NavigationMenuItem navigationMenuItem = (NavigationMenuItem) this.f83713j.get(i4);
                    if ((navigationMenuItem instanceof NavigationMenuTextItem) && (menuItemImplM76967a2 = ((NavigationMenuTextItem) navigationMenuItem).m76967a()) != null && menuItemImplM76967a2.getItemId() == i3) {
                        m76962t(menuItemImplM76967a2);
                        break;
                    }
                }
                this.f83715l = false;
                m76953q();
            }
            SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:action_views");
            if (sparseParcelableArray != null) {
                int size2 = this.f83713j.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    NavigationMenuItem navigationMenuItem2 = (NavigationMenuItem) this.f83713j.get(i5);
                    if ((navigationMenuItem2 instanceof NavigationMenuTextItem) && (menuItemImplM76967a = ((NavigationMenuTextItem) navigationMenuItem2).m76967a()) != null && (actionView = menuItemImplM76967a.getActionView()) != null && (parcelableSparseArray = (ParcelableSparseArray) sparseParcelableArray.get(menuItemImplM76967a.getItemId())) != null) {
                        actionView.restoreHierarchyState(parcelableSparseArray);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: t */
        public void m76962t(MenuItemImpl menuItemImpl) {
            if (this.f83714k == menuItemImpl || !menuItemImpl.isCheckable()) {
                return;
            }
            MenuItemImpl menuItemImpl2 = this.f83714k;
            if (menuItemImpl2 != null) {
                menuItemImpl2.setChecked(false);
            }
            this.f83714k = menuItemImpl;
            menuItemImpl.setChecked(true);
        }

        /* JADX INFO: renamed from: u */
        public void m76963u(boolean z2) {
            this.f83715l = z2;
        }

        /* JADX INFO: renamed from: v */
        public void m76964v() {
            m76953q();
            notifyDataSetChanged();
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static class NavigationMenuHeaderItem implements NavigationMenuItem {
        NavigationMenuHeaderItem() {
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private interface NavigationMenuItem {
    }

    /* JADX INFO: loaded from: classes.dex */
    private static class NavigationMenuSeparatorItem implements NavigationMenuItem {

        /* JADX INFO: renamed from: a */
        private final int f83720a;

        /* JADX INFO: renamed from: b */
        private final int f83721b;

        public NavigationMenuSeparatorItem(int i3, int i4) {
            this.f83720a = i3;
            this.f83721b = i4;
        }

        /* JADX INFO: renamed from: a */
        public int m76965a() {
            return this.f83721b;
        }

        /* JADX INFO: renamed from: b */
        public int m76966b() {
            return this.f83720a;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static class NavigationMenuTextItem implements NavigationMenuItem {

        /* JADX INFO: renamed from: a */
        private final MenuItemImpl f83722a;

        /* JADX INFO: renamed from: b */
        boolean f83723b;

        NavigationMenuTextItem(MenuItemImpl menuItemImpl) {
            this.f83722a = menuItemImpl;
        }

        /* JADX INFO: renamed from: a */
        public MenuItemImpl m76967a() {
            return this.f83722a;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private class NavigationMenuViewAccessibilityDelegate extends RecyclerViewAccessibilityDelegate {

        /* JADX INFO: renamed from: f */
        final /* synthetic */ NavigationMenuPresenter f83724f;

        @Override // androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate, androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: g */
        public void mo20895g(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.mo20895g(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.m28386r0(AccessibilityNodeInfoCompat.CollectionInfoCompat.m28432a(this.f83724f.f83693h.m76957m(), 1, false));
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static class NormalViewHolder extends ViewHolder {
        public NormalViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup, View.OnClickListener onClickListener) {
            super(layoutInflater.inflate(R.layout.f81484g, viewGroup, false));
            this.itemView.setOnClickListener(onClickListener);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static class SeparatorViewHolder extends ViewHolder {
        public SeparatorViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(R.layout.f81485h, viewGroup, false));
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static class SubheaderViewHolder extends ViewHolder {
        public SubheaderViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(R.layout.f81486i, viewGroup, false));
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static abstract class ViewHolder extends RecyclerView.ViewHolder {
        public ViewHolder(View view) {
            super(view);
        }
    }

    /* JADX INFO: renamed from: S */
    private void m76915S() {
        int i3 = (m76917z() || !this.f83682A) ? 0 : this.f83684C;
        NavigationMenuView navigationMenuView = this.f83688b;
        navigationMenuView.setPadding(0, i3, 0, navigationMenuView.getPaddingBottom());
    }

    /* JADX INFO: renamed from: z */
    private boolean m76917z() {
        return m76940p() > 0;
    }

    /* JADX INFO: renamed from: A */
    public void m76918A(boolean z2) {
        if (this.f83682A != z2) {
            this.f83682A = z2;
            m76915S();
        }
    }

    /* JADX INFO: renamed from: B */
    public void m76919B(MenuItemImpl menuItemImpl) {
        this.f83693h.m76962t(menuItemImpl);
    }

    /* JADX INFO: renamed from: C */
    public void m76920C(int i3) {
        this.f83708w = i3;
        mo1023e(false);
    }

    /* JADX INFO: renamed from: D */
    public void m76921D(int i3) {
        this.f83707v = i3;
        mo1023e(false);
    }

    /* JADX INFO: renamed from: E */
    public void m76922E(Drawable drawable) {
        this.f83701p = drawable;
        mo1023e(false);
    }

    /* JADX INFO: renamed from: F */
    public void m76923F(int i3) {
        this.f83703r = i3;
        mo1023e(false);
    }

    /* JADX INFO: renamed from: G */
    public void m76924G(int i3) {
        this.f83705t = i3;
        mo1023e(false);
    }

    /* JADX INFO: renamed from: H */
    public void m76925H(int i3) {
        if (this.f83706u != i3) {
            this.f83706u = i3;
            this.f83711z = true;
            mo1023e(false);
        }
    }

    /* JADX INFO: renamed from: I */
    public void m76926I(ColorStateList colorStateList) {
        this.f83700o = colorStateList;
        mo1023e(false);
    }

    /* JADX INFO: renamed from: J */
    public void m76927J(int i3) {
        this.f83683B = i3;
        mo1023e(false);
    }

    /* JADX INFO: renamed from: K */
    public void m76928K(int i3) {
        this.f83697l = i3;
        mo1023e(false);
    }

    /* JADX INFO: renamed from: L */
    public void m76929L(boolean z2) {
        this.f83698m = z2;
        mo1023e(false);
    }

    /* JADX INFO: renamed from: M */
    public void m76930M(ColorStateList colorStateList) {
        this.f83699n = colorStateList;
        mo1023e(false);
    }

    /* JADX INFO: renamed from: N */
    public void m76931N(int i3) {
        this.f83704s = i3;
        mo1023e(false);
    }

    /* JADX INFO: renamed from: O */
    public void m76932O(int i3) {
        this.f83686E = i3;
        NavigationMenuView navigationMenuView = this.f83688b;
        if (navigationMenuView != null) {
            navigationMenuView.setOverScrollMode(i3);
        }
    }

    /* JADX INFO: renamed from: P */
    public void m76933P(int i3) {
        this.f83710y = i3;
        mo1023e(false);
    }

    /* JADX INFO: renamed from: Q */
    public void m76934Q(int i3) {
        this.f83709x = i3;
        mo1023e(false);
    }

    /* JADX INFO: renamed from: R */
    public void m76935R(boolean z2) {
        NavigationMenuAdapter navigationMenuAdapter = this.f83693h;
        if (navigationMenuAdapter != null) {
            navigationMenuAdapter.m76963u(z2);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: b */
    public void mo1021b(MenuBuilder menuBuilder, boolean z2) {
        MenuPresenter.Callback callback = this.f83690d;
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
        Bundle bundle = new Bundle();
        if (this.f83688b != null) {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.f83688b.saveHierarchyState(sparseArray);
            bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        }
        NavigationMenuAdapter navigationMenuAdapter = this.f83693h;
        if (navigationMenuAdapter != null) {
            bundle.putBundle("android:menu:adapter", navigationMenuAdapter.m76955k());
        }
        if (this.f83689c != null) {
            SparseArray<Parcelable> sparseArray2 = new SparseArray<>();
            this.f83689c.saveHierarchyState(sparseArray2);
            bundle.putSparseParcelableArray("android:menu:header", sparseArray2);
        }
        return bundle;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: e */
    public void mo1023e(boolean z2) {
        NavigationMenuAdapter navigationMenuAdapter = this.f83693h;
        if (navigationMenuAdapter != null) {
            navigationMenuAdapter.m76964v();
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
        return this.f83692g;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: h */
    public void mo1026h(Context context, MenuBuilder menuBuilder) {
        this.f83694i = LayoutInflater.from(context);
        this.f83691f = menuBuilder;
        this.f83685D = context.getResources().getDimensionPixelOffset(R.dimen.f81365l);
    }

    /* JADX INFO: renamed from: j */
    public void m76936j(WindowInsetsCompat windowInsetsCompat) {
        int iM28197m = windowInsetsCompat.m28197m();
        if (this.f83684C != iM28197m) {
            this.f83684C = iM28197m;
            m76915S();
        }
        NavigationMenuView navigationMenuView = this.f83688b;
        navigationMenuView.setPadding(0, navigationMenuView.getPaddingTop(), 0, windowInsetsCompat.m28194j());
        ViewCompat.m27931j(this.f83689c, windowInsetsCompat);
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: k */
    public void mo1053k(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
            if (sparseParcelableArray != null) {
                this.f83688b.restoreHierarchyState(sparseParcelableArray);
            }
            Bundle bundle2 = bundle.getBundle("android:menu:adapter");
            if (bundle2 != null) {
                this.f83693h.m76961r(bundle2);
            }
            SparseArray<Parcelable> sparseParcelableArray2 = bundle.getSparseParcelableArray("android:menu:header");
            if (sparseParcelableArray2 != null) {
                this.f83689c.restoreHierarchyState(sparseParcelableArray2);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: l */
    public boolean mo1029l(SubMenuBuilder subMenuBuilder) {
        return false;
    }

    /* JADX INFO: renamed from: m */
    public MenuItemImpl m76937m() {
        return this.f83693h.m76956l();
    }

    /* JADX INFO: renamed from: n */
    public int m76938n() {
        return this.f83708w;
    }

    /* JADX INFO: renamed from: o */
    public int m76939o() {
        return this.f83707v;
    }

    /* JADX INFO: renamed from: p */
    public int m76940p() {
        return this.f83689c.getChildCount();
    }

    /* JADX INFO: renamed from: q */
    public Drawable m76941q() {
        return this.f83701p;
    }

    /* JADX INFO: renamed from: r */
    public int m76942r() {
        return this.f83703r;
    }

    /* JADX INFO: renamed from: s */
    public int m76943s() {
        return this.f83705t;
    }

    /* JADX INFO: renamed from: t */
    public int m76944t() {
        return this.f83683B;
    }

    /* JADX INFO: renamed from: u */
    public ColorStateList m76945u() {
        return this.f83699n;
    }

    /* JADX INFO: renamed from: v */
    public ColorStateList m76946v() {
        return this.f83700o;
    }

    /* JADX INFO: renamed from: w */
    public int m76947w() {
        return this.f83704s;
    }

    /* JADX INFO: renamed from: x */
    public int m76948x() {
        return this.f83710y;
    }

    /* JADX INFO: renamed from: y */
    public int m76949y() {
        return this.f83709x;
    }
}
