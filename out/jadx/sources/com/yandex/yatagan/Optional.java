package com.yandex.yatagan;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.BuildConfig;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 \u0006*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\u00020\u0001:\u0003\u0012\u0013\u0014B\u0013\b\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\b\u0010\u0007R\"\u0010\u0003\u001a\u0004\u0018\u00018\u00008\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\t\u0010\n\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\u0011\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0015"}, m150671d2 = {"Lcom/yandex/yatagan/Optional;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "value", "<init>", "(Ljava/lang/Object;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "a", "Ljava/lang/Object;", "getValue", "getValue$annotations", "()V", "", "c", "()Z", "isPresent", "Companion", "Consumer", "Function", BuildConfig.SDK_BUILD_FLAVOR}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class Optional<T> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final Optional f162264c = new Optional(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Object value;

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006\"\b\b\u0001\u0010\u0004*\u00020\u00012\u0006\u0010\u0005\u001a\u00028\u0001H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006\"\b\b\u0001\u0010\u0004*\u00020\u0001H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Lcom/yandex/yatagan/Optional$Companion;", "", "<init>", "()V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "value", "Lcom/yandex/yatagan/Optional;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;)Lcom/yandex/yatagan/Optional;", "a", "()Lcom/yandex/yatagan/Optional;", BuildConfig.SDK_BUILD_FLAVOR}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Optional m143680a() {
            return Optional.f162264c;
        }

        /* JADX INFO: renamed from: b */
        public final Optional m143681b(Object value) {
            Intrinsics.m151744j(value, "value");
            return new Optional(value, null);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\bæ\u0080\u0001\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00002\u00020\u0002ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0003À\u0006\u0001"}, m150671d2 = {"Lcom/yandex/yatagan/Optional$Consumer;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", BuildConfig.SDK_BUILD_FLAVOR}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public interface Consumer<T> {
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\bæ\u0080\u0001\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u0000*\u0006\b\u0002\u0010\u0002 \u00012\u00020\u0003ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, m150671d2 = {"Lcom/yandex/yatagan/Optional$Function;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "", BuildConfig.SDK_BUILD_FLAVOR}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public interface Function<T, R> {
    }

    private Optional(Object obj) {
        this.value = obj;
    }

    public /* synthetic */ Optional(Object obj, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj);
    }

    /* JADX INFO: renamed from: b */
    public final Object m143677b() {
        Object obj = this.value;
        if (obj != null) {
            return obj;
        }
        throw new NoSuchElementException("No value present");
    }

    /* JADX INFO: renamed from: c */
    public final boolean m143678c() {
        return this.value != null;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Object getValue() {
        return this.value;
    }
}
