package com.kursx.smartbook.reader.adapter;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C14170v8;
import com.json.C14330zk;
import com.kursx.fb2.Binary;
import com.kursx.fb2.Image;
import com.kursx.smartbook.p211db.repository.RecommendationsRepository;
import com.kursx.smartbook.p211db.repository.WordsRepository;
import com.kursx.smartbook.reader.controllers.SpeakingController;
import com.kursx.smartbook.reader.controllers.TranslateButtonController;
import com.kursx.smartbook.reader.holder.ImageHolder;
import com.kursx.smartbook.reader.holder.LastElementHolder;
import com.kursx.smartbook.reader.holder.ParagraphConfigurator;
import com.kursx.smartbook.reader.holder.ParagraphHolder;
import com.kursx.smartbook.reader.holder.ReaderHolderType;
import com.kursx.smartbook.reader.holder.fb2.EmptyHolder;
import com.kursx.smartbook.reader.holder.fb2.FB2ImageHolder;
import com.kursx.smartbook.reader.holder.fb2.SubTitleHolder;
import com.kursx.smartbook.reader.holder.fb2.TitleHolder;
import com.kursx.smartbook.reader.item.ImageItem;
import com.kursx.smartbook.reader.item.ReaderItem;
import com.kursx.smartbook.reader.provider.reader_model.ReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.p218vm.ReaderVMEvent;
import com.kursx.smartbook.reader.provider.source.ChapterTextProvider;
import com.kursx.smartbook.reader.provider.translation.ChapterTranslationProvider;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.shared.ABTesting;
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

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u007f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010$\u001a\u00020#2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u001fH\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020!2\u0006\u0010)\u001a\u00020!H\u0016¢\u0006\u0004\b*\u0010+J\u001f\u0010-\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020#2\u0006\u0010)\u001a\u00020!H\u0016¢\u0006\u0004\b-\u0010.R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102¨\u00063"}, m150671d2 = {"Lcom/kursx/smartbook/reader/adapter/FB2ReaderAdapter;", "Lcom/kursx/smartbook/reader/adapter/ReaderAdapter;", "Lcom/kursx/smartbook/reader/item/ReaderItem;", "Lcom/kursx/smartbook/reader/controllers/TranslateButtonController;", "translateButtonController", "Lcom/kursx/smartbook/reader/provider/reader_model/ReaderUIState;", "model", "Lcom/kursx/smartbook/reader/provider/source/ChapterTextProvider;", "chapterTextProvider", "Lcom/kursx/smartbook/reader/provider/translation/ChapterTranslationProvider;", "chapterTranslationProvider", "Lcom/kursx/smartbook/server/Server;", C14330zk.f104882a, "Lkotlin/Function1;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderVMEvent;", "", "sendEvent", "Lcom/kursx/smartbook/shared/ABTesting;", "abTesting", "Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "recommendationsRepository", "Lcom/kursx/smartbook/db/repository/WordsRepository;", "wordsRepository", "Lcom/kursx/smartbook/reader/controllers/SpeakingController;", "speakingController", "Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool;", "recycledViewPool", "Lcom/kursx/smartbook/reader/holder/ParagraphConfigurator;", "paragraphConfigurator", "<init>", "(Lcom/kursx/smartbook/reader/controllers/TranslateButtonController;Lcom/kursx/smartbook/reader/provider/reader_model/ReaderUIState;Lcom/kursx/smartbook/reader/provider/source/ChapterTextProvider;Lcom/kursx/smartbook/reader/provider/translation/ChapterTranslationProvider;Lcom/kursx/smartbook/server/Server;Lkotlin/jvm/functions/Function1;Lcom/kursx/smartbook/shared/ABTesting;Lcom/kursx/smartbook/db/repository/RecommendationsRepository;Lcom/kursx/smartbook/db/repository/WordsRepository;Lcom/kursx/smartbook/reader/controllers/SpeakingController;Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool;Lcom/kursx/smartbook/reader/holder/ParagraphConfigurator;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "viewGroup", "E", "(Landroid/view/ViewGroup;)V", C14170v8.h.f104147L, "getItemViewType", "(I)I", "viewHolder", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "D", "Lcom/kursx/smartbook/shared/ABTesting;", "getAbTesting", "()Lcom/kursx/smartbook/shared/ABTesting;", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public class FB2ReaderAdapter extends ReaderAdapter<ReaderItem> {

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final ABTesting abTesting;

    /* JADX INFO: renamed from: com.kursx.smartbook.reader.adapter.FB2ReaderAdapter$onBindViewHolder$1 */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.reader.adapter.FB2ReaderAdapter$onBindViewHolder$1", m151441f = "FB2ReaderAdapter.kt", m151442l = {108}, m151443m = "invokeSuspend")
    static final class C151491 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f113023l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ RecyclerView.ViewHolder f113024m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ int f113025n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ FB2ReaderAdapter f113026o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C151491(RecyclerView.ViewHolder viewHolder, int i3, FB2ReaderAdapter fB2ReaderAdapter, Continuation continuation) {
            super(2, continuation);
            this.f113024m = viewHolder;
            this.f113025n = i3;
            this.f113026o = fB2ReaderAdapter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C151491(this.f113024m, this.f113025n, this.f113026o, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C151491) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f113023l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                RecyclerView.ViewHolder viewHolder = this.f113024m;
                Intrinsics.m151742h(viewHolder, "null cannot be cast to non-null type com.kursx.smartbook.reader.holder.ImageHolder<com.kursx.fb2.Image>");
                int i4 = this.f113025n;
                Object item = this.f113026o.getItem(i4);
                Intrinsics.m151742h(item, "null cannot be cast to non-null type com.kursx.smartbook.reader.item.ImageItem");
                Image image = ((ImageItem) item).getImage();
                FB2ReaderAdapter fB2ReaderAdapter = this.f113026o;
                this.f113023l = 1;
                if (((ImageHolder) viewHolder).mo105437f(i4, image, fB2ReaderAdapter, this) == objF) {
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
    public FB2ReaderAdapter(TranslateButtonController translateButtonController, ReaderUIState model, ChapterTextProvider chapterTextProvider, ChapterTranslationProvider chapterTranslationProvider, Server server, Function1 sendEvent, ABTesting abTesting, RecommendationsRepository recommendationsRepository, WordsRepository wordsRepository, SpeakingController speakingController, RecyclerView.RecycledViewPool recycledViewPool, ParagraphConfigurator paragraphConfigurator) {
        super(sendEvent, chapterTextProvider, model, chapterTranslationProvider, model.getPrefs(), model.getFilesManager(), paragraphConfigurator, translateButtonController, model.getViewModelScope(), model.getBookmarksDao(), server, recommendationsRepository, wordsRepository, speakingController, recycledViewPool);
        Intrinsics.m151744j(translateButtonController, "translateButtonController");
        Intrinsics.m151744j(model, "model");
        Intrinsics.m151744j(chapterTextProvider, "chapterTextProvider");
        Intrinsics.m151744j(chapterTranslationProvider, "chapterTranslationProvider");
        Intrinsics.m151744j(server, "server");
        Intrinsics.m151744j(sendEvent, "sendEvent");
        Intrinsics.m151744j(abTesting, "abTesting");
        Intrinsics.m151744j(recommendationsRepository, "recommendationsRepository");
        Intrinsics.m151744j(wordsRepository, "wordsRepository");
        Intrinsics.m151744j(speakingController, "speakingController");
        Intrinsics.m151744j(recycledViewPool, "recycledViewPool");
        Intrinsics.m151744j(paragraphConfigurator, "paragraphConfigurator");
        this.abTesting = abTesting;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public static final Unit m105212H(FB2ReaderAdapter fB2ReaderAdapter, Binary binary) {
        Intrinsics.m151744j(binary, "binary");
        fB2ReaderAdapter.getSendEvent().invoke(new ReaderVMEvent.ShowBinary(binary));
        return Unit.f175455a;
    }

    @Override // com.kursx.smartbook.reader.adapter.ReaderAdapter
    /* JADX INFO: renamed from: E */
    public void mo105213E(ViewGroup viewGroup) {
        Intrinsics.m151744j(viewGroup, "viewGroup");
        getRecycledViewPool().mo40052k(createViewHolder(viewGroup, ReaderHolderType.P.getType()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return ((getHasNextChapter() && position == m105236u()) ? ReaderHolderType.Last : ((ReaderItem) getItem(position)).mo105585b()).getType();
    }

    @Override // com.kursx.smartbook.reader.adapter.ReaderAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int position) {
        Intrinsics.m151744j(viewHolder, "viewHolder");
        super.onBindViewHolder(viewHolder, position);
        int itemViewType = viewHolder.getItemViewType();
        if (itemViewType == ReaderHolderType.Last.getType()) {
            LastElementHolder lastElementHolder = (LastElementHolder) viewHolder;
            List listM101402d = getReaderUIState().getChapterModel().m101402d();
            if (listM101402d == null) {
                listM101402d = CollectionsKt.m151042n();
            }
            lastElementHolder.m105443f(listM101402d, getReaderUIState().getChapterModel().getBookEntity());
            return;
        }
        if (itemViewType == ReaderHolderType.Image.getType()) {
            BuildersKt__Builders_commonKt.m158294d(getReaderUIState().getViewModelScope(), null, null, new C151491(viewHolder, position, this, null), 3, null);
        } else if (itemViewType != ReaderHolderType.Empty.getType()) {
            ((ParagraphHolder) viewHolder).m105516R(position, getItem(position));
        }
    }

    @Override // com.kursx.smartbook.reader.adapter.ReaderAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.m151744j(parent, "parent");
        if (viewType == ReaderHolderType.Image.getType()) {
            return new FB2ImageHolder(parent, new Function1() { // from class: com.kursx.smartbook.reader.adapter.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FB2ReaderAdapter.m105212H(this.f113056b, (Binary) obj);
                }
            });
        }
        if (viewType == ReaderHolderType.Empty.getType()) {
            return new EmptyHolder(parent, this.abTesting);
        }
        if (viewType == ReaderHolderType.SubTitle.getType()) {
            return new SubTitleHolder(parent, this, getReaderUIState(), getChapterTextProvider(), getChapterTranslationProvider(), getPrefs(), getWordsRepository(), getParagraphsCommonData(), getParagraphConfigurator());
        }
        return viewType == ReaderHolderType.Title.getType() ? new TitleHolder(parent, this, getReaderUIState(), getChapterTextProvider(), getChapterTranslationProvider(), getPrefs(), getWordsRepository(), getParagraphsCommonData(), getParagraphConfigurator()) : super.onCreateViewHolder(parent, viewType);
    }
}
