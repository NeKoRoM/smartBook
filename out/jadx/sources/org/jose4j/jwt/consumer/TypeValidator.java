package org.jose4j.jwt.consumer;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: loaded from: classes13.dex */
public class TypeValidator implements ErrorCodeValidator {

    /* JADX INFO: loaded from: classes9.dex */
    static class MediaTypeParseException extends Exception {
    }

    /* JADX INFO: loaded from: classes9.dex */
    static class SimpleMediaType {

        /* JADX INFO: renamed from: a */
        private String f186453a;

        /* JADX INFO: renamed from: b */
        private String f186454b;

        /* JADX INFO: renamed from: a */
        String m164009a() {
            return this.f186453a + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + this.f186454b;
        }

        public String toString() {
            return m164009a();
        }
    }
}
