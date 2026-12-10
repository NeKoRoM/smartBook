package com.iab.omid.library.applovin.adsession;

import com.iab.omid.library.applovin.utils.C12651c;
import com.iab.omid.library.applovin.utils.C12655g;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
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
        C12655g.m89373a(creativeType, "CreativeType is null");
        C12655g.m89373a(impressionType, "ImpressionType is null");
        C12655g.m89373a(owner, "Impression owner is null");
        C12655g.m89371a(owner, creativeType, impressionType);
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
        C12651c.m89349a(jSONObject, "impressionOwner", this.impressionOwner);
        C12651c.m89349a(jSONObject, "mediaEventsOwner", this.mediaEventsOwner);
        C12651c.m89349a(jSONObject, "creativeType", this.creativeType);
        C12651c.m89349a(jSONObject, "impressionType", this.impressionType);
        C12651c.m89349a(jSONObject, "isolateVerificationScripts", Boolean.valueOf(this.isolateVerificationScripts));
        return jSONObject;
    }
}
