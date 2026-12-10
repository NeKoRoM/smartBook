package com.kursx.smartbook.p211db.repository;

import com.json.mediationsdk.utils.IronSourceConstants;
import com.kursx.smartbook.database.dao.DividingDao;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.p211db.table.DividingEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.repository.DividingRepository$delete$2", m151441f = "DividingRepository.kt", m151442l = {IronSourceConstants.SET_META_DATA_AFTER_INIT}, m151443m = "invokeSuspend")
final class DividingRepository$delete$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f107979l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DividingRepository f107980m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ BookEntity f107981n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DividingRepository$delete$2(DividingRepository dividingRepository, BookEntity bookEntity, Continuation continuation) {
        super(2, continuation);
        this.f107980m = dividingRepository;
        this.f107981n = bookEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DividingRepository$delete$2(this.f107980m, this.f107981n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DividingRepository$delete$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f107979l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            DividingDao dividingDao = this.f107980m.dao;
            int id = this.f107981n.getId();
            int value = DividingEntity.Type.Paragraphs.getValue();
            this.f107979l = 1;
            if (dividingDao.mo101154e(id, value, this) == objF) {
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
