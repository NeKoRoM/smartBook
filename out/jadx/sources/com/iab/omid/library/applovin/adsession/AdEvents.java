package com.iab.omid.library.applovin.adsession;

import androidx.annotation.NonNull;
import com.iab.omid.library.applovin.adsession.media.VastProperties;
import com.iab.omid.library.applovin.utils.C12655g;

/* JADX INFO: loaded from: classes13.dex */
public final class AdEvents {
    private final C12625a adSession;

    private AdEvents(C12625a c12625a) {
        this.adSession = c12625a;
    }

    public static AdEvents createAdEvents(AdSession adSession) {
        C12625a c12625a = (C12625a) adSession;
        C12655g.m89373a(adSession, "AdSession is null");
        C12655g.m89381g(c12625a);
        C12655g.m89376b(c12625a);
        AdEvents adEvents = new AdEvents(c12625a);
        c12625a.getAdSessionStatePublisher().m89312a(adEvents);
        return adEvents;
    }

    public void impressionOccurred() {
        C12655g.m89376b(this.adSession);
        C12655g.m89379e(this.adSession);
        if (!this.adSession.m89211f()) {
            try {
                this.adSession.start();
            } catch (Exception unused) {
            }
        }
        if (this.adSession.m89211f()) {
            this.adSession.m89216k();
        }
    }

    public void loaded() {
        C12655g.m89372a(this.adSession);
        C12655g.m89379e(this.adSession);
        this.adSession.m89217l();
    }

    public void loaded(@NonNull VastProperties vastProperties) {
        C12655g.m89373a(vastProperties, "VastProperties is null");
        C12655g.m89372a(this.adSession);
        C12655g.m89379e(this.adSession);
        this.adSession.m89207a(vastProperties.m89218a());
    }
}
