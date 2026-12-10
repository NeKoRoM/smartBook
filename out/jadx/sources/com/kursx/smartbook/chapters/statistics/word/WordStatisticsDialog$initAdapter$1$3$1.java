package com.kursx.smartbook.chapters.statistics.word;

import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.p211db.table.BookEntity;
import java.util.List;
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

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$initAdapter$1$3$1", m151441f = "WordStatisticsDialog.kt", m151442l = {261}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class WordStatisticsDialog$initAdapter$1$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f106973l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordStatisticsDialog f106974m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ WordItem f106975n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ List f106976o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ int f106977p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordStatisticsDialog$initAdapter$1$3$1(WordStatisticsDialog wordStatisticsDialog, WordItem wordItem, List list, int i3, Continuation continuation) {
        super(2, continuation);
        this.f106974m = wordStatisticsDialog;
        this.f106975n = wordItem;
        this.f106976o = list;
        this.f106977p = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WordStatisticsDialog$initAdapter$1$3$1(this.f106974m, this.f106975n, this.f106976o, this.f106977p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((WordStatisticsDialog$initAdapter$1$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f106973l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            BookEntity bookEntity = this.f106974m.bookEntity;
            if (bookEntity == null) {
                Intrinsics.m151734B("bookEntity");
                bookEntity = null;
            }
            Direction direction = new Direction(bookEntity.m101715t(), this.f106974m.m100968z0().m104959v());
            if (this.f106975n.getKnown()) {
                this.f106974m.m100967y0().mo101300l(this.f106975n.getWord(), direction);
                this.f106974m.knownWords.remove(this.f106975n.getWord());
            } else {
                this.f106974m.m100967y0().mo101296h(this.f106975n.getWord(), direction);
                this.f106974m.knownWords.add(this.f106975n.getWord());
            }
            WordItem wordItem = this.f106975n;
            wordItem.m100914e(!wordItem.getKnown());
            if (!this.f106975n.getKnown() || this.f106974m.m100958v0().f106839o.isChecked()) {
                this.f106974m.m100964u0().notifyItemChanged(this.f106977p);
            } else {
                this.f106976o.remove(this.f106977p);
                this.f106974m.m100964u0().notifyItemRemoved(this.f106977p);
            }
            TextView hint = this.f106974m.m100958v0().f106833i;
            Intrinsics.m151743i(hint, "hint");
            hint.setVisibility(this.f106974m.knownWords.isEmpty() ? 0 : 8);
            Group filtration = this.f106974m.m100958v0().f106829e;
            Intrinsics.m151743i(filtration, "filtration");
            filtration.setVisibility(this.f106974m.knownWords.isEmpty() ? 8 : 0);
            WordStatisticsDialog wordStatisticsDialog = this.f106974m;
            this.f106973l = 1;
            if (wordStatisticsDialog.m100937K0(this) == objF) {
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
