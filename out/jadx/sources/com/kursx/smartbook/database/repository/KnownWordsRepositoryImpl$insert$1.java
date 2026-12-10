package com.kursx.smartbook.database.repository;

import com.json.InterfaceC13347c3;
import com.kursx.smartbook.database.dao.KnownWordsDao;
import com.kursx.smartbook.entities.Direction;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.repository.KnownWordsRepositoryImpl$insert$1", m151441f = "KnownWordsRepository.kt", m151442l = {107, InterfaceC13347c3.d.b.INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class KnownWordsRepositoryImpl$insert$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f107542l;

    /* JADX INFO: renamed from: m */
    int f107543m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f107544n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ KnownWordsRepositoryImpl f107545o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Direction f107546p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KnownWordsRepositoryImpl$insert$1(String str, KnownWordsRepositoryImpl knownWordsRepositoryImpl, Direction direction, Continuation continuation) {
        super(2, continuation);
        this.f107544n = str;
        this.f107545o = knownWordsRepositoryImpl;
        this.f107546p = direction;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new KnownWordsRepositoryImpl$insert$1(this.f107544n, this.f107545o, this.f107546p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((KnownWordsRepositoryImpl$insert$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String lowerCase;
        MutableSharedFlow mutableSharedFlow;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f107543m;
        if (i3 != 0) {
            if (i3 == 1) {
                lowerCase = (String) this.f107542l;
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
        lowerCase = this.f107544n.toLowerCase(Locale.ROOT);
        Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
        KnownWordsDao knownWordsDao = this.f107545o.dao;
        Direction direction = this.f107546p;
        this.f107542l = lowerCase;
        this.f107543m = 1;
        if (knownWordsDao.mo101168g(lowerCase, direction, this) == objF) {
            return objF;
        }
        HashMap map = this.f107545o.map;
        Direction direction2 = this.f107546p;
        Object hashSet = map.get(direction2);
        if (hashSet == null) {
            hashSet = new HashSet();
            map.put(direction2, hashSet);
        }
        ((HashSet) hashSet).add(lowerCase);
        if (this.f107545o.m101306r() && (mutableSharedFlow = (MutableSharedFlow) this.f107545o.dataChangedFlow.get(this.f107546p)) != null) {
            this.f107542l = null;
            this.f107543m = 2;
            if (mutableSharedFlow.emit(lowerCase, this) == objF) {
                return objF;
            }
        }
        return Unit.f175455a;
    }
}
