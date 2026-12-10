package androidx.appcompat.view;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.appcompat.R;

/* JADX INFO: loaded from: classes12.dex */
public class ContextThemeWrapper extends ContextWrapper {

    /* JADX INFO: renamed from: f */
    private static Configuration f2582f;

    /* JADX INFO: renamed from: a */
    private int f2583a;

    /* JADX INFO: renamed from: b */
    private Resources.Theme f2584b;

    /* JADX INFO: renamed from: c */
    private LayoutInflater f2585c;

    /* JADX INFO: renamed from: d */
    private Configuration f2586d;

    /* JADX INFO: renamed from: e */
    private Resources f2587e;

    /* JADX INFO: loaded from: classes5.dex */
    @RequiresApi
    static class Api17Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static Context m976a(ContextThemeWrapper contextThemeWrapper, Configuration configuration) {
            return contextThemeWrapper.createConfigurationContext(configuration);
        }
    }

    public ContextThemeWrapper(Context context, int i3) {
        super(context);
        this.f2583a = i3;
    }

    public ContextThemeWrapper(Context context, Resources.Theme theme) {
        super(context);
        this.f2584b = theme;
    }

    /* JADX INFO: renamed from: b */
    private Resources m970b() {
        if (this.f2587e == null) {
            Configuration configuration = this.f2586d;
            if (configuration == null || (Build.VERSION.SDK_INT >= 26 && m972e(configuration))) {
                this.f2587e = super.getResources();
            } else {
                this.f2587e = Api17Impl.m976a(this, this.f2586d).getResources();
            }
        }
        return this.f2587e;
    }

    /* JADX INFO: renamed from: d */
    private void m971d() {
        boolean z2 = this.f2584b == null;
        if (z2) {
            this.f2584b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f2584b.setTo(theme);
            }
        }
        m975f(this.f2584b, this.f2583a, z2);
    }

    /* JADX INFO: renamed from: e */
    private static boolean m972e(Configuration configuration) {
        if (configuration == null) {
            return true;
        }
        if (f2582f == null) {
            Configuration configuration2 = new Configuration();
            configuration2.fontScale = 0.0f;
            f2582f = configuration2;
        }
        return configuration.equals(f2582f);
    }

    /* JADX INFO: renamed from: a */
    public void m973a(Configuration configuration) {
        if (this.f2587e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f2586d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f2586d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    /* JADX INFO: renamed from: c */
    public int m974c() {
        return this.f2583a;
    }

    /* JADX INFO: renamed from: f */
    protected void m975f(Resources.Theme theme, int i3, boolean z2) {
        theme.applyStyle(i3, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return m970b();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f2585c == null) {
            this.f2585c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f2585c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f2584b;
        if (theme != null) {
            return theme;
        }
        if (this.f2583a == 0) {
            this.f2583a = R.style.f1861e;
        }
        m971d();
        return this.f2584b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i3) {
        if (this.f2583a != i3) {
            this.f2583a = i3;
            m971d();
        }
    }
}
