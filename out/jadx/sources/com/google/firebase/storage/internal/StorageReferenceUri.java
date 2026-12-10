package com.google.firebase.storage.internal;

import android.net.Uri;
import com.google.firebase.emulators.EmulatedServiceSettings;
import com.google.firebase.storage.network.NetworkRequest;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.services.UnityAdsConstants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: loaded from: classes7.dex */
public class StorageReferenceUri {

    /* JADX INFO: renamed from: a */
    private final Uri f92551a;

    /* JADX INFO: renamed from: b */
    private final Uri f92552b;

    /* JADX INFO: renamed from: c */
    private final Uri f92553c;

    public StorageReferenceUri(Uri uri, EmulatedServiceSettings emulatedServiceSettings) {
        Uri uri2;
        this.f92553c = uri;
        if (emulatedServiceSettings == null) {
            uri2 = NetworkRequest.f92573k;
        } else {
            uri2 = Uri.parse("http://" + emulatedServiceSettings.m84950a() + StringUtils.PROCESS_POSTFIX_DELIMITER + emulatedServiceSettings.m84951b() + "/v0");
        }
        this.f92551a = uri2;
        Uri.Builder builderAppendEncodedPath = uri2.buildUpon().appendPath(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B).appendEncodedPath(uri.getAuthority());
        String strM87007a = Slashes.m87007a(uri.getPath());
        if (strM87007a.length() > 0 && !UnityAdsConstants.DefaultUrls.AD_ASSET_PATH.equals(strM87007a)) {
            builderAppendEncodedPath = builderAppendEncodedPath.appendPath("o").appendPath(strM87007a);
        }
        this.f92552b = builderAppendEncodedPath.build();
    }

    /* JADX INFO: renamed from: a */
    public Uri m87012a() {
        return this.f92553c;
    }

    /* JADX INFO: renamed from: b */
    public Uri m87013b() {
        return this.f92551a;
    }

    /* JADX INFO: renamed from: c */
    public Uri m87014c() {
        return this.f92552b;
    }
}
