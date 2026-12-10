package com.applovin.impl;

import android.content.IntentFilter;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: com.applovin.impl.ll */
/* JADX INFO: loaded from: classes11.dex */
public class C4588ll {

    /* JADX INFO: renamed from: a */
    private final Set f56114a = new HashSet(32);

    /* JADX INFO: renamed from: b */
    private final Object f56115b = new Object();

    /* JADX INFO: renamed from: a */
    private C4726ml m49575a(String str, AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber) {
        for (C4726ml c4726ml : this.f56114a) {
            if (str.equals(c4726ml.m50151b()) && appLovinCommunicatorSubscriber.equals(c4726ml.m50149a())) {
                return c4726ml;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public boolean m49576a(AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber, String str) {
        if (appLovinCommunicatorSubscriber == null || !StringUtils.isValidString(str)) {
            C5030n.m52223h("AppLovinCommunicator", "Unable to subscribe - invalid subscriber (" + appLovinCommunicatorSubscriber + ") or topic (" + str + ")");
            return false;
        }
        synchronized (this.f56115b) {
            try {
                C4726ml c4726mlM49575a = m49575a(str, appLovinCommunicatorSubscriber);
                if (c4726mlM49575a == null) {
                    C4726ml c4726ml = new C4726ml(str, appLovinCommunicatorSubscriber);
                    this.f56114a.add(c4726ml);
                    AppLovinBroadcastManager.registerReceiver(c4726ml, new IntentFilter(str));
                    return true;
                }
                C5030n.m52223h("AppLovinCommunicator", "Attempting to re-subscribe subscriber (" + appLovinCommunicatorSubscriber + ") to topic (" + str + ")");
                if (!c4726mlM49575a.m50152c()) {
                    c4726mlM49575a.m50150a(true);
                    AppLovinBroadcastManager.registerReceiver(c4726mlM49575a, new IntentFilter(str));
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m49577a(String str) {
        synchronized (this.f56115b) {
            try {
                Iterator it = this.f56114a.iterator();
                while (it.hasNext()) {
                    if (str.equals(((C4726ml) it.next()).m50151b())) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m49578b(AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber, String str) {
        C4726ml c4726mlM49575a;
        if (StringUtils.isValidString(str)) {
            synchronized (this.f56115b) {
                c4726mlM49575a = m49575a(str, appLovinCommunicatorSubscriber);
            }
            if (c4726mlM49575a != null) {
                c4726mlM49575a.m50150a(false);
                AppLovinBroadcastManager.unregisterReceiver(c4726mlM49575a);
            }
        }
    }
}
