package com.iab.omid.library.unity3d.adsession;

import androidx.annotation.NonNull;
import com.iab.omid.library.unity3d.adsession.media.VastProperties;
import com.iab.omid.library.unity3d.utils.C12887g;

/* JADX INFO: loaded from: classes3.dex */
public final class AdEvents {
    private final C12858a adSession;

    private AdEvents(C12858a c12858a) {
        this.adSession = c12858a;
    }

    public static AdEvents createAdEvents(AdSession adSession) {
        C12858a c12858a = (C12858a) adSession;
        C12887g.m90541a(adSession, "AdSession is null");
        C12887g.m90549g(c12858a);
        C12887g.m90544b(c12858a);
        AdEvents adEvents = new AdEvents(c12858a);
        c12858a.getAdSessionStatePublisher().m90481a(adEvents);
        return adEvents;
    }

    public void impressionOccurred() {
        C12887g.m90544b(this.adSession);
        C12887g.m90547e(this.adSession);
        if (!this.adSession.m90387f()) {
            try {
                this.adSession.start();
            } catch (Exception unused) {
            }
        }
        if (this.adSession.m90387f()) {
            this.adSession.m90392k();
        }
    }

    public void loaded() {
        C12887g.m90540a(this.adSession);
        C12887g.m90547e(this.adSession);
        this.adSession.m90393l();
    }

    public void loaded(@NonNull VastProperties vastProperties) {
        C12887g.m90541a(vastProperties, "VastProperties is null");
        C12887g.m90540a(this.adSession);
        C12887g.m90547e(this.adSession);
        this.adSession.m90383a(vastProperties.m90394a());
    }
}
