package com.google.firebase.storage.network;

import com.google.firebase.FirebaseApp;
import com.google.firebase.storage.internal.StorageReferenceUri;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class UpdateMetadataNetworkRequest extends NetworkRequest {

    /* JADX INFO: renamed from: m */
    private final JSONObject f92592m;

    public UpdateMetadataNetworkRequest(StorageReferenceUri storageReferenceUri, FirebaseApp firebaseApp, JSONObject jSONObject) {
        super(storageReferenceUri, firebaseApp);
        this.f92592m = jSONObject;
        m87034G("X-HTTP-Method-Override", "PATCH");
    }

    @Override // com.google.firebase.storage.network.NetworkRequest
    /* JADX INFO: renamed from: e */
    protected String mo87019e() {
        return "PUT";
    }

    @Override // com.google.firebase.storage.network.NetworkRequest
    /* JADX INFO: renamed from: g */
    protected JSONObject mo87037g() {
        return this.f92592m;
    }
}
