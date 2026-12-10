package com.yandex.div.internal.viewpool.optimization;

import android.util.Log;
import com.json.mediationsdk.metadata.C13781a;
import com.yandex.div.internal.KLog;
import com.yandex.div.internal.viewpool.ViewPreCreationProfile;
import com.yandex.div.logging.Severity;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "Lcom/yandex/div/internal/viewpool/ViewPreCreationProfile;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "com.yandex.div.internal.viewpool.optimization.ViewPreCreationProfileRepository$get$2", m151441f = "ViewPreCreationProfileRepository.kt", m151442l = {33}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class ViewPreCreationProfileRepository$get$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ViewPreCreationProfile>, Object> {

    /* JADX INFO: renamed from: l */
    int f135830l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f135831m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ViewPreCreationProfileRepository f135832n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f135833o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ViewPreCreationProfileRepository$get$2(ViewPreCreationProfileRepository viewPreCreationProfileRepository, String str, Continuation continuation) {
        super(2, continuation);
        this.f135832n = viewPreCreationProfileRepository;
        this.f135833o = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ViewPreCreationProfileRepository$get$2 viewPreCreationProfileRepository$get$2 = new ViewPreCreationProfileRepository$get$2(this.f135832n, this.f135833o, continuation);
        viewPreCreationProfileRepository$get$2.f135831m = obj;
        return viewPreCreationProfileRepository$get$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ViewPreCreationProfileRepository$get$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM150685b;
        Object objM159069A;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f135830l;
        try {
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                ViewPreCreationProfileRepository viewPreCreationProfileRepository = this.f135832n;
                String str = this.f135833o;
                Result.Companion companion = Result.INSTANCE;
                Flow data = ViewPreCreationProfileRepository.f135820c.m123675a(viewPreCreationProfileRepository.context, str).getData();
                this.f135830l = 1;
                objM159069A = FlowKt.m159069A(data, this);
                if (objM159069A == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
                objM159069A = obj;
            }
            objM150685b = Result.m150685b((ViewPreCreationProfile) objM159069A);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        Throwable thM150688e = Result.m150688e(objM150685b);
        if (thM150688e != null && KLog.f135483a.m123249a(Severity.ERROR)) {
            Log.e("OptimizedViewPreCreationProfileRepository", "", thM150688e);
        }
        if (Result.m150690g(objM150685b)) {
            objM150685b = null;
        }
        ViewPreCreationProfile viewPreCreationProfile = (ViewPreCreationProfile) objM150685b;
        if (viewPreCreationProfile != null) {
            return viewPreCreationProfile;
        }
        ViewPreCreationProfile viewPreCreationProfile2 = this.f135832n.defaultProfile;
        return viewPreCreationProfile2.m123626a((262142 & 1) != 0 ? viewPreCreationProfile2.id : this.f135833o, (262142 & 2) != 0 ? viewPreCreationProfile2.text : null, (262142 & 4) != 0 ? viewPreCreationProfile2.image : null, (262142 & 8) != 0 ? viewPreCreationProfile2.gifImage : null, (262142 & 16) != 0 ? viewPreCreationProfile2.overlapContainer : null, (262142 & 32) != 0 ? viewPreCreationProfile2.linearContainer : null, (262142 & 64) != 0 ? viewPreCreationProfile2.wrapContainer : null, (262142 & 128) != 0 ? viewPreCreationProfile2.grid : null, (262142 & 256) != 0 ? viewPreCreationProfile2.gallery : null, (262142 & 512) != 0 ? viewPreCreationProfile2.pager : null, (262142 & 1024) != 0 ? viewPreCreationProfile2.tab : null, (262142 & C13781a.f101803n) != 0 ? viewPreCreationProfile2.state : null, (262142 & 4096) != 0 ? viewPreCreationProfile2.custom : null, (262142 & Segment.SIZE) != 0 ? viewPreCreationProfile2.indicator : null, (262142 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? viewPreCreationProfile2.slider : null, (262142 & 32768) != 0 ? viewPreCreationProfile2.input : null, (262142 & 65536) != 0 ? viewPreCreationProfile2.select : null, (262142 & 131072) != 0 ? viewPreCreationProfile2.video : null);
    }
}
