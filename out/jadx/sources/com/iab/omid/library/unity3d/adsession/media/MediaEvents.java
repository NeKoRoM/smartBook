package com.iab.omid.library.unity3d.adsession.media;

import com.iab.omid.library.unity3d.adsession.AdSession;
import com.iab.omid.library.unity3d.adsession.C12858a;
import com.iab.omid.library.unity3d.internal.C12873h;
import com.iab.omid.library.unity3d.utils.C12883c;
import com.iab.omid.library.unity3d.utils.C12887g;
import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class MediaEvents {
    private final C12858a adSession;

    private MediaEvents(C12858a c12858a) {
        this.adSession = c12858a;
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
        C12858a c12858a = (C12858a) adSession;
        C12887g.m90541a(adSession, "AdSession is null");
        C12887g.m90548f(c12858a);
        C12887g.m90545c(c12858a);
        C12887g.m90544b(c12858a);
        C12887g.m90550h(c12858a);
        MediaEvents mediaEvents = new MediaEvents(c12858a);
        c12858a.getAdSessionStatePublisher().m90486a(mediaEvents);
        return mediaEvents;
    }

    public void adUserInteraction(InteractionType interactionType) {
        C12887g.m90541a(interactionType, "InteractionType is null");
        C12887g.m90540a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C12883c.m90518a(jSONObject, "interactionType", interactionType);
        this.adSession.getAdSessionStatePublisher().m90489a("adUserInteraction", jSONObject);
    }

    public void bufferFinish() {
        C12887g.m90540a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m90487a("bufferFinish");
    }

    public void bufferStart() {
        C12887g.m90540a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m90487a("bufferStart");
    }

    public void complete() {
        C12887g.m90540a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m90487a(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE);
    }

    public void firstQuartile() {
        C12887g.m90540a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m90487a("firstQuartile");
    }

    public void midpoint() {
        C12887g.m90540a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m90487a(CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT);
    }

    public void pause() {
        C12887g.m90540a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m90487a(CampaignEx.JSON_NATIVE_VIDEO_PAUSE);
    }

    public void playerStateChange(PlayerState playerState) {
        C12887g.m90541a(playerState, "PlayerState is null");
        C12887g.m90540a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C12883c.m90518a(jSONObject, "state", playerState);
        this.adSession.getAdSessionStatePublisher().m90489a("playerStateChange", jSONObject);
    }

    public void resume() {
        C12887g.m90540a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m90487a(CampaignEx.JSON_NATIVE_VIDEO_RESUME);
    }

    public void skipped() {
        C12887g.m90540a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m90487a("skipped");
    }

    public void start(float f3, float f4) {
        confirmValidDuration(f3);
        confirmValidVolume(f4);
        C12887g.m90540a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C12883c.m90518a(jSONObject, IronSourceConstants.EVENTS_DURATION, Float.valueOf(f3));
        C12883c.m90518a(jSONObject, "mediaPlayerVolume", Float.valueOf(f4));
        C12883c.m90518a(jSONObject, C14170v8.i.f104230P, Float.valueOf(C12873h.m90465c().m90467b()));
        this.adSession.getAdSessionStatePublisher().m90489a("start", jSONObject);
    }

    public void thirdQuartile() {
        C12887g.m90540a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m90487a("thirdQuartile");
    }

    public void volumeChange(float f3) {
        confirmValidVolume(f3);
        C12887g.m90540a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C12883c.m90518a(jSONObject, "mediaPlayerVolume", Float.valueOf(f3));
        C12883c.m90518a(jSONObject, C14170v8.i.f104230P, Float.valueOf(C12873h.m90465c().m90467b()));
        this.adSession.getAdSessionStatePublisher().m90489a("volumeChange", jSONObject);
    }
}
