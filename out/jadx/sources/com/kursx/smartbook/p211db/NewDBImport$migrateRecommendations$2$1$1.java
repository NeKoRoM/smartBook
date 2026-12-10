package com.kursx.smartbook.p211db;

import android.database.Cursor;
import com.kursx.smartbook.p211db.repository.RecommendationsRepository;
import com.kursx.smartbook.p211db.table.RecommendationEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Landroid/database/Cursor;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.NewDBImport$migrateRecommendations$2$1$1", m151441f = "NewDBImport.kt", m151442l = {143}, m151443m = "invokeSuspend")
final class NewDBImport$migrateRecommendations$2$1$1 extends SuspendLambda implements Function2<Cursor, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f107716l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f107717m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ int f107718n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ int f107719o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ NewDBImport f107720p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ int f107721q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NewDBImport$migrateRecommendations$2$1$1(int i3, int i4, NewDBImport newDBImport, int i5, Continuation continuation) {
        super(2, continuation);
        this.f107718n = i3;
        this.f107719o = i4;
        this.f107720p = newDBImport;
        this.f107721q = i5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NewDBImport$migrateRecommendations$2$1$1 newDBImport$migrateRecommendations$2$1$1 = new NewDBImport$migrateRecommendations$2$1$1(this.f107718n, this.f107719o, this.f107720p, this.f107721q, continuation);
        newDBImport$migrateRecommendations$2$1$1.f107717m = obj;
        return newDBImport$migrateRecommendations$2$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Cursor cursor, Continuation continuation) {
        return ((NewDBImport$migrateRecommendations$2$1$1) create(cursor, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f107716l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Cursor cursor = (Cursor) this.f107717m;
            String string = cursor.getString(this.f107718n);
            String string2 = cursor.getString(this.f107719o);
            RecommendationsRepository recommendationsRepository = this.f107720p.recommendationsRepository;
            Intrinsics.m151741g(string);
            Intrinsics.m151741g(string2);
            RecommendationEntity recommendationEntity = new RecommendationEntity(string, string2, cursor.getInt(this.f107721q));
            this.f107716l = 1;
            if (recommendationsRepository.mo101623g(recommendationEntity, this) == objF) {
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
