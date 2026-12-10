package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.app.LocaleManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.LocaleList;
import android.util.Log;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.VectorEnabledTintResources;
import androidx.collection.ArraySet;
import androidx.core.os.BuildCompat;
import androidx.core.os.LocaleListCompat;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes14.dex */
public abstract class AppCompatDelegate {

    /* JADX INFO: renamed from: b */
    static AppLocalesStorageHelper.SerialExecutor f2260b = new AppLocalesStorageHelper.SerialExecutor(new AppLocalesStorageHelper.ThreadPerTaskExecutor());

    /* JADX INFO: renamed from: c */
    private static int f2261c = -100;

    /* JADX INFO: renamed from: d */
    private static LocaleListCompat f2262d = null;

    /* JADX INFO: renamed from: f */
    private static LocaleListCompat f2263f = null;

    /* JADX INFO: renamed from: g */
    private static Boolean f2264g = null;

    /* JADX INFO: renamed from: h */
    private static boolean f2265h = false;

    /* JADX INFO: renamed from: i */
    private static final ArraySet f2266i = new ArraySet();

    /* JADX INFO: renamed from: j */
    private static final Object f2267j = new Object();

    /* JADX INFO: renamed from: k */
    private static final Object f2268k = new Object();

    /* JADX INFO: loaded from: classes2.dex */
    @RequiresApi
    static class Api24Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static LocaleList m649a(String str) {
            return LocaleList.forLanguageTags(str);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @RequiresApi
    static class Api33Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static LocaleList m650a(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static void m651b(Object obj, LocaleList localeList) {
            ((LocaleManager) obj).setApplicationLocales(localeList);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface NightMode {
    }

    AppCompatDelegate() {
    }

    /* JADX INFO: renamed from: C */
    static boolean m596C(Context context) {
        if (f2264g == null) {
            try {
                Bundle bundle = AppLocalesMetadataHolderService.m791a(context).metaData;
                if (bundle != null) {
                    f2264g = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                f2264g = Boolean.FALSE;
            }
        }
        return f2264g.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public static /* synthetic */ void m598E(Context context) {
        AppLocalesStorageHelper.m795c(context);
        f2265h = true;
    }

    /* JADX INFO: renamed from: N */
    static void m599N(AppCompatDelegate appCompatDelegate) {
        synchronized (f2267j) {
            m600O(appCompatDelegate);
        }
    }

    /* JADX INFO: renamed from: O */
    private static void m600O(AppCompatDelegate appCompatDelegate) {
        synchronized (f2267j) {
            try {
                Iterator it = f2266i.iterator();
                while (it.hasNext()) {
                    AppCompatDelegate appCompatDelegate2 = (AppCompatDelegate) ((WeakReference) it.next()).get();
                    if (appCompatDelegate2 == appCompatDelegate || appCompatDelegate2 == null) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Q */
    public static void m601Q(LocaleListCompat localeListCompat) {
        Objects.requireNonNull(localeListCompat);
        if (BuildCompat.m27410b()) {
            Object objM614v = m614v();
            if (objM614v != null) {
                Api33Impl.m651b(objM614v, Api24Impl.m649a(localeListCompat.m27445h()));
                return;
            }
            return;
        }
        if (localeListCompat.equals(f2262d)) {
            return;
        }
        synchronized (f2267j) {
            f2262d = localeListCompat;
            m609j();
        }
    }

    /* JADX INFO: renamed from: R */
    public static void m602R(boolean z2) {
        VectorEnabledTintResources.m1933c(z2);
    }

    /* JADX INFO: renamed from: V */
    public static void m603V(int i3) {
        if (i3 != -1 && i3 != 0 && i3 != 1 && i3 != 2 && i3 != 3) {
            Log.d("AppCompatDelegate", "setDefaultNightMode() called with an unknown mode");
        } else if (f2261c != i3) {
            f2261c = i3;
            m608i();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: c0 */
    public static void m605c0(final Context context) {
        if (m596C(context)) {
            if (BuildCompat.m27410b()) {
                if (f2265h) {
                    return;
                }
                f2260b.execute(new Runnable() { // from class: androidx.appcompat.app.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        AppCompatDelegate.m598E(context);
                    }
                });
                return;
            }
            synchronized (f2268k) {
                try {
                    LocaleListCompat localeListCompat = f2262d;
                    if (localeListCompat == null) {
                        if (f2263f == null) {
                            f2263f = LocaleListCompat.m27439c(AppLocalesStorageHelper.m794b(context));
                        }
                        if (f2263f.m27443f()) {
                        } else {
                            f2262d = f2263f;
                        }
                    } else if (!localeListCompat.equals(f2263f)) {
                        LocaleListCompat localeListCompat2 = f2262d;
                        f2263f = localeListCompat2;
                        AppLocalesStorageHelper.m793a(context, localeListCompat2.m27445h());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    static void m607e(AppCompatDelegate appCompatDelegate) {
        synchronized (f2267j) {
            m600O(appCompatDelegate);
            f2266i.add(new WeakReference(appCompatDelegate));
        }
    }

    /* JADX INFO: renamed from: i */
    private static void m608i() {
        synchronized (f2267j) {
            try {
                Iterator it = f2266i.iterator();
                while (it.hasNext()) {
                    AppCompatDelegate appCompatDelegate = (AppCompatDelegate) ((WeakReference) it.next()).get();
                    if (appCompatDelegate != null) {
                        appCompatDelegate.mo639h();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    private static void m609j() {
        Iterator it = f2266i.iterator();
        while (it.hasNext()) {
            AppCompatDelegate appCompatDelegate = (AppCompatDelegate) ((WeakReference) it.next()).get();
            if (appCompatDelegate != null) {
                appCompatDelegate.mo638g();
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public static AppCompatDelegate m610n(Activity activity, AppCompatCallback appCompatCallback) {
        return new AppCompatDelegateImpl(activity, appCompatCallback);
    }

    /* JADX INFO: renamed from: o */
    public static AppCompatDelegate m611o(Dialog dialog, AppCompatCallback appCompatCallback) {
        return new AppCompatDelegateImpl(dialog, appCompatCallback);
    }

    /* JADX INFO: renamed from: q */
    public static LocaleListCompat m612q() {
        if (BuildCompat.m27410b()) {
            Object objM614v = m614v();
            if (objM614v != null) {
                return LocaleListCompat.m27441j(Api33Impl.m650a(objM614v));
            }
        } else {
            LocaleListCompat localeListCompat = f2262d;
            if (localeListCompat != null) {
                return localeListCompat;
            }
        }
        return LocaleListCompat.m27440e();
    }

    /* JADX INFO: renamed from: s */
    public static int m613s() {
        return f2261c;
    }

    /* JADX INFO: renamed from: v */
    static Object m614v() {
        Context contextMo644r;
        Iterator it = f2266i.iterator();
        while (it.hasNext()) {
            AppCompatDelegate appCompatDelegate = (AppCompatDelegate) ((WeakReference) it.next()).get();
            if (appCompatDelegate != null && (contextMo644r = appCompatDelegate.mo644r()) != null) {
                return contextMo644r.getSystemService(CommonUrlParts.LOCALE);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: x */
    static LocaleListCompat m615x() {
        return f2262d;
    }

    /* JADX INFO: renamed from: y */
    static LocaleListCompat m616y() {
        return f2263f;
    }

    /* JADX INFO: renamed from: A */
    public abstract void mo617A();

    /* JADX INFO: renamed from: B */
    public abstract void mo618B();

    /* JADX INFO: renamed from: F */
    public abstract void mo619F(Configuration configuration);

    /* JADX INFO: renamed from: G */
    public abstract void mo620G(Bundle bundle);

    /* JADX INFO: renamed from: H */
    public abstract void mo621H();

    /* JADX INFO: renamed from: I */
    public abstract void mo622I(Bundle bundle);

    /* JADX INFO: renamed from: J */
    public abstract void mo623J();

    /* JADX INFO: renamed from: K */
    public abstract void mo624K(Bundle bundle);

    /* JADX INFO: renamed from: L */
    public abstract void mo625L();

    /* JADX INFO: renamed from: M */
    public abstract void mo626M();

    /* JADX INFO: renamed from: P */
    public abstract boolean mo627P(int i3);

    /* JADX INFO: renamed from: S */
    public abstract void mo628S(int i3);

    /* JADX INFO: renamed from: T */
    public abstract void mo629T(View view);

    /* JADX INFO: renamed from: U */
    public abstract void mo630U(View view, ViewGroup.LayoutParams layoutParams);

    /* JADX INFO: renamed from: W */
    public abstract void mo631W(boolean z2);

    /* JADX INFO: renamed from: X */
    public void mo632X(OnBackInvokedDispatcher onBackInvokedDispatcher) {
    }

    /* JADX INFO: renamed from: Y */
    public abstract void mo633Y(Toolbar toolbar);

    /* JADX INFO: renamed from: Z */
    public void mo634Z(int i3) {
    }

    /* JADX INFO: renamed from: a0 */
    public abstract void mo635a0(CharSequence charSequence);

    /* JADX INFO: renamed from: b0 */
    public abstract ActionMode mo636b0(ActionMode.Callback callback);

    /* JADX INFO: renamed from: f */
    public abstract void mo637f(View view, ViewGroup.LayoutParams layoutParams);

    /* JADX INFO: renamed from: g */
    boolean mo638g() {
        return false;
    }

    /* JADX INFO: renamed from: h */
    public abstract boolean mo639h();

    /* JADX INFO: renamed from: k */
    void m640k(final Context context) {
        f2260b.execute(new Runnable() { // from class: androidx.appcompat.app.b
            @Override // java.lang.Runnable
            public final void run() {
                AppCompatDelegate.m605c0(context);
            }
        });
    }

    /* JADX INFO: renamed from: l */
    public void m641l(Context context) {
    }

    /* JADX INFO: renamed from: m */
    public Context mo642m(Context context) {
        m641l(context);
        return context;
    }

    /* JADX INFO: renamed from: p */
    public abstract View mo643p(int i3);

    /* JADX INFO: renamed from: r */
    public Context mo644r() {
        return null;
    }

    /* JADX INFO: renamed from: t */
    public abstract ActionBarDrawerToggle.Delegate mo645t();

    /* JADX INFO: renamed from: u */
    public int mo646u() {
        return -100;
    }

    /* JADX INFO: renamed from: w */
    public abstract MenuInflater mo647w();

    /* JADX INFO: renamed from: z */
    public abstract ActionBar mo648z();
}
