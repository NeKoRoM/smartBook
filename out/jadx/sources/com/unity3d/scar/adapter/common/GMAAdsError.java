package com.unity3d.scar.adapter.common;

import com.unity3d.scar.adapter.common.scarads.ScarAdMetadata;

/* JADX INFO: loaded from: classes11.dex */
public class GMAAdsError extends WebViewAdsError {
    public GMAAdsError(GMAEvent gMAEvent, String str, Object... objArr) {
        super(gMAEvent, str, objArr);
    }

    public GMAAdsError(GMAEvent gMAEvent, Object... objArr) {
        super(gMAEvent, null, objArr);
    }

    /* JADX INFO: renamed from: a */
    public static GMAAdsError m119747a(ScarAdMetadata scarAdMetadata) {
        String str = String.format("Cannot show ad that is not loaded for placement %s", scarAdMetadata.m119767c());
        return new GMAAdsError(GMAEvent.AD_NOT_LOADED_ERROR, str, scarAdMetadata.m119767c(), scarAdMetadata.m119768d(), str);
    }

    /* JADX INFO: renamed from: b */
    public static GMAAdsError m119748b(String str) {
        return new GMAAdsError(GMAEvent.SCAR_UNSUPPORTED, str, new Object[0]);
    }

    /* JADX INFO: renamed from: c */
    public static GMAAdsError m119749c(ScarAdMetadata scarAdMetadata, String str) {
        return new GMAAdsError(GMAEvent.INTERNAL_LOAD_ERROR, str, scarAdMetadata.m119767c(), scarAdMetadata.m119768d(), str);
    }

    /* JADX INFO: renamed from: d */
    public static GMAAdsError m119750d(ScarAdMetadata scarAdMetadata, String str) {
        return new GMAAdsError(GMAEvent.INTERNAL_SHOW_ERROR, str, scarAdMetadata.m119767c(), scarAdMetadata.m119768d(), str);
    }

    /* JADX INFO: renamed from: e */
    public static GMAAdsError m119751e(String str) {
        return new GMAAdsError(GMAEvent.INTERNAL_SIGNALS_ERROR, str, str);
    }

    /* JADX INFO: renamed from: f */
    public static GMAAdsError m119752f(String str, String str2, String str3) {
        return new GMAAdsError(GMAEvent.NO_AD_ERROR, str3, str, str2, str3);
    }

    /* JADX INFO: renamed from: g */
    public static GMAAdsError m119753g(ScarAdMetadata scarAdMetadata) {
        String str = String.format("Missing queryInfoMetadata for ad %s", scarAdMetadata.m119767c());
        return new GMAAdsError(GMAEvent.QUERY_NOT_FOUND_ERROR, str, scarAdMetadata.m119767c(), scarAdMetadata.m119768d(), str);
    }

    @Override // com.unity3d.scar.adapter.common.WebViewAdsError
    public String getDomain() {
        return "GMA";
    }
}
