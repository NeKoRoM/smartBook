package com.iab.omid.library.mmadbridge.adsession.media;

import com.iab.omid.library.mmadbridge.utils.C12837d;
import com.iab.omid.library.mmadbridge.utils.C12840g;
import com.json.C14170v8;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class VastProperties {

    /* JADX INFO: renamed from: a */
    private final boolean f95038a;

    /* JADX INFO: renamed from: b */
    private final Float f95039b;

    /* JADX INFO: renamed from: c */
    private final boolean f95040c;

    /* JADX INFO: renamed from: d */
    private final Position f95041d;

    private VastProperties(boolean z2, Float f3, boolean z3, Position position) {
        this.f95038a = z2;
        this.f95039b = f3;
        this.f95040c = z3;
        this.f95041d = position;
    }

    public static VastProperties createVastPropertiesForNonSkippableMedia(boolean z2, Position position) {
        C12840g.m90302a(position, "Position is null");
        return new VastProperties(false, null, z2, position);
    }

    public static VastProperties createVastPropertiesForSkippableMedia(float f3, boolean z2, Position position) {
        C12840g.m90302a(position, "Position is null");
        return new VastProperties(true, Float.valueOf(f3), z2, position);
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m90138a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("skippable", this.f95038a);
            if (this.f95038a) {
                jSONObject.put("skipOffset", this.f95039b);
            }
            jSONObject.put("autoPlay", this.f95040c);
            jSONObject.put(C14170v8.h.f104147L, this.f95041d);
        } catch (JSONException e3) {
            C12837d.m90292a("VastProperties: JSON error", e3);
        }
        return jSONObject;
    }

    public Position getPosition() {
        return this.f95041d;
    }

    public Float getSkipOffset() {
        return this.f95039b;
    }

    public boolean isAutoPlay() {
        return this.f95040c;
    }

    public boolean isSkippable() {
        return this.f95038a;
    }
}
