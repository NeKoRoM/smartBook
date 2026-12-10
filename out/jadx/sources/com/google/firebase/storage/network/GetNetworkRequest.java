package com.google.firebase.storage.network;

import com.google.firebase.FirebaseApp;
import com.google.firebase.storage.internal.StorageReferenceUri;
import com.json.C13293am;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.Command;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class GetNetworkRequest extends NetworkRequest {
    public GetNetworkRequest(StorageReferenceUri storageReferenceUri, FirebaseApp firebaseApp, long j3) {
        super(storageReferenceUri, firebaseApp);
        if (j3 != 0) {
            super.m87034G(Command.HTTP_HEADER_RANGE, "bytes=" + j3 + "-");
        }
    }

    @Override // com.google.firebase.storage.network.NetworkRequest
    /* JADX INFO: renamed from: e */
    protected String mo87019e() {
        return C13293am.f99294a;
    }

    @Override // com.google.firebase.storage.network.NetworkRequest
    /* JADX INFO: renamed from: l */
    protected Map mo87020l() {
        return Collections.singletonMap("alt", C14170v8.h.f104142I0);
    }
}
