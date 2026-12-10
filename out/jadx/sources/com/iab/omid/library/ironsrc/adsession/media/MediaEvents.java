package com.iab.omid.library.ironsrc.adsession.media;

import com.iab.omid.library.ironsrc.adsession.AdSession;
import com.iab.omid.library.ironsrc.adsession.C12761a;
import com.iab.omid.library.ironsrc.internal.C12776h;
import com.iab.omid.library.ironsrc.utils.C12786c;
import com.iab.omid.library.ironsrc.utils.C12790g;
import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class MediaEvents {
    private final C12761a adSession;

    private MediaEvents(C12761a c12761a) {
        this.adSession = c12761a;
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
        C12761a c12761a = (C12761a) adSession;
        C12790g.m90054a(adSession, "AdSession is null");
        C12790g.m90061f(c12761a);
        C12790g.m90058c(c12761a);
        C12790g.m90057b(c12761a);
        C12790g.m90063h(c12761a);
        MediaEvents mediaEvents = new MediaEvents(c12761a);
        c12761a.getAdSessionStatePublisher().m89999a(mediaEvents);
        return mediaEvents;
    }

    public void adUserInteraction(InteractionType interactionType) {
        C12790g.m90054a(interactionType, "InteractionType is null");
        C12790g.m90053a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C12786c.m90031a(jSONObject, "interactionType", interactionType);
        this.adSession.getAdSessionStatePublisher().m90002a("adUserInteraction", jSONObject);
    }

    public void bufferFinish() {
        C12790g.m90053a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m90000a("bufferFinish");
    }

    public void bufferStart() {
        C12790g.m90053a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m90000a("bufferStart");
    }

    public void complete() {
        C12790g.m90053a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m90000a(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE);
    }

    public void firstQuartile() {
        C12790g.m90053a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m90000a("firstQuartile");
    }

    public void midpoint() {
        C12790g.m90053a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m90000a(CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT);
    }

    public void pause() {
        C12790g.m90053a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m90000a(CampaignEx.JSON_NATIVE_VIDEO_PAUSE);
    }

    public void playerStateChange(PlayerState playerState) {
        C12790g.m90054a(playerState, "PlayerState is null");
        C12790g.m90053a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C12786c.m90031a(jSONObject, "state", playerState);
        this.adSession.getAdSessionStatePublisher().m90002a("playerStateChange", jSONObject);
    }

    public void resume() {
        C12790g.m90053a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m90000a(CampaignEx.JSON_NATIVE_VIDEO_RESUME);
    }

    public void skipped() {
        C12790g.m90053a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m90000a("skipped");
    }

    public void start(float f3, float f4) {
        confirmValidDuration(f3);
        confirmValidVolume(f4);
        C12790g.m90053a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C12786c.m90031a(jSONObject, IronSourceConstants.EVENTS_DURATION, Float.valueOf(f3));
        C12786c.m90031a(jSONObject, "mediaPlayerVolume", Float.valueOf(f4));
        C12786c.m90031a(jSONObject, C14170v8.i.f104230P, Float.valueOf(C12776h.m89978c().m89980b()));
        this.adSession.getAdSessionStatePublisher().m90002a("start", jSONObject);
    }

    public void thirdQuartile() {
        C12790g.m90053a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m90000a("thirdQuartile");
    }

    public void volumeChange(float f3) {
        confirmValidVolume(f3);
        C12790g.m90053a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C12786c.m90031a(jSONObject, "mediaPlayerVolume", Float.valueOf(f3));
        C12786c.m90031a(jSONObject, C14170v8.i.f104230P, Float.valueOf(C12776h.m89978c().m89980b()));
        this.adSession.getAdSessionStatePublisher().m90002a("volumeChange", jSONObject);
    }
}
