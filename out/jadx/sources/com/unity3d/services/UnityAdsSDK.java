package com.unity3d.services;

import android.content.Context;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.C13387d6;
import com.json.C13467f5;
import com.json.C14170v8;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.ads.IUnityAdsTokenListener;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.UnityAdsShowOptions;
import com.unity3d.ads.core.configuration.AlternativeFlowReader;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.InitializationState;
import com.unity3d.ads.core.data.model.Listeners;
import com.unity3d.ads.core.domain.GetAdObject;
import com.unity3d.ads.core.domain.GetAsyncHeaderBiddingToken;
import com.unity3d.ads.core.domain.GetHeaderBiddingToken;
import com.unity3d.ads.core.domain.GetInitializationState;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.core.domain.InitializeBoldSDK;
import com.unity3d.ads.core.domain.LegacyLoadUseCase;
import com.unity3d.ads.core.domain.LegacyShowUseCase;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.domain.SetInitializationState;
import com.unity3d.ads.core.domain.p347om.OmFinishSession;
import com.unity3d.ads.core.extensions.ExceptionExtensionsKt;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridgeBase;
import com.unity3d.services.banners.UnityBannerSize;
import com.unity3d.services.core.domain.task.EmptyParams;
import com.unity3d.services.core.domain.task.InitializeSDK;
import com.unity3d.services.core.p349di.IServiceComponent;
import com.unity3d.services.core.p349di.IServiceProvider;
import com.unity3d.services.core.p349di.ServiceProvider;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.TimeSource;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004J\b\u0010\n\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\n\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u0006\u0010\r\u001a\u00020\bJ\u0006\u0010\u000e\u001a\u00020\u000fJ.\u0010\u0010\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u000b\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\"\u0010\u0017\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u000b\u001a\u00020\u001a\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001b²\u0006\n\u0010\u001c\u001a\u00020\u001dX\u008a\u0084\u0002²\u0006\n\u0010\u001e\u001a\u00020\u001fX\u008a\u0084\u0002²\u0006\n\u0010 \u001a\u00020!X\u008a\u0084\u0002²\u0006\n\u0010\"\u001a\u00020#X\u008a\u0084\u0002²\u0006\n\u0010\u001c\u001a\u00020\u001dX\u008a\u0084\u0002²\u0006\n\u0010$\u001a\u00020%X\u008a\u0084\u0002²\u0006\n\u0010$\u001a\u00020%X\u008a\u0084\u0002²\u0006\n\u0010&\u001a\u00020'X\u008a\u0084\u0002²\u0006\n\u0010(\u001a\u00020)X\u008a\u0084\u0002²\u0006\n\u0010*\u001a\u00020+X\u008a\u0084\u0002²\u0006\n\u0010,\u001a\u00020-X\u008a\u0084\u0002²\u0006\n\u0010.\u001a\u00020/X\u008a\u0084\u0002²\u0006\n\u00100\u001a\u000201X\u008a\u0084\u0002²\u0006\n\u0010\u001c\u001a\u00020\u001dX\u008a\u0084\u0002"}, m150671d2 = {"Lcom/unity3d/services/UnityAdsSDK;", "Lcom/unity3d/services/core/di/IServiceComponent;", "()V", "fetchToken", "", "sync", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "finishOMIDSession", "Lkotlinx/coroutines/Job;", "opportunityId", "getToken", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/unity3d/ads/IUnityAdsTokenListener;", MobileAdsBridgeBase.initializeMethodName, "isAlternativeFlowEnabled", "", "load", C14170v8.f103971j, HandleInvocationsFromAdViewer.KEY_LOAD_OPTIONS, "Lcom/unity3d/ads/UnityAdsLoadOptions;", "Lcom/unity3d/ads/IUnityAdsLoadListener;", C13387d6.f99839u, "Lcom/unity3d/services/banners/UnityBannerSize;", C13467f5.f100134u, "showOptions", "Lcom/unity3d/ads/UnityAdsShowOptions;", "Lcom/unity3d/ads/core/data/model/Listeners;", "unity-ads_release", "alternativeFlowReader", "Lcom/unity3d/ads/core/configuration/AlternativeFlowReader;", "setInitializationState", "Lcom/unity3d/ads/core/domain/SetInitializationState;", "initializeSDK", "Lcom/unity3d/services/core/domain/task/InitializeSDK;", "initializeBoldSDK", "Lcom/unity3d/ads/core/domain/InitializeBoldSDK;", "context", "Landroid/content/Context;", "getAsyncHeaderBiddingToken", "Lcom/unity3d/ads/core/domain/GetAsyncHeaderBiddingToken;", "getHeaderBiddingToken", "Lcom/unity3d/ads/core/domain/GetHeaderBiddingToken;", "getInitializationState", "Lcom/unity3d/ads/core/domain/GetInitializationState;", "sendDiagnosticEvent", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "getAdObject", "Lcom/unity3d/ads/core/domain/GetAdObject;", "omFinishSession", "Lcom/unity3d/ads/core/domain/om/OmFinishSession;"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class UnityAdsSDK implements IServiceComponent {

    @NotNull
    public static final UnityAdsSDK INSTANCE = new UnityAdsSDK();

    /* JADX INFO: renamed from: com.unity3d.services.UnityAdsSDK$fetchToken$1 */
    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.services.UnityAdsSDK", m151441f = "UnityAdsSDK.kt", m151442l = {141}, m151443m = "fetchToken")
    static final class C186551 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C186551(Continuation<? super C186551> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UnityAdsSDK.this.fetchToken(null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.services.UnityAdsSDK$finishOMIDSession$1 */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.services.UnityAdsSDK$finishOMIDSession$1", m151441f = "UnityAdsSDK.kt", m151442l = {171, 172}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    static final class C186561 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Lazy<AlternativeFlowReader> $alternativeFlowReader$delegate;
        final /* synthetic */ Lazy<GetAdObject> $getAdObject$delegate;
        final /* synthetic */ Lazy<OmFinishSession> $omFinishSession$delegate;
        final /* synthetic */ CoroutineScope $omidScope;
        final /* synthetic */ String $opportunityId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C186561(String str, CoroutineScope coroutineScope, Lazy<AlternativeFlowReader> lazy, Lazy<? extends GetAdObject> lazy2, Lazy<? extends OmFinishSession> lazy3, Continuation<? super C186561> continuation) {
            super(2, continuation);
            this.$opportunityId = str;
            this.$omidScope = coroutineScope;
            this.$alternativeFlowReader$delegate = lazy;
            this.$getAdObject$delegate = lazy2;
            this.$omFinishSession$delegate = lazy3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C186561(this.$opportunityId, this.$omidScope, this.$alternativeFlowReader$delegate, this.$getAdObject$delegate, this.$omFinishSession$delegate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C186561) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0042  */
        /* JADX WARN: Code duplicated, block: B:19:0x0050 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            AdObject adObject;
            OmFinishSession omFinishSessionFinishOMIDSession$lambda$15;
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.label;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                if (UnityAdsSDK.finishOMIDSession$lambda$16(this.$alternativeFlowReader$delegate).invoke()) {
                    GetAdObject getAdObjectFinishOMIDSession$lambda$14 = UnityAdsSDK.finishOMIDSession$lambda$14(this.$getAdObject$delegate);
                    String str = this.$opportunityId;
                    this.label = 1;
                    obj = getAdObjectFinishOMIDSession$lambda$14.invoke(str, this);
                    if (obj == objF) {
                        return objF;
                    }
                    adObject = (AdObject) obj;
                    if (adObject != null) {
                        omFinishSessionFinishOMIDSession$lambda$15 = UnityAdsSDK.finishOMIDSession$lambda$15(this.$omFinishSession$delegate);
                        this.label = 2;
                        if (omFinishSessionFinishOMIDSession$lambda$15.invoke(adObject, this) == objF) {
                            return objF;
                        }
                    }
                }
            } else if (i3 == 1) {
                ResultKt.m150695b(obj);
                adObject = (AdObject) obj;
                if (adObject != null) {
                    omFinishSessionFinishOMIDSession$lambda$15 = UnityAdsSDK.finishOMIDSession$lambda$15(this.$omFinishSession$delegate);
                    this.label = 2;
                    if (omFinishSessionFinishOMIDSession$lambda$15.invoke(adObject, this) == objF) {
                        return objF;
                    }
                }
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            CoroutineScopeKt.m158412f(this.$omidScope, null, 1, null);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.services.UnityAdsSDK$getToken$1 */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.services.UnityAdsSDK$getToken$1", m151441f = "UnityAdsSDK.kt", m151442l = {InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL}, m151443m = "invokeSuspend")
    static final class C186571 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        int label;

        C186571(Continuation<? super C186571> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C186571(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super String> continuation) {
            return ((C186571) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.label;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                UnityAdsSDK unityAdsSDK = UnityAdsSDK.INSTANCE;
                this.label = 1;
                obj = unityAdsSDK.fetchToken(C13781a.f101796g, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.services.UnityAdsSDK$getToken$2 */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.services.UnityAdsSDK$getToken$2", m151441f = "UnityAdsSDK.kt", m151442l = {118}, m151443m = "invokeSuspend")
    static final class C186582 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Lazy<GetAsyncHeaderBiddingToken> $getAsyncHeaderBiddingToken$delegate;
        final /* synthetic */ CoroutineScope $getTokenScope;
        final /* synthetic */ IUnityAdsTokenListener $listener;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C186582(IUnityAdsTokenListener iUnityAdsTokenListener, CoroutineScope coroutineScope, Lazy<? extends GetAsyncHeaderBiddingToken> lazy, Continuation<? super C186582> continuation) {
            super(2, continuation);
            this.$listener = iUnityAdsTokenListener;
            this.$getTokenScope = coroutineScope;
            this.$getAsyncHeaderBiddingToken$delegate = lazy;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C186582(this.$listener, this.$getTokenScope, this.$getAsyncHeaderBiddingToken$delegate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C186582) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.label;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                GetAsyncHeaderBiddingToken token$lambda$7 = UnityAdsSDK.getToken$lambda$7(this.$getAsyncHeaderBiddingToken$delegate);
                IUnityAdsTokenListener iUnityAdsTokenListener = this.$listener;
                this.label = 1;
                if (token$lambda$7.invoke(iUnityAdsTokenListener, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            CoroutineScopeKt.m158412f(this.$getTokenScope, null, 1, null);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.services.UnityAdsSDK$initialize$1 */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.services.UnityAdsSDK$initialize$1", m151441f = "UnityAdsSDK.kt", m151442l = {64, 66}, m151443m = "invokeSuspend")
    static final class C186591 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Lazy<AlternativeFlowReader> $alternativeFlowReader$delegate;
        final /* synthetic */ CoroutineScope $initScope;
        final /* synthetic */ Lazy<InitializeBoldSDK> $initializeBoldSDK$delegate;
        final /* synthetic */ Lazy<InitializeSDK> $initializeSDK$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C186591(CoroutineScope coroutineScope, Lazy<AlternativeFlowReader> lazy, Lazy<? extends InitializeBoldSDK> lazy2, Lazy<InitializeSDK> lazy3, Continuation<? super C186591> continuation) {
            super(2, continuation);
            this.$initScope = coroutineScope;
            this.$alternativeFlowReader$delegate = lazy;
            this.$initializeBoldSDK$delegate = lazy2;
            this.$initializeSDK$delegate = lazy3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C186591(this.$initScope, this.$alternativeFlowReader$delegate, this.$initializeBoldSDK$delegate, this.$initializeSDK$delegate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C186591) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.label;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                if (UnityAdsSDK.initialize$lambda$0(this.$alternativeFlowReader$delegate).invoke()) {
                    InitializeBoldSDK initializeBoldSDKInitialize$lambda$3 = UnityAdsSDK.initialize$lambda$3(this.$initializeBoldSDK$delegate);
                    this.label = 1;
                    if (initializeBoldSDKInitialize$lambda$3.invoke(this) == objF) {
                        return objF;
                    }
                } else {
                    InitializeSDK initializeSDKInitialize$lambda$2 = UnityAdsSDK.initialize$lambda$2(this.$initializeSDK$delegate);
                    EmptyParams emptyParams = EmptyParams.INSTANCE;
                    this.label = 2;
                    if (initializeSDKInitialize$lambda$2.mo168457invokegIAlus(emptyParams, this) == objF) {
                        return objF;
                    }
                }
            } else if (i3 == 1) {
                ResultKt.m150695b(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
                ((Result) obj).getValue();
            }
            CoroutineScopeKt.m158412f(this.$initScope, null, 1, null);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.services.UnityAdsSDK$load$1 */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.services.UnityAdsSDK$load$1", m151441f = "UnityAdsSDK.kt", m151442l = {TsExtractor.TS_STREAM_TYPE_DVBSUBS}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    static final class C186601 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ UnityBannerSize $bannerSize;
        final /* synthetic */ Lazy<Context> $context$delegate;
        final /* synthetic */ IUnityAdsLoadListener $listener;
        final /* synthetic */ UnityAdsLoadOptions $loadOptions;
        final /* synthetic */ CoroutineScope $loadScope;
        final /* synthetic */ String $placementId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C186601(String str, UnityAdsLoadOptions unityAdsLoadOptions, IUnityAdsLoadListener iUnityAdsLoadListener, UnityBannerSize unityBannerSize, CoroutineScope coroutineScope, Lazy<? extends Context> lazy, Continuation<? super C186601> continuation) {
            super(2, continuation);
            this.$placementId = str;
            this.$loadOptions = unityAdsLoadOptions;
            this.$listener = iUnityAdsLoadListener;
            this.$bannerSize = unityBannerSize;
            this.$loadScope = coroutineScope;
            this.$context$delegate = lazy;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C186601(this.$placementId, this.$loadOptions, this.$listener, this.$bannerSize, this.$loadScope, this.$context$delegate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C186601) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.label;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                LegacyLoadUseCase legacyLoadUseCase = (LegacyLoadUseCase) UnityAdsSDK.INSTANCE.getServiceProvider().getRegistry().getService("", Reflection.m151767b(LegacyLoadUseCase.class));
                Context contextLoad$lambda$5 = UnityAdsSDK.load$lambda$5(this.$context$delegate);
                String str = this.$placementId;
                UnityAdsLoadOptions unityAdsLoadOptions = this.$loadOptions;
                IUnityAdsLoadListener iUnityAdsLoadListener = this.$listener;
                UnityBannerSize unityBannerSize = this.$bannerSize;
                this.label = 1;
                if (legacyLoadUseCase.invoke(contextLoad$lambda$5, str, unityAdsLoadOptions, iUnityAdsLoadListener, unityBannerSize, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            CoroutineScopeKt.m158412f(this.$loadScope, null, 1, null);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.services.UnityAdsSDK$show$1 */
    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.services.UnityAdsSDK$show$1", m151441f = "UnityAdsSDK.kt", m151442l = {100}, m151443m = "invokeSuspend")
    static final class C186611 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Lazy<Context> $context$delegate;
        final /* synthetic */ Listeners $listener;
        final /* synthetic */ String $placementId;
        final /* synthetic */ LegacyShowUseCase $showBoldSDK;
        final /* synthetic */ UnityAdsShowOptions $showOptions;
        final /* synthetic */ CoroutineScope $showScope;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C186611(LegacyShowUseCase legacyShowUseCase, String str, UnityAdsShowOptions unityAdsShowOptions, Listeners listeners, CoroutineScope coroutineScope, Lazy<? extends Context> lazy, Continuation<? super C186611> continuation) {
            super(2, continuation);
            this.$showBoldSDK = legacyShowUseCase;
            this.$placementId = str;
            this.$showOptions = unityAdsShowOptions;
            this.$listener = listeners;
            this.$showScope = coroutineScope;
            this.$context$delegate = lazy;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C186611(this.$showBoldSDK, this.$placementId, this.$showOptions, this.$listener, this.$showScope, this.$context$delegate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C186611) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.label;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                LegacyShowUseCase legacyShowUseCase = this.$showBoldSDK;
                Context contextShow$lambda$6 = UnityAdsSDK.show$lambda$6(this.$context$delegate);
                String str = this.$placementId;
                UnityAdsShowOptions unityAdsShowOptions = this.$showOptions;
                Listeners listeners = this.$listener;
                this.label = 1;
                if (legacyShowUseCase.invoke(contextShow$lambda$6, str, unityAdsShowOptions, listeners, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            CoroutineScopeKt.m158412f(this.$showScope, null, 1, null);
            return Unit.f175455a;
        }
    }

    private UnityAdsSDK() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:35:0x0109  */
    /* JADX WARN: Code duplicated, block: B:37:0x010e  */
    /* JADX WARN: Code duplicated, block: B:40:0x013a  */
    /* JADX WARN: Code duplicated, block: B:43:0x0149  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object fetchToken(String str, Continuation<? super String> continuation) {
        C186551 c186551;
        Lazy lazyA;
        Lazy lazyA2;
        long jM158198a;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        Ref.ObjectRef objectRef3;
        String str2;
        String str3;
        Map mapD;
        Object obj;
        Object obj2;
        String str4 = str;
        if (continuation instanceof C186551) {
            c186551 = (C186551) continuation;
            int i3 = c186551.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c186551.label = i3 - Integer.MIN_VALUE;
            } else {
                c186551 = new C186551(continuation);
            }
        } else {
            c186551 = new C186551(continuation);
        }
        Object objInvoke = c186551.result;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c186551.label;
        if (i4 == 0) {
            ResultKt.m150695b(objInvoke);
            LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
            final String str5 = "";
            Lazy lazyA3 = LazyKt.m150665a(lazyThreadSafetyMode, new Function0<GetHeaderBiddingToken>() { // from class: com.unity3d.services.UnityAdsSDK$fetchToken$$inlined$inject$default$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.GetHeaderBiddingToken, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final GetHeaderBiddingToken invoke() {
                    IServiceComponent iServiceComponent = this;
                    return iServiceComponent.getServiceProvider().getRegistry().getService(str5, Reflection.m151767b(GetHeaderBiddingToken.class));
                }
            });
            lazyA = LazyKt.m150665a(lazyThreadSafetyMode, new Function0<GetInitializationState>() { // from class: com.unity3d.services.UnityAdsSDK$fetchToken$$inlined$inject$default$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.GetInitializationState, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final GetInitializationState invoke() {
                    IServiceComponent iServiceComponent = this;
                    return iServiceComponent.getServiceProvider().getRegistry().getService(str5, Reflection.m151767b(GetInitializationState.class));
                }
            });
            lazyA2 = LazyKt.m150665a(lazyThreadSafetyMode, new Function0<SendDiagnosticEvent>() { // from class: com.unity3d.services.UnityAdsSDK$fetchToken$$inlined$inject$default$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.SendDiagnosticEvent, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final SendDiagnosticEvent invoke() {
                    IServiceComponent iServiceComponent = this;
                    return iServiceComponent.getServiceProvider().getRegistry().getService(str5, Reflection.m151767b(SendDiagnosticEvent.class));
                }
            });
            jM158198a = TimeSource.Monotonic.f180624a.m158198a();
            SendDiagnosticEvent.DefaultImpls.invoke$default(fetchToken$lambda$10(lazyA2), "native_gateway_token_started", null, MapsKt.m151210o(TuplesKt.m150704a("sync", str4), TuplesKt.m150704a("state", fetchToken$lambda$9(lazyA).invoke().toString())), null, null, 26, null);
            Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
            objectRef = new Ref.ObjectRef();
            if (fetchToken$lambda$9(lazyA).invoke() != InitializationState.INITIALIZED) {
                objectRef4.f175969b = "not_initialized";
                objectRef2 = objectRef4;
                str2 = null;
            } else {
                try {
                    GetHeaderBiddingToken getHeaderBiddingTokenFetchToken$lambda$8 = fetchToken$lambda$8(lazyA3);
                    c186551.L$0 = str4;
                    c186551.L$1 = lazyA;
                    c186551.L$2 = lazyA2;
                    c186551.L$3 = objectRef4;
                    c186551.L$4 = objectRef;
                    c186551.J$0 = jM158198a;
                    c186551.label = 1;
                    objInvoke = getHeaderBiddingTokenFetchToken$lambda$8.invoke(c186551);
                    if (objInvoke == objF) {
                        return objF;
                    }
                    objectRef2 = objectRef4;
                    objectRef3 = objectRef;
                    str2 = (String) objInvoke;
                    objectRef = objectRef3;
                } catch (Exception e3) {
                    e = e3;
                    objectRef2 = objectRef4;
                    objectRef3 = objectRef;
                    objectRef2.f175969b = "uncaught_exception";
                    objectRef3.f175969b = ExceptionExtensionsKt.retrieveUnityCrashValue(e);
                    objectRef = objectRef3;
                    str2 = null;
                    SendDiagnosticEvent sendDiagnosticEventFetchToken$lambda$10 = fetchToken$lambda$10(lazyA2);
                    if (str2 == null) {
                        str3 = "native_gateway_token_failure_time";
                    } else {
                        str3 = "native_gateway_token_success_time";
                    }
                    String str6 = str3;
                    Double dM151435c = Boxing.m151435c(TimeExtensionsKt.elapsedMillis(TimeSource.Monotonic.ValueTimeMark.m158199b(jM158198a)));
                    mapD = MapsKt.m151193d();
                    mapD.put("sync", str4);
                    mapD.put("state", fetchToken$lambda$9(lazyA).invoke().toString());
                    obj = objectRef2.f175969b;
                    if (((String) obj) != null) {
                    }
                    obj2 = objectRef.f175969b;
                    if (((String) obj2) != null) {
                        mapD.put("reason_debug", obj2);
                    }
                    Unit unit = Unit.f175455a;
                    SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEventFetchToken$lambda$10, str6, dM151435c, MapsKt.m151192c(mapD), null, null, 24, null);
                    return str2;
                }
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j3 = c186551.J$0;
            objectRef3 = (Ref.ObjectRef) c186551.L$4;
            objectRef2 = (Ref.ObjectRef) c186551.L$3;
            lazyA2 = (Lazy) c186551.L$2;
            lazyA = (Lazy) c186551.L$1;
            String str7 = (String) c186551.L$0;
            try {
                ResultKt.m150695b(objInvoke);
                jM158198a = j3;
                str4 = str7;
                try {
                    str2 = (String) objInvoke;
                    objectRef = objectRef3;
                } catch (Exception e4) {
                    e = e4;
                    objectRef2.f175969b = "uncaught_exception";
                    objectRef3.f175969b = ExceptionExtensionsKt.retrieveUnityCrashValue(e);
                    objectRef = objectRef3;
                    str2 = null;
                }
            } catch (Exception e5) {
                e = e5;
                jM158198a = j3;
                str4 = str7;
                objectRef2.f175969b = "uncaught_exception";
                objectRef3.f175969b = ExceptionExtensionsKt.retrieveUnityCrashValue(e);
                objectRef = objectRef3;
                str2 = null;
                SendDiagnosticEvent sendDiagnosticEventFetchToken$lambda$11 = fetchToken$lambda$10(lazyA2);
                if (str2 == null) {
                    str3 = "native_gateway_token_failure_time";
                } else {
                    str3 = "native_gateway_token_success_time";
                }
                String str8 = str3;
                Double dM151435c2 = Boxing.m151435c(TimeExtensionsKt.elapsedMillis(TimeSource.Monotonic.ValueTimeMark.m158199b(jM158198a)));
                mapD = MapsKt.m151193d();
                mapD.put("sync", str4);
                mapD.put("state", fetchToken$lambda$9(lazyA).invoke().toString());
                obj = objectRef2.f175969b;
                if (((String) obj) != null) {
                }
                obj2 = objectRef.f175969b;
                if (((String) obj2) != null) {
                    mapD.put("reason_debug", obj2);
                }
                Unit unit2 = Unit.f175455a;
                SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEventFetchToken$lambda$11, str8, dM151435c2, MapsKt.m151192c(mapD), null, null, 24, null);
                return str2;
            }
        }
        SendDiagnosticEvent sendDiagnosticEventFetchToken$lambda$12 = fetchToken$lambda$10(lazyA2);
        if (str2 == null) {
            str3 = "native_gateway_token_failure_time";
        } else {
            str3 = "native_gateway_token_success_time";
        }
        String str9 = str3;
        Double dM151435c3 = Boxing.m151435c(TimeExtensionsKt.elapsedMillis(TimeSource.Monotonic.ValueTimeMark.m158199b(jM158198a)));
        mapD = MapsKt.m151193d();
        mapD.put("sync", str4);
        mapD.put("state", fetchToken$lambda$9(lazyA).invoke().toString());
        obj = objectRef2.f175969b;
        if (((String) obj) != null) {
        }
        obj2 = objectRef.f175969b;
        if (((String) obj2) != null) {
            mapD.put("reason_debug", obj2);
        }
        Unit unit3 = Unit.f175455a;
        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEventFetchToken$lambda$12, str9, dM151435c3, MapsKt.m151192c(mapD), null, null, 24, null);
        return str2;
    }

    private static final SendDiagnosticEvent fetchToken$lambda$10(Lazy<? extends SendDiagnosticEvent> lazy) {
        return (SendDiagnosticEvent) lazy.getValue();
    }

    private static final GetHeaderBiddingToken fetchToken$lambda$8(Lazy<? extends GetHeaderBiddingToken> lazy) {
        return (GetHeaderBiddingToken) lazy.getValue();
    }

    private static final GetInitializationState fetchToken$lambda$9(Lazy<? extends GetInitializationState> lazy) {
        return (GetInitializationState) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetAdObject finishOMIDSession$lambda$14(Lazy<? extends GetAdObject> lazy) {
        return (GetAdObject) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OmFinishSession finishOMIDSession$lambda$15(Lazy<? extends OmFinishSession> lazy) {
        return (OmFinishSession) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AlternativeFlowReader finishOMIDSession$lambda$16(Lazy<AlternativeFlowReader> lazy) {
        return (AlternativeFlowReader) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetAsyncHeaderBiddingToken getToken$lambda$7(Lazy<? extends GetAsyncHeaderBiddingToken> lazy) {
        return (GetAsyncHeaderBiddingToken) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AlternativeFlowReader initialize$lambda$0(Lazy<AlternativeFlowReader> lazy) {
        return (AlternativeFlowReader) lazy.getValue();
    }

    private static final SetInitializationState initialize$lambda$1(Lazy<? extends SetInitializationState> lazy) {
        return (SetInitializationState) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InitializeSDK initialize$lambda$2(Lazy<InitializeSDK> lazy) {
        return (InitializeSDK) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InitializeBoldSDK initialize$lambda$3(Lazy<? extends InitializeBoldSDK> lazy) {
        return (InitializeBoldSDK) lazy.getValue();
    }

    private static final AlternativeFlowReader isAlternativeFlowEnabled$lambda$4(Lazy<AlternativeFlowReader> lazy) {
        return (AlternativeFlowReader) lazy.getValue();
    }

    public static /* synthetic */ Job load$default(UnityAdsSDK unityAdsSDK, String str, UnityAdsLoadOptions unityAdsLoadOptions, IUnityAdsLoadListener iUnityAdsLoadListener, UnityBannerSize unityBannerSize, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            unityBannerSize = null;
        }
        return unityAdsSDK.load(str, unityAdsLoadOptions, iUnityAdsLoadListener, unityBannerSize);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Context load$lambda$5(Lazy<? extends Context> lazy) {
        return (Context) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Context show$lambda$6(Lazy<? extends Context> lazy) {
        return (Context) lazy.getValue();
    }

    @NotNull
    public final Job finishOMIDSession(@NotNull String opportunityId) {
        Intrinsics.m151744j(opportunityId, "opportunityId");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final String str = "";
        Lazy lazyA = LazyKt.m150665a(lazyThreadSafetyMode, new Function0<GetAdObject>() { // from class: com.unity3d.services.UnityAdsSDK$finishOMIDSession$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.GetAdObject, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final GetAdObject invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, Reflection.m151767b(GetAdObject.class));
            }
        });
        Lazy lazyA2 = LazyKt.m150665a(lazyThreadSafetyMode, new Function0<OmFinishSession>() { // from class: com.unity3d.services.UnityAdsSDK$finishOMIDSession$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.om.OmFinishSession, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final OmFinishSession invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, Reflection.m151767b(OmFinishSession.class));
            }
        });
        Lazy lazyA3 = LazyKt.m150665a(lazyThreadSafetyMode, new Function0<AlternativeFlowReader>() { // from class: com.unity3d.services.UnityAdsSDK$finishOMIDSession$$inlined$inject$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.configuration.AlternativeFlowReader, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AlternativeFlowReader invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, Reflection.m151767b(AlternativeFlowReader.class));
            }
        });
        CoroutineScope coroutineScope = (CoroutineScope) getServiceProvider().getRegistry().getService(ServiceProvider.NAMED_OMID_SCOPE, Reflection.m151767b(CoroutineScope.class));
        return BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new C186561(opportunityId, coroutineScope, lazyA3, lazyA, lazyA2, null), 3, null);
    }

    @Override // com.unity3d.services.core.p349di.IServiceComponent
    @NotNull
    public IServiceProvider getServiceProvider() {
        return IServiceComponent.DefaultImpls.getServiceProvider(this);
    }

    @Nullable
    public final String getToken() {
        return (String) BuildersKt__BuildersKt.m158290b(null, new C186571(null), 1, null);
    }

    @NotNull
    public final Job getToken(@Nullable IUnityAdsTokenListener listener) {
        final String str = "";
        Lazy lazyA = LazyKt.m150665a(LazyThreadSafetyMode.NONE, new Function0<GetAsyncHeaderBiddingToken>() { // from class: com.unity3d.services.UnityAdsSDK$getToken$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.GetAsyncHeaderBiddingToken, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final GetAsyncHeaderBiddingToken invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, Reflection.m151767b(GetAsyncHeaderBiddingToken.class));
            }
        });
        CoroutineScope coroutineScope = (CoroutineScope) getServiceProvider().getRegistry().getService(ServiceProvider.NAMED_GET_TOKEN_SCOPE, Reflection.m151767b(CoroutineScope.class));
        return BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new C186582(listener, coroutineScope, lazyA, null), 3, null);
    }

    @NotNull
    public final Job initialize() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final String str = "";
        Lazy lazyA = LazyKt.m150665a(lazyThreadSafetyMode, new Function0<AlternativeFlowReader>() { // from class: com.unity3d.services.UnityAdsSDK$initialize$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.configuration.AlternativeFlowReader, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AlternativeFlowReader invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, Reflection.m151767b(AlternativeFlowReader.class));
            }
        });
        Lazy lazyA2 = LazyKt.m150665a(lazyThreadSafetyMode, new Function0<SetInitializationState>() { // from class: com.unity3d.services.UnityAdsSDK$initialize$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.SetInitializationState, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final SetInitializationState invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, Reflection.m151767b(SetInitializationState.class));
            }
        });
        Lazy lazyA3 = LazyKt.m150665a(lazyThreadSafetyMode, new Function0<InitializeSDK>() { // from class: com.unity3d.services.UnityAdsSDK$initialize$$inlined$inject$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.services.core.domain.task.InitializeSDK, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final InitializeSDK invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, Reflection.m151767b(InitializeSDK.class));
            }
        });
        Lazy lazyA4 = LazyKt.m150665a(lazyThreadSafetyMode, new Function0<InitializeBoldSDK>() { // from class: com.unity3d.services.UnityAdsSDK$initialize$$inlined$inject$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.InitializeBoldSDK, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final InitializeBoldSDK invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, Reflection.m151767b(InitializeBoldSDK.class));
            }
        });
        initialize$lambda$1(lazyA2).invoke(InitializationState.INITIALIZING);
        CoroutineScope coroutineScope = (CoroutineScope) getServiceProvider().getRegistry().getService(ServiceProvider.NAMED_INIT_SCOPE, Reflection.m151767b(CoroutineScope.class));
        return BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new C186591(coroutineScope, lazyA, lazyA4, lazyA3, null), 3, null);
    }

    public final boolean isAlternativeFlowEnabled() {
        final String str = "";
        return isAlternativeFlowEnabled$lambda$4(LazyKt.m150665a(LazyThreadSafetyMode.NONE, new Function0<AlternativeFlowReader>() { // from class: com.unity3d.services.UnityAdsSDK$isAlternativeFlowEnabled$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.configuration.AlternativeFlowReader, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AlternativeFlowReader invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, Reflection.m151767b(AlternativeFlowReader.class));
            }
        })).invoke();
    }

    @NotNull
    public final Job load(@Nullable String placementId, @NotNull UnityAdsLoadOptions loadOptions, @Nullable IUnityAdsLoadListener listener, @Nullable UnityBannerSize bannerSize) {
        Intrinsics.m151744j(loadOptions, "loadOptions");
        CoroutineScope coroutineScope = (CoroutineScope) getServiceProvider().getRegistry().getService(ServiceProvider.NAMED_LOAD_SCOPE, Reflection.m151767b(CoroutineScope.class));
        final String str = "";
        return BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new C186601(placementId, loadOptions, listener, bannerSize, coroutineScope, LazyKt.m150665a(LazyThreadSafetyMode.NONE, new Function0<Context>() { // from class: com.unity3d.services.UnityAdsSDK$load$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [android.content.Context, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Context invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, Reflection.m151767b(Context.class));
            }
        }), null), 3, null);
    }

    @NotNull
    public final Job show(@Nullable String placementId, @Nullable UnityAdsShowOptions showOptions, @NotNull Listeners listener) {
        Intrinsics.m151744j(listener, "listener");
        CoroutineScope coroutineScope = (CoroutineScope) getServiceProvider().getRegistry().getService(ServiceProvider.NAMED_SHOW_SCOPE, Reflection.m151767b(CoroutineScope.class));
        final String str = "";
        return BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new C186611((LegacyShowUseCase) getServiceProvider().getRegistry().getService("", Reflection.m151767b(LegacyShowUseCase.class)), placementId, showOptions, listener, coroutineScope, LazyKt.m150665a(LazyThreadSafetyMode.NONE, new Function0<Context>() { // from class: com.unity3d.services.UnityAdsSDK$show$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [android.content.Context, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Context invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, Reflection.m151767b(Context.class));
            }
        }), null), 3, null);
    }
}
