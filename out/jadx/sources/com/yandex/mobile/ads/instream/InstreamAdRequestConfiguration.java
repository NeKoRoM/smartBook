package com.yandex.mobile.ads.instream;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0011R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R%\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, m150671d2 = {"Lcom/yandex/mobile/ads/instream/InstreamAdRequestConfiguration;", "", "", "a", "Ljava/lang/String;", "getCategoryId", "()Ljava/lang/String;", "categoryId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getPageId", "pageId", "", "c", "Ljava/util/Map;", "getParameters", "()Ljava/util/Map;", "parameters", "Builder", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
public final class InstreamAdRequestConfiguration {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String categoryId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final String pageId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private final Map<String, String> parameters;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000b\u001a\u00020\u00002\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u0010"}, m150671d2 = {"Lcom/yandex/mobile/ads/instream/InstreamAdRequestConfiguration$Builder;", "", "Lcom/yandex/mobile/ads/instream/InstreamAdRequestConfiguration;", "build", "()Lcom/yandex/mobile/ads/instream/InstreamAdRequestConfiguration;", "", "categoryId", "setCategoryId", "(Ljava/lang/String;)Lcom/yandex/mobile/ads/instream/InstreamAdRequestConfiguration$Builder;", "", "parameters", "setParameters", "(Ljava/util/Map;)Lcom/yandex/mobile/ads/instream/InstreamAdRequestConfiguration$Builder;", "pageId", "<init>", "(Ljava/lang/String;)V", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final String f162103a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private String f162104b;

        /* JADX INFO: renamed from: c */
        @Nullable
        private Map<String, String> f162105c;

        public Builder(@NotNull String pageId) {
            Intrinsics.m151744j(pageId, "pageId");
            this.f162103a = pageId;
            this.f162104b = "0";
        }

        @NotNull
        public final InstreamAdRequestConfiguration build() {
            return new InstreamAdRequestConfiguration(this.f162104b, this.f162103a, this.f162105c, null);
        }

        @NotNull
        public final Builder setCategoryId(@Nullable String categoryId) {
            if (categoryId == null) {
                categoryId = "0";
            }
            if (categoryId.length() == 0) {
                throw new IllegalArgumentException("Passed categoryId is empty");
            }
            this.f162104b = categoryId;
            return this;
        }

        @NotNull
        public final Builder setParameters(@Nullable Map<String, String> parameters) {
            if (parameters == null) {
                parameters = MapsKt.m151206k();
            }
            this.f162105c = parameters;
            return this;
        }
    }

    private InstreamAdRequestConfiguration(String str, String str2, Map<String, String> map) {
        this.categoryId = str;
        this.pageId = str2;
        this.parameters = map;
    }

    public /* synthetic */ InstreamAdRequestConfiguration(String str, String str2, Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, map);
    }

    @NotNull
    public final String getCategoryId() {
        return this.categoryId;
    }

    @NotNull
    public final String getPageId() {
        return this.pageId;
    }

    @Nullable
    public final Map<String, String> getParameters() {
        return this.parameters;
    }
}
