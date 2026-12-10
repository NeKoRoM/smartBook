package com.google.firebase.storage.network;

import android.net.Uri;
import com.json.C13293am;

/* JADX INFO: loaded from: classes14.dex */
public class ResumableUploadQueryRequest extends ResumableNetworkRequest {

    /* JADX INFO: renamed from: m */
    private final Uri f92590m;

    @Override // com.google.firebase.storage.network.NetworkRequest
    /* JADX INFO: renamed from: e */
    protected String mo87019e() {
        return C13293am.f99295b;
    }

    @Override // com.google.firebase.storage.network.NetworkRequest
    /* JADX INFO: renamed from: u */
    public Uri mo87021u() {
        return this.f92590m;
    }
}
