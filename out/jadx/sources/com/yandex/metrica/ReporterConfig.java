package com.yandex.metrica;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.p356ob.C20345U2;
import com.yandex.metrica.impl.p356ob.C20979ro;
import com.yandex.metrica.impl.p356ob.C21087vo;
import com.yandex.metrica.impl.p356ob.InterfaceC21060uo;

/* JADX INFO: loaded from: classes11.dex */
public class ReporterConfig {

    @NonNull
    public final String apiKey;

    @Nullable
    public final Boolean logs;

    @Nullable
    public final Integer maxReportsInDatabaseCount;

    @Nullable
    public final Integer sessionTimeout;

    @Nullable
    public final Boolean statisticsSending;

    @Nullable
    public final String userProfileID;

    /* JADX INFO: loaded from: classes8.dex */
    public static class Builder {

        /* JADX INFO: renamed from: g */
        private static final InterfaceC21060uo f144492g = new C20979ro(new C21087vo());

        /* JADX INFO: renamed from: a */
        private final String f144493a;

        /* JADX INFO: renamed from: b */
        private Integer f144494b;

        /* JADX INFO: renamed from: c */
        private Boolean f144495c;

        /* JADX INFO: renamed from: d */
        private Boolean f144496d;

        /* JADX INFO: renamed from: e */
        private Integer f144497e;

        /* JADX INFO: renamed from: f */
        private String f144498f;

        Builder(String str) {
            ((C20979ro) f144492g).mo130566a(str);
            this.f144493a = str;
        }

        @NonNull
        public ReporterConfig build() {
            return new ReporterConfig(this);
        }

        @NonNull
        public Builder withLogs() {
            this.f144495c = Boolean.TRUE;
            return this;
        }

        @NonNull
        public Builder withMaxReportsInDatabaseCount(int i3) {
            this.f144497e = Integer.valueOf(i3);
            return this;
        }

        @NonNull
        public Builder withSessionTimeout(int i3) {
            this.f144494b = Integer.valueOf(i3);
            return this;
        }

        @NonNull
        public Builder withStatisticsSending(boolean z2) {
            this.f144496d = Boolean.valueOf(z2);
            return this;
        }

        @NonNull
        public Builder withUserProfileID(@Nullable String str) {
            this.f144498f = str;
            return this;
        }
    }

    ReporterConfig(Builder builder) {
        this.apiKey = builder.f144493a;
        this.sessionTimeout = builder.f144494b;
        this.logs = builder.f144495c;
        this.statisticsSending = builder.f144496d;
        this.maxReportsInDatabaseCount = builder.f144497e;
        this.userProfileID = builder.f144498f;
    }

    ReporterConfig(ReporterConfig reporterConfig) {
        this.apiKey = reporterConfig.apiKey;
        this.sessionTimeout = reporterConfig.sessionTimeout;
        this.logs = reporterConfig.logs;
        this.statisticsSending = reporterConfig.statisticsSending;
        this.maxReportsInDatabaseCount = reporterConfig.maxReportsInDatabaseCount;
        this.userProfileID = reporterConfig.userProfileID;
    }

    public static Builder createBuilderFromConfig(@NonNull ReporterConfig reporterConfig) {
        Builder builderNewConfigBuilder = newConfigBuilder(reporterConfig.apiKey);
        if (C20345U2.m131418a(reporterConfig.sessionTimeout)) {
            builderNewConfigBuilder.withSessionTimeout(reporterConfig.sessionTimeout.intValue());
        }
        if (C20345U2.m131418a(reporterConfig.logs) && reporterConfig.logs.booleanValue()) {
            builderNewConfigBuilder.withLogs();
        }
        if (C20345U2.m131418a(reporterConfig.statisticsSending)) {
            builderNewConfigBuilder.withStatisticsSending(reporterConfig.statisticsSending.booleanValue());
        }
        if (C20345U2.m131418a(reporterConfig.maxReportsInDatabaseCount)) {
            builderNewConfigBuilder.withMaxReportsInDatabaseCount(reporterConfig.maxReportsInDatabaseCount.intValue());
        }
        if (C20345U2.m131418a((Object) reporterConfig.userProfileID)) {
            builderNewConfigBuilder.withUserProfileID(reporterConfig.userProfileID);
        }
        return builderNewConfigBuilder;
    }

    @NonNull
    public static Builder newConfigBuilder(@NonNull String str) {
        return new Builder(str);
    }
}
