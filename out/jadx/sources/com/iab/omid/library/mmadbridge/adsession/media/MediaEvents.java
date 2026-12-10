package com.iab.omid.library.mmadbridge.adsession.media;

import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.iab.omid.library.mmadbridge.adsession.C12809a;
import com.iab.omid.library.mmadbridge.internal.C12825i;
import com.iab.omid.library.mmadbridge.utils.C12836c;
import com.iab.omid.library.mmadbridge.utils.C12840g;
import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class MediaEvents {
    private final C12809a adSession;

    private MediaEvents(C12809a c12809a) {
        this.adSession = c12809a;
    }

    private void confirmValidDuration(float f3) {
        if (f3 <= 0.0f) {
            throw new IllegalArgumentException("Invalid Media duration");
        }
    }

    private void confirmValidVolume(float f3) {
        if (f3 < 0.0f || f3 > 1.0f) {
            throw new IllegalArgumentException("Invalid Media volume");
        }
    }

    public static MediaEvents createMediaEvents(AdSession adSession) {
        C12809a c12809a = (C12809a) adSession;
        C12840g.m90302a(adSession, "AdSession is null");
        C12840g.m90309f(c12809a);
        C12840g.m90306c(c12809a);
        C12840g.m90305b(c12809a);
        C12840g.m90311h(c12809a);
        MediaEvents mediaEvents = new MediaEvents(c12809a);
        c12809a.getAdSessionStatePublisher().m90244a(mediaEvents);
        return mediaEvents;
    }

    public void adUserInteraction(InteractionType interactionType) {
        C12840g.m90302a(interactionType, "InteractionType is null");
        C12840g.m90301a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C12836c.m90277a(jSONObject, "interactionType", interactionType);
        this.adSession.getAdSessionStatePublisher().m90247a("adUserInteraction", jSONObject);
    }

    public void bufferFinish() {
        C12840g.m90301a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m90245a("bufferFinish");
    }

    public void bufferStart() {
        C12840g.m90301a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m90245a("bufferStart");
    }

    public void complete() {
        C12840g.m90301a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m90245a(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE);
    }

    public void firstQuartile() {
        C12840g.m90301a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m90245a("firstQuartile");
    }

    public void midpoint() {
        C12840g.m90301a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m90245a(CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT);
    }

    public void pause() {
        C12840g.m90301a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m90245a(CampaignEx.JSON_NATIVE_VIDEO_PAUSE);
    }

    public void playerStateChange(PlayerState playerState) {
        C12840g.m90302a(playerState, "PlayerState is null");
        C12840g.m90301a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C12836c.m90277a(jSONObject, "state", playerState);
        this.adSession.getAdSessionStatePublisher().m90247a("playerStateChange", jSONObject);
    }

    public void resume() {
        C12840g.m90301a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m90245a(CampaignEx.JSON_NATIVE_VIDEO_RESUME);
    }

    public void skipped() {
        C12840g.m90301a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m90245a("skipped");
    }

    public void start(float f3, float f4) {
        confirmValidDuration(f3);
        confirmValidVolume(f4);
        C12840g.m90301a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C12836c.m90277a(jSONObject, IronSourceConstants.EVENTS_DURATION, Float.valueOf(f3));
        C12836c.m90277a(jSONObject, "mediaPlayerVolume", Float.valueOf(f4));
        C12836c.m90277a(jSONObject, C14170v8.i.f104230P, Float.valueOf(C12825i.m90217c().m90219b()));
        this.adSession.getAdSessionStatePublisher().m90247a("start", jSONObject);
    }

    public void thirdQuartile() {
        C12840g.m90301a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m90245a("thirdQuartile");
    }

    public void volumeChange(float f3) {
        confirmValidVolume(f3);
        C12840g.m90301a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C12836c.m90277a(jSONObject, "mediaPlayerVolume", Float.valueOf(f3));
        C12836c.m90277a(jSONObject, C14170v8.i.f104230P, Float.valueOf(C12825i.m90217c().m90219b()));
        this.adSession.getAdSessionStatePublisher().m90247a("volumeChange", jSONObject);
    }
}
