package androidx.appcompat.view;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.MenuItemWrapperICS;
import androidx.appcompat.view.menu.MenuWrapperICS;
import androidx.collection.SimpleArrayMap;
import androidx.core.internal.view.SupportMenu;
import androidx.core.internal.view.SupportMenuItem;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes14.dex */
@RestrictTo
public class SupportActionModeWrapper extends android.view.ActionMode {

    /* JADX INFO: renamed from: a */
    final Context f2595a;

    /* JADX INFO: renamed from: b */
    final ActionMode f2596b;

    /* JADX INFO: loaded from: classes5.dex */
    @RestrictTo
    public static class CallbackWrapper implements ActionMode.Callback {

        /* JADX INFO: renamed from: a */
        final android.view.ActionMode.Callback f2597a;

        /* JADX INFO: renamed from: b */
        final Context f2598b;

        /* JADX INFO: renamed from: c */
        final ArrayList f2599c = new ArrayList();

        /* JADX INFO: renamed from: d */
        final SimpleArrayMap f2600d = new SimpleArrayMap();

        public CallbackWrapper(Context context, android.view.ActionMode.Callback callback) {
            this.f2598b = context;
            this.f2597a = callback;
        }

        /* JADX INFO: renamed from: f */
        private Menu m977f(Menu menu) {
            Menu menu2 = (Menu) this.f2600d.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            MenuWrapperICS menuWrapperICS = new MenuWrapperICS(this.f2598b, (SupportMenu) menu);
            this.f2600d.put(menu, menuWrapperICS);
            return menuWrapperICS;
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        /* JADX INFO: renamed from: a */
        public boolean mo729a(ActionMode actionMode, Menu menu) {
            return this.f2597a.onCreateActionMode(m978e(actionMode), m977f(menu));
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        /* JADX INFO: renamed from: b */
        public boolean mo730b(ActionMode actionMode, MenuItem menuItem) {
            return this.f2597a.onActionItemClicked(m978e(actionMode), new MenuItemWrapperICS(this.f2598b, (SupportMenuItem) menuItem));
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        /* JADX INFO: renamed from: c */
        public boolean mo731c(ActionMode actionMode, Menu menu) {
            return this.f2597a.onPrepareActionMode(m978e(actionMode), m977f(menu));
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        /* JADX INFO: renamed from: d */
        public void mo732d(ActionMode actionMode) {
            this.f2597a.onDestroyActionMode(m978e(actionMode));
        }

        /* JADX INFO: renamed from: e */
        public android.view.ActionMode m978e(ActionMode actionMode) {
            int size = this.f2599c.size();
            for (int i3 = 0; i3 < size; i3++) {
                SupportActionModeWrapper supportActionModeWrapper = (SupportActionModeWrapper) this.f2599c.get(i3);
                if (supportActionModeWrapper != null && supportActionModeWrapper.f2596b == actionMode) {
                    return supportActionModeWrapper;
                }
            }
            SupportActionModeWrapper supportActionModeWrapper2 = new SupportActionModeWrapper(this.f2598b, actionMode);
            this.f2599c.add(supportActionModeWrapper2);
            return supportActionModeWrapper2;
        }
    }

    public SupportActionModeWrapper(Context context, ActionMode actionMode) {
        this.f2595a = context;
        this.f2596b = actionMode;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f2596b.mo845c();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f2596b.mo846d();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new MenuWrapperICS(this.f2595a, (SupportMenu) this.f2596b.mo847e());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f2596b.mo848f();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f2596b.mo849g();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f2596b.m965h();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f2596b.mo850i();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f2596b.m966j();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f2596b.mo851k();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f2596b.mo852l();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f2596b.mo853m(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i3) {
        this.f2596b.mo854n(i3);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f2596b.mo855o(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f2596b.m967p(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i3) {
        this.f2596b.mo856q(i3);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f2596b.mo857r(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z2) {
        this.f2596b.mo858s(z2);
    }
}
