package androidx.appcompat.widget;

import android.view.Menu;
import android.view.Window;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.MenuPresenter;

/* JADX INFO: loaded from: classes9.dex */
@RestrictTo
public interface DecorContentParent {
    /* JADX INFO: renamed from: a */
    boolean mo1230a();

    /* JADX INFO: renamed from: b */
    boolean mo1231b();

    /* JADX INFO: renamed from: c */
    boolean mo1232c();

    /* JADX INFO: renamed from: d */
    boolean mo1233d();

    /* JADX INFO: renamed from: e */
    void mo1234e(Menu menu, MenuPresenter.Callback callback);

    /* JADX INFO: renamed from: f */
    void mo1235f();

    /* JADX INFO: renamed from: g */
    boolean mo1236g();

    /* JADX INFO: renamed from: k */
    void mo1240k(int i3);

    /* JADX INFO: renamed from: m */
    void mo1242m();

    void setWindowCallback(Window.Callback callback);

    void setWindowTitle(CharSequence charSequence);
}
