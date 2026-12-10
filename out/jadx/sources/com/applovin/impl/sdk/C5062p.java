package com.applovin.impl.sdk;

import com.applovin.impl.sdk.p038ad.AppLovinAdImpl;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: renamed from: com.applovin.impl.sdk.p */
/* JADX INFO: loaded from: classes6.dex */
class C5062p {

    /* JADX INFO: renamed from: a */
    private final Queue f58569a = new LinkedList();

    /* JADX INFO: renamed from: b */
    private final Object f58570b = new Object();

    C5062p() {
    }

    /* JADX INFO: renamed from: a */
    AppLovinAdImpl m52404a() {
        AppLovinAdImpl appLovinAdImpl;
        synchronized (this.f58570b) {
            try {
                appLovinAdImpl = !m52408c() ? (AppLovinAdImpl) this.f58569a.poll() : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return appLovinAdImpl;
    }

    /* JADX INFO: renamed from: a */
    void m52405a(AppLovinAdImpl appLovinAdImpl) {
        synchronized (this.f58570b) {
            try {
                if (m52406b() <= 25) {
                    this.f58569a.offer(appLovinAdImpl);
                } else {
                    C5030n.m52223h("AppLovinSdk", "Maximum queue capacity reached - discarding ad...");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    int m52406b() {
        int size;
        synchronized (this.f58570b) {
            size = this.f58569a.size();
        }
        return size;
    }

    /* JADX INFO: renamed from: b */
    void m52407b(AppLovinAdImpl appLovinAdImpl) {
        synchronized (this.f58570b) {
            this.f58569a.remove(appLovinAdImpl);
        }
    }

    /* JADX INFO: renamed from: c */
    boolean m52408c() {
        boolean z2;
        synchronized (this.f58570b) {
            z2 = m52406b() == 0;
        }
        return z2;
    }

    /* JADX INFO: renamed from: d */
    AppLovinAdImpl m52409d() {
        AppLovinAdImpl appLovinAdImpl;
        synchronized (this.f58570b) {
            appLovinAdImpl = (AppLovinAdImpl) this.f58569a.peek();
        }
        return appLovinAdImpl;
    }
}
