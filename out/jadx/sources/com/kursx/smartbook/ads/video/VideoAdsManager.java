package com.kursx.smartbook.ads.video;

import com.kursx.smartbook.ads.video.VideoAdsManager;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import dagger.hilt.android.scopes.ActivityScoped;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: loaded from: classes4.dex */
@ActivityScoped
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u001a"}, m150671d2 = {"Lcom/kursx/smartbook/ads/video/VideoAdsManager;", "", "Lcom/kursx/smartbook/ads/video/IronSourceVideoAds;", "ironSourceVideoAds", "<init>", "(Lcom/kursx/smartbook/ads/video/IronSourceVideoAds;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()V", "", "loadNew", "Lkotlin/Function0;", "callback", "e", "(ZLkotlin/jvm/functions/Function0;)Z", "a", "Lcom/kursx/smartbook/ads/video/IronSourceVideoAds;", "Lkotlinx/coroutines/flow/MutableStateFlow;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlinx/coroutines/flow/MutableStateFlow;", "_videoAvailable", "Lkotlinx/coroutines/flow/Flow;", "c", "Lkotlinx/coroutines/flow/Flow;", "()Lkotlinx/coroutines/flow/Flow;", "videoAvailable", "ads_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class VideoAdsManager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final IronSourceVideoAds ironSourceVideoAds;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final MutableStateFlow _videoAvailable;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Flow videoAvailable;

    public VideoAdsManager(IronSourceVideoAds ironSourceVideoAds) {
        Intrinsics.m151744j(ironSourceVideoAds, "ironSourceVideoAds");
        this.ironSourceVideoAds = ironSourceVideoAds;
        final MutableStateFlow mutableStateFlowM159308a = StateFlowKt.m159308a(Boolean.FALSE);
        this._videoAvailable = mutableStateFlowM159308a;
        this.videoAvailable = FlowKt.m159117r(new Flow<Boolean>() { // from class: com.kursx.smartbook.ads.video.VideoAdsManager$special$$inlined$filter$1

            /* JADX INFO: renamed from: com.kursx.smartbook.ads.video.VideoAdsManager$special$$inlined$filter$1$2 */
            /* JADX INFO: loaded from: classes7.dex */
            @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
            @SourceDebugExtension
            public static final class C143942<T> implements FlowCollector {

                /* JADX INFO: renamed from: b */
                final /* synthetic */ FlowCollector f105757b;

                /* JADX INFO: renamed from: com.kursx.smartbook.ads.video.VideoAdsManager$special$$inlined$filter$1$2$1, reason: invalid class name */
                /* JADX INFO: loaded from: classes4.dex */
                @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
                @DebugMetadata(m151440c = "com.kursx.smartbook.ads.video.VideoAdsManager$special$$inlined$filter$1$2", m151441f = "VideoAdsManager.kt", m151442l = {50}, m151443m = "emit")
                public static final class AnonymousClass1 extends ContinuationImpl {

                    /* JADX INFO: renamed from: l */
                    /* synthetic */ Object f105758l;

                    /* JADX INFO: renamed from: m */
                    int f105759m;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f105758l = obj;
                        this.f105759m |= Integer.MIN_VALUE;
                        return C143942.this.emit(null, this);
                    }
                }

                public C143942(FlowCollector flowCollector) {
                    this.f105757b = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i3 = anonymousClass1.f105759m;
                        if ((i3 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f105759m = i3 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.f105758l;
                    Object objF = IntrinsicsKt.m151432f();
                    int i4 = anonymousClass1.f105759m;
                    if (i4 == 0) {
                        ResultKt.m150695b(obj2);
                        FlowCollector flowCollector = this.f105757b;
                        if (((Boolean) obj).booleanValue()) {
                            anonymousClass1.f105759m = 1;
                            if (flowCollector.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i4 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m150695b(obj2);
                    }
                    return Unit.f175455a;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector flowCollector, Continuation continuation) {
                Object objCollect = mutableStateFlowM159308a.collect(new C143942(flowCollector), continuation);
                return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
            }
        });
        ironSourceVideoAds.m100113h(new Function0() { // from class: g0.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VideoAdsManager.m100120b(this.f162427b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final Unit m100120b(VideoAdsManager videoAdsManager) {
        if (!((Boolean) videoAdsManager._videoAvailable.getValue()).booleanValue()) {
            videoAdsManager._videoAvailable.setValue(Boolean.TRUE);
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Flow getVideoAvailable() {
        return this.videoAvailable;
    }

    /* JADX INFO: renamed from: d */
    public final void m100122d() {
        VideoAds.m100117c(this.ironSourceVideoAds, false, 1, null);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m100123e(boolean loadNew, Function0 callback) {
        Intrinsics.m151744j(callback, "callback");
        if (!this.ironSourceVideoAds.m100112g()) {
            VideoAds.m100117c(this.ironSourceVideoAds, false, 1, null);
            return false;
        }
        this.ironSourceVideoAds.m100114i(callback);
        if (loadNew) {
            this.ironSourceVideoAds.mo100110b(true);
        }
        return true;
    }
}
