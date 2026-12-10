package com.google.android.exoplayer2.source.dash.manifest;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class Period {

    /* JADX INFO: renamed from: a */
    public final String f77712a;

    /* JADX INFO: renamed from: b */
    public final long f77713b;

    /* JADX INFO: renamed from: c */
    public final List f77714c;

    /* JADX INFO: renamed from: d */
    public final List f77715d;

    /* JADX INFO: renamed from: e */
    public final Descriptor f77716e;

    public Period(String str, long j3, List list, List list2) {
        this(str, j3, list, list2, null);
    }

    public Period(String str, long j3, List list, List list2, Descriptor descriptor) {
        this.f77712a = str;
        this.f77713b = j3;
        this.f77714c = Collections.unmodifiableList(list);
        this.f77715d = Collections.unmodifiableList(list2);
        this.f77716e = descriptor;
    }

    /* JADX INFO: renamed from: a */
    public int m71469a(int i3) {
        int size = this.f77714c.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (((AdaptationSet) this.f77714c.get(i4)).f77668b == i3) {
                return i4;
            }
        }
        return -1;
    }
}
