package com.yandex.div.core.dagger;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.yatagan.Optional;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \t*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u0001\u000bB\u0017\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\f"}, m150671d2 = {"Lcom/yandex/div/core/dagger/ExternalOptional;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/yandex/yatagan/Optional;", "optional", "<init>", "(Lcom/yandex/yatagan/Optional;)V", "a", "Lcom/yandex/yatagan/Optional;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/yandex/yatagan/Optional;", "Companion", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class ExternalOptional<T> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Optional optional;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\"\b\b\u0001\u0010\u0004*\u00020\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\"\b\b\u0001\u0010\u0004*\u00020\u00012\u0006\u0010\b\u001a\u00028\u0001H\u0007¢\u0006\u0004\b\t\u0010\nJ)\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\"\b\b\u0001\u0010\u0004*\u00020\u00012\b\u0010\b\u001a\u0004\u0018\u00018\u0001H\u0007¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, m150671d2 = {"Lcom/yandex/div/core/dagger/ExternalOptional$Companion;", "", "<init>", "()V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/yandex/div/core/dagger/ExternalOptional;", "a", "()Lcom/yandex/div/core/dagger/ExternalOptional;", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;)Lcom/yandex/div/core/dagger/ExternalOptional;", "c", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final ExternalOptional m120245a() {
            return new ExternalOptional(Optional.INSTANCE.m143680a());
        }

        /* JADX INFO: renamed from: b */
        public final ExternalOptional m120246b(Object value) {
            Intrinsics.m151744j(value, "value");
            return new ExternalOptional(Optional.INSTANCE.m143681b(value));
        }

        /* JADX INFO: renamed from: c */
        public final ExternalOptional m120247c(Object value) {
            return value != null ? m120246b(value) : m120245a();
        }
    }

    public ExternalOptional(Optional optional) {
        Intrinsics.m151744j(optional, "optional");
        this.optional = optional;
    }

    /* JADX INFO: renamed from: a */
    public static final ExternalOptional m120242a() {
        return INSTANCE.m120245a();
    }

    /* JADX INFO: renamed from: c */
    public static final ExternalOptional m120243c(Object obj) {
        return INSTANCE.m120246b(obj);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Optional getOptional() {
        return this.optional;
    }
}
