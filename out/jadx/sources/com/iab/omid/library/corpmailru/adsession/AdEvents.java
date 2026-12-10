package com.iab.omid.library.corpmailru.adsession;

import android.support.annotation.NonNull;
import com.iab.omid.library.corpmailru.adsession.media.VastProperties;
import com.iab.omid.library.corpmailru.p206d.C12741e;

/* JADX INFO: loaded from: classes13.dex */
public final class AdEvents {
    private final C12724a adSession;

    private AdEvents(C12724a c12724a) {
        this.adSession = c12724a;
    }

    public static AdEvents createAdEvents(AdSession adSession) {
        C12724a c12724a = (C12724a) adSession;
        C12741e.m89796a(adSession, "AdSession is null");
        C12741e.m89801d(c12724a);
        C12741e.m89799b(c12724a);
        AdEvents adEvents = new AdEvents(c12724a);
        c12724a.getAdSessionStatePublisher().m89814a(adEvents);
        return adEvents;
    }

    public void impressionOccurred() {
        C12741e.m89799b(this.adSession);
        C12741e.m89803f(this.adSession);
        if (!this.adSession.m89699e()) {
            try {
                this.adSession.start();
            } catch (Exception unused) {
            }
        }
        if (this.adSession.m89699e()) {
            this.adSession.m89696b();
        }
    }

    public void loaded() {
        C12741e.m89800c(this.adSession);
        C12741e.m89803f(this.adSession);
        this.adSession.m89697c();
    }

    public void loaded(@NonNull VastProperties vastProperties) {
        C12741e.m89796a(vastProperties, "VastProperties is null");
        C12741e.m89800c(this.adSession);
        C12741e.m89803f(this.adSession);
        this.adSession.m89695a(vastProperties.m89704a());
    }
}
