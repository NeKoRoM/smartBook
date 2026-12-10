package com.p346my.target;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.my.target.i5 */
/* JADX INFO: loaded from: classes10.dex */
public class C17842i5 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f128256a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public int f128257b = 60;

    /* JADX INFO: renamed from: c */
    public static final C17842i5 m116989c() {
        return new C17842i5();
    }

    /* JADX INFO: renamed from: a */
    public int m116990a() {
        return this.f128257b;
    }

    /* JADX INFO: renamed from: a */
    public void m116991a(int i3) {
        this.f128257b = i3;
    }

    /* JADX INFO: renamed from: a */
    public void m116992a(C17859j5 c17859j5) {
        int size = this.f128256a.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (c17859j5.m117067f() > ((C17859j5) this.f128256a.get(i3)).m117067f()) {
                this.f128256a.add(i3, c17859j5);
                return;
            }
        }
        this.f128256a.add(c17859j5);
    }

    /* JADX INFO: renamed from: b */
    public boolean m116993b() {
        return !this.f128256a.isEmpty();
    }

    /* JADX INFO: renamed from: d */
    public C17859j5 m116994d() {
        if (this.f128256a.isEmpty()) {
            return null;
        }
        return (C17859j5) this.f128256a.remove(0);
    }
}
