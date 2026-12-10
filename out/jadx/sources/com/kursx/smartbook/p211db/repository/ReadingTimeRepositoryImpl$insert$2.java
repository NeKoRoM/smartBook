package com.kursx.smartbook.p211db.repository;

import android.database.sqlite.SQLiteConstraintException;
import com.kursx.smartbook.database.dao.ReadingTimeDao;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.repository.ReadingTimeRepositoryImpl$insert$2", m151441f = "ReadingTimeRepositoryImpl.kt", m151442l = {61}, m151443m = "invokeSuspend")
final class ReadingTimeRepositoryImpl$insert$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {

    /* JADX INFO: renamed from: l */
    int f108064l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ ReadingTimeRepositoryImpl f108065m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f108066n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f108067o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ int f108068p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ int f108069q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ String f108070r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ boolean f108071s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReadingTimeRepositoryImpl$insert$2(ReadingTimeRepositoryImpl readingTimeRepositoryImpl, String str, String str2, int i3, int i4, String str3, boolean z2, Continuation continuation) {
        super(2, continuation);
        this.f108065m = readingTimeRepositoryImpl;
        this.f108066n = str;
        this.f108067o = str2;
        this.f108068p = i3;
        this.f108069q = i4;
        this.f108070r = str3;
        this.f108071s = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ReadingTimeRepositoryImpl$insert$2(this.f108065m, this.f108066n, this.f108067o, this.f108068p, this.f108069q, this.f108070r, this.f108071s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ReadingTimeRepositoryImpl$insert$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f108064l;
        boolean z2 = true;
        try {
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                ReadingTimeDao readingTimeDao = this.f108065m.readingTimeDao;
                String str = this.f108066n;
                String str2 = this.f108067o;
                int i4 = this.f108068p;
                int i5 = this.f108069q;
                String str3 = this.f108070r;
                boolean z3 = this.f108071s;
                this.f108064l = 1;
                if (readingTimeDao.mo101206p(str, str2, i4, i5, str3, z3, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
        } catch (SQLiteConstraintException unused) {
            z2 = false;
        }
        return Boxing.m151433a(z2);
    }
}
