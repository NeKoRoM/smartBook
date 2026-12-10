package com.iab.omid.library.unity3d.adsession.media;

import com.iab.omid.library.unity3d.utils.C12884d;
import com.iab.omid.library.unity3d.utils.C12887g;
import com.json.C14170v8;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class VastProperties {

    /* JADX INFO: renamed from: a */
    private final boolean f95174a;

    /* JADX INFO: renamed from: b */
    private final Float f95175b;

    /* JADX INFO: renamed from: c */
    private final boolean f95176c;

    /* JADX INFO: renamed from: d */
    private final Position f95177d;

    private VastProperties(boolean z2, Float f3, boolean z3, Position position) {
        this.f95174a = z2;
        this.f95175b = f3;
        this.f95176c = z3;
        this.f95177d = position;
    }

    public static VastProperties createVastPropertiesForNonSkippableMedia(boolean z2, Position position) {
        C12887g.m90541a(position, "Position is null");
        return new VastProperties(false, null, z2, position);
    }

    public static VastProperties createVastPropertiesForSkippableMedia(float f3, boolean z2, Position position) {
        C12887g.m90541a(position, "Position is null");
        return new VastProperties(true, Float.valueOf(f3), z2, position);
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m90394a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("skippable", this.f95174a);
            if (this.f95174a) {
                jSONObject.put("skipOffset", this.f95175b);
            }
            jSONObject.put("autoPlay", this.f95176c);
            jSONObject.put(C14170v8.h.f104147L, this.f95177d);
        } catch (JSONException e3) {
            C12884d.m90532a("VastProperties: JSON error", e3);
        }
        return jSONObject;
    }

    public Position getPosition() {
        return this.f95177d;
    }

    public Float getSkipOffset() {
        return this.f95175b;
    }

    public boolean isAutoPlay() {
        return this.f95176c;
    }

    public boolean isSkippable() {
        return this.f95174a;
    }
}
