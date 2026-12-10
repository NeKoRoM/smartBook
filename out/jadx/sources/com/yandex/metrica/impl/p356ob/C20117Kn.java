package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Kn */
/* JADX INFO: loaded from: classes6.dex */
public class C20117Kn {

    /* JADX INFO: renamed from: a */
    private final C20192Nn f145566a;

    /* JADX INFO: renamed from: b */
    private final C20192Nn f145567b;

    /* JADX INFO: renamed from: c */
    private final C20017Gn f145568c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C20066Im f145569d;

    /* JADX INFO: renamed from: e */
    private final String f145570e;

    public C20117Kn(int i3, int i4, int i5, @NonNull String str, @NonNull C20066Im c20066Im) {
        this(new C20017Gn(i3), new C20192Nn(i4, str + "map key", c20066Im), new C20192Nn(i5, str + "map value", c20066Im), str, c20066Im);
    }

    @VisibleForTesting
    C20117Kn(@NonNull C20017Gn c20017Gn, @NonNull C20192Nn c20192Nn, @NonNull C20192Nn c20192Nn2, @NonNull String str, @NonNull C20066Im c20066Im) {
        this.f145568c = c20017Gn;
        this.f145566a = c20192Nn;
        this.f145567b = c20192Nn2;
        this.f145570e = str;
        this.f145569d = c20066Im;
    }

    /* JADX INFO: renamed from: a */
    public C20017Gn m130670a() {
        return this.f145568c;
    }

    /* JADX INFO: renamed from: a */
    public void m130671a(@NonNull String str) {
        if (this.f145569d.m133570c()) {
            this.f145569d.m133569c("The %s has reached the limit of %d items. Item with key %s will be ignored", this.f145570e, Integer.valueOf(this.f145568c.m130388a()), str);
        }
    }

    /* JADX INFO: renamed from: b */
    public C20192Nn m130672b() {
        return this.f145566a;
    }

    /* JADX INFO: renamed from: c */
    public C20192Nn m130673c() {
        return this.f145567b;
    }
}
