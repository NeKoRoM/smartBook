package io.appmetrica.analytics.plugins;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class PluginErrorDetails {

    /* JADX INFO: renamed from: a */
    private final String f166294a;

    /* JADX INFO: renamed from: b */
    private final String f166295b;

    /* JADX INFO: renamed from: c */
    private final ArrayList f166296c;

    /* JADX INFO: renamed from: d */
    private final String f166297d;

    /* JADX INFO: renamed from: e */
    private final String f166298e;

    /* JADX INFO: renamed from: f */
    private final Map f166299f;

    /* JADX INFO: loaded from: classes11.dex */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        private String f166300a;

        /* JADX INFO: renamed from: b */
        private String f166301b;

        /* JADX INFO: renamed from: c */
        private List f166302c;

        /* JADX INFO: renamed from: d */
        private String f166303d;

        /* JADX INFO: renamed from: e */
        private String f166304e;

        /* JADX INFO: renamed from: f */
        private Map f166305f;

        @NonNull
        public PluginErrorDetails build() {
            return new PluginErrorDetails(this.f166300a, this.f166301b, (List) WrapUtils.getOrDefault(this.f166302c, new ArrayList()), this.f166303d, this.f166304e, (Map) WrapUtils.getOrDefault(this.f166305f, new HashMap()), 0);
        }

        @NonNull
        public Builder withExceptionClass(@Nullable String str) {
            this.f166300a = str;
            return this;
        }

        @NonNull
        public Builder withMessage(@Nullable String str) {
            this.f166301b = str;
            return this;
        }

        @NonNull
        public Builder withPlatform(@Nullable String str) {
            this.f166303d = str;
            return this;
        }

        @NonNull
        public Builder withPluginEnvironment(@Nullable Map<String, String> map) {
            this.f166305f = map;
            return this;
        }

        @NonNull
        public Builder withStacktrace(@Nullable List<StackTraceItem> list) {
            this.f166302c = list;
            return this;
        }

        @NonNull
        public Builder withVirtualMachineVersion(@Nullable String str) {
            this.f166304e = str;
            return this;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class Platform {
        public static final String CORDOVA = "cordova";
        public static final String FLUTTER = "flutter";
        public static final String NATIVE = "native";
        public static final String REACT_NATIVE = "react_native";
        public static final String UNITY = "unity";
        public static final String XAMARIN = "xamarin";
    }

    private PluginErrorDetails(String str, String str2, List list, String str3, String str4, Map map) {
        this.f166294a = str;
        this.f166295b = str2;
        this.f166296c = new ArrayList(list);
        this.f166297d = str3;
        this.f166298e = str4;
        this.f166299f = CollectionUtils.getMapFromList(CollectionUtils.getListFromMap(map));
    }

    /* synthetic */ PluginErrorDetails(String str, String str2, List list, String str3, String str4, Map map, int i3) {
        this(str, str2, list, str3, str4, map);
    }

    @Nullable
    public String getExceptionClass() {
        return this.f166294a;
    }

    @Nullable
    public String getMessage() {
        return this.f166295b;
    }

    @Nullable
    public String getPlatform() {
        return this.f166297d;
    }

    @NonNull
    public Map<String, String> getPluginEnvironment() {
        return this.f166299f;
    }

    @NonNull
    public List<StackTraceItem> getStacktrace() {
        return this.f166296c;
    }

    @Nullable
    public String getVirtualMachineVersion() {
        return this.f166298e;
    }
}
