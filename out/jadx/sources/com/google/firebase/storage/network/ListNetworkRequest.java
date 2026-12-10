package com.google.firebase.storage.network;

import android.net.Uri;
import android.text.TextUtils;
import com.google.firebase.FirebaseApp;
import com.google.firebase.storage.internal.StorageReferenceUri;
import com.json.C13293am;
import com.unity3d.services.UnityAdsConstants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class ListNetworkRequest extends NetworkRequest {

    /* JADX INFO: renamed from: m */
    private final Integer f92571m;

    /* JADX INFO: renamed from: n */
    private final String f92572n;

    public ListNetworkRequest(StorageReferenceUri storageReferenceUri, FirebaseApp firebaseApp, Integer num, String str) {
        super(storageReferenceUri, firebaseApp);
        this.f92571m = num;
        this.f92572n = str;
    }

    @Override // com.google.firebase.storage.network.NetworkRequest
    /* JADX INFO: renamed from: e */
    protected String mo87019e() {
        return C13293am.f99294a;
    }

    @Override // com.google.firebase.storage.network.NetworkRequest
    /* JADX INFO: renamed from: l */
    protected Map mo87020l() {
        HashMap map = new HashMap();
        String strM87040j = m87040j();
        if (!strM87040j.isEmpty()) {
            map.put("prefix", strM87040j + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
        }
        map.put("delimiter", UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
        Integer num = this.f92571m;
        if (num != null) {
            map.put("maxResults", Integer.toString(num.intValue()));
        }
        if (!TextUtils.isEmpty(this.f92572n)) {
            map.put("pageToken", this.f92572n);
        }
        return map;
    }

    @Override // com.google.firebase.storage.network.NetworkRequest
    /* JADX INFO: renamed from: u */
    public Uri mo87021u() {
        return Uri.parse(m87047s().m87013b() + "/b/" + m87047s().m87012a().getAuthority() + "/o");
    }
}
