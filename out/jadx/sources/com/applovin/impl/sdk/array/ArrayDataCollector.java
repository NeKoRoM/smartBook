package com.applovin.impl.sdk.array;

import androidx.annotation.Nullable;
import com.applovin.array.apphub.aidl.IAppHubService;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;

/* JADX INFO: loaded from: classes9.dex */
public class ArrayDataCollector {
    private static final String TAG = "ArrayService";
    private final C5030n logger;
    private final C5018j sdk;

    public ArrayDataCollector(C5018j c5018j) {
        this.sdk = c5018j;
        this.logger = c5018j.m52003I();
    }

    public long collectAppHubVersionCode(IAppHubService iAppHubService) {
        try {
            return iAppHubService.getAppHubVersionCode();
        } catch (Throwable th) {
            if (!C5030n.m52216a()) {
                return -1L;
            }
            this.logger.m52228a(TAG, "Failed to collect version code", th);
            return -1L;
        }
    }

    @Nullable
    public Boolean collectDirectDownloadEnabled(IAppHubService iAppHubService) {
        try {
            return Boolean.valueOf(iAppHubService.getEnabledFeatures().getBoolean("DIRECT_DOWNLOAD"));
        } catch (Throwable th) {
            if (!C5030n.m52216a()) {
                return null;
            }
            this.logger.m52228a(TAG, "Failed to collect enabled features", th);
            return null;
        }
    }

    @Nullable
    public String collectRandomUserToken(IAppHubService iAppHubService) {
        try {
            return iAppHubService.getRandomUserToken();
        } catch (Throwable th) {
            if (!C5030n.m52216a()) {
                return null;
            }
            this.logger.m52228a(TAG, "Failed to collect random user token", th);
            return null;
        }
    }
}
