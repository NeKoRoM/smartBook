package com.kursx.smartbook.p211db.repository;

import com.google.protobuf.DescriptorProtos;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.repository.BookStatisticsRepository", m151441f = "BookStatisticsRepository.kt", m151442l = {36, DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER}, m151443m = "getOrCreateStatisticsFor")
final class BookStatisticsRepository$getOrCreateStatisticsFor$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f107950l;

    /* JADX INFO: renamed from: m */
    Object f107951m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f107952n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ BookStatisticsRepository f107953o;

    /* JADX INFO: renamed from: p */
    int f107954p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BookStatisticsRepository$getOrCreateStatisticsFor$1(BookStatisticsRepository bookStatisticsRepository, Continuation continuation) {
        super(continuation);
        this.f107953o = bookStatisticsRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f107952n = obj;
        this.f107954p |= Integer.MIN_VALUE;
        return this.f107953o.m101557j(null, this);
    }
}
