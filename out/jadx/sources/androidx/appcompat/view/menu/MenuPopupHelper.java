package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes9.dex */
@RestrictTo
public class MenuPopupHelper implements MenuHelper {

    /* JADX INFO: renamed from: a */
    private final Context f2847a;

    /* JADX INFO: renamed from: b */
    private final MenuBuilder f2848b;

    /* JADX INFO: renamed from: c */
    private final boolean f2849c;

    /* JADX INFO: renamed from: d */
    private final int f2850d;

    /* JADX INFO: renamed from: e */
    private final int f2851e;

    /* JADX INFO: renamed from: f */
    private View f2852f;

    /* JADX INFO: renamed from: g */
    private int f2853g;

    /* JADX INFO: renamed from: h */
    private boolean f2854h;

    /* JADX INFO: renamed from: i */
    private MenuPresenter.Callback f2855i;

    /* JADX INFO: renamed from: j */
    private MenuPopup f2856j;

    /* JADX INFO: renamed from: k */
    private PopupWindow.OnDismissListener f2857k;

    /* JADX INFO: renamed from: l */
    private final PopupWindow.OnDismissListener f2858l;

    /* JADX INFO: loaded from: classes10.dex */
    @RequiresApi
    static class Api17Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m1201a(Display display, Point point) {
            display.getRealSize(point);
        }
    }

    public MenuPopupHelper(Context context, MenuBuilder menuBuilder, View view, boolean z2, int i3) {
        this(context, menuBuilder, view, z2, i3, 0);
    }

    public MenuPopupHelper(Context context, MenuBuilder menuBuilder, View view, boolean z2, int i3, int i4) {
        this.f2853g = 8388611;
        this.f2858l = new PopupWindow.OnDismissListener() { // from class: androidx.appcompat.view.menu.MenuPopupHelper.1
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                MenuPopupHelper.this.mo1192e();
            }
        };
        this.f2847a = context;
        this.f2848b = menuBuilder;
        this.f2852f = view;
        this.f2849c = z2;
        this.f2850d = i3;
        this.f2851e = i4;
    }

    /* JADX INFO: renamed from: a */
    private MenuPopup m1187a() {
        Display defaultDisplay = ((WindowManager) this.f2847a.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        Api17Impl.m1201a(defaultDisplay, point);
        MenuPopup cascadingMenuPopup = Math.min(point.x, point.y) >= this.f2847a.getResources().getDimensionPixelSize(R.dimen.f1711c) ? new CascadingMenuPopup(this.f2847a, this.f2852f, this.f2850d, this.f2851e, this.f2849c) : new StandardMenuPopup(this.f2847a, this.f2848b, this.f2852f, this.f2850d, this.f2851e, this.f2849c);
        cascadingMenuPopup.mo1054m(this.f2848b);
        cascadingMenuPopup.mo1060v(this.f2858l);
        cascadingMenuPopup.mo1056q(this.f2852f);
        cascadingMenuPopup.mo1027i(this.f2855i);
        cascadingMenuPopup.mo1057s(this.f2854h);
        cascadingMenuPopup.mo1058t(this.f2853g);
        return cascadingMenuPopup;
    }

    /* JADX INFO: renamed from: l */
    private void m1188l(int i3, int i4, boolean z2, boolean z3) {
        MenuPopup menuPopupM1190c = m1190c();
        menuPopupM1190c.mo1061w(z3);
        if (z2) {
            if ((GravityCompat.m27752b(this.f2853g, ViewCompat.m27870F(this.f2852f)) & 7) == 5) {
                i3 -= this.f2852f.getWidth();
            }
            menuPopupM1190c.mo1059u(i3);
            menuPopupM1190c.mo1062x(i4);
            int i5 = (int) ((this.f2847a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            menuPopupM1190c.m1186r(new Rect(i3 - i5, i4 - i5, i3 + i5, i4 + i5));
        }
        menuPopupM1190c.show();
    }

    /* JADX INFO: renamed from: b */
    public void m1189b() {
        if (m1191d()) {
            this.f2856j.dismiss();
        }
    }

    /* JADX INFO: renamed from: c */
    public MenuPopup m1190c() {
        if (this.f2856j == null) {
            this.f2856j = m1187a();
        }
        return this.f2856j;
    }

    /* JADX INFO: renamed from: d */
    public boolean m1191d() {
        MenuPopup menuPopup = this.f2856j;
        return menuPopup != null && menuPopup.mo1050a();
    }

    /* JADX INFO: renamed from: e */
    protected void mo1192e() {
        this.f2856j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f2857k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    /* JADX INFO: renamed from: f */
    public void m1193f(View view) {
        this.f2852f = view;
    }

    /* JADX INFO: renamed from: g */
    public void m1194g(boolean z2) {
        this.f2854h = z2;
        MenuPopup menuPopup = this.f2856j;
        if (menuPopup != null) {
            menuPopup.mo1057s(z2);
        }
    }

    /* JADX INFO: renamed from: h */
    public void m1195h(int i3) {
        this.f2853g = i3;
    }

    /* JADX INFO: renamed from: i */
    public void m1196i(PopupWindow.OnDismissListener onDismissListener) {
        this.f2857k = onDismissListener;
    }

    /* JADX INFO: renamed from: j */
    public void m1197j(MenuPresenter.Callback callback) {
        this.f2855i = callback;
        MenuPopup menuPopup = this.f2856j;
        if (menuPopup != null) {
            menuPopup.mo1027i(callback);
        }
    }

    /* JADX INFO: renamed from: k */
    public void m1198k() {
        if (!m1199m()) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    /* JADX INFO: renamed from: m */
    public boolean m1199m() {
        if (m1191d()) {
            return true;
        }
        if (this.f2852f == null) {
            return false;
        }
        m1188l(0, 0, false, false);
        return true;
    }

    /* JADX INFO: renamed from: n */
    public boolean m1200n(int i3, int i4) {
        if (m1191d()) {
            return true;
        }
        if (this.f2852f == null) {
            return false;
        }
        m1188l(i3, i4, true, true);
        return true;
    }
}
