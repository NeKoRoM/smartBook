package io.appmetrica.analytics.impl;

import android.os.Handler;
import android.os.Looper;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.uj */
/* JADX INFO: loaded from: classes7.dex */
public final class C24504uj {

    /* JADX INFO: renamed from: a */
    public final C24478tj f165836a;

    /* JADX INFO: renamed from: b */
    public volatile C24546w9 f165837b;

    /* JADX INFO: renamed from: c */
    public volatile C24546w9 f165838c;

    /* JADX INFO: renamed from: d */
    public volatile C24546w9 f165839d;

    /* JADX INFO: renamed from: e */
    public volatile C24546w9 f165840e;

    /* JADX INFO: renamed from: f */
    public volatile C24546w9 f165841f;

    /* JADX INFO: renamed from: g */
    public volatile C24546w9 f165842g;

    /* JADX INFO: renamed from: h */
    public volatile ExecutorC24452sj f165843h;

    public C24504uj() {
        this(new C24478tj());
    }

    public C24504uj(C24478tj c24478tj) {
        new HashMap();
        this.f165836a = c24478tj;
    }

    /* JADX INFO: renamed from: a */
    public final IHandlerExecutor m145893a() {
        if (this.f165842g == null) {
            synchronized (this) {
                try {
                    if (this.f165842g == null) {
                        this.f165836a.getClass();
                        HandlerThreadC23895Xa handlerThreadC23895XaM145932a = C24546w9.m145932a("IAA-SDE");
                        this.f165842g = new C24546w9(handlerThreadC23895XaM145932a, handlerThreadC23895XaM145932a.getLooper(), new Handler(handlerThreadC23895XaM145932a.getLooper()));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f165842g;
    }

    /* JADX INFO: renamed from: b */
    public final IHandlerExecutor m145894b() {
        if (this.f165837b == null) {
            synchronized (this) {
                try {
                    if (this.f165837b == null) {
                        this.f165836a.getClass();
                        HandlerThreadC23895Xa handlerThreadC23895XaM145932a = C24546w9.m145932a("IAA-SC");
                        this.f165837b = new C24546w9(handlerThreadC23895XaM145932a, handlerThreadC23895XaM145932a.getLooper(), new Handler(handlerThreadC23895XaM145932a.getLooper()));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f165837b;
    }

    /* JADX INFO: renamed from: c */
    public final IHandlerExecutor m145895c() {
        if (this.f165839d == null) {
            synchronized (this) {
                try {
                    if (this.f165839d == null) {
                        this.f165836a.getClass();
                        HandlerThreadC23895Xa handlerThreadC23895XaM145932a = C24546w9.m145932a("IAA-SMH-1");
                        this.f165839d = new C24546w9(handlerThreadC23895XaM145932a, handlerThreadC23895XaM145932a.getLooper(), new Handler(handlerThreadC23895XaM145932a.getLooper()));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f165839d;
    }

    /* JADX INFO: renamed from: d */
    public final IHandlerExecutor m145896d() {
        if (this.f165840e == null) {
            synchronized (this) {
                try {
                    if (this.f165840e == null) {
                        this.f165836a.getClass();
                        HandlerThreadC23895Xa handlerThreadC23895XaM145932a = C24546w9.m145932a("IAA-SNTPE");
                        this.f165840e = new C24546w9(handlerThreadC23895XaM145932a, handlerThreadC23895XaM145932a.getLooper(), new Handler(handlerThreadC23895XaM145932a.getLooper()));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f165840e;
    }

    /* JADX INFO: renamed from: e */
    public final IHandlerExecutor m145897e() {
        if (this.f165838c == null) {
            synchronized (this) {
                try {
                    if (this.f165838c == null) {
                        this.f165836a.getClass();
                        HandlerThreadC23895Xa handlerThreadC23895XaM145932a = C24546w9.m145932a("IAA-STE");
                        this.f165838c = new C24546w9(handlerThreadC23895XaM145932a, handlerThreadC23895XaM145932a.getLooper(), new Handler(handlerThreadC23895XaM145932a.getLooper()));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f165838c;
    }

    /* JADX INFO: renamed from: f */
    public final Executor m145898f() {
        if (this.f165843h == null) {
            synchronized (this) {
                try {
                    if (this.f165843h == null) {
                        this.f165836a.getClass();
                        this.f165843h = new ExecutorC24452sj(new Handler(Looper.getMainLooper()));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f165843h;
    }
}
