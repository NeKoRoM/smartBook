package com.iab.omid.library.bytedance2.adsession;

import com.iab.omid.library.bytedance2.utils.C12698c;
import com.iab.omid.library.bytedance2.utils.C12702g;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes14.dex */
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
        C12702g.m89610a(creativeType, "CreativeType is null");
        C12702g.m89610a(impressionType, "ImpressionType is null");
        C12702g.m89610a(owner, "Impression owner is null");
        C12702g.m89608a(owner, creativeType, impressionType);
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
        C12698c.m89587a(jSONObject, "impressionOwner", this.impressionOwner);
        C12698c.m89587a(jSONObject, "mediaEventsOwner", this.mediaEventsOwner);
        C12698c.m89587a(jSONObject, "creativeType", this.creativeType);
        C12698c.m89587a(jSONObject, "impressionType", this.impressionType);
        C12698c.m89587a(jSONObject, "isolateVerificationScripts", Boolean.valueOf(this.isolateVerificationScripts));
        return jSONObject;
    }
}
