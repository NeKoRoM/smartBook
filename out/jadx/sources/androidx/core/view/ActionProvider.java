package androidx.core.view;

import android.content.Context;
import android.util.Log;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes12.dex */
public abstract class ActionProvider {

    /* JADX INFO: renamed from: a */
    private final Context f35909a;

    /* JADX INFO: renamed from: b */
    private SubUiVisibilityListener f35910b;

    /* JADX INFO: renamed from: c */
    private VisibilityListener f35911c;

    /* JADX INFO: loaded from: classes13.dex */
    @RestrictTo
    public interface SubUiVisibilityListener {
        /* JADX INFO: renamed from: a */
        void mo1270a(boolean z2);
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface VisibilityListener {
        void onActionProviderVisibilityChanged(boolean z2);
    }

    public ActionProvider(Context context) {
        this.f35909a = context;
    }

    /* JADX INFO: renamed from: a */
    public boolean mo1173a() {
        return false;
    }

    /* JADX INFO: renamed from: b */
    public boolean mo1177b() {
        return true;
    }

    /* JADX INFO: renamed from: c */
    public abstract View mo1174c();

    /* JADX INFO: renamed from: d */
    public View mo1178d(MenuItem menuItem) {
        return mo1174c();
    }

    /* JADX INFO: renamed from: e */
    public boolean mo1175e() {
        return false;
    }

    /* JADX INFO: renamed from: f */
    public void mo1176f(SubMenu subMenu) {
    }

    /* JADX INFO: renamed from: g */
    public boolean mo1179g() {
        return false;
    }

    /* JADX INFO: renamed from: h */
    public void m27697h() {
        this.f35911c = null;
        this.f35910b = null;
    }

    /* JADX INFO: renamed from: i */
    public void m27698i(SubUiVisibilityListener subUiVisibilityListener) {
        this.f35910b = subUiVisibilityListener;
    }

    /* JADX INFO: renamed from: j */
    public void mo1180j(VisibilityListener visibilityListener) {
        if (this.f35911c != null && visibilityListener != null) {
            Log.w("ActionProvider(support)", "setVisibilityListener: Setting a new ActionProvider.VisibilityListener when one is already set. Are you reusing this " + getClass().getSimpleName() + " instance while it is still in use somewhere else?");
        }
        this.f35911c = visibilityListener;
    }

    /* JADX INFO: renamed from: k */
    public void m27699k(boolean z2) {
        SubUiVisibilityListener subUiVisibilityListener = this.f35910b;
        if (subUiVisibilityListener != null) {
            subUiVisibilityListener.mo1270a(z2);
        }
    }
}
