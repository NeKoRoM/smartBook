package com.p346my.target;

import android.content.Context;

/* JADX INFO: renamed from: com.my.target.j8 */
/* JADX INFO: loaded from: classes10.dex */
public class C17862j8 {

    /* JADX INFO: renamed from: a */
    public final C18009r7 f128333a;

    /* JADX INFO: renamed from: b */
    public final Context f128334b;

    /* JADX INFO: renamed from: c */
    public boolean f128335c = true;

    public C17862j8(C18009r7 c18009r7, Context context) {
        this.f128333a = c18009r7;
        this.f128334b = context;
    }

    /* JADX INFO: renamed from: a */
    public static C17862j8 m117078a(C18009r7 c18009r7, Context context) {
        return new C17862j8(c18009r7, context);
    }

    /* JADX INFO: renamed from: a */
    public C17896l8 m117079a(C17881ka c17881ka, boolean z2) {
        return new C17896l8(this.f128334b, c17881ka, z2, this.f128335c);
    }

    /* JADX INFO: renamed from: a */
    public ViewOnTouchListenerC18084w0 m117080a() {
        return new ViewOnTouchListenerC18084w0(this.f128334b);
    }

    /* JADX INFO: renamed from: a */
    public C18091w7 m117081a(C17757d5 c17757d5) {
        return C18091w7.m118161a(c17757d5, this.f128333a, this.f128334b);
    }

    /* JADX INFO: renamed from: a */
    public void m117082a(boolean z2) {
        this.f128335c = z2;
    }

    /* JADX INFO: renamed from: b */
    public C17979pa m117083b(C17881ka c17881ka, boolean z2) {
        return new C17979pa(this.f128334b, c17881ka, z2);
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC18072v4 m117084b() {
        return new C17845i8(this.f128334b, this);
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC18072v4 m117085c() {
        return new C17994q8(this.f128334b, this.f128335c);
    }
}
