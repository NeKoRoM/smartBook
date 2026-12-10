package com.iab.omid.library.mmadbridge.adsession;

import com.iab.omid.library.mmadbridge.utils.C12836c;
import com.iab.omid.library.mmadbridge.utils.C12840g;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes12.dex */
public class AdSessionConfiguration {
    private final CreativeType creativeType;
    private final Owner impressionOwner;
    private final ImpressionType impressionType;
    private final boolean isolateVerificationScripts;
    private final Owner mediaEventsOwner;

    private AdSessionConfiguration(CreativeType creativeType, ImpressionType impressionType, Owner owner, Owner owner2, boolean z2) {
        this.creativeType = creativeType;
        this.impressionType = impressionType;
        this.impressionOwner = owner;
        if (owner2 == null) {
            this.mediaEventsOwner = Owner.NONE;
        } else {
            this.mediaEventsOwner = owner2;
        }
        this.isolateVerificationScripts = z2;
    }

    public static AdSessionConfiguration createAdSessionConfiguration(CreativeType creativeType, ImpressionType impressionType, Owner owner, Owner owner2, boolean z2) {
        C12840g.m90302a(creativeType, "CreativeType is null");
        C12840g.m90302a(impressionType, "ImpressionType is null");
        C12840g.m90302a(owner, "Impression owner is null");
        C12840g.m90300a(owner, creativeType, impressionType);
        return new AdSessionConfiguration(creativeType, impressionType, owner, owner2, z2);
    }

    public boolean isNativeImpressionOwner() {
        return Owner.NATIVE == this.impressionOwner;
    }

    public boolean isNativeMediaEventsOwner() {
        return Owner.NATIVE == this.mediaEventsOwner;
    }

    public JSONObject toJsonObject() {
        JSONObject jSONObject = new JSONObject();
        C12836c.m90277a(jSONObject, "impressionOwner", this.impressionOwner);
        C12836c.m90277a(jSONObject, "mediaEventsOwner", this.mediaEventsOwner);
        C12836c.m90277a(jSONObject, "creativeType", this.creativeType);
        C12836c.m90277a(jSONObject, "impressionType", this.impressionType);
        C12836c.m90277a(jSONObject, "isolateVerificationScripts", Boolean.valueOf(this.isolateVerificationScripts));
        return jSONObject;
    }
}
