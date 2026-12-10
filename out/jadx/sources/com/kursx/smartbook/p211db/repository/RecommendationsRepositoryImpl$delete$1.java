package com.kursx.smartbook.p211db.repository;

import com.kursx.smartbook.database.dao.RecommendationsDao;
import java.util.HashSet;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.repository.RecommendationsRepositoryImpl$delete$1", m151441f = "RecommendationsRepository.kt", m151442l = {148, 151}, m151443m = "invokeSuspend")
final class RecommendationsRepositoryImpl$delete$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f108107l;

    /* JADX INFO: renamed from: m */
    int f108108m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f108109n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ RecommendationsRepositoryImpl f108110o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ String f108111p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecommendationsRepositoryImpl$delete$1(String str, RecommendationsRepositoryImpl recommendationsRepositoryImpl, String str2, Continuation continuation) {
        super(2, continuation);
        this.f108109n = str;
        this.f108110o = recommendationsRepositoryImpl;
        this.f108111p = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new RecommendationsRepositoryImpl$delete$1(this.f108109n, this.f108110o, this.f108111p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((RecommendationsRepositoryImpl$delete$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String lowerCase;
        MutableSharedFlow mutableSharedFlow;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f108108m;
        if (i3 != 0) {
            if (i3 == 1) {
                lowerCase = (String) this.f108107l;
                ResultKt.m150695b(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        lowerCase = this.f108109n.toLowerCase(Locale.ROOT);
        Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
        RecommendationsDao recommendationsDao = this.f108110o.dao;
        String str = this.f108111p;
        this.f108107l = lowerCase;
        this.f108108m = 1;
        if (recommendationsDao.mo101209b(lowerCase, str, this) == objF) {
            return objF;
        }
        HashSet hashSet = (HashSet) this.f108110o.map.get(this.f108111p);
        if (hashSet != null) {
            Boxing.m151433a(hashSet.remove(lowerCase));
        }
        if (this.f108110o.m101637s() && (mutableSharedFlow = (MutableSharedFlow) this.f108110o.dataChangedFlow.get(this.f108111p)) != null) {
            this.f108107l = null;
            this.f108108m = 2;
            if (mutableSharedFlow.emit(lowerCase, this) == objF) {
                return objF;
            }
        }
        return Unit.f175455a;
    }
}
