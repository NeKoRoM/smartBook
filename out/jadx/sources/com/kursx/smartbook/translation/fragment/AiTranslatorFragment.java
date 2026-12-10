package com.kursx.smartbook.translation.fragment;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import com.json.C13371cr;
import com.kursx.smartbook.common.RemoteConfig;
import com.kursx.smartbook.database.repository.KnownWordsRepository;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.entities.WordTranslator;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.p220ai.AiResponse;
import com.kursx.smartbook.shared.ABTesting;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.IFonts;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.UpdatesManager;
import com.kursx.smartbook.shared.WordTop;
import com.kursx.smartbook.shared.dto.TranslationResponse;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.preferences.TextPreferences;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.translation.adapter.AiTranslationAdapter;
import com.kursx.smartbook.translation.adapter.HorizontalItem;
import com.kursx.smartbook.translation.fragment.AiTranslatorFragment;
import com.kursx.smartbook.translation.holder.AiContextTranslationHolderFactory;
import com.kursx.smartbook.translation.p224vm.TranslatorEvent;
import com.kursx.smartbook.translation.p224vm.TranslatorViewModel;
import com.kursx.smartbook.words.count.BookWordsDto;
import com.kursx.smartbook.words.count.WordsCountViewModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.HashMap;
import java.util.Locale;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0016@\u0016X\u0097.¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u0013\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u001b\u001a\u00020\u00148\u0016@\u0016X\u0097.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010#\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010+\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u00103\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u0010;\u001a\u0002048\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010C\u001a\u00020<8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010K\u001a\u00020D8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010S\u001a\u00020L8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010[\u001a\u00020T8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\"\u0010c\u001a\u00020\\8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\u001b\u0010i\u001a\u00020d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\bg\u0010hR\u001b\u0010n\u001a\u00020j8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bk\u0010f\u001a\u0004\bl\u0010mR\u001d\u0010s\u001a\u0004\u0018\u00010o8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bp\u0010f\u001a\u0004\bq\u0010rR\u001b\u0010x\u001a\u00020t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bu\u0010f\u001a\u0004\bv\u0010wR\u0014\u0010|\u001a\u00020y8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bz\u0010{¨\u0006}"}, m150671d2 = {"Lcom/kursx/smartbook/translation/fragment/AiTranslatorFragment;", "Lcom/kursx/smartbook/translation/fragment/TranslationFragment;", "<init>", "()V", "Lcom/kursx/smartbook/shared/preferences/Colors;", "o", "Lcom/kursx/smartbook/shared/preferences/Colors;", "W", "()Lcom/kursx/smartbook/shared/preferences/Colors;", "setColors", "(Lcom/kursx/smartbook/shared/preferences/Colors;)V", "colors", "Lcom/kursx/smartbook/prefs/Preferences;", TtmlNode.TAG_P, "Lcom/kursx/smartbook/prefs/Preferences;", "U0", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "Lcom/kursx/smartbook/shared/IFonts;", CampaignEx.JSON_KEY_AD_Q, "Lcom/kursx/smartbook/shared/IFonts;", "Y", "()Lcom/kursx/smartbook/shared/IFonts;", "setFonts", "(Lcom/kursx/smartbook/shared/IFonts;)V", "fonts", "Lcom/kursx/smartbook/shared/ABTesting;", "r", "Lcom/kursx/smartbook/shared/ABTesting;", "getAbTesting", "()Lcom/kursx/smartbook/shared/ABTesting;", "setAbTesting", "(Lcom/kursx/smartbook/shared/ABTesting;)V", "abTesting", "Lcom/kursx/smartbook/shared/routing/Router;", "s", "Lcom/kursx/smartbook/shared/routing/Router;", "W0", "()Lcom/kursx/smartbook/shared/routing/Router;", "setRouter", "(Lcom/kursx/smartbook/shared/routing/Router;)V", "router", "Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "t", "Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "T0", "()Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "setKnownWordsRepository", "(Lcom/kursx/smartbook/database/repository/KnownWordsRepository;)V", "knownWordsRepository", "Lcom/kursx/smartbook/translation/holder/AiContextTranslationHolderFactory;", "u", "Lcom/kursx/smartbook/translation/holder/AiContextTranslationHolderFactory;", "R0", "()Lcom/kursx/smartbook/translation/holder/AiContextTranslationHolderFactory;", "setAiContextTranslationHolderFactory", "(Lcom/kursx/smartbook/translation/holder/AiContextTranslationHolderFactory;)V", "aiContextTranslationHolderFactory", "Lcom/kursx/smartbook/shared/StringResource;", "v", "Lcom/kursx/smartbook/shared/StringResource;", "getStringResource", "()Lcom/kursx/smartbook/shared/StringResource;", "setStringResource", "(Lcom/kursx/smartbook/shared/StringResource;)V", "stringResource", "Lcom/kursx/smartbook/shared/NetworkManager;", "w", "Lcom/kursx/smartbook/shared/NetworkManager;", "getNetworkManager", "()Lcom/kursx/smartbook/shared/NetworkManager;", "setNetworkManager", "(Lcom/kursx/smartbook/shared/NetworkManager;)V", "networkManager", "Lcom/kursx/smartbook/common/RemoteConfig;", "x", "Lcom/kursx/smartbook/common/RemoteConfig;", "getRemoteConfig", "()Lcom/kursx/smartbook/common/RemoteConfig;", "setRemoteConfig", "(Lcom/kursx/smartbook/common/RemoteConfig;)V", "remoteConfig", "Lcom/kursx/smartbook/shared/UpdatesManager;", "y", "Lcom/kursx/smartbook/shared/UpdatesManager;", "getUpdatesManager", "()Lcom/kursx/smartbook/shared/UpdatesManager;", "setUpdatesManager", "(Lcom/kursx/smartbook/shared/UpdatesManager;)V", "updatesManager", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "z", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "getEncrData", "()Lcom/kursx/smartbook/shared/EncrDataImpl;", "setEncrData", "(Lcom/kursx/smartbook/shared/EncrDataImpl;)V", "encrData", "Lcom/kursx/smartbook/words/count/WordsCountViewModel;", "A", "Lkotlin/Lazy;", "Z0", "()Lcom/kursx/smartbook/words/count/WordsCountViewModel;", "wordsCountViewModel", "Lcom/kursx/smartbook/translation/vm/TranslatorViewModel;", "B", "Y0", "()Lcom/kursx/smartbook/translation/vm/TranslatorViewModel;", "translatorViewModel", "", "C", "S0", "()Ljava/lang/String;", "filename", "Lcom/kursx/smartbook/server/ai/AiResponse;", "D", "V0", "()Lcom/kursx/smartbook/server/ai/AiResponse;", C13371cr.f99728n, "Lcom/kursx/smartbook/translation/adapter/AiTranslationAdapter;", "X0", "()Lcom/kursx/smartbook/translation/adapter/AiTranslationAdapter;", "translationsAdapter", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class AiTranslatorFragment extends Hilt_AiTranslatorFragment {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final Lazy wordsCountViewModel;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final Lazy translatorViewModel;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final Lazy filename = LazyKt.m150666b(new Function0() { // from class: d1.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AiTranslatorFragment.m110272Q0(this.f162273b);
        }
    });

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final Lazy response = LazyKt.m150666b(new Function0() { // from class: d1.f
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AiTranslatorFragment.m110277a1(this.f162287b);
        }
    });

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public Colors colors;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public Preferences prefs;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public IFonts fonts;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public ABTesting abTesting;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public Router router;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public KnownWordsRepository knownWordsRepository;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public AiContextTranslationHolderFactory aiContextTranslationHolderFactory;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public StringResource stringResource;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public NetworkManager networkManager;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public RemoteConfig remoteConfig;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public UpdatesManager updatesManager;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public EncrDataImpl encrData;

    public AiTranslatorFragment() {
        final Function0 function0 = null;
        this.wordsCountViewModel = FragmentViewModelLazyKt.m31182c(this, Reflection.m151767b(WordsCountViewModel.class), new Function0<ViewModelStore>() { // from class: com.kursx.smartbook.translation.fragment.AiTranslatorFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = this.requireActivity().getViewModelStore();
                Intrinsics.m151743i(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<CreationExtras>() { // from class: com.kursx.smartbook.translation.fragment.AiTranslatorFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function1 = function0;
                if (function1 != null && (creationExtras = (CreationExtras) function1.invoke()) != null) {
                    return creationExtras;
                }
                CreationExtras defaultViewModelCreationExtras = this.requireActivity().getDefaultViewModelCreationExtras();
                Intrinsics.m151743i(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.kursx.smartbook.translation.fragment.AiTranslatorFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = this.requireActivity().getDefaultViewModelProviderFactory();
                Intrinsics.m151743i(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
        this.translatorViewModel = FragmentViewModelLazyKt.m31182c(this, Reflection.m151767b(TranslatorViewModel.class), new Function0<ViewModelStore>() { // from class: com.kursx.smartbook.translation.fragment.AiTranslatorFragment$special$$inlined$activityViewModels$default$4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = this.requireActivity().getViewModelStore();
                Intrinsics.m151743i(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<CreationExtras>() { // from class: com.kursx.smartbook.translation.fragment.AiTranslatorFragment$special$$inlined$activityViewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function1 = function0;
                if (function1 != null && (creationExtras = (CreationExtras) function1.invoke()) != null) {
                    return creationExtras;
                }
                CreationExtras defaultViewModelCreationExtras = this.requireActivity().getDefaultViewModelCreationExtras();
                Intrinsics.m151743i(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.kursx.smartbook.translation.fragment.AiTranslatorFragment$special$$inlined$activityViewModels$default$6
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = this.requireActivity().getDefaultViewModelProviderFactory();
                Intrinsics.m151743i(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E0 */
    public static final Unit m110260E0(AiTranslatorFragment aiTranslatorFragment, WordTranslator wordTranslator) {
        aiTranslatorFragment.m110275Y0().m108184l(new TranslatorEvent.ReceiveDefinitions(wordTranslator, aiTranslatorFragment.m110420c0().getText(), aiTranslatorFragment.m110417Z(), aiTranslatorFragment.m110290U0().m104959v()));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F0 */
    public static final Unit m110261F0(AiTranslatorFragment aiTranslatorFragment, WordTranslator wordTranslator) {
        aiTranslatorFragment.m110275Y0().m108184l(new TranslatorEvent.ReceiveTranscription(wordTranslator, aiTranslatorFragment.m110420c0().getText(), aiTranslatorFragment.m110417Z()));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G0 */
    public static final Unit m110262G0(AiTranslatorFragment aiTranslatorFragment, WordTranslator wordTranslator) {
        TranslatorViewModel translatorViewModelM110275Y0 = aiTranslatorFragment.m110275Y0();
        String text = aiTranslatorFragment.m110420c0().getText();
        String strM110422f0 = aiTranslatorFragment.m110422f0();
        Intrinsics.m151741g(strM110422f0);
        translatorViewModelM110275Y0.m108184l(new TranslatorEvent.ReceiveExplanation(wordTranslator, text, strM110422f0));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H0 */
    public static final Unit m110263H0(AiTranslatorFragment aiTranslatorFragment, WordTranslator wordTranslator) {
        aiTranslatorFragment.m110275Y0().m108184l(new TranslatorEvent.ReceiveInitialForm(wordTranslator, aiTranslatorFragment.m110420c0().getText(), aiTranslatorFragment.m110417Z()));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I0 */
    public static final Unit m110264I0(AiTranslatorFragment aiTranslatorFragment, WordTranslator wordTranslator) {
        aiTranslatorFragment.m110275Y0().m108184l(new TranslatorEvent.ReceiveGramma(wordTranslator, aiTranslatorFragment.m110420c0().getText(), aiTranslatorFragment.m110417Z()));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J0 */
    public static final Unit m110265J0(AiTranslatorFragment aiTranslatorFragment, WordTranslator wordTranslator) {
        aiTranslatorFragment.m110275Y0().m108184l(new TranslatorEvent.ReceiveEtymology(wordTranslator, aiTranslatorFragment.m110420c0().getText(), aiTranslatorFragment.m110417Z(), aiTranslatorFragment.m110417Z()));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K0 */
    public static final Unit m110266K0(AiTranslatorFragment aiTranslatorFragment, WordTranslator wordTranslator) {
        aiTranslatorFragment.m110275Y0().m108184l(new TranslatorEvent.ReceiveEtymology(wordTranslator, aiTranslatorFragment.m110420c0().getText(), aiTranslatorFragment.m110417Z(), aiTranslatorFragment.m110290U0().m104959v()));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L0 */
    public static final Unit m110267L0(AiTranslatorFragment aiTranslatorFragment) {
        String strM110273S0 = aiTranslatorFragment.m110273S0();
        if (strM110273S0 != null) {
            Router.DefaultImpls.m108935d(aiTranslatorFragment.m110292W0(), new Router.BottomSheet.WordStatistics(strM110273S0, aiTranslatorFragment.m110420c0().getText()), null, 2, null);
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M0 */
    public static final Unit m110268M0(AiTranslatorFragment aiTranslatorFragment) {
        Router.DefaultImpls.m108935d(aiTranslatorFragment.m110292W0(), new Router.BottomSheet.KnownWords(aiTranslatorFragment.m110417Z()), null, 2, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N0 */
    public static final Unit m110269N0(AiTranslatorFragment aiTranslatorFragment, WordTranslator wordTranslator) {
        aiTranslatorFragment.m110275Y0().m108184l(new TranslatorEvent.ReceiveSynonyms(wordTranslator, aiTranslatorFragment.m110420c0().getText(), aiTranslatorFragment.m110417Z()));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O0 */
    public static final Unit m110270O0(AiTranslatorFragment aiTranslatorFragment, WordTranslator wordTranslator) {
        aiTranslatorFragment.m110275Y0().m108184l(new TranslatorEvent.ReceiveExamples(wordTranslator, aiTranslatorFragment.m110420c0().getText(), aiTranslatorFragment.m110417Z()));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P0 */
    public static final Unit m110271P0(AiTranslatorFragment aiTranslatorFragment, WordTranslator wordTranslator) {
        aiTranslatorFragment.m110275Y0().m108184l(new TranslatorEvent.ReceiveDefinitions(wordTranslator, aiTranslatorFragment.m110420c0().getText(), aiTranslatorFragment.m110417Z(), aiTranslatorFragment.m110417Z()));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q0 */
    public static final String m110272Q0(AiTranslatorFragment aiTranslatorFragment) {
        Bundle arguments = aiTranslatorFragment.getArguments();
        if (arguments != null) {
            return arguments.getString("FILE_NAME");
        }
        return null;
    }

    /* JADX INFO: renamed from: S0 */
    private final String m110273S0() {
        return (String) this.filename.getValue();
    }

    /* JADX INFO: renamed from: V0 */
    private final AiResponse m110274V0() {
        return (AiResponse) this.response.getValue();
    }

    /* JADX INFO: renamed from: Y0 */
    private final TranslatorViewModel m110275Y0() {
        return (TranslatorViewModel) this.translatorViewModel.getValue();
    }

    /* JADX INFO: renamed from: Z0 */
    private final WordsCountViewModel m110276Z0() {
        return (WordsCountViewModel) this.wordsCountViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a1 */
    public static final AiResponse m110277a1(AiTranslatorFragment aiTranslatorFragment) {
        TranslationResponse translationResponseM106111b = aiTranslatorFragment.m110420c0().m106111b();
        Intrinsics.m151742h(translationResponseM106111b, "null cannot be cast to non-null type com.kursx.smartbook.server.ai.AiResponse");
        return (AiResponse) translationResponseM106111b;
    }

    /* JADX INFO: renamed from: R0 */
    public final AiContextTranslationHolderFactory m110288R0() {
        AiContextTranslationHolderFactory aiContextTranslationHolderFactory = this.aiContextTranslationHolderFactory;
        if (aiContextTranslationHolderFactory != null) {
            return aiContextTranslationHolderFactory;
        }
        Intrinsics.m151734B("aiContextTranslationHolderFactory");
        return null;
    }

    /* JADX INFO: renamed from: T0 */
    public final KnownWordsRepository m110289T0() {
        KnownWordsRepository knownWordsRepository = this.knownWordsRepository;
        if (knownWordsRepository != null) {
            return knownWordsRepository;
        }
        Intrinsics.m151734B("knownWordsRepository");
        return null;
    }

    /* JADX INFO: renamed from: U0 */
    public final Preferences m110290U0() {
        Preferences preferences = this.prefs;
        if (preferences != null) {
            return preferences;
        }
        Intrinsics.m151734B("prefs");
        return null;
    }

    @Override // com.kursx.smartbook.translation.fragment.TranslationFragment
    /* JADX INFO: renamed from: W */
    public Colors mo110291W() {
        Colors colors = this.colors;
        if (colors != null) {
            return colors;
        }
        Intrinsics.m151734B("colors");
        return null;
    }

    /* JADX INFO: renamed from: W0 */
    public final Router m110292W0() {
        Router router = this.router;
        if (router != null) {
            return router;
        }
        Intrinsics.m151734B("router");
        return null;
    }

    @Override // com.kursx.smartbook.translation.fragment.TranslationFragment
    /* JADX INFO: renamed from: X0, reason: merged with bridge method [inline-methods] */
    public AiTranslationAdapter mo110295d0() {
        Integer num;
        HashMap wordsCount;
        WordTop wordTopM108609c = WordTop.INSTANCE.m108609c(m110420c0().getText(), m110417Z());
        BookWordsDto bookWordsDtoM111206o = m110276Z0().m111206o();
        if (bookWordsDtoM111206o == null || (wordsCount = bookWordsDtoM111206o.getWordsCount()) == null) {
            num = null;
        } else {
            String lowerCase = m110420c0().getText().toLowerCase(Locale.ROOT);
            Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
            num = (Integer) wordsCount.get(lowerCase);
        }
        Translator translatorM102627a = Translator.INSTANCE.m102627a(m110420c0().getTranslator());
        Intrinsics.m151742h(translatorM102627a, "null cannot be cast to non-null type com.kursx.smartbook.entities.WordTranslator");
        final WordTranslator wordTranslator = (WordTranslator) translatorM102627a;
        Colors colorsMo110291W = mo110291W();
        boolean zM110419b0 = m110419b0();
        Preferences preferencesM110290U0 = m110290U0();
        HorizontalItem horizontalItem = new HorizontalItem(m110420c0().getText(), m110417Z(), wordTopM108609c, num);
        KnownWordsRepository knownWordsRepositoryM110289T0 = m110289T0();
        String translation = m110274V0().getTranslation();
        String translations = m110274V0().getTranslations();
        Set transcriptions = m110274V0().getTranscriptions();
        Typeface typefaceMo107257b = mo110294Y().mo107257b(m110417Z());
        Colors colorsMo110291W2 = mo110291W();
        Context contextRequireContext = requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
        TextPreferences textPreferences = m110419b0() ? new TextPreferences(typefaceMo107257b, Integer.valueOf(colorsMo110291W2.m108900d(contextRequireContext)), null, 4, null) : null;
        Typeface typefaceMo107258c = mo110294Y().mo107258c();
        Colors colorsMo110291W3 = mo110291W();
        Context contextRequireContext2 = requireContext();
        Intrinsics.m151743i(contextRequireContext2, "requireContext(...)");
        TextPreferences textPreferences2 = m110419b0() ? new TextPreferences(typefaceMo107258c, Integer.valueOf(colorsMo110291W3.m108905j(contextRequireContext2)), null, 4, null) : null;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        return new AiTranslationAdapter(colorsMo110291W, zM110419b0, m110288R0(), preferencesM110290U0, horizontalItem, knownWordsRepositoryM110289T0, m110420c0().getText(), translation, translations, transcriptions, m110274V0().getInitial(), m110422f0(), textPreferences, textPreferences2, LifecycleOwnerKt.m31350a(viewLifecycleOwner), m110275Y0().getEffects(), new Function0() { // from class: d1.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AiTranslatorFragment.m110267L0(this.f162289b);
            }
        }, new Function0() { // from class: d1.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AiTranslatorFragment.m110268M0(this.f162295b);
            }
        }, new Function0() { // from class: d1.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AiTranslatorFragment.m110269N0(this.f162296b, wordTranslator);
            }
        }, new Function0() { // from class: d1.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AiTranslatorFragment.m110270O0(this.f162298b, wordTranslator);
            }
        }, new Function0() { // from class: d1.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AiTranslatorFragment.m110271P0(this.f162300b, wordTranslator);
            }
        }, new Function0() { // from class: d1.n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AiTranslatorFragment.m110260E0(this.f162302b, wordTranslator);
            }
        }, new Function0() { // from class: d1.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AiTranslatorFragment.m110261F0(this.f162275b, wordTranslator);
            }
        }, new Function0() { // from class: d1.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AiTranslatorFragment.m110262G0(this.f162278b, wordTranslator);
            }
        }, new Function0() { // from class: d1.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AiTranslatorFragment.m110263H0(this.f162281b, wordTranslator);
            }
        }, new Function0() { // from class: d1.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AiTranslatorFragment.m110264I0(this.f162284b, wordTranslator);
            }
        }, new Function0() { // from class: d1.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AiTranslatorFragment.m110265J0(this.f162291b, wordTranslator);
            }
        }, new Function0() { // from class: d1.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AiTranslatorFragment.m110266K0(this.f162293b, wordTranslator);
            }
        });
    }

    @Override // com.kursx.smartbook.translation.fragment.TranslationFragment
    /* JADX INFO: renamed from: Y */
    public IFonts mo110294Y() {
        IFonts iFonts = this.fonts;
        if (iFonts != null) {
            return iFonts;
        }
        Intrinsics.m151734B("fonts");
        return null;
    }
}
