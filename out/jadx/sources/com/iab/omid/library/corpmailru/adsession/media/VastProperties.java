package com.iab.omid.library.corpmailru.adsession.media;

import com.iab.omid.library.corpmailru.p206d.C12739c;
import com.iab.omid.library.corpmailru.p206d.C12741e;
import com.json.C14170v8;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class VastProperties {

    /* JADX INFO: renamed from: a */
    private final boolean f94805a;

    /* JADX INFO: renamed from: b */
    private final Float f94806b;

    /* JADX INFO: renamed from: c */
    private final boolean f94807c;

    /* JADX INFO: renamed from: d */
    private final Position f94808d;

    private VastProperties(boolean z2, Float f3, boolean z3, Position position) {
        this.f94805a = z2;
        this.f94806b = f3;
        this.f94807c = z3;
        this.f94808d = position;
    }

    public static VastProperties createVastPropertiesForNonSkippableMedia(boolean z2, Position position) {
        C12741e.m89796a(position, "Position is null");
        return new VastProperties(false, null, z2, position);
    }

    public static VastProperties createVastPropertiesForSkippableMedia(float f3, boolean z2, Position position) {
        C12741e.m89796a(position, "Position is null");
        return new VastProperties(true, Float.valueOf(f3), z2, position);
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m89704a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("skippable", this.f94805a);
            if (this.f94805a) {
                jSONObject.put("skipOffset", this.f94806b);
            }
            jSONObject.put("autoPlay", this.f94807c);
            jSONObject.put(C14170v8.h.f104147L, this.f94808d);
        } catch (JSONException e3) {
            C12739c.m89791a("VastProperties: JSON error", e3);
        }
        return jSONObject;
    }

    public Position getPosition() {
        return this.f94808d;
    }

    public Float getSkipOffset() {
        return this.f94806b;
    }

    public boolean isAutoPlay() {
        return this.f94807c;
    }

    public boolean isSkippable() {
        return this.f94805a;
    }
}
