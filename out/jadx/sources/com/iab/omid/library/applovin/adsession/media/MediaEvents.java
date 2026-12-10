package com.iab.omid.library.applovin.adsession.media;

import com.iab.omid.library.applovin.adsession.AdSession;
import com.iab.omid.library.applovin.adsession.C12625a;
import com.iab.omid.library.applovin.internal.C12641i;
import com.iab.omid.library.applovin.utils.C12651c;
import com.iab.omid.library.applovin.utils.C12655g;
import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class MediaEvents {
    private final C12625a adSession;

    private MediaEvents(C12625a c12625a) {
        this.adSession = c12625a;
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
        C12625a c12625a = (C12625a) adSession;
        C12655g.m89373a(adSession, "AdSession is null");
        C12655g.m89380f(c12625a);
        C12655g.m89377c(c12625a);
        C12655g.m89376b(c12625a);
        C12655g.m89382h(c12625a);
        MediaEvents mediaEvents = new MediaEvents(c12625a);
        c12625a.getAdSessionStatePublisher().m89317a(mediaEvents);
        return mediaEvents;
    }

    public void adUserInteraction(InteractionType interactionType) {
        C12655g.m89373a(interactionType, "InteractionType is null");
        C12655g.m89372a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C12651c.m89349a(jSONObject, "interactionType", interactionType);
        this.adSession.getAdSessionStatePublisher().m89320a("adUserInteraction", jSONObject);
    }

    public void bufferFinish() {
        C12655g.m89372a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m89318a("bufferFinish");
    }

    public void bufferStart() {
        C12655g.m89372a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m89318a("bufferStart");
    }

    public void complete() {
        C12655g.m89372a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m89318a(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE);
    }

    public void firstQuartile() {
        C12655g.m89372a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m89318a("firstQuartile");
    }

    public void midpoint() {
        C12655g.m89372a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m89318a(CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT);
    }

    public void pause() {
        C12655g.m89372a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m89318a(CampaignEx.JSON_NATIVE_VIDEO_PAUSE);
    }

    public void playerStateChange(PlayerState playerState) {
        C12655g.m89373a(playerState, "PlayerState is null");
        C12655g.m89372a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C12651c.m89349a(jSONObject, "state", playerState);
        this.adSession.getAdSessionStatePublisher().m89320a("playerStateChange", jSONObject);
    }

    public void resume() {
        C12655g.m89372a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m89318a(CampaignEx.JSON_NATIVE_VIDEO_RESUME);
    }

    public void skipped() {
        C12655g.m89372a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m89318a("skipped");
    }

    public void start(float f3, float f4) {
        confirmValidDuration(f3);
        confirmValidVolume(f4);
        C12655g.m89372a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C12651c.m89349a(jSONObject, IronSourceConstants.EVENTS_DURATION, Float.valueOf(f3));
        C12651c.m89349a(jSONObject, "mediaPlayerVolume", Float.valueOf(f4));
        C12651c.m89349a(jSONObject, C14170v8.i.f104230P, Float.valueOf(C12641i.m89296c().m89298b()));
        this.adSession.getAdSessionStatePublisher().m89320a("start", jSONObject);
    }

    public void thirdQuartile() {
        C12655g.m89372a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m89318a("thirdQuartile");
    }

    public void volumeChange(float f3) {
        confirmValidVolume(f3);
        C12655g.m89372a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C12651c.m89349a(jSONObject, "mediaPlayerVolume", Float.valueOf(f3));
        C12651c.m89349a(jSONObject, C14170v8.i.f104230P, Float.valueOf(C12641i.m89296c().m89298b()));
        this.adSession.getAdSessionStatePublisher().m89320a("volumeChange", jSONObject);
    }
}
