package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R;
import androidx.appcompat.view.ActionMode;
import androidx.fragment.app.FragmentTransaction;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes13.dex */
public abstract class ActionBar {

    /* JADX INFO: loaded from: classes5.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface DisplayOptions {
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a */
        public int f2126a;

        public LayoutParams(int i3, int i4) {
            super(i3, i4);
            this.f2126a = 8388627;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2126a = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.f2091t);
            this.f2126a = typedArrayObtainStyledAttributes.getInt(R.styleable.f2096u, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2126a = 0;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.f2126a = 0;
            this.f2126a = layoutParams.f2126a;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface NavigationMode {
    }

    public interface OnMenuVisibilityListener {
        /* JADX INFO: renamed from: a */
        void m528a(boolean z2);
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Deprecated
    public interface OnNavigationListener {
        /* JADX INFO: renamed from: a */
        boolean m529a(int i3, long j3);
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Deprecated
    public static abstract class Tab {
        /* JADX INFO: renamed from: a */
        public abstract CharSequence mo530a();

        /* JADX INFO: renamed from: b */
        public abstract View mo531b();

        /* JADX INFO: renamed from: c */
        public abstract Drawable mo532c();

        /* JADX INFO: renamed from: d */
        public abstract int mo533d();

        /* JADX INFO: renamed from: e */
        public abstract CharSequence mo534e();

        /* JADX INFO: renamed from: f */
        public abstract void mo535f();
    }

    /* JADX INFO: loaded from: classes12.dex */
    @Deprecated
    public interface TabListener {
        /* JADX INFO: renamed from: a */
        void m536a(Tab tab, FragmentTransaction fragmentTransaction);

        /* JADX INFO: renamed from: b */
        void m537b(Tab tab, FragmentTransaction fragmentTransaction);

        /* JADX INFO: renamed from: c */
        void m538c(Tab tab, FragmentTransaction fragmentTransaction);
    }

    /* JADX INFO: renamed from: f */
    public boolean mo507f() {
        return false;
    }

    /* JADX INFO: renamed from: g */
    public boolean mo508g() {
        return false;
    }

    /* JADX INFO: renamed from: h */
    public void mo509h(boolean z2) {
    }

    /* JADX INFO: renamed from: i */
    public abstract int mo510i();

    /* JADX INFO: renamed from: j */
    public Context mo511j() {
        return null;
    }

    /* JADX INFO: renamed from: k */
    public boolean mo512k() {
        return false;
    }

    /* JADX INFO: renamed from: l */
    public void mo513l(Configuration configuration) {
    }

    /* JADX INFO: renamed from: m */
    void mo514m() {
    }

    /* JADX INFO: renamed from: n */
    public boolean mo515n(int i3, KeyEvent keyEvent) {
        return false;
    }

    /* JADX INFO: renamed from: o */
    public boolean mo516o(KeyEvent keyEvent) {
        return false;
    }

    /* JADX INFO: renamed from: p */
    public boolean mo517p() {
        return false;
    }

    /* JADX INFO: renamed from: q */
    public void mo518q(boolean z2) {
    }

    /* JADX INFO: renamed from: r */
    public abstract void mo519r(boolean z2);

    /* JADX INFO: renamed from: s */
    public void mo520s(int i3) {
    }

    /* JADX INFO: renamed from: t */
    public void mo521t(int i3) {
    }

    /* JADX INFO: renamed from: u */
    public void mo522u(Drawable drawable) {
    }

    /* JADX INFO: renamed from: v */
    public void mo523v(boolean z2) {
    }

    /* JADX INFO: renamed from: w */
    public void mo524w(boolean z2) {
    }

    /* JADX INFO: renamed from: x */
    public abstract void mo525x(CharSequence charSequence);

    /* JADX INFO: renamed from: y */
    public void mo526y(CharSequence charSequence) {
    }

    /* JADX INFO: renamed from: z */
    public ActionMode mo527z(ActionMode.Callback callback) {
        return null;
    }
}
