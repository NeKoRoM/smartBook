package com.kursx.smartbook.reader.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.json.C14170v8;
import com.json.C14330zk;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.kursx.smartbook.p211db.repository.RecommendationsRepository;
import com.kursx.smartbook.p211db.repository.WordsRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.reader.binder.SbParagraphBinder;
import com.kursx.smartbook.reader.binder.TxtBinder;
import com.kursx.smartbook.reader.controllers.SpeakingController;
import com.kursx.smartbook.reader.controllers.TranslateButtonController;
import com.kursx.smartbook.reader.holder.LastElementHolder;
import com.kursx.smartbook.reader.holder.ParagraphConfigurator;
import com.kursx.smartbook.reader.holder.ParagraphHolder;
import com.kursx.smartbook.reader.holder.ParagraphsCommonData;
import com.kursx.smartbook.reader.holder.ReaderHolderType;
import com.kursx.smartbook.reader.holder.fb2.PHolder;
import com.kursx.smartbook.reader.provider.reader_model.ReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.p218vm.ReaderVMEvent;
import com.kursx.smartbook.reader.provider.source.ChapterTextProvider;
import com.kursx.smartbook.reader.provider.translation.ChapterTranslationProvider;
import com.kursx.smartbook.server.Server;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\bK\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0099\u0001\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000(2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b)\u0010*J\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000+2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020/2\u0006\u0010.\u001a\u00028\u0000H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u0002022\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b3\u00104J\u001f\u00107\u001a\u00020\u00032\u0006\u0010'\u001a\u00020&2\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b7\u00108J\u001f\u0010;\u001a\u00020\u00062\u0006\u00109\u001a\u00020\u00032\u0006\u0010:\u001a\u000205H\u0017¢\u0006\u0004\b;\u0010<J\u0015\u0010=\u001a\u00020\u00062\u0006\u0010:\u001a\u000205¢\u0006\u0004\b=\u0010>J\u0015\u0010@\u001a\u00020\u00062\u0006\u0010?\u001a\u00020&¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020\u00062\u0006\u0010?\u001a\u00020&H\u0016¢\u0006\u0004\bB\u0010AJ\u0015\u0010C\u001a\u00020/2\u0006\u0010:\u001a\u000205¢\u0006\u0004\bC\u0010DJ\u0017\u0010E\u001a\u0004\u0018\u00010/2\u0006\u0010:\u001a\u000205¢\u0006\u0004\bE\u0010DJ\u000f\u0010F\u001a\u000205H\u0016¢\u0006\u0004\bF\u0010GJ\r\u0010H\u001a\u000205¢\u0006\u0004\bH\u0010GJ\u0017\u0010I\u001a\u00028\u00002\u0006\u0010:\u001a\u000205H\u0016¢\u0006\u0004\bI\u0010JR.\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR(\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR(\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bQ\u0010Z\u001a\u0004\b[\u0010\\R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b[\u0010]\u001a\u0004\b^\u0010_R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\bC\u0010`\u001a\u0004\ba\u0010bR\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b0\u0010c\u001a\u0004\bd\u0010eR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\bf\u0010g\u001a\u0004\bh\u0010iR\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bj\u0010lR\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\bd\u0010m\u001a\u0004\bn\u0010oR\u0017\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b.\u0010p\u001a\u0004\bq\u0010rR\u0017\u0010\u001d\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\bH\u0010s\u001a\u0004\bt\u0010uR\u0017\u0010\u001f\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\b^\u0010v\u001a\u0004\bw\u0010xR\u0017\u0010!\u001a\u00020 8\u0006¢\u0006\f\n\u0004\bV\u0010y\u001a\u0004\bz\u0010{R\u0017\u0010#\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b|\u0010}\u001a\u0004\b|\u0010~R\u0017\u0010\u0080\u0001\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010\u007fR\u0019\u0010\u0083\u0001\u001a\u00030\u0081\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bz\u0010\u0082\u0001R\u0017\u0010\u0084\u0001\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010\u007fR\u001e\u0010\u0088\u0001\u001a\u00030\u0085\u00018\u0004X\u0084\u0004¢\u0006\u000e\n\u0005\bw\u0010\u0086\u0001\u001a\u0005\b.\u0010\u0087\u0001R\u001b\u0010\u008a\u0001\u001a\u00030\u0081\u00018\u0006¢\u0006\u000e\n\u0005\b3\u0010\u0082\u0001\u001a\u0005\bf\u0010\u0089\u0001¨\u0006\u008b\u0001"}, m150671d2 = {"Lcom/kursx/smartbook/reader/adapter/ReaderAdapter;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lkotlin/Function1;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderVMEvent;", "", "sendEvent", "Lcom/kursx/smartbook/reader/provider/source/ChapterTextProvider;", "chapterTextProvider", "Lcom/kursx/smartbook/reader/provider/reader_model/ReaderUIState;", "readerUIState", "Lcom/kursx/smartbook/reader/provider/translation/ChapterTranslationProvider;", "chapterTranslationProvider", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/common/files/FilesManager;", "filesManager", "Lcom/kursx/smartbook/reader/holder/ParagraphConfigurator;", "paragraphConfigurator", "Lcom/kursx/smartbook/reader/controllers/TranslateButtonController;", "translateButtonController", "Lkotlinx/coroutines/CoroutineScope;", "lifecycleScope", "Lcom/kursx/smartbook/db/dao/BookmarksDao;", "bookmarksDao", "Lcom/kursx/smartbook/server/Server;", C14330zk.f104882a, "Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "recommendationsRepository", "Lcom/kursx/smartbook/db/repository/WordsRepository;", "wordsRepository", "Lcom/kursx/smartbook/reader/controllers/SpeakingController;", "speakingController", "Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool;", "recycledViewPool", "<init>", "(Lkotlin/jvm/functions/Function1;Lcom/kursx/smartbook/reader/provider/source/ChapterTextProvider;Lcom/kursx/smartbook/reader/provider/reader_model/ReaderUIState;Lcom/kursx/smartbook/reader/provider/translation/ChapterTranslationProvider;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/common/files/FilesManager;Lcom/kursx/smartbook/reader/holder/ParagraphConfigurator;Lcom/kursx/smartbook/reader/controllers/TranslateButtonController;Lkotlinx/coroutines/CoroutineScope;Lcom/kursx/smartbook/db/dao/BookmarksDao;Lcom/kursx/smartbook/server/Server;Lcom/kursx/smartbook/db/repository/RecommendationsRepository;Lcom/kursx/smartbook/db/repository/WordsRepository;Lcom/kursx/smartbook/reader/controllers/SpeakingController;Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool;)V", "Landroid/view/ViewGroup;", "parent", "Lcom/kursx/smartbook/reader/holder/ParagraphHolder;", CampaignEx.JSON_KEY_AD_K, "(Landroid/view/ViewGroup;)Lcom/kursx/smartbook/reader/holder/ParagraphHolder;", "Lcom/kursx/smartbook/reader/holder/fb2/PHolder;", "j", "(Landroid/view/ViewGroup;)Lcom/kursx/smartbook/reader/holder/fb2/PHolder;", "t", "", TtmlNode.TAG_P, "(Ljava/lang/Object;)Ljava/lang/String;", "Lcom/kursx/smartbook/reader/holder/LastElementHolder;", "C", "(Landroid/view/ViewGroup;)Lcom/kursx/smartbook/reader/holder/LastElementHolder;", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "viewHolder", C14170v8.h.f104147L, "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "i", "(I)V", "viewGroup", "F", "(Landroid/view/ViewGroup;)V", "E", "o", "(I)Ljava/lang/String;", "l", "getItemCount", "()I", "u", "getItem", "(I)Ljava/lang/Object;", "Lkotlin/jvm/functions/Function1;", "y", "()Lkotlin/jvm/functions/Function1;", "setSendEvent", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/kursx/smartbook/reader/provider/source/ChapterTextProvider;", "m", "()Lcom/kursx/smartbook/reader/provider/source/ChapterTextProvider;", "setChapterTextProvider", "(Lcom/kursx/smartbook/reader/provider/source/ChapterTextProvider;)V", "Lcom/kursx/smartbook/reader/provider/reader_model/ReaderUIState;", "w", "()Lcom/kursx/smartbook/reader/provider/reader_model/ReaderUIState;", "setReaderUIState", "(Lcom/kursx/smartbook/reader/provider/reader_model/ReaderUIState;)V", "Lcom/kursx/smartbook/reader/provider/translation/ChapterTranslationProvider;", C13832nb.f102296q, "()Lcom/kursx/smartbook/reader/provider/translation/ChapterTranslationProvider;", "Lcom/kursx/smartbook/prefs/Preferences;", "v", "()Lcom/kursx/smartbook/prefs/Preferences;", "Lcom/kursx/smartbook/common/files/FilesManager;", "getFilesManager", "()Lcom/kursx/smartbook/common/files/FilesManager;", "Lcom/kursx/smartbook/reader/holder/ParagraphConfigurator;", "s", "()Lcom/kursx/smartbook/reader/holder/ParagraphConfigurator;", CampaignEx.JSON_KEY_AD_Q, "Lcom/kursx/smartbook/reader/controllers/TranslateButtonController;", "A", "()Lcom/kursx/smartbook/reader/controllers/TranslateButtonController;", "r", "Lkotlinx/coroutines/CoroutineScope;", "()Lkotlinx/coroutines/CoroutineScope;", "Lcom/kursx/smartbook/db/dao/BookmarksDao;", "getBookmarksDao", "()Lcom/kursx/smartbook/db/dao/BookmarksDao;", "Lcom/kursx/smartbook/server/Server;", "getServer", "()Lcom/kursx/smartbook/server/Server;", "Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "getRecommendationsRepository", "()Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "Lcom/kursx/smartbook/db/repository/WordsRepository;", "B", "()Lcom/kursx/smartbook/db/repository/WordsRepository;", "Lcom/kursx/smartbook/reader/controllers/SpeakingController;", "z", "()Lcom/kursx/smartbook/reader/controllers/SpeakingController;", "x", "Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool;", "()Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool;", "I", "holdersCount", "", "Z", "holdersPreparing", "holdersPreparingCount", "Lcom/kursx/smartbook/reader/holder/ParagraphsCommonData;", "Lcom/kursx/smartbook/reader/holder/ParagraphsCommonData;", "()Lcom/kursx/smartbook/reader/holder/ParagraphsCommonData;", "paragraphsCommonData", "()Z", "hasNextChapter", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class ReaderAdapter<T> extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private int holdersPreparingCount;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final ParagraphsCommonData paragraphsCommonData;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final boolean hasNextChapter;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private Function1 sendEvent;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private ChapterTextProvider chapterTextProvider;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private ReaderUIState readerUIState;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final ChapterTranslationProvider chapterTranslationProvider;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final FilesManager filesManager;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final ParagraphConfigurator paragraphConfigurator;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final TranslateButtonController translateButtonController;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final CoroutineScope lifecycleScope;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final BookmarksDao bookmarksDao;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final Server server;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final RecommendationsRepository recommendationsRepository;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final WordsRepository wordsRepository;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final SpeakingController speakingController;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final RecyclerView.RecycledViewPool recycledViewPool;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private int holdersCount;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private boolean holdersPreparing;

    public ReaderAdapter(Function1 sendEvent, ChapterTextProvider chapterTextProvider, ReaderUIState readerUIState, ChapterTranslationProvider chapterTranslationProvider, Preferences prefs, FilesManager filesManager, ParagraphConfigurator paragraphConfigurator, TranslateButtonController translateButtonController, CoroutineScope lifecycleScope, BookmarksDao bookmarksDao, Server server, RecommendationsRepository recommendationsRepository, WordsRepository wordsRepository, SpeakingController speakingController, RecyclerView.RecycledViewPool recycledViewPool) {
        Intrinsics.m151744j(sendEvent, "sendEvent");
        Intrinsics.m151744j(chapterTextProvider, "chapterTextProvider");
        Intrinsics.m151744j(readerUIState, "readerUIState");
        Intrinsics.m151744j(chapterTranslationProvider, "chapterTranslationProvider");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(filesManager, "filesManager");
        Intrinsics.m151744j(paragraphConfigurator, "paragraphConfigurator");
        Intrinsics.m151744j(lifecycleScope, "lifecycleScope");
        Intrinsics.m151744j(bookmarksDao, "bookmarksDao");
        Intrinsics.m151744j(server, "server");
        Intrinsics.m151744j(recommendationsRepository, "recommendationsRepository");
        Intrinsics.m151744j(wordsRepository, "wordsRepository");
        Intrinsics.m151744j(speakingController, "speakingController");
        Intrinsics.m151744j(recycledViewPool, "recycledViewPool");
        this.sendEvent = sendEvent;
        this.chapterTextProvider = chapterTextProvider;
        this.readerUIState = readerUIState;
        this.chapterTranslationProvider = chapterTranslationProvider;
        this.prefs = prefs;
        this.filesManager = filesManager;
        this.paragraphConfigurator = paragraphConfigurator;
        this.translateButtonController = translateButtonController;
        this.lifecycleScope = lifecycleScope;
        this.bookmarksDao = bookmarksDao;
        this.server = server;
        this.recommendationsRepository = recommendationsRepository;
        this.wordsRepository = wordsRepository;
        this.speakingController = speakingController;
        this.recycledViewPool = recycledViewPool;
        this.holdersPreparingCount = 10;
        this.paragraphsCommonData = new ParagraphsCommonData(prefs, readerUIState.getChapterModel(), this.readerUIState.getSettings(), chapterTranslationProvider);
        List listM101402d = this.readerUIState.getChapterModel().m101402d();
        this.hasNextChapter = !(listM101402d == null || listM101402d.isEmpty());
    }

    /* JADX INFO: renamed from: C */
    private final LastElementHolder m105218C(ViewGroup parent) {
        LastElementHolder lastElementHolder = new LastElementHolder(parent, this.filesManager, this.prefs, this.readerUIState.getColors());
        lastElementHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.reader.adapter.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReaderAdapter.m105219D(this.f113059b, view);
            }
        });
        return lastElementHolder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public static final void m105219D(ReaderAdapter readerAdapter, View view) {
        readerAdapter.sendEvent.invoke(ReaderVMEvent.NextChapter.f113861a);
    }

    /* JADX INFO: renamed from: j */
    private final PHolder m105221j(ViewGroup parent) {
        return new PHolder(parent, this, this.readerUIState, this.chapterTextProvider, this.chapterTranslationProvider, this.prefs, this.wordsRepository, this.paragraphsCommonData, this.paragraphConfigurator);
    }

    /* JADX INFO: renamed from: k */
    private final ParagraphHolder m105222k(ViewGroup parent) {
        return new ParagraphHolder(parent, (ReaderAdapter) this, this.readerUIState, this.prefs, this.speakingController, this.chapterTextProvider, this.chapterTranslationProvider, this.wordsRepository, this.paragraphsCommonData, this.paragraphConfigurator);
    }

    /* JADX INFO: renamed from: p */
    private final String m105223p(Object t2) {
        return this.chapterTextProvider.mo105810a().mo105242a(t2);
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final TranslateButtonController getTranslateButtonController() {
        return this.translateButtonController;
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final WordsRepository getWordsRepository() {
        return this.wordsRepository;
    }

    /* JADX INFO: renamed from: E */
    public void mo105213E(ViewGroup viewGroup) {
        Intrinsics.m151744j(viewGroup, "viewGroup");
        this.recycledViewPool.mo40052k(createViewHolder(viewGroup, ReaderHolderType.Text.getType()));
    }

    /* JADX INFO: renamed from: F */
    public final void m105226F(ViewGroup viewGroup) {
        Intrinsics.m151744j(viewGroup, "viewGroup");
        this.recycledViewPool.m40054m(ReaderHolderType.Text.getType(), this.holdersPreparingCount * 5);
        this.recycledViewPool.m40054m(ReaderHolderType.P.getType(), this.holdersPreparingCount * 5);
        this.holdersPreparing = true;
        int i3 = this.holdersPreparingCount;
        for (int i4 = 0; i4 < i3; i4++) {
            mo105213E(viewGroup);
        }
        this.holdersPreparing = false;
    }

    public Object getItem(int position) {
        return this.chapterTextProvider.mo105813d(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return m105236u() + (this.hasNextChapter ? 1 : 0);
    }

    /* JADX INFO: renamed from: i */
    public final void m105227i(int position) {
        this.sendEvent.invoke(new ReaderVMEvent.MoveBookmark(position, position == m105236u() - 1, false));
    }

    /* JADX INFO: renamed from: l */
    public final String m105228l(int position) {
        if (((this.chapterTextProvider.mo105810a() instanceof SbParagraphBinder) && !this.prefs.m104950k(SBKey.ONLINE_TRANSLATOR.f112637c.m104992b(this.chapterTextProvider.getBook().getFilename()), false) && Intrinsics.m151739e(this.prefs.m104959v(), this.chapterTextProvider.getBook().getTranslation())) || (this.chapterTextProvider.mo105810a() instanceof TxtBinder)) {
            return this.chapterTextProvider.mo105810a().mo105243b(getItem(position));
        }
        return null;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final ChapterTextProvider getChapterTextProvider() {
        return this.chapterTextProvider;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final ChapterTranslationProvider getChapterTranslationProvider() {
        return this.chapterTranslationProvider;
    }

    /* JADX INFO: renamed from: o */
    public final String m105231o(int position) {
        return m105223p(getItem(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int position) {
        Intrinsics.m151744j(viewHolder, "viewHolder");
        this.sendEvent.invoke(new ReaderVMEvent.SaveTimeOnBind(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        RecyclerView.ViewHolder viewHolderMo40050h;
        Intrinsics.m151744j(parent, "parent");
        if (viewType == ReaderHolderType.Last.getType()) {
            return m105218C(parent);
        }
        if (viewType == ReaderHolderType.Text.getType()) {
            if (this.holdersPreparing) {
                return m105222k(parent);
            }
            viewHolderMo40050h = this.recycledViewPool.mo40050h(viewType);
            if (viewHolderMo40050h == null) {
                ParagraphHolder paragraphHolderM105222k = m105222k(parent);
                this.holdersCount++;
                this.recycledViewPool.mo40052k(paragraphHolderM105222k);
                return paragraphHolderM105222k;
            }
        } else {
            if (viewType != ReaderHolderType.P.getType()) {
                throw new IllegalStateException("Unknown viewType " + viewType);
            }
            if (this.holdersPreparing) {
                return m105221j(parent);
            }
            viewHolderMo40050h = this.recycledViewPool.mo40050h(viewType);
            if (viewHolderMo40050h == null) {
                PHolder pHolderM105221j = m105221j(parent);
                this.recycledViewPool.mo40052k(pHolderM105221j);
                return pHolderM105221j;
            }
        }
        return viewHolderMo40050h;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final boolean getHasNextChapter() {
        return this.hasNextChapter;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final CoroutineScope getLifecycleScope() {
        return this.lifecycleScope;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final ParagraphConfigurator getParagraphConfigurator() {
        return this.paragraphConfigurator;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    protected final ParagraphsCommonData getParagraphsCommonData() {
        return this.paragraphsCommonData;
    }

    /* JADX INFO: renamed from: u */
    public final int m105236u() {
        return this.chapterTextProvider.m105815f();
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final Preferences getPrefs() {
        return this.prefs;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final ReaderUIState getReaderUIState() {
        return this.readerUIState;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final RecyclerView.RecycledViewPool getRecycledViewPool() {
        return this.recycledViewPool;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final Function1 getSendEvent() {
        return this.sendEvent;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final SpeakingController getSpeakingController() {
        return this.speakingController;
    }
}
