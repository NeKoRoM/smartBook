package com.kursx.smartbook.server.oxford;

import com.kursx.smartbook.database.repository.OfflineTranslationRepository;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.server.ServerTranslation;
import com.kursx.smartbook.server.exception.RepositoryExtensionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.server.oxford.OxfordTranslator$translate$2", m151441f = "OxfordTranslator.kt", m151442l = {75}, m151443m = "invokeSuspend")
final class OxfordTranslator$translate$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f114904l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ OxfordTranslator f114905m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ServerTranslation f114906n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Direction f114907o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OxfordTranslator$translate$2(OxfordTranslator oxfordTranslator, ServerTranslation serverTranslation, Direction direction, Continuation continuation) {
        super(2, continuation);
        this.f114905m = oxfordTranslator;
        this.f114906n = serverTranslation;
        this.f114907o = direction;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OxfordTranslator$translate$2(this.f114905m, this.f114906n, this.f114907o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((OxfordTranslator$translate$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f114904l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            OfflineTranslationRepository offlineTranslationRepository = this.f114905m.translationRepository;
            ServerTranslation serverTranslation = this.f114906n;
            Direction direction = this.f114907o;
            this.f114904l = 1;
            if (RepositoryExtensionsKt.m106301b(offlineTranslationRepository, serverTranslation, direction, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
