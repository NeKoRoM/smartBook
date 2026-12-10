package com.kursx.smartbook.known.words.add;

import com.json.C13864o6;
import com.kursx.smartbook.common.StringExtensions_androidKt;
import com.kursx.smartbook.entities.Direction;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.known.words.add.AddKnownWordsExecutor$importWords$1", m151441f = "AddKnownWordsExecutor.kt", m151442l = {C13864o6.f102389f}, m151443m = "invokeSuspend")
final class AddKnownWordsExecutor$importWords$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f110714l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Direction f110715m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f110716n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ AddKnownWordsExecutor f110717o;

    /* JADX INFO: renamed from: com.kursx.smartbook.known.words.add.AddKnownWordsExecutor$importWords$1$2 */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.known.words.add.AddKnownWordsExecutor$importWords$1$2", m151441f = "AddKnownWordsExecutor.kt", m151442l = {}, m151443m = "invokeSuspend")
    static final class C148972 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f110722l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ AddKnownWordsExecutor f110723m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ Direction f110724n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C148972(AddKnownWordsExecutor addKnownWordsExecutor, Direction direction, Continuation continuation) {
            super(2, continuation);
            this.f110723m = addKnownWordsExecutor;
            this.f110724n = direction;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C148972(this.f110723m, this.f110724n, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C148972) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.m151432f();
            if (this.f110722l != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            this.f110723m.m55285f(new AddKnownWordsStore.Label.RefreshWords(this.f110724n));
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AddKnownWordsExecutor$importWords$1(Direction direction, String str, AddKnownWordsExecutor addKnownWordsExecutor, Continuation continuation) {
        super(2, continuation);
        this.f110715m = direction;
        this.f110716n = str;
        this.f110717o = addKnownWordsExecutor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final Unit m103738i(AddKnownWordsExecutor addKnownWordsExecutor, Direction direction, String str) {
        if (StringExtensions_androidKt.m101054a(str)) {
            BuildersKt__BuildersKt.m158290b(null, new AddKnownWordsExecutor$importWords$1$1$1(addKnownWordsExecutor, str, direction, null), 1, null);
        }
        return Unit.f175455a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AddKnownWordsExecutor$importWords$1(this.f110715m, this.f110716n, this.f110717o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((AddKnownWordsExecutor$importWords$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f110714l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            String from = this.f110715m.getFrom();
            String str = this.f110716n;
            final AddKnownWordsExecutor addKnownWordsExecutor = this.f110717o;
            final Direction direction = this.f110715m;
            StringExtensions_androidKt.m101056c(from, str, new Function1() { // from class: com.kursx.smartbook.known.words.add.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return AddKnownWordsExecutor$importWords$1.m103738i(addKnownWordsExecutor, direction, (String) obj2);
                }
            });
            MainCoroutineDispatcher mainCoroutineDispatcherM158455c = Dispatchers.m158455c();
            C148972 c148972 = new C148972(this.f110717o, this.f110715m, null);
            this.f110714l = 1;
            if (BuildersKt.m158288g(mainCoroutineDispatcherM158455c, c148972, this) == objF) {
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
