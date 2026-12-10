package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.RestrictTo;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo
public class SubMenuBuilder extends MenuBuilder implements SubMenu {

    /* JADX INFO: renamed from: B */
    private MenuBuilder f2884B;

    /* JADX INFO: renamed from: C */
    private MenuItemImpl f2885C;

    public SubMenuBuilder(Context context, MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
        super(context);
        this.f2884B = menuBuilder;
        this.f2885C = menuItemImpl;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* JADX INFO: renamed from: F */
    public MenuBuilder mo1098F() {
        return this.f2884B.mo1098F();
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* JADX INFO: renamed from: H */
    public boolean mo1100H() {
        return this.f2884B.mo1100H();
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* JADX INFO: renamed from: I */
    public boolean mo1101I() {
        return this.f2884B.mo1101I();
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* JADX INFO: renamed from: J */
    public boolean mo1102J() {
        return this.f2884B.mo1102J();
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* JADX INFO: renamed from: V */
    public void mo1113V(MenuBuilder.Callback callback) {
        this.f2884B.mo1113V(callback);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* JADX INFO: renamed from: f */
    public boolean mo1127f(MenuItemImpl menuItemImpl) {
        return this.f2884B.mo1127f(menuItemImpl);
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return this.f2885C;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* JADX INFO: renamed from: h */
    boolean mo1129h(MenuBuilder menuBuilder, MenuItem menuItem) {
        return super.mo1129h(menuBuilder, menuItem) || this.f2884B.mo1129h(menuBuilder, menuItem);
    }

    /* JADX INFO: renamed from: i0 */
    public Menu m1203i0() {
        return this.f2884B;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* JADX INFO: renamed from: m */
    public boolean mo1131m(MenuItemImpl menuItemImpl) {
        return this.f2884B.mo1131m(menuItemImpl);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder, android.view.Menu
    public void setGroupDividerEnabled(boolean z2) {
        this.f2884B.setGroupDividerEnabled(z2);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i3) {
        return (SubMenu) super.m1116Y(i3);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        return (SubMenu) super.m1117Z(drawable);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i3) {
        return (SubMenu) super.m1120b0(i3);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        return (SubMenu) super.m1122c0(charSequence);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        return (SubMenu) super.m1124d0(view);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i3) {
        this.f2885C.setIcon(i3);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        this.f2885C.setIcon(drawable);
        return this;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder, android.view.Menu
    public void setQwertyMode(boolean z2) {
        this.f2884B.setQwertyMode(z2);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* JADX INFO: renamed from: v */
    public String mo1139v() {
        MenuItemImpl menuItemImpl = this.f2885C;
        int itemId = menuItemImpl != null ? menuItemImpl.getItemId() : 0;
        if (itemId == 0) {
            return null;
        }
        return super.mo1139v() + StringUtils.PROCESS_POSTFIX_DELIMITER + itemId;
    }
}
