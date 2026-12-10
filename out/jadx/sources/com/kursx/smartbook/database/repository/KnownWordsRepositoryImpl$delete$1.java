package com.kursx.smartbook.database.repository;

import com.kursx.smartbook.database.dao.KnownWordsDao;
import com.kursx.smartbook.entities.Direction;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.util.HashSet;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.repository.KnownWordsRepositoryImpl$delete$1", m151441f = "KnownWordsRepository.kt", m151442l = {127, TsExtractor.TS_STREAM_TYPE_HDMV_DTS}, m151443m = "invokeSuspend")
final class KnownWordsRepositoryImpl$delete$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f107533l;

    /* JADX INFO: renamed from: m */
    int f107534m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f107535n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ KnownWordsRepositoryImpl f107536o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Direction f107537p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KnownWordsRepositoryImpl$delete$1(String str, KnownWordsRepositoryImpl knownWordsRepositoryImpl, Direction direction, Continuation continuation) {
        super(2, continuation);
        this.f107535n = str;
        this.f107536o = knownWordsRepositoryImpl;
        this.f107537p = direction;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new KnownWordsRepositoryImpl$delete$1(this.f107535n, this.f107536o, this.f107537p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((KnownWordsRepositoryImpl$delete$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String lowerCase;
        MutableSharedFlow mutableSharedFlow;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f107534m;
        if (i3 != 0) {
            if (i3 == 1) {
                lowerCase = (String) this.f107533l;
                ResultKt.m150695b(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        lowerCase = this.f107535n.toLowerCase(Locale.ROOT);
        Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
        KnownWordsDao knownWordsDao = this.f107536o.dao;
        Direction direction = this.f107537p;
        this.f107533l = lowerCase;
        this.f107534m = 1;
        if (knownWordsDao.mo101171j(lowerCase, direction, this) == objF) {
            return objF;
        }
        HashSet hashSet = (HashSet) this.f107536o.map.get(this.f107537p);
        if (hashSet != null) {
            Boxing.m151433a(hashSet.remove(lowerCase));
        }
        if (this.f107536o.m101306r() && (mutableSharedFlow = (MutableSharedFlow) this.f107536o.dataChangedFlow.get(this.f107537p)) != null) {
            this.f107533l = null;
            this.f107534m = 2;
            if (mutableSharedFlow.emit(lowerCase, this) == objF) {
                return objF;
            }
        }
        return Unit.f175455a;
    }
}
