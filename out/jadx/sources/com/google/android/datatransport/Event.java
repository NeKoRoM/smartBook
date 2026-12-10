package com.google.android.datatransport;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes9.dex */
@AutoValue
public abstract class Event<T> {
    /* JADX INFO: renamed from: f */
    public static Event m66587f(Object obj) {
        return new AutoValue_Event(null, obj, Priority.DEFAULT, null, null);
    }

    /* JADX INFO: renamed from: g */
    public static Event m66588g(Object obj, ProductData productData) {
        return new AutoValue_Event(null, obj, Priority.DEFAULT, productData, null);
    }

    /* JADX INFO: renamed from: h */
    public static Event m66589h(Object obj) {
        return new AutoValue_Event(null, obj, Priority.VERY_LOW, null, null);
    }

    /* JADX INFO: renamed from: i */
    public static Event m66590i(Object obj) {
        return new AutoValue_Event(null, obj, Priority.HIGHEST, null, null);
    }

    /* JADX INFO: renamed from: a */
    public abstract Integer mo66576a();

    /* JADX INFO: renamed from: b */
    public abstract EventContext mo66577b();

    /* JADX INFO: renamed from: c */
    public abstract Object mo66578c();

    /* JADX INFO: renamed from: d */
    public abstract Priority mo66579d();

    /* JADX INFO: renamed from: e */
    public abstract ProductData mo66580e();
}
