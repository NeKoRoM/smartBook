package com.json;

import android.text.TextUtils;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.environment.ContextProvider;
import com.json.mediationsdk.AdapterUtils;
import com.json.mediationsdk.C13775l;
import com.json.mediationsdk.ISBannerSize;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.model.Placement;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.e6 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0005B\u001f\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001c\u001a\u00020\u0016\u0012\u0006\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u001d\u0010\u001eJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002J\u0010\u0010\u0005\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\b\u0010\u0005\u001a\u00020\tH\u0014J\b\u0010\u000b\u001a\u00020\nH\u0016R\"\u0010\u0011\u001a\u0010\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\r0\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0015\u001a\u00060\u0012R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001f"}, m150671d2 = {"Lcom/ironsource/e6;", "Lcom/ironsource/l1;", "Lcom/ironsource/mediationsdk/ISBannerSize;", CampaignEx.JSON_KEY_AD_K, C13387d6.f99839u, "a", "Lcom/ironsource/du;", "viewBinder", "", "Lcom/ironsource/a0;", "Lcom/ironsource/n1;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/ref/WeakReference;", "Lcom/ironsource/h6;", "kotlin.jvm.PlatformType", "h", "Ljava/lang/ref/WeakReference;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/ironsource/e6$a;", "i", "Lcom/ironsource/e6$a;", "adInstanceListener", "Lcom/ironsource/f6;", "j", "Lcom/ironsource/f6;", "bannerAdUnitData", "Lcom/ironsource/k1;", "tools", "adUnitData", "<init>", "(Lcom/ironsource/k1;Lcom/ironsource/f6;Lcom/ironsource/h6;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C13424e6 extends AbstractC13684l1 {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final WeakReference<InterfaceC13542h6> listener;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final a adInstanceListener;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private final BannerAdUnitData bannerAdUnitData;

    /* JADX INFO: renamed from: com.ironsource.e6$a */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\f"}, m150671d2 = {"Lcom/ironsource/e6$a;", "Lcom/ironsource/l1$a;", "Lcom/ironsource/l1;", "Lcom/ironsource/s5;", "Lcom/ironsource/q5;", C13467f5.f100128o, "", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "a", "<init>", "(Lcom/ironsource/e6;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    private final class a extends AbstractC13684l1.a implements InterfaceC14011s5 {
        public a() {
            super();
        }

        @Override // com.json.InterfaceC14011s5
        /* JADX INFO: renamed from: a */
        public void mo94376a(@NotNull C13937q5 instance) {
            Intrinsics.m151744j(instance, "instance");
            IronLog.INTERNAL.verbose(C13424e6.this.m95794a(instance.getInstanceSignature()));
            InterfaceC13542h6 interfaceC13542h6 = (InterfaceC13542h6) C13424e6.this.listener.get();
            if (interfaceC13542h6 != null) {
                interfaceC13542h6.mo94998h(new AdUnitCallback(C13424e6.this, instance.mo97586d()));
            }
        }

        @Override // com.json.InterfaceC14011s5
        /* JADX INFO: renamed from: b */
        public void mo94377b(@NotNull C13937q5 instance) {
            Intrinsics.m151744j(instance, "instance");
            IronLog.INTERNAL.verbose(C13424e6.this.m95794a(instance.getInstanceSignature()));
            InterfaceC13542h6 interfaceC13542h6 = (InterfaceC13542h6) C13424e6.this.listener.get();
            if (interfaceC13542h6 != null) {
                interfaceC13542h6.mo94996c(new AdUnitCallback(C13424e6.this, instance.mo97586d()));
            }
        }

        @Override // com.json.InterfaceC14011s5
        /* JADX INFO: renamed from: c */
        public void mo94378c(@NotNull C13937q5 instance) {
            Intrinsics.m151744j(instance, "instance");
            IronLog.INTERNAL.verbose(C13424e6.this.m95794a(instance.getInstanceSignature()));
            InterfaceC13542h6 interfaceC13542h6 = (InterfaceC13542h6) C13424e6.this.listener.get();
            if (interfaceC13542h6 != null) {
                interfaceC13542h6.mo94997f(new AdUnitCallback(C13424e6.this, instance.mo97586d()));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13424e6(@NotNull C13647k1 tools, @NotNull BannerAdUnitData adUnitData, @NotNull InterfaceC13542h6 listener) {
        String str;
        int iM98316b;
        super(tools, adUnitData, listener);
        Intrinsics.m151744j(tools, "tools");
        Intrinsics.m151744j(adUnitData, "adUnitData");
        Intrinsics.m151744j(listener, "listener");
        this.listener = new WeakReference<>(listener);
        this.adInstanceListener = new a();
        this.bannerAdUnitData = adUnitData;
        Placement placementM95802h = m95802h();
        IronLog.INTERNAL.verbose("placement = " + placementM95802h);
        if (placementM95802h == null || TextUtils.isEmpty(placementM95802h.getPlacementName())) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
            str = String.format("can't load banner - %s", Arrays.copyOf(new Object[]{placementM95802h == null ? "placement is null" : "placement name is empty"}, 1));
            Intrinsics.m151743i(str, "format(format, *args)");
            iM98316b = C14089t1.m98316b(adUnitData.mo94277b().getCom.ironsource.mediationsdk.impressionData.ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT java.lang.String());
        } else {
            str = null;
            iM98316b = 510;
        }
        if (str != null) {
            IronLog.API.error(m95794a(str));
            m95795a(iM98316b, str);
        }
    }

    /* JADX INFO: renamed from: a */
    private final ISBannerSize m94368a(ISBannerSize bannerSize) {
        if (bannerSize.isSmart()) {
            return AdapterUtils.isLargeScreen(ContextProvider.getInstance().getApplicationContext()) ? C13775l.m96464a() : ISBannerSize.BANNER;
        }
        return bannerSize;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final AbstractC14235x m94369a(C13424e6 this$0, AdInstanceData instanceData) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(instanceData, "instanceData");
        return new C13937q5(new C13897p2(this$0.getAdUnitTools(), C14237x1.b.PROVIDER), instanceData, this$0.adInstanceListener);
    }

    /* JADX INFO: renamed from: k */
    private final ISBannerSize m94371k() {
        return getAdUnitTools().m95594a(this.bannerAdUnitData.mo94277b().getAdSize());
    }

    @Override // com.json.AbstractC13684l1
    @NotNull
    /* JADX INFO: renamed from: a */
    protected InterfaceC12905a0 mo94373a() {
        return new InterfaceC12905a0() { // from class: com.ironsource.cw
            @Override // com.json.InterfaceC12905a0
            /* JADX INFO: renamed from: a */
            public final AbstractC14235x mo90654a(AdInstanceData adInstanceData) {
                return C13424e6.m94369a(this.f99795a, adInstanceData);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public final void m94374a(@Nullable InterfaceC13411du viewBinder) {
        if (viewBinder != null) {
            m95796a(new C14130u5(viewBinder));
        }
    }

    @Override // com.json.AbstractC13684l1
    @NotNull
    /* JADX INFO: renamed from: b */
    public C13822n1 mo94375b() {
        return new C13689l6(this.bannerAdUnitData.mo94277b(), m94368a(m94371k()));
    }
}
