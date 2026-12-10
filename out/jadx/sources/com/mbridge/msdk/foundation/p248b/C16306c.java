package com.mbridge.msdk.foundation.p248b;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.b.c */
/* JADX INFO: loaded from: classes7.dex */
public final class C16306c {

    /* JADX INFO: renamed from: a */
    public static int f122679a = 1;

    /* JADX INFO: renamed from: b */
    public static int f122680b = 0;

    /* JADX INFO: renamed from: c */
    public static int f122681c = 3;

    /* JADX INFO: renamed from: d */
    public static int f122682d = 2;

    /* JADX INFO: renamed from: e */
    public static int f122683e = 4;

    /* JADX INFO: renamed from: f */
    private CopyOnWriteArrayList<CampaignEx> f122684f;

    /* JADX INFO: renamed from: g */
    private String f122685g;

    /* JADX INFO: renamed from: h */
    private int f122686h = 21;

    /* JADX INFO: renamed from: i */
    private int f122687i = f122680b;

    /* JADX INFO: renamed from: j */
    private ArrayList<String> f122688j = new ArrayList<>();

    /* JADX INFO: renamed from: k */
    private List<String> f122689k = new ArrayList();

    /* JADX INFO: renamed from: l */
    private List<String> f122690l = new ArrayList();

    /* JADX INFO: renamed from: m */
    private List<String> f122691m = new ArrayList();

    /* JADX INFO: renamed from: a */
    public final CopyOnWriteArrayList<CampaignEx> m111925a() {
        return this.f122684f;
    }

    /* JADX INFO: renamed from: a */
    public final void m111926a(int i3) {
        this.f122687i = i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m111927a(String str) {
        try {
            ArrayList<String> arrayList = this.f122688j;
            if (arrayList != null) {
                arrayList.add(str);
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m111928a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
        this.f122684f = copyOnWriteArrayList;
    }

    /* JADX INFO: renamed from: b */
    public final String m111929b() {
        return this.f122685g;
    }

    /* JADX INFO: renamed from: b */
    public final void m111930b(String str) {
        try {
            List<String> list = this.f122689k;
            if (list != null) {
                list.add(str);
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    public final String m111931c() {
        ArrayList<String> arrayList = this.f122688j;
        return arrayList == null ? "" : arrayList.toString();
    }

    /* JADX INFO: renamed from: c */
    public final void m111932c(String str) {
        try {
            List<String> list = this.f122690l;
            if (list != null) {
                list.add(str);
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: d */
    public final String m111933d() {
        List<String> list = this.f122689k;
        return list == null ? "" : list.toString();
    }

    /* JADX INFO: renamed from: d */
    public final void m111934d(String str) {
        this.f122685g = str;
    }

    /* JADX INFO: renamed from: e */
    public final String m111935e() {
        List<String> list = this.f122690l;
        return list == null ? "" : list.toString();
    }

    /* JADX INFO: renamed from: f */
    public final String m111936f() {
        List<String> list = this.f122691m;
        return list == null ? "" : list.toString();
    }

    /* JADX INFO: renamed from: g */
    public final int m111937g() {
        return this.f122687i;
    }
}
