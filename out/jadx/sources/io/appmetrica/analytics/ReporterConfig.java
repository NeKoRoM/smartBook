package io.appmetrica.analytics;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.impl.C23352Am;
import io.appmetrica.analytics.impl.C23932Z;
import io.appmetrica.analytics.impl.C24464t5;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class ReporterConfig {

    @NonNull
    public final Map<String, Object> additionalConfig;

    @NonNull
    public final String apiKey;
    public final Map<String, String> appEnvironment;

    @Nullable
    public final Boolean dataSendingEnabled;

    @Nullable
    public final Integer dispatchPeriodSeconds;

    @Nullable
    public final Boolean logs;

    @Nullable
    public final Integer maxReportsCount;

    @Nullable
    public final Integer maxReportsInDatabaseCount;

    @Nullable
    public final Integer sessionTimeout;

    @Nullable
    public final String userProfileID;

    /* JADX INFO: loaded from: classes8.dex */
    public static class Builder {

        /* JADX INFO: renamed from: l */
        private static final C23352Am f162618l = new C23352Am(new C23932Z());

        /* JADX INFO: renamed from: a */
        private final C24464t5 f162619a;

        /* JADX INFO: renamed from: b */
        private final String f162620b;

        /* JADX INFO: renamed from: c */
        private Integer f162621c;

        /* JADX INFO: renamed from: d */
        private Boolean f162622d;

        /* JADX INFO: renamed from: e */
        private Boolean f162623e;

        /* JADX INFO: renamed from: f */
        private Integer f162624f;

        /* JADX INFO: renamed from: g */
        private String f162625g;

        /* JADX INFO: renamed from: h */
        private Integer f162626h;

        /* JADX INFO: renamed from: i */
        private Integer f162627i;

        /* JADX INFO: renamed from: j */
        private final HashMap f162628j;

        /* JADX INFO: renamed from: k */
        private final HashMap f162629k;

        private Builder(String str) {
            this.f162628j = new HashMap();
            this.f162629k = new HashMap();
            f162618l.mo143960a(str);
            this.f162619a = new C24464t5(str);
            this.f162620b = str;
        }

        /* synthetic */ Builder(String str, int i3) {
            this(str);
        }

        @NonNull
        public ReporterConfig build() {
            return new ReporterConfig(this, 0);
        }

        @NonNull
        public Builder withAdditionalConfig(@NonNull String str, @Nullable Object obj) {
            this.f162629k.put(str, obj);
            return this;
        }

        @NonNull
        public Builder withAppEnvironmentValue(String str, String str2) {
            this.f162628j.put(str, str2);
            return this;
        }

        @NonNull
        public Builder withDataSendingEnabled(boolean z2) {
            this.f162623e = Boolean.valueOf(z2);
            return this;
        }

        @NonNull
        public Builder withDispatchPeriodSeconds(int i3) {
            this.f162626h = Integer.valueOf(i3);
            return this;
        }

        @NonNull
        public Builder withLogs() {
            this.f162622d = Boolean.TRUE;
            return this;
        }

        @NonNull
        public Builder withMaxReportsCount(int i3) {
            this.f162627i = Integer.valueOf(i3);
            return this;
        }

        @NonNull
        public Builder withMaxReportsInDatabaseCount(int i3) {
            this.f162624f = Integer.valueOf(this.f162619a.m145829a(i3));
            return this;
        }

        @NonNull
        public Builder withSessionTimeout(int i3) {
            this.f162621c = Integer.valueOf(i3);
            return this;
        }

        @NonNull
        public Builder withUserProfileID(@Nullable String str) {
            this.f162625g = str;
            return this;
        }
    }

    private ReporterConfig(Builder builder) {
        this.apiKey = builder.f162620b;
        this.sessionTimeout = builder.f162621c;
        this.logs = builder.f162622d;
        this.dataSendingEnabled = builder.f162623e;
        this.maxReportsInDatabaseCount = builder.f162624f;
        this.userProfileID = builder.f162625g;
        this.dispatchPeriodSeconds = builder.f162626h;
        this.maxReportsCount = builder.f162627i;
        this.appEnvironment = CollectionUtils.unmodifiableSameOrderMapCopy(builder.f162628j);
        this.additionalConfig = CollectionUtils.unmodifiableSameOrderMapCopy(builder.f162629k);
    }

    /* synthetic */ ReporterConfig(Builder builder, int i3) {
        this(builder);
    }

    @NonNull
    public static Builder newConfigBuilder(@NonNull String str) {
        return new Builder(str, 0);
    }
}
