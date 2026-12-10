package com.google.firebase.storage.network;

import android.net.Uri;
import com.google.firebase.FirebaseApp;
import com.google.firebase.storage.internal.StorageReferenceUri;
import com.json.C13293am;

/* JADX INFO: loaded from: classes13.dex */
public class ResumableUploadCancelRequest extends ResumableNetworkRequest {

    /* JADX INFO: renamed from: n */
    public static boolean f92588n;

    /* JADX INFO: renamed from: m */
    private final Uri f92589m;

    public ResumableUploadCancelRequest(StorageReferenceUri storageReferenceUri, FirebaseApp firebaseApp, Uri uri) {
        super(storageReferenceUri, firebaseApp);
        f92588n = true;
        this.f92589m = uri;
        super.m87034G("X-Goog-Upload-Protocol", "resumable");
        super.m87034G("X-Goog-Upload-Command", "cancel");
    }

    @Override // com.google.firebase.storage.network.NetworkRequest
    /* JADX INFO: renamed from: e */
    protected String mo87019e() {
        return C13293am.f99295b;
    }

    @Override // com.google.firebase.storage.network.NetworkRequest
    /* JADX INFO: renamed from: u */
    public Uri mo87021u() {
        return this.f92589m;
    }
}
