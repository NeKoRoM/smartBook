package com.mbridge.msdk.foundation.same.net;

import com.mbridge.msdk.foundation.same.net.p261a.C16420a;
import com.mbridge.msdk.foundation.same.net.p264d.C16426a;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.net.d */
/* JADX INFO: loaded from: classes7.dex */
public final class C16425d<T> {

    /* JADX INFO: renamed from: a */
    public C16420a f123205a = null;

    /* JADX INFO: renamed from: b */
    public C16426a f123206b;

    /* JADX INFO: renamed from: c */
    public T f123207c;

    private C16425d(T t2, C16426a c16426a) {
        this.f123207c = t2;
        this.f123206b = c16426a;
    }

    /* JADX INFO: renamed from: a */
    public static <T> C16425d<T> m112568a(T t2, C16426a c16426a) {
        return new C16425d<>(t2, c16426a);
    }
}
