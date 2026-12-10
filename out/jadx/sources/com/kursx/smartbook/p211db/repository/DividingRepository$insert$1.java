package com.kursx.smartbook.p211db.repository;

import com.kursx.smartbook.database.dao.DividingDao;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.p211db.table.Bookmark;
import com.kursx.smartbook.p211db.table.DividingEntity;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.repository.DividingRepository$insert$1", m151441f = "DividingRepository.kt", m151442l = {33}, m151443m = "invokeSuspend")
final class DividingRepository$insert$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f107990l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DividingRepository f107991m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ BookEntity f107992n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Bookmark f107993o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ List f107994p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DividingRepository$insert$1(DividingRepository dividingRepository, BookEntity bookEntity, Bookmark bookmark, List list, Continuation continuation) {
        super(2, continuation);
        this.f107991m = dividingRepository;
        this.f107992n = bookEntity;
        this.f107993o = bookmark;
        this.f107994p = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DividingRepository$insert$1(this.f107991m, this.f107992n, this.f107993o, this.f107994p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DividingRepository$insert$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f107990l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            DividingDao dividingDao = this.f107991m.dao;
            int id = this.f107992n.getId();
            String chapterPath = this.f107993o.getChapterPath();
            String strE0 = CollectionsKt.m151091E0(this.f107994p, StringUtils.COMMA, null, null, 0, null, null, 62, null);
            int value = DividingEntity.Type.Paragraphs.getValue();
            this.f107990l = 1;
            if (dividingDao.mo101151b(id, chapterPath, strE0, value, this) == objF) {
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
