package com.applovin.impl;

import android.content.Intent;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.communicator.CommunicatorMessageImpl;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.C5030n;
import java.lang.ref.WeakReference;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.applovin.impl.ml */
/* JADX INFO: loaded from: classes11.dex */
public class C4726ml implements AppLovinBroadcastManager.Receiver {

    /* JADX INFO: renamed from: b */
    private final String f56798b;

    /* JADX INFO: renamed from: c */
    private final WeakReference f56799c;

    /* JADX INFO: renamed from: a */
    private boolean f56797a = true;

    /* JADX INFO: renamed from: d */
    private final Set f56800d = new LinkedHashSet();

    /* JADX INFO: renamed from: f */
    private final Object f56801f = new Object();

    C4726ml(String str, AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber) {
        this.f56798b = str;
        this.f56799c = new WeakReference(appLovinCommunicatorSubscriber);
    }

    /* JADX INFO: renamed from: a */
    public AppLovinCommunicatorSubscriber m50149a() {
        return (AppLovinCommunicatorSubscriber) this.f56799c.get();
    }

    /* JADX INFO: renamed from: a */
    public void m50150a(boolean z2) {
        this.f56797a = z2;
    }

    /* JADX INFO: renamed from: b */
    public String m50151b() {
        return this.f56798b;
    }

    /* JADX INFO: renamed from: c */
    public boolean m50152c() {
        return this.f56797a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4726ml)) {
            return false;
        }
        AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber = (AppLovinCommunicatorSubscriber) this.f56799c.get();
        C4726ml c4726ml = (C4726ml) obj;
        AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber2 = (AppLovinCommunicatorSubscriber) c4726ml.f56799c.get();
        if (m50151b().equals(c4726ml.m50151b())) {
            if (appLovinCommunicatorSubscriber != null) {
                if (appLovinCommunicatorSubscriber.equals(appLovinCommunicatorSubscriber2)) {
                    return true;
                }
            } else if (appLovinCommunicatorSubscriber == appLovinCommunicatorSubscriber2) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = this.f56798b.hashCode();
        AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber = (AppLovinCommunicatorSubscriber) this.f56799c.get();
        return (iHashCode * 31) + (appLovinCommunicatorSubscriber != null ? appLovinCommunicatorSubscriber.hashCode() : 0);
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map map) {
        boolean z2;
        if (m50149a() == null) {
            C5030n.m52223h("AppLovinCommunicator", "Message received for GC'd subscriber");
            return;
        }
        CommunicatorMessageImpl communicatorMessageImpl = (CommunicatorMessageImpl) intent;
        synchronized (this.f56801f) {
            try {
                if (this.f56800d.contains(communicatorMessageImpl.getUniqueId())) {
                    z2 = false;
                } else {
                    this.f56800d.add(communicatorMessageImpl.getUniqueId());
                    z2 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z2) {
            m50149a().onMessageReceived((AppLovinCommunicatorMessage) communicatorMessageImpl);
        }
    }
}
