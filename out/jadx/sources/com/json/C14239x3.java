package com.json;

import android.text.TextUtils;
import java.util.HashSet;

/* JADX INFO: renamed from: com.ironsource.x3 */
/* JADX INFO: loaded from: classes8.dex */
public class C14239x3 {

    /* JADX INFO: renamed from: c */
    private String f104530c;

    /* JADX INFO: renamed from: d */
    private String f104531d;

    /* JADX INFO: renamed from: f */
    private int f104533f;

    /* JADX INFO: renamed from: b */
    private HashSet<String> f104529b = new HashSet<>();

    /* JADX INFO: renamed from: a */
    private boolean f104528a = false;

    /* JADX INFO: renamed from: e */
    private boolean f104532e = false;

    /* JADX INFO: renamed from: g */
    private boolean f104534g = true;

    /* JADX INFO: renamed from: a */
    public int m98890a() {
        return this.f104533f;
    }

    /* JADX INFO: renamed from: a */
    public void m98891a(int i3) {
        this.f104533f = i3;
    }

    /* JADX INFO: renamed from: a */
    public void m98892a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f104529b.add(str);
    }

    /* JADX INFO: renamed from: a */
    public void m98893a(boolean z2) {
        this.f104528a = z2;
    }

    /* JADX INFO: renamed from: b */
    public HashSet<String> m98894b() {
        return this.f104529b;
    }

    /* JADX INFO: renamed from: b */
    public void m98895b(String str) {
        this.f104531d = str;
    }

    /* JADX INFO: renamed from: b */
    public void m98896b(boolean z2) {
        this.f104534g = z2;
    }

    /* JADX INFO: renamed from: c */
    public String m98897c() {
        return this.f104531d;
    }

    /* JADX INFO: renamed from: c */
    public void m98898c(String str) {
        this.f104530c = str;
    }

    /* JADX INFO: renamed from: c */
    public void m98899c(boolean z2) {
        this.f104532e = z2;
    }

    /* JADX INFO: renamed from: d */
    public String m98900d() {
        return this.f104530c;
    }

    /* JADX INFO: renamed from: e */
    public boolean m98901e() {
        return this.f104532e;
    }

    /* JADX INFO: renamed from: f */
    public boolean m98902f() {
        return this.f104528a;
    }

    /* JADX INFO: renamed from: g */
    public boolean m98903g() {
        return this.f104534g;
    }
}
