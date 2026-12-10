package io.appmetrica.analytics;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class PreloadInfo {

    /* JADX INFO: renamed from: a */
    private final String f162614a;

    /* JADX INFO: renamed from: b */
    private final Map f162615b;

    /* JADX INFO: loaded from: classes6.dex */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        private final String f162616a;

        /* JADX INFO: renamed from: b */
        private final HashMap f162617b;

        private Builder(String str) {
            this.f162616a = str;
            this.f162617b = new HashMap();
        }

        /* synthetic */ Builder(String str, int i3) {
            this(str);
        }

        public PreloadInfo build() {
            return new PreloadInfo(this, 0);
        }

        public Builder setAdditionalParams(String str, String str2) {
            if (str != null && str2 != null) {
                this.f162617b.put(str, str2);
            }
            return this;
        }
    }

    private PreloadInfo(Builder builder) {
        this.f162614a = builder.f162616a;
        this.f162615b = CollectionUtils.unmodifiableMapCopy(builder.f162617b);
    }

    /* synthetic */ PreloadInfo(Builder builder, int i3) {
        this(builder);
    }

    public static Builder newBuilder(String str) {
        return new Builder(str, 0);
    }

    public Map<String, String> getAdditionalParams() {
        return this.f162615b;
    }

    public String getTrackingId() {
        return this.f162614a;
    }
}
