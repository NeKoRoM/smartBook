package com.kursx.smartbook.settings.advanced;

import com.json.mediationsdk.utils.IronSourceConstants;
import com.kursx.smartbook.shared.LoggerKt;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\u0010\u0000\u001a\u00020\u00012\u001c\u0010\u0002\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003H\n"}, m150671d2 = {"<anonymous>", "", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.settings.advanced.ImportBackupInteractor$importDB$2$process$1", m151441f = "ImportBackupInteractor.kt", m151442l = {IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN}, m151443m = "invokeSuspend")
final class ImportBackupInteractor$importDB$2$process$1 extends SuspendLambda implements Function2<Function1<? super Continuation<? super String>, ? extends Object>, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: l */
    int f115873l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f115874m;

    ImportBackupInteractor$importDB$2$process$1(Continuation continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ImportBackupInteractor$importDB$2$process$1 importBackupInteractor$importDB$2$process$1 = new ImportBackupInteractor$importDB$2$process$1(continuation);
        importBackupInteractor$importDB$2$process$1.f115874m = obj;
        return importBackupInteractor$importDB$2$process$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Function1 function1, Continuation continuation) {
        return ((ImportBackupInteractor$importDB$2$process$1) create(function1, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f115873l;
        try {
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                Function1 function1 = (Function1) this.f115874m;
                this.f115873l = 1;
                obj = function1.invoke(this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return (String) obj;
        } catch (Throwable th) {
            LoggerKt.m108356c(th, null, 2, null);
            String message = th.getMessage();
            return message == null ? ExceptionsKt.m150663b(th) : message;
        }
    }
}
