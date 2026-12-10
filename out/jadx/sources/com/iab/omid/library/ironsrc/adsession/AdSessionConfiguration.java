package com.iab.omid.library.ironsrc.adsession;

import com.iab.omid.library.ironsrc.utils.C12786c;
import com.iab.omid.library.ironsrc.utils.C12790g;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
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
        C12790g.m90054a(creativeType, "CreativeType is null");
        C12790g.m90054a(impressionType, "ImpressionType is null");
        C12790g.m90054a(owner, "Impression owner is null");
        C12790g.m90052a(owner, creativeType, impressionType);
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
        C12786c.m90031a(jSONObject, "impressionOwner", this.impressionOwner);
        C12786c.m90031a(jSONObject, "mediaEventsOwner", this.mediaEventsOwner);
        C12786c.m90031a(jSONObject, "creativeType", this.creativeType);
        C12786c.m90031a(jSONObject, "impressionType", this.impressionType);
        C12786c.m90031a(jSONObject, "isolateVerificationScripts", Boolean.valueOf(this.isolateVerificationScripts));
        return jSONObject;
    }
}
