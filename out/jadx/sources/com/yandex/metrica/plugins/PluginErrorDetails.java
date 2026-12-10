package com.yandex.metrica.plugins;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.p356ob.C20345U2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class PluginErrorDetails {

    /* JADX INFO: renamed from: a */
    private final String f149458a;

    /* JADX INFO: renamed from: b */
    private final String f149459b;

    /* JADX INFO: renamed from: c */
    private final List f149460c;

    /* JADX INFO: renamed from: d */
    private final String f149461d;

    /* JADX INFO: renamed from: e */
    private final String f149462e;

    /* JADX INFO: renamed from: f */
    private final Map f149463f;

    /* JADX INFO: loaded from: classes13.dex */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        private String f149464a;

        /* JADX INFO: renamed from: b */
        private String f149465b;

        /* JADX INFO: renamed from: c */
        private List f149466c;

        /* JADX INFO: renamed from: d */
        private String f149467d;

        /* JADX INFO: renamed from: e */
        private String f149468e;

        /* JADX INFO: renamed from: f */
        private Map f149469f;

        @NonNull
        public PluginErrorDetails build() {
            String str = this.f149464a;
            String str2 = this.f149465b;
            List list = this.f149466c;
            List arrayList = new ArrayList();
            if (list != null) {
                arrayList = list;
            }
            String str3 = this.f149467d;
            String str4 = this.f149468e;
            Map map = this.f149469f;
            Map map2 = new HashMap();
            if (map != null) {
                map2 = map;
            }
            return new PluginErrorDetails(str, str2, arrayList, str3, str4, map2);
        }

        @NonNull
        public Builder withExceptionClass(@Nullable String str) {
            this.f149464a = str;
            return this;
        }

        @NonNull
        public Builder withMessage(@Nullable String str) {
            this.f149465b = str;
            return this;
        }

        @NonNull
        public Builder withPlatform(@Nullable String str) {
            this.f149467d = str;
            return this;
        }

        @NonNull
        public Builder withPluginEnvironment(@Nullable Map<String, String> map) {
            this.f149469f = map;
            return this;
        }

        @NonNull
        public Builder withStacktrace(@Nullable List<StackTraceItem> list) {
            this.f149466c = list;
            return this;
        }

        @NonNull
        public Builder withVirtualMachineVersion(@Nullable String str) {
            this.f149468e = str;
            return this;
        }
    }

    public static final class Platform {
        public static final String CORDOVA = "cordova";
        public static final String FLUTTER = "flutter";
        public static final String NATIVE = "native";
        public static final String REACT_NATIVE = "react_native";
        public static final String UNITY = "unity";
        public static final String XAMARIN = "xamarin";
    }

    private PluginErrorDetails(String str, String str2, List list, String str3, String str4, Map map) {
        this.f149458a = str;
        this.f149459b = str2;
        this.f149460c = new ArrayList(list);
        this.f149461d = str3;
        this.f149462e = str4;
        this.f149463f = C20345U2.m131411a(C20345U2.m131409a(map));
    }

    @Nullable
    public String getExceptionClass() {
        return this.f149458a;
    }

    @Nullable
    public String getMessage() {
        return this.f149459b;
    }

    @Nullable
    public String getPlatform() {
        return this.f149461d;
    }

    @NonNull
    public Map<String, String> getPluginEnvironment() {
        return this.f149463f;
    }

    @NonNull
    public List<StackTraceItem> getStacktrace() {
        return this.f149460c;
    }

    @Nullable
    public String getVirtualMachineVersion() {
        return this.f149462e;
    }
}
