package com.kursx.smartbook.translation.provider;

import android.content.Context;
import android.os.Bundle;
import com.json.C13371cr;
import com.json.C13832nb;
import com.kursx.smartbook.database.repository.KnownWordsRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.ServerTranslation;
import com.kursx.smartbook.server.google.GoogleWordDefinitions;
import com.kursx.smartbook.server.google.GoogleWordResponse;
import com.kursx.smartbook.shared.DestinationActivity;
import com.kursx.smartbook.shared.IFonts;
import com.kursx.smartbook.shared.WordTop;
import com.kursx.smartbook.shared.dto.CardCreatorContractDto;
import com.kursx.smartbook.shared.dto.CardEditorContractDto;
import com.kursx.smartbook.shared.dto.TranslationResponse;
import com.kursx.smartbook.shared.dto.TranslationVariantDto;
import com.kursx.smartbook.shared.dto.WordCard;
import com.kursx.smartbook.shared.extensions.BundleExtensionsKt;
import com.kursx.smartbook.shared.extensions.KotlinExtensionsKt;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.preferences.TextPreferences;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.translation.WordCardManagerButtonController;
import com.kursx.smartbook.translation.adapter.HeaderItem;
import com.kursx.smartbook.translation.adapter.HorizontalItem;
import com.kursx.smartbook.translation.adapter.TranslationHeaderItem;
import com.kursx.smartbook.translation.google.GoogleDefinitionItem;
import com.kursx.smartbook.translation.google.GoogleDefinitionsAdapter;
import com.kursx.smartbook.translation.google.GoogleTranslationItem;
import com.kursx.smartbook.translation.google.GoogleWordAdapter;
import com.kursx.smartbook.translation.provider.GoogleWordAdaptersProvider;
import com.kursx.smartbook.words.count.BookWordsDto;
import com.kursx.smartbook.words.count.WordsCountViewModel;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.assisted.AssistedFactory;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.inject.Provider;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001XBq\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00104\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00101R\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010:\u001a\u0004\u0018\u00010/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00101R\u0016\u0010<\u001a\u0004\u0018\u00010/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00101R\u0016\u0010>\u001a\u0004\u0018\u00010/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00101R.\u0010G\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020@0?8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u001b\u0010L\u001a\u00020H8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\b9\u0010KR\u001d\u0010O\u001a\u0004\u0018\u00010M8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010J\u001a\u0004\b;\u0010NR\u001d\u0010Q\u001a\u0004\u0018\u00010M8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bP\u0010J\u001a\u0004\b=\u0010NR\u0011\u0010T\u001a\u00020R8F¢\u0006\u0006\u001a\u0004\bA\u0010SR\u0013\u0010W\u001a\u0004\u0018\u00010U8F¢\u0006\u0006\u001a\u0004\b6\u0010V¨\u0006Y"}, m150671d2 = {"Lcom/kursx/smartbook/translation/provider/GoogleWordAdaptersProvider;", "", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/server/ServerTranslation;", "serverTranslation", "Landroid/os/Bundle;", "arguments", "Lcom/kursx/smartbook/words/count/WordsCountViewModel;", "wordsCountViewModel", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lcom/kursx/smartbook/prefs/Preferences;", "preferences", "Lcom/kursx/smartbook/shared/IFonts;", "fonts", "Lcom/kursx/smartbook/shared/preferences/Colors;", "colors", "Lcom/kursx/smartbook/shared/routing/Router;", "router", "Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "knownWordsRepository", "Ljavax/inject/Provider;", "Lcom/kursx/smartbook/translation/WordCardManagerButtonController;", "wordCardManagerButtonController", "<init>", "(Landroid/content/Context;Lcom/kursx/smartbook/server/ServerTranslation;Landroid/os/Bundle;Lcom/kursx/smartbook/words/count/WordsCountViewModel;Lkotlinx/coroutines/CoroutineScope;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/IFonts;Lcom/kursx/smartbook/shared/preferences/Colors;Lcom/kursx/smartbook/shared/routing/Router;Lcom/kursx/smartbook/database/repository/KnownWordsRepository;Ljavax/inject/Provider;)V", "a", "Landroid/content/Context;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/os/Bundle;", "c", "Lcom/kursx/smartbook/words/count/WordsCountViewModel;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlinx/coroutines/CoroutineScope;", "e", "Lcom/kursx/smartbook/prefs/Preferences;", "f", "Lcom/kursx/smartbook/shared/IFonts;", "g", "Lcom/kursx/smartbook/shared/preferences/Colors;", "h", "Lcom/kursx/smartbook/shared/routing/Router;", "i", "Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "j", "Ljavax/inject/Provider;", "", CampaignEx.JSON_KEY_AD_K, "Ljava/lang/String;", "text", "l", "language", "Lcom/kursx/smartbook/server/google/GoogleWordResponse;", "m", "Lcom/kursx/smartbook/server/google/GoogleWordResponse;", C13371cr.f99728n, C13832nb.f102296q, "filename", "o", "bookName", TtmlNode.TAG_P, "chapterName", "Lkotlin/Function1;", "", CampaignEx.JSON_KEY_AD_Q, "Lkotlin/jvm/functions/Function1;", "getTranslateWord", "()Lkotlin/jvm/functions/Function1;", "s", "(Lkotlin/jvm/functions/Function1;)V", "translateWord", "", "r", "Lkotlin/Lazy;", "()Z", "recolor", "Lcom/kursx/smartbook/shared/preferences/TextPreferences;", "()Lcom/kursx/smartbook/shared/preferences/TextPreferences;", "sourceTextPreferences", "t", "translationTextPreferences", "Lcom/kursx/smartbook/translation/google/GoogleWordAdapter;", "()Lcom/kursx/smartbook/translation/google/GoogleWordAdapter;", "translationsAdapter", "Lcom/kursx/smartbook/translation/google/GoogleDefinitionsAdapter;", "()Lcom/kursx/smartbook/translation/google/GoogleDefinitionsAdapter;", "definitionsAdapter", "Factory", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class GoogleWordAdaptersProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Bundle arguments;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final WordsCountViewModel wordsCountViewModel;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final CoroutineScope coroutineScope;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Preferences preferences;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final IFonts fonts;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Colors colors;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Router router;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final KnownWordsRepository knownWordsRepository;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Provider wordCardManagerButtonController;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final String text;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final String language;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final GoogleWordResponse response;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final String filename;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final String bookName;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final String chapterName;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private Function1 translateWord;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final Lazy recolor;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final Lazy sourceTextPreferences;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final Lazy translationTextPreferences;

    /* JADX INFO: loaded from: classes11.dex */
    @AssistedFactory
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Lcom/kursx/smartbook/translation/provider/GoogleWordAdaptersProvider$Factory;", "", "Landroid/content/Context;", "context", "Landroid/os/Bundle;", "arguments", "Lcom/kursx/smartbook/server/ServerTranslation;", "serverTranslation", "Lcom/kursx/smartbook/words/count/WordsCountViewModel;", "wordsCountViewModel", "Lcom/kursx/smartbook/translation/provider/GoogleWordAdaptersProvider;", "a", "(Landroid/content/Context;Landroid/os/Bundle;Lcom/kursx/smartbook/server/ServerTranslation;Lcom/kursx/smartbook/words/count/WordsCountViewModel;)Lcom/kursx/smartbook/translation/provider/GoogleWordAdaptersProvider;", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public interface Factory {
        /* JADX INFO: renamed from: a */
        GoogleWordAdaptersProvider mo99716a(Context context, Bundle arguments, ServerTranslation serverTranslation, WordsCountViewModel wordsCountViewModel);
    }

    public GoogleWordAdaptersProvider(Context context, ServerTranslation serverTranslation, Bundle arguments, WordsCountViewModel wordsCountViewModel, CoroutineScope coroutineScope, Preferences preferences, IFonts fonts, Colors colors, Router router, KnownWordsRepository knownWordsRepository, Provider wordCardManagerButtonController) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(serverTranslation, "serverTranslation");
        Intrinsics.m151744j(arguments, "arguments");
        Intrinsics.m151744j(wordsCountViewModel, "wordsCountViewModel");
        Intrinsics.m151744j(coroutineScope, "coroutineScope");
        Intrinsics.m151744j(preferences, "preferences");
        Intrinsics.m151744j(fonts, "fonts");
        Intrinsics.m151744j(colors, "colors");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(knownWordsRepository, "knownWordsRepository");
        Intrinsics.m151744j(wordCardManagerButtonController, "wordCardManagerButtonController");
        this.context = context;
        this.arguments = arguments;
        this.wordsCountViewModel = wordsCountViewModel;
        this.coroutineScope = coroutineScope;
        this.preferences = preferences;
        this.fonts = fonts;
        this.colors = colors;
        this.router = router;
        this.knownWordsRepository = knownWordsRepository;
        this.wordCardManagerButtonController = wordCardManagerButtonController;
        this.text = serverTranslation.getText();
        this.language = BundleExtensionsKt.m108713b(arguments, "LANG_EXTRA");
        TranslationResponse translationResponseM106111b = serverTranslation.m106111b();
        Intrinsics.m151742h(translationResponseM106111b, "null cannot be cast to non-null type com.kursx.smartbook.server.google.GoogleWordResponse");
        this.response = (GoogleWordResponse) translationResponseM106111b;
        this.filename = arguments.getString("FILE_NAME");
        this.bookName = arguments.getString("BOOK_EXTRA");
        this.chapterName = arguments.getString("CHAPTER_EXTRA");
        this.translateWord = new Function1() { // from class: h1.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GoogleWordAdaptersProvider.m110564u((String) obj);
            }
        };
        this.recolor = LazyKt.m150666b(new Function0() { // from class: h1.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(GoogleWordAdaptersProvider.m110562r(this.f162489b));
            }
        });
        this.sourceTextPreferences = LazyKt.m150666b(new Function0() { // from class: h1.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GoogleWordAdaptersProvider.m110563t(this.f162490b);
            }
        });
        this.translationTextPreferences = LazyKt.m150666b(new Function0() { // from class: h1.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GoogleWordAdaptersProvider.m110565v(this.f162491b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final WordCardManagerButtonController m110555i(GoogleWordAdaptersProvider googleWordAdaptersProvider) {
        WordCardManagerButtonController wordCardManagerButtonController = (WordCardManagerButtonController) googleWordAdaptersProvider.wordCardManagerButtonController.get();
        wordCardManagerButtonController.mo100633b(googleWordAdaptersProvider.language, googleWordAdaptersProvider.bookName, googleWordAdaptersProvider.chapterName);
        wordCardManagerButtonController.mo100634c(googleWordAdaptersProvider.arguments.getString("CONTEXT_EXTRA"), googleWordAdaptersProvider.response);
        return wordCardManagerButtonController;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final Unit m110556j(GoogleWordAdaptersProvider googleWordAdaptersProvider) {
        String str = googleWordAdaptersProvider.filename;
        if (str != null) {
            Router.DefaultImpls.m108935d(googleWordAdaptersProvider.router, new Router.BottomSheet.WordStatistics(str, googleWordAdaptersProvider.text), null, 2, null);
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final Unit m110557k(GoogleWordAdaptersProvider googleWordAdaptersProvider) {
        Router.DefaultImpls.m108935d(googleWordAdaptersProvider.router, new Router.BottomSheet.KnownWords(googleWordAdaptersProvider.language), null, 2, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final Unit m110558l(ArrayList arrayList, GoogleWordAdaptersProvider googleWordAdaptersProvider, boolean z2, int i3, WordCard wordCard) {
        Object next;
        List listMo110186a;
        ArrayList arrayList2;
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            listMo110186a = ((HeaderItem) next).mo110186a();
            arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                CollectionsKt.m151060E(arrayList2, ((HeaderItem) it2.next()).mo110186a());
            }
        } while (listMo110186a.indexOf(arrayList2.get(i3 - 1)) == -1);
        int iZ0 = CollectionsKt.m151158z0(arrayList, next);
        GoogleWordResponse googleWordResponse = googleWordAdaptersProvider.response;
        Object obj = googleWordResponse.mo106153d(googleWordResponse.getWord()).get(iZ0);
        Intrinsics.m151743i(obj, "get(...)");
        TranslationVariantDto translationVariantDto = (TranslationVariantDto) obj;
        if (wordCard == null) {
            String text = translationVariantDto.getText();
            String str = googleWordAdaptersProvider.language;
            String string = googleWordAdaptersProvider.arguments.getString("CONTEXT_EXTRA");
            String str2 = googleWordAdaptersProvider.bookName;
            String str3 = googleWordAdaptersProvider.chapterName;
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                CollectionsKt.m151060E(arrayList3, ((HeaderItem) it3.next()).mo110186a());
            }
            Object obj2 = arrayList3.get(i3 - 1);
            GoogleTranslationItem googleTranslationItem = obj2 instanceof GoogleTranslationItem ? (GoogleTranslationItem) obj2 : null;
            Router.DefaultImpls.m108934c(googleWordAdaptersProvider.router, new DestinationActivity.NewWordCard(z2, new CardCreatorContractDto(text, str, null, string, str2, str3, translationVariantDto, googleTranslationItem != null ? googleTranslationItem.getTranslation() : null)), null, false, false, null, 30, null);
        } else {
            Router.DefaultImpls.m108934c(googleWordAdaptersProvider.router, new DestinationActivity.EditWordCard(z2, new CardEditorContractDto(wordCard, googleWordAdaptersProvider.response, googleWordAdaptersProvider.arguments.getString("CONTEXT_EXTRA"), googleWordAdaptersProvider.bookName, googleWordAdaptersProvider.chapterName, translationVariantDto)), null, false, false, null, 30, null);
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: n */
    private final boolean m110559n() {
        return ((Boolean) this.recolor.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: o */
    private final TextPreferences m110560o() {
        return (TextPreferences) this.sourceTextPreferences.getValue();
    }

    /* JADX INFO: renamed from: p */
    private final TextPreferences m110561p() {
        return (TextPreferences) this.translationTextPreferences.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final boolean m110562r(GoogleWordAdaptersProvider googleWordAdaptersProvider) {
        return googleWordAdaptersProvider.arguments.getBoolean("SHORT");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final TextPreferences m110563t(GoogleWordAdaptersProvider googleWordAdaptersProvider) {
        TextPreferences textPreferences = new TextPreferences(googleWordAdaptersProvider.fonts.mo107257b(googleWordAdaptersProvider.language), Integer.valueOf(googleWordAdaptersProvider.colors.m108900d(googleWordAdaptersProvider.context)), null, 4, null);
        if (googleWordAdaptersProvider.m110559n()) {
            return textPreferences;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static final Unit m110564u(String it) {
        Intrinsics.m151744j(it, "it");
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static final TextPreferences m110565v(GoogleWordAdaptersProvider googleWordAdaptersProvider) {
        TextPreferences textPreferences = new TextPreferences(googleWordAdaptersProvider.fonts.mo107258c(), Integer.valueOf(googleWordAdaptersProvider.colors.m108905j(googleWordAdaptersProvider.context)), null, 4, null);
        if (googleWordAdaptersProvider.m110559n()) {
            return textPreferences;
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public final GoogleDefinitionsAdapter m110566m() {
        if (this.response.getDefinitions().isEmpty()) {
            return null;
        }
        TextPreferences textPreferencesM110560o = m110560o();
        TextPreferences textPreferencesM110561p = m110561p();
        boolean z2 = this.arguments.getBoolean("SHORT");
        Colors colors = this.colors;
        List<GoogleWordDefinitions> listM106329e = this.response.getDefinitions();
        ArrayList arrayList = new ArrayList();
        for (GoogleWordDefinitions googleWordDefinitions : listM106329e) {
            TranslationHeaderItem translationHeaderItem = new TranslationHeaderItem(googleWordDefinitions.getWord(), googleWordDefinitions.getPartOfSpeech(), null, null, 12, null);
            arrayList.add(translationHeaderItem);
            Iterator it = googleWordDefinitions.getDefinitions().iterator();
            while (it.hasNext()) {
                translationHeaderItem.getBody().add(new GoogleDefinitionItem((GoogleWordDefinitions.Definition) it.next()));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            CollectionsKt.m151060E(arrayList2, ((HeaderItem) it2.next()).mo110186a());
        }
        return new GoogleDefinitionsAdapter(textPreferencesM110560o, textPreferencesM110561p, z2, colors, arrayList2, this.translateWord);
    }

    /* JADX INFO: renamed from: q */
    public final GoogleWordAdapter m110567q() {
        Integer num;
        HashMap wordsCount;
        Integer numM106340b;
        Object next;
        final ArrayList arrayList = new ArrayList();
        Iterator it = this.response.getTranslations().iterator();
        boolean z2 = true;
        do {
            num = null;
            if (!it.hasNext()) {
                break;
            }
            Iterator it2 = ((GoogleWordResponse.GoogleWordTranslation) it.next()).getVariants().iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (KotlinExtensionsKt.m108753h(((GoogleWordResponse.Variant) next).getFrequency()) <= 1);
            if (((GoogleWordResponse.Variant) next) != null) {
                z2 = false;
            }
        } while (z2);
        for (GoogleWordResponse.GoogleWordTranslation googleWordTranslation : this.response.getTranslations()) {
            TranslationHeaderItem translationHeaderItem = new TranslationHeaderItem(googleWordTranslation.getWord(), googleWordTranslation.getPartOfSpeech(), null, null, 12, null);
            arrayList.add(translationHeaderItem);
            for (GoogleWordResponse.Variant variant : CollectionsKt.m151116d1(googleWordTranslation.getVariants(), new Comparator() { // from class: com.kursx.smartbook.translation.provider.GoogleWordAdaptersProvider$special$$inlined$sortedByDescending$1
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    Integer frequency = ((GoogleWordResponse.Variant) obj2).getFrequency();
                    Integer numValueOf = Integer.valueOf(frequency != null ? frequency.intValue() : 0);
                    Integer frequency2 = ((GoogleWordResponse.Variant) obj).getFrequency();
                    return ComparisonsKt.m151394d(numValueOf, Integer.valueOf(frequency2 != null ? frequency2.intValue() : 0));
                }
            })) {
                translationHeaderItem.getBody().add(new GoogleTranslationItem(variant.getTranslation(), CollectionsKt.m151091E0(variant.getExamples(), ", ", null, null, 0, null, null, 62, null), (z2 || (numM106340b = variant.getFrequency()) == null) ? 0 : numM106340b.intValue()));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            CollectionsKt.m151060E(arrayList2, ((HeaderItem) it3.next()).mo110186a());
        }
        List listR1 = CollectionsKt.m151143r1(arrayList2);
        WordTop wordTopM108609c = WordTop.INSTANCE.m108609c(this.text, this.language);
        BookWordsDto bookWordsDtoM111206o = this.wordsCountViewModel.m111206o();
        if (bookWordsDtoM111206o != null && (wordsCount = bookWordsDtoM111206o.getWordsCount()) != null) {
            String lowerCase = this.text.toLowerCase(Locale.ROOT);
            Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
            num = (Integer) wordsCount.get(lowerCase);
        }
        listR1.add(0, new HorizontalItem(this.text, this.language, wordTopM108609c, num));
        final boolean z3 = this.arguments.getBoolean("SHORT");
        return new GoogleWordAdapter(this.preferences, this.knownWordsRepository, m110560o(), m110561p(), this.colors, listR1, new Provider() { // from class: h1.e
            @Override // javax.inject.Provider
            public final Object get() {
                return GoogleWordAdaptersProvider.m110555i(this.f162492a);
            }
        }, this.coroutineScope, new Function0() { // from class: h1.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GoogleWordAdaptersProvider.m110556j(this.f162493b);
            }
        }, new Function0() { // from class: h1.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GoogleWordAdaptersProvider.m110557k(this.f162494b);
            }
        }, new Function2() { // from class: h1.h
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return GoogleWordAdaptersProvider.m110558l(arrayList, this, z3, ((Integer) obj).intValue(), (WordCard) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: s */
    public final void m110568s(Function1 function1) {
        Intrinsics.m151744j(function1, "<set-?>");
        this.translateWord = function1;
    }
}
