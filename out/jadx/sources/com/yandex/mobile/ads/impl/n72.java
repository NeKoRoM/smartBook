package com.yandex.mobile.ads.impl;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class n72 implements InterfaceC21293as {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Object f155828a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ro0 f155829b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final LinkedHashSet f155830c;

    public /* synthetic */ n72() {
        this(new Object(), new ro0());
    }

    public n72(@NotNull Object lock, @NotNull ro0 mainThreadExecutor) {
        Intrinsics.m151744j(lock, "lock");
        Intrinsics.m151744j(mainThreadExecutor, "mainThreadExecutor");
        this.f155828a = lock;
        this.f155829b = mainThreadExecutor;
        this.f155830c = new LinkedHashSet();
    }

    /* JADX INFO: renamed from: a */
    private final HashSet m139059a() {
        HashSet hashSet;
        synchronized (this.f155828a) {
            hashSet = new HashSet(this.f155830c);
        }
        return hashSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m139060a(n72 this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        Iterator it = this$0.m139059a().iterator();
        while (it.hasNext()) {
            ((InterfaceC21293as) it.next()).onVideoCompleted();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m139061b(n72 this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        Iterator it = this$0.m139059a().iterator();
        while (it.hasNext()) {
            ((InterfaceC21293as) it.next()).onVideoError();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m139062c(n72 this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        Iterator it = this$0.m139059a().iterator();
        while (it.hasNext()) {
            ((InterfaceC21293as) it.next()).onVideoPaused();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m139063d(n72 this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        Iterator it = this$0.m139059a().iterator();
        while (it.hasNext()) {
            ((InterfaceC21293as) it.next()).onVideoPrepared();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m139064e(n72 this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        Iterator it = this$0.m139059a().iterator();
        while (it.hasNext()) {
            ((InterfaceC21293as) it.next()).onVideoResumed();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m139070a(@NotNull e72 listener) {
        Intrinsics.m151744j(listener, "listener");
        synchronized (this.f155828a) {
            this.f155830c.add(listener);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m139071b() {
        this.f155830c.clear();
        this.f155829b.m140429a();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21293as
    public final void onVideoCompleted() {
        this.f155829b.m140430a(new Runnable() { // from class: com.yandex.mobile.ads.impl.eo2
            @Override // java.lang.Runnable
            public final void run() {
                n72.m139060a(this.f152040b);
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21293as
    public final void onVideoError() {
        this.f155829b.m140430a(new Runnable() { // from class: com.yandex.mobile.ads.impl.ho2
            @Override // java.lang.Runnable
            public final void run() {
                n72.m139061b(this.f153284b);
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21293as
    public final void onVideoPaused() {
        this.f155829b.m140430a(new Runnable() { // from class: com.yandex.mobile.ads.impl.go2
            @Override // java.lang.Runnable
            public final void run() {
                n72.m139062c(this.f152874b);
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21293as
    public final void onVideoPrepared() {
        this.f155829b.m140430a(new Runnable() { // from class: com.yandex.mobile.ads.impl.do2
            @Override // java.lang.Runnable
            public final void run() {
                n72.m139063d(this.f151628b);
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21293as
    public final void onVideoResumed() {
        this.f155829b.m140430a(new Runnable() { // from class: com.yandex.mobile.ads.impl.fo2
            @Override // java.lang.Runnable
            public final void run() {
                n72.m139064e(this.f152481b);
            }
        });
    }
}
