package com.kursx.smartbook.p211db.table;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.table.BookStatisticsEntity", m151441f = "BookStatisticsEntity.kt", m151442l = {IronSourceConstants.SET_USER_ID}, m151443m = "getSpeed")
final class BookStatisticsEntity$getSpeed$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f108214l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f108215m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ BookStatisticsEntity f108216n;

    /* JADX INFO: renamed from: o */
    int f108217o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BookStatisticsEntity$getSpeed$1(BookStatisticsEntity bookStatisticsEntity, Continuation continuation) {
        super(continuation);
        this.f108216n = bookStatisticsEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f108215m = obj;
        this.f108217o |= Integer.MIN_VALUE;
        return this.f108216n.m101733l(null, this);
    }
}
