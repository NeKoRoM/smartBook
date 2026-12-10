package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.R;
import androidx.appcompat.app.AlertDialog;

/* JADX INFO: loaded from: classes4.dex */
class MenuDialogHelper implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, MenuPresenter.Callback {

    /* JADX INFO: renamed from: b */
    private MenuBuilder f2799b;

    /* JADX INFO: renamed from: c */
    private AlertDialog f2800c;

    /* JADX INFO: renamed from: d */
    ListMenuPresenter f2801d;

    /* JADX INFO: renamed from: f */
    private MenuPresenter.Callback f2802f;

    public MenuDialogHelper(MenuBuilder menuBuilder) {
        this.f2799b = menuBuilder;
    }

    /* JADX INFO: renamed from: a */
    public void m1144a() {
        AlertDialog alertDialog = this.f2800c;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
    /* JADX INFO: renamed from: b */
    public void mo727b(MenuBuilder menuBuilder, boolean z2) {
        if (z2 || menuBuilder == this.f2799b) {
            m1144a();
        }
        MenuPresenter.Callback callback = this.f2802f;
        if (callback != null) {
            callback.mo727b(menuBuilder, z2);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
    /* JADX INFO: renamed from: c */
    public boolean mo728c(MenuBuilder menuBuilder) {
        MenuPresenter.Callback callback = this.f2802f;
        if (callback != null) {
            return callback.mo728c(menuBuilder);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public void m1145d(IBinder iBinder) {
        MenuBuilder menuBuilder = this.f2799b;
        AlertDialog.Builder builder = new AlertDialog.Builder(menuBuilder.m1140w());
        ListMenuPresenter listMenuPresenter = new ListMenuPresenter(builder.getContext(), R.layout.f1828l);
        this.f2801d = listMenuPresenter;
        listMenuPresenter.mo1027i(this);
        this.f2799b.m1119b(this.f2801d);
        builder.mo583a(this.f2801d.m1074a(), this);
        View viewM1094A = menuBuilder.m1094A();
        if (viewM1094A != null) {
            builder.mo584b(viewM1094A);
        } else {
            builder.mo585c(menuBuilder.m1142y()).setTitle(menuBuilder.m1143z());
        }
        builder.mo589g(this);
        AlertDialog alertDialogCreate = builder.create();
        this.f2800c = alertDialogCreate;
        alertDialogCreate.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.f2800c.getWindow().getAttributes();
        attributes.type = 1003;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= 131072;
        this.f2800c.show();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i3) {
        this.f2799b.m1106N((MenuItemImpl) this.f2801d.m1074a().getItem(i3), 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f2801d.mo1021b(this.f2799b, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i3, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        if (i3 == 82 || i3 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f2800c.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f2800c.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.f2799b.m1125e(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f2799b.performShortcut(i3, keyEvent, 0);
    }
}
