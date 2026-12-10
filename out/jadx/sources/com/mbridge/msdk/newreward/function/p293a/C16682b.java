package com.mbridge.msdk.newreward.function.p293a;

import com.mbridge.msdk.newreward.function.p296c.p297a.C16686b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.a.b */
/* JADX INFO: loaded from: classes11.dex */
public final class C16682b {

    /* JADX INFO: renamed from: a */
    public static int f124462a = 1;

    /* JADX INFO: renamed from: b */
    public static int f124463b = 0;

    /* JADX INFO: renamed from: c */
    public static int f124464c = 3;

    /* JADX INFO: renamed from: d */
    public static int f124465d = 2;

    /* JADX INFO: renamed from: e */
    public static int f124466e = 4;

    /* JADX INFO: renamed from: f */
    private C16686b f124467f;

    /* JADX INFO: renamed from: g */
    private String f124468g;

    /* JADX INFO: renamed from: h */
    private int f124469h = 21;

    /* JADX INFO: renamed from: i */
    private int f124470i = f124463b;

    /* JADX INFO: renamed from: j */
    private ArrayList<String> f124471j = new ArrayList<>();

    /* JADX INFO: renamed from: k */
    private List<String> f124472k = new ArrayList();

    /* JADX INFO: renamed from: l */
    private List<String> f124473l = new ArrayList();

    /* JADX INFO: renamed from: m */
    private List<String> f124474m = new ArrayList();

    /* JADX INFO: renamed from: a */
    public final C16686b m113814a() {
        return this.f124467f;
    }

    /* JADX INFO: renamed from: a */
    public final void m113815a(int i3) {
        this.f124470i = i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m113816a(C16686b c16686b) {
        this.f124467f = c16686b;
    }

    /* JADX INFO: renamed from: a */
    public final void m113817a(String str) {
        try {
            ArrayList<String> arrayList = this.f124471j;
            if (arrayList != null) {
                arrayList.add(str);
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m113818b() {
        return this.f124468g;
    }

    /* JADX INFO: renamed from: b */
    public final void m113819b(String str) {
        try {
            List<String> list = this.f124472k;
            if (list != null) {
                list.add(str);
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    public final String m113820c() {
        ArrayList<String> arrayList = this.f124471j;
        return arrayList == null ? "" : arrayList.toString();
    }

    /* JADX INFO: renamed from: c */
    public final void m113821c(String str) {
        try {
            List<String> list = this.f124473l;
            if (list != null) {
                list.add(str);
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: d */
    public final String m113822d() {
        List<String> list = this.f124472k;
        return list == null ? "" : list.toString();
    }

    /* JADX INFO: renamed from: d */
    public final void m113823d(String str) {
        this.f124468g = str;
    }

    /* JADX INFO: renamed from: e */
    public final String m113824e() {
        List<String> list = this.f124473l;
        return list == null ? "" : list.toString();
    }

    /* JADX INFO: renamed from: f */
    public final String m113825f() {
        List<String> list = this.f124474m;
        return list == null ? "" : list.toString();
    }

    /* JADX INFO: renamed from: g */
    public final int m113826g() {
        return this.f124469h;
    }

    /* JADX INFO: renamed from: h */
    public final int m113827h() {
        return this.f124470i;
    }
}
