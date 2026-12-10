package androidx.appcompat.widget;

import android.content.Context;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.PopupWindow;
import androidx.appcompat.R;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPopupHelper;
import androidx.appcompat.view.menu.ShowableListMenu;

/* JADX INFO: loaded from: classes6.dex */
public class PopupMenu {

    /* JADX INFO: renamed from: a */
    private final Context f3324a;

    /* JADX INFO: renamed from: b */
    private final MenuBuilder f3325b;

    /* JADX INFO: renamed from: c */
    private final View f3326c;

    /* JADX INFO: renamed from: d */
    final MenuPopupHelper f3327d;

    /* JADX INFO: renamed from: e */
    OnMenuItemClickListener f3328e;

    /* JADX INFO: renamed from: f */
    OnDismissListener f3329f;

    /* JADX INFO: renamed from: androidx.appcompat.widget.PopupMenu$3 */
    /* JADX INFO: loaded from: classes13.dex */
    class C04403 extends ForwardingListener {

        /* JADX INFO: renamed from: l */
        final /* synthetic */ PopupMenu f3332l;

        @Override // androidx.appcompat.widget.ForwardingListener
        /* JADX INFO: renamed from: b */
        public ShowableListMenu mo1018b() {
            return this.f3332l.f3327d.m1190c();
        }

        @Override // androidx.appcompat.widget.ForwardingListener
        /* JADX INFO: renamed from: c */
        protected boolean mo1019c() {
            this.f3332l.m1673c();
            return true;
        }

        @Override // androidx.appcompat.widget.ForwardingListener
        /* JADX INFO: renamed from: d */
        protected boolean mo1271d() {
            this.f3332l.m1671a();
            return true;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public interface OnDismissListener {
        /* JADX INFO: renamed from: a */
        void m1674a(PopupMenu popupMenu);
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface OnMenuItemClickListener {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public PopupMenu(Context context, View view, int i3) {
        this(context, view, i3, R.attr.f1664J, 0);
    }

    public PopupMenu(Context context, View view, int i3, int i4, int i5) {
        this.f3324a = context;
        this.f3326c = view;
        MenuBuilder menuBuilder = new MenuBuilder(context);
        this.f3325b = menuBuilder;
        menuBuilder.mo1113V(new MenuBuilder.Callback() { // from class: androidx.appcompat.widget.PopupMenu.1
            @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
            /* JADX INFO: renamed from: a */
            public boolean mo699a(MenuBuilder menuBuilder2, MenuItem menuItem) {
                OnMenuItemClickListener onMenuItemClickListener = PopupMenu.this.f3328e;
                if (onMenuItemClickListener != null) {
                    return onMenuItemClickListener.onMenuItemClick(menuItem);
                }
                return false;
            }

            @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
            /* JADX INFO: renamed from: b */
            public void mo700b(MenuBuilder menuBuilder2) {
            }
        });
        MenuPopupHelper menuPopupHelper = new MenuPopupHelper(context, menuBuilder, view, false, i4, i5);
        this.f3327d = menuPopupHelper;
        menuPopupHelper.m1195h(i3);
        menuPopupHelper.m1196i(new PopupWindow.OnDismissListener() { // from class: androidx.appcompat.widget.PopupMenu.2
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                PopupMenu popupMenu = PopupMenu.this;
                OnDismissListener onDismissListener = popupMenu.f3329f;
                if (onDismissListener != null) {
                    onDismissListener.m1674a(popupMenu);
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m1671a() {
        this.f3327d.m1189b();
    }

    /* JADX INFO: renamed from: b */
    public Menu m1672b() {
        return this.f3325b;
    }

    /* JADX INFO: renamed from: c */
    public void m1673c() {
        this.f3327d.m1198k();
    }
}
