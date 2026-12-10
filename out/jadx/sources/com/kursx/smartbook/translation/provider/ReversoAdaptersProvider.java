package com.kursx.smartbook.translation.provider;

import android.content.Context;
import android.os.Bundle;
import com.json.C13371cr;
import com.json.C13832nb;
import com.kursx.smartbook.database.repository.KnownWordsRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.ServerTranslation;
import com.kursx.smartbook.server.reverso.ReversoResponse;
import com.kursx.smartbook.shared.DestinationActivity;
import com.kursx.smartbook.shared.IFonts;
import com.kursx.smartbook.shared.WordTop;
import com.kursx.smartbook.shared.dto.CardCreatorContractDto;
import com.kursx.smartbook.shared.dto.CardEditorContractDto;
import com.kursx.smartbook.shared.dto.TranslationDto;
import com.kursx.smartbook.shared.dto.TranslationResponse;
import com.kursx.smartbook.shared.dto.TranslationVariantDto;
import com.kursx.smartbook.shared.dto.WordCard;
import com.kursx.smartbook.shared.extensions.BundleExtensionsKt;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.preferences.TextPreferences;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.translation.WordCardManagerButtonController;
import com.kursx.smartbook.translation.adapter.HeaderItem;
import com.kursx.smartbook.translation.adapter.HorizontalItem;
import com.kursx.smartbook.translation.adapter.SuggestionsAdapter;
import com.kursx.smartbook.translation.adapter.TranslationAdapter;
import com.kursx.smartbook.translation.adapter.TranslationBodyItem;
import com.kursx.smartbook.translation.adapter.TranslationHeaderItem;
import com.kursx.smartbook.translation.provider.ReversoAdaptersProvider;
import com.kursx.smartbook.words.count.BookWordsDto;
import com.kursx.smartbook.words.count.WordsCountViewModel;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.assisted.AssistedFactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001MBq\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00106\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00108\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00101R\u0016\u0010:\u001a\u0004\u0018\u00010/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00101R\u0016\u0010<\u001a\u0004\u0018\u00010/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00101R\u0016\u0010>\u001a\u0004\u0018\u00010/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00101R.\u0010F\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020@0?8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\b4\u0010ER\u0011\u0010I\u001a\u00020G8F¢\u0006\u0006\u001a\u0004\b0\u0010HR\u0011\u0010L\u001a\u00020J8F¢\u0006\u0006\u001a\u0004\b-\u0010K¨\u0006N"}, m150671d2 = {"Lcom/kursx/smartbook/translation/provider/ReversoAdaptersProvider;", "", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/server/ServerTranslation;", "serverTranslation", "Landroid/os/Bundle;", "arguments", "Lcom/kursx/smartbook/words/count/WordsCountViewModel;", "wordsCountViewModel", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lcom/kursx/smartbook/shared/IFonts;", "fonts", "Lcom/kursx/smartbook/shared/preferences/Colors;", "colors", "Lcom/kursx/smartbook/shared/routing/Router;", "router", "Lcom/kursx/smartbook/prefs/Preferences;", "preferences", "Ljavax/inject/Provider;", "Lcom/kursx/smartbook/translation/WordCardManagerButtonController;", "wordCardManagerButtonController", "Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "knownWordsRepository", "<init>", "(Landroid/content/Context;Lcom/kursx/smartbook/server/ServerTranslation;Landroid/os/Bundle;Lcom/kursx/smartbook/words/count/WordsCountViewModel;Lkotlinx/coroutines/CoroutineScope;Lcom/kursx/smartbook/shared/IFonts;Lcom/kursx/smartbook/shared/preferences/Colors;Lcom/kursx/smartbook/shared/routing/Router;Lcom/kursx/smartbook/prefs/Preferences;Ljavax/inject/Provider;Lcom/kursx/smartbook/database/repository/KnownWordsRepository;)V", "a", "Landroid/content/Context;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/os/Bundle;", "c", "Lcom/kursx/smartbook/words/count/WordsCountViewModel;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlinx/coroutines/CoroutineScope;", "e", "Lcom/kursx/smartbook/shared/IFonts;", "f", "Lcom/kursx/smartbook/shared/preferences/Colors;", "g", "Lcom/kursx/smartbook/shared/routing/Router;", "h", "Lcom/kursx/smartbook/prefs/Preferences;", "i", "Ljavax/inject/Provider;", "j", "Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "", CampaignEx.JSON_KEY_AD_K, "Ljava/lang/String;", "text", "Lcom/kursx/smartbook/server/reverso/ReversoResponse;", "l", "Lcom/kursx/smartbook/server/reverso/ReversoResponse;", C13371cr.f99728n, "m", "language", C13832nb.f102296q, "filename", "o", "bookName", TtmlNode.TAG_P, "chapterName", "Lkotlin/Function1;", "", CampaignEx.JSON_KEY_AD_Q, "Lkotlin/jvm/functions/Function1;", "getTranslateWord", "()Lkotlin/jvm/functions/Function1;", "(Lkotlin/jvm/functions/Function1;)V", "translateWord", "Lcom/kursx/smartbook/translation/adapter/TranslationAdapter;", "()Lcom/kursx/smartbook/translation/adapter/TranslationAdapter;", "translationsAdapter", "Lcom/kursx/smartbook/translation/adapter/SuggestionsAdapter;", "()Lcom/kursx/smartbook/translation/adapter/SuggestionsAdapter;", "suggestionsAdapter", "Factory", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ReversoAdaptersProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Bundle arguments;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final WordsCountViewModel wordsCountViewModel;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final CoroutineScope coroutineScope;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final IFonts fonts;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Colors colors;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Router router;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Preferences preferences;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Provider wordCardManagerButtonController;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final KnownWordsRepository knownWordsRepository;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final String text;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final ReversoResponse response;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final String language;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final String filename;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final String bookName;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final String chapterName;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private Function1 translateWord;

    @AssistedFactory
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Lcom/kursx/smartbook/translation/provider/ReversoAdaptersProvider$Factory;", "", "Landroid/content/Context;", "context", "Landroid/os/Bundle;", "arguments", "Lcom/kursx/smartbook/server/ServerTranslation;", "serverTranslation", "Lcom/kursx/smartbook/words/count/WordsCountViewModel;", "wordsCountViewModel", "Lcom/kursx/smartbook/translation/provider/ReversoAdaptersProvider;", "a", "(Landroid/content/Context;Landroid/os/Bundle;Lcom/kursx/smartbook/server/ServerTranslation;Lcom/kursx/smartbook/words/count/WordsCountViewModel;)Lcom/kursx/smartbook/translation/provider/ReversoAdaptersProvider;", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public interface Factory {
        /* JADX INFO: renamed from: a */
        ReversoAdaptersProvider mo99718a(Context context, Bundle arguments, ServerTranslation serverTranslation, WordsCountViewModel wordsCountViewModel);
    }

    public ReversoAdaptersProvider(Context context, ServerTranslation serverTranslation, Bundle arguments, WordsCountViewModel wordsCountViewModel, CoroutineScope coroutineScope, IFonts fonts, Colors colors, Router router, Preferences preferences, Provider wordCardManagerButtonController, KnownWordsRepository knownWordsRepository) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(serverTranslation, "serverTranslation");
        Intrinsics.m151744j(arguments, "arguments");
        Intrinsics.m151744j(wordsCountViewModel, "wordsCountViewModel");
        Intrinsics.m151744j(coroutineScope, "coroutineScope");
        Intrinsics.m151744j(fonts, "fonts");
        Intrinsics.m151744j(colors, "colors");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(preferences, "preferences");
        Intrinsics.m151744j(wordCardManagerButtonController, "wordCardManagerButtonController");
        Intrinsics.m151744j(knownWordsRepository, "knownWordsRepository");
        this.context = context;
        this.arguments = arguments;
        this.wordsCountViewModel = wordsCountViewModel;
        this.coroutineScope = coroutineScope;
        this.fonts = fonts;
        this.colors = colors;
        this.router = router;
        this.preferences = preferences;
        this.wordCardManagerButtonController = wordCardManagerButtonController;
        this.knownWordsRepository = knownWordsRepository;
        this.text = serverTranslation.getText();
        TranslationResponse translationResponseM106111b = serverTranslation.m106111b();
        Intrinsics.m151742h(translationResponseM106111b, "null cannot be cast to non-null type com.kursx.smartbook.server.reverso.ReversoResponse");
        this.response = (ReversoResponse) translationResponseM106111b;
        this.language = BundleExtensionsKt.m108713b(arguments, "LANG_EXTRA");
        this.filename = arguments.getString("FILE_NAME");
        this.bookName = arguments.getString("BOOK_EXTRA");
        this.chapterName = arguments.getString("CHAPTER_EXTRA");
        this.translateWord = new Function1() { // from class: h1.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReversoAdaptersProvider.m110593m((String) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final Unit m110589f(ArrayList arrayList, ArrayList arrayList2, ReversoAdaptersProvider reversoAdaptersProvider, boolean z2, int i3, WordCard wordCard) {
        Object next;
        List listMo110186a;
        ArrayList arrayList3;
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            listMo110186a = ((HeaderItem) next).mo110186a();
            arrayList3 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                CollectionsKt.m151060E(arrayList3, ((HeaderItem) it2.next()).mo110186a());
            }
        } while (listMo110186a.indexOf(arrayList3.get(i3 - 1)) == -1);
        Object obj = arrayList2.get(CollectionsKt.m151158z0(arrayList, next));
        Intrinsics.m151743i(obj, "get(...)");
        TranslationVariantDto translationVariantDto = (TranslationVariantDto) obj;
        if (wordCard == null) {
            Router.DefaultImpls.m108934c(reversoAdaptersProvider.router, new DestinationActivity.NewWordCard(z2, new CardCreatorContractDto(translationVariantDto.getText(), reversoAdaptersProvider.language, null, reversoAdaptersProvider.arguments.getString("CONTEXT_EXTRA"), reversoAdaptersProvider.bookName, reversoAdaptersProvider.chapterName, translationVariantDto, null, 128, null)), null, false, false, null, 30, null);
        } else {
            Router.DefaultImpls.m108934c(reversoAdaptersProvider.router, new DestinationActivity.EditWordCard(z2, new CardEditorContractDto(wordCard, reversoAdaptersProvider.response, reversoAdaptersProvider.arguments.getString("CONTEXT_EXTRA"), reversoAdaptersProvider.bookName, reversoAdaptersProvider.chapterName, translationVariantDto)), null, false, false, null, 30, null);
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final WordCardManagerButtonController m110590g(ReversoAdaptersProvider reversoAdaptersProvider) {
        WordCardManagerButtonController wordCardManagerButtonController = (WordCardManagerButtonController) reversoAdaptersProvider.wordCardManagerButtonController.get();
        wordCardManagerButtonController.mo100633b(reversoAdaptersProvider.language, reversoAdaptersProvider.bookName, reversoAdaptersProvider.chapterName);
        wordCardManagerButtonController.mo100634c(reversoAdaptersProvider.arguments.getString("CONTEXT_EXTRA"), reversoAdaptersProvider.response);
        return wordCardManagerButtonController;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final Unit m110591h(ReversoAdaptersProvider reversoAdaptersProvider) {
        String str = reversoAdaptersProvider.filename;
        if (str != null) {
            Router.DefaultImpls.m108935d(reversoAdaptersProvider.router, new Router.BottomSheet.WordStatistics(str, reversoAdaptersProvider.text), null, 2, null);
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final Unit m110592i(ReversoAdaptersProvider reversoAdaptersProvider) {
        Router.DefaultImpls.m108935d(reversoAdaptersProvider.router, new Router.BottomSheet.KnownWords(reversoAdaptersProvider.language), null, 2, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final Unit m110593m(String it) {
        Intrinsics.m151744j(it, "it");
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: j */
    public final SuggestionsAdapter m110594j() {
        return new SuggestionsAdapter(this.colors, this.response.getExample(), this.translateWord);
    }

    /* JADX INFO: renamed from: k */
    public final TranslationAdapter m110595k() {
        Integer num;
        HashMap mapM111196b;
        TranslationHeaderItem translationHeaderItem;
        final ArrayList arrayList = new ArrayList();
        final ArrayList arrayListMo106153d = this.response.mo106153d(this.text);
        Iterator it = arrayListMo106153d.iterator();
        Intrinsics.m151743i(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.m151743i(next, "next(...)");
            TranslationVariantDto translationVariantDto = (TranslationVariantDto) next;
            String partOfSpeech = translationVariantDto.getPartOfSpeech();
            if (partOfSpeech == null || !StringsKt.m158007W(partOfSpeech, "-", false, 2, null)) {
                translationHeaderItem = new TranslationHeaderItem(translationVariantDto.getText(), translationVariantDto.getPartOfSpeech(), null, null, 12, null);
            } else {
                List listO0 = StringsKt.m157995O0(partOfSpeech, new String[]{"-"}, false, 0, 6, null);
                ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(listO0, 10));
                Iterator it2 = listO0.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(StringsKt.m158044o1((String) it2.next()).toString());
                }
                translationHeaderItem = new TranslationHeaderItem(translationVariantDto.getText(), (String) arrayList2.get(0), (String) arrayList2.get(1), null, 8, null);
            }
            arrayList.add(translationHeaderItem);
            for (TranslationDto translationDto : translationVariantDto.getTr()) {
                translationHeaderItem.getBody().add(new TranslationBodyItem(translationDto.getText(), translationDto.m108658e(), translationDto.m108657d(), TranslationDto.m108654b(translationDto, null, 1, null), 0, 16, null));
            }
        }
        final boolean z2 = this.arguments.getBoolean("SHORT");
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            CollectionsKt.m151060E(arrayList3, ((HeaderItem) it3.next()).mo110186a());
        }
        List listR1 = CollectionsKt.m151143r1(arrayList3);
        WordTop wordTopM108609c = WordTop.INSTANCE.m108609c(this.text, this.language);
        BookWordsDto bookWordsDtoM111206o = this.wordsCountViewModel.m111206o();
        if (bookWordsDtoM111206o == null || (mapM111196b = bookWordsDtoM111206o.getWordsCount()) == null) {
            num = null;
        } else {
            String lowerCase = this.text.toLowerCase(Locale.ROOT);
            Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
            num = (Integer) mapM111196b.get(lowerCase);
        }
        listR1.add(0, new HorizontalItem(this.text, this.language, wordTopM108609c, num));
        return new TranslationAdapter(this.preferences, this.knownWordsRepository, z2 ? new TextPreferences(this.fonts.mo107257b(this.language), Integer.valueOf(this.colors.m108900d(this.context)), null, 4, null) : null, z2 ? new TextPreferences(this.fonts.mo107257b(this.language), Integer.valueOf(this.colors.m108900d(this.context)), null, 4, null) : null, this.colors, listR1, new Provider() { // from class: h1.n
            @Override // javax.inject.Provider
            public final Object get() {
                return ReversoAdaptersProvider.m110590g(this.f162505a);
            }
        }, this.coroutineScope, new Function0() { // from class: h1.o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReversoAdaptersProvider.m110591h(this.f162506b);
            }
        }, new Function0() { // from class: h1.p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReversoAdaptersProvider.m110592i(this.f162507b);
            }
        }, new Function2() { // from class: h1.q
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ReversoAdaptersProvider.m110589f(arrayList, arrayListMo106153d, this, z2, ((Integer) obj).intValue(), (WordCard) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: l */
    public final void m110596l(Function1 function1) {
        Intrinsics.m151744j(function1, "<set-?>");
        this.translateWord = function1;
    }
}
