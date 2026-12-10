package com.kursx.smartbook.chapters.statistics.word;

import androidx.p504lifecycle.LifecycleCoroutineScope;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.RecyclerView;
import com.kursx.smartbook.cards.WordCardManagerButtonControllerImpl;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.routing.Router;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$initAdapter$1", m151441f = "WordStatisticsDialog.kt", m151442l = {}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class WordStatisticsDialog$initAdapter$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f106971l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordStatisticsDialog f106972m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordStatisticsDialog$initAdapter$1(WordStatisticsDialog wordStatisticsDialog, Continuation continuation) {
        super(2, continuation);
        this.f106972m = wordStatisticsDialog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final Unit m100971k(List list, WordStatisticsDialog wordStatisticsDialog, int i3) {
        list.get(i3);
        Router routerM100959A0 = wordStatisticsDialog.m100959A0();
        String string = wordStatisticsDialog.getString(R.string.f117536I4);
        Intrinsics.m151743i(string, "getString(...)");
        Router.DefaultImpls.m108933b(routerM100959A0, string, null, 2, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final Unit m100972o(List list, WordStatisticsDialog wordStatisticsDialog, int i3) {
        WordItem wordItem = (WordItem) list.get(i3);
        LifecycleOwner viewLifecycleOwner = wordStatisticsDialog.getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(viewLifecycleOwner), null, null, new WordStatisticsDialog$initAdapter$1$3$1(wordStatisticsDialog, wordItem, list, i3, null), 3, null);
        return Unit.f175455a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WordStatisticsDialog$initAdapter$1(this.f106972m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((WordStatisticsDialog$initAdapter$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f106971l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        List list = this.f106972m.items;
        if (!this.f106972m.m100958v0().f106839o.isChecked()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (!((WordItem) obj2).getKnown()) {
                    arrayList.add(obj2);
                }
            }
            list = arrayList;
        }
        final List listR1 = CollectionsKt.m151143r1(list);
        WordStatisticsDialog wordStatisticsDialog = this.f106972m;
        LifecycleOwner viewLifecycleOwner = wordStatisticsDialog.getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        LifecycleCoroutineScope lifecycleCoroutineScopeM31350a = LifecycleOwnerKt.m31350a(viewLifecycleOwner);
        Object obj3 = this.f106972m.m100960B0().get();
        WordStatisticsDialog wordStatisticsDialog2 = this.f106972m;
        WordCardManagerButtonControllerImpl wordCardManagerButtonControllerImpl = (WordCardManagerButtonControllerImpl) obj3;
        BookEntity bookEntity = wordStatisticsDialog2.bookEntity;
        if (bookEntity == null) {
            Intrinsics.m151734B("bookEntity");
            bookEntity = null;
        }
        String language = bookEntity.getLanguage();
        BookEntity bookEntity2 = wordStatisticsDialog2.bookEntity;
        if (bookEntity2 == null) {
            Intrinsics.m151734B("bookEntity");
            bookEntity2 = null;
        }
        String string = wordStatisticsDialog2.getString(R.string.f117907x2);
        Intrinsics.m151743i(string, "getString(...)");
        wordCardManagerButtonControllerImpl.mo100633b(language, bookEntity2.m101709n(string), null);
        Unit unit = Unit.f175455a;
        Intrinsics.m151743i(obj3, "apply(...)");
        Router routerM100959A0 = this.f106972m.m100959A0();
        PurchasesChecker purchasesCheckerM100962d = this.f106972m.m100962d();
        final WordStatisticsDialog wordStatisticsDialog3 = this.f106972m;
        Function1 function1 = new Function1() { // from class: com.kursx.smartbook.chapters.statistics.word.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj4) {
                return WordStatisticsDialog$initAdapter$1.m100971k(listR1, wordStatisticsDialog3, ((Integer) obj4).intValue());
            }
        };
        final WordStatisticsDialog wordStatisticsDialog4 = this.f106972m;
        wordStatisticsDialog.m100961L0(new WordStatisticAdapter(lifecycleCoroutineScopeM31350a, wordCardManagerButtonControllerImpl, routerM100959A0, purchasesCheckerM100962d, listR1, function1, new Function1() { // from class: com.kursx.smartbook.chapters.statistics.word.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj4) {
                return WordStatisticsDialog$initAdapter$1.m100972o(listR1, wordStatisticsDialog4, ((Integer) obj4).intValue());
            }
        }));
        this.f106972m.m100958v0().f106838n.setAdapter(this.f106972m.m100964u0());
        String string2 = this.f106972m.requireArguments().getString("TEXT");
        if (string2 != null) {
            RecyclerView recyclerView = this.f106972m.m100958v0().f106838n;
            Iterator it = this.f106972m.items.iterator();
            int i3 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i3 = -1;
                    break;
                }
                if (Intrinsics.m151739e(((WordItem) it.next()).getWord(), string2)) {
                    break;
                }
                i3++;
            }
            recyclerView.scrollToPosition(i3);
        }
        return Unit.f175455a;
    }
}
