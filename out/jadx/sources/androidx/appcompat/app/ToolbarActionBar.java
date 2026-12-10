package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.widget.DecorToolbar;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ToolbarWidgetWrapper;
import androidx.core.util.Preconditions;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes11.dex */
class ToolbarActionBar extends ActionBar {

    /* JADX INFO: renamed from: a */
    final DecorToolbar f2401a;

    /* JADX INFO: renamed from: b */
    final Window.Callback f2402b;

    /* JADX INFO: renamed from: c */
    final AppCompatDelegateImpl.ActionBarMenuCallback f2403c;

    /* JADX INFO: renamed from: d */
    boolean f2404d;

    /* JADX INFO: renamed from: e */
    private boolean f2405e;

    /* JADX INFO: renamed from: f */
    private boolean f2406f;

    /* JADX INFO: renamed from: g */
    private ArrayList f2407g = new ArrayList();

    /* JADX INFO: renamed from: h */
    private final Runnable f2408h = new Runnable() { // from class: androidx.appcompat.app.ToolbarActionBar.1
        @Override // java.lang.Runnable
        public void run() {
            ToolbarActionBar.this.m812B();
        }
    };

    /* JADX INFO: renamed from: i */
    private final Toolbar.OnMenuItemClickListener f2409i;

    private final class ActionMenuPresenterCallback implements MenuPresenter.Callback {

        /* JADX INFO: renamed from: b */
        private boolean f2412b;

        ActionMenuPresenterCallback() {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        /* JADX INFO: renamed from: b */
        public void mo727b(MenuBuilder menuBuilder, boolean z2) {
            if (this.f2412b) {
                return;
            }
            this.f2412b = true;
            ToolbarActionBar.this.f2401a.mo1571n();
            ToolbarActionBar.this.f2402b.onPanelClosed(108, menuBuilder);
            this.f2412b = false;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        /* JADX INFO: renamed from: c */
        public boolean mo728c(MenuBuilder menuBuilder) {
            ToolbarActionBar.this.f2402b.onMenuOpened(108, menuBuilder);
            return true;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private final class MenuBuilderCallback implements MenuBuilder.Callback {
        MenuBuilderCallback() {
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        /* JADX INFO: renamed from: a */
        public boolean mo699a(MenuBuilder menuBuilder, MenuItem menuItem) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        /* JADX INFO: renamed from: b */
        public void mo700b(MenuBuilder menuBuilder) {
            if (ToolbarActionBar.this.f2401a.mo1560c()) {
                ToolbarActionBar.this.f2402b.onPanelClosed(108, menuBuilder);
            } else if (ToolbarActionBar.this.f2402b.onPreparePanel(0, null, menuBuilder)) {
                ToolbarActionBar.this.f2402b.onMenuOpened(108, menuBuilder);
            }
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private class ToolbarMenuCallback implements AppCompatDelegateImpl.ActionBarMenuCallback {
        ToolbarMenuCallback() {
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.ActionBarMenuCallback
        /* JADX INFO: renamed from: a */
        public boolean mo726a(int i3) {
            if (i3 != 0) {
                return false;
            }
            ToolbarActionBar toolbarActionBar = ToolbarActionBar.this;
            if (toolbarActionBar.f2404d) {
                return false;
            }
            toolbarActionBar.f2401a.mo1563f();
            ToolbarActionBar.this.f2404d = true;
            return false;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.ActionBarMenuCallback
        public View onCreatePanelView(int i3) {
            if (i3 == 0) {
                return new View(ToolbarActionBar.this.f2401a.getContext());
            }
            return null;
        }
    }

    ToolbarActionBar(Toolbar toolbar, CharSequence charSequence, Window.Callback callback) {
        Toolbar.OnMenuItemClickListener onMenuItemClickListener = new Toolbar.OnMenuItemClickListener() { // from class: androidx.appcompat.app.ToolbarActionBar.2
            @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
            public boolean onMenuItemClick(MenuItem menuItem) {
                return ToolbarActionBar.this.f2402b.onMenuItemSelected(0, menuItem);
            }
        };
        this.f2409i = onMenuItemClickListener;
        Preconditions.m27670h(toolbar);
        ToolbarWidgetWrapper toolbarWidgetWrapper = new ToolbarWidgetWrapper(toolbar, false);
        this.f2401a = toolbarWidgetWrapper;
        this.f2402b = (Window.Callback) Preconditions.m27670h(callback);
        toolbarWidgetWrapper.setWindowCallback(callback);
        toolbar.setOnMenuItemClickListener(onMenuItemClickListener);
        toolbarWidgetWrapper.setWindowTitle(charSequence);
        this.f2403c = new ToolbarMenuCallback();
    }

    /* JADX INFO: renamed from: A */
    private Menu m811A() {
        if (!this.f2405e) {
            this.f2401a.mo1582y(new ActionMenuPresenterCallback(), new MenuBuilderCallback());
            this.f2405e = true;
        }
        return this.f2401a.mo1575r();
    }

    /* JADX INFO: renamed from: B */
    void m812B() {
        Menu menuM811A = m811A();
        MenuBuilder menuBuilder = menuM811A instanceof MenuBuilder ? (MenuBuilder) menuM811A : null;
        if (menuBuilder != null) {
            menuBuilder.m1130h0();
        }
        try {
            menuM811A.clear();
            if (!this.f2402b.onCreatePanelMenu(0, menuM811A) || !this.f2402b.onPreparePanel(0, null, menuM811A)) {
                menuM811A.clear();
            }
        } finally {
            if (menuBuilder != null) {
                menuBuilder.m1128g0();
            }
        }
    }

    /* JADX INFO: renamed from: C */
    public void m813C(int i3, int i4) {
        this.f2401a.mo1566i((i3 & i4) | ((~i4) & this.f2401a.mo1572o()));
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: f */
    public boolean mo507f() {
        return this.f2401a.mo1561d();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: g */
    public boolean mo508g() {
        if (!this.f2401a.mo1565h()) {
            return false;
        }
        this.f2401a.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: h */
    public void mo509h(boolean z2) {
        if (z2 == this.f2406f) {
            return;
        }
        this.f2406f = z2;
        int size = this.f2407g.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((ActionBar.OnMenuVisibilityListener) this.f2407g.get(i3)).m528a(z2);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: i */
    public int mo510i() {
        return this.f2401a.mo1572o();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: j */
    public Context mo511j() {
        return this.f2401a.getContext();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: k */
    public boolean mo512k() {
        this.f2401a.mo1577t().removeCallbacks(this.f2408h);
        ViewCompat.m27940n0(this.f2401a.mo1577t(), this.f2408h);
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: l */
    public void mo513l(Configuration configuration) {
        super.mo513l(configuration);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: m */
    void mo514m() {
        this.f2401a.mo1577t().removeCallbacks(this.f2408h);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: n */
    public boolean mo515n(int i3, KeyEvent keyEvent) {
        Menu menuM811A = m811A();
        if (menuM811A == null) {
            return false;
        }
        menuM811A.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuM811A.performShortcut(i3, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: o */
    public boolean mo516o(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            mo517p();
        }
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: p */
    public boolean mo517p() {
        return this.f2401a.mo1559b();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: q */
    public void mo518q(boolean z2) {
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: r */
    public void mo519r(boolean z2) {
        m813C(z2 ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: s */
    public void mo520s(int i3) {
        this.f2401a.mo1568k(i3);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: t */
    public void mo521t(int i3) {
        this.f2401a.mo1581x(i3);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: u */
    public void mo522u(Drawable drawable) {
        this.f2401a.mo1574q(drawable);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: v */
    public void mo523v(boolean z2) {
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: w */
    public void mo524w(boolean z2) {
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: x */
    public void mo525x(CharSequence charSequence) {
        this.f2401a.setTitle(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: y */
    public void mo526y(CharSequence charSequence) {
        this.f2401a.setWindowTitle(charSequence);
    }
}
