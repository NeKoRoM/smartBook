package io.appmetrica.analytics.impl;

import android.os.Handler;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.g4 */
/* JADX INFO: loaded from: classes6.dex */
public final class C24122g4 {

    /* JADX INFO: renamed from: a */
    public final C24095f4 f164834a;

    /* JADX INFO: renamed from: b */
    public volatile C24546w9 f164835b;

    /* JADX INFO: renamed from: c */
    public volatile C24546w9 f164836c;

    public C24122g4() {
        this(new C24095f4());
    }

    public C24122g4(C24095f4 c24095f4) {
        this.f164834a = c24095f4;
    }

    /* JADX INFO: renamed from: a */
    public final IHandlerExecutor m145160a() {
        if (this.f164835b == null) {
            synchronized (this) {
                try {
                    if (this.f164835b == null) {
                        this.f164834a.getClass();
                        HandlerThreadC23895Xa handlerThreadC23895XaM145932a = C24546w9.m145932a("IAA-CDE");
                        this.f164835b = new C24546w9(handlerThreadC23895XaM145932a, handlerThreadC23895XaM145932a.getLooper(), new Handler(handlerThreadC23895XaM145932a.getLooper()));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f164835b;
    }

    /* JADX INFO: renamed from: b */
    public final ICommonExecutor m145161b() {
        if (this.f164836c == null) {
            synchronized (this) {
                try {
                    if (this.f164836c == null) {
                        this.f164834a.getClass();
                        HandlerThreadC23895Xa handlerThreadC23895XaM145932a = C24546w9.m145932a("IAA-CRS");
                        this.f164836c = new C24546w9(handlerThreadC23895XaM145932a, handlerThreadC23895XaM145932a.getLooper(), new Handler(handlerThreadC23895XaM145932a.getLooper()));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f164836c;
    }
}
