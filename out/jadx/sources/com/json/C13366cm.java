package com.json;

import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.impressionData.ImpressionData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.cm */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u00072\u00020\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0006\u0010\u0003\u001a\u00020\u0002R$\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\u0005\u0010\tR\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\"\u0010\u0016\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0005\u0010\u0015R$\u0010\u001c\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\f\u0010\u001a\"\u0004\b\u0005\u0010\u001b¨\u0006\u001f"}, m150671d2 = {"Lcom/ironsource/cm;", "", "", "g", "Lcom/ironsource/so;", "a", "Lcom/ironsource/so;", "e", "()Lcom/ironsource/so;", "(Lcom/ironsource/so;)V", "providersSettingsHolder", "Ljava/util/concurrent/atomic/AtomicBoolean;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/concurrent/atomic/AtomicBoolean;", "c", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "initialized", "", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "(Ljava/lang/String;)V", JsonStorageKeyNames.SESSION_ID_KEY, "Lcom/ironsource/m8;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/ironsource/m8;", "()Lcom/ironsource/m8;", "(Lcom/ironsource/m8;)V", "adFormatConfiguration", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13366cm {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f */
    @Nullable
    private static volatile C13366cm f99587f;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private C14075so providersSettingsHolder;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final AtomicBoolean initialized;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private String sessionId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private C13735m8 adFormatConfiguration;

    /* JADX INFO: renamed from: com.ironsource.cm$a, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u0012\u0010\u0003\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\f"}, m150671d2 = {"Lcom/ironsource/cm$a;", "", "Lcom/ironsource/cm;", "a", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "Lcom/unity3d/ironsourceads/internal/AdFormat;", ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT, "Lcom/ironsource/x2;", C13467f5.f100128o, "Lcom/ironsource/cm;", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public final C13366cm m94054a() {
            C13366cm c13366cm = C13366cm.f99587f;
            if (c13366cm == null) {
                synchronized (this) {
                    c13366cm = C13366cm.f99587f;
                    if (c13366cm == null) {
                        c13366cm = new C13366cm(null);
                        C13366cm.f99587f = c13366cm;
                    }
                }
            }
            return c13366cm;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final InterfaceC14238x2 m94055a(@NotNull IronSource.AD_UNIT adFormat) {
            Intrinsics.m151744j(adFormat, "adFormat");
            C13366cm c13366cm = C13366cm.f99587f;
            C13735m8 adFormatConfiguration = c13366cm != null ? c13366cm.getAdFormatConfiguration() : null;
            C13366cm c13366cm2 = C13366cm.f99587f;
            C14075so providersSettingsHolder = c13366cm2 != null ? c13366cm2.getProvidersSettingsHolder() : null;
            return (adFormatConfiguration == null || providersSettingsHolder == null) ? new C14172va() : new C13690l7(adFormatConfiguration, providersSettingsHolder, adFormat);
        }
    }

    private C13366cm() {
        this.initialized = new AtomicBoolean(false);
        this.sessionId = "";
    }

    public /* synthetic */ C13366cm(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @JvmStatic
    @NotNull
    /* JADX INFO: renamed from: d */
    public static final C13366cm m94045d() {
        return INSTANCE.m94054a();
    }

    /* JADX INFO: renamed from: a */
    public final void m94046a(@Nullable C13735m8 c13735m8) {
        this.adFormatConfiguration = c13735m8;
    }

    /* JADX INFO: renamed from: a */
    public final void m94047a(@Nullable C14075so c14075so) {
        this.providersSettingsHolder = c14075so;
    }

    /* JADX INFO: renamed from: a */
    public final void m94048a(@NotNull String str) {
        Intrinsics.m151744j(str, "<set-?>");
        this.sessionId = str;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final C13735m8 getAdFormatConfiguration() {
        return this.adFormatConfiguration;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final AtomicBoolean getInitialized() {
        return this.initialized;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final C14075so getProvidersSettingsHolder() {
        return this.providersSettingsHolder;
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: g */
    public final void m94053g() {
        this.initialized.set(true);
    }
}
