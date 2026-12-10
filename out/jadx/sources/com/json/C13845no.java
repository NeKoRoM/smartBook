package com.json;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.json.environment.ContextProvider;
import com.json.mediationsdk.C13747c;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.json.mediationsdk.adunit.adapter.utility.AdData;
import com.json.mediationsdk.impressionData.ImpressionData;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.model.NetworkSettings;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.mediation.LevelPlay;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.no */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0012\u001a\u00020\u0010\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0010\u001b\u001a\u00020\u0018¢\u0006\u0004\b\u001f\u0010 J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u001a\u0010\t\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\u0010\u0010\t\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0006\u0010\t\u001a\u00020\bR\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006!"}, m150671d2 = {"Lcom/ironsource/no;", "", "Lcom/ironsource/mediationsdk/model/NetworkSettings;", C13672kq.f100972b, "Lcom/ironsource/mediationsdk/adunit/adapter/internal/AdapterBaseInterface;", "networkAdapter", "Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdData;", "adData", "", "a", "", PglCryptUtils.KEY_MESSAGE, "", "Lcom/unity3d/mediation/LevelPlay$AdFormat;", ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT, "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "Lcom/ironsource/p2;", "Lcom/ironsource/p2;", "adUnitTools", "", "Lcom/ironsource/rm;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "providers", "Lcom/ironsource/s1;", "c", "Lcom/ironsource/s1;", "adUnitData", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "legacyAdUnit", "<init>", "(Lcom/ironsource/p2;Lcom/unity3d/mediation/LevelPlay$AdFormat;Ljava/util/List;Lcom/ironsource/s1;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13845no {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C13897p2 adUnitTools;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final List<C13991rm> providers;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final AbstractC14007s1 adUnitData;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final IronSource.AD_UNIT legacyAdUnit;

    /* JADX INFO: renamed from: com.ironsource.no$a */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f102340a;

        static {
            int[] iArr = new int[LevelPlay.AdFormat.values().length];
            try {
                iArr[LevelPlay.AdFormat.REWARDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LevelPlay.AdFormat.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LevelPlay.AdFormat.BANNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LevelPlay.AdFormat.NATIVE_AD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f102340a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.ironsource.no$b */
    @Metadata(m150670d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\u0006"}, m150671d2 = {"com/ironsource/no$b", "Lcom/ironsource/yp;", "", "a", "", "t", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class b extends AbstractRunnableC14298yp {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ NetworkSettings f102342b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ AdapterBaseInterface f102343c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ AdData f102344d;

        b(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface, AdData adData) {
            this.f102342b = networkSettings;
            this.f102343c = adapterBaseInterface;
            this.f102344d = adData;
        }

        @Override // com.json.AbstractRunnableC14298yp
        /* JADX INFO: renamed from: a */
        public void mo93692a() {
            C13845no c13845no = C13845no.this;
            NetworkSettings networkSettings = this.f102342b;
            AdapterBaseInterface networkAdapter = this.f102343c;
            Intrinsics.m151743i(networkAdapter, "networkAdapter");
            c13845no.m97147a(networkSettings, networkAdapter, this.f102344d);
        }

        @Override // com.json.AbstractRunnableC14298yp
        /* JADX INFO: renamed from: a */
        public void mo97152a(@NotNull Throwable t2) {
            Intrinsics.m151744j(t2, "t");
            C13845no.this.adUnitTools.getEventSender().getTroubleshoot().m98579f("initProvider - exception while calling networkAdapter.init with " + this.f102342b.getProviderName() + " - " + t2);
        }
    }

    public C13845no(@NotNull C13897p2 adUnitTools, @NotNull LevelPlay.AdFormat adFormat, @NotNull List<C13991rm> providers, @NotNull AbstractC14007s1 adUnitData) {
        Intrinsics.m151744j(adUnitTools, "adUnitTools");
        Intrinsics.m151744j(adFormat, "adFormat");
        Intrinsics.m151744j(providers, "providers");
        Intrinsics.m151744j(adUnitData, "adUnitData");
        this.adUnitTools = adUnitTools;
        this.providers = providers;
        this.adUnitData = adUnitData;
        this.legacyAdUnit = m97145a(adFormat);
    }

    /* JADX INFO: renamed from: a */
    private final IronSource.AD_UNIT m97145a(LevelPlay.AdFormat adFormat) {
        int i3 = a.f102340a[adFormat.ordinal()];
        if (i3 == 1) {
            return IronSource.AD_UNIT.REWARDED_VIDEO;
        }
        if (i3 == 2) {
            return IronSource.AD_UNIT.INTERSTITIAL;
        }
        if (i3 == 3) {
            return IronSource.AD_UNIT.BANNER;
        }
        if (i3 == 4) {
            return IronSource.AD_UNIT.NATIVE_AD;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m97147a(NetworkSettings providerSettings, AdapterBaseInterface networkAdapter, AdData adData) {
        m97149a("Start initializing provider %s on thread %s", providerSettings);
        networkAdapter.init(adData, ContextProvider.getInstance().getApplicationContext(), null);
        m97149a("Done initializing provider %s on thread %s", providerSettings);
    }

    /* JADX INFO: renamed from: a */
    private final void m97149a(String message, NetworkSettings providerSettings) {
        IronLog ironLog = IronLog.INTERNAL;
        C13897p2 c13897p2 = this.adUnitTools;
        StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
        String str = String.format(message, Arrays.copyOf(new Object[]{providerSettings.getProviderInstanceName(), Thread.currentThread().getName()}, 2));
        Intrinsics.m151743i(str, "format(format, *args)");
        ironLog.verbose(C13647k1.m95593a(c13897p2, str, (String) null, 2, (Object) null));
    }

    /* JADX INFO: renamed from: a */
    private final boolean m97150a(NetworkSettings providerSettings, AdapterBaseInterface networkAdapter) {
        if (networkAdapter == null) {
            return false;
        }
        C13897p2 c13897p2 = this.adUnitTools;
        IronSource.AD_UNIT ad_unit = this.legacyAdUnit;
        String providerInstanceName = providerSettings.getProviderInstanceName();
        Intrinsics.m151743i(providerInstanceName, "providerSettings.providerInstanceName");
        if (c13897p2.m97283a(networkAdapter, ad_unit, providerInstanceName)) {
            return false;
        }
        return providerSettings.shouldEarlyInit() || providerSettings.isIronSource() || providerSettings.isBidder(this.legacyAdUnit);
    }

    /* JADX INFO: renamed from: a */
    public final void m97151a() {
        IronLog.INTERNAL.verbose(C13647k1.m95593a(this.adUnitTools, (String) null, (String) null, 3, (Object) null));
        UUID uuidRandomUUID = UUID.randomUUID();
        Iterator<C13991rm> it = this.providers.iterator();
        while (it.hasNext()) {
            NetworkSettings networkSettingsM97764f = it.next().m97764f();
            AdapterBaseInterface adapterBaseInterfaceM96238b = C13747c.m96225b().m96238b(networkSettingsM97764f, this.legacyAdUnit, uuidRandomUUID);
            if (m97150a(networkSettingsM97764f, adapterBaseInterfaceM96238b)) {
                C13718ls.m95969a(C13718ls.f101153a, new b(networkSettingsM97764f, adapterBaseInterfaceM96238b, this.adUnitData.mo94621a(networkSettingsM97764f)), 0L, 2, null);
            }
        }
    }
}
