package com.kursx.smartbook.dictionary;

import android.content.Context;
import android.database.Cursor;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.SynchronizationPossibilities;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.dictionary.DictionaryFragment$swapCursor$2", m151441f = "DictionaryFragment.kt", m151442l = {369}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class DictionaryFragment$swapCursor$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f108536l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DictionaryFragment f108537m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Function0 f108538n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DictionaryFragment$swapCursor$2(DictionaryFragment dictionaryFragment, Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.f108537m = dictionaryFragment;
        this.f108538n = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DictionaryFragment$swapCursor$2(this.f108537m, this.f108538n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DictionaryFragment$swapCursor$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objMo102152g;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f108536l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            this.f108537m.m102076u0().f108825e.setText("");
            this.f108537m.mo102086H(true);
            ProgressBar progress = this.f108537m.m102076u0().f108827g;
            Intrinsics.m151743i(progress, "progress");
            ViewExtensionsKt.m108797r(progress);
            RecyclerView listView = this.f108537m.m102076u0().f108826f;
            Intrinsics.m151743i(listView, "listView");
            ViewExtensionsKt.m108796q(listView);
            TextView wordsCount = this.f108537m.m102076u0().f108832l;
            Intrinsics.m151743i(wordsCount, "wordsCount");
            ViewExtensionsKt.m108795p(wordsCount);
            this.f108537m.m102093b1(false);
            DictionaryMvpPresenter dictionaryMvpPresenterM102109z0 = this.f108537m.m102109z0();
            this.f108536l = 1;
            objMo102152g = dictionaryMvpPresenterM102109z0.mo102152g(this);
            if (objMo102152g == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            objMo102152g = ((Result) obj).getValue();
        }
        DictionaryFragment dictionaryFragment = this.f108537m;
        if (Result.m150691i(objMo102152g)) {
            Cursor cursor = (Cursor) objMo102152g;
            if (cursor == null) {
                TextView textView = dictionaryFragment.m102076u0().f108825e;
                SynchronizationPossibilities synchronizationPossibilitiesMo102096k = dictionaryFragment.mo102096k();
                Context contextRequireContext = dictionaryFragment.requireContext();
                Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
                textView.setText("Synchronization error: " + synchronizationPossibilitiesMo102096k.mo102726e(contextRequireContext));
            } else {
                dictionaryFragment.m102101s0().mo102287k(cursor);
                int itemCount = dictionaryFragment.m102101s0().getItemCount();
                dictionaryFragment.mo102086H(itemCount == 0);
                dictionaryFragment.m102076u0().f108826f.setAdapter(dictionaryFragment.m102101s0());
                dictionaryFragment.m102076u0().f108832l.setText(String.valueOf(itemCount));
                TextView wordsCount2 = dictionaryFragment.m102076u0().f108832l;
                Intrinsics.m151743i(wordsCount2, "wordsCount");
                wordsCount2.setVisibility(itemCount > 0 ? 0 : 8);
            }
        }
        DictionaryFragment dictionaryFragment2 = this.f108537m;
        Throwable thM150688e = Result.m150688e(objMo102152g);
        if (thM150688e != null) {
            LoggerKt.m108356c(thM150688e, null, 2, null);
            TextView textView2 = dictionaryFragment2.m102076u0().f108825e;
            SynchronizationPossibilities synchronizationPossibilitiesMo102096k2 = dictionaryFragment2.mo102096k();
            Context contextRequireContext2 = dictionaryFragment2.requireContext();
            Intrinsics.m151743i(contextRequireContext2, "requireContext(...)");
            textView2.setText(synchronizationPossibilitiesMo102096k2.mo102726e(contextRequireContext2) + " synchronization error: " + thM150688e.getMessage());
        }
        ProgressBar progress2 = this.f108537m.m102076u0().f108827g;
        Intrinsics.m151743i(progress2, "progress");
        ViewExtensionsKt.m108795p(progress2);
        RecyclerView listView2 = this.f108537m.m102076u0().f108826f;
        Intrinsics.m151743i(listView2, "listView");
        ViewExtensionsKt.m108797r(listView2);
        this.f108538n.invoke();
        return Unit.f175455a;
    }
}
