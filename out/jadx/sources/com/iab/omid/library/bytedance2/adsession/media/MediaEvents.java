package com.iab.omid.library.bytedance2.adsession.media;

import com.iab.omid.library.bytedance2.adsession.AdSession;
import com.iab.omid.library.bytedance2.adsession.C12673a;
import com.iab.omid.library.bytedance2.internal.C12688h;
import com.iab.omid.library.bytedance2.utils.C12698c;
import com.iab.omid.library.bytedance2.utils.C12702g;
import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class MediaEvents {
    private final C12673a adSession;

    private MediaEvents(C12673a c12673a) {
        this.adSession = c12673a;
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
        C12673a c12673a = (C12673a) adSession;
        C12702g.m89610a(adSession, "AdSession is null");
        C12702g.m89617f(c12673a);
        C12702g.m89614c(c12673a);
        C12702g.m89613b(c12673a);
        C12702g.m89619h(c12673a);
        MediaEvents mediaEvents = new MediaEvents(c12673a);
        c12673a.getAdSessionStatePublisher().m89555a(mediaEvents);
        return mediaEvents;
    }

    public void adUserInteraction(InteractionType interactionType) {
        C12702g.m89610a(interactionType, "InteractionType is null");
        C12702g.m89609a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C12698c.m89587a(jSONObject, "interactionType", interactionType);
        this.adSession.getAdSessionStatePublisher().m89558a("adUserInteraction", jSONObject);
    }

    public void bufferFinish() {
        C12702g.m89609a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m89556a("bufferFinish");
    }

    public void bufferStart() {
        C12702g.m89609a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m89556a("bufferStart");
    }

    public void complete() {
        C12702g.m89609a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m89556a(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE);
    }

    public void firstQuartile() {
        C12702g.m89609a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m89556a("firstQuartile");
    }

    public void midpoint() {
        C12702g.m89609a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m89556a(CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT);
    }

    public void pause() {
        C12702g.m89609a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m89556a(CampaignEx.JSON_NATIVE_VIDEO_PAUSE);
    }

    public void playerStateChange(PlayerState playerState) {
        C12702g.m89610a(playerState, "PlayerState is null");
        C12702g.m89609a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C12698c.m89587a(jSONObject, "state", playerState);
        this.adSession.getAdSessionStatePublisher().m89558a("playerStateChange", jSONObject);
    }

    public void resume() {
        C12702g.m89609a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m89556a(CampaignEx.JSON_NATIVE_VIDEO_RESUME);
    }

    public void skipped() {
        C12702g.m89609a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m89556a("skipped");
    }

    public void start(float f3, float f4) {
        confirmValidDuration(f3);
        confirmValidVolume(f4);
        C12702g.m89609a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C12698c.m89587a(jSONObject, IronSourceConstants.EVENTS_DURATION, Float.valueOf(f3));
        C12698c.m89587a(jSONObject, "mediaPlayerVolume", Float.valueOf(f4));
        C12698c.m89587a(jSONObject, C14170v8.i.f104230P, Float.valueOf(C12688h.m89534c().m89536b()));
        this.adSession.getAdSessionStatePublisher().m89558a("start", jSONObject);
    }

    public void thirdQuartile() {
        C12702g.m89609a(this.adSession);
        this.adSession.getAdSessionStatePublisher().m89556a("thirdQuartile");
    }

    public void volumeChange(float f3) {
        confirmValidVolume(f3);
        C12702g.m89609a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C12698c.m89587a(jSONObject, "mediaPlayerVolume", Float.valueOf(f3));
        C12698c.m89587a(jSONObject, C14170v8.i.f104230P, Float.valueOf(C12688h.m89534c().m89536b()));
        this.adSession.getAdSessionStatePublisher().m89558a("volumeChange", jSONObject);
    }
}
