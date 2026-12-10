package com.kursx.smartbook.reader.adapter;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14170v8;
import com.json.C14330zk;
import com.kursx.smartbook.p211db.repository.RecommendationsRepository;
import com.kursx.smartbook.p211db.repository.WordsRepository;
import com.kursx.smartbook.reader.controllers.SpeakingController;
import com.kursx.smartbook.reader.controllers.TranslateButtonController;
import com.kursx.smartbook.reader.holder.ImageHolder;
import com.kursx.smartbook.reader.holder.LastElementHolder;
import com.kursx.smartbook.reader.holder.ParagraphConfigurator;
import com.kursx.smartbook.reader.holder.ParagraphHolder;
import com.kursx.smartbook.reader.holder.ReaderHolderType;
import com.kursx.smartbook.reader.holder.SB2ImageHolder;
import com.kursx.smartbook.reader.item.BaseParagraphItem;
import com.kursx.smartbook.reader.item.SbParagraphItem;
import com.kursx.smartbook.reader.provider.reader_model.ReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.p218vm.ReaderVMEvent;
import com.kursx.smartbook.reader.provider.source.ChapterTextProvider;
import com.kursx.smartbook.reader.provider.translation.ChapterTranslationProvider;
import com.kursx.smartbook.server.Server;
import java.io.File;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002Bw\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0016J\u0010\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"H\u0016J\u0018\u0010%\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\"H\u0016¨\u0006'"}, m150671d2 = {"Lcom/kursx/smartbook/reader/adapter/ParagraphReaderAdapter;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/kursx/smartbook/reader/adapter/ReaderAdapter;", "translateButtonController", "Lcom/kursx/smartbook/reader/controllers/TranslateButtonController;", "model", "Lcom/kursx/smartbook/reader/provider/reader_model/ReaderUIState;", "chapterTextProvider", "Lcom/kursx/smartbook/reader/provider/source/ChapterTextProvider;", "chapterTranslationProvider", "Lcom/kursx/smartbook/reader/provider/translation/ChapterTranslationProvider;", C14330zk.f104882a, "Lcom/kursx/smartbook/server/Server;", "sendEvent", "Lkotlin/Function1;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderVMEvent;", "", "recommendationsRepository", "Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "wordsRepository", "Lcom/kursx/smartbook/db/repository/WordsRepository;", "speakingController", "Lcom/kursx/smartbook/reader/controllers/SpeakingController;", "recycledViewPool", "Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool;", "paragraphConfigurator", "Lcom/kursx/smartbook/reader/holder/ParagraphConfigurator;", "<init>", "(Lcom/kursx/smartbook/reader/controllers/TranslateButtonController;Lcom/kursx/smartbook/reader/provider/reader_model/ReaderUIState;Lcom/kursx/smartbook/reader/provider/source/ChapterTextProvider;Lcom/kursx/smartbook/reader/provider/translation/ChapterTranslationProvider;Lcom/kursx/smartbook/server/Server;Lkotlin/jvm/functions/Function1;Lcom/kursx/smartbook/db/repository/RecommendationsRepository;Lcom/kursx/smartbook/db/repository/WordsRepository;Lcom/kursx/smartbook/reader/controllers/SpeakingController;Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool;Lcom/kursx/smartbook/reader/holder/ParagraphConfigurator;)V", "onCreateViewHolder", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "parent", "Landroid/view/ViewGroup;", "viewType", "", "getItemViewType", C14170v8.h.f104147L, "onBindViewHolder", "viewHolder", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ParagraphReaderAdapter<T> extends ReaderAdapter<T> {

    /* JADX INFO: renamed from: com.kursx.smartbook.reader.adapter.ParagraphReaderAdapter$onBindViewHolder$1 */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.reader.adapter.ParagraphReaderAdapter$onBindViewHolder$1", m151441f = "ParagraphReaderAdapter.kt", m151442l = {80}, m151443m = "invokeSuspend")
    static final class C151511 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f113031l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ RecyclerView.ViewHolder f113032m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ int f113033n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ ParagraphReaderAdapter f113034o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C151511(RecyclerView.ViewHolder viewHolder, int i3, ParagraphReaderAdapter paragraphReaderAdapter, Continuation continuation) {
            super(2, continuation);
            this.f113032m = viewHolder;
            this.f113033n = i3;
            this.f113034o = paragraphReaderAdapter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C151511(this.f113032m, this.f113033n, this.f113034o, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C151511) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f113031l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                RecyclerView.ViewHolder viewHolder = this.f113032m;
                Intrinsics.m151742h(viewHolder, "null cannot be cast to non-null type com.kursx.smartbook.reader.holder.ImageHolder<com.kursx.smartbook.reader.item.SbParagraphItem>");
                int i4 = this.f113033n;
                Object item = this.f113034o.getItem(i4);
                Intrinsics.m151742h(item, "null cannot be cast to non-null type com.kursx.smartbook.reader.item.SbParagraphItem");
                ParagraphReaderAdapter paragraphReaderAdapter = this.f113034o;
                this.f113031l = 1;
                if (((ImageHolder) viewHolder).mo105437f(i4, (SbParagraphItem) item, paragraphReaderAdapter, this) == objF) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ParagraphReaderAdapter(TranslateButtonController translateButtonController, ReaderUIState model, ChapterTextProvider chapterTextProvider, ChapterTranslationProvider chapterTranslationProvider, Server server, Function1 sendEvent, RecommendationsRepository recommendationsRepository, WordsRepository wordsRepository, SpeakingController speakingController, RecyclerView.RecycledViewPool recycledViewPool, ParagraphConfigurator paragraphConfigurator) {
        super(sendEvent, chapterTextProvider, model, chapterTranslationProvider, model.getPrefs(), model.getFilesManager(), paragraphConfigurator, translateButtonController, model.getViewModelScope(), model.getBookmarksDao(), server, recommendationsRepository, wordsRepository, speakingController, recycledViewPool);
        Intrinsics.m151744j(translateButtonController, "translateButtonController");
        Intrinsics.m151744j(model, "model");
        Intrinsics.m151744j(chapterTextProvider, "chapterTextProvider");
        Intrinsics.m151744j(chapterTranslationProvider, "chapterTranslationProvider");
        Intrinsics.m151744j(server, "server");
        Intrinsics.m151744j(sendEvent, "sendEvent");
        Intrinsics.m151744j(recommendationsRepository, "recommendationsRepository");
        Intrinsics.m151744j(wordsRepository, "wordsRepository");
        Intrinsics.m151744j(speakingController, "speakingController");
        Intrinsics.m151744j(recycledViewPool, "recycledViewPool");
        Intrinsics.m151744j(paragraphConfigurator, "paragraphConfigurator");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public static final Unit m105217H(ParagraphReaderAdapter paragraphReaderAdapter, File it) {
        Intrinsics.m151744j(it, "it");
        paragraphReaderAdapter.getSendEvent().invoke(new ReaderVMEvent.ShowFileImage(it));
        return Unit.f175455a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        ReaderHolderType readerHolderType;
        if (getHasNextChapter() && position == m105236u()) {
            readerHolderType = ReaderHolderType.Last;
        } else {
            Object item = getItem(position);
            Intrinsics.m151742h(item, "null cannot be cast to non-null type com.kursx.smartbook.reader.item.BaseParagraphItem");
            readerHolderType = ((BaseParagraphItem) item).mo105582a() != null ? ReaderHolderType.Image : ReaderHolderType.Text;
        }
        return readerHolderType.getType();
    }

    @Override // com.kursx.smartbook.reader.adapter.ReaderAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int position) {
        Intrinsics.m151744j(viewHolder, "viewHolder");
        super.onBindViewHolder(viewHolder, position);
        int itemViewType = viewHolder.getItemViewType();
        if (itemViewType != ReaderHolderType.Last.getType()) {
            if (itemViewType == ReaderHolderType.Image.getType()) {
                BuildersKt__Builders_commonKt.m158294d(getReaderUIState().getViewModelScope(), null, null, new C151511(viewHolder, position, this, null), 3, null);
                return;
            } else {
                ((ParagraphHolder) viewHolder).m105516R(position, getItem(position));
                return;
            }
        }
        LastElementHolder lastElementHolder = (LastElementHolder) viewHolder;
        List listM101402d = getReaderUIState().getChapterModel().m101402d();
        if (listM101402d == null) {
            listM101402d = CollectionsKt.m151042n();
        }
        lastElementHolder.m105443f(listM101402d, getReaderUIState().getChapterModel().getBookEntity());
    }

    @Override // com.kursx.smartbook.reader.adapter.ReaderAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.m151744j(parent, "parent");
        return viewType == ReaderHolderType.Image.getType() ? new SB2ImageHolder(parent, new Function1() { // from class: com.kursx.smartbook.reader.adapter.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ParagraphReaderAdapter.m105217H(this.f113058b, (File) obj);
            }
        }) : super.onCreateViewHolder(parent, viewType);
    }
}
