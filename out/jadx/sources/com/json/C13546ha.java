package com.json;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.ironsource.ha */
/* JADX INFO: loaded from: classes6.dex */
public class C13546ha {

    /* JADX INFO: renamed from: h */
    public static final int f100537h = 0;

    /* JADX INFO: renamed from: i */
    public static final int f100538i = 1;

    /* JADX INFO: renamed from: j */
    public static final int f100539j = 2;

    /* JADX INFO: renamed from: k */
    public static final int f100540k = 3;

    /* JADX INFO: renamed from: l */
    public static final int f100541l = -1;

    /* JADX INFO: renamed from: a */
    private String f100542a;

    /* JADX INFO: renamed from: b */
    private String f100543b;

    /* JADX INFO: renamed from: c */
    private int f100544c;

    /* JADX INFO: renamed from: d */
    private Map<String, String> f100545d;

    /* JADX INFO: renamed from: e */
    private int f100546e;

    /* JADX INFO: renamed from: f */
    private boolean f100547f;

    /* JADX INFO: renamed from: g */
    private C13802mi f100548g;

    public C13546ha(C13802mi c13802mi) {
        this(c13802mi.m96966e(), c13802mi.m96968g(), c13802mi.m96960a(), c13802mi.m96963b());
        this.f100548g = c13802mi;
    }

    public C13546ha(String str, String str2, Map<String, String> map, InterfaceC13294an interfaceC13294an) {
        this.f100544c = -1;
        this.f100543b = str;
        this.f100542a = str2;
        this.f100545d = map;
        this.f100546e = 0;
        this.f100547f = false;
        this.f100548g = null;
    }

    /* JADX INFO: renamed from: a */
    public void m95096a() {
        Map<String, String> map = this.f100545d;
        if (map != null) {
            map.clear();
        }
        this.f100545d = null;
    }

    /* JADX INFO: renamed from: a */
    public void m95097a(boolean z2) {
        this.f100547f = z2;
    }

    /* JADX INFO: renamed from: a */
    public boolean m95098a(int i3) {
        return this.f100544c == i3;
    }

    /* JADX INFO: renamed from: b */
    public Map<String, String> m95099b() {
        HashMap map = new HashMap();
        map.put("demandSourceId", this.f100543b);
        map.put("demandSourceName", this.f100542a);
        Map<String, String> map2 = this.f100545d;
        if (map2 != null) {
            map.putAll(map2);
        }
        return map;
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m95100b(int i3) {
        this.f100546e = i3;
    }

    /* JADX INFO: renamed from: c */
    public C13802mi m95101c() {
        return this.f100548g;
    }

    /* JADX INFO: renamed from: c */
    public void m95102c(int i3) {
        this.f100544c = i3;
    }

    /* JADX INFO: renamed from: d */
    public boolean m95103d() {
        return this.f100547f;
    }

    /* JADX INFO: renamed from: e */
    public int m95104e() {
        return this.f100546e;
    }

    /* JADX INFO: renamed from: f */
    public String m95105f() {
        return this.f100542a;
    }

    /* JADX INFO: renamed from: g */
    public Map<String, String> m95106g() {
        return this.f100545d;
    }

    /* JADX INFO: renamed from: h */
    public String m95107h() {
        return this.f100543b;
    }

    /* JADX INFO: renamed from: i */
    public InterfaceC13294an m95108i() {
        if (this.f100548g != null) {
            return m95101c().m96963b();
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public int m95109j() {
        return this.f100544c;
    }

    /* JADX INFO: renamed from: k */
    public boolean m95110k() {
        Map<String, String> map = this.f100545d;
        if (map == null || !map.containsKey("rewarded")) {
            return false;
        }
        return Boolean.parseBoolean(this.f100545d.get("rewarded"));
    }
}
