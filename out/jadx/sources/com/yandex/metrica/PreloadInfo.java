package com.yandex.metrica;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes14.dex */
public class PreloadInfo {

    /* JADX INFO: renamed from: a */
    private String f144485a;

    /* JADX INFO: renamed from: b */
    private Map f144486b;

    /* JADX INFO: loaded from: classes12.dex */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        private String f144487a;

        /* JADX INFO: renamed from: b */
        private Map f144488b;

        private Builder(String str) {
            this.f144487a = str;
            this.f144488b = new HashMap();
        }

        public PreloadInfo build() {
            return new PreloadInfo(this);
        }

        public Builder setAdditionalParams(String str, String str2) {
            if (str != null && str2 != null) {
                this.f144488b.put(str, str2);
            }
            return this;
        }
    }

    private PreloadInfo(Builder builder) {
        this.f144485a = builder.f144487a;
        this.f144486b = Collections.unmodifiableMap(builder.f144488b);
    }

    public static Builder newBuilder(String str) {
        return new Builder(str);
    }

    public Map<String, String> getAdditionalParams() {
        return this.f144486b;
    }

    public String getTrackingId() {
        return this.f144485a;
    }
}
