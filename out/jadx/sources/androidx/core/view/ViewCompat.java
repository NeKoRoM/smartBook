package androidx.core.view;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContentInfo;
import android.view.Display;
import android.view.KeyEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.collection.SimpleArrayMap;
import androidx.core.R;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.core.view.autofill.AutofillIdCompat;
import androidx.core.view.contentcapture.ContentCaptureSessionCompat;
import com.json.C14170v8;
import com.json.mediationsdk.metadata.C13781a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"PrivateConstructorForUtilityClass"})
public class ViewCompat {

    /* JADX INFO: renamed from: a */
    private static WeakHashMap f35977a;

    /* JADX INFO: renamed from: b */
    private static Field f35978b;

    /* JADX INFO: renamed from: c */
    private static boolean f35979c;

    /* JADX INFO: renamed from: d */
    private static ThreadLocal f35980d;

    /* JADX INFO: renamed from: e */
    private static final int[] f35981e = {R.id.f34998b, R.id.f35000c, R.id.f35020n, R.id.f35031y, R.id.f34971B, R.id.f34972C, R.id.f34973D, R.id.f34974E, R.id.f34975F, R.id.f34976G, R.id.f35002d, R.id.f35004e, R.id.f35006f, R.id.f35008g, R.id.f35010h, R.id.f35012i, R.id.f35014j, R.id.f35016k, R.id.f35018l, R.id.f35019m, R.id.f35021o, R.id.f35022p, R.id.f35023q, R.id.f35024r, R.id.f35025s, R.id.f35026t, R.id.f35027u, R.id.f35028v, R.id.f35029w, R.id.f35030x, R.id.f35032z, R.id.f34970A};

    /* JADX INFO: renamed from: f */
    private static final OnReceiveContentViewBehavior f35982f = new OnReceiveContentViewBehavior() { // from class: androidx.core.view.x
        @Override // androidx.core.view.OnReceiveContentViewBehavior
        /* JADX INFO: renamed from: a */
        public final ContentInfoCompat mo1380a(ContentInfoCompat contentInfoCompat) {
            return ViewCompat.m27920d0(contentInfoCompat);
        }
    };

    /* JADX INFO: renamed from: g */
    private static final AccessibilityPaneVisibilityManager f35983g = new AccessibilityPaneVisibilityManager();

    static class AccessibilityPaneVisibilityManager implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: b */
        private final WeakHashMap f35984b = new WeakHashMap();

        AccessibilityPaneVisibilityManager() {
        }

        /* JADX INFO: renamed from: b */
        private void m27980b(Map.Entry entry) {
            View view = (View) entry.getKey();
            boolean zBooleanValue = ((Boolean) entry.getValue()).booleanValue();
            boolean z2 = view.isShown() && view.getWindowVisibility() == 0;
            if (zBooleanValue != z2) {
                ViewCompat.m27922e0(view, z2 ? 16 : 32);
                entry.setValue(Boolean.valueOf(z2));
            }
        }

        /* JADX INFO: renamed from: c */
        private void m27981c(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        /* JADX INFO: renamed from: e */
        private void m27982e(View view) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }

        /* JADX INFO: renamed from: a */
        void m27983a(View view) {
            this.f35984b.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(this);
            if (view.isAttachedToWindow()) {
                m27981c(view);
            }
        }

        /* JADX INFO: renamed from: d */
        void m27984d(View view) {
            this.f35984b.remove(view);
            view.removeOnAttachStateChangeListener(this);
            m27982e(view);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT < 28) {
                Iterator it = this.f35984b.entrySet().iterator();
                while (it.hasNext()) {
                    m27980b((Map.Entry) it.next());
                }
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            m27981c(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    static abstract class AccessibilityViewProperty<T> {

        /* JADX INFO: renamed from: a */
        private final int f35985a;

        /* JADX INFO: renamed from: b */
        private final Class f35986b;

        /* JADX INFO: renamed from: c */
        private final int f35987c;

        /* JADX INFO: renamed from: d */
        private final int f35988d;

        AccessibilityViewProperty(int i3, Class cls, int i4) {
            this(i3, cls, 0, i4);
        }

        AccessibilityViewProperty(int i3, Class cls, int i4, int i5) {
            this.f35985a = i3;
            this.f35986b = cls;
            this.f35988d = i4;
            this.f35987c = i5;
        }

        /* JADX INFO: renamed from: b */
        private boolean m27985b() {
            return Build.VERSION.SDK_INT >= this.f35987c;
        }

        /* JADX INFO: renamed from: a */
        boolean m27986a(Boolean bool, Boolean bool2) {
            return (bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue());
        }

        /* JADX INFO: renamed from: c */
        abstract Object mo27965c(View view);

        /* JADX INFO: renamed from: d */
        abstract void mo27966d(View view, Object obj);

        /* JADX INFO: renamed from: e */
        Object m27987e(View view) {
            if (m27985b()) {
                return mo27965c(view);
            }
            Object tag = view.getTag(this.f35985a);
            if (this.f35986b.isInstance(tag)) {
                return tag;
            }
            return null;
        }

        /* JADX INFO: renamed from: f */
        void m27988f(View view, Object obj) {
            if (m27985b()) {
                mo27966d(view, obj);
            } else if (mo27967g(m27987e(view), obj)) {
                ViewCompat.m27941o(view);
                view.setTag(this.f35985a, obj);
                ViewCompat.m27922e0(view, this.f35988d);
            }
        }

        /* JADX INFO: renamed from: g */
        boolean mo27967g(Object obj, Object obj2) {
            return !obj2.equals(obj);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @RequiresApi
    static class Api20Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static WindowInsets m27989a(View view, WindowInsets windowInsets) {
            return view.dispatchApplyWindowInsets(windowInsets);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static WindowInsets m27990b(View view, WindowInsets windowInsets) {
            return view.onApplyWindowInsets(windowInsets);
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static void m27991c(View view) {
            view.requestApplyInsets();
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @RequiresApi
    private static class Api21Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m27992a(@NonNull WindowInsets windowInsets, @NonNull View view) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(R.id.f35009g0);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            }
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static WindowInsetsCompat m27993b(@NonNull View view, @NonNull WindowInsetsCompat windowInsetsCompat, @NonNull Rect rect) {
            WindowInsets windowInsetsM28207x = windowInsetsCompat.m28207x();
            if (windowInsetsM28207x != null) {
                return WindowInsetsCompat.m28184z(view.computeSystemWindowInsets(windowInsetsM28207x, rect), view);
            }
            rect.setEmpty();
            return windowInsetsCompat;
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static boolean m27994c(@NonNull View view, float f3, float f4, boolean z2) {
            return view.dispatchNestedFling(f3, f4, z2);
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static boolean m27995d(@NonNull View view, float f3, float f4) {
            return view.dispatchNestedPreFling(f3, f4);
        }

        @DoNotInline
        /* JADX INFO: renamed from: e */
        static boolean m27996e(View view, int i3, int i4, int[] iArr, int[] iArr2) {
            return view.dispatchNestedPreScroll(i3, i4, iArr, iArr2);
        }

        @DoNotInline
        /* JADX INFO: renamed from: f */
        static boolean m27997f(View view, int i3, int i4, int i5, int i6, int[] iArr) {
            return view.dispatchNestedScroll(i3, i4, i5, i6, iArr);
        }

        @DoNotInline
        /* JADX INFO: renamed from: g */
        static ColorStateList m27998g(View view) {
            return view.getBackgroundTintList();
        }

        @DoNotInline
        /* JADX INFO: renamed from: h */
        static PorterDuff.Mode m27999h(View view) {
            return view.getBackgroundTintMode();
        }

        @DoNotInline
        /* JADX INFO: renamed from: i */
        static float m28000i(View view) {
            return view.getElevation();
        }

        @Nullable
        @DoNotInline
        /* JADX INFO: renamed from: j */
        public static WindowInsetsCompat m28001j(@NonNull View view) {
            return WindowInsetsCompat.Api21ReflectionHolder.m28208a(view);
        }

        @DoNotInline
        /* JADX INFO: renamed from: k */
        static String m28002k(View view) {
            return view.getTransitionName();
        }

        @DoNotInline
        /* JADX INFO: renamed from: l */
        static float m28003l(View view) {
            return view.getTranslationZ();
        }

        @DoNotInline
        /* JADX INFO: renamed from: m */
        static float m28004m(@NonNull View view) {
            return view.getZ();
        }

        @DoNotInline
        /* JADX INFO: renamed from: n */
        static boolean m28005n(View view) {
            return view.hasNestedScrollingParent();
        }

        @DoNotInline
        /* JADX INFO: renamed from: o */
        static boolean m28006o(View view) {
            return view.isImportantForAccessibility();
        }

        @DoNotInline
        /* JADX INFO: renamed from: p */
        static boolean m28007p(View view) {
            return view.isNestedScrollingEnabled();
        }

        @DoNotInline
        /* JADX INFO: renamed from: q */
        static void m28008q(View view, ColorStateList colorStateList) {
            view.setBackgroundTintList(colorStateList);
        }

        @DoNotInline
        /* JADX INFO: renamed from: r */
        static void m28009r(View view, PorterDuff.Mode mode) {
            view.setBackgroundTintMode(mode);
        }

        @DoNotInline
        /* JADX INFO: renamed from: s */
        static void m28010s(View view, float f3) {
            view.setElevation(f3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: t */
        static void m28011t(View view, boolean z2) {
            view.setNestedScrollingEnabled(z2);
        }

        @DoNotInline
        /* JADX INFO: renamed from: u */
        static void m28012u(@NonNull final View view, @Nullable final OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
            if (Build.VERSION.SDK_INT < 30) {
                view.setTag(R.id.f34995Z, onApplyWindowInsetsListener);
            }
            if (onApplyWindowInsetsListener == null) {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(R.id.f35009g0));
            } else {
                view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: androidx.core.view.ViewCompat.Api21Impl.1

                    /* JADX INFO: renamed from: a */
                    WindowInsetsCompat f35989a = null;

                    @Override // android.view.View.OnApplyWindowInsetsListener
                    public WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                        WindowInsetsCompat windowInsetsCompatM28184z = WindowInsetsCompat.m28184z(windowInsets, view2);
                        int i3 = Build.VERSION.SDK_INT;
                        if (i3 < 30) {
                            Api21Impl.m27992a(windowInsets, view);
                            if (windowInsetsCompatM28184z.equals(this.f35989a)) {
                                return onApplyWindowInsetsListener.mo721a(view2, windowInsetsCompatM28184z).m28207x();
                            }
                        }
                        this.f35989a = windowInsetsCompatM28184z;
                        WindowInsetsCompat windowInsetsCompatMo721a = onApplyWindowInsetsListener.mo721a(view2, windowInsetsCompatM28184z);
                        if (i3 >= 30) {
                            return windowInsetsCompatMo721a.m28207x();
                        }
                        ViewCompat.m27950s0(view2);
                        return windowInsetsCompatMo721a.m28207x();
                    }
                });
            }
        }

        @DoNotInline
        /* JADX INFO: renamed from: v */
        static void m28013v(View view, String str) {
            view.setTransitionName(str);
        }

        @DoNotInline
        /* JADX INFO: renamed from: w */
        static void m28014w(View view, float f3) {
            view.setTranslationZ(f3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: x */
        static void m28015x(@NonNull View view, float f3) {
            view.setZ(f3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: y */
        static boolean m28016y(View view, int i3) {
            return view.startNestedScroll(i3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: z */
        static void m28017z(View view) {
            view.stopNestedScroll();
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @RequiresApi
    private static class Api23Impl {
        @Nullable
        /* JADX INFO: renamed from: a */
        public static WindowInsetsCompat m28018a(@NonNull View view) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return null;
            }
            WindowInsetsCompat windowInsetsCompatM28183y = WindowInsetsCompat.m28183y(rootWindowInsets);
            windowInsetsCompatM28183y.m28205v(windowInsetsCompatM28183y);
            windowInsetsCompatM28183y.m28188d(view.getRootView());
            return windowInsetsCompatM28183y;
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static int m28019b(@NonNull View view) {
            return view.getScrollIndicators();
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static void m28020c(@NonNull View view, int i3) {
            view.setScrollIndicators(i3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static void m28021d(@NonNull View view, int i3, int i4) {
            view.setScrollIndicators(i3, i4);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @RequiresApi
    static class Api24Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m28022a(@NonNull View view) {
            view.cancelDragAndDrop();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static void m28023b(View view) {
            view.dispatchFinishTemporaryDetach();
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static void m28024c(View view) {
            view.dispatchStartTemporaryDetach();
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static void m28025d(@NonNull View view, PointerIcon pointerIcon) {
            view.setPointerIcon(pointerIcon);
        }

        @DoNotInline
        /* JADX INFO: renamed from: e */
        static boolean m28026e(@NonNull View view, @Nullable ClipData clipData, @NonNull View.DragShadowBuilder dragShadowBuilder, @Nullable Object obj, int i3) {
            return view.startDragAndDrop(clipData, dragShadowBuilder, obj, i3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: f */
        static void m28027f(@NonNull View view, @NonNull View.DragShadowBuilder dragShadowBuilder) {
            view.updateDragShadow(dragShadowBuilder);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @RequiresApi
    static class Api26Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m28028a(@NonNull View view, Collection<View> collection, int i3) {
            view.addKeyboardNavigationClusters(collection, i3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        public static AutofillId m28029b(View view) {
            return view.getAutofillId();
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static int m28030c(View view) {
            return view.getImportantForAutofill();
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static int m28031d(@NonNull View view) {
            return view.getNextClusterForwardId();
        }

        @DoNotInline
        /* JADX INFO: renamed from: e */
        static boolean m28032e(@NonNull View view) {
            return view.hasExplicitFocusable();
        }

        @DoNotInline
        /* JADX INFO: renamed from: f */
        static boolean m28033f(@NonNull View view) {
            return view.isFocusedByDefault();
        }

        @DoNotInline
        /* JADX INFO: renamed from: g */
        static boolean m28034g(View view) {
            return view.isImportantForAutofill();
        }

        @DoNotInline
        /* JADX INFO: renamed from: h */
        static boolean m28035h(@NonNull View view) {
            return view.isKeyboardNavigationCluster();
        }

        @DoNotInline
        /* JADX INFO: renamed from: i */
        static View m28036i(@NonNull View view, View view2, int i3) {
            return view.keyboardNavigationClusterSearch(view2, i3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: j */
        static boolean m28037j(@NonNull View view) {
            return view.restoreDefaultFocus();
        }

        @DoNotInline
        /* JADX INFO: renamed from: k */
        static void m28038k(@NonNull View view, String... strArr) {
            view.setAutofillHints(strArr);
        }

        @DoNotInline
        /* JADX INFO: renamed from: l */
        static void m28039l(@NonNull View view, boolean z2) {
            view.setFocusedByDefault(z2);
        }

        @DoNotInline
        /* JADX INFO: renamed from: m */
        static void m28040m(View view, int i3) {
            view.setImportantForAutofill(i3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: n */
        static void m28041n(@NonNull View view, boolean z2) {
            view.setKeyboardNavigationCluster(z2);
        }

        @DoNotInline
        /* JADX INFO: renamed from: o */
        static void m28042o(View view, int i3) {
            view.setNextClusterForwardId(i3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: p */
        static void m28043p(@NonNull View view, CharSequence charSequence) {
            view.setTooltipText(charSequence);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @RequiresApi
    static class Api28Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m28044a(@NonNull View view, @NonNull final OnUnhandledKeyEventListenerCompat onUnhandledKeyEventListenerCompat) {
            SimpleArrayMap simpleArrayMap = (SimpleArrayMap) view.getTag(R.id.f35007f0);
            if (simpleArrayMap == null) {
                simpleArrayMap = new SimpleArrayMap();
                view.setTag(R.id.f35007f0, simpleArrayMap);
            }
            Objects.requireNonNull(onUnhandledKeyEventListenerCompat);
            View.OnUnhandledKeyEventListener onUnhandledKeyEventListener = new View.OnUnhandledKeyEventListener() { // from class: androidx.core.view.y
                @Override // android.view.View.OnUnhandledKeyEventListener
                public final boolean onUnhandledKeyEvent(View view2, KeyEvent keyEvent) {
                    return onUnhandledKeyEventListenerCompat.onUnhandledKeyEvent(view2, keyEvent);
                }
            };
            simpleArrayMap.put(onUnhandledKeyEventListenerCompat, onUnhandledKeyEventListener);
            view.addOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static CharSequence m28045b(View view) {
            return view.getAccessibilityPaneTitle();
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static boolean m28046c(View view) {
            return view.isAccessibilityHeading();
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static boolean m28047d(View view) {
            return view.isScreenReaderFocusable();
        }

        @DoNotInline
        /* JADX INFO: renamed from: e */
        static void m28048e(@NonNull View view, @NonNull OnUnhandledKeyEventListenerCompat onUnhandledKeyEventListenerCompat) {
            View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
            SimpleArrayMap simpleArrayMap = (SimpleArrayMap) view.getTag(R.id.f35007f0);
            if (simpleArrayMap == null || (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) simpleArrayMap.get(onUnhandledKeyEventListenerCompat)) == null) {
                return;
            }
            view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
        }

        @DoNotInline
        /* JADX INFO: renamed from: f */
        static <T> T m28049f(View view, int i3) {
            return (T) view.requireViewById(i3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: g */
        static void m28050g(View view, boolean z2) {
            view.setAccessibilityHeading(z2);
        }

        @DoNotInline
        /* JADX INFO: renamed from: h */
        static void m28051h(View view, CharSequence charSequence) {
            view.setAccessibilityPaneTitle(charSequence);
        }

        @DoNotInline
        /* JADX INFO: renamed from: i */
        public static void m28052i(View view, AutofillIdCompat autofillIdCompat) {
            view.setAutofillId(autofillIdCompat == null ? null : autofillIdCompat.m28518a());
        }

        @DoNotInline
        /* JADX INFO: renamed from: j */
        static void m28053j(View view, boolean z2) {
            view.setScreenReaderFocusable(z2);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @RequiresApi
    private static class Api29Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static View.AccessibilityDelegate m28054a(View view) {
            return view.getAccessibilityDelegate();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static ContentCaptureSession m28055b(View view) {
            return view.getContentCaptureSession();
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static List<Rect> m28056c(View view) {
            return view.getSystemGestureExclusionRects();
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static void m28057d(@NonNull View view, @NonNull Context context, @NonNull int[] iArr, @Nullable AttributeSet attributeSet, @NonNull TypedArray typedArray, int i3, int i4) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i3, i4);
        }

        @DoNotInline
        /* JADX INFO: renamed from: e */
        static void m28058e(View view, ContentCaptureSessionCompat contentCaptureSessionCompat) {
            view.setContentCaptureSession(contentCaptureSessionCompat == null ? null : contentCaptureSessionCompat.m28523a());
        }

        @DoNotInline
        /* JADX INFO: renamed from: f */
        static void m28059f(View view, List<Rect> list) {
            view.setSystemGestureExclusionRects(list);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @RequiresApi
    private static class Api30Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static int m28060a(View view) {
            return view.getImportantForContentCapture();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static CharSequence m28061b(View view) {
            return view.getStateDescription();
        }

        @Nullable
        /* JADX INFO: renamed from: c */
        public static WindowInsetsControllerCompat m28062c(@NonNull View view) {
            WindowInsetsController windowInsetsController = view.getWindowInsetsController();
            if (windowInsetsController != null) {
                return WindowInsetsControllerCompat.m28260g(windowInsetsController);
            }
            return null;
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static boolean m28063d(View view) {
            return view.isImportantForContentCapture();
        }

        @DoNotInline
        /* JADX INFO: renamed from: e */
        static void m28064e(View view, int i3) {
            view.setImportantForContentCapture(i3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: f */
        static void m28065f(View view, CharSequence charSequence) {
            view.setStateDescription(charSequence);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @RequiresApi
    private static final class Api31Impl {
        @Nullable
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static String[] m28066a(@NonNull View view) {
            return view.getReceiveContentMimeTypes();
        }

        @Nullable
        @DoNotInline
        /* JADX INFO: renamed from: b */
        public static ContentInfoCompat m28067b(@NonNull View view, @NonNull ContentInfoCompat contentInfoCompat) {
            ContentInfo contentInfoM27708h = contentInfoCompat.m27708h();
            ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoM27708h);
            if (contentInfoPerformReceiveContent == null) {
                return null;
            }
            return contentInfoPerformReceiveContent == contentInfoM27708h ? contentInfoCompat : ContentInfoCompat.m27704i(contentInfoPerformReceiveContent);
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        public static void m28068c(@NonNull View view, @Nullable String[] strArr, @Nullable OnReceiveContentListener onReceiveContentListener) {
            if (onReceiveContentListener == null) {
                view.setOnReceiveContentListener(strArr, null);
            } else {
                view.setOnReceiveContentListener(strArr, new OnReceiveContentListenerAdapter(onReceiveContentListener));
            }
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface FocusDirection {
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface FocusRealDirection {
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface FocusRelativeDirection {
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface NestedScrollType {
    }

    /* JADX INFO: loaded from: classes5.dex */
    @RequiresApi
    private static final class OnReceiveContentListenerAdapter implements android.view.OnReceiveContentListener {

        /* JADX INFO: renamed from: a */
        private final OnReceiveContentListener f35992a;

        OnReceiveContentListenerAdapter(OnReceiveContentListener onReceiveContentListener) {
            this.f35992a = onReceiveContentListener;
        }

        @Override // android.view.OnReceiveContentListener
        public ContentInfo onReceiveContent(View view, ContentInfo contentInfo) {
            ContentInfoCompat contentInfoCompatM27704i = ContentInfoCompat.m27704i(contentInfo);
            ContentInfoCompat contentInfoCompatMo27829a = this.f35992a.mo27829a(view, contentInfoCompatM27704i);
            if (contentInfoCompatMo27829a == null) {
                return null;
            }
            return contentInfoCompatMo27829a == contentInfoCompatM27704i ? contentInfo : contentInfoCompatMo27829a.m27708h();
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public interface OnUnhandledKeyEventListenerCompat {
        boolean onUnhandledKeyEvent(View view, KeyEvent keyEvent);
    }

    /* JADX INFO: loaded from: classes10.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ScrollAxis {
    }

    /* JADX INFO: loaded from: classes10.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ScrollIndicators {
    }

    /* JADX INFO: loaded from: classes3.dex */
    static class UnhandledKeyEventManager {

        /* JADX INFO: renamed from: d */
        private static final ArrayList f35993d = new ArrayList();

        /* JADX INFO: renamed from: a */
        private WeakHashMap f35994a = null;

        /* JADX INFO: renamed from: b */
        private SparseArray f35995b = null;

        /* JADX INFO: renamed from: c */
        private WeakReference f35996c = null;

        UnhandledKeyEventManager() {
        }

        /* JADX INFO: renamed from: a */
        static UnhandledKeyEventManager m28069a(View view) {
            UnhandledKeyEventManager unhandledKeyEventManager = (UnhandledKeyEventManager) view.getTag(R.id.f35005e0);
            if (unhandledKeyEventManager != null) {
                return unhandledKeyEventManager;
            }
            UnhandledKeyEventManager unhandledKeyEventManager2 = new UnhandledKeyEventManager();
            view.setTag(R.id.f35005e0, unhandledKeyEventManager2);
            return unhandledKeyEventManager2;
        }

        /* JADX INFO: renamed from: c */
        private View m28070c(View view, KeyEvent keyEvent) {
            WeakHashMap weakHashMap = this.f35994a;
            if (weakHashMap != null && weakHashMap.containsKey(view)) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                        View viewM28070c = m28070c(viewGroup.getChildAt(childCount), keyEvent);
                        if (viewM28070c != null) {
                            return viewM28070c;
                        }
                    }
                }
                if (m28072e(view, keyEvent)) {
                    return view;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: d */
        private SparseArray m28071d() {
            if (this.f35995b == null) {
                this.f35995b = new SparseArray();
            }
            return this.f35995b;
        }

        /* JADX INFO: renamed from: e */
        private boolean m28072e(View view, KeyEvent keyEvent) {
            ArrayList arrayList = (ArrayList) view.getTag(R.id.f35007f0);
            if (arrayList == null) {
                return false;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (((OnUnhandledKeyEventListenerCompat) arrayList.get(size)).onUnhandledKeyEvent(view, keyEvent)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: g */
        private void m28073g() {
            WeakHashMap weakHashMap = this.f35994a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList arrayList = f35993d;
            if (arrayList.isEmpty()) {
                return;
            }
            synchronized (arrayList) {
                try {
                    if (this.f35994a == null) {
                        this.f35994a = new WeakHashMap();
                    }
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        ArrayList arrayList2 = f35993d;
                        View view = (View) ((WeakReference) arrayList2.get(size)).get();
                        if (view == null) {
                            arrayList2.remove(size);
                        } else {
                            this.f35994a.put(view, Boolean.TRUE);
                            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                                this.f35994a.put((View) parent, Boolean.TRUE);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        boolean m28074b(View view, KeyEvent keyEvent) {
            if (keyEvent.getAction() == 0) {
                m28073g();
            }
            View viewM28070c = m28070c(view, keyEvent);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (viewM28070c != null && !KeyEvent.isModifierKey(keyCode)) {
                    m28071d().put(keyCode, new WeakReference(viewM28070c));
                }
            }
            return viewM28070c != null;
        }

        /* JADX INFO: renamed from: f */
        boolean m28075f(KeyEvent keyEvent) {
            WeakReference weakReference;
            int iIndexOfKey;
            WeakReference weakReference2 = this.f35996c;
            if (weakReference2 != null && weakReference2.get() == keyEvent) {
                return false;
            }
            this.f35996c = new WeakReference(keyEvent);
            SparseArray sparseArrayM28071d = m28071d();
            if (keyEvent.getAction() != 1 || (iIndexOfKey = sparseArrayM28071d.indexOfKey(keyEvent.getKeyCode())) < 0) {
                weakReference = null;
            } else {
                weakReference = (WeakReference) sparseArrayM28071d.valueAt(iIndexOfKey);
                sparseArrayM28071d.removeAt(iIndexOfKey);
            }
            if (weakReference == null) {
                weakReference = (WeakReference) sparseArrayM28071d.get(keyEvent.getKeyCode());
            }
            if (weakReference == null) {
                return false;
            }
            View view = (View) weakReference.get();
            if (view != null && view.isAttachedToWindow()) {
                m28072e(view, keyEvent);
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: A */
    private static Rect m27860A() {
        if (f35980d == null) {
            f35980d = new ThreadLocal();
        }
        Rect rect = (Rect) f35980d.get();
        if (rect == null) {
            rect = new Rect();
            f35980d.set(rect);
        }
        rect.setEmpty();
        return rect;
    }

    /* JADX INFO: renamed from: A0 */
    public static void m27861A0(View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: B */
    private static OnReceiveContentViewBehavior m27862B(View view) {
        return view instanceof OnReceiveContentViewBehavior ? (OnReceiveContentViewBehavior) view : f35982f;
    }

    /* JADX INFO: renamed from: B0 */
    public static void m27863B0(View view, ColorStateList colorStateList) {
        int i3 = Build.VERSION.SDK_INT;
        Api21Impl.m28008q(view, colorStateList);
        if (i3 == 21) {
            Drawable background = view.getBackground();
            boolean z2 = (Api21Impl.m27998g(view) == null && Api21Impl.m27999h(view) == null) ? false : true;
            if (background == null || !z2) {
                return;
            }
            if (background.isStateful()) {
                background.setState(view.getDrawableState());
            }
            view.setBackground(background);
        }
    }

    /* JADX INFO: renamed from: C */
    public static boolean m27864C(View view) {
        return view.getFitsSystemWindows();
    }

    /* JADX INFO: renamed from: C0 */
    public static void m27865C0(View view, PorterDuff.Mode mode) {
        int i3 = Build.VERSION.SDK_INT;
        Api21Impl.m28009r(view, mode);
        if (i3 == 21) {
            Drawable background = view.getBackground();
            boolean z2 = (Api21Impl.m27998g(view) == null && Api21Impl.m27999h(view) == null) ? false : true;
            if (background == null || !z2) {
                return;
            }
            if (background.isStateful()) {
                background.setState(view.getDrawableState());
            }
            view.setBackground(background);
        }
    }

    /* JADX INFO: renamed from: D */
    public static int m27866D(View view) {
        return view.getImportantForAccessibility();
    }

    /* JADX INFO: renamed from: D0 */
    public static void m27867D0(View view, Rect rect) {
        view.setClipBounds(rect);
    }

    /* JADX INFO: renamed from: E */
    public static int m27868E(View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return Api26Impl.m28030c(view);
        }
        return 0;
    }

    /* JADX INFO: renamed from: E0 */
    public static void m27869E0(View view, float f3) {
        Api21Impl.m28010s(view, f3);
    }

    /* JADX INFO: renamed from: F */
    public static int m27870F(View view) {
        return view.getLayoutDirection();
    }

    /* JADX INFO: renamed from: F0 */
    public static void m27871F0(View view, boolean z2) {
        view.setFitsSystemWindows(z2);
    }

    /* JADX INFO: renamed from: G */
    public static int m27872G(View view) {
        return view.getMinimumHeight();
    }

    /* JADX INFO: renamed from: G0 */
    public static void m27873G0(View view, int i3) {
        view.setImportantForAccessibility(i3);
    }

    /* JADX INFO: renamed from: H */
    public static int m27874H(View view) {
        return view.getMinimumWidth();
    }

    /* JADX INFO: renamed from: H0 */
    private static void m27875H0(View view) {
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    /* JADX INFO: renamed from: I */
    public static String[] m27876I(View view) {
        return Build.VERSION.SDK_INT >= 31 ? Api31Impl.m28066a(view) : (String[]) view.getTag(R.id.f34999b0);
    }

    /* JADX INFO: renamed from: I0 */
    public static void m27877I0(View view, int i3) {
        if (Build.VERSION.SDK_INT >= 26) {
            Api26Impl.m28040m(view, i3);
        }
    }

    /* JADX INFO: renamed from: J */
    public static int m27878J(View view) {
        return view.getPaddingEnd();
    }

    /* JADX INFO: renamed from: J0 */
    public static void m27879J0(View view, int i3) {
        view.setLabelFor(i3);
    }

    /* JADX INFO: renamed from: K */
    public static int m27880K(View view) {
        return view.getPaddingStart();
    }

    /* JADX INFO: renamed from: K0 */
    public static void m27881K0(View view, Paint paint) {
        view.setLayerPaint(paint);
    }

    /* JADX INFO: renamed from: L */
    public static ViewParent m27882L(View view) {
        return view.getParentForAccessibility();
    }

    /* JADX INFO: renamed from: L0 */
    public static void m27883L0(View view, int i3) {
        view.setLayoutDirection(i3);
    }

    /* JADX INFO: renamed from: M */
    public static WindowInsetsCompat m27884M(View view) {
        return Build.VERSION.SDK_INT >= 23 ? Api23Impl.m28018a(view) : Api21Impl.m28001j(view);
    }

    /* JADX INFO: renamed from: M0 */
    public static void m27885M0(View view, boolean z2) {
        Api21Impl.m28011t(view, z2);
    }

    /* JADX INFO: renamed from: N */
    public static CharSequence m27886N(View view) {
        return (CharSequence) m27909Y0().m27987e(view);
    }

    /* JADX INFO: renamed from: N0 */
    public static void m27887N0(View view, OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        Api21Impl.m28012u(view, onApplyWindowInsetsListener);
    }

    /* JADX INFO: renamed from: O */
    public static String m27888O(View view) {
        return Api21Impl.m28002k(view);
    }

    /* JADX INFO: renamed from: O0 */
    public static void m27889O0(View view, int i3, int i4, int i5, int i6) {
        view.setPaddingRelative(i3, i4, i5, i6);
    }

    /* JADX INFO: renamed from: P */
    public static float m27890P(View view) {
        return Api21Impl.m28003l(view);
    }

    /* JADX INFO: renamed from: P0 */
    public static void m27891P0(View view, PointerIconCompat pointerIconCompat) {
        if (Build.VERSION.SDK_INT >= 24) {
            Api24Impl.m28025d(view, AbstractC2148w.m28608a(pointerIconCompat != null ? pointerIconCompat.m27833a() : null));
        }
    }

    /* JADX INFO: renamed from: Q */
    public static WindowInsetsControllerCompat m27892Q(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return Api30Impl.m28062c(view);
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                Window window = ((Activity) context).getWindow();
                if (window != null) {
                    return WindowCompat.m28142a(window, view);
                }
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: Q0 */
    public static void m27893Q0(View view, boolean z2) {
        m27956v0().m27988f(view, Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: R */
    public static int m27894R(View view) {
        return view.getWindowSystemUiVisibility();
    }

    /* JADX INFO: renamed from: R0 */
    public static void m27895R0(View view, int i3, int i4) {
        if (Build.VERSION.SDK_INT >= 23) {
            Api23Impl.m28021d(view, i3, i4);
        }
    }

    /* JADX INFO: renamed from: S */
    public static float m27896S(View view) {
        return Api21Impl.m28004m(view);
    }

    /* JADX INFO: renamed from: S0 */
    public static void m27897S0(View view, CharSequence charSequence) {
        m27909Y0().m27988f(view, charSequence);
    }

    /* JADX INFO: renamed from: T */
    public static boolean m27898T(View view) {
        return m27947r(view) != null;
    }

    /* JADX INFO: renamed from: T0 */
    public static void m27899T0(View view, String str) {
        Api21Impl.m28013v(view, str);
    }

    /* JADX INFO: renamed from: U */
    public static boolean m27900U(View view) {
        return view.hasOnClickListeners();
    }

    /* JADX INFO: renamed from: U0 */
    public static void m27901U0(View view, float f3) {
        Api21Impl.m28014w(view, f3);
    }

    /* JADX INFO: renamed from: V */
    public static boolean m27902V(View view) {
        return view.hasOverlappingRendering();
    }

    /* JADX INFO: renamed from: V0 */
    public static void m27903V0(View view, WindowInsetsAnimationCompat.Callback callback) {
        WindowInsetsAnimationCompat.m28147d(view, callback);
    }

    /* JADX INFO: renamed from: W */
    public static boolean m27904W(View view) {
        return view.hasTransientState();
    }

    /* JADX INFO: renamed from: W0 */
    public static void m27905W0(View view, float f3) {
        Api21Impl.m28015x(view, f3);
    }

    /* JADX INFO: renamed from: X */
    public static boolean m27906X(View view) {
        Boolean bool = (Boolean) m27915b().m27987e(view);
        return bool != null && bool.booleanValue();
    }

    /* JADX INFO: renamed from: X0 */
    public static boolean m27907X0(View view, int i3) {
        return Api21Impl.m28016y(view, i3);
    }

    /* JADX INFO: renamed from: Y */
    public static boolean m27908Y(View view) {
        return view.isAttachedToWindow();
    }

    /* JADX INFO: renamed from: Y0 */
    private static AccessibilityViewProperty m27909Y0() {
        return new AccessibilityViewProperty<CharSequence>(R.id.f35003d0, CharSequence.class, 64, 30) { // from class: androidx.core.view.ViewCompat.3
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.core.view.ViewCompat.AccessibilityViewProperty
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public CharSequence mo27965c(View view) {
                return Api30Impl.m28061b(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.core.view.ViewCompat.AccessibilityViewProperty
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public void mo27966d(View view, CharSequence charSequence) {
                Api30Impl.m28065f(view, charSequence);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.core.view.ViewCompat.AccessibilityViewProperty
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public boolean mo27967g(CharSequence charSequence, CharSequence charSequence2) {
                return !TextUtils.equals(charSequence, charSequence2);
            }
        };
    }

    /* JADX INFO: renamed from: Z */
    public static boolean m27910Z(View view) {
        return view.isLaidOut();
    }

    /* JADX INFO: renamed from: Z0 */
    public static void m27911Z0(View view) {
        Api21Impl.m28017z(view);
    }

    /* JADX INFO: renamed from: a0 */
    public static boolean m27913a0(View view) {
        return Api21Impl.m28007p(view);
    }

    /* JADX INFO: renamed from: a1 */
    private static void m27914a1(View view) {
        float translationY = view.getTranslationY();
        view.setTranslationY(1.0f + translationY);
        view.setTranslationY(translationY);
    }

    /* JADX INFO: renamed from: b */
    private static AccessibilityViewProperty m27915b() {
        return new AccessibilityViewProperty<Boolean>(R.id.f34993X, Boolean.class, 28) { // from class: androidx.core.view.ViewCompat.4
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.core.view.ViewCompat.AccessibilityViewProperty
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public Boolean mo27965c(View view) {
                return Boolean.valueOf(Api28Impl.m28046c(view));
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.core.view.ViewCompat.AccessibilityViewProperty
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public void mo27966d(View view, Boolean bool) {
                Api28Impl.m28050g(view, bool.booleanValue());
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.core.view.ViewCompat.AccessibilityViewProperty
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public boolean mo27967g(Boolean bool, Boolean bool2) {
                return !m27986a(bool, bool2);
            }
        };
    }

    /* JADX INFO: renamed from: b0 */
    public static boolean m27916b0(View view) {
        return view.isPaddingRelative();
    }

    /* JADX INFO: renamed from: c */
    public static int m27917c(View view, CharSequence charSequence, AccessibilityViewCommand accessibilityViewCommand) {
        int iM27955v = m27955v(view, charSequence);
        if (iM27955v != -1) {
            m27919d(view, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(iM27955v, charSequence, accessibilityViewCommand));
        }
        return iM27955v;
    }

    /* JADX INFO: renamed from: c0 */
    public static boolean m27918c0(View view) {
        Boolean bool = (Boolean) m27956v0().m27987e(view);
        return bool != null && bool.booleanValue();
    }

    /* JADX INFO: renamed from: d */
    private static void m27919d(View view, AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat) {
        m27941o(view);
        m27946q0(accessibilityActionCompat.m28403b(), view);
        m27953u(view).add(accessibilityActionCompat);
        m27922e0(view, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d0 */
    public static /* synthetic */ ContentInfoCompat m27920d0(ContentInfoCompat contentInfoCompat) {
        return contentInfoCompat;
    }

    /* JADX INFO: renamed from: e */
    public static ViewPropertyAnimatorCompat m27921e(View view) {
        if (f35977a == null) {
            f35977a = new WeakHashMap();
        }
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = (ViewPropertyAnimatorCompat) f35977a.get(view);
        if (viewPropertyAnimatorCompat != null) {
            return viewPropertyAnimatorCompat;
        }
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompat2 = new ViewPropertyAnimatorCompat(view);
        f35977a.put(view, viewPropertyAnimatorCompat2);
        return viewPropertyAnimatorCompat2;
    }

    /* JADX INFO: renamed from: e0 */
    static void m27922e0(View view, int i3) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z2 = m27951t(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z2) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z2 ? 32 : C13781a.f101803n);
                accessibilityEventObtain.setContentChangeTypes(i3);
                if (z2) {
                    accessibilityEventObtain.getText().add(m27951t(view));
                    m27875H0(view);
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i3 == 32) {
                AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
                view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
                accessibilityEventObtain2.setEventType(32);
                accessibilityEventObtain2.setContentChangeTypes(i3);
                accessibilityEventObtain2.setSource(view);
                view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
                accessibilityEventObtain2.getText().add(m27951t(view));
                accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
                return;
            }
            if (view.getParent() != null) {
                try {
                    view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i3);
                } catch (AbstractMethodError e3) {
                    Log.e("ViewCompat", view.getParent().getClass().getSimpleName() + " does not fully implement ViewParent", e3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static boolean m27923f(View view, int i3) {
        return view.canScrollVertically(i3);
    }

    /* JADX INFO: renamed from: f0 */
    public static void m27924f0(View view, int i3) {
        boolean z2;
        if (Build.VERSION.SDK_INT >= 23) {
            view.offsetLeftAndRight(i3);
            return;
        }
        Rect rectM27860A = m27860A();
        Object parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            rectM27860A.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            z2 = !rectM27860A.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        } else {
            z2 = false;
        }
        m27925g(view, i3);
        if (z2 && rectM27860A.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
            ((View) parent).invalidate(rectM27860A);
        }
    }

    /* JADX INFO: renamed from: g */
    private static void m27925g(View view, int i3) {
        view.offsetLeftAndRight(i3);
        if (view.getVisibility() == 0) {
            m27914a1(view);
            Object parent = view.getParent();
            if (parent instanceof View) {
                m27914a1((View) parent);
            }
        }
    }

    /* JADX INFO: renamed from: g0 */
    public static void m27926g0(View view, int i3) {
        boolean z2;
        if (Build.VERSION.SDK_INT >= 23) {
            view.offsetTopAndBottom(i3);
            return;
        }
        Rect rectM27860A = m27860A();
        Object parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            rectM27860A.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            z2 = !rectM27860A.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        } else {
            z2 = false;
        }
        m27927h(view, i3);
        if (z2 && rectM27860A.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
            ((View) parent).invalidate(rectM27860A);
        }
    }

    /* JADX INFO: renamed from: h */
    private static void m27927h(View view, int i3) {
        view.offsetTopAndBottom(i3);
        if (view.getVisibility() == 0) {
            m27914a1(view);
            Object parent = view.getParent();
            if (parent instanceof View) {
                m27914a1((View) parent);
            }
        }
    }

    /* JADX INFO: renamed from: h0 */
    public static WindowInsetsCompat m27928h0(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsets windowInsetsM28207x = windowInsetsCompat.m28207x();
        if (windowInsetsM28207x != null) {
            WindowInsets windowInsetsM27990b = Api20Impl.m27990b(view, windowInsetsM28207x);
            if (!windowInsetsM27990b.equals(windowInsetsM28207x)) {
                return WindowInsetsCompat.m28184z(windowInsetsM27990b, view);
            }
        }
        return windowInsetsCompat;
    }

    /* JADX INFO: renamed from: i */
    public static WindowInsetsCompat m27929i(View view, WindowInsetsCompat windowInsetsCompat, Rect rect) {
        return Api21Impl.m27993b(view, windowInsetsCompat, rect);
    }

    /* JADX INFO: renamed from: i0 */
    public static void m27930i0(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoCompat.m28369f1());
    }

    /* JADX INFO: renamed from: j */
    public static WindowInsetsCompat m27931j(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsets windowInsetsM28207x = windowInsetsCompat.m28207x();
        if (windowInsetsM28207x != null) {
            WindowInsets windowInsetsM27989a = Api20Impl.m27989a(view, windowInsetsM28207x);
            if (!windowInsetsM27989a.equals(windowInsetsM28207x)) {
                return WindowInsetsCompat.m28184z(windowInsetsM27989a, view);
            }
        }
        return windowInsetsCompat;
    }

    /* JADX INFO: renamed from: j0 */
    private static AccessibilityViewProperty m27932j0() {
        return new AccessibilityViewProperty<CharSequence>(R.id.f34994Y, CharSequence.class, 8, 28) { // from class: androidx.core.view.ViewCompat.2
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.core.view.ViewCompat.AccessibilityViewProperty
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public CharSequence mo27965c(View view) {
                return Api28Impl.m28045b(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.core.view.ViewCompat.AccessibilityViewProperty
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public void mo27966d(View view, CharSequence charSequence) {
                Api28Impl.m28051h(view, charSequence);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.core.view.ViewCompat.AccessibilityViewProperty
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public boolean mo27967g(CharSequence charSequence, CharSequence charSequence2) {
                return !TextUtils.equals(charSequence, charSequence2);
            }
        };
    }

    /* JADX INFO: renamed from: k */
    public static boolean m27933k(View view, int i3, int i4, int i5, int i6, int[] iArr) {
        return Api21Impl.m27997f(view, i3, i4, i5, i6, iArr);
    }

    /* JADX INFO: renamed from: k0 */
    public static boolean m27934k0(View view, int i3, Bundle bundle) {
        return view.performAccessibilityAction(i3, bundle);
    }

    /* JADX INFO: renamed from: l */
    static boolean m27935l(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return UnhandledKeyEventManager.m28069a(view).m28074b(view, keyEvent);
    }

    /* JADX INFO: renamed from: l0 */
    public static ContentInfoCompat m27936l0(View view, ContentInfoCompat contentInfoCompat) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + contentInfoCompat + ", view=" + view.getClass().getSimpleName() + C14170v8.i.f104246d + view.getId() + C14170v8.i.f104248e);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return Api31Impl.m28067b(view, contentInfoCompat);
        }
        OnReceiveContentListener onReceiveContentListener = (OnReceiveContentListener) view.getTag(R.id.f34997a0);
        if (onReceiveContentListener == null) {
            return m27862B(view).mo1380a(contentInfoCompat);
        }
        ContentInfoCompat contentInfoCompatMo27829a = onReceiveContentListener.mo27829a(view, contentInfoCompat);
        if (contentInfoCompatMo27829a == null) {
            return null;
        }
        return m27862B(view).mo1380a(contentInfoCompatMo27829a);
    }

    /* JADX INFO: renamed from: m */
    static boolean m27937m(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return UnhandledKeyEventManager.m28069a(view).m28075f(keyEvent);
    }

    /* JADX INFO: renamed from: m0 */
    public static void m27938m0(View view) {
        view.postInvalidateOnAnimation();
    }

    /* JADX INFO: renamed from: n */
    public static void m27939n(View view) {
        m27941o(view);
    }

    /* JADX INFO: renamed from: n0 */
    public static void m27940n0(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    /* JADX INFO: renamed from: o */
    static void m27941o(View view) {
        AccessibilityDelegateCompat accessibilityDelegateCompatM27945q = m27945q(view);
        if (accessibilityDelegateCompatM27945q == null) {
            accessibilityDelegateCompatM27945q = new AccessibilityDelegateCompat();
        }
        m27958w0(view, accessibilityDelegateCompatM27945q);
    }

    /* JADX INFO: renamed from: o0 */
    public static void m27942o0(View view, Runnable runnable, long j3) {
        view.postOnAnimationDelayed(runnable, j3);
    }

    /* JADX INFO: renamed from: p */
    public static int m27943p() {
        return View.generateViewId();
    }

    /* JADX INFO: renamed from: p0 */
    public static void m27944p0(View view, int i3) {
        m27946q0(i3, view);
        m27922e0(view, 0);
    }

    /* JADX INFO: renamed from: q */
    public static AccessibilityDelegateCompat m27945q(View view) {
        View.AccessibilityDelegate accessibilityDelegateM27947r = m27947r(view);
        if (accessibilityDelegateM27947r == null) {
            return null;
        }
        return accessibilityDelegateM27947r instanceof AccessibilityDelegateCompat.AccessibilityDelegateAdapter ? ((AccessibilityDelegateCompat.AccessibilityDelegateAdapter) accessibilityDelegateM27947r).f35908a : new AccessibilityDelegateCompat(accessibilityDelegateM27947r);
    }

    /* JADX INFO: renamed from: q0 */
    private static void m27946q0(int i3, View view) {
        List listM27953u = m27953u(view);
        for (int i4 = 0; i4 < listM27953u.size(); i4++) {
            if (((AccessibilityNodeInfoCompat.AccessibilityActionCompat) listM27953u.get(i4)).m28403b() == i3) {
                listM27953u.remove(i4);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: r */
    private static View.AccessibilityDelegate m27947r(View view) {
        return Build.VERSION.SDK_INT >= 29 ? Api29Impl.m28054a(view) : m27949s(view);
    }

    /* JADX INFO: renamed from: r0 */
    public static void m27948r0(View view, AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat, CharSequence charSequence, AccessibilityViewCommand accessibilityViewCommand) {
        if (accessibilityViewCommand == null && charSequence == null) {
            m27944p0(view, accessibilityActionCompat.m28403b());
        } else {
            m27919d(view, accessibilityActionCompat.m28402a(charSequence, accessibilityViewCommand));
        }
    }

    /* JADX INFO: renamed from: s */
    private static View.AccessibilityDelegate m27949s(View view) {
        if (f35979c) {
            return null;
        }
        if (f35978b == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f35978b = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f35979c = true;
                return null;
            }
        }
        try {
            Object obj = f35978b.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            f35979c = true;
            return null;
        }
    }

    /* JADX INFO: renamed from: s0 */
    public static void m27950s0(View view) {
        Api20Impl.m27991c(view);
    }

    /* JADX INFO: renamed from: t */
    public static CharSequence m27951t(View view) {
        return (CharSequence) m27932j0().m27987e(view);
    }

    /* JADX INFO: renamed from: t0 */
    public static View m27952t0(View view, int i3) {
        if (Build.VERSION.SDK_INT >= 28) {
            return (View) Api28Impl.m28049f(view, i3);
        }
        View viewFindViewById = view.findViewById(i3);
        if (viewFindViewById != null) {
            return viewFindViewById;
        }
        throw new IllegalArgumentException("ID does not reference a View inside this View");
    }

    /* JADX INFO: renamed from: u */
    private static List m27953u(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(R.id.f34991V);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(R.id.f34991V, arrayList2);
        return arrayList2;
    }

    /* JADX INFO: renamed from: u0 */
    public static void m27954u0(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i3, int i4) {
        if (Build.VERSION.SDK_INT >= 29) {
            Api29Impl.m28057d(view, context, iArr, attributeSet, typedArray, i3, i4);
        }
    }

    /* JADX INFO: renamed from: v */
    private static int m27955v(View view, CharSequence charSequence) {
        List listM27953u = m27953u(view);
        for (int i3 = 0; i3 < listM27953u.size(); i3++) {
            if (TextUtils.equals(charSequence, ((AccessibilityNodeInfoCompat.AccessibilityActionCompat) listM27953u.get(i3)).m28404c())) {
                return ((AccessibilityNodeInfoCompat.AccessibilityActionCompat) listM27953u.get(i3)).m28403b();
            }
        }
        int i4 = 0;
        int i5 = -1;
        while (true) {
            int[] iArr = f35981e;
            if (i4 >= iArr.length || i5 != -1) {
                break;
            }
            int i6 = iArr[i4];
            boolean z2 = true;
            for (int i7 = 0; i7 < listM27953u.size(); i7++) {
                z2 &= ((AccessibilityNodeInfoCompat.AccessibilityActionCompat) listM27953u.get(i7)).m28403b() != i6;
            }
            if (z2) {
                i5 = i6;
            }
            i4++;
        }
        return i5;
    }

    /* JADX INFO: renamed from: v0 */
    private static AccessibilityViewProperty m27956v0() {
        return new AccessibilityViewProperty<Boolean>(R.id.f35001c0, Boolean.class, 28) { // from class: androidx.core.view.ViewCompat.1
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.core.view.ViewCompat.AccessibilityViewProperty
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public Boolean mo27965c(View view) {
                return Boolean.valueOf(Api28Impl.m28047d(view));
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.core.view.ViewCompat.AccessibilityViewProperty
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public void mo27966d(View view, Boolean bool) {
                Api28Impl.m28053j(view, bool.booleanValue());
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.core.view.ViewCompat.AccessibilityViewProperty
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public boolean mo27967g(Boolean bool, Boolean bool2) {
                return !m27986a(bool, bool2);
            }
        };
    }

    /* JADX INFO: renamed from: w */
    public static ColorStateList m27957w(View view) {
        return Api21Impl.m27998g(view);
    }

    /* JADX INFO: renamed from: w0 */
    public static void m27958w0(View view, AccessibilityDelegateCompat accessibilityDelegateCompat) {
        if (accessibilityDelegateCompat == null && (m27947r(view) instanceof AccessibilityDelegateCompat.AccessibilityDelegateAdapter)) {
            accessibilityDelegateCompat = new AccessibilityDelegateCompat();
        }
        m27875H0(view);
        view.setAccessibilityDelegate(accessibilityDelegateCompat == null ? null : accessibilityDelegateCompat.m27690d());
    }

    /* JADX INFO: renamed from: x */
    public static PorterDuff.Mode m27959x(View view) {
        return Api21Impl.m27999h(view);
    }

    /* JADX INFO: renamed from: x0 */
    public static void m27960x0(View view, boolean z2) {
        m27915b().m27988f(view, Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: y */
    public static Display m27961y(View view) {
        return view.getDisplay();
    }

    /* JADX INFO: renamed from: y0 */
    public static void m27962y0(View view, int i3) {
        view.setAccessibilityLiveRegion(i3);
    }

    /* JADX INFO: renamed from: z */
    public static float m27963z(View view) {
        return Api21Impl.m28000i(view);
    }

    /* JADX INFO: renamed from: z0 */
    public static void m27964z0(View view, CharSequence charSequence) {
        m27932j0().m27988f(view, charSequence);
        if (charSequence != null) {
            f35983g.m27983a(view);
        } else {
            f35983g.m27984d(view);
        }
    }
}
