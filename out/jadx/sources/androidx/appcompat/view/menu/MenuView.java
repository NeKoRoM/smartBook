package androidx.appcompat.view.menu;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo
public interface MenuView {

    /* JADX INFO: loaded from: classes3.dex */
    public interface ItemView {
        /* JADX INFO: renamed from: g */
        boolean mo1015g();

        MenuItemImpl getItemData();

        /* JADX INFO: renamed from: k */
        void mo1016k(MenuItemImpl menuItemImpl, int i3);
    }

    /* JADX INFO: renamed from: d */
    void mo1066d(MenuBuilder menuBuilder);
}
