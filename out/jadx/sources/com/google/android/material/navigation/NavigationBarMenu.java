package com.google.android.material.navigation;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;

/* JADX INFO: loaded from: classes8.dex */
@RestrictTo
public final class NavigationBarMenu extends MenuBuilder {

    /* JADX INFO: renamed from: B */
    private final Class f83884B;

    /* JADX INFO: renamed from: C */
    private final int f83885C;

    public NavigationBarMenu(Context context, Class cls, int i3) {
        super(context);
        this.f83884B = cls;
        this.f83885C = i3;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* JADX INFO: renamed from: a */
    protected MenuItem mo1118a(int i3, int i4, int i5, CharSequence charSequence) {
        if (size() + 1 <= this.f83885C) {
            m1130h0();
            MenuItem menuItemMo1118a = super.mo1118a(i3, i4, i5, charSequence);
            if (menuItemMo1118a instanceof MenuItemImpl) {
                ((MenuItemImpl) menuItemMo1118a).m1165t(true);
            }
            m1128g0();
            return menuItemMo1118a;
        }
        String simpleName = this.f83884B.getSimpleName();
        throw new IllegalArgumentException("Maximum number of items supported by " + simpleName + " is " + this.f83885C + ". Limit can be checked with " + simpleName + "#getMaxItemCount()");
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder, android.view.Menu
    public SubMenu addSubMenu(int i3, int i4, int i5, CharSequence charSequence) {
        throw new UnsupportedOperationException(this.f83884B.getSimpleName() + " does not support submenus");
    }
}
