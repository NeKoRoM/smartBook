package com.kursx.smartbook.settings.translators.comparing;

import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.server.api.TranslationApi;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.settings.translators.comparing.ComparingViewModel$saveResults$1", m151441f = "ComparingViewModel.kt", m151442l = {149}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class ComparingViewModel$saveResults$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f116742l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f116743m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ComparingViewModel f116744n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ int f116745o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Collection f116746p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ComparingViewModel$saveResults$1(ComparingViewModel comparingViewModel, int i3, Collection collection, Continuation continuation) {
        super(2, continuation);
        this.f116744n = comparingViewModel;
        this.f116745o = i3;
        this.f116746p = collection;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ComparingViewModel$saveResults$1 comparingViewModel$saveResults$1 = new ComparingViewModel$saveResults$1(this.f116744n, this.f116745o, this.f116746p, continuation);
        comparingViewModel$saveResults$1.f116743m = obj;
        return comparingViewModel$saveResults$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ComparingViewModel$saveResults$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f116742l;
        try {
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                ComparingViewModel comparingViewModel = this.f116744n;
                int i4 = this.f116745o;
                Collection collection = this.f116746p;
                Result.Companion companion = Result.INSTANCE;
                TranslationApi api = comparingViewModel.getApi();
                String str = (String) comparingViewModel.getLanguage().getValue();
                String strM104959v = comparingViewModel.prefs.m104959v();
                Collection collection2 = collection;
                ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(collection2, 10));
                Iterator it = collection2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Translator) it.next()).getId());
                }
                this.f116742l = 1;
                if (api.m106231k(str, strM104959v, i4, arrayList, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            Result.m150685b(Unit.f175455a);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m150685b(ResultKt.m150694a(th));
        }
        return Unit.f175455a;
    }
}
