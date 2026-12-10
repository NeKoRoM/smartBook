package com.iab.omid.library.bytedance2.adsession;

import androidx.annotation.NonNull;
import com.iab.omid.library.bytedance2.adsession.media.VastProperties;
import com.iab.omid.library.bytedance2.utils.C12702g;

/* JADX INFO: loaded from: classes3.dex */
public final class AdEvents {
    private final C12673a adSession;

    private AdEvents(C12673a c12673a) {
        this.adSession = c12673a;
    }

    public static AdEvents createAdEvents(AdSession adSession) {
        C12673a c12673a = (C12673a) adSession;
        C12702g.m89610a(adSession, "AdSession is null");
        C12702g.m89618g(c12673a);
        C12702g.m89613b(c12673a);
        AdEvents adEvents = new AdEvents(c12673a);
        c12673a.getAdSessionStatePublisher().m89550a(adEvents);
        return adEvents;
    }

    public void impressionOccurred() {
        C12702g.m89613b(this.adSession);
        C12702g.m89616e(this.adSession);
        if (!this.adSession.m89455f()) {
            try {
                this.adSession.start();
            } catch (Exception unused) {
            }
        }
        if (this.adSession.m89455f()) {
            this.adSession.m89460k();
        }
    }

    public void loaded() {
        C12702g.m89609a(this.adSession);
        C12702g.m89616e(this.adSession);
        this.adSession.m89461l();
    }

    public void loaded(@NonNull VastProperties vastProperties) {
        C12702g.m89610a(vastProperties, "VastProperties is null");
        C12702g.m89609a(this.adSession);
        C12702g.m89616e(this.adSession);
        this.adSession.m89451a(vastProperties.m89462a());
    }
}
