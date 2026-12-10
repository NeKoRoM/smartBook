package com.iab.omid.library.bytedance2.adsession.media;

import com.iab.omid.library.bytedance2.utils.C12699d;
import com.iab.omid.library.bytedance2.utils.C12702g;
import com.json.C14170v8;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class VastProperties {

    /* JADX INFO: renamed from: a */
    private final boolean f94675a;

    /* JADX INFO: renamed from: b */
    private final Float f94676b;

    /* JADX INFO: renamed from: c */
    private final boolean f94677c;

    /* JADX INFO: renamed from: d */
    private final Position f94678d;

    private VastProperties(boolean z2, Float f3, boolean z3, Position position) {
        this.f94675a = z2;
        this.f94676b = f3;
        this.f94677c = z3;
        this.f94678d = position;
    }

    public static VastProperties createVastPropertiesForNonSkippableMedia(boolean z2, Position position) {
        C12702g.m89610a(position, "Position is null");
        return new VastProperties(false, null, z2, position);
    }

    public static VastProperties createVastPropertiesForSkippableMedia(float f3, boolean z2, Position position) {
        C12702g.m89610a(position, "Position is null");
        return new VastProperties(true, Float.valueOf(f3), z2, position);
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m89462a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("skippable", this.f94675a);
            if (this.f94675a) {
                jSONObject.put("skipOffset", this.f94676b);
            }
            jSONObject.put("autoPlay", this.f94677c);
            jSONObject.put(C14170v8.h.f104147L, this.f94678d);
        } catch (JSONException e3) {
            C12699d.m89601a("VastProperties: JSON error", e3);
        }
        return jSONObject;
    }

    public Position getPosition() {
        return this.f94678d;
    }

    public Float getSkipOffset() {
        return this.f94676b;
    }

    public boolean isAutoPlay() {
        return this.f94677c;
    }

    public boolean isSkippable() {
        return this.f94675a;
    }
}
