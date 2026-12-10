package androidx.privacysandbox.ads.adservices.adselection;

import android.adservices.common.AdSelectionSignals;
import android.adservices.common.AdTechIdentifier;
import android.annotation.SuppressLint;
import android.net.Uri;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresExtension;
import androidx.annotation.RequiresPermission;
import androidx.core.os.OutcomeReceiverKt;
import androidx.privacysandbox.ads.adservices.adid.ExecutorC3173e;
import com.json.C13371cr;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b&\u0018\u0000 \n2\u00020\u0001:\u0002\f\rJ\u001b\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H§@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, m150671d2 = {"Landroidx/privacysandbox/ads/adservices/adselection/AdSelectionManager;", "", "Landroidx/privacysandbox/ads/adservices/adselection/AdSelectionConfig;", "adSelectionConfig", "Landroidx/privacysandbox/ads/adservices/adselection/AdSelectionOutcome;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/privacysandbox/ads/adservices/adselection/AdSelectionConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/privacysandbox/ads/adservices/adselection/ReportImpressionRequest;", "reportImpressionRequest", "", "a", "(Landroidx/privacysandbox/ads/adservices/adselection/ReportImpressionRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Api33Ext4Impl", "Companion", "ads-adservices_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public abstract class AdSelectionManager {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0083@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J1\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00162\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000b0\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\b\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010!\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u0007H\u0097@ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J\u001b\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\u001dH\u0097@ø\u0001\u0000¢\u0006\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010(\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006*"}, m150671d2 = {"Landroidx/privacysandbox/ads/adservices/adselection/AdSelectionManager$Api33Ext4Impl;", "Landroidx/privacysandbox/ads/adservices/adselection/AdSelectionManager;", "Landroid/adservices/adselection/AdSelectionConfig;", "adSelectionConfig", "Landroid/adservices/adselection/AdSelectionOutcome;", CampaignEx.JSON_KEY_AD_K, "(Landroid/adservices/adselection/AdSelectionConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/privacysandbox/ads/adservices/adselection/AdSelectionConfig;", "request", "e", "(Landroidx/privacysandbox/ads/adservices/adselection/AdSelectionConfig;)Landroid/adservices/adselection/AdSelectionConfig;", "Landroidx/privacysandbox/ads/adservices/common/AdSelectionSignals;", "Landroid/adservices/common/AdSelectionSignals;", "f", "(Landroidx/privacysandbox/ads/adservices/common/AdSelectionSignals;)Landroid/adservices/common/AdSelectionSignals;", "", "Landroidx/privacysandbox/ads/adservices/common/AdTechIdentifier;", "buyers", "", "Landroid/adservices/common/AdTechIdentifier;", "g", "(Ljava/util/List;)Ljava/util/List;", "", "h", "(Ljava/util/Map;)Ljava/util/Map;", C13371cr.f99728n, "Landroidx/privacysandbox/ads/adservices/adselection/AdSelectionOutcome;", "j", "(Landroid/adservices/adselection/AdSelectionOutcome;)Landroidx/privacysandbox/ads/adservices/adselection/AdSelectionOutcome;", "Landroidx/privacysandbox/ads/adservices/adselection/ReportImpressionRequest;", "Landroid/adservices/adselection/ReportImpressionRequest;", "i", "(Landroidx/privacysandbox/ads/adservices/adselection/ReportImpressionRequest;)Landroid/adservices/adselection/ReportImpressionRequest;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/privacysandbox/ads/adservices/adselection/AdSelectionConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reportImpressionRequest", "", "a", "(Landroidx/privacysandbox/ads/adservices/adselection/ReportImpressionRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/adservices/adselection/AdSelectionManager;", "Landroid/adservices/adselection/AdSelectionManager;", "mAdSelectionManager", "ads-adservices_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SuppressLint({"NewApi", "ClassVerificationFailure"})
    @RequiresExtension
    @SourceDebugExtension
    static final class Api33Ext4Impl extends AdSelectionManager {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final android.adservices.adselection.AdSelectionManager mAdSelectionManager;

        /* JADX INFO: renamed from: e */
        private final android.adservices.adselection.AdSelectionConfig m39209e(AdSelectionConfig request) {
            android.adservices.adselection.AdSelectionConfig adSelectionConfigBuild = AbstractC3186m.m39230a().setAdSelectionSignals(m39210f(request.getAdSelectionSignals())).setCustomAudienceBuyers(m39211g(request.getCustomAudienceBuyers())).setDecisionLogicUri(request.getDecisionLogicUri()).setSeller(AdTechIdentifier.fromString(request.getSeller().getIdentifier())).setPerBuyerSignals(m39212h(request.getPerBuyerSignals())).setSellerSignals(m39210f(request.getSellerSignals())).setTrustedScoringSignalsUri(request.getTrustedScoringSignalsUri()).build();
            Intrinsics.m151743i(adSelectionConfigBuild, "Builder()\n              …\n                .build()");
            return adSelectionConfigBuild;
        }

        /* JADX INFO: renamed from: f */
        private final AdSelectionSignals m39210f(androidx.privacysandbox.ads.adservices.common.AdSelectionSignals request) {
            AdSelectionSignals adSelectionSignalsFromString = AdSelectionSignals.fromString(request.getSignals());
            Intrinsics.m151743i(adSelectionSignalsFromString, "fromString(request.signals)");
            return adSelectionSignalsFromString;
        }

        /* JADX INFO: renamed from: g */
        private final List m39211g(List buyers) {
            ArrayList arrayList = new ArrayList();
            Iterator it = buyers.iterator();
            while (it.hasNext()) {
                AdTechIdentifier adTechIdentifierFromString = AdTechIdentifier.fromString(((androidx.privacysandbox.ads.adservices.common.AdTechIdentifier) it.next()).getIdentifier());
                Intrinsics.m151743i(adTechIdentifierFromString, "fromString(buyer.identifier)");
                arrayList.add(adTechIdentifierFromString);
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: h */
        private final Map m39212h(Map request) {
            AdSelectionSignals adSelectionSignalsM39210f;
            HashMap map = new HashMap();
            for (androidx.privacysandbox.ads.adservices.common.AdTechIdentifier adTechIdentifier : request.keySet()) {
                AdTechIdentifier adTechIdentifierFromString = AdTechIdentifier.fromString(adTechIdentifier.getIdentifier());
                Intrinsics.m151743i(adTechIdentifierFromString, "fromString(key.identifier)");
                if (request.get(adTechIdentifier) != null) {
                    Object obj = request.get(adTechIdentifier);
                    Intrinsics.m151741g(obj);
                    adSelectionSignalsM39210f = m39210f((androidx.privacysandbox.ads.adservices.common.AdSelectionSignals) obj);
                } else {
                    adSelectionSignalsM39210f = null;
                }
                map.put(adTechIdentifierFromString, adSelectionSignalsM39210f);
            }
            return map;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public final android.adservices.adselection.ReportImpressionRequest m39213i(ReportImpressionRequest request) {
            AbstractC3185l.m39229a();
            return AbstractC3184k.m39228a(request.getAdSelectionId(), m39209e(request.getAdSelectionConfig()));
        }

        /* JADX INFO: renamed from: j */
        private final AdSelectionOutcome m39214j(android.adservices.adselection.AdSelectionOutcome response) {
            long adSelectionId = response.getAdSelectionId();
            Uri renderUri = response.getRenderUri();
            Intrinsics.m151743i(renderUri, "response.renderUri");
            return new AdSelectionOutcome(adSelectionId, renderUri);
        }

        /* JADX INFO: renamed from: k */
        private final Object m39215k(android.adservices.adselection.AdSelectionConfig adSelectionConfig, Continuation continuation) {
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.m151429c(continuation), 1);
            cancellableContinuationImpl.m158328C();
            this.mAdSelectionManager.selectAds(adSelectionConfig, new ExecutorC3173e(), OutcomeReceiverKt.m27458a(cancellableContinuationImpl));
            Object objM158345v = cancellableContinuationImpl.m158345v();
            if (objM158345v == IntrinsicsKt.m151432f()) {
                DebugProbesKt.m151451c(continuation);
            }
            return objM158345v;
        }

        @Override // androidx.privacysandbox.ads.adservices.adselection.AdSelectionManager
        @RequiresPermission
        @DoNotInline
        @Nullable
        /* JADX INFO: renamed from: a */
        public Object mo39205a(@NotNull ReportImpressionRequest reportImpressionRequest, @NotNull Continuation<? super Unit> continuation) {
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.m151429c(continuation), 1);
            cancellableContinuationImpl.m158328C();
            this.mAdSelectionManager.reportImpression(m39213i(reportImpressionRequest), new ExecutorC3173e(), OutcomeReceiverKt.m27458a(cancellableContinuationImpl));
            Object objM158345v = cancellableContinuationImpl.m158345v();
            if (objM158345v == IntrinsicsKt.m151432f()) {
                DebugProbesKt.m151451c(continuation);
            }
            return objM158345v == IntrinsicsKt.m151432f() ? objM158345v : Unit.f175455a;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // androidx.privacysandbox.ads.adservices.adselection.AdSelectionManager
        @RequiresPermission
        @DoNotInline
        @Nullable
        /* JADX INFO: renamed from: b */
        public Object mo39206b(@NotNull AdSelectionConfig adSelectionConfig, @NotNull Continuation<? super AdSelectionOutcome> continuation) {
            AdSelectionManager$Api33Ext4Impl$selectAds$1 adSelectionManager$Api33Ext4Impl$selectAds$1;
            Api33Ext4Impl api33Ext4Impl;
            if (continuation instanceof AdSelectionManager$Api33Ext4Impl$selectAds$1) {
                adSelectionManager$Api33Ext4Impl$selectAds$1 = (AdSelectionManager$Api33Ext4Impl$selectAds$1) continuation;
                int i3 = adSelectionManager$Api33Ext4Impl$selectAds$1.f46218o;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    adSelectionManager$Api33Ext4Impl$selectAds$1.f46218o = i3 - Integer.MIN_VALUE;
                } else {
                    adSelectionManager$Api33Ext4Impl$selectAds$1 = new AdSelectionManager$Api33Ext4Impl$selectAds$1(this, continuation);
                }
            } else {
                adSelectionManager$Api33Ext4Impl$selectAds$1 = new AdSelectionManager$Api33Ext4Impl$selectAds$1(this, continuation);
            }
            Object objM39215k = adSelectionManager$Api33Ext4Impl$selectAds$1.f46216m;
            Object objF = IntrinsicsKt.m151432f();
            int i4 = adSelectionManager$Api33Ext4Impl$selectAds$1.f46218o;
            if (i4 == 0) {
                ResultKt.m150695b(objM39215k);
                android.adservices.adselection.AdSelectionConfig adSelectionConfigM39209e = m39209e(adSelectionConfig);
                adSelectionManager$Api33Ext4Impl$selectAds$1.f46215l = this;
                adSelectionManager$Api33Ext4Impl$selectAds$1.f46218o = 1;
                objM39215k = m39215k(adSelectionConfigM39209e, adSelectionManager$Api33Ext4Impl$selectAds$1);
                if (objM39215k == objF) {
                    return objF;
                }
                api33Ext4Impl = this;
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                api33Ext4Impl = (Api33Ext4Impl) adSelectionManager$Api33Ext4Impl$selectAds$1.f46215l;
                ResultKt.m150695b(objM39215k);
            }
            return api33Ext4Impl.m39214j(AbstractC3183j.m39227a(objM39215k));
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo39205a(ReportImpressionRequest reportImpressionRequest, Continuation continuation);

    /* JADX INFO: renamed from: b */
    public abstract Object mo39206b(AdSelectionConfig adSelectionConfig, Continuation continuation);
}
