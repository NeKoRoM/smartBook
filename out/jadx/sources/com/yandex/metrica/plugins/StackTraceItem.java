package com.yandex.metrica.plugins;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class StackTraceItem {

    /* JADX INFO: renamed from: a */
    private final String f149470a;

    /* JADX INFO: renamed from: b */
    private final String f149471b;

    /* JADX INFO: renamed from: c */
    private final Integer f149472c;

    /* JADX INFO: renamed from: d */
    private final Integer f149473d;

    /* JADX INFO: renamed from: e */
    private final String f149474e;

    /* JADX INFO: loaded from: classes10.dex */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        private String f149475a;

        /* JADX INFO: renamed from: b */
        private String f149476b;

        /* JADX INFO: renamed from: c */
        private Integer f149477c;

        /* JADX INFO: renamed from: d */
        private Integer f149478d;

        /* JADX INFO: renamed from: e */
        private String f149479e;

        @NonNull
        public StackTraceItem build() {
            return new StackTraceItem(this.f149475a, this.f149476b, this.f149477c, this.f149478d, this.f149479e);
        }

        @NonNull
        public Builder withClassName(@Nullable String str) {
            this.f149475a = str;
            return this;
        }

        @NonNull
        public Builder withColumn(@Nullable Integer num) {
            this.f149478d = num;
            return this;
        }

        @NonNull
        public Builder withFileName(@Nullable String str) {
            this.f149476b = str;
            return this;
        }

        @NonNull
        public Builder withLine(@Nullable Integer num) {
            this.f149477c = num;
            return this;
        }

        @NonNull
        public Builder withMethodName(@Nullable String str) {
            this.f149479e = str;
            return this;
        }
    }

    private StackTraceItem(String str, String str2, Integer num, Integer num2, String str3) {
        this.f149470a = str;
        this.f149471b = str2;
        this.f149472c = num;
        this.f149473d = num2;
        this.f149474e = str3;
    }

    @Nullable
    public String getClassName() {
        return this.f149470a;
    }

    @Nullable
    public Integer getColumn() {
        return this.f149473d;
    }

    @Nullable
    public String getFileName() {
        return this.f149471b;
    }

    @Nullable
    public Integer getLine() {
        return this.f149472c;
    }

    @Nullable
    public String getMethodName() {
        return this.f149474e;
    }
}
