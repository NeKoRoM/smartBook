package com.kursx.smartbook.reader.adapter;

import android.graphics.Bitmap;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C14170v8;
import com.json.C14330zk;
import com.kursx.fb2.C14346P;
import com.kursx.fb2.Image;
import com.kursx.fb2.Tag;
import com.kursx.smartbook.p211db.repository.RecommendationsRepository;
import com.kursx.smartbook.p211db.repository.WordsRepository;
import com.kursx.smartbook.reader.controllers.SpeakingController;
import com.kursx.smartbook.reader.controllers.TranslateButtonController;
import com.kursx.smartbook.reader.holder.EpubImageHolder;
import com.kursx.smartbook.reader.holder.LastElementHolder;
import com.kursx.smartbook.reader.holder.ParagraphConfigurator;
import com.kursx.smartbook.reader.holder.ParagraphHolder;
import com.kursx.smartbook.reader.holder.ReaderHolderType;
import com.kursx.smartbook.reader.provider.reader_model.EpubReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.ReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.p218vm.ReaderVMEvent;
import com.kursx.smartbook.reader.provider.source.ChapterTextProvider;
import com.kursx.smartbook.reader.provider.translation.ChapterTranslationProvider;
import com.kursx.smartbook.server.Server;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.util.ArrayList;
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

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001Bw\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0016J\u0010\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"H\u0016J\u0018\u0010%\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\"H\u0016¨\u0006'"}, m150671d2 = {"Lcom/kursx/smartbook/reader/adapter/EpubParagraphReaderAdapter;", "Lcom/kursx/smartbook/reader/adapter/ReaderAdapter;", "Lcom/kursx/fb2/Tag;", "translateButtonController", "Lcom/kursx/smartbook/reader/controllers/TranslateButtonController;", "model", "Lcom/kursx/smartbook/reader/provider/reader_model/ReaderUIState;", "chapterTextProvider", "Lcom/kursx/smartbook/reader/provider/source/ChapterTextProvider;", "chapterTranslationProvider", "Lcom/kursx/smartbook/reader/provider/translation/ChapterTranslationProvider;", C14330zk.f104882a, "Lcom/kursx/smartbook/server/Server;", "sendEvent", "Lkotlin/Function1;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderVMEvent;", "", "recommendationsRepository", "Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "wordsRepository", "Lcom/kursx/smartbook/db/repository/WordsRepository;", "speakingController", "Lcom/kursx/smartbook/reader/controllers/SpeakingController;", "recycledViewPool", "Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool;", "paragraphConfigurator", "Lcom/kursx/smartbook/reader/holder/ParagraphConfigurator;", "<init>", "(Lcom/kursx/smartbook/reader/controllers/TranslateButtonController;Lcom/kursx/smartbook/reader/provider/reader_model/ReaderUIState;Lcom/kursx/smartbook/reader/provider/source/ChapterTextProvider;Lcom/kursx/smartbook/reader/provider/translation/ChapterTranslationProvider;Lcom/kursx/smartbook/server/Server;Lkotlin/jvm/functions/Function1;Lcom/kursx/smartbook/db/repository/RecommendationsRepository;Lcom/kursx/smartbook/db/repository/WordsRepository;Lcom/kursx/smartbook/reader/controllers/SpeakingController;Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool;Lcom/kursx/smartbook/reader/holder/ParagraphConfigurator;)V", "onCreateViewHolder", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "parent", "Landroid/view/ViewGroup;", "viewType", "", "getItemViewType", C14170v8.h.f104147L, "onBindViewHolder", "viewHolder", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class EpubParagraphReaderAdapter extends ReaderAdapter<Tag> {

    /* JADX INFO: renamed from: com.kursx.smartbook.reader.adapter.EpubParagraphReaderAdapter$onBindViewHolder$1 */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.reader.adapter.EpubParagraphReaderAdapter$onBindViewHolder$1", m151441f = "EpubParagraphReaderAdapter.kt", m151442l = {TsExtractor.TS_STREAM_TYPE_DVBSUBS}, m151443m = "invokeSuspend")
    static final class C151481 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f113018l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ RecyclerView.ViewHolder f113019m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ int f113020n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ EpubParagraphReaderAdapter f113021o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C151481(RecyclerView.ViewHolder viewHolder, int i3, EpubParagraphReaderAdapter epubParagraphReaderAdapter, Continuation continuation) {
            super(2, continuation);
            this.f113019m = viewHolder;
            this.f113020n = i3;
            this.f113021o = epubParagraphReaderAdapter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C151481(this.f113019m, this.f113020n, this.f113021o, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C151481) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f113018l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                RecyclerView.ViewHolder viewHolder = this.f113019m;
                Intrinsics.m151742h(viewHolder, "null cannot be cast to non-null type com.kursx.smartbook.reader.holder.EpubImageHolder");
                int i4 = this.f113020n;
                Object item = this.f113021o.getItem(i4);
                Intrinsics.m151742h(item, "null cannot be cast to non-null type com.kursx.fb2.P");
                Object obj2 = ((C14346P) item).m99302d().get(0);
                Intrinsics.m151743i(obj2, "get(...)");
                EpubParagraphReaderAdapter epubParagraphReaderAdapter = this.f113021o;
                this.f113018l = 1;
                if (((EpubImageHolder) viewHolder).mo105437f(i4, (Image) obj2, epubParagraphReaderAdapter, this) == objF) {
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
    public EpubParagraphReaderAdapter(TranslateButtonController translateButtonController, ReaderUIState model, ChapterTextProvider chapterTextProvider, ChapterTranslationProvider chapterTranslationProvider, Server server, Function1 sendEvent, RecommendationsRepository recommendationsRepository, WordsRepository wordsRepository, SpeakingController speakingController, RecyclerView.RecycledViewPool recycledViewPool, ParagraphConfigurator paragraphConfigurator) {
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
    public static final Unit m105210H(EpubParagraphReaderAdapter epubParagraphReaderAdapter, Bitmap it) {
        Intrinsics.m151744j(it, "it");
        epubParagraphReaderAdapter.getSendEvent().invoke(new ReaderVMEvent.ShowBitmap(it));
        return Unit.f175455a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        ReaderHolderType readerHolderType;
        ArrayList arrayListM99302d;
        if (getHasNextChapter() && position == m105236u()) {
            readerHolderType = ReaderHolderType.Last;
        } else {
            Tag tag = (Tag) getItem(position);
            C14346P c14346p = tag instanceof C14346P ? (C14346P) tag : null;
            readerHolderType = (c14346p == null || (arrayListM99302d = c14346p.m99302d()) == null || !(arrayListM99302d.isEmpty() ^ true)) ? ReaderHolderType.Text : ReaderHolderType.Image;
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
                BuildersKt__Builders_commonKt.m158294d(getReaderUIState().getViewModelScope(), null, null, new C151481(viewHolder, position, this, null), 3, null);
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
        if (viewType != ReaderHolderType.Image.getType()) {
            return super.onCreateViewHolder(parent, viewType);
        }
        ReaderUIState readerUIState = getReaderUIState();
        Intrinsics.m151742h(readerUIState, "null cannot be cast to non-null type com.kursx.smartbook.reader.provider.reader_model.EpubReaderUIState");
        return new EpubImageHolder(parent, ((EpubReaderUIState) readerUIState).getEpub(), new Function1() { // from class: com.kursx.smartbook.reader.adapter.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EpubParagraphReaderAdapter.m105210H(this.f113055b, (Bitmap) obj);
            }
        });
    }
}
