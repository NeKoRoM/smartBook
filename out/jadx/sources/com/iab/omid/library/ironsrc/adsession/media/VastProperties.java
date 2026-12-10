package com.iab.omid.library.ironsrc.adsession.media;

import com.iab.omid.library.ironsrc.utils.C12787d;
import com.iab.omid.library.ironsrc.utils.C12790g;
import com.json.C14170v8;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class VastProperties {

    /* JADX INFO: renamed from: a */
    private final boolean f94914a;

    /* JADX INFO: renamed from: b */
    private final Float f94915b;

    /* JADX INFO: renamed from: c */
    private final boolean f94916c;

    /* JADX INFO: renamed from: d */
    private final Position f94917d;

    private VastProperties(boolean z2, Float f3, boolean z3, Position position) {
        this.f94914a = z2;
        this.f94915b = f3;
        this.f94916c = z3;
        this.f94917d = position;
    }

    public static VastProperties createVastPropertiesForNonSkippableMedia(boolean z2, Position position) {
        C12790g.m90054a(position, "Position is null");
        return new VastProperties(false, null, z2, position);
    }

    public static VastProperties createVastPropertiesForSkippableMedia(float f3, boolean z2, Position position) {
        C12790g.m90054a(position, "Position is null");
        return new VastProperties(true, Float.valueOf(f3), z2, position);
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m89906a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("skippable", this.f94914a);
            if (this.f94914a) {
                jSONObject.put("skipOffset", this.f94915b);
            }
            jSONObject.put("autoPlay", this.f94916c);
            jSONObject.put(C14170v8.h.f104147L, this.f94917d);
        } catch (JSONException e3) {
            C12787d.m90045a("VastProperties: JSON error", e3);
        }
        return jSONObject;
    }

    public Position getPosition() {
        return this.f94917d;
    }

    public Float getSkipOffset() {
        return this.f94915b;
    }

    public boolean isAutoPlay() {
        return this.f94916c;
    }

    public boolean isSkippable() {
        return this.f94914a;
    }
}
