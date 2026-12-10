package androidx.appcompat.view.menu;

import android.content.Context;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes14.dex */
@RestrictTo
public interface MenuPresenter {

    /* JADX INFO: loaded from: classes10.dex */
    public interface Callback {
        /* JADX INFO: renamed from: b */
        void mo727b(MenuBuilder menuBuilder, boolean z2);

        /* JADX INFO: renamed from: c */
        boolean mo728c(MenuBuilder menuBuilder);
    }

    /* JADX INFO: renamed from: b */
    void mo1021b(MenuBuilder menuBuilder, boolean z2);

    /* JADX INFO: renamed from: c */
    boolean mo1022c(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl);

    /* JADX INFO: renamed from: d */
    Parcelable mo1051d();

    /* JADX INFO: renamed from: e */
    void mo1023e(boolean z2);

    /* JADX INFO: renamed from: f */
    boolean mo1024f();

    /* JADX INFO: renamed from: g */
    boolean mo1025g(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl);

    int getId();

    /* JADX INFO: renamed from: h */
    void mo1026h(Context context, MenuBuilder menuBuilder);

    /* JADX INFO: renamed from: i */
    void mo1027i(Callback callback);

    /* JADX INFO: renamed from: k */
    void mo1053k(Parcelable parcelable);

    /* JADX INFO: renamed from: l */
    boolean mo1029l(SubMenuBuilder subMenuBuilder);
}
