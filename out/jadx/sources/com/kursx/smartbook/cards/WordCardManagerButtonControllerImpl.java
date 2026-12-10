package com.kursx.smartbook.cards;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.appcompat.widget.ListPopupWindow;
import androidx.core.os.BundleKt;
import androidx.fragment.app.FragmentActivity;
import com.json.C13832nb;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.dao.WordSelector;
import com.kursx.smartbook.p211db.dao.WordsDao;
import com.kursx.smartbook.p211db.repository.WordsRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.DestinationActivity;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.dto.CardCreatorContractDto;
import com.kursx.smartbook.shared.dto.CardEditorContractDto;
import com.kursx.smartbook.shared.dto.TranslationResponse;
import com.kursx.smartbook.shared.dto.TranslationVariantDto;
import com.kursx.smartbook.shared.dto.WordCard;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.translation.SavedWordsPopupAdapter;
import com.kursx.smartbook.translation.TranslationManager;
import com.kursx.smartbook.translation.WordCardManagerButtonController;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.hilt.android.scopes.ActivityScoped;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes7.dex */
@ActivityScoped
@Metadata(m150670d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001Bo\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010!\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b!\u0010\"J#\u0010&\u001a\u00020 2\b\u0010#\u001a\u0004\u0018\u00010\u001c2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b&\u0010'Jr\u00109\u001a\b\u0012\u0004\u0012\u000208072\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\u001c2\b\u0010+\u001a\u0004\u0018\u00010\u001c2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u0002002\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020 022\f\u00105\u001a\b\u0012\u0004\u0012\u00020 042\u0006\u00106\u001a\u00020(H\u0096@¢\u0006\u0004\b9\u0010:J%\u0010<\u001a\u00020 2\u0006\u0010/\u001a\u00020.2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020807H\u0002¢\u0006\u0004\b<\u0010=JW\u0010>\u001a\u00020 2\u0006\u0010)\u001a\u00020(2\f\u0010;\u001a\b\u0012\u0004\u0012\u000208072\u0006\u0010*\u001a\u00020\u001c2\b\u0010+\u001a\u0004\u0018\u00010\u001c2\u0006\u00101\u001a\u0002002\u0006\u00106\u001a\u00020(2\u000e\b\u0002\u00105\u001a\b\u0012\u0004\u0012\u00020 04H\u0002¢\u0006\u0004\b>\u0010?JU\u0010A\u001a\u00020 2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\u001c2\b\u0010+\u001a\u0004\u0018\u00010\u001c2\u0006\u0010@\u001a\u0002002\f\u0010;\u001a\b\u0012\u0004\u0012\u000208072\u0006\u00106\u001a\u00020(2\f\u00105\u001a\b\u0012\u0004\u0012\u00020 04H\u0002¢\u0006\u0004\bA\u0010BJ\u001a\u0010E\u001a\u0004\u0018\u0001082\u0006\u0010D\u001a\u00020CH\u0082@¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\u00020 2\u0006\u0010*\u001a\u00020\u001cH\u0002¢\u0006\u0004\bG\u0010HR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010IR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010JR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010KR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R.\u0010a\u001a\u001c\u0012\u0004\u0012\u00020\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020C0^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R \u0010e\u001a\u000e\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020b028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR\u0018\u0010%\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010#\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010iR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010iR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010i¨\u0006m"}, m150671d2 = {"Lcom/kursx/smartbook/cards/WordCardManagerButtonControllerImpl;", "Lcom/kursx/smartbook/translation/WordCardManagerButtonController;", "Landroidx/fragment/app/FragmentActivity;", "activity", "Landroid/content/Context;", "context", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lcom/kursx/smartbook/db/dao/WordsDao;", "wordsDao", "Lcom/kursx/smartbook/db/repository/WordsRepository;", "wordsRepository", "Lcom/kursx/smartbook/shared/preferences/Colors;", "colors", "Lcom/kursx/smartbook/shared/StringResource;", "stringResource", "Lcom/kursx/smartbook/common/files/FilesManager;", "filesManager", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/db/dao/WordSelector;", "wordSelector", "Lcom/kursx/smartbook/shared/routing/Router;", "router", "Lcom/kursx/smartbook/translation/TranslationManager;", "translationManager", "<init>", "(Landroidx/fragment/app/FragmentActivity;Landroid/content/Context;Lkotlinx/coroutines/CoroutineScope;Lcom/kursx/smartbook/db/dao/WordsDao;Lcom/kursx/smartbook/db/repository/WordsRepository;Lcom/kursx/smartbook/shared/preferences/Colors;Lcom/kursx/smartbook/shared/StringResource;Lcom/kursx/smartbook/common/files/FilesManager;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/db/dao/WordSelector;Lcom/kursx/smartbook/shared/routing/Router;Lcom/kursx/smartbook/translation/TranslationManager;)V", "", "language", "bookName", "chapterName", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "wordContext", "Lcom/kursx/smartbook/shared/dto/TranslationResponse;", "translationResponse", "c", "(Ljava/lang/String;Lcom/kursx/smartbook/shared/dto/TranslationResponse;)V", "", "recolor", "text", "partOfSpeech", "Landroid/widget/ProgressBar;", "progressBar", "Landroid/widget/ImageView;", "addButton", "Landroid/view/View;", "popupAnchor", "Lkotlin/Function1;", "quickSaveCompleted", "Lkotlin/Function0;", "activityOpened", "allTranslationsButton", "", "Lcom/kursx/smartbook/shared/dto/WordCard;", "a", "(ZLjava/lang/String;Ljava/lang/String;Landroid/widget/ProgressBar;Landroid/widget/ImageView;Landroid/view/View;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "translationsFromDB", "A", "(Landroid/widget/ImageView;Ljava/util/List;)V", "z", "(ZLjava/util/List;Ljava/lang/String;Ljava/lang/String;Landroid/view/View;ZLkotlin/jvm/functions/Function0;)V", "anchorView", "C", "(ZLjava/lang/String;Ljava/lang/String;Landroid/view/View;Ljava/util/List;ZLkotlin/jvm/functions/Function0;)V", "Lcom/kursx/smartbook/shared/dto/CardCreatorContractDto;", "dto", "B", "(Lcom/kursx/smartbook/shared/dto/CardCreatorContractDto;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "E", "(Ljava/lang/String;)V", "Landroidx/fragment/app/FragmentActivity;", "Landroid/content/Context;", "Lkotlinx/coroutines/CoroutineScope;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/db/dao/WordsDao;", "e", "Lcom/kursx/smartbook/db/repository/WordsRepository;", "f", "Lcom/kursx/smartbook/shared/preferences/Colors;", "g", "Lcom/kursx/smartbook/shared/StringResource;", "h", "Lcom/kursx/smartbook/common/files/FilesManager;", "i", "Lcom/kursx/smartbook/prefs/Preferences;", "j", "Lcom/kursx/smartbook/db/dao/WordSelector;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/shared/routing/Router;", "l", "Lcom/kursx/smartbook/translation/TranslationManager;", "Lkotlin/Function3;", "m", "Lkotlin/jvm/functions/Function3;", "creatingDto", "Lcom/kursx/smartbook/shared/dto/CardEditorContractDto;", C13832nb.f102296q, "Lkotlin/jvm/functions/Function1;", "editingDto", "o", "Lcom/kursx/smartbook/shared/dto/TranslationResponse;", TtmlNode.TAG_P, "Ljava/lang/String;", CampaignEx.JSON_KEY_AD_Q, "r", "s", "cards_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class WordCardManagerButtonControllerImpl implements WordCardManagerButtonController {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final FragmentActivity activity;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final CoroutineScope coroutineScope;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final WordsDao wordsDao;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final WordsRepository wordsRepository;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Colors colors;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final StringResource stringResource;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final FilesManager filesManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final WordSelector wordSelector;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Router router;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final TranslationManager translationManager;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Function3 creatingDto;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final Function1 editingDto;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private TranslationResponse translationResponse;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private String language;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private String wordContext;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private String bookName;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private String chapterName;

    public WordCardManagerButtonControllerImpl(FragmentActivity activity, Context context, CoroutineScope coroutineScope, WordsDao wordsDao, WordsRepository wordsRepository, Colors colors, StringResource stringResource, FilesManager filesManager, Preferences prefs, WordSelector wordSelector, Router router, TranslationManager translationManager) {
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(coroutineScope, "coroutineScope");
        Intrinsics.m151744j(wordsDao, "wordsDao");
        Intrinsics.m151744j(wordsRepository, "wordsRepository");
        Intrinsics.m151744j(colors, "colors");
        Intrinsics.m151744j(stringResource, "stringResource");
        Intrinsics.m151744j(filesManager, "filesManager");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(wordSelector, "wordSelector");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(translationManager, "translationManager");
        this.activity = activity;
        this.context = context;
        this.coroutineScope = coroutineScope;
        this.wordsDao = wordsDao;
        this.wordsRepository = wordsRepository;
        this.colors = colors;
        this.stringResource = stringResource;
        this.filesManager = filesManager;
        this.prefs = prefs;
        this.wordSelector = wordSelector;
        this.router = router;
        this.translationManager = translationManager;
        this.creatingDto = new Function3() { // from class: com.kursx.smartbook.cards.g
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return WordCardManagerButtonControllerImpl.m100629x(this.f106604b, (String) obj, (String) obj2, ((Boolean) obj3).booleanValue());
            }
        };
        this.editingDto = new Function1() { // from class: com.kursx.smartbook.cards.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WordCardManagerButtonControllerImpl.m100630y(this.f106605b, (WordCard) obj);
            }
        };
        this.language = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public final void m100604A(ImageView addButton, List translationsFromDB) {
        ViewExtensionsKt.m108797r(addButton);
        addButton.setImageResource(translationsFromDB.isEmpty() ? com.kursx.smartbook.res.R.drawable.f114240U : com.kursx.smartbook.translation.R.drawable.f119731c);
        Colors colors = this.colors;
        Context context = addButton.getContext();
        Intrinsics.m151743i(context, "getContext(...)");
        addButton.setColorFilter(colors.m108899c(context), PorterDuff.Mode.SRC_IN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public final Object m100605B(CardCreatorContractDto cardCreatorContractDto, Continuation continuation) {
        return BuildersKt.m158288g(Dispatchers.m158454b(), new WordCardManagerButtonControllerImpl$saveWord$2(this, cardCreatorContractDto, null), continuation);
    }

    /* JADX INFO: renamed from: C */
    private final void m100606C(final boolean recolor, final String text, final String partOfSpeech, View anchorView, final List translationsFromDB, final boolean allTranslationsButton, final Function0 activityOpened) {
        List list = translationsFromDB;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((WordCard) it.next()).m108683d());
        }
        List listU0 = CollectionsKt.m151107U0(arrayList, this.stringResource.invoke(com.kursx.smartbook.shared.R.string.f117693a, new Object[0]));
        final ListPopupWindow listPopupWindow = new ListPopupWindow(anchorView.getContext());
        listPopupWindow.m1630C(anchorView);
        Colors colors = this.colors;
        FilesManager filesManager = this.filesManager;
        Preferences preferences = this.prefs;
        Context context = anchorView.getContext();
        Intrinsics.m151743i(context, "getContext(...)");
        listPopupWindow.mo1446o(new SavedWordsPopupAdapter(colors, filesManager, preferences, context, com.kursx.smartbook.shared.R.layout.f117453l, listU0));
        listPopupWindow.m1638K(new AdapterView.OnItemClickListener() { // from class: com.kursx.smartbook.cards.i
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i3, long j3) {
                WordCardManagerButtonControllerImpl.m100607D(translationsFromDB, recolor, this, text, partOfSpeech, allTranslationsButton, listPopupWindow, activityOpened, adapterView, view, i3, j3);
            }
        });
        listPopupWindow.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public static final void m100607D(List list, boolean z2, WordCardManagerButtonControllerImpl wordCardManagerButtonControllerImpl, String str, String str2, boolean z3, ListPopupWindow listPopupWindow, Function0 function0, AdapterView adapterView, View view, int i3, long j3) {
        if (((WordCard) CollectionsKt.m151154x0(list, i3)) != null) {
            wordCardManagerButtonControllerImpl.activity.startActivity(new CardEditorContract(z2).mo417a(wordCardManagerButtonControllerImpl.activity, (CardEditorContractDto) wordCardManagerButtonControllerImpl.editingDto.invoke(list.get(i3))));
        } else if (wordCardManagerButtonControllerImpl.translationResponse != null) {
            wordCardManagerButtonControllerImpl.activity.startActivity(new CardCreatorContract(z2).mo417a(wordCardManagerButtonControllerImpl.activity, (CardCreatorContractDto) wordCardManagerButtonControllerImpl.creatingDto.invoke(str, str2, Boolean.valueOf(z3))));
        } else {
            wordCardManagerButtonControllerImpl.m100608E(str);
        }
        listPopupWindow.dismiss();
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public final void m100608E(String text) {
        Router.DefaultImpls.m108934c(this.router, DestinationActivity.ExternalTranslator.f117278b, BundleKt.m27422b(TuplesKt.m150704a("TEXT", text), TuplesKt.m150704a("LANG_EXTRA", this.language), TuplesKt.m150704a("BOOK_EXTRA", this.bookName), TuplesKt.m150704a("CHAPTER_EXTRA", this.chapterName)), false, false, null, 28, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: x */
    public static final CardCreatorContractDto m100629x(WordCardManagerButtonControllerImpl wordCardManagerButtonControllerImpl, String text, String str, boolean z2) {
        TranslationVariantDto translationVariantDto;
        ArrayList arrayListMo106153d;
        ArrayList arrayListMo106153d2;
        Object next;
        Intrinsics.m151744j(text, "text");
        TranslationResponse translationResponse = wordCardManagerButtonControllerImpl.translationResponse;
        Object obj = null;
        if (translationResponse == null || (arrayListMo106153d2 = translationResponse.mo106153d(text)) == null) {
            translationVariantDto = null;
        } else {
            Iterator it = arrayListMo106153d2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                TranslationVariantDto translationVariantDto2 = (TranslationVariantDto) next;
                if (str != null && Intrinsics.m151739e(translationVariantDto2.getPartOfSpeech(), str)) {
                    break;
                }
            }
            translationVariantDto = (TranslationVariantDto) next;
        }
        if (translationVariantDto != null) {
            return new CardCreatorContractDto(text, wordCardManagerButtonControllerImpl.language, null, wordCardManagerButtonControllerImpl.wordContext, wordCardManagerButtonControllerImpl.bookName, wordCardManagerButtonControllerImpl.chapterName, translationVariantDto, null, 132, null);
        }
        TranslationResponse translationResponse2 = wordCardManagerButtonControllerImpl.translationResponse;
        if (translationResponse2 != null && (arrayListMo106153d = translationResponse2.mo106153d(text)) != null) {
            for (Object obj2 : arrayListMo106153d) {
                if (Intrinsics.m151739e(((TranslationVariantDto) obj2).getPartOfSpeech(), str)) {
                    obj = obj2;
                    break;
                }
            }
            obj = (TranslationVariantDto) obj;
        }
        TranslationVariantDto translationVariantDto3 = obj;
        return (z2 || translationVariantDto3 == 0) ? new CardCreatorContractDto(text, wordCardManagerButtonControllerImpl.language, wordCardManagerButtonControllerImpl.translationResponse, wordCardManagerButtonControllerImpl.wordContext, wordCardManagerButtonControllerImpl.bookName, wordCardManagerButtonControllerImpl.chapterName, null, null, PsExtractor.AUDIO_STREAM, null) : new CardCreatorContractDto(text, wordCardManagerButtonControllerImpl.language, null, wordCardManagerButtonControllerImpl.wordContext, wordCardManagerButtonControllerImpl.bookName, wordCardManagerButtonControllerImpl.chapterName, translationVariantDto3, null, 132, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public static final CardEditorContractDto m100630y(WordCardManagerButtonControllerImpl wordCardManagerButtonControllerImpl, WordCard translationFromDB) {
        Intrinsics.m151744j(translationFromDB, "translationFromDB");
        return new CardEditorContractDto(translationFromDB, wordCardManagerButtonControllerImpl.translationResponse, wordCardManagerButtonControllerImpl.wordContext, wordCardManagerButtonControllerImpl.bookName, wordCardManagerButtonControllerImpl.chapterName, null, 32, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public final void m100631z(boolean recolor, List translationsFromDB, String text, String partOfSpeech, View popupAnchor, boolean allTranslationsButton, Function0 activityOpened) {
        if (translationsFromDB.size() == 1) {
            this.activity.startActivity(new CardEditorContract(recolor).mo417a(this.activity, (CardEditorContractDto) this.editingDto.invoke(CollectionsKt.m151148u0(translationsFromDB))));
            activityOpened.invoke();
        } else if (translationsFromDB.size() > 1) {
            m100606C(recolor, text, partOfSpeech, popupAnchor, translationsFromDB, allTranslationsButton, activityOpened);
        }
    }

    @Override // com.kursx.smartbook.translation.WordCardManagerButtonController
    /* JADX INFO: renamed from: a */
    public Object mo100632a(boolean z2, String str, String str2, ProgressBar progressBar, ImageView imageView, View view, Function1 function1, Function0 function0, boolean z3, Continuation continuation) {
        return BuildersKt.m158288g(Dispatchers.m158455c(), new WordCardManagerButtonControllerImpl$updateButton$2(str2, this, str, imageView, z2, view, z3, function0, progressBar, function1, null), continuation);
    }

    @Override // com.kursx.smartbook.translation.WordCardManagerButtonController
    /* JADX INFO: renamed from: b */
    public void mo100633b(String language, String bookName, String chapterName) {
        Intrinsics.m151744j(language, "language");
        this.language = language;
        this.bookName = bookName;
        this.chapterName = chapterName;
    }

    @Override // com.kursx.smartbook.translation.WordCardManagerButtonController
    /* JADX INFO: renamed from: c */
    public void mo100634c(String wordContext, TranslationResponse translationResponse) {
        this.wordContext = wordContext;
        this.translationResponse = translationResponse;
    }
}
