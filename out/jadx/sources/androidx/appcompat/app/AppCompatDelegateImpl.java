package androidx.appcompat.app;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.view.StandaloneActionMode;
import androidx.appcompat.view.SupportActionModeWrapper;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.appcompat.view.WindowCallbackWrapper;
import androidx.appcompat.view.menu.ListMenuPresenter;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.AppCompatDrawableManager;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.DecorContentParent;
import androidx.appcompat.widget.FitWindowsViewGroup;
import androidx.appcompat.widget.TintTypedArray;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.VectorEnabledTintResources;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.appcompat.widget.ViewUtils;
import androidx.collection.SimpleArrayMap;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NavUtils;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.os.LocaleListCompat;
import androidx.core.util.ObjectsCompat;
import androidx.core.view.KeyEventDispatcher;
import androidx.core.view.LayoutInflaterCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.widget.PopupWindowCompat;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleOwner;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import okio.Segment;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes13.dex */
@RestrictTo
class AppCompatDelegateImpl extends AppCompatDelegate implements MenuBuilder.Callback, LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: l0 */
    private static final SimpleArrayMap f2269l0 = new SimpleArrayMap();

    /* JADX INFO: renamed from: m0 */
    private static final boolean f2270m0 = false;

    /* JADX INFO: renamed from: n0 */
    private static final int[] f2271n0 = {R.attr.windowBackground};

    /* JADX INFO: renamed from: o0 */
    private static final boolean f2272o0 = !"robolectric".equals(Build.FINGERPRINT);

    /* JADX INFO: renamed from: p0 */
    private static final boolean f2273p0 = true;

    /* JADX INFO: renamed from: A */
    ViewPropertyAnimatorCompat f2274A;

    /* JADX INFO: renamed from: B */
    private boolean f2275B;

    /* JADX INFO: renamed from: C */
    private boolean f2276C;

    /* JADX INFO: renamed from: D */
    ViewGroup f2277D;

    /* JADX INFO: renamed from: E */
    private TextView f2278E;

    /* JADX INFO: renamed from: F */
    private View f2279F;

    /* JADX INFO: renamed from: G */
    private boolean f2280G;

    /* JADX INFO: renamed from: H */
    private boolean f2281H;

    /* JADX INFO: renamed from: I */
    boolean f2282I;

    /* JADX INFO: renamed from: J */
    boolean f2283J;

    /* JADX INFO: renamed from: K */
    boolean f2284K;

    /* JADX INFO: renamed from: L */
    boolean f2285L;

    /* JADX INFO: renamed from: M */
    boolean f2286M;

    /* JADX INFO: renamed from: N */
    private boolean f2287N;

    /* JADX INFO: renamed from: O */
    private PanelFeatureState[] f2288O;

    /* JADX INFO: renamed from: P */
    private PanelFeatureState f2289P;

    /* JADX INFO: renamed from: Q */
    private boolean f2290Q;

    /* JADX INFO: renamed from: R */
    private boolean f2291R;

    /* JADX INFO: renamed from: S */
    private boolean f2292S;

    /* JADX INFO: renamed from: T */
    boolean f2293T;

    /* JADX INFO: renamed from: U */
    private Configuration f2294U;

    /* JADX INFO: renamed from: V */
    private int f2295V;

    /* JADX INFO: renamed from: W */
    private int f2296W;

    /* JADX INFO: renamed from: X */
    private int f2297X;

    /* JADX INFO: renamed from: Y */
    private boolean f2298Y;

    /* JADX INFO: renamed from: Z */
    private AutoNightModeManager f2299Z;

    /* JADX INFO: renamed from: a0 */
    private AutoNightModeManager f2300a0;

    /* JADX INFO: renamed from: b0 */
    boolean f2301b0;

    /* JADX INFO: renamed from: c0 */
    int f2302c0;

    /* JADX INFO: renamed from: d0 */
    private final Runnable f2303d0;

    /* JADX INFO: renamed from: e0 */
    private boolean f2304e0;

    /* JADX INFO: renamed from: f0 */
    private Rect f2305f0;

    /* JADX INFO: renamed from: g0 */
    private Rect f2306g0;

    /* JADX INFO: renamed from: h0 */
    private AppCompatViewInflater f2307h0;

    /* JADX INFO: renamed from: i0 */
    private LayoutIncludeDetector f2308i0;

    /* JADX INFO: renamed from: j0 */
    private OnBackInvokedDispatcher f2309j0;

    /* JADX INFO: renamed from: k0 */
    private OnBackInvokedCallback f2310k0;

    /* JADX INFO: renamed from: l */
    final Object f2311l;

    /* JADX INFO: renamed from: m */
    final Context f2312m;

    /* JADX INFO: renamed from: n */
    Window f2313n;

    /* JADX INFO: renamed from: o */
    private AppCompatWindowCallback f2314o;

    /* JADX INFO: renamed from: p */
    final AppCompatCallback f2315p;

    /* JADX INFO: renamed from: q */
    ActionBar f2316q;

    /* JADX INFO: renamed from: r */
    MenuInflater f2317r;

    /* JADX INFO: renamed from: s */
    private CharSequence f2318s;

    /* JADX INFO: renamed from: t */
    private DecorContentParent f2319t;

    /* JADX INFO: renamed from: u */
    private ActionMenuPresenterCallback f2320u;

    /* JADX INFO: renamed from: v */
    private PanelMenuPresenterCallback f2321v;

    /* JADX INFO: renamed from: w */
    ActionMode f2322w;

    /* JADX INFO: renamed from: x */
    ActionBarContextView f2323x;

    /* JADX INFO: renamed from: y */
    PopupWindow f2324y;

    /* JADX INFO: renamed from: z */
    Runnable f2325z;

    /* JADX INFO: renamed from: androidx.appcompat.app.AppCompatDelegateImpl$1 */
    /* JADX INFO: loaded from: classes3.dex */
    class C03711 implements Thread.UncaughtExceptionHandler {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Thread.UncaughtExceptionHandler f2326a;

        /* JADX INFO: renamed from: a */
        private boolean m720a(Throwable th) {
            String message;
            if (!(th instanceof Resources.NotFoundException) || (message = th.getMessage()) == null) {
                return false;
            }
            return message.contains("drawable") || message.contains("Drawable");
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            if (!m720a(th)) {
                this.f2326a.uncaughtException(thread, th);
                return;
            }
            Resources.NotFoundException notFoundException = new Resources.NotFoundException(th.getMessage() + ". If the resource you are trying to use is a vector resource, you may be referencing it in an unsupported way. See AppCompatDelegate.setCompatVectorFromResourcesEnabled() for more info.");
            notFoundException.initCause(th.getCause());
            notFoundException.setStackTrace(th.getStackTrace());
            this.f2326a.uncaughtException(thread, notFoundException);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AppCompatDelegateImpl$4 */
    /* JADX INFO: loaded from: classes2.dex */
    class C03744 implements FitWindowsViewGroup.OnFitSystemWindowsListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AppCompatDelegateImpl f2329a;

        @Override // androidx.appcompat.widget.FitWindowsViewGroup.OnFitSystemWindowsListener
        /* JADX INFO: renamed from: a */
        public void mo722a(Rect rect) {
            rect.top = this.f2329a.m712p1(null, rect);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private class ActionBarDrawableToggleImpl implements ActionBarDrawerToggle.Delegate {
        ActionBarDrawableToggleImpl() {
        }

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.Delegate
        /* JADX INFO: renamed from: a */
        public void mo546a(Drawable drawable, int i3) {
            ActionBar actionBarMo648z = AppCompatDelegateImpl.this.mo648z();
            if (actionBarMo648z != null) {
                actionBarMo648z.mo522u(drawable);
                actionBarMo648z.mo520s(i3);
            }
        }

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.Delegate
        /* JADX INFO: renamed from: b */
        public void mo547b(int i3) {
            ActionBar actionBarMo648z = AppCompatDelegateImpl.this.mo648z();
            if (actionBarMo648z != null) {
                actionBarMo648z.mo520s(i3);
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    interface ActionBarMenuCallback {
        /* JADX INFO: renamed from: a */
        boolean mo726a(int i3);

        View onCreatePanelView(int i3);
    }

    /* JADX INFO: loaded from: classes3.dex */
    private final class ActionMenuPresenterCallback implements MenuPresenter.Callback {
        ActionMenuPresenterCallback() {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        /* JADX INFO: renamed from: b */
        public void mo727b(MenuBuilder menuBuilder, boolean z2) {
            AppCompatDelegateImpl.this.m708k0(menuBuilder);
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        /* JADX INFO: renamed from: c */
        public boolean mo728c(MenuBuilder menuBuilder) {
            Window.Callback callbackM688G0 = AppCompatDelegateImpl.this.m688G0();
            if (callbackM688G0 == null) {
                return true;
            }
            callbackM688G0.onMenuOpened(108, menuBuilder);
            return true;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    class ActionModeCallbackWrapperV9 implements ActionMode.Callback {

        /* JADX INFO: renamed from: a */
        private ActionMode.Callback f2336a;

        public ActionModeCallbackWrapperV9(ActionMode.Callback callback) {
            this.f2336a = callback;
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        /* JADX INFO: renamed from: a */
        public boolean mo729a(ActionMode actionMode, Menu menu) {
            return this.f2336a.mo729a(actionMode, menu);
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        /* JADX INFO: renamed from: b */
        public boolean mo730b(ActionMode actionMode, MenuItem menuItem) {
            return this.f2336a.mo730b(actionMode, menuItem);
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        /* JADX INFO: renamed from: c */
        public boolean mo731c(ActionMode actionMode, Menu menu) {
            ViewCompat.m27950s0(AppCompatDelegateImpl.this.f2277D);
            return this.f2336a.mo731c(actionMode, menu);
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        /* JADX INFO: renamed from: d */
        public void mo732d(ActionMode actionMode) {
            this.f2336a.mo732d(actionMode);
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl.f2324y != null) {
                appCompatDelegateImpl.f2313n.getDecorView().removeCallbacks(AppCompatDelegateImpl.this.f2325z);
            }
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl2.f2323x != null) {
                appCompatDelegateImpl2.m717u0();
                AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl3.f2274A = ViewCompat.m27921e(appCompatDelegateImpl3.f2323x).m28124b(0.0f);
                AppCompatDelegateImpl.this.f2274A.m28129h(new ViewPropertyAnimatorListenerAdapter() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.ActionModeCallbackWrapperV9.1
                    @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
                    /* JADX INFO: renamed from: b */
                    public void mo724b(View view) {
                        AppCompatDelegateImpl.this.f2323x.setVisibility(8);
                        AppCompatDelegateImpl appCompatDelegateImpl4 = AppCompatDelegateImpl.this;
                        PopupWindow popupWindow = appCompatDelegateImpl4.f2324y;
                        if (popupWindow != null) {
                            popupWindow.dismiss();
                        } else if (appCompatDelegateImpl4.f2323x.getParent() instanceof View) {
                            ViewCompat.m27950s0((View) AppCompatDelegateImpl.this.f2323x.getParent());
                        }
                        AppCompatDelegateImpl.this.f2323x.m1221l();
                        AppCompatDelegateImpl.this.f2274A.m28129h(null);
                        AppCompatDelegateImpl appCompatDelegateImpl5 = AppCompatDelegateImpl.this;
                        appCompatDelegateImpl5.f2274A = null;
                        ViewCompat.m27950s0(appCompatDelegateImpl5.f2277D);
                    }
                });
            }
            AppCompatDelegateImpl appCompatDelegateImpl4 = AppCompatDelegateImpl.this;
            AppCompatCallback appCompatCallback = appCompatDelegateImpl4.f2315p;
            if (appCompatCallback != null) {
                appCompatCallback.onSupportActionModeFinished(appCompatDelegateImpl4.f2322w);
            }
            AppCompatDelegateImpl appCompatDelegateImpl5 = AppCompatDelegateImpl.this;
            appCompatDelegateImpl5.f2322w = null;
            ViewCompat.m27950s0(appCompatDelegateImpl5.f2277D);
            AppCompatDelegateImpl.this.m711n1();
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @RequiresApi
    static class Api17Impl {
        /* JADX INFO: renamed from: a */
        static Context m733a(Context context, Configuration configuration) {
            return context.createConfigurationContext(configuration);
        }

        /* JADX INFO: renamed from: b */
        static void m734b(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            int i3 = configuration.densityDpi;
            int i4 = configuration2.densityDpi;
            if (i3 != i4) {
                configuration3.densityDpi = i4;
            }
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static void m735c(Configuration configuration, Locale locale) {
            configuration.setLayoutDirection(locale);
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static void m736d(Configuration configuration, Locale locale) {
            configuration.setLocale(locale);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @RequiresApi
    static class Api21Impl {
        /* JADX INFO: renamed from: a */
        static boolean m737a(PowerManager powerManager) {
            return powerManager.isPowerSaveMode();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static String m738b(Locale locale) {
            return locale.toLanguageTag();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @RequiresApi
    static class Api24Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m739a(@NonNull Configuration configuration, @NonNull Configuration configuration2, @NonNull Configuration configuration3) {
            LocaleList locales = configuration.getLocales();
            LocaleList locales2 = configuration2.getLocales();
            if (locales.equals(locales2)) {
                return;
            }
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static LocaleListCompat m740b(Configuration configuration) {
            return LocaleListCompat.m27439c(configuration.getLocales().toLanguageTags());
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        public static void m741c(LocaleListCompat localeListCompat) {
            LocaleList.setDefault(LocaleList.forLanguageTags(localeListCompat.m27445h()));
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static void m742d(Configuration configuration, LocaleListCompat localeListCompat) {
            configuration.setLocales(LocaleList.forLanguageTags(localeListCompat.m27445h()));
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @RequiresApi
    static class Api26Impl {
        /* JADX INFO: renamed from: a */
        static void m743a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            if ((configuration.colorMode & 3) != (configuration2.colorMode & 3)) {
                configuration3.colorMode |= configuration2.colorMode & 3;
            }
            if ((configuration.colorMode & 12) != (configuration2.colorMode & 12)) {
                configuration3.colorMode |= configuration2.colorMode & 12;
            }
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @RequiresApi
    static class Api33Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static OnBackInvokedDispatcher m744a(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static OnBackInvokedCallback m745b(Object obj, final AppCompatDelegateImpl appCompatDelegateImpl) {
            Objects.requireNonNull(appCompatDelegateImpl);
            OnBackInvokedCallback onBackInvokedCallback = new OnBackInvokedCallback() { // from class: androidx.appcompat.app.p
                @Override // android.window.OnBackInvokedCallback
                public final void onBackInvoked() {
                    appCompatDelegateImpl.m691O0();
                }
            };
            AbstractC0397l.m870a(obj).registerOnBackInvokedCallback(1000000, onBackInvokedCallback);
            return onBackInvokedCallback;
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static void m746c(Object obj, Object obj2) {
            AbstractC0397l.m870a(obj).unregisterOnBackInvokedCallback(AbstractC0396k.m869a(obj2));
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    class AppCompatWindowCallback extends WindowCallbackWrapper {

        /* JADX INFO: renamed from: c */
        private ActionBarMenuCallback f2339c;

        /* JADX INFO: renamed from: d */
        private boolean f2340d;

        /* JADX INFO: renamed from: f */
        private boolean f2341f;

        /* JADX INFO: renamed from: g */
        private boolean f2342g;

        AppCompatWindowCallback(Window.Callback callback) {
            super(callback);
        }

        /* JADX INFO: renamed from: b */
        public boolean m747b(Window.Callback callback, KeyEvent keyEvent) {
            try {
                this.f2341f = true;
                return callback.dispatchKeyEvent(keyEvent);
            } finally {
                this.f2341f = false;
            }
        }

        /* JADX INFO: renamed from: c */
        public void m748c(Window.Callback callback) {
            try {
                this.f2340d = true;
                callback.onContentChanged();
            } finally {
                this.f2340d = false;
            }
        }

        /* JADX INFO: renamed from: d */
        public void m749d(Window.Callback callback, int i3, Menu menu) {
            try {
                this.f2342g = true;
                callback.onPanelClosed(i3, menu);
            } finally {
                this.f2342g = false;
            }
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            if (this.f2341f) {
                return m1000a().dispatchKeyEvent(keyEvent);
            }
            return AppCompatDelegateImpl.this.m715s0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || AppCompatDelegateImpl.this.m693R0(keyEvent.getKeyCode(), keyEvent);
        }

        /* JADX INFO: renamed from: e */
        void m750e(ActionBarMenuCallback actionBarMenuCallback) {
            this.f2339c = actionBarMenuCallback;
        }

        /* JADX INFO: renamed from: f */
        final android.view.ActionMode m751f(android.view.ActionMode.Callback callback) {
            SupportActionModeWrapper.CallbackWrapper callbackWrapper = new SupportActionModeWrapper.CallbackWrapper(AppCompatDelegateImpl.this.f2312m, callback);
            ActionMode actionModeMo636b0 = AppCompatDelegateImpl.this.mo636b0(callbackWrapper);
            if (actionModeMo636b0 != null) {
                return callbackWrapper.m978e(actionModeMo636b0);
            }
            return null;
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public void onContentChanged() {
            if (this.f2340d) {
                m1000a().onContentChanged();
            }
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i3, Menu menu) {
            if (i3 != 0 || (menu instanceof MenuBuilder)) {
                return super.onCreatePanelMenu(i3, menu);
            }
            return false;
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public View onCreatePanelView(int i3) {
            View viewOnCreatePanelView;
            ActionBarMenuCallback actionBarMenuCallback = this.f2339c;
            return (actionBarMenuCallback == null || (viewOnCreatePanelView = actionBarMenuCallback.onCreatePanelView(i3)) == null) ? super.onCreatePanelView(i3) : viewOnCreatePanelView;
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean onMenuOpened(int i3, Menu menu) {
            super.onMenuOpened(i3, menu);
            AppCompatDelegateImpl.this.m695U0(i3);
            return true;
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public void onPanelClosed(int i3, Menu menu) {
            if (this.f2342g) {
                m1000a().onPanelClosed(i3, menu);
            } else {
                super.onPanelClosed(i3, menu);
                AppCompatDelegateImpl.this.m696V0(i3);
            }
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean onPreparePanel(int i3, View view, Menu menu) {
            MenuBuilder menuBuilder = menu instanceof MenuBuilder ? (MenuBuilder) menu : null;
            if (i3 == 0 && menuBuilder == null) {
                return false;
            }
            if (menuBuilder != null) {
                menuBuilder.m1126e0(true);
            }
            ActionBarMenuCallback actionBarMenuCallback = this.f2339c;
            boolean zOnPreparePanel = actionBarMenuCallback != null && actionBarMenuCallback.mo726a(i3);
            if (!zOnPreparePanel) {
                zOnPreparePanel = super.onPreparePanel(i3, view, menu);
            }
            if (menuBuilder != null) {
                menuBuilder.m1126e0(false);
            }
            return zOnPreparePanel;
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List list, Menu menu, int i3) {
            MenuBuilder menuBuilder;
            PanelFeatureState panelFeatureStateM686E0 = AppCompatDelegateImpl.this.m686E0(0, true);
            if (panelFeatureStateM686E0 == null || (menuBuilder = panelFeatureStateM686E0.f2361j) == null) {
                super.onProvideKeyboardShortcuts(list, menu, i3);
            } else {
                super.onProvideKeyboardShortcuts(list, menuBuilder, i3);
            }
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public android.view.ActionMode onWindowStartingActionMode(android.view.ActionMode.Callback callback) {
            if (Build.VERSION.SDK_INT >= 23) {
                return null;
            }
            return AppCompatDelegateImpl.this.m689M0() ? m751f(callback) : super.onWindowStartingActionMode(callback);
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public android.view.ActionMode onWindowStartingActionMode(android.view.ActionMode.Callback callback, int i3) {
            return (AppCompatDelegateImpl.this.m689M0() && i3 == 0) ? m751f(callback) : super.onWindowStartingActionMode(callback, i3);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private class AutoBatteryNightModeManager extends AutoNightModeManager {

        /* JADX INFO: renamed from: c */
        private final PowerManager f2344c;

        AutoBatteryNightModeManager(Context context) {
            super();
            this.f2344c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AutoNightModeManager
        /* JADX INFO: renamed from: b */
        IntentFilter mo752b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AutoNightModeManager
        /* JADX INFO: renamed from: c */
        public int mo753c() {
            return Api21Impl.m737a(this.f2344c) ? 2 : 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AutoNightModeManager
        /* JADX INFO: renamed from: d */
        public void mo754d() {
            AppCompatDelegateImpl.this.mo639h();
        }
    }

    @RestrictTo
    @VisibleForTesting
    abstract class AutoNightModeManager {

        /* JADX INFO: renamed from: a */
        private BroadcastReceiver f2346a;

        AutoNightModeManager() {
        }

        /* JADX INFO: renamed from: a */
        void m755a() {
            BroadcastReceiver broadcastReceiver = this.f2346a;
            if (broadcastReceiver != null) {
                try {
                    AppCompatDelegateImpl.this.f2312m.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f2346a = null;
            }
        }

        /* JADX INFO: renamed from: b */
        abstract IntentFilter mo752b();

        /* JADX INFO: renamed from: c */
        abstract int mo753c();

        /* JADX INFO: renamed from: d */
        abstract void mo754d();

        /* JADX INFO: renamed from: e */
        void m756e() {
            m755a();
            IntentFilter intentFilterMo752b = mo752b();
            if (intentFilterMo752b == null || intentFilterMo752b.countActions() == 0) {
                return;
            }
            if (this.f2346a == null) {
                this.f2346a = new BroadcastReceiver() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.AutoNightModeManager.1
                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context, Intent intent) {
                        AutoNightModeManager.this.mo754d();
                    }
                };
            }
            AppCompatDelegateImpl.this.f2312m.registerReceiver(this.f2346a, intentFilterMo752b);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private class AutoTimeNightModeManager extends AutoNightModeManager {

        /* JADX INFO: renamed from: c */
        private final TwilightManager f2349c;

        AutoTimeNightModeManager(TwilightManager twilightManager) {
            super();
            this.f2349c = twilightManager;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AutoNightModeManager
        /* JADX INFO: renamed from: b */
        IntentFilter mo752b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AutoNightModeManager
        /* JADX INFO: renamed from: c */
        public int mo753c() {
            return this.f2349c.m821d() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AutoNightModeManager
        /* JADX INFO: renamed from: d */
        public void mo754d() {
            AppCompatDelegateImpl.this.mo639h();
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @RequiresApi
    private static class ContextThemeWrapperCompatApi17Impl {
        /* JADX INFO: renamed from: a */
        static void m757a(ContextThemeWrapper contextThemeWrapper, Configuration configuration) {
            contextThemeWrapper.applyOverrideConfiguration(configuration);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    private class ListMenuDecorView extends ContentFrameLayout {
        public ListMenuDecorView(Context context) {
            super(context);
        }

        /* JADX INFO: renamed from: b */
        private boolean m758b(int i3, int i4) {
            return i3 < -5 || i4 < -5 || i3 > getWidth() + 5 || i4 > getHeight() + 5;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return AppCompatDelegateImpl.this.m715s0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !m758b((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            AppCompatDelegateImpl.this.m709m0(0);
            return true;
        }

        @Override // android.view.View
        public void setBackgroundResource(int i3) {
            setBackgroundDrawable(AppCompatResources.m875b(getContext(), i3));
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    protected static final class PanelFeatureState {

        /* JADX INFO: renamed from: a */
        int f2352a;

        /* JADX INFO: renamed from: b */
        int f2353b;

        /* JADX INFO: renamed from: c */
        int f2354c;

        /* JADX INFO: renamed from: d */
        int f2355d;

        /* JADX INFO: renamed from: e */
        int f2356e;

        /* JADX INFO: renamed from: f */
        int f2357f;

        /* JADX INFO: renamed from: g */
        ViewGroup f2358g;

        /* JADX INFO: renamed from: h */
        View f2359h;

        /* JADX INFO: renamed from: i */
        View f2360i;

        /* JADX INFO: renamed from: j */
        MenuBuilder f2361j;

        /* JADX INFO: renamed from: k */
        ListMenuPresenter f2362k;

        /* JADX INFO: renamed from: l */
        Context f2363l;

        /* JADX INFO: renamed from: m */
        boolean f2364m;

        /* JADX INFO: renamed from: n */
        boolean f2365n;

        /* JADX INFO: renamed from: o */
        boolean f2366o;

        /* JADX INFO: renamed from: p */
        public boolean f2367p;

        /* JADX INFO: renamed from: q */
        boolean f2368q = false;

        /* JADX INFO: renamed from: r */
        boolean f2369r;

        /* JADX INFO: renamed from: s */
        Bundle f2370s;

        /* JADX INFO: loaded from: classes12.dex */
        @SuppressLint({"BanParcelableUsage"})
        private static class SavedState implements Parcelable {
            public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.PanelFeatureState.SavedState.1
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public SavedState createFromParcel(Parcel parcel) {
                    return SavedState.m763a(parcel, null);
                }

                @Override // android.os.Parcelable.ClassLoaderCreator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return SavedState.m763a(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public SavedState[] newArray(int i3) {
                    return new SavedState[i3];
                }
            };

            /* JADX INFO: renamed from: b */
            int f2371b;

            /* JADX INFO: renamed from: c */
            boolean f2372c;

            /* JADX INFO: renamed from: d */
            Bundle f2373d;

            SavedState() {
            }

            /* JADX INFO: renamed from: a */
            static SavedState m763a(Parcel parcel, ClassLoader classLoader) {
                SavedState savedState = new SavedState();
                savedState.f2371b = parcel.readInt();
                boolean z2 = parcel.readInt() == 1;
                savedState.f2372c = z2;
                if (z2) {
                    savedState.f2373d = parcel.readBundle(classLoader);
                }
                return savedState;
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i3) {
                parcel.writeInt(this.f2371b);
                parcel.writeInt(this.f2372c ? 1 : 0);
                if (this.f2372c) {
                    parcel.writeBundle(this.f2373d);
                }
            }
        }

        PanelFeatureState(int i3) {
            this.f2352a = i3;
        }

        /* JADX INFO: renamed from: a */
        MenuView m759a(MenuPresenter.Callback callback) {
            if (this.f2361j == null) {
                return null;
            }
            if (this.f2362k == null) {
                ListMenuPresenter listMenuPresenter = new ListMenuPresenter(this.f2363l, androidx.appcompat.R.layout.f1828l);
                this.f2362k = listMenuPresenter;
                listMenuPresenter.mo1027i(callback);
                this.f2361j.m1119b(this.f2362k);
            }
            return this.f2362k.m1075j(this.f2358g);
        }

        /* JADX INFO: renamed from: b */
        public boolean m760b() {
            if (this.f2359h == null) {
                return false;
            }
            return this.f2360i != null || this.f2362k.m1074a().getCount() > 0;
        }

        /* JADX INFO: renamed from: c */
        void m761c(MenuBuilder menuBuilder) {
            ListMenuPresenter listMenuPresenter;
            MenuBuilder menuBuilder2 = this.f2361j;
            if (menuBuilder == menuBuilder2) {
                return;
            }
            if (menuBuilder2 != null) {
                menuBuilder2.m1108Q(this.f2362k);
            }
            this.f2361j = menuBuilder;
            if (menuBuilder == null || (listMenuPresenter = this.f2362k) == null) {
                return;
            }
            menuBuilder.m1119b(listMenuPresenter);
        }

        /* JADX INFO: renamed from: d */
        void m762d(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme themeNewTheme = context.getResources().newTheme();
            themeNewTheme.setTo(context.getTheme());
            themeNewTheme.resolveAttribute(androidx.appcompat.R.attr.f1674a, typedValue, true);
            int i3 = typedValue.resourceId;
            if (i3 != 0) {
                themeNewTheme.applyStyle(i3, true);
            }
            themeNewTheme.resolveAttribute(androidx.appcompat.R.attr.f1663I, typedValue, true);
            int i4 = typedValue.resourceId;
            if (i4 != 0) {
                themeNewTheme.applyStyle(i4, true);
            } else {
                themeNewTheme.applyStyle(androidx.appcompat.R.style.f1859c, true);
            }
            androidx.appcompat.view.ContextThemeWrapper contextThemeWrapper = new androidx.appcompat.view.ContextThemeWrapper(context, 0);
            contextThemeWrapper.getTheme().setTo(themeNewTheme);
            this.f2363l = contextThemeWrapper;
            TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(androidx.appcompat.R.styleable.f1863A0);
            this.f2353b = typedArrayObtainStyledAttributes.getResourceId(androidx.appcompat.R.styleable.f1878D0, 0);
            this.f2357f = typedArrayObtainStyledAttributes.getResourceId(androidx.appcompat.R.styleable.f1873C0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private final class PanelMenuPresenterCallback implements MenuPresenter.Callback {
        PanelMenuPresenterCallback() {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        /* JADX INFO: renamed from: b */
        public void mo727b(MenuBuilder menuBuilder, boolean z2) {
            MenuBuilder menuBuilderMo1098F = menuBuilder.mo1098F();
            boolean z3 = menuBuilderMo1098F != menuBuilder;
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (z3) {
                menuBuilder = menuBuilderMo1098F;
            }
            PanelFeatureState panelFeatureStateM718x0 = appCompatDelegateImpl.m718x0(menuBuilder);
            if (panelFeatureStateM718x0 != null) {
                if (!z3) {
                    AppCompatDelegateImpl.this.m710n0(panelFeatureStateM718x0, z2);
                } else {
                    AppCompatDelegateImpl.this.m707j0(panelFeatureStateM718x0.f2352a, panelFeatureStateM718x0, menuBuilderMo1098F);
                    AppCompatDelegateImpl.this.m710n0(panelFeatureStateM718x0, true);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        /* JADX INFO: renamed from: c */
        public boolean mo728c(MenuBuilder menuBuilder) {
            Window.Callback callbackM688G0;
            if (menuBuilder != menuBuilder.mo1098F()) {
                return true;
            }
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (!appCompatDelegateImpl.f2282I || (callbackM688G0 = appCompatDelegateImpl.m688G0()) == null || AppCompatDelegateImpl.this.f2293T) {
                return true;
            }
            callbackM688G0.onMenuOpened(108, menuBuilder);
            return true;
        }
    }

    AppCompatDelegateImpl(Activity activity, AppCompatCallback appCompatCallback) {
        this(activity, null, appCompatCallback, activity);
    }

    AppCompatDelegateImpl(Dialog dialog, AppCompatCallback appCompatCallback) {
        this(dialog.getContext(), dialog.getWindow(), appCompatCallback, dialog);
    }

    private AppCompatDelegateImpl(Context context, Window window, AppCompatCallback appCompatCallback, Object obj) {
        AppCompatActivity appCompatActivityM674k1;
        this.f2274A = null;
        this.f2275B = true;
        this.f2295V = -100;
        this.f2303d0 = new Runnable() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.2
            @Override // java.lang.Runnable
            public void run() {
                AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
                if ((appCompatDelegateImpl.f2302c0 & 1) != 0) {
                    appCompatDelegateImpl.m716t0(0);
                }
                AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                if ((appCompatDelegateImpl2.f2302c0 & 4096) != 0) {
                    appCompatDelegateImpl2.m716t0(108);
                }
                AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl3.f2301b0 = false;
                appCompatDelegateImpl3.f2302c0 = 0;
            }
        };
        this.f2312m = context;
        this.f2315p = appCompatCallback;
        this.f2311l = obj;
        if (this.f2295V == -100 && (obj instanceof Dialog) && (appCompatActivityM674k1 = m674k1()) != null) {
            this.f2295V = appCompatActivityM674k1.getDelegate().mo646u();
        }
        if (this.f2295V == -100) {
            SimpleArrayMap simpleArrayMap = f2269l0;
            Integer num = (Integer) simpleArrayMap.get(obj.getClass().getName());
            if (num != null) {
                this.f2295V = num.intValue();
                simpleArrayMap.remove(obj.getClass().getName());
            }
        }
        if (window != null) {
            m670g0(window);
        }
        AppCompatDrawableManager.m1359h();
    }

    /* JADX INFO: renamed from: A0 */
    private int m652A0(Context context) {
        int i3;
        if (!this.f2298Y && (this.f2311l instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return 0;
            }
            try {
                int i4 = Build.VERSION.SDK_INT;
                if (i4 >= 29) {
                    i3 = 269221888;
                } else {
                    i3 = i4 >= 24 ? 786432 : 0;
                }
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, this.f2311l.getClass()), i3);
                if (activityInfo != null) {
                    this.f2297X = activityInfo.configChanges;
                }
            } catch (PackageManager.NameNotFoundException e3) {
                Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e3);
                this.f2297X = 0;
            }
        }
        this.f2298Y = true;
        return this.f2297X;
    }

    /* JADX INFO: renamed from: B0 */
    private AutoNightModeManager m653B0(Context context) {
        if (this.f2300a0 == null) {
            this.f2300a0 = new AutoBatteryNightModeManager(context);
        }
        return this.f2300a0;
    }

    /* JADX INFO: renamed from: C0 */
    private AutoNightModeManager m654C0(Context context) {
        if (this.f2299Z == null) {
            this.f2299Z = new AutoTimeNightModeManager(TwilightManager.m816a(context));
        }
        return this.f2299Z;
    }

    /* JADX INFO: renamed from: H0 */
    private void m655H0() {
        m682v0();
        if (this.f2282I && this.f2316q == null) {
            Object obj = this.f2311l;
            if (obj instanceof Activity) {
                this.f2316q = new WindowDecorActionBar((Activity) this.f2311l, this.f2283J);
            } else if (obj instanceof Dialog) {
                this.f2316q = new WindowDecorActionBar((Dialog) this.f2311l);
            }
            ActionBar actionBar = this.f2316q;
            if (actionBar != null) {
                actionBar.mo518q(this.f2304e0);
            }
        }
    }

    /* JADX INFO: renamed from: I0 */
    private boolean m656I0(PanelFeatureState panelFeatureState) {
        View view = panelFeatureState.f2360i;
        if (view != null) {
            panelFeatureState.f2359h = view;
            return true;
        }
        if (panelFeatureState.f2361j == null) {
            return false;
        }
        if (this.f2321v == null) {
            this.f2321v = new PanelMenuPresenterCallback();
        }
        View view2 = (View) panelFeatureState.m759a(this.f2321v);
        panelFeatureState.f2359h = view2;
        return view2 != null;
    }

    /* JADX INFO: renamed from: J0 */
    private boolean m657J0(PanelFeatureState panelFeatureState) {
        panelFeatureState.m762d(m719z0());
        panelFeatureState.f2358g = new ListMenuDecorView(panelFeatureState.f2363l);
        panelFeatureState.f2354c = 81;
        return true;
    }

    /* JADX INFO: renamed from: K0 */
    private boolean m658K0(PanelFeatureState panelFeatureState) {
        Resources.Theme themeNewTheme;
        Context context = this.f2312m;
        int i3 = panelFeatureState.f2352a;
        if ((i3 == 0 || i3 == 108) && this.f2319t != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(androidx.appcompat.R.attr.f1679f, typedValue, true);
            if (typedValue.resourceId != 0) {
                themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(theme);
                themeNewTheme.applyStyle(typedValue.resourceId, true);
                themeNewTheme.resolveAttribute(androidx.appcompat.R.attr.f1680g, typedValue, true);
            } else {
                theme.resolveAttribute(androidx.appcompat.R.attr.f1680g, typedValue, true);
                themeNewTheme = null;
            }
            if (typedValue.resourceId != 0) {
                if (themeNewTheme == null) {
                    themeNewTheme = context.getResources().newTheme();
                    themeNewTheme.setTo(theme);
                }
                themeNewTheme.applyStyle(typedValue.resourceId, true);
            }
            if (themeNewTheme != null) {
                androidx.appcompat.view.ContextThemeWrapper contextThemeWrapper = new androidx.appcompat.view.ContextThemeWrapper(context, 0);
                contextThemeWrapper.getTheme().setTo(themeNewTheme);
                context = contextThemeWrapper;
            }
        }
        MenuBuilder menuBuilder = new MenuBuilder(context);
        menuBuilder.mo1113V(this);
        panelFeatureState.m761c(menuBuilder);
        return true;
    }

    /* JADX INFO: renamed from: L0 */
    private void m659L0(int i3) {
        this.f2302c0 = (1 << i3) | this.f2302c0;
        if (this.f2301b0) {
            return;
        }
        ViewCompat.m27940n0(this.f2313n.getDecorView(), this.f2303d0);
        this.f2301b0 = true;
    }

    /* JADX INFO: renamed from: Q0 */
    private boolean m660Q0(int i3, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        PanelFeatureState panelFeatureStateM686E0 = m686E0(i3, true);
        if (panelFeatureStateM686E0.f2366o) {
            return false;
        }
        return m664a1(panelFeatureStateM686E0, keyEvent);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX INFO: renamed from: T0 */
    private boolean m661T0(int i3, KeyEvent keyEvent) {
        boolean zM664a1;
        DecorContentParent decorContentParent;
        if (this.f2322w != null) {
            return false;
        }
        boolean zMo1233d = true;
        PanelFeatureState panelFeatureStateM686E0 = m686E0(i3, true);
        if (i3 != 0 || (decorContentParent = this.f2319t) == null || !decorContentParent.mo1230a() || ViewConfiguration.get(this.f2312m).hasPermanentMenuKey()) {
            boolean z2 = panelFeatureStateM686E0.f2366o;
            if (z2 || panelFeatureStateM686E0.f2365n) {
                m710n0(panelFeatureStateM686E0, true);
                zMo1233d = z2;
            } else if (panelFeatureStateM686E0.f2364m) {
                if (panelFeatureStateM686E0.f2369r) {
                    panelFeatureStateM686E0.f2364m = false;
                    zM664a1 = m664a1(panelFeatureStateM686E0, keyEvent);
                } else {
                    zM664a1 = true;
                }
                if (zM664a1) {
                    m662X0(panelFeatureStateM686E0, keyEvent);
                } else {
                    zMo1233d = false;
                }
            } else {
                zMo1233d = false;
            }
        } else if (this.f2319t.mo1232c()) {
            zMo1233d = this.f2319t.mo1233d();
        } else if (this.f2293T || !m664a1(panelFeatureStateM686E0, keyEvent)) {
            zMo1233d = false;
        } else {
            zMo1233d = this.f2319t.mo1231b();
        }
        if (zMo1233d) {
            AudioManager audioManager = (AudioManager) this.f2312m.getApplicationContext().getSystemService("audio");
            if (audioManager != null) {
                audioManager.playSoundEffect(0);
            } else {
                Log.w("AppCompatDelegate", "Couldn't get audio manager");
            }
        }
        return zMo1233d;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: X0 */
    private void m662X0(PanelFeatureState panelFeatureState, KeyEvent keyEvent) {
        int i3;
        ViewGroup.LayoutParams layoutParams;
        if (panelFeatureState.f2366o || this.f2293T) {
            return;
        }
        if (panelFeatureState.f2352a == 0 && (this.f2312m.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callbackM688G0 = m688G0();
        if (callbackM688G0 != null && !callbackM688G0.onMenuOpened(panelFeatureState.f2352a, panelFeatureState.f2361j)) {
            m710n0(panelFeatureState, true);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f2312m.getSystemService("window");
        if (windowManager != null && m664a1(panelFeatureState, keyEvent)) {
            ViewGroup viewGroup = panelFeatureState.f2358g;
            if (viewGroup != null && !panelFeatureState.f2368q) {
                View view = panelFeatureState.f2360i;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i3 = -1;
                }
                panelFeatureState.f2365n = false;
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i3, -2, panelFeatureState.f2355d, panelFeatureState.f2356e, 1002, 8519680, -3);
                layoutParams2.gravity = panelFeatureState.f2354c;
                layoutParams2.windowAnimations = panelFeatureState.f2357f;
                windowManager.addView(panelFeatureState.f2358g, layoutParams2);
                panelFeatureState.f2366o = true;
                if (panelFeatureState.f2352a == 0) {
                    m711n1();
                }
            }
            if (viewGroup == null) {
                if (!m657J0(panelFeatureState) || panelFeatureState.f2358g == null) {
                    return;
                }
            } else if (panelFeatureState.f2368q && viewGroup.getChildCount() > 0) {
                panelFeatureState.f2358g.removeAllViews();
            }
            if (!m656I0(panelFeatureState) || !panelFeatureState.m760b()) {
                panelFeatureState.f2368q = true;
                return;
            }
            ViewGroup.LayoutParams layoutParams3 = panelFeatureState.f2359h.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
            }
            panelFeatureState.f2358g.setBackgroundResource(panelFeatureState.f2353b);
            ViewParent parent = panelFeatureState.f2359h.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(panelFeatureState.f2359h);
            }
            panelFeatureState.f2358g.addView(panelFeatureState.f2359h, layoutParams3);
            if (!panelFeatureState.f2359h.hasFocus()) {
                panelFeatureState.f2359h.requestFocus();
            }
            i3 = -2;
            panelFeatureState.f2365n = false;
            WindowManager.LayoutParams layoutParams4 = new WindowManager.LayoutParams(i3, -2, panelFeatureState.f2355d, panelFeatureState.f2356e, 1002, 8519680, -3);
            layoutParams4.gravity = panelFeatureState.f2354c;
            layoutParams4.windowAnimations = panelFeatureState.f2357f;
            windowManager.addView(panelFeatureState.f2358g, layoutParams4);
            panelFeatureState.f2366o = true;
            if (panelFeatureState.f2352a == 0) {
                m711n1();
            }
        }
    }

    /* JADX INFO: renamed from: Z0 */
    private boolean m663Z0(PanelFeatureState panelFeatureState, int i3, KeyEvent keyEvent, int i4) {
        MenuBuilder menuBuilder;
        boolean zPerformShortcut = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((panelFeatureState.f2364m || m664a1(panelFeatureState, keyEvent)) && (menuBuilder = panelFeatureState.f2361j) != null) {
            zPerformShortcut = menuBuilder.performShortcut(i3, keyEvent, i4);
        }
        if (zPerformShortcut && (i4 & 1) == 0 && this.f2319t == null) {
            m710n0(panelFeatureState, true);
        }
        return zPerformShortcut;
    }

    /* JADX INFO: renamed from: a1 */
    private boolean m664a1(PanelFeatureState panelFeatureState, KeyEvent keyEvent) {
        DecorContentParent decorContentParent;
        DecorContentParent decorContentParent2;
        DecorContentParent decorContentParent3;
        if (this.f2293T) {
            return false;
        }
        if (panelFeatureState.f2364m) {
            return true;
        }
        PanelFeatureState panelFeatureState2 = this.f2289P;
        if (panelFeatureState2 != null && panelFeatureState2 != panelFeatureState) {
            m710n0(panelFeatureState2, false);
        }
        Window.Callback callbackM688G0 = m688G0();
        if (callbackM688G0 != null) {
            panelFeatureState.f2360i = callbackM688G0.onCreatePanelView(panelFeatureState.f2352a);
        }
        int i3 = panelFeatureState.f2352a;
        boolean z2 = i3 == 0 || i3 == 108;
        if (z2 && (decorContentParent3 = this.f2319t) != null) {
            decorContentParent3.mo1235f();
        }
        if (panelFeatureState.f2360i == null && (!z2 || !(m698Y0() instanceof ToolbarActionBar))) {
            MenuBuilder menuBuilder = panelFeatureState.f2361j;
            if (menuBuilder == null || panelFeatureState.f2369r) {
                if (menuBuilder == null && (!m658K0(panelFeatureState) || panelFeatureState.f2361j == null)) {
                    return false;
                }
                if (z2 && this.f2319t != null) {
                    if (this.f2320u == null) {
                        this.f2320u = new ActionMenuPresenterCallback();
                    }
                    this.f2319t.mo1234e(panelFeatureState.f2361j, this.f2320u);
                }
                panelFeatureState.f2361j.m1130h0();
                if (!callbackM688G0.onCreatePanelMenu(panelFeatureState.f2352a, panelFeatureState.f2361j)) {
                    panelFeatureState.m761c(null);
                    if (z2 && (decorContentParent = this.f2319t) != null) {
                        decorContentParent.mo1234e(null, this.f2320u);
                    }
                    return false;
                }
                panelFeatureState.f2369r = false;
            }
            panelFeatureState.f2361j.m1130h0();
            Bundle bundle = panelFeatureState.f2370s;
            if (bundle != null) {
                panelFeatureState.f2361j.m1109R(bundle);
                panelFeatureState.f2370s = null;
            }
            if (!callbackM688G0.onPreparePanel(0, panelFeatureState.f2360i, panelFeatureState.f2361j)) {
                if (z2 && (decorContentParent2 = this.f2319t) != null) {
                    decorContentParent2.mo1234e(null, this.f2320u);
                }
                panelFeatureState.f2361j.m1128g0();
                return false;
            }
            boolean z3 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            panelFeatureState.f2367p = z3;
            panelFeatureState.f2361j.setQwertyMode(z3);
            panelFeatureState.f2361j.m1128g0();
        }
        panelFeatureState.f2364m = true;
        panelFeatureState.f2365n = false;
        this.f2289P = panelFeatureState;
        return true;
    }

    /* JADX INFO: renamed from: b1 */
    private void m665b1(boolean z2) {
        DecorContentParent decorContentParent = this.f2319t;
        if (decorContentParent == null || !decorContentParent.mo1230a() || (ViewConfiguration.get(this.f2312m).hasPermanentMenuKey() && !this.f2319t.mo1236g())) {
            PanelFeatureState panelFeatureStateM686E0 = m686E0(0, true);
            panelFeatureStateM686E0.f2368q = true;
            m710n0(panelFeatureStateM686E0, false);
            m662X0(panelFeatureStateM686E0, null);
            return;
        }
        Window.Callback callbackM688G0 = m688G0();
        if (this.f2319t.mo1232c() && z2) {
            this.f2319t.mo1233d();
            if (this.f2293T) {
                return;
            }
            callbackM688G0.onPanelClosed(108, m686E0(0, true).f2361j);
            return;
        }
        if (callbackM688G0 == null || this.f2293T) {
            return;
        }
        if (this.f2301b0 && (this.f2302c0 & 1) != 0) {
            this.f2313n.getDecorView().removeCallbacks(this.f2303d0);
            this.f2303d0.run();
        }
        PanelFeatureState panelFeatureStateM686E1 = m686E0(0, true);
        MenuBuilder menuBuilder = panelFeatureStateM686E1.f2361j;
        if (menuBuilder == null || panelFeatureStateM686E1.f2369r || !callbackM688G0.onPreparePanel(0, panelFeatureStateM686E1.f2360i, menuBuilder)) {
            return;
        }
        callbackM688G0.onMenuOpened(108, panelFeatureStateM686E1.f2361j);
        this.f2319t.mo1231b();
    }

    /* JADX INFO: renamed from: c1 */
    private int m666c1(int i3) {
        if (i3 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            return 108;
        }
        if (i3 != 9) {
            return i3;
        }
        Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
        return InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR;
    }

    /* JADX INFO: renamed from: d0 */
    private boolean m667d0(boolean z2) {
        return m668e0(z2, true);
    }

    /* JADX INFO: renamed from: e0 */
    private boolean m668e0(boolean z2, boolean z3) {
        if (this.f2293T) {
            return false;
        }
        int iM672i0 = m672i0();
        int iM690N0 = m690N0(this.f2312m, iM672i0);
        LocaleListCompat localeListCompatM704h0 = Build.VERSION.SDK_INT < 33 ? m704h0(this.f2312m) : null;
        if (!z3 && localeListCompatM704h0 != null) {
            localeListCompatM704h0 = m685D0(this.f2312m.getResources().getConfiguration());
        }
        boolean zM677m1 = m677m1(iM690N0, localeListCompatM704h0, z2);
        if (iM672i0 == 0) {
            m654C0(this.f2312m).m756e();
        } else {
            AutoNightModeManager autoNightModeManager = this.f2299Z;
            if (autoNightModeManager != null) {
                autoNightModeManager.m755a();
            }
        }
        if (iM672i0 == 3) {
            m653B0(this.f2312m).m756e();
        } else {
            AutoNightModeManager autoNightModeManager2 = this.f2300a0;
            if (autoNightModeManager2 != null) {
                autoNightModeManager2.m755a();
            }
        }
        return zM677m1;
    }

    /* JADX INFO: renamed from: f0 */
    private void m669f0() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.f2277D.findViewById(R.id.content);
        View decorView = this.f2313n.getDecorView();
        contentFrameLayout.m1557a(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray typedArrayObtainStyledAttributes = this.f2312m.obtainStyledAttributes(androidx.appcompat.R.styleable.f1863A0);
        typedArrayObtainStyledAttributes.getValue(androidx.appcompat.R.styleable.f1923M0, contentFrameLayout.getMinWidthMajor());
        typedArrayObtainStyledAttributes.getValue(androidx.appcompat.R.styleable.f1928N0, contentFrameLayout.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes.hasValue(androidx.appcompat.R.styleable.f1913K0)) {
            typedArrayObtainStyledAttributes.getValue(androidx.appcompat.R.styleable.f1913K0, contentFrameLayout.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(androidx.appcompat.R.styleable.f1918L0)) {
            typedArrayObtainStyledAttributes.getValue(androidx.appcompat.R.styleable.f1918L0, contentFrameLayout.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(androidx.appcompat.R.styleable.f1903I0)) {
            typedArrayObtainStyledAttributes.getValue(androidx.appcompat.R.styleable.f1903I0, contentFrameLayout.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(androidx.appcompat.R.styleable.f1908J0)) {
            typedArrayObtainStyledAttributes.getValue(androidx.appcompat.R.styleable.f1908J0, contentFrameLayout.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    /* JADX INFO: renamed from: g0 */
    private void m670g0(Window window) {
        if (this.f2313n != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof AppCompatWindowCallback) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        AppCompatWindowCallback appCompatWindowCallback = new AppCompatWindowCallback(callback);
        this.f2314o = appCompatWindowCallback;
        window.setCallback(appCompatWindowCallback);
        TintTypedArray tintTypedArrayM1829u = TintTypedArray.m1829u(this.f2312m, null, f2271n0);
        Drawable drawableM1838h = tintTypedArrayM1829u.m1838h(0);
        if (drawableM1838h != null) {
            window.setBackgroundDrawable(drawableM1838h);
        }
        tintTypedArrayM1829u.m1850w();
        this.f2313n = window;
        if (Build.VERSION.SDK_INT < 33 || this.f2309j0 != null) {
            return;
        }
        mo632X(null);
    }

    /* JADX INFO: renamed from: g1 */
    private boolean m671g1(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.f2313n.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || ViewCompat.m27908Y((View) viewParent)) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    /* JADX INFO: renamed from: i0 */
    private int m672i0() {
        int i3 = this.f2295V;
        return i3 != -100 ? i3 : AppCompatDelegate.m613s();
    }

    /* JADX INFO: renamed from: j1 */
    private void m673j1() {
        if (this.f2276C) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    /* JADX INFO: renamed from: k1 */
    private AppCompatActivity m674k1() {
        for (Context baseContext = this.f2312m; baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof AppCompatActivity) {
                return (AppCompatActivity) baseContext;
            }
            if (!(baseContext instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: l0 */
    private void m675l0() {
        AutoNightModeManager autoNightModeManager = this.f2299Z;
        if (autoNightModeManager != null) {
            autoNightModeManager.m755a();
        }
        AutoNightModeManager autoNightModeManager2 = this.f2300a0;
        if (autoNightModeManager2 != null) {
            autoNightModeManager2.m755a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: l1 */
    private void m676l1(Configuration configuration) {
        Activity activity = (Activity) this.f2311l;
        if (activity instanceof LifecycleOwner) {
            if (((LifecycleOwner) activity).getLifecycle().getState().m31339b(Lifecycle.State.CREATED)) {
                activity.onConfigurationChanged(configuration);
            }
        } else {
            if (!this.f2292S || this.f2293T) {
                return;
            }
            activity.onConfigurationChanged(configuration);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006f  */
    /* JADX INFO: renamed from: m1 */
    private boolean m677m1(int i3, LocaleListCompat localeListCompat, boolean z2) {
        boolean z3;
        Configuration configurationM678o0 = m678o0(this.f2312m, i3, localeListCompat, null, false);
        int iM652A0 = m652A0(this.f2312m);
        Configuration configuration = this.f2294U;
        if (configuration == null) {
            configuration = this.f2312m.getResources().getConfiguration();
        }
        int i4 = configuration.uiMode & 48;
        int i5 = configurationM678o0.uiMode & 48;
        LocaleListCompat localeListCompatM685D0 = m685D0(configuration);
        LocaleListCompat localeListCompatM685D1 = localeListCompat == null ? null : m685D0(configurationM678o0);
        int i6 = i4 != i5 ? 512 : 0;
        if (localeListCompatM685D1 != null && !localeListCompatM685D0.equals(localeListCompatM685D1)) {
            i6 |= 8196;
        }
        boolean z4 = true;
        if (((~iM652A0) & i6) != 0 && z2 && this.f2291R && (f2272o0 || this.f2292S)) {
            Object obj = this.f2311l;
            if (!(obj instanceof Activity) || ((Activity) obj).isChild()) {
                z3 = false;
            } else {
                ActivityCompat.m26346f((Activity) this.f2311l);
                z3 = true;
            }
        } else {
            z3 = false;
        }
        if (z3 || i6 == 0) {
            z4 = z3;
        } else {
            m679o1(i5, localeListCompatM685D1, (i6 & iM652A0) == i6, null);
        }
        if (z4) {
            Object obj2 = this.f2311l;
            if (obj2 instanceof AppCompatActivity) {
                if ((i6 & 512) != 0) {
                    ((AppCompatActivity) obj2).onNightModeChanged(i3);
                }
                if ((i6 & 4) != 0) {
                    ((AppCompatActivity) this.f2311l).onLocalesChanged(localeListCompat);
                }
            }
        }
        if (z4 && localeListCompatM685D1 != null) {
            m702e1(m685D0(this.f2312m.getResources().getConfiguration()));
        }
        return z4;
    }

    /* JADX INFO: renamed from: o0 */
    private Configuration m678o0(Context context, int i3, LocaleListCompat localeListCompat, Configuration configuration, boolean z2) {
        int i4;
        if (i3 == 1) {
            i4 = 16;
        } else if (i3 != 2) {
            i4 = z2 ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } else {
            i4 = 32;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i4 | (configuration2.uiMode & (-49));
        if (localeListCompat != null) {
            m701d1(configuration2, localeListCompat);
        }
        return configuration2;
    }

    /* JADX INFO: renamed from: o1 */
    private void m679o1(int i3, LocaleListCompat localeListCompat, boolean z2, Configuration configuration) {
        Resources resources = this.f2312m.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i3 | (resources.getConfiguration().uiMode & (-49));
        if (localeListCompat != null) {
            m701d1(configuration2, localeListCompat);
        }
        resources.updateConfiguration(configuration2, null);
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < 26) {
            ResourcesFlusher.m805a(resources);
        }
        int i5 = this.f2296W;
        if (i5 != 0) {
            this.f2312m.setTheme(i5);
            if (i4 >= 23) {
                this.f2312m.getTheme().applyStyle(this.f2296W, true);
            }
        }
        if (z2 && (this.f2311l instanceof Activity)) {
            m676l1(configuration2);
        }
    }

    /* JADX INFO: renamed from: p0 */
    private ViewGroup m680p0() {
        ViewGroup viewGroup;
        TypedArray typedArrayObtainStyledAttributes = this.f2312m.obtainStyledAttributes(androidx.appcompat.R.styleable.f1863A0);
        if (!typedArrayObtainStyledAttributes.hasValue(androidx.appcompat.R.styleable.f1888F0)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(androidx.appcompat.R.styleable.f1933O0, false)) {
            mo627P(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(androidx.appcompat.R.styleable.f1888F0, false)) {
            mo627P(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(androidx.appcompat.R.styleable.f1893G0, false)) {
            mo627P(InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(androidx.appcompat.R.styleable.f1898H0, false)) {
            mo627P(10);
        }
        this.f2285L = typedArrayObtainStyledAttributes.getBoolean(androidx.appcompat.R.styleable.f1868B0, false);
        typedArrayObtainStyledAttributes.recycle();
        m683w0();
        this.f2313n.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f2312m);
        if (this.f2286M) {
            viewGroup = this.f2284K ? (ViewGroup) layoutInflaterFrom.inflate(androidx.appcompat.R.layout.f1833q, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(androidx.appcompat.R.layout.f1832p, (ViewGroup) null);
        } else if (this.f2285L) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(androidx.appcompat.R.layout.f1824h, (ViewGroup) null);
            this.f2283J = false;
            this.f2282I = false;
        } else if (this.f2282I) {
            TypedValue typedValue = new TypedValue();
            this.f2312m.getTheme().resolveAttribute(androidx.appcompat.R.attr.f1679f, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new androidx.appcompat.view.ContextThemeWrapper(this.f2312m, typedValue.resourceId) : this.f2312m).inflate(androidx.appcompat.R.layout.f1834r, (ViewGroup) null);
            DecorContentParent decorContentParent = (DecorContentParent) viewGroup.findViewById(androidx.appcompat.R.id.f1807q);
            this.f2319t = decorContentParent;
            decorContentParent.setWindowCallback(m688G0());
            if (this.f2283J) {
                this.f2319t.mo1240k(InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR);
            }
            if (this.f2280G) {
                this.f2319t.mo1240k(2);
            }
            if (this.f2281H) {
                this.f2319t.mo1240k(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.f2282I + ", windowActionBarOverlay: " + this.f2283J + ", android:windowIsFloating: " + this.f2285L + ", windowActionModeOverlay: " + this.f2284K + ", windowNoTitle: " + this.f2286M + " }");
        }
        ViewCompat.m27887N0(viewGroup, new OnApplyWindowInsetsListener() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.3
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            /* JADX INFO: renamed from: a */
            public WindowInsetsCompat mo721a(View view, WindowInsetsCompat windowInsetsCompat) {
                int iM28197m = windowInsetsCompat.m28197m();
                int iM712p1 = AppCompatDelegateImpl.this.m712p1(windowInsetsCompat, null);
                if (iM28197m != iM712p1) {
                    windowInsetsCompat = windowInsetsCompat.m28202s(windowInsetsCompat.m28195k(), iM712p1, windowInsetsCompat.m28196l(), windowInsetsCompat.m28194j());
                }
                return ViewCompat.m27928h0(view, windowInsetsCompat);
            }
        });
        if (this.f2319t == null) {
            this.f2278E = (TextView) viewGroup.findViewById(androidx.appcompat.R.id.f1787S);
        }
        ViewUtils.m1939c(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(androidx.appcompat.R.id.f1792b);
        ViewGroup viewGroup2 = (ViewGroup) this.f2313n.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f2313n.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new ContentFrameLayout.OnAttachListener() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.5
            @Override // androidx.appcompat.widget.ContentFrameLayout.OnAttachListener
            /* JADX INFO: renamed from: a */
            public void mo723a() {
            }

            @Override // androidx.appcompat.widget.ContentFrameLayout.OnAttachListener
            public void onDetachedFromWindow() {
                AppCompatDelegateImpl.this.m714r0();
            }
        });
        return viewGroup;
    }

    /* JADX INFO: renamed from: q1 */
    private void m681q1(View view) {
        view.setBackgroundColor((ViewCompat.m27894R(view) & Segment.SIZE) != 0 ? ContextCompat.getColor(this.f2312m, androidx.appcompat.R.color.f1702b) : ContextCompat.getColor(this.f2312m, androidx.appcompat.R.color.f1701a));
    }

    /* JADX INFO: renamed from: v0 */
    private void m682v0() {
        if (this.f2276C) {
            return;
        }
        this.f2277D = m680p0();
        CharSequence charSequenceM687F0 = m687F0();
        if (!TextUtils.isEmpty(charSequenceM687F0)) {
            DecorContentParent decorContentParent = this.f2319t;
            if (decorContentParent != null) {
                decorContentParent.setWindowTitle(charSequenceM687F0);
            } else if (m698Y0() != null) {
                m698Y0().mo526y(charSequenceM687F0);
            } else {
                TextView textView = this.f2278E;
                if (textView != null) {
                    textView.setText(charSequenceM687F0);
                }
            }
        }
        m669f0();
        m697W0(this.f2277D);
        this.f2276C = true;
        PanelFeatureState panelFeatureStateM686E0 = m686E0(0, false);
        if (this.f2293T) {
            return;
        }
        if (panelFeatureStateM686E0 == null || panelFeatureStateM686E0.f2361j == null) {
            m659L0(108);
        }
    }

    /* JADX INFO: renamed from: w0 */
    private void m683w0() {
        if (this.f2313n == null) {
            Object obj = this.f2311l;
            if (obj instanceof Activity) {
                m670g0(((Activity) obj).getWindow());
            }
        }
        if (this.f2313n == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    /* JADX INFO: renamed from: y0 */
    private static Configuration m684y0(Configuration configuration, Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (configuration2 != null && configuration.diff(configuration2) != 0) {
            float f3 = configuration.fontScale;
            float f4 = configuration2.fontScale;
            if (f3 != f4) {
                configuration3.fontScale = f4;
            }
            int i3 = configuration.mcc;
            int i4 = configuration2.mcc;
            if (i3 != i4) {
                configuration3.mcc = i4;
            }
            int i5 = configuration.mnc;
            int i6 = configuration2.mnc;
            if (i5 != i6) {
                configuration3.mnc = i6;
            }
            int i7 = Build.VERSION.SDK_INT;
            if (i7 >= 24) {
                Api24Impl.m739a(configuration, configuration2, configuration3);
            } else if (!ObjectsCompat.m27654a(configuration.locale, configuration2.locale)) {
                configuration3.locale = configuration2.locale;
            }
            int i8 = configuration.touchscreen;
            int i9 = configuration2.touchscreen;
            if (i8 != i9) {
                configuration3.touchscreen = i9;
            }
            int i10 = configuration.keyboard;
            int i11 = configuration2.keyboard;
            if (i10 != i11) {
                configuration3.keyboard = i11;
            }
            int i12 = configuration.keyboardHidden;
            int i13 = configuration2.keyboardHidden;
            if (i12 != i13) {
                configuration3.keyboardHidden = i13;
            }
            int i14 = configuration.navigation;
            int i15 = configuration2.navigation;
            if (i14 != i15) {
                configuration3.navigation = i15;
            }
            int i16 = configuration.navigationHidden;
            int i17 = configuration2.navigationHidden;
            if (i16 != i17) {
                configuration3.navigationHidden = i17;
            }
            int i18 = configuration.orientation;
            int i19 = configuration2.orientation;
            if (i18 != i19) {
                configuration3.orientation = i19;
            }
            int i20 = configuration.screenLayout & 15;
            int i21 = configuration2.screenLayout;
            if (i20 != (i21 & 15)) {
                configuration3.screenLayout |= i21 & 15;
            }
            int i22 = configuration.screenLayout & PsExtractor.AUDIO_STREAM;
            int i23 = configuration2.screenLayout;
            if (i22 != (i23 & PsExtractor.AUDIO_STREAM)) {
                configuration3.screenLayout |= i23 & PsExtractor.AUDIO_STREAM;
            }
            int i24 = configuration.screenLayout & 48;
            int i25 = configuration2.screenLayout;
            if (i24 != (i25 & 48)) {
                configuration3.screenLayout |= i25 & 48;
            }
            int i26 = configuration.screenLayout & 768;
            int i27 = configuration2.screenLayout;
            if (i26 != (i27 & 768)) {
                configuration3.screenLayout |= i27 & 768;
            }
            if (i7 >= 26) {
                Api26Impl.m743a(configuration, configuration2, configuration3);
            }
            int i28 = configuration.uiMode & 15;
            int i29 = configuration2.uiMode;
            if (i28 != (i29 & 15)) {
                configuration3.uiMode |= i29 & 15;
            }
            int i30 = configuration.uiMode & 48;
            int i31 = configuration2.uiMode;
            if (i30 != (i31 & 48)) {
                configuration3.uiMode |= i31 & 48;
            }
            int i32 = configuration.screenWidthDp;
            int i33 = configuration2.screenWidthDp;
            if (i32 != i33) {
                configuration3.screenWidthDp = i33;
            }
            int i34 = configuration.screenHeightDp;
            int i35 = configuration2.screenHeightDp;
            if (i34 != i35) {
                configuration3.screenHeightDp = i35;
            }
            int i36 = configuration.smallestScreenWidthDp;
            int i37 = configuration2.smallestScreenWidthDp;
            if (i36 != i37) {
                configuration3.smallestScreenWidthDp = i37;
            }
            Api17Impl.m734b(configuration, configuration2, configuration3);
        }
        return configuration3;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: A */
    public void mo617A() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f2312m);
        if (layoutInflaterFrom.getFactory() == null) {
            LayoutInflaterCompat.m27759a(layoutInflaterFrom, this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof AppCompatDelegateImpl) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: B */
    public void mo618B() {
        if (m698Y0() == null || mo648z().mo512k()) {
            return;
        }
        m659L0(0);
    }

    /* JADX INFO: renamed from: D0 */
    LocaleListCompat m685D0(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? Api24Impl.m740b(configuration) : LocaleListCompat.m27439c(Api21Impl.m738b(configuration.locale));
    }

    /* JADX INFO: renamed from: E0 */
    protected PanelFeatureState m686E0(int i3, boolean z2) {
        PanelFeatureState[] panelFeatureStateArr = this.f2288O;
        if (panelFeatureStateArr == null || panelFeatureStateArr.length <= i3) {
            PanelFeatureState[] panelFeatureStateArr2 = new PanelFeatureState[i3 + 1];
            if (panelFeatureStateArr != null) {
                System.arraycopy(panelFeatureStateArr, 0, panelFeatureStateArr2, 0, panelFeatureStateArr.length);
            }
            this.f2288O = panelFeatureStateArr2;
            panelFeatureStateArr = panelFeatureStateArr2;
        }
        PanelFeatureState panelFeatureState = panelFeatureStateArr[i3];
        if (panelFeatureState != null) {
            return panelFeatureState;
        }
        PanelFeatureState panelFeatureState2 = new PanelFeatureState(i3);
        panelFeatureStateArr[i3] = panelFeatureState2;
        return panelFeatureState2;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: F */
    public void mo619F(Configuration configuration) {
        ActionBar actionBarMo648z;
        if (this.f2282I && this.f2276C && (actionBarMo648z = mo648z()) != null) {
            actionBarMo648z.mo513l(configuration);
        }
        AppCompatDrawableManager.m1357b().m1364g(this.f2312m);
        this.f2294U = new Configuration(this.f2312m.getResources().getConfiguration());
        m668e0(false, false);
    }

    /* JADX INFO: renamed from: F0 */
    final CharSequence m687F0() {
        Object obj = this.f2311l;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.f2318s;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: G */
    public void mo620G(Bundle bundle) {
        String strM26458c;
        this.f2291R = true;
        m667d0(false);
        m683w0();
        Object obj = this.f2311l;
        if (obj instanceof Activity) {
            try {
                strM26458c = NavUtils.m26458c((Activity) obj);
            } catch (IllegalArgumentException unused) {
                strM26458c = null;
            }
            if (strM26458c != null) {
                ActionBar actionBarM698Y0 = m698Y0();
                if (actionBarM698Y0 == null) {
                    this.f2304e0 = true;
                } else {
                    actionBarM698Y0.mo518q(true);
                }
            }
            AppCompatDelegate.m607e(this);
        }
        this.f2294U = new Configuration(this.f2312m.getResources().getConfiguration());
        this.f2292S = true;
    }

    /* JADX INFO: renamed from: G0 */
    final Window.Callback m688G0() {
        return this.f2313n.getCallback();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0045  */
    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: H */
    public void mo621H() {
        if (this.f2311l instanceof Activity) {
            AppCompatDelegate.m599N(this);
        }
        if (this.f2301b0) {
            this.f2313n.getDecorView().removeCallbacks(this.f2303d0);
        }
        this.f2293T = true;
        if (this.f2295V != -100) {
            Object obj = this.f2311l;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                f2269l0.put(this.f2311l.getClass().getName(), Integer.valueOf(this.f2295V));
            } else {
                f2269l0.remove(this.f2311l.getClass().getName());
            }
        } else {
            f2269l0.remove(this.f2311l.getClass().getName());
        }
        ActionBar actionBar = this.f2316q;
        if (actionBar != null) {
            actionBar.mo514m();
        }
        m675l0();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: I */
    public void mo622I(Bundle bundle) {
        m682v0();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: J */
    public void mo623J() {
        ActionBar actionBarMo648z = mo648z();
        if (actionBarMo648z != null) {
            actionBarMo648z.mo524w(true);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: K */
    public void mo624K(Bundle bundle) {
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: L */
    public void mo625L() {
        m668e0(true, false);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: M */
    public void mo626M() {
        ActionBar actionBarMo648z = mo648z();
        if (actionBarMo648z != null) {
            actionBarMo648z.mo524w(false);
        }
    }

    /* JADX INFO: renamed from: M0 */
    public boolean m689M0() {
        return this.f2275B;
    }

    /* JADX INFO: renamed from: N0 */
    int m690N0(Context context, int i3) {
        if (i3 == -100) {
            return -1;
        }
        if (i3 != -1) {
            if (i3 == 0) {
                if (Build.VERSION.SDK_INT < 23 || ((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    return m654C0(context).mo753c();
                }
                return -1;
            }
            if (i3 != 1 && i3 != 2) {
                if (i3 == 3) {
                    return m653B0(context).mo753c();
                }
                throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: O0 */
    boolean m691O0() {
        boolean z2 = this.f2290Q;
        this.f2290Q = false;
        PanelFeatureState panelFeatureStateM686E0 = m686E0(0, false);
        if (panelFeatureStateM686E0 != null && panelFeatureStateM686E0.f2366o) {
            if (!z2) {
                m710n0(panelFeatureStateM686E0, true);
            }
            return true;
        }
        ActionMode actionMode = this.f2322w;
        if (actionMode != null) {
            actionMode.mo845c();
            return true;
        }
        ActionBar actionBarMo648z = mo648z();
        return actionBarMo648z != null && actionBarMo648z.mo508g();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: P */
    public boolean mo627P(int i3) {
        int iM666c1 = m666c1(i3);
        if (this.f2286M && iM666c1 == 108) {
            return false;
        }
        if (this.f2282I && iM666c1 == 1) {
            this.f2282I = false;
        }
        if (iM666c1 == 1) {
            m673j1();
            this.f2286M = true;
            return true;
        }
        if (iM666c1 == 2) {
            m673j1();
            this.f2280G = true;
            return true;
        }
        if (iM666c1 == 5) {
            m673j1();
            this.f2281H = true;
            return true;
        }
        if (iM666c1 == 10) {
            m673j1();
            this.f2284K = true;
            return true;
        }
        if (iM666c1 == 108) {
            m673j1();
            this.f2282I = true;
            return true;
        }
        if (iM666c1 != 109) {
            return this.f2313n.requestFeature(iM666c1);
        }
        m673j1();
        this.f2283J = true;
        return true;
    }

    /* JADX INFO: renamed from: P0 */
    boolean m692P0(int i3, KeyEvent keyEvent) {
        if (i3 == 4) {
            this.f2290Q = (keyEvent.getFlags() & 128) != 0;
        } else if (i3 == 82) {
            m660Q0(0, keyEvent);
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: R0 */
    boolean m693R0(int i3, KeyEvent keyEvent) {
        ActionBar actionBarMo648z = mo648z();
        if (actionBarMo648z != null && actionBarMo648z.mo515n(i3, keyEvent)) {
            return true;
        }
        PanelFeatureState panelFeatureState = this.f2289P;
        if (panelFeatureState != null && m663Z0(panelFeatureState, keyEvent.getKeyCode(), keyEvent, 1)) {
            PanelFeatureState panelFeatureState2 = this.f2289P;
            if (panelFeatureState2 != null) {
                panelFeatureState2.f2365n = true;
            }
            return true;
        }
        if (this.f2289P == null) {
            PanelFeatureState panelFeatureStateM686E0 = m686E0(0, true);
            m664a1(panelFeatureStateM686E0, keyEvent);
            boolean zM663Z0 = m663Z0(panelFeatureStateM686E0, keyEvent.getKeyCode(), keyEvent, 1);
            panelFeatureStateM686E0.f2364m = false;
            if (zM663Z0) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: S */
    public void mo628S(int i3) {
        m682v0();
        ViewGroup viewGroup = (ViewGroup) this.f2277D.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f2312m).inflate(i3, viewGroup);
        this.f2314o.m748c(this.f2313n.getCallback());
    }

    /* JADX INFO: renamed from: S0 */
    boolean m694S0(int i3, KeyEvent keyEvent) {
        if (i3 != 4) {
            if (i3 == 82) {
                m661T0(0, keyEvent);
                return true;
            }
        } else if (m691O0()) {
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: T */
    public void mo629T(View view) {
        m682v0();
        ViewGroup viewGroup = (ViewGroup) this.f2277D.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f2314o.m748c(this.f2313n.getCallback());
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: U */
    public void mo630U(View view, ViewGroup.LayoutParams layoutParams) {
        m682v0();
        ViewGroup viewGroup = (ViewGroup) this.f2277D.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f2314o.m748c(this.f2313n.getCallback());
    }

    /* JADX INFO: renamed from: U0 */
    void m695U0(int i3) {
        ActionBar actionBarMo648z;
        if (i3 != 108 || (actionBarMo648z = mo648z()) == null) {
            return;
        }
        actionBarMo648z.mo509h(true);
    }

    /* JADX INFO: renamed from: V0 */
    void m696V0(int i3) {
        if (i3 == 108) {
            ActionBar actionBarMo648z = mo648z();
            if (actionBarMo648z != null) {
                actionBarMo648z.mo509h(false);
                return;
            }
            return;
        }
        if (i3 == 0) {
            PanelFeatureState panelFeatureStateM686E0 = m686E0(i3, true);
            if (panelFeatureStateM686E0.f2366o) {
                m710n0(panelFeatureStateM686E0, false);
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: W */
    public void mo631W(boolean z2) {
        this.f2275B = z2;
    }

    /* JADX INFO: renamed from: W0 */
    void m697W0(ViewGroup viewGroup) {
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: X */
    public void mo632X(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        OnBackInvokedCallback onBackInvokedCallback;
        super.mo632X(onBackInvokedDispatcher);
        OnBackInvokedDispatcher onBackInvokedDispatcher2 = this.f2309j0;
        if (onBackInvokedDispatcher2 != null && (onBackInvokedCallback = this.f2310k0) != null) {
            Api33Impl.m746c(onBackInvokedDispatcher2, onBackInvokedCallback);
            this.f2310k0 = null;
        }
        if (onBackInvokedDispatcher == null) {
            Object obj = this.f2311l;
            if (!(obj instanceof Activity) || ((Activity) obj).getWindow() == null) {
                this.f2309j0 = onBackInvokedDispatcher;
            } else {
                this.f2309j0 = Api33Impl.m744a((Activity) this.f2311l);
            }
        } else {
            this.f2309j0 = onBackInvokedDispatcher;
        }
        m711n1();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: Y */
    public void mo633Y(Toolbar toolbar) {
        if (this.f2311l instanceof Activity) {
            ActionBar actionBarMo648z = mo648z();
            if (actionBarMo648z instanceof WindowDecorActionBar) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            this.f2317r = null;
            if (actionBarMo648z != null) {
                actionBarMo648z.mo514m();
            }
            this.f2316q = null;
            if (toolbar != null) {
                ToolbarActionBar toolbarActionBar = new ToolbarActionBar(toolbar, m687F0(), this.f2314o);
                this.f2316q = toolbarActionBar;
                this.f2314o.m750e(toolbarActionBar.f2403c);
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                this.f2314o.m750e(null);
            }
            mo618B();
        }
    }

    /* JADX INFO: renamed from: Y0 */
    final ActionBar m698Y0() {
        return this.f2316q;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: Z */
    public void mo634Z(int i3) {
        this.f2296W = i3;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
    /* JADX INFO: renamed from: a */
    public boolean mo699a(MenuBuilder menuBuilder, MenuItem menuItem) {
        PanelFeatureState panelFeatureStateM718x0;
        Window.Callback callbackM688G0 = m688G0();
        if (callbackM688G0 == null || this.f2293T || (panelFeatureStateM718x0 = m718x0(menuBuilder.mo1098F())) == null) {
            return false;
        }
        return callbackM688G0.onMenuItemSelected(panelFeatureStateM718x0.f2352a, menuItem);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: a0 */
    public final void mo635a0(CharSequence charSequence) {
        this.f2318s = charSequence;
        DecorContentParent decorContentParent = this.f2319t;
        if (decorContentParent != null) {
            decorContentParent.setWindowTitle(charSequence);
            return;
        }
        if (m698Y0() != null) {
            m698Y0().mo526y(charSequence);
            return;
        }
        TextView textView = this.f2278E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
    /* JADX INFO: renamed from: b */
    public void mo700b(MenuBuilder menuBuilder) {
        m665b1(true);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: b0 */
    public ActionMode mo636b0(ActionMode.Callback callback) {
        AppCompatCallback appCompatCallback;
        if (callback == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        ActionMode actionMode = this.f2322w;
        if (actionMode != null) {
            actionMode.mo845c();
        }
        ActionModeCallbackWrapperV9 actionModeCallbackWrapperV9 = new ActionModeCallbackWrapperV9(callback);
        ActionBar actionBarMo648z = mo648z();
        if (actionBarMo648z != null) {
            ActionMode actionModeMo527z = actionBarMo648z.mo527z(actionModeCallbackWrapperV9);
            this.f2322w = actionModeMo527z;
            if (actionModeMo527z != null && (appCompatCallback = this.f2315p) != null) {
                appCompatCallback.onSupportActionModeStarted(actionModeMo527z);
            }
        }
        if (this.f2322w == null) {
            this.f2322w = m706i1(actionModeCallbackWrapperV9);
        }
        m711n1();
        return this.f2322w;
    }

    /* JADX INFO: renamed from: d1 */
    void m701d1(Configuration configuration, LocaleListCompat localeListCompat) {
        if (Build.VERSION.SDK_INT >= 24) {
            Api24Impl.m742d(configuration, localeListCompat);
        } else {
            Api17Impl.m736d(configuration, localeListCompat.m27442d(0));
            Api17Impl.m735c(configuration, localeListCompat.m27442d(0));
        }
    }

    /* JADX INFO: renamed from: e1 */
    void m702e1(LocaleListCompat localeListCompat) {
        if (Build.VERSION.SDK_INT >= 24) {
            Api24Impl.m741c(localeListCompat);
        } else {
            Locale.setDefault(localeListCompat.m27442d(0));
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: f */
    public void mo637f(View view, ViewGroup.LayoutParams layoutParams) {
        m682v0();
        ((ViewGroup) this.f2277D.findViewById(R.id.content)).addView(view, layoutParams);
        this.f2314o.m748c(this.f2313n.getCallback());
    }

    /* JADX INFO: renamed from: f1 */
    final boolean m703f1() {
        ViewGroup viewGroup;
        return this.f2276C && (viewGroup = this.f2277D) != null && ViewCompat.m27910Z(viewGroup);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: g */
    boolean mo638g() {
        if (AppCompatDelegate.m596C(this.f2312m) && AppCompatDelegate.m615x() != null && !AppCompatDelegate.m615x().equals(AppCompatDelegate.m616y())) {
            m640k(this.f2312m);
        }
        return m667d0(true);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: h */
    public boolean mo639h() {
        return m667d0(true);
    }

    /* JADX INFO: renamed from: h0 */
    LocaleListCompat m704h0(Context context) {
        LocaleListCompat localeListCompatM615x;
        LocaleListCompat localeListCompatM27440e;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 33 || (localeListCompatM615x = AppCompatDelegate.m615x()) == null) {
            return null;
        }
        LocaleListCompat localeListCompatM685D0 = m685D0(context.getApplicationContext().getResources().getConfiguration());
        if (i3 >= 24) {
            localeListCompatM27440e = LocaleOverlayHelper.m804b(localeListCompatM615x, localeListCompatM685D0);
        } else {
            localeListCompatM27440e = localeListCompatM615x.m27443f() ? LocaleListCompat.m27440e() : LocaleListCompat.m27439c(localeListCompatM615x.m27442d(0).toString());
        }
        return localeListCompatM27440e.m27443f() ? localeListCompatM685D0 : localeListCompatM27440e;
    }

    /* JADX INFO: renamed from: h1 */
    boolean m705h1() {
        if (this.f2309j0 == null) {
            return false;
        }
        PanelFeatureState panelFeatureStateM686E0 = m686E0(0, false);
        return (panelFeatureStateM686E0 != null && panelFeatureStateM686E0.f2366o) || this.f2322w != null;
    }

    /* JADX INFO: renamed from: i1 */
    ActionMode m706i1(ActionMode.Callback callback) {
        ActionMode actionModeOnWindowStartingSupportActionMode;
        Context contextThemeWrapper;
        AppCompatCallback appCompatCallback;
        m717u0();
        ActionMode actionMode = this.f2322w;
        if (actionMode != null) {
            actionMode.mo845c();
        }
        if (!(callback instanceof ActionModeCallbackWrapperV9)) {
            callback = new ActionModeCallbackWrapperV9(callback);
        }
        AppCompatCallback appCompatCallback2 = this.f2315p;
        if (appCompatCallback2 == null || this.f2293T) {
            actionModeOnWindowStartingSupportActionMode = null;
        } else {
            try {
                actionModeOnWindowStartingSupportActionMode = appCompatCallback2.onWindowStartingSupportActionMode(callback);
            } catch (AbstractMethodError unused) {
                actionModeOnWindowStartingSupportActionMode = null;
            }
        }
        if (actionModeOnWindowStartingSupportActionMode != null) {
            this.f2322w = actionModeOnWindowStartingSupportActionMode;
        } else {
            if (this.f2323x == null) {
                if (this.f2285L) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = this.f2312m.getTheme();
                    theme.resolveAttribute(androidx.appcompat.R.attr.f1679f, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = this.f2312m.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        contextThemeWrapper = new androidx.appcompat.view.ContextThemeWrapper(this.f2312m, 0);
                        contextThemeWrapper.getTheme().setTo(themeNewTheme);
                    } else {
                        contextThemeWrapper = this.f2312m;
                    }
                    this.f2323x = new ActionBarContextView(contextThemeWrapper);
                    PopupWindow popupWindow = new PopupWindow(contextThemeWrapper, (AttributeSet) null, androidx.appcompat.R.attr.f1682i);
                    this.f2324y = popupWindow;
                    PopupWindowCompat.m28740b(popupWindow, 2);
                    this.f2324y.setContentView(this.f2323x);
                    this.f2324y.setWidth(-1);
                    contextThemeWrapper.getTheme().resolveAttribute(androidx.appcompat.R.attr.f1675b, typedValue, true);
                    this.f2323x.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, contextThemeWrapper.getResources().getDisplayMetrics()));
                    this.f2324y.setHeight(-2);
                    this.f2325z = new Runnable() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.6
                        @Override // java.lang.Runnable
                        public void run() {
                            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
                            appCompatDelegateImpl.f2324y.showAtLocation(appCompatDelegateImpl.f2323x, 55, 0, 0);
                            AppCompatDelegateImpl.this.m717u0();
                            if (!AppCompatDelegateImpl.this.m703f1()) {
                                AppCompatDelegateImpl.this.f2323x.setAlpha(1.0f);
                                AppCompatDelegateImpl.this.f2323x.setVisibility(0);
                            } else {
                                AppCompatDelegateImpl.this.f2323x.setAlpha(0.0f);
                                AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                                appCompatDelegateImpl2.f2274A = ViewCompat.m27921e(appCompatDelegateImpl2.f2323x).m28124b(1.0f);
                                AppCompatDelegateImpl.this.f2274A.m28129h(new ViewPropertyAnimatorListenerAdapter() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.6.1
                                    @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
                                    /* JADX INFO: renamed from: b */
                                    public void mo724b(View view) {
                                        AppCompatDelegateImpl.this.f2323x.setAlpha(1.0f);
                                        AppCompatDelegateImpl.this.f2274A.m28129h(null);
                                        AppCompatDelegateImpl.this.f2274A = null;
                                    }

                                    @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
                                    /* JADX INFO: renamed from: c */
                                    public void mo725c(View view) {
                                        AppCompatDelegateImpl.this.f2323x.setVisibility(0);
                                    }
                                });
                            }
                        }
                    };
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) this.f2277D.findViewById(androidx.appcompat.R.id.f1798h);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(m719z0()));
                        this.f2323x = (ActionBarContextView) viewStubCompat.m1935a();
                    }
                }
            }
            if (this.f2323x != null) {
                m717u0();
                this.f2323x.m1221l();
                StandaloneActionMode standaloneActionMode = new StandaloneActionMode(this.f2323x.getContext(), this.f2323x, callback, this.f2324y == null);
                if (callback.mo729a(standaloneActionMode, standaloneActionMode.mo847e())) {
                    standaloneActionMode.mo851k();
                    this.f2323x.m1219i(standaloneActionMode);
                    this.f2322w = standaloneActionMode;
                    if (m703f1()) {
                        this.f2323x.setAlpha(0.0f);
                        ViewPropertyAnimatorCompat viewPropertyAnimatorCompatM28124b = ViewCompat.m27921e(this.f2323x).m28124b(1.0f);
                        this.f2274A = viewPropertyAnimatorCompatM28124b;
                        viewPropertyAnimatorCompatM28124b.m28129h(new ViewPropertyAnimatorListenerAdapter() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.7
                            @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
                            /* JADX INFO: renamed from: b */
                            public void mo724b(View view) {
                                AppCompatDelegateImpl.this.f2323x.setAlpha(1.0f);
                                AppCompatDelegateImpl.this.f2274A.m28129h(null);
                                AppCompatDelegateImpl.this.f2274A = null;
                            }

                            @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
                            /* JADX INFO: renamed from: c */
                            public void mo725c(View view) {
                                AppCompatDelegateImpl.this.f2323x.setVisibility(0);
                                if (AppCompatDelegateImpl.this.f2323x.getParent() instanceof View) {
                                    ViewCompat.m27950s0((View) AppCompatDelegateImpl.this.f2323x.getParent());
                                }
                            }
                        });
                    } else {
                        this.f2323x.setAlpha(1.0f);
                        this.f2323x.setVisibility(0);
                        if (this.f2323x.getParent() instanceof View) {
                            ViewCompat.m27950s0((View) this.f2323x.getParent());
                        }
                    }
                    if (this.f2324y != null) {
                        this.f2313n.getDecorView().post(this.f2325z);
                    }
                } else {
                    this.f2322w = null;
                }
            }
        }
        ActionMode actionMode2 = this.f2322w;
        if (actionMode2 != null && (appCompatCallback = this.f2315p) != null) {
            appCompatCallback.onSupportActionModeStarted(actionMode2);
        }
        m711n1();
        return this.f2322w;
    }

    /* JADX INFO: renamed from: j0 */
    void m707j0(int i3, PanelFeatureState panelFeatureState, Menu menu) {
        if (menu == null) {
            if (panelFeatureState == null && i3 >= 0) {
                PanelFeatureState[] panelFeatureStateArr = this.f2288O;
                if (i3 < panelFeatureStateArr.length) {
                    panelFeatureState = panelFeatureStateArr[i3];
                }
            }
            if (panelFeatureState != null) {
                menu = panelFeatureState.f2361j;
            }
        }
        if ((panelFeatureState == null || panelFeatureState.f2366o) && !this.f2293T) {
            this.f2314o.m749d(this.f2313n.getCallback(), i3, menu);
        }
    }

    /* JADX INFO: renamed from: k0 */
    void m708k0(MenuBuilder menuBuilder) {
        if (this.f2287N) {
            return;
        }
        this.f2287N = true;
        this.f2319t.mo1242m();
        Window.Callback callbackM688G0 = m688G0();
        if (callbackM688G0 != null && !this.f2293T) {
            callbackM688G0.onPanelClosed(108, menuBuilder);
        }
        this.f2287N = false;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: m */
    public Context mo642m(Context context) {
        this.f2291R = true;
        int iM690N0 = m690N0(context, m672i0());
        if (AppCompatDelegate.m596C(context)) {
            AppCompatDelegate.m605c0(context);
        }
        LocaleListCompat localeListCompatM704h0 = m704h0(context);
        if (f2273p0 && (context instanceof ContextThemeWrapper)) {
            try {
                ContextThemeWrapperCompatApi17Impl.m757a((ContextThemeWrapper) context, m678o0(context, iM690N0, localeListCompatM704h0, null, false));
                return context;
            } catch (IllegalStateException unused) {
            }
        }
        if (context instanceof androidx.appcompat.view.ContextThemeWrapper) {
            try {
                ((androidx.appcompat.view.ContextThemeWrapper) context).m973a(m678o0(context, iM690N0, localeListCompatM704h0, null, false));
                return context;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!f2272o0) {
            return super.mo642m(context);
        }
        Configuration configuration = new Configuration();
        configuration.uiMode = -1;
        configuration.fontScale = 0.0f;
        Configuration configuration2 = Api17Impl.m733a(context, configuration).getResources().getConfiguration();
        Configuration configuration3 = context.getResources().getConfiguration();
        configuration2.uiMode = configuration3.uiMode;
        Configuration configurationM678o0 = m678o0(context, iM690N0, localeListCompatM704h0, !configuration2.equals(configuration3) ? m684y0(configuration2, configuration3) : null, true);
        androidx.appcompat.view.ContextThemeWrapper contextThemeWrapper = new androidx.appcompat.view.ContextThemeWrapper(context, androidx.appcompat.R.style.f1860d);
        contextThemeWrapper.m973a(configurationM678o0);
        try {
            if (context.getTheme() != null) {
                ResourcesCompat.ThemeCompat.m27035a(contextThemeWrapper.getTheme());
            }
        } catch (NullPointerException unused3) {
        }
        return super.mo642m(contextThemeWrapper);
    }

    /* JADX INFO: renamed from: m0 */
    void m709m0(int i3) {
        m710n0(m686E0(i3, true), true);
    }

    /* JADX INFO: renamed from: n0 */
    void m710n0(PanelFeatureState panelFeatureState, boolean z2) {
        ViewGroup viewGroup;
        DecorContentParent decorContentParent;
        if (z2 && panelFeatureState.f2352a == 0 && (decorContentParent = this.f2319t) != null && decorContentParent.mo1232c()) {
            m708k0(panelFeatureState.f2361j);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f2312m.getSystemService("window");
        if (windowManager != null && panelFeatureState.f2366o && (viewGroup = panelFeatureState.f2358g) != null) {
            windowManager.removeView(viewGroup);
            if (z2) {
                m707j0(panelFeatureState.f2352a, panelFeatureState, null);
            }
        }
        panelFeatureState.f2364m = false;
        panelFeatureState.f2365n = false;
        panelFeatureState.f2366o = false;
        panelFeatureState.f2359h = null;
        panelFeatureState.f2368q = true;
        if (this.f2289P == panelFeatureState) {
            this.f2289P = null;
        }
        if (panelFeatureState.f2352a == 0) {
            m711n1();
        }
    }

    /* JADX INFO: renamed from: n1 */
    void m711n1() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean zM705h1 = m705h1();
            if (zM705h1 && this.f2310k0 == null) {
                this.f2310k0 = Api33Impl.m745b(this.f2309j0, this);
            } else {
                if (zM705h1 || (onBackInvokedCallback = this.f2310k0) == null) {
                    return;
                }
                Api33Impl.m746c(this.f2309j0, onBackInvokedCallback);
            }
        }
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return m713q0(view, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: p */
    public View mo643p(int i3) {
        m682v0();
        return this.f2313n.findViewById(i3);
    }

    /* JADX INFO: renamed from: p1 */
    final int m712p1(WindowInsetsCompat windowInsetsCompat, Rect rect) {
        int iM28197m;
        boolean z2;
        boolean z3;
        if (windowInsetsCompat != null) {
            iM28197m = windowInsetsCompat.m28197m();
        } else {
            iM28197m = rect != null ? rect.top : 0;
        }
        ActionBarContextView actionBarContextView = this.f2323x;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z2 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f2323x.getLayoutParams();
            boolean z4 = true;
            if (this.f2323x.isShown()) {
                if (this.f2305f0 == null) {
                    this.f2305f0 = new Rect();
                    this.f2306g0 = new Rect();
                }
                Rect rect2 = this.f2305f0;
                Rect rect3 = this.f2306g0;
                if (windowInsetsCompat == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(windowInsetsCompat.m28195k(), windowInsetsCompat.m28197m(), windowInsetsCompat.m28196l(), windowInsetsCompat.m28194j());
                }
                ViewUtils.m1937a(this.f2277D, rect2, rect3);
                int i3 = rect2.top;
                int i4 = rect2.left;
                int i5 = rect2.right;
                WindowInsetsCompat windowInsetsCompatM27884M = ViewCompat.m27884M(this.f2277D);
                int iM28195k = windowInsetsCompatM27884M == null ? 0 : windowInsetsCompatM27884M.m28195k();
                int iM28196l = windowInsetsCompatM27884M == null ? 0 : windowInsetsCompatM27884M.m28196l();
                if (marginLayoutParams.topMargin == i3 && marginLayoutParams.leftMargin == i4 && marginLayoutParams.rightMargin == i5) {
                    z3 = false;
                } else {
                    marginLayoutParams.topMargin = i3;
                    marginLayoutParams.leftMargin = i4;
                    marginLayoutParams.rightMargin = i5;
                    z3 = true;
                }
                if (i3 <= 0 || this.f2279F != null) {
                    View view = this.f2279F;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i6 = marginLayoutParams2.height;
                        int i7 = marginLayoutParams.topMargin;
                        if (i6 != i7 || marginLayoutParams2.leftMargin != iM28195k || marginLayoutParams2.rightMargin != iM28196l) {
                            marginLayoutParams2.height = i7;
                            marginLayoutParams2.leftMargin = iM28195k;
                            marginLayoutParams2.rightMargin = iM28196l;
                            this.f2279F.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.f2312m);
                    this.f2279F = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iM28195k;
                    layoutParams.rightMargin = iM28196l;
                    this.f2277D.addView(this.f2279F, -1, layoutParams);
                }
                View view3 = this.f2279F;
                z4 = view3 != null;
                if (z4 && view3.getVisibility() != 0) {
                    m681q1(this.f2279F);
                }
                if (!this.f2284K && z4) {
                    iM28197m = 0;
                }
                z2 = z4;
                z4 = z3;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z2 = false;
            } else {
                z2 = false;
                z4 = false;
            }
            if (z4) {
                this.f2323x.setLayoutParams(marginLayoutParams);
            }
        }
        View view4 = this.f2279F;
        if (view4 != null) {
            view4.setVisibility(z2 ? 0 : 8);
        }
        return iM28197m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: q0 */
    public View m713q0(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z2;
        if (this.f2307h0 == null) {
            String string = this.f2312m.obtainStyledAttributes(androidx.appcompat.R.styleable.f1863A0).getString(androidx.appcompat.R.styleable.f1883E0);
            if (string == null) {
                this.f2307h0 = new AppCompatViewInflater();
            } else {
                try {
                    this.f2307h0 = (AppCompatViewInflater) this.f2312m.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.f2307h0 = new AppCompatViewInflater();
                }
            }
        }
        boolean z3 = f2270m0;
        boolean zM671g1 = false;
        if (z3) {
            if (this.f2308i0 == null) {
                this.f2308i0 = new LayoutIncludeDetector();
            }
            if (this.f2308i0.m802a(attributeSet)) {
                z2 = true;
            } else {
                if (!(attributeSet instanceof XmlPullParser)) {
                    zM671g1 = m671g1((ViewParent) view);
                } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                    zM671g1 = true;
                }
                z2 = zM671g1;
            }
        } else {
            z2 = false;
        }
        return this.f2307h0.m789r(view, str, context, attributeSet, z2, z3, true, VectorEnabledTintResources.m1934d());
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: r */
    public Context mo644r() {
        return this.f2312m;
    }

    /* JADX INFO: renamed from: r0 */
    void m714r0() {
        MenuBuilder menuBuilder;
        DecorContentParent decorContentParent = this.f2319t;
        if (decorContentParent != null) {
            decorContentParent.mo1242m();
        }
        if (this.f2324y != null) {
            this.f2313n.getDecorView().removeCallbacks(this.f2325z);
            if (this.f2324y.isShowing()) {
                try {
                    this.f2324y.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.f2324y = null;
        }
        m717u0();
        PanelFeatureState panelFeatureStateM686E0 = m686E0(0, false);
        if (panelFeatureStateM686E0 == null || (menuBuilder = panelFeatureStateM686E0.f2361j) == null) {
            return;
        }
        menuBuilder.close();
    }

    /* JADX INFO: renamed from: s0 */
    boolean m715s0(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.f2311l;
        if (((obj instanceof KeyEventDispatcher.Component) || (obj instanceof AppCompatDialog)) && (decorView = this.f2313n.getDecorView()) != null && KeyEventDispatcher.m27756d(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f2314o.m747b(this.f2313n.getCallback(), keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        return keyEvent.getAction() == 0 ? m692P0(keyCode, keyEvent) : m694S0(keyCode, keyEvent);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: t */
    public final ActionBarDrawerToggle.Delegate mo645t() {
        return new ActionBarDrawableToggleImpl();
    }

    /* JADX INFO: renamed from: t0 */
    void m716t0(int i3) {
        PanelFeatureState panelFeatureStateM686E0;
        PanelFeatureState panelFeatureStateM686E1 = m686E0(i3, true);
        if (panelFeatureStateM686E1.f2361j != null) {
            Bundle bundle = new Bundle();
            panelFeatureStateM686E1.f2361j.m1111T(bundle);
            if (bundle.size() > 0) {
                panelFeatureStateM686E1.f2370s = bundle;
            }
            panelFeatureStateM686E1.f2361j.m1130h0();
            panelFeatureStateM686E1.f2361j.clear();
        }
        panelFeatureStateM686E1.f2369r = true;
        panelFeatureStateM686E1.f2368q = true;
        if ((i3 != 108 && i3 != 0) || this.f2319t == null || (panelFeatureStateM686E0 = m686E0(0, false)) == null) {
            return;
        }
        panelFeatureStateM686E0.f2364m = false;
        m664a1(panelFeatureStateM686E0, null);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: u */
    public int mo646u() {
        return this.f2295V;
    }

    /* JADX INFO: renamed from: u0 */
    void m717u0() {
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = this.f2274A;
        if (viewPropertyAnimatorCompat != null) {
            viewPropertyAnimatorCompat.m28125c();
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: w */
    public MenuInflater mo647w() {
        if (this.f2317r == null) {
            m655H0();
            ActionBar actionBar = this.f2316q;
            this.f2317r = new SupportMenuInflater(actionBar != null ? actionBar.mo511j() : this.f2312m);
        }
        return this.f2317r;
    }

    /* JADX INFO: renamed from: x0 */
    PanelFeatureState m718x0(Menu menu) {
        PanelFeatureState[] panelFeatureStateArr = this.f2288O;
        int length = panelFeatureStateArr != null ? panelFeatureStateArr.length : 0;
        for (int i3 = 0; i3 < length; i3++) {
            PanelFeatureState panelFeatureState = panelFeatureStateArr[i3];
            if (panelFeatureState != null && panelFeatureState.f2361j == menu) {
                return panelFeatureState;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: z */
    public ActionBar mo648z() {
        m655H0();
        return this.f2316q;
    }

    /* JADX INFO: renamed from: z0 */
    final Context m719z0() {
        ActionBar actionBarMo648z = mo648z();
        Context contextMo511j = actionBarMo648z != null ? actionBarMo648z.mo511j() : null;
        return contextMo511j == null ? this.f2312m : contextMo511j;
    }
}
