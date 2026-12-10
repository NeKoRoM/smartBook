package com.kursx.smartbook.search.p219vm;

import androidx.core.app.NotificationCompat;
import androidx.p504lifecycle.ViewModelKt;
import com.json.C13832nb;
import com.kursx.smartbook.p211db.book.ChapterModel;
import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.reader.provider.reader_model.EpubReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.Fb2ReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.OldFb2ReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.ReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.Sb2ReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.SbReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.TxtReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.p218vm.ReaderViewModel;
import com.kursx.smartbook.reader.provider.source.ChapterTextProvider;
import com.kursx.smartbook.search.SearchItem;
import com.kursx.smartbook.shared.BaseViewModel;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.services.UnityAdsConstants;
import dagger.assisted.AssistedFactory;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.SharedFlowKt;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001?BI\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ+\u0010 \u001a\u00020\u001a*\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u0002H\u0016¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\u001a\u0010:\u001a\u0006\u0012\u0002\b\u0003078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010>\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006@"}, m150671d2 = {"Lcom/kursx/smartbook/search/vm/SearchViewModel;", "Lcom/kursx/smartbook/shared/BaseViewModel;", "Lcom/kursx/smartbook/search/vm/SearchVMEvent;", "Lcom/kursx/smartbook/search/vm/SearchVMEffect;", "Lcom/kursx/smartbook/db/dao/BookmarksDao;", "bookmarksDao", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/reader/provider/reader_model/SbReaderUIState$Factory;", "sbReaderFactory", "Lcom/kursx/smartbook/reader/provider/reader_model/Sb2ReaderUIState$Factory;", "sb2ReaderFactory", "Lcom/kursx/smartbook/reader/provider/reader_model/TxtReaderUIState$Factory;", "txtReaderFactory", "Lcom/kursx/smartbook/reader/provider/reader_model/OldFb2ReaderUIState$Factory;", "oldFb2ReaderFactory", "Lcom/kursx/smartbook/reader/provider/reader_model/Fb2ReaderUIState$Factory;", "fb2ReaderFactory", "Lcom/kursx/smartbook/reader/provider/reader_model/EpubReaderUIState$Factory;", "epubReaderFactory", "<init>", "(Lcom/kursx/smartbook/db/dao/BookmarksDao;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/reader/provider/reader_model/SbReaderUIState$Factory;Lcom/kursx/smartbook/reader/provider/reader_model/Sb2ReaderUIState$Factory;Lcom/kursx/smartbook/reader/provider/reader_model/TxtReaderUIState$Factory;Lcom/kursx/smartbook/reader/provider/reader_model/OldFb2ReaderUIState$Factory;Lcom/kursx/smartbook/reader/provider/reader_model/Fb2ReaderUIState$Factory;Lcom/kursx/smartbook/reader/provider/reader_model/EpubReaderUIState$Factory;)V", "", "query", "", "fullSearch", "", "y", "(Ljava/lang/String;Z)V", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/kursx/smartbook/db/book/ChapterModel;", "chapterModel", "v", "(Lkotlinx/coroutines/CoroutineScope;Ljava/lang/String;Lcom/kursx/smartbook/db/book/ChapterModel;Z)V", NotificationCompat.CATEGORY_EVENT, "u", "(Lcom/kursx/smartbook/search/vm/SearchVMEvent;)V", "g", "Lcom/kursx/smartbook/db/dao/BookmarksDao;", "h", "Lcom/kursx/smartbook/prefs/Preferences;", "i", "Lcom/kursx/smartbook/reader/provider/reader_model/SbReaderUIState$Factory;", "j", "Lcom/kursx/smartbook/reader/provider/reader_model/Sb2ReaderUIState$Factory;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/reader/provider/reader_model/TxtReaderUIState$Factory;", "l", "Lcom/kursx/smartbook/reader/provider/reader_model/OldFb2ReaderUIState$Factory;", "m", "Lcom/kursx/smartbook/reader/provider/reader_model/Fb2ReaderUIState$Factory;", C13832nb.f102296q, "Lcom/kursx/smartbook/reader/provider/reader_model/EpubReaderUIState$Factory;", "o", "Lcom/kursx/smartbook/db/book/ChapterModel;", "Lcom/kursx/smartbook/reader/provider/reader_model/ReaderUIState;", TtmlNode.TAG_P, "Lcom/kursx/smartbook/reader/provider/reader_model/ReaderUIState;", "chapterReaderUIState", "Lkotlinx/coroutines/Job;", CampaignEx.JSON_KEY_AD_Q, "Lkotlinx/coroutines/Job;", "currentJob", "Factory", "search_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SearchViewModel extends BaseViewModel<SearchVMEvent, SearchVMEffect> {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final BookmarksDao bookmarksDao;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final SbReaderUIState.Factory sbReaderFactory;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Sb2ReaderUIState.Factory sb2ReaderFactory;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final TxtReaderUIState.Factory txtReaderFactory;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final OldFb2ReaderUIState.Factory oldFb2ReaderFactory;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Fb2ReaderUIState.Factory fb2ReaderFactory;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final EpubReaderUIState.Factory epubReaderFactory;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private ChapterModel chapterModel;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private ReaderUIState chapterReaderUIState;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private Job currentJob;

    /* JADX INFO: loaded from: classes.dex */
    @AssistedFactory
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"Lcom/kursx/smartbook/search/vm/SearchViewModel$Factory;", "", "Lcom/kursx/smartbook/search/vm/SearchViewModel;", "a", "()Lcom/kursx/smartbook/search/vm/SearchViewModel;", "search_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public interface Factory {
        /* JADX INFO: renamed from: a */
        SearchViewModel mo99724a();
    }

    public SearchViewModel(BookmarksDao bookmarksDao, Preferences prefs, SbReaderUIState.Factory sbReaderFactory, Sb2ReaderUIState.Factory sb2ReaderFactory, TxtReaderUIState.Factory txtReaderFactory, OldFb2ReaderUIState.Factory oldFb2ReaderFactory, Fb2ReaderUIState.Factory fb2ReaderFactory, EpubReaderUIState.Factory epubReaderFactory) {
        Intrinsics.m151744j(bookmarksDao, "bookmarksDao");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(sbReaderFactory, "sbReaderFactory");
        Intrinsics.m151744j(sb2ReaderFactory, "sb2ReaderFactory");
        Intrinsics.m151744j(txtReaderFactory, "txtReaderFactory");
        Intrinsics.m151744j(oldFb2ReaderFactory, "oldFb2ReaderFactory");
        Intrinsics.m151744j(fb2ReaderFactory, "fb2ReaderFactory");
        Intrinsics.m151744j(epubReaderFactory, "epubReaderFactory");
        this.bookmarksDao = bookmarksDao;
        this.prefs = prefs;
        this.sbReaderFactory = sbReaderFactory;
        this.sb2ReaderFactory = sb2ReaderFactory;
        this.txtReaderFactory = txtReaderFactory;
        this.oldFb2ReaderFactory = oldFb2ReaderFactory;
        this.fb2ReaderFactory = fb2ReaderFactory;
        this.epubReaderFactory = epubReaderFactory;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public final void m105999v(CoroutineScope coroutineScope, final String str, ChapterModel chapterModel, final boolean z2) {
        boolean z3;
        ArrayList arrayListM108742n = ExtensionsKt.m108742n(chapterModel.getBookmark().m101751d());
        final ArrayList arrayList = new ArrayList();
        int size = arrayListM108742n.size();
        if (1 <= size) {
            int i3 = 1;
            while (true) {
                arrayList.add(chapterModel.getBookEntity().m101702e(CollectionsKt.m151119f1(arrayListM108742n, i3)));
                if (i3 == size) {
                    break;
                } else {
                    i3++;
                }
            }
        }
        boolean z4 = false;
        final ChapterTextProvider chapterTextProviderM105677v = ReaderViewModel.INSTANCE.m105775a(this.prefs, this.epubReaderFactory, this.txtReaderFactory, this.sbReaderFactory, this.sb2ReaderFactory, this.oldFb2ReaderFactory, this.fb2ReaderFactory, chapterModel, SharedFlowKt.m159283b(0, 0, null, 7, null), ViewModelKt.m31475a(this)).m105677v();
        int iM105815f = chapterTextProviderM105677v.m105815f();
        for (int i4 = 0; i4 < iM105815f; i4++) {
            final String strM105816g = chapterTextProviderM105677v.m105816g(i4);
            if (StringsKt.m158003U(strM105816g, str, true)) {
                if (!CoroutineScopeKt.m158415i(coroutineScope)) {
                    return;
                }
                if (!z2 || z4) {
                    z3 = z4;
                } else {
                    m108183k(new Function0() { // from class: com.kursx.smartbook.search.vm.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SearchViewModel.m106000w(str, arrayList, z2);
                        }
                    });
                    z3 = true;
                }
                final int i5 = i4;
                m108183k(new Function0() { // from class: com.kursx.smartbook.search.vm.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SearchViewModel.m106001x(str, strM105816g, chapterTextProviderM105677v, i5, z2);
                    }
                });
                z4 = z3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static final SearchVMEffect m106000w(String str, ArrayList arrayList, boolean z2) {
        return new SearchVMEffect.ItemFound(new SearchItem(str, CollectionsKt.m151091E0(arrayList, UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, null, null, 0, null, null, 62, null), "", 0, z2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final SearchVMEffect m106001x(String str, String str2, ChapterTextProvider chapterTextProvider, int i3, boolean z2) {
        return new SearchVMEffect.ItemFound(new SearchItem(str, str2, CollectionsKt.m151091E0(chapterTextProvider.getChaptersPath(), UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, null, null, 0, null, null, 62, null), i3, z2));
    }

    /* JADX INFO: renamed from: y */
    private final void m106002y(String query, boolean fullSearch) {
        Job job = this.currentJob;
        if (job != null) {
            Job.DefaultImpls.m158513a(job, null, 1, null);
        }
        this.currentJob = BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(this), Dispatchers.m158454b(), null, new SearchViewModel$search$1(this, fullSearch, query, null), 2, null);
    }

    @Override // com.kursx.smartbook.shared.BaseViewModel
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void mo103456j(SearchVMEvent event) {
        Intrinsics.m151744j(event, "event");
        if (event instanceof SearchVMEvent.Start) {
            SearchVMEvent.Start start = (SearchVMEvent.Start) event;
            m106002y(start.getQuery(), start.getFullSearch());
        } else {
            if (!(event instanceof SearchVMEvent.InitBook)) {
                throw new NoWhenBranchMatchedException();
            }
            SearchVMEvent.InitBook initBook = (SearchVMEvent.InitBook) event;
            this.chapterModel = initBook.getChapterModel();
            this.chapterReaderUIState = initBook.getChapterReaderUIState();
        }
    }
}
