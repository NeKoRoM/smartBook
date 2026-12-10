package com.iab.omid.library.ironsrc.adsession;

import androidx.annotation.NonNull;
import com.iab.omid.library.ironsrc.adsession.media.VastProperties;
import com.iab.omid.library.ironsrc.utils.C12790g;

/* JADX INFO: loaded from: classes3.dex */
public final class AdEvents {
    private final C12761a adSession;

    private AdEvents(C12761a c12761a) {
        this.adSession = c12761a;
    }

    public static AdEvents createAdEvents(AdSession adSession) {
        C12761a c12761a = (C12761a) adSession;
        C12790g.m90054a(adSession, "AdSession is null");
        C12790g.m90062g(c12761a);
        C12790g.m90057b(c12761a);
        AdEvents adEvents = new AdEvents(c12761a);
        c12761a.getAdSessionStatePublisher().m89994a(adEvents);
        return adEvents;
    }

    public void impressionOccurred() {
        C12790g.m90057b(this.adSession);
        C12790g.m90060e(this.adSession);
        if (!this.adSession.m89899f()) {
            try {
                this.adSession.start();
            } catch (Exception unused) {
            }
        }
        if (this.adSession.m89899f()) {
            this.adSession.m89904k();
        }
    }

    public void loaded() {
        C12790g.m90053a(this.adSession);
        C12790g.m90060e(this.adSession);
        this.adSession.m89905l();
    }

    public void loaded(@NonNull VastProperties vastProperties) {
        C12790g.m90054a(vastProperties, "VastProperties is null");
        C12790g.m90053a(this.adSession);
        C12790g.m90060e(this.adSession);
        this.adSession.m89895a(vastProperties.m89906a());
    }
}
