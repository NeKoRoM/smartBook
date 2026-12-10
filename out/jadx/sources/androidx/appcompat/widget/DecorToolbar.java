package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.ViewGroup;
import android.view.Window;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.core.view.ViewPropertyAnimatorCompat;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo
public interface DecorToolbar {
    /* JADX INFO: renamed from: a */
    boolean mo1558a();

    /* JADX INFO: renamed from: b */
    boolean mo1559b();

    /* JADX INFO: renamed from: c */
    boolean mo1560c();

    void collapseActionView();

    /* JADX INFO: renamed from: d */
    boolean mo1561d();

    /* JADX INFO: renamed from: e */
    void mo1562e(Menu menu, MenuPresenter.Callback callback);

    /* JADX INFO: renamed from: f */
    void mo1563f();

    /* JADX INFO: renamed from: g */
    boolean mo1564g();

    Context getContext();

    CharSequence getTitle();

    /* JADX INFO: renamed from: h */
    boolean mo1565h();

    /* JADX INFO: renamed from: i */
    void mo1566i(int i3);

    /* JADX INFO: renamed from: j */
    int mo1567j();

    /* JADX INFO: renamed from: k */
    void mo1568k(int i3);

    /* JADX INFO: renamed from: l */
    void mo1569l();

    /* JADX INFO: renamed from: m */
    void mo1570m(boolean z2);

    /* JADX INFO: renamed from: n */
    void mo1571n();

    /* JADX INFO: renamed from: o */
    int mo1572o();

    /* JADX INFO: renamed from: p */
    void mo1573p();

    /* JADX INFO: renamed from: q */
    void mo1574q(Drawable drawable);

    /* JADX INFO: renamed from: r */
    Menu mo1575r();

    /* JADX INFO: renamed from: s */
    ViewPropertyAnimatorCompat mo1576s(int i3, long j3);

    void setIcon(int i3);

    void setIcon(Drawable drawable);

    void setTitle(CharSequence charSequence);

    void setVisibility(int i3);

    void setWindowCallback(Window.Callback callback);

    void setWindowTitle(CharSequence charSequence);

    /* JADX INFO: renamed from: t */
    ViewGroup mo1577t();

    /* JADX INFO: renamed from: u */
    void mo1578u(boolean z2);

    /* JADX INFO: renamed from: v */
    void mo1579v(ScrollingTabContainerView scrollingTabContainerView);

    /* JADX INFO: renamed from: w */
    void mo1580w(int i3);

    /* JADX INFO: renamed from: x */
    void mo1581x(int i3);

    /* JADX INFO: renamed from: y */
    void mo1582y(MenuPresenter.Callback callback, MenuBuilder.Callback callback2);
}
