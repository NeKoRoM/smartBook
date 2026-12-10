package com.json;

import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.qo */
/* JADX INFO: loaded from: classes8.dex */
public class C13956qo {

    /* JADX INFO: renamed from: a */
    private final ArrayList<String> f102719a = new ArrayList<>();

    /* JADX INFO: renamed from: b */
    private final ArrayList<String> f102720b = new ArrayList<>();

    /* JADX INFO: renamed from: c */
    private final ArrayList<String> f102721c = new ArrayList<>();

    /* JADX INFO: renamed from: d */
    private final ArrayList<String> f102722d = new ArrayList<>();

    /* JADX INFO: renamed from: a */
    public ArrayList<String> m97644a() {
        return this.f102721c;
    }

    /* JADX INFO: renamed from: a */
    public void m97645a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f102721c.add(str);
    }

    /* JADX INFO: renamed from: b */
    public ArrayList<String> m97646b() {
        return this.f102720b;
    }

    /* JADX INFO: renamed from: b */
    public void m97647b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f102720b.add(str);
    }

    /* JADX INFO: renamed from: c */
    public ArrayList<String> m97648c() {
        return this.f102722d;
    }

    /* JADX INFO: renamed from: c */
    public void m97649c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f102722d.add(str);
    }

    /* JADX INFO: renamed from: d */
    public ArrayList<String> m97650d() {
        return this.f102719a;
    }

    /* JADX INFO: renamed from: d */
    public void m97651d(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f102719a.add(str);
    }
}
