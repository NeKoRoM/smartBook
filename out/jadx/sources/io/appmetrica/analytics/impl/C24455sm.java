package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.sm */
/* JADX INFO: loaded from: classes11.dex */
public final class C24455sm {

    /* JADX INFO: renamed from: a */
    public final String f165717a;

    /* JADX INFO: renamed from: b */
    public final int f165718b;

    /* JADX INFO: renamed from: c */
    public final long f165719c;

    /* JADX INFO: renamed from: d */
    public final String f165720d;

    /* JADX INFO: renamed from: e */
    public final Integer f165721e;

    /* JADX INFO: renamed from: f */
    public final List f165722f;

    public C24455sm(String str, int i3, long j3, String str2, Integer num, List list) {
        this.f165717a = str;
        this.f165718b = i3;
        this.f165719c = j3;
        this.f165720d = str2;
        this.f165721e = num;
        this.f165722f = list == null ? Collections.emptyList() : CollectionUtils.unmodifiableListCopy(list);
    }
}
