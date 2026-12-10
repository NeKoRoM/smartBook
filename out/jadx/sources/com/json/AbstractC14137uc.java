package com.json;

import android.app.Activity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.uc */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001:\u0003\u0003\n\u000fB\u0017\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0007R\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u0010"}, m150671d2 = {"Lcom/ironsource/uc;", "", "", "a", "Landroid/app/Activity;", "activity", "Lcom/ironsource/uc$a;", "Lcom/ironsource/uc$a;", "config", "Lcom/ironsource/b1;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/b1;", "adProperties", "<init>", "(Lcom/ironsource/uc$a;Lcom/ironsource/b1;)V", "c", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public abstract class AbstractC14137uc {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Config config;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final C13309b1 adProperties;

    /* JADX INFO: renamed from: com.ironsource.uc$a, reason: from toString */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u0013\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001J\t\u0010\u0006\u001a\u00020\u0005HÖ\u0001J\t\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0013\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0011"}, m150671d2 = {"Lcom/ironsource/uc$a;", "", "Lcom/ironsource/uc$c;", "a", "strategyType", "", "toString", "", "hashCode", "other", "", "equals", "Lcom/ironsource/uc$c;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/ironsource/uc$c;", "<init>", "(Lcom/ironsource/uc$c;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final /* data */ class Config {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        private final c strategyType;

        public Config(@NotNull c strategyType) {
            Intrinsics.m151744j(strategyType, "strategyType");
            this.strategyType = strategyType;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ Config m98509a(Config config, c cVar, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                cVar = config.strategyType;
            }
            return config.m98510a(cVar);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final Config m98510a(@NotNull c strategyType) {
            Intrinsics.m151744j(strategyType, "strategyType");
            return new Config(strategyType);
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final c getStrategyType() {
            return this.strategyType;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final c m98512b() {
            return this.strategyType;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Config) && this.strategyType == ((Config) other).strategyType;
        }

        public int hashCode() {
            return this.strategyType.hashCode();
        }

        @NotNull
        public String toString() {
            return "Config(strategyType=" + this.strategyType + ')';
        }
    }

    /* JADX INFO: renamed from: com.ironsource.uc$b */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¨\u0006\u0010"}, m150671d2 = {"Lcom/ironsource/uc$b;", "", "Lcom/ironsource/k1;", "adTools", "Lcom/ironsource/uc$a;", "config", "Lcom/ironsource/b1;", "adProperties", "Lcom/ironsource/wc;", "fullScreenStrategyListener", "Lcom/ironsource/sc;", "createFullscreenAdUnitFactory", "Lcom/ironsource/uc;", "a", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class b {

        /* JADX INFO: renamed from: com.ironsource.uc$b$a */
        /* JADX INFO: loaded from: classes5.dex */
        @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f103896a;

            static {
                int[] iArr = new int[c.values().length];
                try {
                    iArr[c.MANUAL_LOAD.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f103896a = iArr;
            }
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final AbstractC14137uc m98513a(@NotNull C13647k1 adTools, @NotNull Config config, @NotNull C13309b1 adProperties, @NotNull InterfaceC14211wc fullScreenStrategyListener, @NotNull InterfaceC14018sc createFullscreenAdUnitFactory) {
            Intrinsics.m151744j(adTools, "adTools");
            Intrinsics.m151744j(config, "config");
            Intrinsics.m151744j(adProperties, "adProperties");
            Intrinsics.m151744j(fullScreenStrategyListener, "fullScreenStrategyListener");
            Intrinsics.m151744j(createFullscreenAdUnitFactory, "createFullscreenAdUnitFactory");
            if (a.f103896a[config.m98512b().ordinal()] == 1) {
                return new C14174vc(adTools, config, adProperties, fullScreenStrategyListener, createFullscreenAdUnitFactory);
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.uc$c */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, m150671d2 = {"Lcom/ironsource/uc$c;", "", "<init>", "(Ljava/lang/String;I)V", "a", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public enum c {
        MANUAL_LOAD
    }

    public AbstractC14137uc(@NotNull Config config, @NotNull C13309b1 adProperties) {
        Intrinsics.m151744j(config, "config");
        Intrinsics.m151744j(adProperties, "adProperties");
        this.config = config;
        this.adProperties = adProperties;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo98507a();

    /* JADX INFO: renamed from: a */
    public abstract void mo98508a(@NotNull Activity activity);
}
