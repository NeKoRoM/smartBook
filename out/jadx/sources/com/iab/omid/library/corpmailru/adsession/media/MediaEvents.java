package com.iab.omid.library.corpmailru.adsession.media;

import com.iab.omid.library.corpmailru.adsession.AdSession;
import com.iab.omid.library.corpmailru.adsession.C12724a;
import com.iab.omid.library.corpmailru.p204b.C12731f;
import com.iab.omid.library.corpmailru.p206d.C12738b;
import com.iab.omid.library.corpmailru.p206d.C12741e;
import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public final class MediaEvents {
    private final C12724a adSession;

    private MediaEvents(C12724a c12724a) {
        this.adSession = c12724a;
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
        C12724a c12724a = (C12724a) adSession;
        C12741e.m89796a(adSession, "AdSession is null");
        C12741e.m89804g(c12724a);
        C12741e.m89795a(c12724a);
        C12741e.m89799b(c12724a);
        C12741e.m89802e(c12724a);
        MediaEvents mediaEvents = new MediaEvents(c12724a);
        c12724a.getAdSessionStatePublisher().m89819a(mediaEvents);
        return mediaEvents;
    }

    public void adUserInteraction(InteractionType interactionType) {
        C12741e.m89796a(interactionType, "InteractionType is null");
        C12741e.m89800c(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C12738b.m89780a(jSONObject, "interactionType", interactionType);
        this.adSession.getAdSessionStatePublisher().m89822a("adUserInteraction", jSONObject);
    }

    public void bufferFinish() {
        C12741e.m89800c(this.adSession);
        this.adSession.getAdSessionStatePublisher().m89820a("bufferFinish");
    }

    public void bufferStart() {
        C12741e.m89800c(this.adSession);
        this.adSession.getAdSessionStatePublisher().m89820a("bufferStart");
    }

    public void complete() {
        C12741e.m89800c(this.adSession);
        this.adSession.getAdSessionStatePublisher().m89820a(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE);
    }

    public void firstQuartile() {
        C12741e.m89800c(this.adSession);
        this.adSession.getAdSessionStatePublisher().m89820a("firstQuartile");
    }

    public void midpoint() {
        C12741e.m89800c(this.adSession);
        this.adSession.getAdSessionStatePublisher().m89820a(CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT);
    }

    public void pause() {
        C12741e.m89800c(this.adSession);
        this.adSession.getAdSessionStatePublisher().m89820a(CampaignEx.JSON_NATIVE_VIDEO_PAUSE);
    }

    public void playerStateChange(PlayerState playerState) {
        C12741e.m89796a(playerState, "PlayerState is null");
        C12741e.m89800c(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C12738b.m89780a(jSONObject, "state", playerState);
        this.adSession.getAdSessionStatePublisher().m89822a("playerStateChange", jSONObject);
    }

    public void resume() {
        C12741e.m89800c(this.adSession);
        this.adSession.getAdSessionStatePublisher().m89820a(CampaignEx.JSON_NATIVE_VIDEO_RESUME);
    }

    public void skipped() {
        C12741e.m89800c(this.adSession);
        this.adSession.getAdSessionStatePublisher().m89820a("skipped");
    }

    public void start(float f3, float f4) {
        confirmValidDuration(f3);
        confirmValidVolume(f4);
        C12741e.m89800c(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C12738b.m89780a(jSONObject, IronSourceConstants.EVENTS_DURATION, Float.valueOf(f3));
        C12738b.m89780a(jSONObject, "mediaPlayerVolume", Float.valueOf(f4));
        C12738b.m89780a(jSONObject, C14170v8.i.f104230P, Float.valueOf(C12731f.m89750a().m89755d()));
        this.adSession.getAdSessionStatePublisher().m89822a("start", jSONObject);
    }

    public void thirdQuartile() {
        C12741e.m89800c(this.adSession);
        this.adSession.getAdSessionStatePublisher().m89820a("thirdQuartile");
    }

    public void volumeChange(float f3) {
        confirmValidVolume(f3);
        C12741e.m89800c(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C12738b.m89780a(jSONObject, "mediaPlayerVolume", Float.valueOf(f3));
        C12738b.m89780a(jSONObject, C14170v8.i.f104230P, Float.valueOf(C12731f.m89750a().m89755d()));
        this.adSession.getAdSessionStatePublisher().m89822a("volumeChange", jSONObject);
    }
}
