package com.google.firebase.storage.network;

import android.net.Uri;
import com.json.C13293am;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ResumableUploadStartRequest extends ResumableNetworkRequest {

    /* JADX INFO: renamed from: m */
    private final JSONObject f92591m;

    @Override // com.google.firebase.storage.network.NetworkRequest
    /* JADX INFO: renamed from: e */
    protected String mo87019e() {
        return C13293am.f99295b;
    }

    @Override // com.google.firebase.storage.network.NetworkRequest
    /* JADX INFO: renamed from: g */
    protected JSONObject mo87037g() {
        return this.f92591m;
    }

    @Override // com.google.firebase.storage.network.NetworkRequest
    /* JADX INFO: renamed from: l */
    protected Map mo87020l() {
        HashMap map = new HashMap();
        map.put("name", m87040j());
        map.put("uploadType", "resumable");
        return map;
    }

    @Override // com.google.firebase.storage.network.NetworkRequest
    /* JADX INFO: renamed from: u */
    public Uri mo87021u() {
        String authority = m87047s().m87012a().getAuthority();
        Uri.Builder builderBuildUpon = m87047s().m87013b().buildUpon();
        builderBuildUpon.appendPath(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B);
        builderBuildUpon.appendPath(authority);
        builderBuildUpon.appendPath("o");
        return builderBuildUpon.build();
    }
}
