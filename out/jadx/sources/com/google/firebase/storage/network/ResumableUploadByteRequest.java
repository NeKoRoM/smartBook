package com.google.firebase.storage.network;

import android.net.Uri;
import com.json.C13293am;

/* JADX INFO: loaded from: classes6.dex */
public class ResumableUploadByteRequest extends ResumableNetworkRequest {

    /* JADX INFO: renamed from: m */
    private final Uri f92585m;

    /* JADX INFO: renamed from: n */
    private final byte[] f92586n;

    /* JADX INFO: renamed from: o */
    private final int f92587o;

    @Override // com.google.firebase.storage.network.NetworkRequest
    /* JADX INFO: renamed from: e */
    protected String mo87019e() {
        return C13293am.f99295b;
    }

    @Override // com.google.firebase.storage.network.NetworkRequest
    /* JADX INFO: renamed from: h */
    protected byte[] mo87038h() {
        return this.f92586n;
    }

    @Override // com.google.firebase.storage.network.NetworkRequest
    /* JADX INFO: renamed from: i */
    protected int mo87039i() {
        int i3 = this.f92587o;
        if (i3 > 0) {
            return i3;
        }
        return 0;
    }

    @Override // com.google.firebase.storage.network.NetworkRequest
    /* JADX INFO: renamed from: u */
    public Uri mo87021u() {
        return this.f92585m;
    }
}
