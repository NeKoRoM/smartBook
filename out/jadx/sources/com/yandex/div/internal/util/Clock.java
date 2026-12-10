package com.yandex.div.internal.util;

import com.yandex.div.core.annotations.InternalApi;

/* JADX INFO: loaded from: classes7.dex */
@InternalApi
public class Clock {

    /* JADX INFO: renamed from: a */
    private static Clock f135693a = new Clock();

    /* JADX INFO: renamed from: a */
    public static Clock m123524a() {
        return f135693a;
    }

    /* JADX INFO: renamed from: b */
    public long m123525b() {
        return System.currentTimeMillis();
    }
}
