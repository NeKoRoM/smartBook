package com.iab.omid.library.mmadbridge.adsession;

import androidx.annotation.NonNull;
import com.iab.omid.library.mmadbridge.adsession.media.VastProperties;
import com.iab.omid.library.mmadbridge.utils.C12840g;

/* JADX INFO: loaded from: classes13.dex */
public final class AdEvents {
    private final C12809a adSession;

    private AdEvents(C12809a c12809a) {
        this.adSession = c12809a;
    }

    public static AdEvents createAdEvents(AdSession adSession) {
        C12809a c12809a = (C12809a) adSession;
        C12840g.m90302a(adSession, "AdSession is null");
        C12840g.m90310g(c12809a);
        C12840g.m90305b(c12809a);
        AdEvents adEvents = new AdEvents(c12809a);
        c12809a.getAdSessionStatePublisher().m90239a(adEvents);
        return adEvents;
    }

    public void impressionOccurred() {
        C12840g.m90305b(this.adSession);
        C12840g.m90308e(this.adSession);
        if (!this.adSession.m90131f()) {
            try {
                this.adSession.start();
            } catch (Exception unused) {
            }
        }
        if (this.adSession.m90131f()) {
            this.adSession.m90136k();
        }
    }

    public void loaded() {
        C12840g.m90301a(this.adSession);
        C12840g.m90308e(this.adSession);
        this.adSession.m90137l();
    }

    public void loaded(@NonNull VastProperties vastProperties) {
        C12840g.m90302a(vastProperties, "VastProperties is null");
        C12840g.m90301a(this.adSession);
        C12840g.m90308e(this.adSession);
        this.adSession.m90127a(vastProperties.m90138a());
    }
}
