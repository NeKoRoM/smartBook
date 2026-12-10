package com.p346my.target;

import android.graphics.Rect;

/* JADX INFO: renamed from: com.my.target.y5 */
/* JADX INFO: loaded from: classes8.dex */
public class C18121y5 {

    /* JADX INFO: renamed from: a */
    public final Rect f129589a = new Rect();

    /* JADX INFO: renamed from: b */
    public final Rect f129590b = new Rect();

    /* JADX INFO: renamed from: c */
    public final Rect f129591c = new Rect();

    /* JADX INFO: renamed from: d */
    public final Rect f129592d = new Rect();

    /* JADX INFO: renamed from: e */
    public final Rect f129593e = new Rect();

    /* JADX INFO: renamed from: f */
    public final Rect f129594f = new Rect();

    /* JADX INFO: renamed from: g */
    public final Rect f129595g = new Rect();

    /* JADX INFO: renamed from: h */
    public final Rect f129596h = new Rect();

    /* JADX INFO: renamed from: a */
    public static void m118321a(Rect rect, Rect rect2) {
        rect2.set(C17881ka.m117174c(rect.left), C17881ka.m117174c(rect.top), C17881ka.m117174c(rect.right), C17881ka.m117174c(rect.bottom));
    }

    /* JADX INFO: renamed from: e */
    public static C18121y5 m118322e() {
        return new C18121y5();
    }

    /* JADX INFO: renamed from: a */
    public Rect m118323a() {
        return this.f129592d;
    }

    /* JADX INFO: renamed from: a */
    public void m118324a(int i3, int i4) {
        this.f129589a.set(0, 0, i3, i4);
        m118321a(this.f129589a, this.f129590b);
    }

    /* JADX INFO: renamed from: a */
    public void m118325a(int i3, int i4, int i5, int i6) {
        this.f129591c.set(i3, i4, i5, i6);
        m118321a(this.f129591c, this.f129592d);
    }

    /* JADX INFO: renamed from: b */
    public Rect m118326b() {
        return this.f129594f;
    }

    /* JADX INFO: renamed from: b */
    public void m118327b(int i3, int i4, int i5, int i6) {
        this.f129593e.set(i3, i4, i5, i6);
        m118321a(this.f129593e, this.f129594f);
    }

    /* JADX INFO: renamed from: c */
    public Rect m118328c() {
        return this.f129596h;
    }

    /* JADX INFO: renamed from: c */
    public void m118329c(int i3, int i4, int i5, int i6) {
        this.f129595g.set(i3, i4, i5, i6);
        m118321a(this.f129595g, this.f129596h);
    }

    /* JADX INFO: renamed from: d */
    public Rect m118330d() {
        return this.f129590b;
    }
}
