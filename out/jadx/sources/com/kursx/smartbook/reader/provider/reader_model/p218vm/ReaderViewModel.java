package com.kursx.smartbook.reader.provider.reader_model.p218vm;

import android.graphics.Bitmap;
import androidx.core.app.NotificationCompat;
import androidx.p504lifecycle.SavedStateHandle;
import androidx.p504lifecycle.ViewModelKt;
import com.json.C13588if;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.fb2.Binary;
import com.kursx.smartbook.colors.ColorPreferences;
import com.kursx.smartbook.common.FileExtension;
import com.kursx.smartbook.database.repository.KnownWordsRepository;
import com.kursx.smartbook.p211db.BookException;
import com.kursx.smartbook.p211db.SimpleBookException;
import com.kursx.smartbook.p211db.book.ChapterModel;
import com.kursx.smartbook.p211db.book.MirrorableModel;
import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.p211db.repository.RecommendationsRepository;
import com.kursx.smartbook.p211db.repository.WordsRepository;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.p211db.table.Bookmark;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.reader.controllers.ReadingTimeInteractor;
import com.kursx.smartbook.reader.provider.reader_model.BaseFactory;
import com.kursx.smartbook.reader.provider.reader_model.EpubReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.Fb2ReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.OldFb2ReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.ReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.Sb2ReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.SbReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.TxtReaderUIState;
import com.kursx.smartbook.reader.span.ReaderSpan;
import com.kursx.smartbook.shared.BaseViewModel;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.UiEffect;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.kursx.smartbook.translation.usecase.GoogleOfflineTranslator;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.BuildConfig;
import java.io.File;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 x2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002yzB\u008b\u0001\b\u0007\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J'\u0010,\u001a\u00020+2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(H\u0002¢\u0006\u0004\b,\u0010-J!\u00101\u001a\u00020+2\u0006\u0010/\u001a\u00020.2\b\u00100\u001a\u0004\u0018\u00010.H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u00020+2\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020+H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020+H\u0002¢\u0006\u0004\b9\u00108J\u000f\u0010:\u001a\u00020+H\u0002¢\u0006\u0004\b:\u00108J\u0011\u0010<\u001a\u0006\u0012\u0002\b\u00030;¢\u0006\u0004\b<\u0010=J\u0015\u0010?\u001a\u00020+2\u0006\u0010>\u001a\u00020&¢\u0006\u0004\b?\u0010@J\u0017\u0010B\u001a\u00020+2\u0006\u0010A\u001a\u00020\u0002H\u0016¢\u0006\u0004\bB\u0010CR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010b\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010e\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR \u0010i\u001a\u000e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010;0f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR!\u0010o\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030;0j8\u0006¢\u0006\f\n\u0004\bk\u0010l\u001a\u0004\bm\u0010nR\u0014\u0010s\u001a\u00020p8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR\u0011\u0010w\u001a\u00020t8F¢\u0006\u0006\u001a\u0004\bu\u0010v¨\u0006{"}, m150671d2 = {"Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel;", "Lcom/kursx/smartbook/shared/BaseViewModel;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderVMEvent;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect;", "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "Lcom/kursx/smartbook/reader/provider/reader_model/SbReaderUIState$Factory;", "sbReaderFactory", "Lcom/kursx/smartbook/reader/provider/reader_model/Sb2ReaderUIState$Factory;", "sb2ReaderFactory", "Lcom/kursx/smartbook/reader/provider/reader_model/TxtReaderUIState$Factory;", "txtReaderFactory", "Lcom/kursx/smartbook/reader/provider/reader_model/OldFb2ReaderUIState$Factory;", "oldFb2ReaderFactory", "Lcom/kursx/smartbook/reader/provider/reader_model/Fb2ReaderUIState$Factory;", "fb2ReaderFactory", "Lcom/kursx/smartbook/reader/provider/reader_model/EpubReaderUIState$Factory;", "epubReaderFactory", "Lcom/kursx/smartbook/db/dao/BookmarksDao;", "bookmarksDao", "Lcom/kursx/smartbook/db/dao/BooksDao;", "booksDao", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "recommendationsRepository", "Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "knownWordsRepository", "Lcom/kursx/smartbook/db/repository/WordsRepository;", "wordsRepository", "Lcom/kursx/smartbook/translation/usecase/GoogleOfflineTranslator;", "googleOfflineTranslator", "Lcom/kursx/smartbook/colors/ColorPreferences;", "colorPreferences", "Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "readingTimeRepository", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Lcom/kursx/smartbook/reader/provider/reader_model/SbReaderUIState$Factory;Lcom/kursx/smartbook/reader/provider/reader_model/Sb2ReaderUIState$Factory;Lcom/kursx/smartbook/reader/provider/reader_model/TxtReaderUIState$Factory;Lcom/kursx/smartbook/reader/provider/reader_model/OldFb2ReaderUIState$Factory;Lcom/kursx/smartbook/reader/provider/reader_model/Fb2ReaderUIState$Factory;Lcom/kursx/smartbook/reader/provider/reader_model/EpubReaderUIState$Factory;Lcom/kursx/smartbook/db/dao/BookmarksDao;Lcom/kursx/smartbook/db/dao/BooksDao;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/db/repository/RecommendationsRepository;Lcom/kursx/smartbook/database/repository/KnownWordsRepository;Lcom/kursx/smartbook/db/repository/WordsRepository;Lcom/kursx/smartbook/translation/usecase/GoogleOfflineTranslator;Lcom/kursx/smartbook/colors/ColorPreferences;Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;)V", "", C14170v8.h.f104147L, "", "isLast", "isAutoBookmark", "", "q0", "(IZZ)V", "", "text", "context", "A0", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/kursx/smartbook/reader/span/ReaderSpan;", "readerSpan", "Y", "(Lcom/kursx/smartbook/reader/span/ReaderSpan;)V", "o0", "()V", "t0", "y0", "Lcom/kursx/smartbook/reader/provider/reader_model/ReaderUIState;", "C0", "()Lcom/kursx/smartbook/reader/provider/reader_model/ReaderUIState;", "bookmarkId", "x0", "(I)V", NotificationCompat.CATEGORY_EVENT, "f0", "(Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderVMEvent;)V", "g", "Lcom/kursx/smartbook/reader/provider/reader_model/SbReaderUIState$Factory;", "h", "Lcom/kursx/smartbook/reader/provider/reader_model/Sb2ReaderUIState$Factory;", "i", "Lcom/kursx/smartbook/reader/provider/reader_model/TxtReaderUIState$Factory;", "j", "Lcom/kursx/smartbook/reader/provider/reader_model/OldFb2ReaderUIState$Factory;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/reader/provider/reader_model/Fb2ReaderUIState$Factory;", "l", "Lcom/kursx/smartbook/reader/provider/reader_model/EpubReaderUIState$Factory;", "m", "Lcom/kursx/smartbook/db/dao/BookmarksDao;", C13832nb.f102296q, "Lcom/kursx/smartbook/db/dao/BooksDao;", "o", "Lcom/kursx/smartbook/prefs/Preferences;", TtmlNode.TAG_P, "Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", CampaignEx.JSON_KEY_AD_Q, "Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "r", "Lcom/kursx/smartbook/db/repository/WordsRepository;", "s", "Lcom/kursx/smartbook/translation/usecase/GoogleOfflineTranslator;", "t", "Lcom/kursx/smartbook/colors/ColorPreferences;", "u", "I", "lastBookmarkPosition", "v", "Lcom/kursx/smartbook/reader/span/ReaderSpan;", "lastClickedSpan", "Lkotlinx/coroutines/flow/MutableStateFlow;", "w", "Lkotlinx/coroutines/flow/MutableStateFlow;", "_uiState", "Lkotlinx/coroutines/flow/Flow;", "x", "Lkotlinx/coroutines/flow/Flow;", "e0", "()Lkotlinx/coroutines/flow/Flow;", "uiState", "Lcom/kursx/smartbook/reader/controllers/ReadingTimeInteractor;", "y", "Lcom/kursx/smartbook/reader/controllers/ReadingTimeInteractor;", "readingTimeInteractor", "Lcom/kursx/smartbook/db/book/ChapterModel;", "d0", "()Lcom/kursx/smartbook/db/book/ChapterModel;", "chapterModel", "z", "ReaderVMEffect", "Companion", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ReaderViewModel extends BaseViewModel<ReaderVMEvent, ReaderVMEffect> {

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final SbReaderUIState.Factory sbReaderFactory;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Sb2ReaderUIState.Factory sb2ReaderFactory;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final TxtReaderUIState.Factory txtReaderFactory;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final OldFb2ReaderUIState.Factory oldFb2ReaderFactory;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Fb2ReaderUIState.Factory fb2ReaderFactory;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final EpubReaderUIState.Factory epubReaderFactory;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final BookmarksDao bookmarksDao;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final BooksDao booksDao;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final RecommendationsRepository recommendationsRepository;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final KnownWordsRepository knownWordsRepository;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final WordsRepository wordsRepository;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final GoogleOfflineTranslator googleOfflineTranslator;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final ColorPreferences colorPreferences;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private int lastBookmarkPosition;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private ReaderSpan lastClickedSpan;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final MutableStateFlow _uiState;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final Flow uiState;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final ReadingTimeInteractor readingTimeInteractor;

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jg\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u00192\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010 \u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b \u0010!¨\u0006\""}, m150671d2 = {"Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$Companion;", "", "<init>", "()V", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/reader/provider/reader_model/EpubReaderUIState$Factory;", "epubReaderFactory", "Lcom/kursx/smartbook/reader/provider/reader_model/TxtReaderUIState$Factory;", "txtReaderFactory", "Lcom/kursx/smartbook/reader/provider/reader_model/SbReaderUIState$Factory;", "sbReaderFactory", "Lcom/kursx/smartbook/reader/provider/reader_model/Sb2ReaderUIState$Factory;", "sb2ReaderFactory", "Lcom/kursx/smartbook/reader/provider/reader_model/OldFb2ReaderUIState$Factory;", "oldFb2ReaderFactory", "Lcom/kursx/smartbook/reader/provider/reader_model/Fb2ReaderUIState$Factory;", "fb2ReaderFactory", "Lcom/kursx/smartbook/db/book/ChapterModel;", "chapterModel", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect;", "effects", "Lkotlinx/coroutines/CoroutineScope;", "viewModelScope", "Lcom/kursx/smartbook/reader/provider/reader_model/ReaderUIState;", "a", "(Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/reader/provider/reader_model/EpubReaderUIState$Factory;Lcom/kursx/smartbook/reader/provider/reader_model/TxtReaderUIState$Factory;Lcom/kursx/smartbook/reader/provider/reader_model/SbReaderUIState$Factory;Lcom/kursx/smartbook/reader/provider/reader_model/Sb2ReaderUIState$Factory;Lcom/kursx/smartbook/reader/provider/reader_model/OldFb2ReaderUIState$Factory;Lcom/kursx/smartbook/reader/provider/reader_model/Fb2ReaderUIState$Factory;Lcom/kursx/smartbook/db/book/ChapterModel;Lkotlinx/coroutines/flow/MutableSharedFlow;Lkotlinx/coroutines/CoroutineScope;)Lcom/kursx/smartbook/reader/provider/reader_model/ReaderUIState;", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "Lcom/kursx/smartbook/db/table/Bookmark;", "bookmark", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/db/table/BookEntity;Lcom/kursx/smartbook/db/table/Bookmark;Lcom/kursx/smartbook/prefs/Preferences;)Lcom/kursx/smartbook/db/book/ChapterModel;", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final ReaderUIState m105775a(Preferences prefs, EpubReaderUIState.Factory epubReaderFactory, TxtReaderUIState.Factory txtReaderFactory, SbReaderUIState.Factory sbReaderFactory, Sb2ReaderUIState.Factory sb2ReaderFactory, OldFb2ReaderUIState.Factory oldFb2ReaderFactory, Fb2ReaderUIState.Factory fb2ReaderFactory, ChapterModel chapterModel, MutableSharedFlow effects, CoroutineScope viewModelScope) throws SimpleBookException {
            Intrinsics.m151744j(prefs, "prefs");
            Intrinsics.m151744j(epubReaderFactory, "epubReaderFactory");
            Intrinsics.m151744j(txtReaderFactory, "txtReaderFactory");
            Intrinsics.m151744j(sbReaderFactory, "sbReaderFactory");
            Intrinsics.m151744j(sb2ReaderFactory, "sb2ReaderFactory");
            Intrinsics.m151744j(oldFb2ReaderFactory, "oldFb2ReaderFactory");
            Intrinsics.m151744j(fb2ReaderFactory, "fb2ReaderFactory");
            Intrinsics.m151744j(chapterModel, "chapterModel");
            Intrinsics.m151744j(effects, "effects");
            Intrinsics.m151744j(viewModelScope, "viewModelScope");
            BookEntity bookEntity = chapterModel.getBookEntity();
            BaseFactory baseFactory = epubReaderFactory;
            if (!StringExtensionsKt.m108764c(bookEntity.getFilename(), FileExtension.EPUB.getValue())) {
                if (StringExtensionsKt.m108764c(bookEntity.getFilename(), FileExtension.TXT.getValue())) {
                    baseFactory = txtReaderFactory;
                } else if (StringExtensionsKt.m108764c(bookEntity.getFilename(), FileExtension.SB2.getValue()) || bookEntity.getIsWrapped()) {
                    baseFactory = sb2ReaderFactory;
                } else if (StringExtensionsKt.m108764c(bookEntity.getFilename(), FileExtension.SB.getValue())) {
                    baseFactory = sbReaderFactory;
                } else {
                    if (!bookEntity.m101672E()) {
                        throw new SimpleBookException(R.string.f117667X0, bookEntity);
                    }
                    baseFactory = prefs.m104950k(SBKey.SETTINGS_DISABLE_FB2_DIVIDING.f112683c.m104992b(bookEntity.getFilename()), false) ? fb2ReaderFactory : oldFb2ReaderFactory;
                }
            }
            return baseFactory.mo99549a(chapterModel, effects, viewModelScope);
        }

        /* JADX INFO: renamed from: b */
        public final ChapterModel m105776b(BookEntity bookEntity, Bookmark bookmark, Preferences prefs) {
            Intrinsics.m151744j(bookEntity, "bookEntity");
            Intrinsics.m151744j(bookmark, "bookmark");
            Intrinsics.m151744j(prefs, "prefs");
            return StringExtensionsKt.m108763b(bookEntity.getFilename(), FileExtension.SB2, FileExtension.SB, FileExtension.TXT) ? new MirrorableModel(prefs, bookEntity, bookmark) : new ChapterModel(prefs, bookEntity, bookmark);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0013\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0082\u0001\u0013\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'¨\u0006("}, m150671d2 = {"Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect;", "Lcom/kursx/smartbook/shared/UiEffect;", "ShowTutors", "EnableKeepScreenOn", "DisableKeepScreenOn", "HideTranslationLayout", "HideLoadingDialog", "ShowBottomSheetSwipeAnimation", "HideBookmark", "ShowBookmark", "NextChapter", "PrevChapter", "ShowErrorDialog", "RefreshHoldersWithWord", "ScrollToPosition", "TranslateText", "RedrawText", "ShowBitmap", "ShowFileImage", "ShowBinary", "RefreshKnownColors", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect$DisableKeepScreenOn;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect$EnableKeepScreenOn;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect$HideBookmark;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect$HideLoadingDialog;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect$HideTranslationLayout;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect$NextChapter;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect$PrevChapter;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect$RedrawText;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect$RefreshHoldersWithWord;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect$RefreshKnownColors;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect$ScrollToPosition;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect$ShowBinary;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect$ShowBitmap;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect$ShowBookmark;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect$ShowBottomSheetSwipeAnimation;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect$ShowErrorDialog;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect$ShowFileImage;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect$ShowTutors;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect$TranslateText;", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public interface ReaderVMEffect extends UiEffect {

        @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect$DisableKeepScreenOn;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final /* data */ class DisableKeepScreenOn implements ReaderVMEffect {

            /* JADX INFO: renamed from: a */
            public static final DisableKeepScreenOn f113896a = new DisableKeepScreenOn();

            private DisableKeepScreenOn() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof DisableKeepScreenOn);
            }

            public int hashCode() {
                return 786930100;
            }

            public String toString() {
                return "DisableKeepScreenOn";
            }
        }

        /* JADX INFO: loaded from: classes.dex */
        @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect$EnableKeepScreenOn;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final /* data */ class EnableKeepScreenOn implements ReaderVMEffect {

            /* JADX INFO: renamed from: a */
            public static final EnableKeepScreenOn f113897a = new EnableKeepScreenOn();

            private EnableKeepScreenOn() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof EnableKeepScreenOn);
            }

            public int hashCode() {
                return 1681014551;
            }

            public String toString() {
                return "EnableKeepScreenOn";
            }
        }

        /* JADX INFO: loaded from: classes12.dex */
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect$HideBookmark;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect;", "", C14170v8.h.f104147L, "<init>", "(I)V", "a", "I", "()I", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class HideBookmark implements ReaderVMEffect {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final int position;

            public HideBookmark(int i3) {
                this.position = i3;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final int getPosition() {
                return this.position;
            }
        }

        /* JADX INFO: loaded from: classes6.dex */
        @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect$HideLoadingDialog;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final /* data */ class HideLoadingDialog implements ReaderVMEffect {

            /* JADX INFO: renamed from: a */
            public static final HideLoadingDialog f113899a = new HideLoadingDialog();

            private HideLoadingDialog() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof HideLoadingDialog);
            }

            public int hashCode() {
                return -1345751266;
            }

            public String toString() {
                return "HideLoadingDialog";
            }
        }

        /* JADX INFO: loaded from: classes12.dex */
        @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect$HideTranslationLayout;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final /* data */ class HideTranslationLayout implements ReaderVMEffect {

            /* JADX INFO: renamed from: a */
            public static final HideTranslationLayout f113900a = new HideTranslationLayout();

            private HideTranslationLayout() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof HideTranslationLayout);
            }

            public int hashCode() {
                return -1661563467;
            }

            public String toString() {
                return "HideTranslationLayout";
            }
        }

        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect$NextChapter;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect;", "Lcom/kursx/smartbook/db/book/ChapterModel;", "chapterModel", "<init>", "(Lcom/kursx/smartbook/db/book/ChapterModel;)V", "a", "Lcom/kursx/smartbook/db/book/ChapterModel;", "()Lcom/kursx/smartbook/db/book/ChapterModel;", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class NextChapter implements ReaderVMEffect {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final ChapterModel chapterModel;

            public NextChapter(ChapterModel chapterModel) {
                Intrinsics.m151744j(chapterModel, "chapterModel");
                this.chapterModel = chapterModel;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final ChapterModel getChapterModel() {
                return this.chapterModel;
            }
        }

        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect$PrevChapter;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect;", "Lcom/kursx/smartbook/db/book/ChapterModel;", "chapterModel", "<init>", "(Lcom/kursx/smartbook/db/book/ChapterModel;)V", "a", "Lcom/kursx/smartbook/db/book/ChapterModel;", "()Lcom/kursx/smartbook/db/book/ChapterModel;", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class PrevChapter implements ReaderVMEffect {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final ChapterModel chapterModel;

            public PrevChapter(ChapterModel chapterModel) {
                Intrinsics.m151744j(chapterModel, "chapterModel");
                this.chapterModel = chapterModel;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final ChapterModel getChapterModel() {
                return this.chapterModel;
            }
        }

        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect$RedrawText;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect;", "", C14170v8.h.f104147L, "<init>", "(I)V", "a", "I", "()I", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class RedrawText implements ReaderVMEffect {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final int position;

            public RedrawText(int i3) {
                this.position = i3;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final int getPosition() {
                return this.position;
            }
        }

        /* JADX INFO: loaded from: classes.dex */
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect$RefreshHoldersWithWord;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect;", "", "word", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class RefreshHoldersWithWord implements ReaderVMEffect {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final String word;

            public RefreshHoldersWithWord(String word) {
                Intrinsics.m151744j(word, "word");
                this.word = word;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getWord() {
                return this.word;
            }
        }

        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect$RefreshKnownColors;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect;", "", "color", "<init>", "(I)V", "a", "I", "()I", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class RefreshKnownColors implements ReaderVMEffect {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final int color;

            public RefreshKnownColors(int i3) {
                this.color = i3;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final int getColor() {
                return this.color;
            }
        }

        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect$ScrollToPosition;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect;", "", C14170v8.h.f104147L, "<init>", "(I)V", "a", "I", "()I", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class ScrollToPosition implements ReaderVMEffect {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final int position;

            public ScrollToPosition(int i3) {
                this.position = i3;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final int getPosition() {
                return this.position;
            }
        }

        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect$ShowBinary;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect;", "Lcom/kursx/fb2/Binary;", BuildConfig.SDK_DEPENDENCY, "<init>", "(Lcom/kursx/fb2/Binary;)V", "a", "Lcom/kursx/fb2/Binary;", "()Lcom/kursx/fb2/Binary;", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class ShowBinary implements ReaderVMEffect {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final Binary binary;

            public ShowBinary(Binary binary) {
                Intrinsics.m151744j(binary, "binary");
                this.binary = binary;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final Binary getBinary() {
                return this.binary;
            }
        }

        /* JADX INFO: loaded from: classes.dex */
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect$ShowBitmap;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect;", "Landroid/graphics/Bitmap;", "bitmap", "<init>", "(Landroid/graphics/Bitmap;)V", "a", "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class ShowBitmap implements ReaderVMEffect {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final Bitmap bitmap;

            public ShowBitmap(Bitmap bitmap) {
                Intrinsics.m151744j(bitmap, "bitmap");
                this.bitmap = bitmap;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final Bitmap getBitmap() {
                return this.bitmap;
            }
        }

        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect$ShowBookmark;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect;", "", C14170v8.h.f104147L, "<init>", "(I)V", "a", "I", "()I", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class ShowBookmark implements ReaderVMEffect {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final int position;

            public ShowBookmark(int i3) {
                this.position = i3;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final int getPosition() {
                return this.position;
            }
        }

        /* JADX INFO: loaded from: classes6.dex */
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect$ShowBottomSheetSwipeAnimation;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect;", "", C13588if.f100689k, "<init>", "(Z)V", "a", "Z", "()Z", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class ShowBottomSheetSwipeAnimation implements ReaderVMEffect {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final boolean isVisible;

            public ShowBottomSheetSwipeAnimation(boolean z2) {
                this.isVisible = z2;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final boolean getIsVisible() {
                return this.isVisible;
            }
        }

        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect$ShowErrorDialog;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect;", "Lcom/kursx/smartbook/db/BookException;", "e", "<init>", "(Lcom/kursx/smartbook/db/BookException;)V", "a", "Lcom/kursx/smartbook/db/BookException;", "()Lcom/kursx/smartbook/db/BookException;", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class ShowErrorDialog implements ReaderVMEffect {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final BookException e;

            public ShowErrorDialog(BookException e3) {
                Intrinsics.m151744j(e3, "e");
                this.e = e3;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final BookException getE() {
                return this.e;
            }
        }

        /* JADX INFO: loaded from: classes10.dex */
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect$ShowFileImage;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect;", "Ljava/io/File;", C14170v8.h.f104164b, "<init>", "(Ljava/io/File;)V", "a", "Ljava/io/File;", "()Ljava/io/File;", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class ShowFileImage implements ReaderVMEffect {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final File file;

            public ShowFileImage(File file) {
                Intrinsics.m151744j(file, "file");
                this.file = file;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final File getFile() {
                return this.file;
            }
        }

        @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect$ShowTutors;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final /* data */ class ShowTutors implements ReaderVMEffect {

            /* JADX INFO: renamed from: a */
            public static final ShowTutors f113913a = new ShowTutors();

            private ShowTutors() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof ShowTutors);
            }

            public int hashCode() {
                return -1161322178;
            }

            public String toString() {
                return "ShowTutors";
            }
        }

        /* JADX INFO: loaded from: classes12.dex */
        @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\t\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect$TranslateText;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect;", "", "text", "context", "", "isWord", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "c", "Z", "()Z", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class TranslateText implements ReaderVMEffect {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final String text;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private final String context;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            private final boolean isWord;

            public TranslateText(String text, String context, boolean z2) {
                Intrinsics.m151744j(text, "text");
                Intrinsics.m151744j(context, "context");
                this.text = text;
                this.context = context;
                this.isWord = z2;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getContext() {
                return this.context;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getText() {
                return this.text;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final boolean getIsWord() {
                return this.isWord;
            }
        }
    }

    public ReaderViewModel(SavedStateHandle savedStateHandle, SbReaderUIState.Factory sbReaderFactory, Sb2ReaderUIState.Factory sb2ReaderFactory, TxtReaderUIState.Factory txtReaderFactory, OldFb2ReaderUIState.Factory oldFb2ReaderFactory, Fb2ReaderUIState.Factory fb2ReaderFactory, EpubReaderUIState.Factory epubReaderFactory, BookmarksDao bookmarksDao, BooksDao booksDao, Preferences prefs, RecommendationsRepository recommendationsRepository, KnownWordsRepository knownWordsRepository, WordsRepository wordsRepository, GoogleOfflineTranslator googleOfflineTranslator, ColorPreferences colorPreferences, ReadingTimeRepository readingTimeRepository) {
        Intrinsics.m151744j(savedStateHandle, "savedStateHandle");
        Intrinsics.m151744j(sbReaderFactory, "sbReaderFactory");
        Intrinsics.m151744j(sb2ReaderFactory, "sb2ReaderFactory");
        Intrinsics.m151744j(txtReaderFactory, "txtReaderFactory");
        Intrinsics.m151744j(oldFb2ReaderFactory, "oldFb2ReaderFactory");
        Intrinsics.m151744j(fb2ReaderFactory, "fb2ReaderFactory");
        Intrinsics.m151744j(epubReaderFactory, "epubReaderFactory");
        Intrinsics.m151744j(bookmarksDao, "bookmarksDao");
        Intrinsics.m151744j(booksDao, "booksDao");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(recommendationsRepository, "recommendationsRepository");
        Intrinsics.m151744j(knownWordsRepository, "knownWordsRepository");
        Intrinsics.m151744j(wordsRepository, "wordsRepository");
        Intrinsics.m151744j(googleOfflineTranslator, "googleOfflineTranslator");
        Intrinsics.m151744j(colorPreferences, "colorPreferences");
        Intrinsics.m151744j(readingTimeRepository, "readingTimeRepository");
        this.sbReaderFactory = sbReaderFactory;
        this.sb2ReaderFactory = sb2ReaderFactory;
        this.txtReaderFactory = txtReaderFactory;
        this.oldFb2ReaderFactory = oldFb2ReaderFactory;
        this.fb2ReaderFactory = fb2ReaderFactory;
        this.epubReaderFactory = epubReaderFactory;
        this.bookmarksDao = bookmarksDao;
        this.booksDao = booksDao;
        this.prefs = prefs;
        this.recommendationsRepository = recommendationsRepository;
        this.knownWordsRepository = knownWordsRepository;
        this.wordsRepository = wordsRepository;
        this.googleOfflineTranslator = googleOfflineTranslator;
        this.colorPreferences = colorPreferences;
        MutableStateFlow mutableStateFlowM159308a = StateFlowKt.m159308a(null);
        this._uiState = mutableStateFlowM159308a;
        this.uiState = FlowKt.m159125z(FlowKt.m159099c(mutableStateFlowM159308a));
        this.readingTimeInteractor = new ReadingTimeInteractor(prefs, readingTimeRepository, ViewModelKt.m31475a(this), new Function1() { // from class: com.kursx.smartbook.reader.provider.reader_model.vm.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReaderViewModel.m105762v0(this.f113967b, (ReaderViewModel.ReaderVMEffect) obj);
            }
        });
        Integer num = (Integer) savedStateHandle.m31433f("BOOKMARK_EXTRA");
        m105774x0(num != null ? num.intValue() : -1);
    }

    /* JADX INFO: renamed from: A0 */
    private final void m105708A0(final String text, final String context) {
        m105767y0();
        m108183k(new Function0() { // from class: com.kursx.smartbook.reader.provider.reader_model.vm.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReaderViewModel.m105710B0(text, context);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B0 */
    public static final ReaderVMEffect m105710B0(String str, String str2) {
        if (str2 == null) {
            str2 = "";
        }
        return new ReaderVMEffect.TranslateText(str, str2, false);
    }

    /* JADX INFO: renamed from: Y */
    private final void m105733Y(final ReaderSpan readerSpan) {
        String strM105882a = readerSpan.m105882a();
        ReaderSpan readerSpan2 = this.lastClickedSpan;
        boolean zM151739e = Intrinsics.m151739e(strM105882a, readerSpan2 != null ? readerSpan2.m105882a() : null);
        ReaderSpan readerSpan3 = this.lastClickedSpan;
        final Integer numValueOf = readerSpan3 != null ? Integer.valueOf(readerSpan3.getCom.ironsource.v8.h.L java.lang.String()) : null;
        ReaderSpan readerSpan4 = this.lastClickedSpan;
        if (readerSpan4 != null) {
            readerSpan4.m105888g(false);
        }
        this.lastClickedSpan = readerSpan;
        if (zM151739e) {
            this.lastClickedSpan = null;
            m108183k(new Function0() { // from class: com.kursx.smartbook.reader.provider.reader_model.vm.s
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ReaderViewModel.m105734Z();
                }
            });
        } else {
            readerSpan.m105888g(true);
            m108184l(ReaderVMEvent.SaveTime.f113865a);
            m108184l(new ReaderVMEvent.MoveBookmark(readerSpan.getCom.ironsource.v8.h.L java.lang.String(), readerSpan.getCom.ironsource.v8.h.L java.lang.String() == m105770C0().m105670o() - 1, false));
            m108183k(new Function0() { // from class: com.kursx.smartbook.reader.provider.reader_model.vm.t
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ReaderViewModel.m105735a0(readerSpan);
                }
            });
            if (numValueOf != null) {
                if (numValueOf.intValue() != readerSpan.getCom.ironsource.v8.h.L java.lang.String()) {
                    m108183k(new Function0() { // from class: com.kursx.smartbook.reader.provider.reader_model.vm.b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ReaderViewModel.m105736b0(numValueOf);
                        }
                    });
                }
            }
        }
        m108183k(new Function0() { // from class: com.kursx.smartbook.reader.provider.reader_model.vm.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReaderViewModel.m105737c0(readerSpan);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z */
    public static final ReaderVMEffect m105734Z() {
        return ReaderVMEffect.HideTranslationLayout.f113900a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public static final ReaderVMEffect m105735a0(ReaderSpan readerSpan) {
        return new ReaderVMEffect.TranslateText(readerSpan.getWord(), readerSpan.m105889h(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b0 */
    public static final ReaderVMEffect m105736b0(Integer num) {
        return new ReaderVMEffect.RedrawText(num.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c0 */
    public static final ReaderVMEffect m105737c0(ReaderSpan readerSpan) {
        return new ReaderVMEffect.RedrawText(readerSpan.getCom.ironsource.v8.h.L java.lang.String());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g0 */
    public static final ReaderVMEffect m105738g0(ReaderVMEvent readerVMEvent) {
        return new ReaderVMEffect.ShowBitmap(((ReaderVMEvent.ShowBitmap) readerVMEvent).getBitmap());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h0 */
    public static final ReaderVMEffect m105739h0(ReaderVMEvent readerVMEvent) {
        return new ReaderVMEffect.ShowBinary(((ReaderVMEvent.ShowBinary) readerVMEvent).getIo.appmetrica.analytics.BuildConfig.SDK_DEPENDENCY java.lang.String());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0 */
    public static final ReaderVMEffect m105740i0(ReaderVMEvent readerVMEvent) {
        return new ReaderVMEffect.ShowFileImage(((ReaderVMEvent.ShowFileImage) readerVMEvent).getCom.ironsource.v8.h.b java.lang.String());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j0 */
    public static final ReaderVMEffect m105741j0(ReaderViewModel readerViewModel) {
        return new ReaderVMEffect.PrevChapter(readerViewModel.m105771d0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k0 */
    public static final ReaderVMEffect m105742k0(ReaderVMEvent readerVMEvent) {
        return new ReaderVMEffect.ScrollToPosition(((ReaderVMEvent.ScrollToPosition) readerVMEvent).getCom.ironsource.v8.h.L java.lang.String());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l0 */
    public static final ReaderVMEffect m105743l0() {
        return ReaderVMEffect.EnableKeepScreenOn.f113897a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m0 */
    public static final ReaderVMEffect m105744m0(ReaderVMEvent readerVMEvent) {
        return new ReaderVMEffect.ShowBottomSheetSwipeAnimation(((ReaderVMEvent.ShowBottomSheetSwipeAnimation) readerVMEvent).getCom.ironsource.if.k java.lang.String());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n0 */
    public static final ReaderVMEffect m105746n0() {
        return ReaderVMEffect.ShowTutors.f113913a;
    }

    /* JADX INFO: renamed from: o0 */
    private final void m105748o0() {
        m105767y0();
        m108183k(new Function0() { // from class: com.kursx.smartbook.reader.provider.reader_model.vm.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReaderViewModel.m105750p0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p0 */
    public static final ReaderVMEffect m105750p0() {
        return ReaderVMEffect.HideTranslationLayout.f113900a;
    }

    /* JADX INFO: renamed from: q0 */
    private final void m105752q0(final int position, boolean isLast, boolean isAutoBookmark) {
        if (isAutoBookmark) {
            if (this.lastBookmarkPosition >= position) {
                return;
            }
        } else if (this.lastBookmarkPosition == position) {
            return;
        }
        m108184l(ReaderVMEvent.SaveTime.f113865a);
        BookmarksDao.DefaultImpls.m101424b(this.bookmarksDao, m105770C0().getChapterModel().getBookmark(), position, isLast, 0L, 8, null);
        m108183k(new Function0() { // from class: com.kursx.smartbook.reader.provider.reader_model.vm.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReaderViewModel.m105754r0(this.f113965b);
            }
        });
        if (isAutoBookmark) {
            BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(this), null, null, new ReaderViewModel$moveBookmark$2(this, position, null), 3, null);
        } else {
            m108183k(new Function0() { // from class: com.kursx.smartbook.reader.provider.reader_model.vm.h
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ReaderViewModel.m105756s0(position);
                }
            });
        }
        this.lastBookmarkPosition = position;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r0 */
    public static final ReaderVMEffect m105754r0(ReaderViewModel readerViewModel) {
        return new ReaderVMEffect.HideBookmark(readerViewModel.lastBookmarkPosition);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s0 */
    public static final ReaderVMEffect m105756s0(int i3) {
        return new ReaderVMEffect.ShowBookmark(i3);
    }

    /* JADX INFO: renamed from: t0 */
    private final void m105758t0() {
        final ReaderUIState readerUIStateM105770C0 = m105770C0();
        m108184l(new ReaderVMEvent.MoveBookmark(readerUIStateM105770C0.m105677v().m105815f() - 1, true, false));
        m108183k(new Function0() { // from class: com.kursx.smartbook.reader.provider.reader_model.vm.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReaderViewModel.m105760u0(readerUIStateM105770C0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u0 */
    public static final ReaderVMEffect m105760u0(ReaderUIState readerUIState) {
        return new ReaderVMEffect.NextChapter(readerUIState.getChapterModel());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v0 */
    public static final Unit m105762v0(ReaderViewModel readerViewModel, final ReaderVMEffect it) {
        Intrinsics.m151744j(it, "it");
        readerViewModel.m108183k(new Function0() { // from class: com.kursx.smartbook.reader.provider.reader_model.vm.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReaderViewModel.m105764w0(it);
            }
        });
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w0 */
    public static final ReaderVMEffect m105764w0(ReaderVMEffect readerVMEffect) {
        return readerVMEffect;
    }

    /* JADX INFO: renamed from: y0 */
    private final void m105767y0() {
        ReaderSpan readerSpan = this.lastClickedSpan;
        final Integer numValueOf = readerSpan != null ? Integer.valueOf(readerSpan.getCom.ironsource.v8.h.L java.lang.String()) : null;
        if (numValueOf != null) {
            ReaderSpan readerSpan2 = this.lastClickedSpan;
            if (readerSpan2 != null) {
                readerSpan2.m105888g(false);
            }
            this.lastClickedSpan = null;
            m108183k(new Function0() { // from class: com.kursx.smartbook.reader.provider.reader_model.vm.f
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ReaderViewModel.m105769z0(numValueOf);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z0 */
    public static final ReaderVMEffect m105769z0(Integer num) {
        return new ReaderVMEffect.RedrawText(num.intValue());
    }

    /* JADX INFO: renamed from: C0 */
    public final ReaderUIState m105770C0() {
        Object value = this._uiState.getValue();
        Intrinsics.m151741g(value);
        return (ReaderUIState) value;
    }

    /* JADX INFO: renamed from: d0 */
    public final ChapterModel m105771d0() {
        return m105770C0().getChapterModel();
    }

    /* JADX INFO: renamed from: e0, reason: from getter */
    public final Flow getUiState() {
        return this.uiState;
    }

    @Override // com.kursx.smartbook.shared.BaseViewModel
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public void mo103456j(final ReaderVMEvent event) {
        ChapterModel chapterModel;
        ChapterModel chapterModel2;
        ChapterModel chapterModel3;
        Intrinsics.m151744j(event, "event");
        if (event instanceof ReaderVMEvent.ShowBitmap) {
            m108183k(new Function0() { // from class: com.kursx.smartbook.reader.provider.reader_model.vm.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ReaderViewModel.m105738g0(event);
                }
            });
            return;
        }
        if (event instanceof ReaderVMEvent.ShowBinary) {
            m108183k(new Function0() { // from class: com.kursx.smartbook.reader.provider.reader_model.vm.l
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ReaderViewModel.m105739h0(event);
                }
            });
            return;
        }
        if (event instanceof ReaderVMEvent.ShowFileImage) {
            m108183k(new Function0() { // from class: com.kursx.smartbook.reader.provider.reader_model.vm.m
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ReaderViewModel.m105740i0(event);
                }
            });
            return;
        }
        if (event instanceof ReaderVMEvent.PrevChapter) {
            m108183k(new Function0() { // from class: com.kursx.smartbook.reader.provider.reader_model.vm.n
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ReaderViewModel.m105741j0(this.f113971b);
                }
            });
            return;
        }
        if (event instanceof ReaderVMEvent.ScrollToPosition) {
            m108183k(new Function0() { // from class: com.kursx.smartbook.reader.provider.reader_model.vm.o
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ReaderViewModel.m105742k0(event);
                }
            });
            return;
        }
        if (event instanceof ReaderVMEvent.ClickOnWord) {
            m105733Y(((ReaderVMEvent.ClickOnWord) event).getReaderSpan());
            return;
        }
        if (event instanceof ReaderVMEvent.HideTranslationLayout) {
            m105748o0();
            return;
        }
        if (event instanceof ReaderVMEvent.TranslateText) {
            ReaderVMEvent.TranslateText translateText = (ReaderVMEvent.TranslateText) event;
            m105708A0(translateText.getText(), translateText.getContext());
            return;
        }
        if (event instanceof ReaderVMEvent.NextChapter) {
            m105758t0();
            return;
        }
        if (event instanceof ReaderVMEvent.ResetClickedSpan) {
            m105767y0();
            return;
        }
        if (event instanceof ReaderVMEvent.MoveBookmark) {
            ReaderVMEvent.MoveBookmark moveBookmark = (ReaderVMEvent.MoveBookmark) event;
            m105752q0(moveBookmark.getAbsolutePosition(), moveBookmark.getIsLast(), moveBookmark.getIsAutoBookmark());
            return;
        }
        if (event instanceof ReaderVMEvent.ScheduleTimer) {
            m108183k(new Function0() { // from class: com.kursx.smartbook.reader.provider.reader_model.vm.p
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ReaderViewModel.m105743l0();
                }
            });
            this.readingTimeInteractor.m105361k();
            return;
        }
        if (event instanceof ReaderVMEvent.PauseTimer) {
            ReaderUIState readerUIState = (ReaderUIState) this._uiState.getValue();
            if (readerUIState == null || (chapterModel3 = readerUIState.getChapterModel()) == null) {
                return;
            }
            this.readingTimeInteractor.m105358g(chapterModel3.getBookEntity().m101713r());
            return;
        }
        if (event instanceof ReaderVMEvent.SaveTimeOnBind) {
            ReaderUIState readerUIState2 = (ReaderUIState) this._uiState.getValue();
            if (readerUIState2 == null || (chapterModel2 = readerUIState2.getChapterModel()) == null) {
                return;
            }
            this.readingTimeInteractor.m105360i(((ReaderVMEvent.SaveTimeOnBind) event).getCom.ironsource.v8.h.L java.lang.String(), chapterModel2.getBookEntity().m101713r());
            return;
        }
        if (event instanceof ReaderVMEvent.SaveTime) {
            ReaderUIState readerUIState3 = (ReaderUIState) this._uiState.getValue();
            if (readerUIState3 == null || (chapterModel = readerUIState3.getChapterModel()) == null) {
                return;
            }
            this.readingTimeInteractor.m105359h(chapterModel.getBookEntity().m101713r());
            return;
        }
        if (event instanceof ReaderVMEvent.ShowBottomSheetSwipeAnimation) {
            m108183k(new Function0() { // from class: com.kursx.smartbook.reader.provider.reader_model.vm.q
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ReaderViewModel.m105744m0(event);
                }
            });
        } else {
            if (!(event instanceof ReaderVMEvent.ShowTutors)) {
                throw new NoWhenBranchMatchedException();
            }
            m108183k(new Function0() { // from class: com.kursx.smartbook.reader.provider.reader_model.vm.r
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ReaderViewModel.m105746n0();
                }
            });
        }
    }

    /* JADX INFO: renamed from: x0 */
    public final void m105774x0(int bookmarkId) {
        MutableSharedFlow mutableSharedFlowM159283b = SharedFlowKt.m159283b(0, 0, null, 7, null);
        BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(this), EmptyCoroutineContext.f175698b, null, new ReaderViewModel$refreshData$$inlined$launchAndCollect$default$1(mutableSharedFlowM159283b, null, this), 2, null);
        BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(this), Dispatchers.m158454b(), null, new ReaderViewModel$refreshData$2(this, bookmarkId, mutableSharedFlowM159283b, null), 2, null);
        BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(this), null, null, new ReaderViewModel$refreshData$3(this, null), 3, null);
    }
}
