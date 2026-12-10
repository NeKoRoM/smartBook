package io.appmetrica.analytics.location.impl;

import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import java.util.Iterator;

/* JADX INFO: renamed from: io.appmetrica.analytics.location.impl.n */
/* JADX INFO: loaded from: classes9.dex */
public final class C24657n implements LocationListener {

    /* JADX INFO: renamed from: a */
    public final C24659p f166129a;

    public C24657n(C24659p c24659p) {
        this.f166129a = c24659p;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        if (location != null) {
            C24659p c24659p = this.f166129a;
            c24659p.getClass();
            String provider = location.getProvider();
            C24663t c24663t = (C24663t) c24659p.f166135e.get(provider);
            if (c24663t == null) {
                C24663t c24663t2 = new C24663t(c24659p.f166131a.f166109a);
                c24663t2.f166142c.add(c24659p.f166133c);
                Iterator it = c24659p.f166134d.iterator();
                while (it.hasNext()) {
                    c24663t2.f166142c.add((Consumer) it.next());
                }
                c24659p.f166135e.put(provider, c24663t2);
                c24663t = c24663t2;
            } else {
                c24663t.f166140a = c24659p.f166131a.f166109a;
            }
            if (c24663t.f166143d != null) {
                boolean zDidTimePassMillis = c24663t.f166141b.didTimePassMillis(c24663t.f166144e, c24663t.f166140a.getUpdateTimeInterval(), "isSavedLocationOutdated");
                boolean z2 = location.distanceTo(c24663t.f166143d) > c24663t.f166140a.getUpdateDistanceInterval();
                boolean z3 = c24663t.f166143d == null || location.getTime() - c24663t.f166143d.getTime() >= 0;
                if ((!zDidTimePassMillis && !z2) || !z3) {
                    return;
                }
            }
            c24663t.f166143d = location;
            c24663t.f166144e = System.currentTimeMillis();
            Iterator it2 = c24663t.f166142c.iterator();
            while (it2.hasNext()) {
                ((Consumer) it2.next()).consume(location);
            }
        }
    }

    @Override // android.location.LocationListener
    public final void onProviderDisabled(String str) {
    }

    @Override // android.location.LocationListener
    public final void onProviderEnabled(String str) {
    }

    @Override // android.location.LocationListener
    public final void onStatusChanged(String str, int i3, Bundle bundle) {
    }
}
