package com.google.android.exoplayer2.source.dash.manifest;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class AdaptationSet {

    /* JADX INFO: renamed from: a */
    public final long f77667a;

    /* JADX INFO: renamed from: b */
    public final int f77668b;

    /* JADX INFO: renamed from: c */
    public final List f77669c;

    /* JADX INFO: renamed from: d */
    public final List f77670d;

    /* JADX INFO: renamed from: e */
    public final List f77671e;

    /* JADX INFO: renamed from: f */
    public final List f77672f;

    public AdaptationSet(long j3, int i3, List list, List list2, List list3, List list4) {
        this.f77667a = j3;
        this.f77668b = i3;
        this.f77669c = Collections.unmodifiableList(list);
        this.f77670d = Collections.unmodifiableList(list2);
        this.f77671e = Collections.unmodifiableList(list3);
        this.f77672f = Collections.unmodifiableList(list4);
    }
}
