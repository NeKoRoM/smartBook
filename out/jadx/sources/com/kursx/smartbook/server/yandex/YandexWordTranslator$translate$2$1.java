package com.kursx.smartbook.server.yandex;

import com.json.mediationsdk.utils.IronSourceConstants;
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

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.server.yandex.YandexWordTranslator$translate$2$1", m151441f = "YandexWordTranslator.kt", m151442l = {IronSourceConstants.REGISTER_TRIGGER_SUCCESS}, m151443m = "invokeSuspend")
final class YandexWordTranslator$translate$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f115194l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ YandexWordTranslator f115195m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ServerTranslation f115196n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Direction f115197o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    YandexWordTranslator$translate$2$1(YandexWordTranslator yandexWordTranslator, ServerTranslation serverTranslation, Direction direction, Continuation continuation) {
        super(2, continuation);
        this.f115195m = yandexWordTranslator;
        this.f115196n = serverTranslation;
        this.f115197o = direction;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new YandexWordTranslator$translate$2$1(this.f115195m, this.f115196n, this.f115197o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((YandexWordTranslator$translate$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f115194l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            OfflineTranslationRepository offlineTranslationRepository = this.f115195m.offlineTranslationRepository;
            ServerTranslation serverTranslation = this.f115196n;
            Direction direction = this.f115197o;
            this.f115194l = 1;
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
