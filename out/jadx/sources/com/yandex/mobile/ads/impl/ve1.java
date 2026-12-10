package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ve1<T, V> {

    /* JADX INFO: renamed from: a */
    private final long f159863a;

    /* JADX INFO: renamed from: b */
    private final int f159864b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final u30 f159865c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final v30 f159866d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final ArrayList f159867e;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ve1$a */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class C22626a<T, V> implements t30 {

        /* JADX INFO: renamed from: a */
        private final T f159868a;

        /* JADX INFO: renamed from: b */
        private final V f159869b;

        /* JADX INFO: renamed from: c */
        private final long f159870c;

        /* JADX WARN: Multi-variable type inference failed */
        public C22626a(v90 v90Var, Object obj, long j3) {
            this.f159868a = v90Var;
            this.f159869b = obj;
            this.f159870c = j3;
        }

        @Override // com.yandex.mobile.ads.impl.t30
        /* JADX INFO: renamed from: a */
        public final long mo140947a() {
            return this.f159870c;
        }

        /* JADX INFO: renamed from: b */
        public final V m141993b() {
            return this.f159869b;
        }

        /* JADX INFO: renamed from: c */
        public final T m141994c() {
            return this.f159868a;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C22626a)) {
                return false;
            }
            C22626a c22626a = (C22626a) obj;
            return Intrinsics.m151739e(this.f159868a, c22626a.f159868a) && Intrinsics.m151739e(this.f159869b, c22626a.f159869b) && this.f159870c == c22626a.f159870c;
        }

        public final int hashCode() {
            T t2 = this.f159868a;
            int iHashCode = (t2 == null ? 0 : t2.hashCode()) * 31;
            V v2 = this.f159869b;
            return AbstractC3742q.m42684a(this.f159870c) + ((iHashCode + (v2 != null ? v2.hashCode() : 0)) * 31);
        }

        @NotNull
        public final String toString() {
            return "CachedItem(params=" + this.f159868a + ", item=" + this.f159869b + ", expiresAtTimestampMillis=" + this.f159870c + ")";
        }
    }

    public /* synthetic */ ve1() {
        this(86400000L, 5, new u30(), new v30());
    }

    public ve1(long j3, int i3, @NotNull u30 expirationChecker, @NotNull v30 expirationTimestampUtil) {
        Intrinsics.m151744j(expirationChecker, "expirationChecker");
        Intrinsics.m151744j(expirationTimestampUtil, "expirationTimestampUtil");
        this.f159863a = j3;
        this.f159864b = i3;
        this.f159865c = expirationChecker;
        this.f159866d = expirationTimestampUtil;
        this.f159867e = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    private final void m141989a() {
        ArrayList arrayList = this.f159867e;
        u30 u30Var = this.f159865c;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            t30 any = (t30) obj;
            u30Var.getClass();
            Intrinsics.m151744j(any, "any");
            if (System.currentTimeMillis() > any.mo140947a()) {
                arrayList2.add(obj);
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            this.f159867e.remove((C22626a) it.next());
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final synchronized Object m141990a(v90 v90Var) {
        Object obj;
        Object next;
        Object objM141993b;
        try {
            m141989a();
            Iterator it = this.f159867e.iterator();
            do {
                obj = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.m151739e(((C22626a) next).m141994c(), v90Var));
            C22626a c22626a = (C22626a) next;
            if (c22626a != null && (objM141993b = c22626a.m141993b()) != null) {
                this.f159867e.remove(c22626a);
                obj = objM141993b;
            }
        } catch (Throwable th) {
            throw th;
        }
        return obj;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m141991a(v90 v90Var, Object obj) {
        m141989a();
        if (this.f159867e.size() < this.f159864b) {
            ArrayList arrayList = this.f159867e;
            v30 v30Var = this.f159866d;
            long j3 = this.f159863a;
            v30Var.getClass();
            arrayList.add(new C22626a(v90Var, obj, System.currentTimeMillis() + j3));
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized boolean m141992b() {
        m141989a();
        return this.f159867e.size() < this.f159864b;
    }
}
