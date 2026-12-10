package androidx.appcompat.view.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.annotation.RestrictTo;
import androidx.core.internal.view.SupportMenu;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo
public class MenuWrapperICS extends BaseMenuWrapper implements Menu {

    /* JADX INFO: renamed from: d */
    private final SupportMenu f2860d;

    public MenuWrapperICS(Context context, SupportMenu supportMenu) {
        super(context);
        if (supportMenu == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.f2860d = supportMenu;
    }

    @Override // android.view.Menu
    public MenuItem add(int i3) {
        return m1038c(this.f2860d.add(i3));
    }

    @Override // android.view.Menu
    public MenuItem add(int i3, int i4, int i5, int i6) {
        return m1038c(this.f2860d.add(i3, i4, i5, i6));
    }

    @Override // android.view.Menu
    public MenuItem add(int i3, int i4, int i5, CharSequence charSequence) {
        return m1038c(this.f2860d.add(i3, i4, i5, charSequence));
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return m1038c(this.f2860d.add(charSequence));
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i3, int i4, int i5, ComponentName componentName, Intent[] intentArr, Intent intent, int i6, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr != null ? new MenuItem[menuItemArr.length] : null;
        int iAddIntentOptions = this.f2860d.addIntentOptions(i3, i4, i5, componentName, intentArr, intent, i6, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i7 = 0; i7 < length; i7++) {
                menuItemArr[i7] = m1038c(menuItemArr2[i7]);
            }
        }
        return iAddIntentOptions;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i3) {
        return m1039d(this.f2860d.addSubMenu(i3));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i3, int i4, int i5, int i6) {
        return m1039d(this.f2860d.addSubMenu(i3, i4, i5, i6));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i3, int i4, int i5, CharSequence charSequence) {
        return m1039d(this.f2860d.addSubMenu(i3, i4, i5, charSequence));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return m1039d(this.f2860d.addSubMenu(charSequence));
    }

    @Override // android.view.Menu
    public void clear() {
        m1040e();
        this.f2860d.clear();
    }

    @Override // android.view.Menu
    public void close() {
        this.f2860d.close();
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i3) {
        return m1038c(this.f2860d.findItem(i3));
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i3) {
        return m1038c(this.f2860d.getItem(i3));
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        return this.f2860d.hasVisibleItems();
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i3, KeyEvent keyEvent) {
        return this.f2860d.isShortcutKey(i3, keyEvent);
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i3, int i4) {
        return this.f2860d.performIdentifierAction(i3, i4);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i3, KeyEvent keyEvent, int i4) {
        return this.f2860d.performShortcut(i3, keyEvent, i4);
    }

    @Override // android.view.Menu
    public void removeGroup(int i3) {
        m1041f(i3);
        this.f2860d.removeGroup(i3);
    }

    @Override // android.view.Menu
    public void removeItem(int i3) {
        m1042g(i3);
        this.f2860d.removeItem(i3);
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i3, boolean z2, boolean z3) {
        this.f2860d.setGroupCheckable(i3, z2, z3);
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i3, boolean z2) {
        this.f2860d.setGroupEnabled(i3, z2);
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i3, boolean z2) {
        this.f2860d.setGroupVisible(i3, z2);
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z2) {
        this.f2860d.setQwertyMode(z2);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f2860d.size();
    }
}
