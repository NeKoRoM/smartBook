package org.jose4j.jwk;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Map;
import javax.crypto.spec.SecretKeySpec;
import org.jose4j.base64url.Base64Url;

/* JADX INFO: loaded from: classes14.dex */
public class OctetSequenceJsonWebKey extends JsonWebKey {

    /* JADX INFO: renamed from: i */
    private byte[] f186419i;

    public OctetSequenceJsonWebKey(Map map) {
        super(map);
        this.f186419i = new Base64Url().m163814a(JsonWebKey.m163943g(map, CampaignEx.JSON_KEY_AD_K));
        this.f186409h = new SecretKeySpec(this.f186419i, "AES");
        m163949k(CampaignEx.JSON_KEY_AD_K);
    }

    /* JADX INFO: renamed from: q */
    private String m163956q() {
        return Base64Url.m163812h(this.f186419i);
    }

    @Override // org.jose4j.jwk.JsonWebKey
    /* JADX INFO: renamed from: a */
    protected void mo163944a(Map map, JsonWebKey.OutputControlLevel outputControlLevel) {
        if (JsonWebKey.OutputControlLevel.INCLUDE_SYMMETRIC.compareTo(outputControlLevel) >= 0) {
            map.put(CampaignEx.JSON_KEY_AD_K, m163956q());
        }
    }

    @Override // org.jose4j.jwk.JsonWebKey
    /* JADX INFO: renamed from: d */
    public String mo163937d() {
        return "oct";
    }
}
