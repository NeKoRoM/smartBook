package com.apm.insight.runtime;

import com.apm.insight.nativecrash.NativeImpl;
import java.util.Comparator;

/* JADX INFO: renamed from: com.apm.insight.runtime.g */
/* JADX INFO: loaded from: classes7.dex */
public class C4017g {

    /* JADX INFO: renamed from: a */
    private static final Comparator<a> f52385a = new Comparator<a>() { // from class: com.apm.insight.runtime.g.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final int compare(a aVar, a aVar2) {
            int i3 = aVar.f52388b + aVar.f52389c;
            int i4 = aVar2.f52388b + aVar2.f52389c;
            if (i3 != i4) {
                return i3 > i4 ? -1 : 1;
            }
            return 0;
        }
    };

    /* JADX INFO: renamed from: b */
    private static byte[] f52386b = new byte[4096];

    /* JADX INFO: renamed from: com.apm.insight.runtime.g$a */
    /* JADX INFO: loaded from: classes11.dex */
    public static class a {

        /* JADX INFO: renamed from: a */
        public String f52387a = "unknown";

        /* JADX INFO: renamed from: b */
        public int f52388b;

        /* JADX INFO: renamed from: c */
        public int f52389c;

        a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public static long m45338a(int i3) {
        return NativeImpl.m45124c(i3) * C4027q.a.m45418a();
    }
}
