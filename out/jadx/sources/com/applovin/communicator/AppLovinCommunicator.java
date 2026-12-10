package com.applovin.communicator;

import android.content.Context;
import com.applovin.impl.C4588ll;
import com.applovin.impl.communicator.MessagingServiceImpl;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class AppLovinCommunicator {

    /* JADX INFO: renamed from: e */
    private static AppLovinCommunicator f52473e;

    /* JADX INFO: renamed from: f */
    private static final Object f52474f = new Object();

    /* JADX INFO: renamed from: a */
    private C5018j f52475a;

    /* JADX INFO: renamed from: b */
    private C5030n f52476b;

    /* JADX INFO: renamed from: c */
    private final C4588ll f52477c = new C4588ll();

    /* JADX INFO: renamed from: d */
    private final MessagingServiceImpl f52478d = new MessagingServiceImpl();

    /* JADX INFO: renamed from: a */
    private void m45485a(String str) {
        if (this.f52476b == null || !C5030n.m52216a()) {
            return;
        }
        this.f52476b.m52227a("AppLovinCommunicator", str);
    }

    public static AppLovinCommunicator getInstance(Context context) {
        synchronized (f52474f) {
            try {
                if (f52473e == null) {
                    f52473e = new AppLovinCommunicator();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f52473e;
    }

    /* JADX INFO: renamed from: a */
    public void m45486a(C5018j c5018j) {
        this.f52475a = c5018j;
        this.f52476b = c5018j.m52003I();
        m45485a("Attached SDK instance: " + c5018j + "...");
    }

    public AppLovinCommunicatorMessagingService getMessagingService() {
        return this.f52478d;
    }

    public boolean hasSubscriber(String str) {
        return this.f52477c.m49577a(str);
    }

    public boolean respondsToTopic(String str) {
        return this.f52475a.m52079q().m51926a(str);
    }

    public void subscribe(AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber, String str) {
        subscribe(appLovinCommunicatorSubscriber, Collections.singletonList(str));
    }

    public void subscribe(AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber, List<String> list) {
        for (String str : list) {
            if (!this.f52477c.m49576a(appLovinCommunicatorSubscriber, str)) {
                m45485a("Unable to subscribe " + appLovinCommunicatorSubscriber + " to topic: " + str);
            }
        }
    }

    public String toString() {
        return "AppLovinCommunicator{sdk=" + this.f52475a + '}';
    }

    public void unsubscribe(AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber, String str) {
        unsubscribe(appLovinCommunicatorSubscriber, Collections.singletonList(str));
    }

    public void unsubscribe(AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber, List<String> list) {
        for (String str : list) {
            m45485a("Unsubscribing " + appLovinCommunicatorSubscriber + " from topic: " + str);
            this.f52477c.m49578b(appLovinCommunicatorSubscriber, str);
        }
    }
}
