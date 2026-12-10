package androidx.appcompat.view;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes10.dex */
@RestrictTo
public class StandaloneActionMode extends ActionMode implements MenuBuilder.Callback {

    /* JADX INFO: renamed from: d */
    private Context f2588d;

    /* JADX INFO: renamed from: f */
    private ActionBarContextView f2589f;

    /* JADX INFO: renamed from: g */
    private ActionMode.Callback f2590g;

    /* JADX INFO: renamed from: h */
    private WeakReference f2591h;

    /* JADX INFO: renamed from: i */
    private boolean f2592i;

    /* JADX INFO: renamed from: j */
    private boolean f2593j;

    /* JADX INFO: renamed from: k */
    private MenuBuilder f2594k;

    public StandaloneActionMode(Context context, ActionBarContextView actionBarContextView, ActionMode.Callback callback, boolean z2) {
        this.f2588d = context;
        this.f2589f = actionBarContextView;
        this.f2590g = callback;
        MenuBuilder menuBuilderM1114W = new MenuBuilder(actionBarContextView.getContext()).m1114W(1);
        this.f2594k = menuBuilderM1114W;
        menuBuilderM1114W.mo1113V(this);
        this.f2593j = z2;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
    /* JADX INFO: renamed from: a */
    public boolean mo699a(MenuBuilder menuBuilder, MenuItem menuItem) {
        return this.f2590g.mo730b(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
    /* JADX INFO: renamed from: b */
    public void mo700b(MenuBuilder menuBuilder) {
        mo851k();
        this.f2589f.mo1210g();
    }

    @Override // androidx.appcompat.view.ActionMode
    /* JADX INFO: renamed from: c */
    public void mo845c() {
        if (this.f2592i) {
            return;
        }
        this.f2592i = true;
        this.f2590g.mo732d(this);
    }

    @Override // androidx.appcompat.view.ActionMode
    /* JADX INFO: renamed from: d */
    public View mo846d() {
        WeakReference weakReference = this.f2591h;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // androidx.appcompat.view.ActionMode
    /* JADX INFO: renamed from: e */
    public Menu mo847e() {
        return this.f2594k;
    }

    @Override // androidx.appcompat.view.ActionMode
    /* JADX INFO: renamed from: f */
    public MenuInflater mo848f() {
        return new SupportMenuInflater(this.f2589f.getContext());
    }

    @Override // androidx.appcompat.view.ActionMode
    /* JADX INFO: renamed from: g */
    public CharSequence mo849g() {
        return this.f2589f.getSubtitle();
    }

    @Override // androidx.appcompat.view.ActionMode
    /* JADX INFO: renamed from: i */
    public CharSequence mo850i() {
        return this.f2589f.getTitle();
    }

    @Override // androidx.appcompat.view.ActionMode
    /* JADX INFO: renamed from: k */
    public void mo851k() {
        this.f2590g.mo731c(this, this.f2594k);
    }

    @Override // androidx.appcompat.view.ActionMode
    /* JADX INFO: renamed from: l */
    public boolean mo852l() {
        return this.f2589f.m1220k();
    }

    @Override // androidx.appcompat.view.ActionMode
    /* JADX INFO: renamed from: m */
    public void mo853m(View view) {
        this.f2589f.setCustomView(view);
        this.f2591h = view != null ? new WeakReference(view) : null;
    }

    @Override // androidx.appcompat.view.ActionMode
    /* JADX INFO: renamed from: n */
    public void mo854n(int i3) {
        mo855o(this.f2588d.getString(i3));
    }

    @Override // androidx.appcompat.view.ActionMode
    /* JADX INFO: renamed from: o */
    public void mo855o(CharSequence charSequence) {
        this.f2589f.setSubtitle(charSequence);
    }

    @Override // androidx.appcompat.view.ActionMode
    /* JADX INFO: renamed from: q */
    public void mo856q(int i3) {
        mo857r(this.f2588d.getString(i3));
    }

    @Override // androidx.appcompat.view.ActionMode
    /* JADX INFO: renamed from: r */
    public void mo857r(CharSequence charSequence) {
        this.f2589f.setTitle(charSequence);
    }

    @Override // androidx.appcompat.view.ActionMode
    /* JADX INFO: renamed from: s */
    public void mo858s(boolean z2) {
        super.mo858s(z2);
        this.f2589f.setTitleOptional(z2);
    }
}
