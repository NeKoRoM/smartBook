package com.yandex.metrica.impl.p356ob;

import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Bi */
/* JADX INFO: loaded from: classes8.dex */
public class C19887Bi {

    /* JADX INFO: renamed from: a */
    @Nullable
    public final String f144894a;

    /* JADX INFO: renamed from: b */
    @Nullable
    public final String f144895b;

    /* JADX INFO: renamed from: c */
    @Nullable
    public final String f144896c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final List<Pair<String, String>> f144897d;

    /* JADX INFO: renamed from: e */
    @Nullable
    public final Long f144898e;

    /* JADX INFO: renamed from: f */
    @NonNull
    public final List<a> f144899f;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Bi$a */
    /* JADX INFO: loaded from: classes3.dex */
    public enum a {
        WIFI,
        CELL
    }

    public C19887Bi(@Nullable String str, @Nullable String str2, @Nullable String str3, @NonNull List<Pair<String, String>> list, @Nullable Long l2, @NonNull List<a> list2) {
        this.f144894a = str;
        this.f144895b = str2;
        this.f144896c = str3;
        this.f144897d = Collections.unmodifiableList(list);
        this.f144898e = l2;
        this.f144899f = list2;
    }
}
