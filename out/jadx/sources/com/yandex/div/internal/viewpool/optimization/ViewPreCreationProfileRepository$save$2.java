package com.yandex.div.internal.viewpool.optimization;

import android.content.Context;
import android.util.Log;
import androidx.content.core.DataStore;
import com.google.protobuf.DescriptorProtos;
import com.yandex.div.internal.KLog;
import com.yandex.div.internal.viewpool.ViewPreCreationProfile;
import com.yandex.div.logging.Severity;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "com.yandex.div.internal.viewpool.optimization.ViewPreCreationProfileRepository$save$2", m151441f = "ViewPreCreationProfileRepository.kt", m151442l = {DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class ViewPreCreationProfileRepository$save$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {

    /* JADX INFO: renamed from: l */
    int f135834l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f135835m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ViewPreCreationProfileRepository f135836n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ViewPreCreationProfile f135837o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ViewPreCreationProfileRepository$save$2(ViewPreCreationProfileRepository viewPreCreationProfileRepository, ViewPreCreationProfile viewPreCreationProfile, Continuation continuation) {
        super(2, continuation);
        this.f135836n = viewPreCreationProfileRepository;
        this.f135837o = viewPreCreationProfile;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ViewPreCreationProfileRepository$save$2 viewPreCreationProfileRepository$save$2 = new ViewPreCreationProfileRepository$save$2(this.f135836n, this.f135837o, continuation);
        viewPreCreationProfileRepository$save$2.f135835m = obj;
        return viewPreCreationProfileRepository$save$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ViewPreCreationProfileRepository$save$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM150685b;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f135834l;
        try {
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                ViewPreCreationProfileRepository viewPreCreationProfileRepository = this.f135836n;
                ViewPreCreationProfile viewPreCreationProfile = this.f135837o;
                Result.Companion companion = Result.INSTANCE;
                ViewPreCreationProfileRepository.Companion companion2 = ViewPreCreationProfileRepository.f135820c;
                Context context = viewPreCreationProfileRepository.context;
                String id = viewPreCreationProfile.getId();
                Intrinsics.m151741g(id);
                DataStore dataStoreM123675a = companion2.m123675a(context, id);
                ViewPreCreationProfileRepository$save$2$1$1 viewPreCreationProfileRepository$save$2$1$1 = new ViewPreCreationProfileRepository$save$2$1$1(viewPreCreationProfile, null);
                this.f135834l = 1;
                obj = dataStoreM123675a.mo28963a(viewPreCreationProfileRepository$save$2$1$1, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            objM150685b = Result.m150685b((ViewPreCreationProfile) obj);
        } catch (Throwable th) {
            Result.Companion companion3 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        Throwable thM150688e = Result.m150688e(objM150685b);
        if (thM150688e != null && KLog.f135483a.m123249a(Severity.ERROR)) {
            Log.e("OptimizedViewPreCreationProfileRepository", "", thM150688e);
        }
        return Boxing.m151433a(Result.m150691i(objM150685b));
    }
}
