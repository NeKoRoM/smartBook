package com.p346my.target;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.my.target.j5 */
/* JADX INFO: loaded from: classes13.dex */
public final class C17859j5 {

    /* JADX INFO: renamed from: a */
    public final String f128318a;

    /* JADX INFO: renamed from: b */
    public final String f128319b;

    /* JADX INFO: renamed from: c */
    public final String f128320c;

    /* JADX INFO: renamed from: f */
    public String f128323f;

    /* JADX INFO: renamed from: g */
    public AbstractC17985q f128324g;

    /* JADX INFO: renamed from: d */
    public final C17762da f128321d = C17762da.m116681c();

    /* JADX INFO: renamed from: e */
    public final HashMap f128322e = new HashMap();

    /* JADX INFO: renamed from: h */
    public int f128325h = 10000;

    /* JADX INFO: renamed from: i */
    public float f128326i = 0.0f;

    public C17859j5(String str, String str2, String str3) {
        this.f128318a = str;
        this.f128319b = str2;
        this.f128320c = str3;
    }

    /* JADX INFO: renamed from: a */
    public static C17859j5 m117056a(String str, String str2, String str3) {
        return new C17859j5(str, str2, str3);
    }

    /* JADX INFO: renamed from: a */
    public String m117057a() {
        return this.f128320c;
    }

    /* JADX INFO: renamed from: a */
    public void m117058a(float f3) {
        this.f128326i = f3;
    }

    /* JADX INFO: renamed from: a */
    public void m117059a(int i3) {
        this.f128325h = i3;
    }

    /* JADX INFO: renamed from: a */
    public void m117060a(AbstractC17985q abstractC17985q) {
        this.f128324g = abstractC17985q;
    }

    /* JADX INFO: renamed from: a */
    public void m117061a(String str) {
        this.f128323f = str;
    }

    /* JADX INFO: renamed from: a */
    public void m117062a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str2 == null) {
            this.f128322e.remove(str);
        } else {
            this.f128322e.put(str, str2);
        }
    }

    /* JADX INFO: renamed from: b */
    public String m117063b() {
        return this.f128318a;
    }

    /* JADX INFO: renamed from: c */
    public Map m117064c() {
        return new HashMap(this.f128322e);
    }

    /* JADX INFO: renamed from: d */
    public String m117065d() {
        return this.f128323f;
    }

    /* JADX INFO: renamed from: e */
    public String m117066e() {
        return this.f128319b;
    }

    /* JADX INFO: renamed from: f */
    public float m117067f() {
        return this.f128326i;
    }

    /* JADX INFO: renamed from: g */
    public AbstractC17985q m117068g() {
        return this.f128324g;
    }

    /* JADX INFO: renamed from: h */
    public C17762da m117069h() {
        return this.f128321d;
    }

    /* JADX INFO: renamed from: i */
    public int m117070i() {
        return this.f128325h;
    }
}
