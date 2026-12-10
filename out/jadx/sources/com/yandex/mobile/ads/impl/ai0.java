package com.yandex.mobile.ads.impl;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ai0 implements InterfaceC22854yq {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Object f149959a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ro0 f149960b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final LinkedHashMap f149961c;

    public /* synthetic */ ai0() {
        this(new Object(), new ro0());
    }

    public ai0(@NotNull Object lock, @NotNull ro0 mainThreadExecutor) {
        Intrinsics.m151744j(lock, "lock");
        Intrinsics.m151744j(mainThreadExecutor, "mainThreadExecutor");
        this.f149959a = lock;
        this.f149960b = mainThreadExecutor;
        this.f149961c = new LinkedHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m133957a(Set set, tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "$videoAd");
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((InterfaceC22854yq) it.next()).mo133992h(videoAd);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m133958a(Set set, tj0 videoAd, float f3) {
        Intrinsics.m151744j(videoAd, "$videoAd");
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((InterfaceC22854yq) it.next()).mo133982a(videoAd, f3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m133959a(Set set, tj0 videoAd, c52 error) {
        Intrinsics.m151744j(videoAd, "$videoAd");
        Intrinsics.m151744j(error, "$error");
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((InterfaceC22854yq) it.next()).mo133983a(videoAd, error);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m133960b(Set set, tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "$videoAd");
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((InterfaceC22854yq) it.next()).mo133993i(videoAd);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m133961c(Set set, tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "$videoAd");
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((InterfaceC22854yq) it.next()).mo133990f(videoAd);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m133962d(Set set, tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "$videoAd");
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((InterfaceC22854yq) it.next()).mo133985b(videoAd);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m133963e(Set set, tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "$videoAd");
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((InterfaceC22854yq) it.next()).mo133991g(videoAd);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m133964f(Set set, tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "$videoAd");
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((InterfaceC22854yq) it.next()).mo133988d(videoAd);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final void m133965g(Set set, tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "$videoAd");
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((InterfaceC22854yq) it.next()).mo133981a(videoAd);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final void m133966h(Set set, tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "$videoAd");
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((InterfaceC22854yq) it.next()).mo133987c(videoAd);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final void m133967i(Set set, tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "$videoAd");
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((InterfaceC22854yq) it.next()).mo133989e(videoAd);
        }
    }

    /* JADX INFO: renamed from: j */
    private final HashSet m133968j(tj0 tj0Var) {
        HashSet hashSet;
        synchronized (this.f149959a) {
            Set set = (Set) this.f149961c.get(tj0Var);
            hashSet = set != null ? new HashSet(set) : null;
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: a */
    public final void m133980a() {
        this.f149960b.m140429a();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22854yq
    /* JADX INFO: renamed from: a */
    public final void mo133981a(@NotNull final tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        final HashSet hashSetM133968j = m133968j(videoAd);
        if (hashSetM133968j != null) {
            this.f149960b.m140430a(new Runnable() { // from class: com.yandex.mobile.ads.impl.rh2
                @Override // java.lang.Runnable
                public final void run() {
                    ai0.m133965g(hashSetM133968j, videoAd);
                }
            });
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22854yq
    /* JADX INFO: renamed from: a */
    public final void mo133982a(@NotNull final tj0 videoAd, final float f3) {
        Intrinsics.m151744j(videoAd, "videoAd");
        final HashSet hashSetM133968j = m133968j(videoAd);
        if (hashSetM133968j != null) {
            this.f149960b.m140430a(new Runnable() { // from class: com.yandex.mobile.ads.impl.ph2
                @Override // java.lang.Runnable
                public final void run() {
                    ai0.m133958a(hashSetM133968j, videoAd, f3);
                }
            });
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22854yq
    /* JADX INFO: renamed from: a */
    public final void mo133983a(@NotNull final tj0 videoAd, @NotNull final c52 error) {
        Intrinsics.m151744j(videoAd, "videoAd");
        Intrinsics.m151744j(error, "error");
        final HashSet hashSetM133968j = m133968j(videoAd);
        if (hashSetM133968j != null) {
            this.f149960b.m140430a(new Runnable() { // from class: com.yandex.mobile.ads.impl.oh2
                @Override // java.lang.Runnable
                public final void run() {
                    ai0.m133959a(hashSetM133968j, videoAd, error);
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m133984a(@NotNull tj0 videoAd, @NotNull InterfaceC22854yq listener) {
        Intrinsics.m151744j(videoAd, "videoAd");
        Intrinsics.m151744j(listener, "listener");
        synchronized (this.f149959a) {
            try {
                Set hashSet = (Set) this.f149961c.get(videoAd);
                if (hashSet == null) {
                    hashSet = new HashSet();
                    this.f149961c.put(videoAd, hashSet);
                }
                hashSet.add(listener);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22854yq
    /* JADX INFO: renamed from: b */
    public final void mo133985b(@NotNull final tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        final HashSet hashSetM133968j = m133968j(videoAd);
        if (hashSetM133968j != null) {
            this.f149960b.m140430a(new Runnable() { // from class: com.yandex.mobile.ads.impl.uh2
                @Override // java.lang.Runnable
                public final void run() {
                    ai0.m133962d(hashSetM133968j, videoAd);
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m133986b(@NotNull tj0 videoAd, @NotNull InterfaceC22854yq listener) {
        Intrinsics.m151744j(videoAd, "videoAd");
        Intrinsics.m151744j(listener, "listener");
        synchronized (this.f149959a) {
            try {
                Set set = (Set) this.f149961c.get(videoAd);
                if (set != null) {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.m151739e(listener, (InterfaceC22854yq) it.next())) {
                            it.remove();
                        }
                    }
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22854yq
    /* JADX INFO: renamed from: c */
    public final void mo133987c(@NotNull final tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        final HashSet hashSetM133968j = m133968j(videoAd);
        if (hashSetM133968j != null) {
            this.f149960b.m140430a(new Runnable() { // from class: com.yandex.mobile.ads.impl.mh2
                @Override // java.lang.Runnable
                public final void run() {
                    ai0.m133966h(hashSetM133968j, videoAd);
                }
            });
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22854yq
    /* JADX INFO: renamed from: d */
    public final void mo133988d(@NotNull final tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        final HashSet hashSetM133968j = m133968j(videoAd);
        if (hashSetM133968j != null) {
            this.f149960b.m140430a(new Runnable() { // from class: com.yandex.mobile.ads.impl.vh2
                @Override // java.lang.Runnable
                public final void run() {
                    ai0.m133964f(hashSetM133968j, videoAd);
                }
            });
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22854yq
    /* JADX INFO: renamed from: e */
    public final void mo133989e(@NotNull final tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        final HashSet hashSetM133968j = m133968j(videoAd);
        if (hashSetM133968j != null) {
            this.f149960b.m140430a(new Runnable() { // from class: com.yandex.mobile.ads.impl.lh2
                @Override // java.lang.Runnable
                public final void run() {
                    ai0.m133967i(hashSetM133968j, videoAd);
                }
            });
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22854yq
    /* JADX INFO: renamed from: f */
    public final void mo133990f(@NotNull final tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        final HashSet hashSetM133968j = m133968j(videoAd);
        if (hashSetM133968j != null) {
            this.f149960b.m140430a(new Runnable() { // from class: com.yandex.mobile.ads.impl.qh2
                @Override // java.lang.Runnable
                public final void run() {
                    ai0.m133961c(hashSetM133968j, videoAd);
                }
            });
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22854yq
    /* JADX INFO: renamed from: g */
    public final void mo133991g(@NotNull final tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        final HashSet hashSetM133968j = m133968j(videoAd);
        if (hashSetM133968j != null) {
            this.f149960b.m140430a(new Runnable() { // from class: com.yandex.mobile.ads.impl.nh2
                @Override // java.lang.Runnable
                public final void run() {
                    ai0.m133963e(hashSetM133968j, videoAd);
                }
            });
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22854yq
    /* JADX INFO: renamed from: h */
    public final void mo133992h(@NotNull final tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        final HashSet hashSetM133968j = m133968j(videoAd);
        if (hashSetM133968j != null) {
            this.f149960b.m140430a(new Runnable() { // from class: com.yandex.mobile.ads.impl.th2
                @Override // java.lang.Runnable
                public final void run() {
                    ai0.m133957a(hashSetM133968j, videoAd);
                }
            });
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22854yq
    /* JADX INFO: renamed from: i */
    public final void mo133993i(@NotNull final tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        final HashSet hashSetM133968j = m133968j(videoAd);
        if (hashSetM133968j != null) {
            this.f149960b.m140430a(new Runnable() { // from class: com.yandex.mobile.ads.impl.sh2
                @Override // java.lang.Runnable
                public final void run() {
                    ai0.m133960b(hashSetM133968j, videoAd);
                }
            });
        }
    }
}
