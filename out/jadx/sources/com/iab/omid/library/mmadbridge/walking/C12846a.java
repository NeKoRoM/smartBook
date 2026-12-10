package com.iab.omid.library.mmadbridge.walking;

import android.view.View;
import androidx.annotation.VisibleForTesting;
import com.iab.omid.library.mmadbridge.adsession.C12809a;
import com.iab.omid.library.mmadbridge.internal.C12819c;
import com.iab.omid.library.mmadbridge.internal.C12821e;
import com.iab.omid.library.mmadbridge.utils.C12841h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.walking.a */
/* JADX INFO: loaded from: classes7.dex */
public class C12846a {

    /* JADX INFO: renamed from: a */
    private final HashMap<View, String> f95134a = new HashMap<>();

    /* JADX INFO: renamed from: b */
    private final HashMap<View, a> f95135b = new HashMap<>();

    /* JADX INFO: renamed from: c */
    private final HashMap<String, View> f95136c = new HashMap<>();

    /* JADX INFO: renamed from: d */
    private final HashSet<View> f95137d = new HashSet<>();

    /* JADX INFO: renamed from: e */
    private final HashSet<String> f95138e = new HashSet<>();

    /* JADX INFO: renamed from: f */
    private final HashSet<String> f95139f = new HashSet<>();

    /* JADX INFO: renamed from: g */
    private final HashMap<String, String> f95140g = new HashMap<>();

    /* JADX INFO: renamed from: h */
    private final HashSet<String> f95141h = new HashSet<>();

    /* JADX INFO: renamed from: i */
    private final Map<View, Boolean> f95142i = new WeakHashMap();

    /* JADX INFO: renamed from: j */
    private boolean f95143j;

    /* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.walking.a$a */
    /* JADX INFO: loaded from: classes.dex */
    public static class a {

        /* JADX INFO: renamed from: a */
        private final C12821e f95144a;

        /* JADX INFO: renamed from: b */
        private final ArrayList<String> f95145b = new ArrayList<>();

        public a(C12821e c12821e, String str) {
            this.f95144a = c12821e;
            m90357a(str);
        }

        /* JADX INFO: renamed from: a */
        public C12821e m90356a() {
            return this.f95144a;
        }

        /* JADX INFO: renamed from: a */
        public void m90357a(String str) {
            this.f95145b.add(str);
        }

        /* JADX INFO: renamed from: b */
        public ArrayList<String> m90358b() {
            return this.f95145b;
        }
    }

    /* JADX INFO: renamed from: a */
    private Boolean m90340a(View view) {
        if (view.hasWindowFocus()) {
            this.f95142i.remove(view);
            return Boolean.FALSE;
        }
        if (this.f95142i.containsKey(view)) {
            return this.f95142i.get(view);
        }
        Map<View, Boolean> map = this.f95142i;
        Boolean bool = Boolean.FALSE;
        map.put(view, bool);
        return bool;
    }

    /* JADX INFO: renamed from: a */
    private String m90341a(View view, boolean z2) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        if (m90340a(view).booleanValue() && !z2) {
            return "noWindowFocus";
        }
        HashSet hashSet = new HashSet();
        while (view != null) {
            String strM90312a = C12841h.m90312a(view);
            if (strM90312a != null) {
                return strM90312a;
            }
            hashSet.add(view);
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        this.f95137d.addAll(hashSet);
        return null;
    }

    /* JADX INFO: renamed from: a */
    private void m90342a(C12809a c12809a) {
        Iterator<C12821e> it = c12809a.m90129d().iterator();
        while (it.hasNext()) {
            m90343a(it.next(), c12809a);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m90343a(C12821e c12821e, C12809a c12809a) {
        View view = c12821e.m90186c().get();
        if (view == null) {
            return;
        }
        a aVar = this.f95135b.get(view);
        if (aVar != null) {
            aVar.m90357a(c12809a.getAdSessionId());
        } else {
            this.f95135b.put(view, new a(c12821e, c12809a.getAdSessionId()));
        }
    }

    /* JADX INFO: renamed from: a */
    public View m90344a(String str) {
        return this.f95136c.get(str);
    }

    /* JADX INFO: renamed from: a */
    public void m90345a() {
        this.f95134a.clear();
        this.f95135b.clear();
        this.f95136c.clear();
        this.f95137d.clear();
        this.f95138e.clear();
        this.f95139f.clear();
        this.f95140g.clear();
        this.f95143j = false;
        this.f95141h.clear();
    }

    /* JADX INFO: renamed from: b */
    public a m90346b(View view) {
        a aVar = this.f95135b.get(view);
        if (aVar != null) {
            this.f95135b.remove(view);
        }
        return aVar;
    }

    /* JADX INFO: renamed from: b */
    public String m90347b(String str) {
        return this.f95140g.get(str);
    }

    /* JADX INFO: renamed from: b */
    public HashSet<String> m90348b() {
        return this.f95139f;
    }

    /* JADX INFO: renamed from: c */
    public String m90349c(View view) {
        if (this.f95134a.size() == 0) {
            return null;
        }
        String str = this.f95134a.get(view);
        if (str != null) {
            this.f95134a.remove(view);
        }
        return str;
    }

    /* JADX INFO: renamed from: c */
    public HashSet<String> m90350c() {
        return this.f95138e;
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: c */
    public boolean m90351c(String str) {
        return this.f95141h.contains(str);
    }

    /* JADX INFO: renamed from: d */
    public EnumC12854c m90352d(View view) {
        if (this.f95137d.contains(view)) {
            return EnumC12854c.PARENT_VIEW;
        }
        return this.f95143j ? EnumC12854c.OBSTRUCTION_VIEW : EnumC12854c.UNDERLYING_VIEW;
    }

    /* JADX INFO: renamed from: d */
    public void m90353d() {
        this.f95143j = true;
    }

    /* JADX INFO: renamed from: e */
    public void m90354e() {
        C12819c c12819cM90169c = C12819c.m90169c();
        if (c12819cM90169c != null) {
            for (C12809a c12809a : c12819cM90169c.m90170a()) {
                View viewM90128c = c12809a.m90128c();
                if (c12809a.m90131f()) {
                    String adSessionId = c12809a.getAdSessionId();
                    if (viewM90128c != null) {
                        boolean zM90316e = C12841h.m90316e(viewM90128c);
                        if (zM90316e) {
                            this.f95141h.add(adSessionId);
                        }
                        String strM90341a = m90341a(viewM90128c, zM90316e);
                        if (strM90341a == null) {
                            this.f95138e.add(adSessionId);
                            this.f95134a.put(viewM90128c, adSessionId);
                            m90342a(c12809a);
                        } else if (strM90341a != "noWindowFocus") {
                            this.f95139f.add(adSessionId);
                            this.f95136c.put(adSessionId, viewM90128c);
                            this.f95140g.put(adSessionId, strM90341a);
                        }
                    } else {
                        this.f95139f.add(adSessionId);
                        this.f95140g.put(adSessionId, "noAdView");
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean m90355e(View view) {
        if (!this.f95142i.containsKey(view)) {
            return true;
        }
        this.f95142i.put(view, Boolean.TRUE);
        return false;
    }
}
