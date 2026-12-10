package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Cn */
/* JADX INFO: loaded from: classes12.dex */
abstract class AbstractC19917Cn<T> implements InterfaceC20242Pn<T> {

    /* JADX INFO: renamed from: a */
    private final int f144946a;

    /* JADX INFO: renamed from: b */
    private final String f144947b;

    /* JADX INFO: renamed from: c */
    @NonNull
    protected final C20066Im f144948c;

    public AbstractC19917Cn(int i3, @NonNull String str, @NonNull C20066Im c20066Im) {
        this.f144946a = i3;
        this.f144947b = str;
        this.f144948c = c20066Im;
    }

    @NonNull
    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public String m130148a() {
        return this.f144947b;
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: b */
    public int m130149b() {
        return this.f144946a;
    }
}
