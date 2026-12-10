package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import androidx.annotation.RestrictTo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes12.dex */
@RestrictTo
public class TintContextWrapper extends ContextWrapper {

    /* JADX INFO: renamed from: c */
    private static final Object f3489c = new Object();

    /* JADX INFO: renamed from: d */
    private static ArrayList f3490d;

    /* JADX INFO: renamed from: a */
    private final Resources f3491a;

    /* JADX INFO: renamed from: b */
    private final Resources.Theme f3492b;

    private TintContextWrapper(Context context) {
        super(context);
        if (!VectorEnabledTintResources.m1934d()) {
            this.f3491a = new TintResources(this, context.getResources());
            this.f3492b = null;
            return;
        }
        VectorEnabledTintResources vectorEnabledTintResources = new VectorEnabledTintResources(this, context.getResources());
        this.f3491a = vectorEnabledTintResources;
        Resources.Theme themeNewTheme = vectorEnabledTintResources.newTheme();
        this.f3492b = themeNewTheme;
        themeNewTheme.setTo(context.getTheme());
    }

    /* JADX INFO: renamed from: a */
    private static boolean m1825a(Context context) {
        if ((context instanceof TintContextWrapper) || (context.getResources() instanceof TintResources) || (context.getResources() instanceof VectorEnabledTintResources)) {
            return false;
        }
        return VectorEnabledTintResources.m1934d();
    }

    /* JADX INFO: renamed from: b */
    public static Context m1826b(Context context) {
        if (!m1825a(context)) {
            return context;
        }
        synchronized (f3489c) {
            try {
                ArrayList arrayList = f3490d;
                if (arrayList == null) {
                    f3490d = new ArrayList();
                } else {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        WeakReference weakReference = (WeakReference) f3490d.get(size);
                        if (weakReference == null || weakReference.get() == null) {
                            f3490d.remove(size);
                        }
                    }
                    for (int size2 = f3490d.size() - 1; size2 >= 0; size2--) {
                        WeakReference weakReference2 = (WeakReference) f3490d.get(size2);
                        TintContextWrapper tintContextWrapper = weakReference2 != null ? (TintContextWrapper) weakReference2.get() : null;
                        if (tintContextWrapper != null && tintContextWrapper.getBaseContext() == context) {
                            return tintContextWrapper;
                        }
                    }
                }
                TintContextWrapper tintContextWrapper2 = new TintContextWrapper(context);
                f3490d.add(new WeakReference(tintContextWrapper2));
                return tintContextWrapper2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.f3491a.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.f3491a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f3492b;
        return theme == null ? super.getTheme() : theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i3) {
        Resources.Theme theme = this.f3492b;
        if (theme == null) {
            super.setTheme(i3);
        } else {
            theme.applyStyle(i3, true);
        }
    }
}
