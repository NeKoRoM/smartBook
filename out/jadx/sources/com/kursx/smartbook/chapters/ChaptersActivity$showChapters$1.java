package com.kursx.smartbook.chapters;

import androidx.recyclerview.widget.RecyclerView;
import com.kursx.smartbook.p211db.table.BookEntity;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.chapters.ChaptersActivity$showChapters$1", m151441f = "ChaptersActivity.kt", m151442l = {232}, m151443m = "invokeSuspend")
final class ChaptersActivity$showChapters$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f106693l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ ChaptersActivity f106694m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ BookEntity f106695n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChaptersActivity$showChapters$1(ChaptersActivity chaptersActivity, BookEntity bookEntity, Continuation continuation) {
        super(2, continuation);
        this.f106694m = chaptersActivity;
        this.f106695n = bookEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ChaptersActivity$showChapters$1(this.f106694m, this.f106695n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ChaptersActivity$showChapters$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f106693l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            ChaptersActivity chaptersActivity = this.f106694m;
            BookEntity bookEntity = this.f106695n;
            this.f106693l = 1;
            if (chaptersActivity.m100775n1(bookEntity, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        ChaptersAdapter chaptersAdapterM100785J0 = this.f106694m.m100785J0();
        BookEntity bookEntity2 = this.f106695n;
        ArrayList arrayList = this.f106694m.chaptersPath;
        RecyclerView recyclerView = null;
        if (arrayList == null) {
            Intrinsics.m151734B("chaptersPath");
            arrayList = null;
        }
        chaptersAdapterM100785J0.m100832m(bookEntity2, arrayList);
        this.f106694m.m100785J0().notifyDataSetChanged();
        if (this.f106694m.m100785J0().getCurrentPosition() > 0) {
            RecyclerView recyclerView2 = this.f106694m.listView;
            if (recyclerView2 == null) {
                Intrinsics.m151734B("listView");
            } else {
                recyclerView = recyclerView2;
            }
            recyclerView.scrollToPosition(this.f106694m.m100785J0().getCurrentPosition());
        }
        return Unit.f175455a;
    }
}
