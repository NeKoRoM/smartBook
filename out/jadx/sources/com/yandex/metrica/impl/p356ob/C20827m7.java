package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.m7 */
/* JADX INFO: loaded from: classes3.dex */
public class C20827m7 {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final String f148203a;

    /* JADX INFO: renamed from: b */
    public final int f148204b;

    /* JADX INFO: renamed from: c */
    public final long f148205c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final String f148206d;

    /* JADX INFO: renamed from: e */
    @Nullable
    public final Integer f148207e;

    /* JADX INFO: renamed from: f */
    @NonNull
    public final List<StackTraceElement> f148208f;

    public C20827m7(@NonNull String str, int i3, long j3, @NonNull String str2, @Nullable Integer num, @Nullable List<StackTraceElement> list) {
        this.f148203a = str;
        this.f148204b = i3;
        this.f148205c = j3;
        this.f148206d = str2;
        this.f148207e = num;
        this.f148208f = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
    }
}
