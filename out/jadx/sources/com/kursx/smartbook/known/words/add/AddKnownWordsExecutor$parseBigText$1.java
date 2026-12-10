package com.kursx.smartbook.known.words.add;

import com.kursx.smartbook.common.StringExtensions_androidKt;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.known.words.add.AddKnownWordsExecutor$parseBigText$1", m151441f = "AddKnownWordsExecutor.kt", m151442l = {44}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class AddKnownWordsExecutor$parseBigText$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f110725l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ String f110726m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f110727n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ AddKnownWordsExecutor f110728o;

    /* JADX INFO: renamed from: com.kursx.smartbook.known.words.add.AddKnownWordsExecutor$parseBigText$1$2 */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.known.words.add.AddKnownWordsExecutor$parseBigText$1$2", m151441f = "AddKnownWordsExecutor.kt", m151442l = {}, m151443m = "invokeSuspend")
    static final class C148982 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f110729l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ AddKnownWordsExecutor f110730m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ String f110731n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C148982(AddKnownWordsExecutor addKnownWordsExecutor, String str, Continuation continuation) {
            super(2, continuation);
            this.f110730m = addKnownWordsExecutor;
            this.f110731n = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C148982(this.f110730m, this.f110731n, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C148982) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.m151432f();
            if (this.f110729l != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            this.f110730m.m55283d(new AddKnownWordsStore.Message.ShowText(this.f110731n));
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AddKnownWordsExecutor$parseBigText$1(String str, String str2, AddKnownWordsExecutor addKnownWordsExecutor, Continuation continuation) {
        super(2, continuation);
        this.f110726m = str;
        this.f110727n = str2;
        this.f110728o = addKnownWordsExecutor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final Unit m103741k(HashMap map, String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
        if (StringExtensions_androidKt.m101054a(lowerCase)) {
            Object obj = map.get(lowerCase);
            if (obj == null) {
                obj = 0;
            }
            map.put(lowerCase, Integer.valueOf(((Number) obj).intValue() + 1));
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final CharSequence m103742o(Map.Entry entry) {
        Object key = entry.getKey();
        Intrinsics.m151743i(key, "<get-key>(...)");
        return (CharSequence) key;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AddKnownWordsExecutor$parseBigText$1(this.f110726m, this.f110727n, this.f110728o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((AddKnownWordsExecutor$parseBigText$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f110725l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final HashMap map = new HashMap();
            StringExtensions_androidKt.m101056c(this.f110726m, this.f110727n, new Function1() { // from class: com.kursx.smartbook.known.words.add.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return AddKnownWordsExecutor$parseBigText$1.m103741k(map, (String) obj2);
                }
            });
            Set setEntrySet = map.entrySet();
            Intrinsics.m151743i(setEntrySet, "<get-entries>(...)");
            String strE0 = CollectionsKt.m151091E0(CollectionsKt.m151116d1(setEntrySet, new Comparator() { // from class: com.kursx.smartbook.known.words.add.AddKnownWordsExecutor$parseBigText$1$invokeSuspend$$inlined$sortedByDescending$1
                @Override // java.util.Comparator
                public final int compare(Object obj2, Object obj3) {
                    return ComparisonsKt.m151394d((Integer) ((Map.Entry) obj3).getValue(), (Integer) ((Map.Entry) obj2).getValue());
                }
            }), ", ", null, null, 0, null, new Function1() { // from class: com.kursx.smartbook.known.words.add.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return AddKnownWordsExecutor$parseBigText$1.m103742o((Map.Entry) obj2);
                }
            }, 30, null);
            MainCoroutineDispatcher mainCoroutineDispatcherM158455c = Dispatchers.m158455c();
            C148982 c148982 = new C148982(this.f110728o, strE0, null);
            this.f110725l = 1;
            if (BuildersKt.m158288g(mainCoroutineDispatcherM158455c, c148982, this) == objF) {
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
