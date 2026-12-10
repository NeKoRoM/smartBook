package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.collection.SimpleArrayMap;
import androidx.core.internal.view.SupportMenuItem;
import androidx.core.internal.view.SupportSubMenu;

/* JADX INFO: loaded from: classes11.dex */
abstract class BaseMenuWrapper {

    /* JADX INFO: renamed from: a */
    final Context f2694a;

    /* JADX INFO: renamed from: b */
    private SimpleArrayMap f2695b;

    /* JADX INFO: renamed from: c */
    private SimpleArrayMap f2696c;

    BaseMenuWrapper(Context context) {
        this.f2694a = context;
    }

    /* JADX INFO: renamed from: c */
    final MenuItem m1038c(MenuItem menuItem) {
        if (!(menuItem instanceof SupportMenuItem)) {
            return menuItem;
        }
        SupportMenuItem supportMenuItem = (SupportMenuItem) menuItem;
        if (this.f2695b == null) {
            this.f2695b = new SimpleArrayMap();
        }
        MenuItem menuItem2 = (MenuItem) this.f2695b.get(supportMenuItem);
        if (menuItem2 != null) {
            return menuItem2;
        }
        MenuItemWrapperICS menuItemWrapperICS = new MenuItemWrapperICS(this.f2694a, supportMenuItem);
        this.f2695b.put(supportMenuItem, menuItemWrapperICS);
        return menuItemWrapperICS;
    }

    /* JADX INFO: renamed from: d */
    final SubMenu m1039d(SubMenu subMenu) {
        if (!(subMenu instanceof SupportSubMenu)) {
            return subMenu;
        }
        SupportSubMenu supportSubMenu = (SupportSubMenu) subMenu;
        if (this.f2696c == null) {
            this.f2696c = new SimpleArrayMap();
        }
        SubMenu subMenu2 = (SubMenu) this.f2696c.get(supportSubMenu);
        if (subMenu2 != null) {
            return subMenu2;
        }
        SubMenuWrapperICS subMenuWrapperICS = new SubMenuWrapperICS(this.f2694a, supportSubMenu);
        this.f2696c.put(supportSubMenu, subMenuWrapperICS);
        return subMenuWrapperICS;
    }

    /* JADX INFO: renamed from: e */
    final void m1040e() {
        SimpleArrayMap simpleArrayMap = this.f2695b;
        if (simpleArrayMap != null) {
            simpleArrayMap.clear();
        }
        SimpleArrayMap simpleArrayMap2 = this.f2696c;
        if (simpleArrayMap2 != null) {
            simpleArrayMap2.clear();
        }
    }

    /* JADX INFO: renamed from: f */
    final void m1041f(int i3) {
        if (this.f2695b == null) {
            return;
        }
        int i4 = 0;
        while (i4 < this.f2695b.getSize()) {
            if (((SupportMenuItem) this.f2695b.m2629g(i4)).getGroupId() == i3) {
                this.f2695b.m2631i(i4);
                i4--;
            }
            i4++;
        }
    }

    /* JADX INFO: renamed from: g */
    final void m1042g(int i3) {
        if (this.f2695b == null) {
            return;
        }
        for (int i4 = 0; i4 < this.f2695b.getSize(); i4++) {
            if (((SupportMenuItem) this.f2695b.m2629g(i4)).getItemId() == i3) {
                this.f2695b.m2631i(i4);
                return;
            }
        }
    }
}
