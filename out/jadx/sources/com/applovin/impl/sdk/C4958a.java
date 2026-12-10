package com.applovin.impl.sdk;

import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.impl.InterfaceC4465i8;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.applovin.impl.sdk.a */
/* JADX INFO: loaded from: classes11.dex */
public class C4958a implements AppLovinBroadcastManager.Receiver {

    /* JADX INFO: renamed from: f */
    private static final long f58132f = TimeUnit.SECONDS.toMillis(2);

    /* JADX INFO: renamed from: a */
    private final C5018j f58133a;

    /* JADX INFO: renamed from: b */
    private final C5030n f58134b;

    /* JADX INFO: renamed from: c */
    private final HashSet f58135c = new HashSet();

    /* JADX INFO: renamed from: d */
    private final Object f58136d = new Object();

    /* JADX INFO: renamed from: com.applovin.impl.sdk.a$a */
    public interface a {
        void onAdExpired(InterfaceC4465i8 interfaceC4465i8);
    }

    public C4958a(C5018j c5018j) {
        this.f58133a = c5018j;
        this.f58134b = c5018j.m52003I();
    }

    /* JADX INFO: renamed from: a */
    private void m51605a() {
        synchronized (this.f58136d) {
            try {
                Iterator it = this.f58135c.iterator();
                while (it.hasNext()) {
                    ((C4994b) it.next()).m51812a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private C4994b m51606b(InterfaceC4465i8 interfaceC4465i8) {
        synchronized (this.f58136d) {
            try {
                if (interfaceC4465i8 == null) {
                    return null;
                }
                for (C4994b c4994b : this.f58135c) {
                    if (interfaceC4465i8 == c4994b.m51814b()) {
                        return c4994b;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m51607b() {
        HashSet<C4994b> hashSet = new HashSet();
        synchronized (this.f58136d) {
            try {
                for (C4994b c4994b : this.f58135c) {
                    InterfaceC4465i8 interfaceC4465i8M51814b = c4994b.m51814b();
                    if (interfaceC4465i8M51814b == null) {
                        hashSet.add(c4994b);
                    } else {
                        long timeToLiveMillis = interfaceC4465i8M51814b.getTimeToLiveMillis();
                        if (timeToLiveMillis <= 0) {
                            if (C5030n.m52216a()) {
                                this.f58134b.m52227a("AdExpirationManager", "Ad expired while app was paused. Preparing to notify listener for ad: " + interfaceC4465i8M51814b);
                            }
                            hashSet.add(c4994b);
                        } else {
                            if (C5030n.m52216a()) {
                                this.f58134b.m52227a("AdExpirationManager", "Rescheduling expiration with remaining " + TimeUnit.MILLISECONDS.toSeconds(timeToLiveMillis) + " seconds for ad: " + interfaceC4465i8M51814b);
                            }
                            c4994b.m51813a(timeToLiveMillis);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (C4994b c4994b2 : hashSet) {
            m51609a(c4994b2);
            c4994b2.m51815d();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m51608a(InterfaceC4465i8 interfaceC4465i8) {
        synchronized (this.f58136d) {
            try {
                C4994b c4994bM51606b = m51606b(interfaceC4465i8);
                if (c4994bM51606b != null) {
                    if (C5030n.m52216a()) {
                        this.f58134b.m52227a("AdExpirationManager", "Cancelling expiration timer for ad: " + interfaceC4465i8);
                    }
                    c4994bM51606b.m51812a();
                    m51609a(c4994bM51606b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m51609a(C4994b c4994b) {
        synchronized (this.f58136d) {
            try {
                this.f58135c.remove(c4994b);
                if (this.f58135c.isEmpty()) {
                    AppLovinBroadcastManager.unregisterReceiver(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m51610a(InterfaceC4465i8 interfaceC4465i8, a aVar) {
        synchronized (this.f58136d) {
            try {
                if (m51606b(interfaceC4465i8) != null) {
                    if (C5030n.m52216a()) {
                        this.f58134b.m52227a("AdExpirationManager", "Ad expiration already scheduled for ad: " + interfaceC4465i8);
                    }
                    return true;
                }
                if (interfaceC4465i8.getTimeToLiveMillis() <= f58132f) {
                    if (C5030n.m52216a()) {
                        this.f58134b.m52227a("AdExpirationManager", "Ad has already expired: " + interfaceC4465i8);
                    }
                    interfaceC4465i8.setExpired();
                    return false;
                }
                if (C5030n.m52216a()) {
                    this.f58134b.m52227a("AdExpirationManager", "Scheduling ad expiration " + TimeUnit.MILLISECONDS.toSeconds(interfaceC4465i8.getTimeToLiveMillis()) + " seconds from now for " + interfaceC4465i8 + "...");
                }
                if (this.f58135c.isEmpty()) {
                    AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
                    AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
                }
                this.f58135c.add(C4994b.m51809a(interfaceC4465i8, aVar, this.f58133a));
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map map) {
        String action = intent.getAction();
        if (SessionTracker.ACTION_APPLICATION_PAUSED.equals(action)) {
            m51605a();
        } else if (SessionTracker.ACTION_APPLICATION_RESUMED.equals(action)) {
            m51607b();
        }
    }
}
