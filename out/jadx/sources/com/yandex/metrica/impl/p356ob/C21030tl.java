package com.yandex.metrica.impl.p356ob;

import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.AbsoluteLayout;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.GridLayout;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TableLayout;
import android.widget.TextView;
import android.widget.Toolbar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.tl */
/* JADX INFO: loaded from: classes3.dex */
class C21030tl {

    /* JADX INFO: renamed from: l */
    @NonNull
    private static final List<Class> f148816l;

    /* JADX INFO: renamed from: m */
    @NonNull
    private static final List<Class> f148817m;

    /* JADX INFO: renamed from: a */
    @NonNull
    private final TreeSet<Float> f148818a = new TreeSet<>();

    /* JADX INFO: renamed from: b */
    @NonNull
    private final List<C19965El> f148819b = new ArrayList();

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20542bl f148820c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final List<InterfaceC19990Fl> f148821d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final List<InterfaceC20288Rk> f148822e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final C20788km f148823f;

    /* JADX INFO: renamed from: g */
    @NonNull
    private final C20338Tk f148824g;

    /* JADX INFO: renamed from: h */
    @NonNull
    private final C20543bm f148825h;

    /* JADX INFO: renamed from: i */
    @NonNull
    private final C20599dm f148826i;

    /* JADX INFO: renamed from: j */
    @NonNull
    private final C20439Xl f148827j;

    /* JADX INFO: renamed from: k */
    @NonNull
    private final C20842mm f148828k;

    static {
        ArrayList arrayList = new ArrayList();
        f148816l = arrayList;
        ArrayList arrayList2 = new ArrayList();
        f148817m = arrayList2;
        arrayList.add(ListView.class);
        arrayList.add(GridView.class);
        m133069a(arrayList, "androidx.recyclerview.widget.RecyclerView");
        m133069a(arrayList, "androidx.viewpager.widget.ViewPager");
        m133069a(arrayList, "androidx.viewpager2.widget.ViewPager2");
        m133069a(arrayList2, "androidx.coordinatorlayout.widget.CoordinatorLayout");
        m133069a(arrayList2, "androidx.drawerlayout.widget.DrawerLayout");
        m133069a(arrayList2, "androidx.slidingpanelayout.widget.SlidingPaneLayout");
        m133069a(arrayList2, "androidx.swiperefreshlayout.widget.SwipeRefreshLayout");
        m133069a(arrayList2, "androidx.core.widget.NestedScrollView");
        m133069a(arrayList2, "androidx.constraintlayout.widget.ConstraintLayout");
        m133069a(arrayList2, "androidx.appcompat.widget.ContentFrameLayout");
        arrayList2.add(AbsoluteLayout.class);
        arrayList2.add(FrameLayout.class);
        arrayList2.add(LinearLayout.class);
        arrayList2.add(RelativeLayout.class);
        arrayList2.add(TableLayout.class);
        arrayList2.add(ScrollView.class);
        arrayList2.add(GridLayout.class);
    }

    @VisibleForTesting
    C21030tl(@NonNull C20543bm c20543bm, @NonNull C20788km c20788km, @NonNull C20338Tk c20338Tk, @NonNull C20542bl c20542bl, @NonNull List<InterfaceC19990Fl> list, @NonNull List<InterfaceC20288Rk> list2, @NonNull C20599dm c20599dm, @NonNull C20439Xl c20439Xl, @NonNull C20842mm c20842mm) {
        this.f148825h = c20543bm;
        this.f148823f = c20788km;
        this.f148824g = c20338Tk;
        this.f148820c = c20542bl;
        this.f148821d = list;
        this.f148822e = list2;
        this.f148826i = c20599dm;
        this.f148827j = c20439Xl;
        this.f148828k = c20842mm;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    private C20414Wl m133067a(@NonNull TextView textView, @NonNull String str, @NonNull String str2, int i3, boolean z2, @NonNull C20414Wl.a aVar) throws Throwable {
        Float fValueOf;
        Float fValueOf2;
        Float fValueOf3;
        C19965El.b bVar;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        CharSequence text = textView.getText();
        String string = text == null ? "" : text.toString();
        boolean z3 = textView.getVisibility() == 0;
        try {
            DisplayMetrics displayMetrics = textView.getContext().getResources().getDisplayMetrics();
            float textSize = textView.getTextSize();
            fValueOf = Float.valueOf(textSize);
            try {
                fValueOf2 = Float.valueOf(textSize / displayMetrics.density);
                try {
                    fValueOf3 = Float.valueOf(textSize / displayMetrics.scaledDensity);
                } catch (Throwable unused) {
                    fValueOf3 = null;
                }
            } catch (Throwable unused2) {
                fValueOf2 = null;
            }
        } catch (Throwable unused3) {
            fValueOf = null;
            fValueOf2 = null;
        }
        Float f3 = fValueOf;
        Float f4 = fValueOf2;
        if (f3 != null && this.f148825h.f147110e) {
            this.f148818a.add(f3);
        }
        int iM132524a = this.f148823f.m132524a(textView);
        TextUtils.TruncateAt ellipsize = textView.getEllipsize();
        if (ellipsize == null) {
            bVar = C19965El.b.NONE;
        } else {
            int i4 = C19965El.a.f145106a[ellipsize.ordinal()];
            if (i4 == 1) {
                bVar = C19965El.b.START;
            } else if (i4 == 2) {
                bVar = C19965El.b.END;
            } else if (i4 != 3) {
                bVar = i4 != 4 ? C19965El.b.UNKNOWN : C19965El.b.MARQUEE;
            } else {
                bVar = C19965El.b.MIDDLE;
            }
        }
        C19965El.b bVar2 = bVar;
        Typeface typeface = textView.getTypeface();
        if (typeface == null && !C20345U2.m131417a(20)) {
            typeface = Typeface.create(Typeface.DEFAULT, 0);
        }
        if (typeface != null) {
            boolValueOf = Boolean.valueOf(typeface.isBold());
            boolValueOf2 = Boolean.valueOf(typeface.isItalic());
        } else {
            boolValueOf = null;
            boolValueOf2 = null;
        }
        C19965El c19965El = new C19965El(str, str2, null, i3, z2, aVar, string, f3, f4, fValueOf3, Integer.toHexString(textView.getCurrentTextColor()), boolValueOf, boolValueOf2, z3, iM132524a, bVar2);
        Iterator<InterfaceC20288Rk> it = this.f148822e.iterator();
        while (it.hasNext()) {
            it.next().mo130187a(c19965El);
        }
        this.f148819b.add(c19965El);
        return c19965El;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    private C20976rl m133068a(@Nullable C20414Wl c20414Wl, @NonNull View view, int i3) {
        C20414Wl.a aVar;
        C20414Wl.b bVarM131870a;
        C20414Wl.b bVar;
        String name = view.getClass().getName();
        boolean z2 = c20414Wl != null && (c20414Wl.f146669e || c20414Wl.f146671g == C20414Wl.a.LIST);
        String hexString = Integer.toHexString(view.getId());
        C20414Wl.c cVar = view instanceof ViewGroup ? C20414Wl.c.VIEW_CONTAINER : C20414Wl.c.VIEW;
        if (m133070a(f148816l, view)) {
            aVar = C20414Wl.a.LIST;
        } else if (view instanceof ImageView) {
            aVar = C20414Wl.a.IMAGE;
        } else if (view instanceof WebView) {
            aVar = C20414Wl.a.WEBVIEW;
        } else if (m133070a(f148817m, view)) {
            aVar = C20414Wl.a.CONTAINER;
        } else if (view instanceof Button) {
            aVar = C20414Wl.a.BUTTON;
        } else {
            boolean z3 = view instanceof TextView;
            if (!z3 || ((TextView) view).getInputType() == 0) {
                if (C20345U2.m131417a(21) ? view instanceof Toolbar : false) {
                    aVar = C20414Wl.a.TOOLBAR;
                } else {
                    aVar = (z3 && ((TextView) view).getInputType() == 0) ? C20414Wl.a.LABEL : C20414Wl.a.OTHER;
                }
            } else {
                aVar = C20414Wl.a.INPUT;
            }
        }
        C20414Wl.a aVar2 = aVar;
        C20414Wl c20414WlM133067a = null;
        if (view instanceof TextView) {
            try {
                TextView textView = (TextView) view;
                Iterator<InterfaceC19990Fl> it = this.f148821d.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        bVarM131870a = null;
                        break;
                    }
                    InterfaceC19990Fl next = it.next();
                    if (next.mo130147a(textView)) {
                        bVarM131870a = next.mo130146a();
                        break;
                    }
                    this.f148826i.m131985a("ui_parsing_text_view", th);
                    bVar = bVarM131870a;
                }
                if (bVarM131870a == null) {
                    try {
                        CharSequence text = textView.getText();
                        bVarM131870a = this.f148820c.m131870a(text == null ? null : text.toString());
                    } catch (Throwable th) {
                        th = th;
                    }
                }
                C20414Wl.b bVar2 = bVarM131870a;
                if (bVar2 == null) {
                    try {
                        c20414WlM133067a = m133067a(textView, name, hexString, i3, z2, aVar2);
                    } catch (Throwable th2) {
                        th = th2;
                        bVarM131870a = bVar2;
                        this.f148826i.m131985a("ui_parsing_text_view", th);
                        bVar = bVarM131870a;
                    }
                }
                bVar = bVar2;
            } catch (Throwable th3) {
                th = th3;
                bVarM131870a = null;
            }
        } else if (view instanceof WebView) {
            WebView webView = (WebView) view;
            C20869nm c20869nm = new C20869nm(name, hexString, null, i3, z2);
            C20842mm c20842mm = this.f148828k;
            c20842mm.getClass();
            CountDownLatch countDownLatch = new CountDownLatch(1);
            try {
                webView.post(new RunnableC20815lm(c20842mm, c20869nm, webView, countDownLatch));
                countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
            } catch (Throwable unused) {
            }
            bVar = null;
            c20414WlM133067a = c20869nm;
        } else {
            bVar = null;
        }
        if (c20414WlM133067a == null) {
            c20414WlM133067a = new C20414Wl(name, hexString, bVar, i3, z2, cVar, aVar2);
        }
        C20414Wl c20414Wl2 = c20414WlM133067a;
        this.f148824g.mo131132a(c20414Wl2);
        return new C20976rl(c20414Wl2);
    }

    /* JADX INFO: renamed from: a */
    private static void m133069a(@NonNull List<Class> list, @NonNull String str) {
        Class clsM130087b = C19871B2.m130087b(str);
        if (clsM130087b != null) {
            list.add(clsM130087b);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m133070a(@NonNull List<Class> list, @NonNull View view) {
        Iterator<Class> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().isInstance(view)) {
                return true;
            }
        }
        return false;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    List<View> m133071a(@NonNull View view, int i3) {
        ArrayList arrayList = new ArrayList();
        try {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int iMin = Math.min(this.f148824g.m131374a(i3), viewGroup.getChildCount());
                for (int i4 = 0; i4 < iMin; i4++) {
                    arrayList.add(viewGroup.getChildAt(i4));
                }
            }
        } catch (Throwable th) {
            this.f148826i.m131985a("ui_parsing_children", th);
        }
        return arrayList;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    TreeSet<Float> m133072a() {
        return this.f148818a;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    C20976rl m133073b(@Nullable C20414Wl c20414Wl, @NonNull View view, int i3) {
        try {
            if (this.f148827j.m131609a(view)) {
                return null;
            }
            return m133068a(c20414Wl, view, i3);
        } catch (Throwable th) {
            this.f148826i.m131985a("ui_parsing_view", th);
            return null;
        }
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    final List<C19965El> m133074b() {
        return this.f148819b;
    }
}
