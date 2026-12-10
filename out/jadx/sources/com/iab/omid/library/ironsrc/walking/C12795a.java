package com.iab.omid.library.ironsrc.walking;

import android.view.View;
import com.iab.omid.library.ironsrc.adsession.C12761a;
import com.iab.omid.library.ironsrc.internal.C12771c;
import com.iab.omid.library.ironsrc.internal.C12773e;
import com.iab.omid.library.ironsrc.utils.C12791h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.iab.omid.library.ironsrc.walking.a */
/* JADX INFO: loaded from: classes14.dex */
public class C12795a {

    /* JADX INFO: renamed from: a */
    private final HashMap<View, String> f95000a = new HashMap<>();

    /* JADX INFO: renamed from: b */
    private final HashMap<View, a> f95001b = new HashMap<>();

    /* JADX INFO: renamed from: c */
    private final HashMap<String, View> f95002c = new HashMap<>();

    /* JADX INFO: renamed from: d */
    private final HashSet<View> f95003d = new HashSet<>();

    /* JADX INFO: renamed from: e */
    private final HashSet<String> f95004e = new HashSet<>();

    /* JADX INFO: renamed from: f */
    private final HashSet<String> f95005f = new HashSet<>();

    /* JADX INFO: renamed from: g */
    private final HashMap<String, String> f95006g = new HashMap<>();

    /* JADX INFO: renamed from: h */
    private final Map<View, Boolean> f95007h = new WeakHashMap();

    /* JADX INFO: renamed from: i */
    private boolean f95008i;

    /* JADX INFO: renamed from: com.iab.omid.library.ironsrc.walking.a$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private final C12773e f95009a;

        /* JADX INFO: renamed from: b */
        private final ArrayList<String> f95010b = new ArrayList<>();

        public a(C12773e c12773e, String str) {
            this.f95009a = c12773e;
            m90104a(str);
        }

        /* JADX INFO: renamed from: a */
        public C12773e m90103a() {
            return this.f95009a;
        }

        /* JADX INFO: renamed from: a */
        public void m90104a(String str) {
            this.f95010b.add(str);
        }

        /* JADX INFO: renamed from: b */
        public ArrayList<String> m90105b() {
            return this.f95010b;
        }
    }

    /* JADX INFO: renamed from: a */
    private String m90088a(View view) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        if (m90091b(view).booleanValue()) {
            return "noWindowFocus";
        }
        HashSet hashSet = new HashSet();
        while (view != null) {
            String strM90064a = C12791h.m90064a(view);
            if (strM90064a != null) {
                return strM90064a;
            }
            hashSet.add(view);
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        this.f95003d.addAll(hashSet);
        return null;
    }

    /* JADX INFO: renamed from: a */
    private void m90089a(C12761a c12761a) {
        Iterator<C12773e> it = c12761a.m89897d().iterator();
        while (it.hasNext()) {
            m90090a(it.next(), c12761a);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m90090a(C12773e c12773e, C12761a c12761a) {
        View view = c12773e.m89954c().get();
        if (view == null) {
            return;
        }
        a aVar = this.f95001b.get(view);
        if (aVar != null) {
            aVar.m90104a(c12761a.getAdSessionId());
        } else {
            this.f95001b.put(view, new a(c12773e, c12761a.getAdSessionId()));
        }
    }

    /* JADX INFO: renamed from: b */
    private Boolean m90091b(View view) {
        if (view.hasWindowFocus()) {
            this.f95007h.remove(view);
            return Boolean.FALSE;
        }
        if (this.f95007h.containsKey(view)) {
            return this.f95007h.get(view);
        }
        Map<View, Boolean> map = this.f95007h;
        Boolean bool = Boolean.FALSE;
        map.put(view, bool);
        return bool;
    }

    /* JADX INFO: renamed from: a */
    public View m90092a(String str) {
        return this.f95002c.get(str);
    }

    /* JADX INFO: renamed from: a */
    public void m90093a() {
        this.f95000a.clear();
        this.f95001b.clear();
        this.f95002c.clear();
        this.f95003d.clear();
        this.f95004e.clear();
        this.f95005f.clear();
        this.f95006g.clear();
        this.f95008i = false;
    }

    /* JADX INFO: renamed from: b */
    public String m90094b(String str) {
        return this.f95006g.get(str);
    }

    /* JADX INFO: renamed from: b */
    public HashSet<String> m90095b() {
        return this.f95005f;
    }

    /* JADX INFO: renamed from: c */
    public a m90096c(View view) {
        a aVar = this.f95001b.get(view);
        if (aVar != null) {
            this.f95001b.remove(view);
        }
        return aVar;
    }

    /* JADX INFO: renamed from: c */
    public HashSet<String> m90097c() {
        return this.f95004e;
    }

    /* JADX INFO: renamed from: d */
    public String m90098d(View view) {
        if (this.f95000a.size() == 0) {
            return null;
        }
        String str = this.f95000a.get(view);
        if (str != null) {
            this.f95000a.remove(view);
        }
        return str;
    }

    /* JADX INFO: renamed from: d */
    public void m90099d() {
        this.f95008i = true;
    }

    /* JADX INFO: renamed from: e */
    public EnumC12803c m90100e(View view) {
        if (this.f95003d.contains(view)) {
            return EnumC12803c.PARENT_VIEW;
        }
        return this.f95008i ? EnumC12803c.OBSTRUCTION_VIEW : EnumC12803c.UNDERLYING_VIEW;
    }

    /* JADX INFO: renamed from: e */
    public void m90101e() {
        C12771c c12771cM89937c = C12771c.m89937c();
        if (c12771cM89937c != null) {
            for (C12761a c12761a : c12771cM89937c.m89938a()) {
                View viewM89896c = c12761a.m89896c();
                if (c12761a.m89899f()) {
                    String adSessionId = c12761a.getAdSessionId();
                    if (viewM89896c != null) {
                        String strM90088a = m90088a(viewM89896c);
                        if (strM90088a == null) {
                            this.f95004e.add(adSessionId);
                            this.f95000a.put(viewM89896c, adSessionId);
                            m90089a(c12761a);
                        } else if (strM90088a != "noWindowFocus") {
                            this.f95005f.add(adSessionId);
                            this.f95002c.put(adSessionId, viewM89896c);
                            this.f95006g.put(adSessionId, strM90088a);
                        }
                    } else {
                        this.f95005f.add(adSessionId);
                        this.f95006g.put(adSessionId, "noAdView");
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean m90102f(View view) {
        if (!this.f95007h.containsKey(view)) {
            return true;
        }
        this.f95007h.put(view, Boolean.TRUE);
        return false;
    }
}
