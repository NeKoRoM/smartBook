package com.kursx.smartbook.shared;

import com.google.android.gms.ads.mediation.MediationConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0000*\u0004\b\u0001\u0010\u00022\u00020\u0003J\u001e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u00052\u0006\u0010\u0004\u001a\u00028\u0000H\u0086B¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\u00028\u00012\u0006\u0010\u0004\u001a\u00028\u0000H¤@¢\u0006\u0004\b\b\u0010\u0007R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\n¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/shared/UseCase;", "P", "R", "", MediationConfiguration.CUSTOM_EVENT_SERVER_PARAMETER_FIELD, "Lcom/kursx/smartbook/shared/Result;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lkotlinx/coroutines/CoroutineDispatcher;", "Lkotlinx/coroutines/CoroutineDispatcher;", "coroutineDispatcher", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public abstract class UseCase<P, R> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final CoroutineDispatcher coroutineDispatcher;

    /* JADX INFO: renamed from: a */
    protected abstract Object m108574a(Object obj, Continuation continuation);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m108575b(Object obj, Continuation continuation) {
        UseCase$invoke$1 useCase$invoke$1;
        if (continuation instanceof UseCase$invoke$1) {
            useCase$invoke$1 = (UseCase$invoke$1) continuation;
            int i3 = useCase$invoke$1.f118033n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                useCase$invoke$1.f118033n = i3 - Integer.MIN_VALUE;
            } else {
                useCase$invoke$1 = new UseCase$invoke$1(this, continuation);
            }
        } else {
            useCase$invoke$1 = new UseCase$invoke$1(this, continuation);
        }
        Object objM108574a = useCase$invoke$1.f118031l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = useCase$invoke$1.f118033n;
        try {
            if (i4 != 0) {
                if (i4 == 1) {
                    kotlin.ResultKt.m150695b(objM108574a);
                    return (Result.Success) objM108574a;
                }
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.ResultKt.m150695b(objM108574a);
                return new Result.Success(objM108574a);
            }
            kotlin.ResultKt.m150695b(objM108574a);
            CoroutineDispatcher coroutineDispatcher = this.coroutineDispatcher;
            if (coroutineDispatcher == null) {
                useCase$invoke$1.f118033n = 2;
                objM108574a = m108574a(obj, useCase$invoke$1);
                if (objM108574a == objF) {
                    return objF;
                }
                return new Result.Success(objM108574a);
            }
            UseCase$invoke$2 useCase$invoke$2 = new UseCase$invoke$2(this, obj, null);
            useCase$invoke$1.f118033n = 1;
            objM108574a = BuildersKt.m158288g(coroutineDispatcher, useCase$invoke$2, useCase$invoke$1);
            if (objM108574a == objF) {
                return objF;
            }
            return (Result.Success) objM108574a;
        } catch (Throwable th) {
            return new Result.Error(th);
        }
    }
}
