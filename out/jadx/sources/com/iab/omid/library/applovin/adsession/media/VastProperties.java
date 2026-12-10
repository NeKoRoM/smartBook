package com.iab.omid.library.applovin.adsession.media;

import com.iab.omid.library.applovin.utils.C12652d;
import com.iab.omid.library.applovin.utils.C12655g;
import com.json.C14170v8;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class VastProperties {

    /* JADX INFO: renamed from: a */
    private final boolean f94545a;

    /* JADX INFO: renamed from: b */
    private final Float f94546b;

    /* JADX INFO: renamed from: c */
    private final boolean f94547c;

    /* JADX INFO: renamed from: d */
    private final Position f94548d;

    private VastProperties(boolean z2, Float f3, boolean z3, Position position) {
        this.f94545a = z2;
        this.f94546b = f3;
        this.f94547c = z3;
        this.f94548d = position;
    }

    public static VastProperties createVastPropertiesForNonSkippableMedia(boolean z2, Position position) {
        C12655g.m89373a(position, "Position is null");
        return new VastProperties(false, null, z2, position);
    }

    public static VastProperties createVastPropertiesForSkippableMedia(float f3, boolean z2, Position position) {
        C12655g.m89373a(position, "Position is null");
        return new VastProperties(true, Float.valueOf(f3), z2, position);
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m89218a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("skippable", this.f94545a);
            if (this.f94545a) {
                jSONObject.put("skipOffset", this.f94546b);
            }
            jSONObject.put("autoPlay", this.f94547c);
            jSONObject.put(C14170v8.h.f104147L, this.f94548d);
        } catch (JSONException e3) {
            C12652d.m89363a("VastProperties: JSON error", e3);
        }
        return jSONObject;
    }

    public Position getPosition() {
        return this.f94548d;
    }

    public Float getSkipOffset() {
        return this.f94546b;
    }

    public boolean isAutoPlay() {
        return this.f94547c;
    }

    public boolean isSkippable() {
        return this.f94545a;
    }
}
