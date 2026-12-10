package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.V */
/* JADX INFO: loaded from: classes4.dex */
public class C20367V {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20311Si f146460a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20616ec f146461b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final Context f146462c;

    public C20367V(@NonNull C20311Si c20311Si, @NonNull C20616ec c20616ec, @NonNull Context context) {
        this.f146460a = c20311Si;
        this.f146461b = c20616ec;
        this.f146462c = context;
    }

    /* JADX INFO: renamed from: a */
    public C20342U m131465a(@Nullable Map<String, String> map) {
        return new C20342U(this.f146460a.m131309c(), this.f146461b.m132019a(this.f146462c, new C20832mc()), map);
    }
}
