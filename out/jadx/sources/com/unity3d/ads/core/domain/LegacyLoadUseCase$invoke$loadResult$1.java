package com.unity3d.ads.core.domain;

import android.content.Context;
import com.google.protobuf.ByteString;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.core.data.model.InitializationState;
import com.unity3d.ads.core.data.model.LoadResult;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import gatewayprotocol.p375v1.AdRequestOuterClass;
import gatewayprotocol.p375v1.HeaderBiddingAdMarkupOuterClass;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "Lcom/unity3d/ads/core/data/model/LoadResult;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.unity3d.ads.core.domain.LegacyLoadUseCase$invoke$loadResult$1", m151441f = "LegacyLoadUseCase.kt", m151442l = {InterfaceC13347c3.d.b.INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS, 128, TsExtractor.TS_STREAM_TYPE_E_AC3, 136}, m151443m = "invokeSuspend")
final class LegacyLoadUseCase$invoke$loadResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LoadResult>, Object> {
    final /* synthetic */ String $adMarkup;
    final /* synthetic */ Context $context;
    final /* synthetic */ AdRequestOuterClass.BannerSize $gatewayBannerSize;
    final /* synthetic */ UnityAdsLoadOptions $loadOptions;
    final /* synthetic */ String $placement;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ LegacyLoadUseCase this$0;

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InitializationState.values().length];
            try {
                iArr[InitializationState.INITIALIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InitializationState.FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InitializationState.NOT_INITIALIZED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[InitializationState.INITIALIZING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LegacyLoadUseCase$invoke$loadResult$1(String str, LegacyLoadUseCase legacyLoadUseCase, UnityAdsLoadOptions unityAdsLoadOptions, String str2, Context context, AdRequestOuterClass.BannerSize bannerSize, Continuation<? super LegacyLoadUseCase$invoke$loadResult$1> continuation) {
        super(2, continuation);
        this.$placement = str;
        this.this$0 = legacyLoadUseCase;
        this.$loadOptions = unityAdsLoadOptions;
        this.$adMarkup = str2;
        this.$context = context;
        this.$gatewayBannerSize = bannerSize;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new LegacyLoadUseCase$invoke$loadResult$1(this.$placement, this.this$0, this.$loadOptions, this.$adMarkup, this.$context, this.$gatewayBannerSize, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super LoadResult> continuation) {
        return ((LegacyLoadUseCase$invoke$loadResult$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x011e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0120  */
    /* JADX WARN: Code duplicated, block: B:50:0x012a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x012c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0140  */
    /* JADX WARN: Code duplicated, block: B:54:0x0148  */
    /* JADX WARN: Code duplicated, block: B:56:0x0165 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ByteString byteString;
        Object objHasOpportunityId;
        Object objInvoke;
        Object objInvoke$default;
        ByteString byteString2;
        HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup;
        InitializationState initializationState;
        int i3;
        Object objInvoke2;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = this.label;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            if (this.$placement == null) {
                return new LoadResult.Failure(UnityAds.UnityAdsLoadError.INVALID_ARGUMENT, LoadResult.MSG_PLACEMENT_NULL, null, "placement_null", null, 20, null);
            }
            String opportunityId = this.this$0.getOpportunityId(this.$loadOptions);
            if (opportunityId == null) {
                return new LoadResult.Failure(UnityAds.UnityAdsLoadError.INVALID_ARGUMENT, LoadResult.MSG_OPPORTUNITY_ID, null, "no_opportunity_id", null, 20, null);
            }
            UUID uuidFromString = UUID.fromString(opportunityId);
            Intrinsics.m151743i(uuidFromString, "fromString(opportunityId)");
            byteString = ProtobufExtensionsKt.toByteString(uuidFromString);
            this.this$0.opportunity = byteString;
            AdRepository adRepository = this.this$0.adRepository;
            this.L$0 = byteString;
            this.label = 1;
            objHasOpportunityId = adRepository.hasOpportunityId(byteString, this);
            if (objHasOpportunityId == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                if (i4 == 2) {
                    ResultKt.m150695b(obj);
                    objInvoke = obj;
                    return (LoadResult) objInvoke;
                }
                if (i4 == 3) {
                    HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup2 = (HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup) this.L$1;
                    ByteString byteString3 = (ByteString) this.L$0;
                    ResultKt.m150695b(obj);
                    headerBiddingAdMarkup = headerBiddingAdMarkup2;
                    byteString2 = byteString3;
                    objInvoke$default = obj;
                    initializationState = (InitializationState) objInvoke$default;
                    if (initializationState == null) {
                        i3 = -1;
                    } else {
                        i3 = WhenMappings.$EnumSwitchMapping$0[initializationState.ordinal()];
                    }
                    if (i3 != 1) {
                        if (i3 == 2) {
                            return new LoadResult.Failure(UnityAds.UnityAdsLoadError.INITIALIZE_FAILED, LoadResult.MSG_NOT_INITIALIZED, null, "not_initialized", null, 20, null);
                        }
                        throw new IllegalStateException("awaitInitialization timeout");
                    }
                    Load load = this.this$0.load;
                    Context context = this.$context;
                    String str = this.$placement;
                    AdRequestOuterClass.BannerSize bannerSize = this.$gatewayBannerSize;
                    UnityAdsLoadOptions unityAdsLoadOptions = this.$loadOptions;
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 4;
                    objInvoke2 = load.invoke(context, str, byteString2, headerBiddingAdMarkup, bannerSize, unityAdsLoadOptions, this);
                    if (objInvoke2 == objF) {
                        return objF;
                    }
                } else {
                    if (i4 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                    objInvoke2 = obj;
                }
                return (LoadResult) objInvoke2;
            }
            byteString = (ByteString) this.L$0;
            ResultKt.m150695b(obj);
            objHasOpportunityId = obj;
        }
        ByteString byteString4 = byteString;
        if (((Boolean) objHasOpportunityId).booleanValue()) {
            new LoadResult.Failure(UnityAds.UnityAdsLoadError.INVALID_ARGUMENT, LoadResult.MSG_OPPORTUNITY_ID_USED, null, "opportunity_id_used", null, 20, null);
        }
        HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup3 = this.this$0.getHeaderBiddingAdMarkup(this.$adMarkup);
        if (headerBiddingAdMarkup3 == null) {
            UnityAds.UnityAdsLoadError unityAdsLoadError = UnityAds.UnityAdsLoadError.INTERNAL_ERROR;
            String str2 = this.$adMarkup;
            if (str2 == null) {
                str2 = "";
            }
            return new LoadResult.Failure(unityAdsLoadError, LoadResult.MSG_AD_MARKUP_PARSING, null, "invalid_admarkup", str2, 4, null);
        }
        int i5 = WhenMappings.$EnumSwitchMapping$0[this.this$0.getInitializationState.invoke().ordinal()];
        if (i5 == 1) {
            Load load2 = this.this$0.load;
            Context context2 = this.$context;
            String str3 = this.$placement;
            AdRequestOuterClass.BannerSize bannerSize2 = this.$gatewayBannerSize;
            UnityAdsLoadOptions unityAdsLoadOptions2 = this.$loadOptions;
            this.L$0 = null;
            this.label = 2;
            objInvoke = load2.invoke(context2, str3, byteString4, headerBiddingAdMarkup3, bannerSize2, unityAdsLoadOptions2, this);
            if (objInvoke == objF) {
                return objF;
            }
            return (LoadResult) objInvoke;
        }
        if (i5 == 2 || i5 == 3) {
            return new LoadResult.Failure(UnityAds.UnityAdsLoadError.INITIALIZE_FAILED, LoadResult.MSG_NOT_INITIALIZED, null, "not_initialized", null, 20, null);
        }
        if (i5 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        AwaitInitialization awaitInitialization = this.this$0.awaitInitialization;
        this.L$0 = byteString4;
        this.L$1 = headerBiddingAdMarkup3;
        this.label = 3;
        objInvoke$default = AwaitInitialization.DefaultImpls.invoke$default(awaitInitialization, 0L, this, 1, null);
        if (objInvoke$default == objF) {
            return objF;
        }
        byteString2 = byteString4;
        headerBiddingAdMarkup = headerBiddingAdMarkup3;
        initializationState = (InitializationState) objInvoke$default;
        if (initializationState == null) {
            i3 = -1;
        } else {
            i3 = WhenMappings.$EnumSwitchMapping$0[initializationState.ordinal()];
        }
        if (i3 != 1) {
            if (i3 == 2) {
                return new LoadResult.Failure(UnityAds.UnityAdsLoadError.INITIALIZE_FAILED, LoadResult.MSG_NOT_INITIALIZED, null, "not_initialized", null, 20, null);
            }
            throw new IllegalStateException("awaitInitialization timeout");
        }
        Load load3 = this.this$0.load;
        Context context3 = this.$context;
        String str4 = this.$placement;
        AdRequestOuterClass.BannerSize bannerSize3 = this.$gatewayBannerSize;
        UnityAdsLoadOptions unityAdsLoadOptions3 = this.$loadOptions;
        this.L$0 = null;
        this.L$1 = null;
        this.label = 4;
        objInvoke2 = load3.invoke(context3, str4, byteString2, headerBiddingAdMarkup, bannerSize3, unityAdsLoadOptions3, this);
        if (objInvoke2 == objF) {
            return objF;
        }
        return (LoadResult) objInvoke2;
    }
}
