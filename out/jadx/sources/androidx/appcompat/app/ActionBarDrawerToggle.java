package androidx.appcompat.app;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;

/* JADX INFO: loaded from: classes3.dex */
public class ActionBarDrawerToggle implements DrawerLayout.DrawerListener {

    /* JADX INFO: renamed from: a */
    private final Delegate f2127a;

    /* JADX INFO: renamed from: b */
    private final DrawerLayout f2128b;

    /* JADX INFO: renamed from: c */
    private DrawerArrowDrawable f2129c;

    /* JADX INFO: renamed from: d */
    private boolean f2130d;

    /* JADX INFO: renamed from: e */
    boolean f2131e;

    /* JADX INFO: renamed from: f */
    private final int f2132f;

    /* JADX INFO: renamed from: g */
    private final int f2133g;

    /* JADX INFO: renamed from: h */
    View.OnClickListener f2134h;

    /* JADX INFO: renamed from: androidx.appcompat.app.ActionBarDrawerToggle$1 */
    /* JADX INFO: loaded from: classes14.dex */
    class ViewOnClickListenerC03591 implements View.OnClickListener {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ActionBarDrawerToggle f2135b;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ActionBarDrawerToggle actionBarDrawerToggle = this.f2135b;
            if (actionBarDrawerToggle.f2131e) {
                actionBarDrawerToggle.m545g();
                return;
            }
            View.OnClickListener onClickListener = actionBarDrawerToggle.f2134h;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    public interface Delegate {
        /* JADX INFO: renamed from: a */
        void mo546a(Drawable drawable, int i3);

        /* JADX INFO: renamed from: b */
        void mo547b(int i3);
    }

    /* JADX INFO: loaded from: classes9.dex */
    public interface DelegateProvider {
    }

    /* JADX INFO: loaded from: classes10.dex */
    private static class FrameworkActionBarDelegate implements Delegate {

        /* JADX INFO: renamed from: a */
        private final Activity f2136a;

        /* JADX INFO: loaded from: classes9.dex */
        @RequiresApi
        static class Api18Impl {
            @DoNotInline
            /* JADX INFO: renamed from: a */
            static void m548a(android.app.ActionBar actionBar, int i3) {
                actionBar.setHomeActionContentDescription(i3);
            }

            @DoNotInline
            /* JADX INFO: renamed from: b */
            static void m549b(android.app.ActionBar actionBar, Drawable drawable) {
                actionBar.setHomeAsUpIndicator(drawable);
            }
        }

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.Delegate
        /* JADX INFO: renamed from: a */
        public void mo546a(Drawable drawable, int i3) {
            android.app.ActionBar actionBar = this.f2136a.getActionBar();
            if (actionBar != null) {
                Api18Impl.m549b(actionBar, drawable);
                Api18Impl.m548a(actionBar, i3);
            }
        }

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.Delegate
        /* JADX INFO: renamed from: b */
        public void mo547b(int i3) {
            android.app.ActionBar actionBar = this.f2136a.getActionBar();
            if (actionBar != null) {
                Api18Impl.m548a(actionBar, i3);
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static class ToolbarCompatDelegate implements Delegate {

        /* JADX INFO: renamed from: a */
        final Toolbar f2137a;

        /* JADX INFO: renamed from: b */
        final CharSequence f2138b;

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.Delegate
        /* JADX INFO: renamed from: a */
        public void mo546a(Drawable drawable, int i3) {
            this.f2137a.setNavigationIcon(drawable);
            mo547b(i3);
        }

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.Delegate
        /* JADX INFO: renamed from: b */
        public void mo547b(int i3) {
            if (i3 == 0) {
                this.f2137a.setNavigationContentDescription(this.f2138b);
            } else {
                this.f2137a.setNavigationContentDescription(i3);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private void m539f(float f3) {
        if (f3 == 1.0f) {
            this.f2129c.m948g(true);
        } else if (f3 == 0.0f) {
            this.f2129c.m948g(false);
        }
        this.f2129c.setProgress(f3);
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
    /* JADX INFO: renamed from: a */
    public void mo540a(View view) {
        m539f(1.0f);
        if (this.f2131e) {
            m544e(this.f2133g);
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
    /* JADX INFO: renamed from: b */
    public void mo541b(View view) {
        m539f(0.0f);
        if (this.f2131e) {
            m544e(this.f2132f);
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
    /* JADX INFO: renamed from: c */
    public void mo542c(int i3) {
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
    /* JADX INFO: renamed from: d */
    public void mo543d(View view, float f3) {
        if (this.f2130d) {
            m539f(Math.min(1.0f, Math.max(0.0f, f3)));
        } else {
            m539f(0.0f);
        }
    }

    /* JADX INFO: renamed from: e */
    void m544e(int i3) {
        this.f2127a.mo547b(i3);
    }

    /* JADX INFO: renamed from: g */
    void m545g() {
        int iM30310q = this.f2128b.m30310q(8388611);
        if (this.f2128b.m30283E(8388611) && iM30310q != 2) {
            this.f2128b.m30298d(8388611);
        } else if (iM30310q != 1) {
            this.f2128b.m30286J(8388611);
        }
    }
}
