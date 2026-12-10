package androidx.appcompat.view;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ActionMode {

    /* JADX INFO: renamed from: b */
    private Object f2580b;

    /* JADX INFO: renamed from: c */
    private boolean f2581c;

    /* JADX INFO: loaded from: classes10.dex */
    public interface Callback {
        /* JADX INFO: renamed from: a */
        boolean mo729a(ActionMode actionMode, Menu menu);

        /* JADX INFO: renamed from: b */
        boolean mo730b(ActionMode actionMode, MenuItem menuItem);

        /* JADX INFO: renamed from: c */
        boolean mo731c(ActionMode actionMode, Menu menu);

        /* JADX INFO: renamed from: d */
        void mo732d(ActionMode actionMode);
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo845c();

    /* JADX INFO: renamed from: d */
    public abstract View mo846d();

    /* JADX INFO: renamed from: e */
    public abstract Menu mo847e();

    /* JADX INFO: renamed from: f */
    public abstract MenuInflater mo848f();

    /* JADX INFO: renamed from: g */
    public abstract CharSequence mo849g();

    /* JADX INFO: renamed from: h */
    public Object m965h() {
        return this.f2580b;
    }

    /* JADX INFO: renamed from: i */
    public abstract CharSequence mo850i();

    /* JADX INFO: renamed from: j */
    public boolean m966j() {
        return this.f2581c;
    }

    /* JADX INFO: renamed from: k */
    public abstract void mo851k();

    /* JADX INFO: renamed from: l */
    public boolean mo852l() {
        return false;
    }

    /* JADX INFO: renamed from: m */
    public abstract void mo853m(View view);

    /* JADX INFO: renamed from: n */
    public abstract void mo854n(int i3);

    /* JADX INFO: renamed from: o */
    public abstract void mo855o(CharSequence charSequence);

    /* JADX INFO: renamed from: p */
    public void m967p(Object obj) {
        this.f2580b = obj;
    }

    /* JADX INFO: renamed from: q */
    public abstract void mo856q(int i3);

    /* JADX INFO: renamed from: r */
    public abstract void mo857r(CharSequence charSequence);

    /* JADX INFO: renamed from: s */
    public void mo858s(boolean z2) {
        this.f2581c = z2;
    }
}
