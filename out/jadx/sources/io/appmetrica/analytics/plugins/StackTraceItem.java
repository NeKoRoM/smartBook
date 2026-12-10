package io.appmetrica.analytics.plugins;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class StackTraceItem {

    /* JADX INFO: renamed from: a */
    private final String f166306a;

    /* JADX INFO: renamed from: b */
    private final String f166307b;

    /* JADX INFO: renamed from: c */
    private final Integer f166308c;

    /* JADX INFO: renamed from: d */
    private final Integer f166309d;

    /* JADX INFO: renamed from: e */
    private final String f166310e;

    /* JADX INFO: loaded from: classes14.dex */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        private String f166311a;

        /* JADX INFO: renamed from: b */
        private String f166312b;

        /* JADX INFO: renamed from: c */
        private Integer f166313c;

        /* JADX INFO: renamed from: d */
        private Integer f166314d;

        /* JADX INFO: renamed from: e */
        private String f166315e;

        @NonNull
        public StackTraceItem build() {
            return new StackTraceItem(this.f166311a, this.f166312b, this.f166313c, this.f166314d, this.f166315e, 0);
        }

        @NonNull
        public Builder withClassName(@Nullable String str) {
            this.f166311a = str;
            return this;
        }

        @NonNull
        public Builder withColumn(@Nullable Integer num) {
            this.f166314d = num;
            return this;
        }

        @NonNull
        public Builder withFileName(@Nullable String str) {
            this.f166312b = str;
            return this;
        }

        @NonNull
        public Builder withLine(@Nullable Integer num) {
            this.f166313c = num;
            return this;
        }

        @NonNull
        public Builder withMethodName(@Nullable String str) {
            this.f166315e = str;
            return this;
        }
    }

    private StackTraceItem(String str, String str2, Integer num, Integer num2, String str3) {
        this.f166306a = str;
        this.f166307b = str2;
        this.f166308c = num;
        this.f166309d = num2;
        this.f166310e = str3;
    }

    /* synthetic */ StackTraceItem(String str, String str2, Integer num, Integer num2, String str3, int i3) {
        this(str, str2, num, num2, str3);
    }

    @Nullable
    public String getClassName() {
        return this.f166306a;
    }

    @Nullable
    public Integer getColumn() {
        return this.f166309d;
    }

    @Nullable
    public String getFileName() {
        return this.f166307b;
    }

    @Nullable
    public Integer getLine() {
        return this.f166308c;
    }

    @Nullable
    public String getMethodName() {
        return this.f166310e;
    }
}
