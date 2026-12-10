package com.kursx.smartbook.translation.fragment;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.p504lifecycle.LifecycleCoroutineScope;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import com.json.C13371cr;
import com.kursx.smartbook.common.StringExtensions_androidKt;
import com.kursx.smartbook.database.repository.KnownWordsRepository;
import com.kursx.smartbook.entities.TextTranslator;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.text.TextTranslationResponse;
import com.kursx.smartbook.shared.ABTesting;
import com.kursx.smartbook.shared.IFonts;
import com.kursx.smartbook.shared.dto.TranslationResponse;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.preferences.TextPreferences;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.translation.TranslatorExtensionsKt;
import com.kursx.smartbook.translation.adapter.TextTranslationAdapter;
import com.kursx.smartbook.translation.fragment.TextTranslatorFragment;
import com.kursx.smartbook.translation.holder.AiTextTranslationHolderFactory;
import com.kursx.smartbook.translation.p224vm.TranslatorEvent;
import com.kursx.smartbook.translation.p224vm.TranslatorViewModel;
import com.kursx.smartbook.words.count.WordsCountViewModel;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 f2\u00020\u0001:\u0001gB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0012\u001a\u00020\u000b8\u0016@\u0016X\u0097.¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u001a\u001a\u00020\u00138\u0016@\u0016X\u0097.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u00102\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010:\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010B\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001b\u0010H\u001a\u00020C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u001b\u0010M\u001a\u00020I8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010E\u001a\u0004\bK\u0010LR\u001b\u0010R\u001a\u00020N8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u0010E\u001a\u0004\bP\u0010QR\u001d\u0010W\u001a\u0004\u0018\u00010S8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bT\u0010E\u001a\u0004\bU\u0010VR\u001b\u0010\\\u001a\u00020X8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bY\u0010E\u001a\u0004\bZ\u0010[R\u001b\u0010a\u001a\u00020]8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b^\u0010E\u001a\u0004\b_\u0010`R\u0014\u0010e\u001a\u00020b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bc\u0010d¨\u0006h"}, m150671d2 = {"Lcom/kursx/smartbook/translation/fragment/TextTranslatorFragment;", "Lcom/kursx/smartbook/translation/fragment/TranslationFragment;", "<init>", "()V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/kursx/smartbook/shared/preferences/Colors;", "o", "Lcom/kursx/smartbook/shared/preferences/Colors;", "W", "()Lcom/kursx/smartbook/shared/preferences/Colors;", "setColors", "(Lcom/kursx/smartbook/shared/preferences/Colors;)V", "colors", "Lcom/kursx/smartbook/shared/IFonts;", TtmlNode.TAG_P, "Lcom/kursx/smartbook/shared/IFonts;", "Y", "()Lcom/kursx/smartbook/shared/IFonts;", "setFonts", "(Lcom/kursx/smartbook/shared/IFonts;)V", "fonts", "Lcom/kursx/smartbook/shared/ABTesting;", CampaignEx.JSON_KEY_AD_Q, "Lcom/kursx/smartbook/shared/ABTesting;", "B0", "()Lcom/kursx/smartbook/shared/ABTesting;", "setAbTesting", "(Lcom/kursx/smartbook/shared/ABTesting;)V", "abTesting", "Lcom/kursx/smartbook/shared/routing/Router;", "r", "Lcom/kursx/smartbook/shared/routing/Router;", "H0", "()Lcom/kursx/smartbook/shared/routing/Router;", "setRouter", "(Lcom/kursx/smartbook/shared/routing/Router;)V", "router", "Lcom/kursx/smartbook/prefs/Preferences;", "s", "Lcom/kursx/smartbook/prefs/Preferences;", "F0", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "t", "Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "E0", "()Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "setKnownWordsRepository", "(Lcom/kursx/smartbook/database/repository/KnownWordsRepository;)V", "knownWordsRepository", "Lcom/kursx/smartbook/translation/holder/AiTextTranslationHolderFactory;", "u", "Lcom/kursx/smartbook/translation/holder/AiTextTranslationHolderFactory;", "C0", "()Lcom/kursx/smartbook/translation/holder/AiTextTranslationHolderFactory;", "setAiTextTranslationHolderFactory", "(Lcom/kursx/smartbook/translation/holder/AiTextTranslationHolderFactory;)V", "aiTextTranslationHolderFactory", "Lcom/kursx/smartbook/words/count/WordsCountViewModel;", "v", "Lkotlin/Lazy;", "M0", "()Lcom/kursx/smartbook/words/count/WordsCountViewModel;", "wordsCountViewModel", "Lcom/kursx/smartbook/translation/vm/TranslatorViewModel;", "w", "L0", "()Lcom/kursx/smartbook/translation/vm/TranslatorViewModel;", "translatorViewModel", "Lcom/kursx/smartbook/server/text/TextTranslationResponse;", "x", "G0", "()Lcom/kursx/smartbook/server/text/TextTranslationResponse;", C13371cr.f99728n, "", "y", "D0", "()Ljava/lang/String;", "filename", "Lcom/kursx/smartbook/entities/TextTranslator;", "z", "K0", "()Lcom/kursx/smartbook/entities/TextTranslator;", "translator", "", "A", "I0", "()Z", "translationVisible", "Lcom/kursx/smartbook/translation/adapter/TextTranslationAdapter;", "J0", "()Lcom/kursx/smartbook/translation/adapter/TextTranslationAdapter;", "translationsAdapter", "B", "Companion", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class TextTranslatorFragment extends Hilt_TextTranslatorFragment {

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public Colors colors;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public IFonts fonts;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public ABTesting abTesting;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public Router router;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public Preferences prefs;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public KnownWordsRepository knownWordsRepository;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public AiTextTranslationHolderFactory aiTextTranslationHolderFactory;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final Lazy wordsCountViewModel;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final Lazy translatorViewModel;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final Lazy response = LazyKt.m150666b(new Function0() { // from class: d1.v
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TextTranslatorFragment.m110380N0(this.f162311b);
        }
    });

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final Lazy filename = LazyKt.m150666b(new Function0() { // from class: d1.w
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TextTranslatorFragment.m110373A0(this.f162312b);
        }
    });

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final Lazy translator = LazyKt.m150666b(new Function0() { // from class: d1.x
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TextTranslatorFragment.m110382P0(this.f162313b);
        }
    });

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final Lazy translationVisible = LazyKt.m150666b(new Function0() { // from class: d1.y
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(TextTranslatorFragment.m110381O0(this.f162314b));
        }
    });

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/translation/fragment/TextTranslatorFragment$Companion;", "", "<init>", "()V", "", "visible", "Lcom/kursx/smartbook/translation/fragment/TextTranslatorFragment;", "a", "(Z)Lcom/kursx/smartbook/translation/fragment/TextTranslatorFragment;", "", "VISIBLE", "Ljava/lang/String;", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final TextTranslatorFragment m110399a(boolean visible) {
            TextTranslatorFragment textTranslatorFragment = new TextTranslatorFragment();
            Bundle bundle = new Bundle();
            bundle.putBoolean("VISIBLE", visible);
            textTranslatorFragment.setArguments(bundle);
            return textTranslatorFragment;
        }
    }

    public TextTranslatorFragment() {
        final Function0 function0 = null;
        this.wordsCountViewModel = FragmentViewModelLazyKt.m31182c(this, Reflection.m151767b(WordsCountViewModel.class), new Function0<ViewModelStore>() { // from class: com.kursx.smartbook.translation.fragment.TextTranslatorFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = this.requireActivity().getViewModelStore();
                Intrinsics.m151743i(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<CreationExtras>() { // from class: com.kursx.smartbook.translation.fragment.TextTranslatorFragment$special$$inlined$activityViewModels$default$2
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.kursx.smartbook.translation.fragment.TextTranslatorFragment$special$$inlined$activityViewModels$default$3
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
        this.translatorViewModel = FragmentViewModelLazyKt.m31182c(this, Reflection.m151767b(TranslatorViewModel.class), new Function0<ViewModelStore>() { // from class: com.kursx.smartbook.translation.fragment.TextTranslatorFragment$special$$inlined$activityViewModels$default$4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = this.requireActivity().getViewModelStore();
                Intrinsics.m151743i(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<CreationExtras>() { // from class: com.kursx.smartbook.translation.fragment.TextTranslatorFragment$special$$inlined$activityViewModels$default$5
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.kursx.smartbook.translation.fragment.TextTranslatorFragment$special$$inlined$activityViewModels$default$6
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
    /* JADX INFO: renamed from: A0 */
    public static final String m110373A0(TextTranslatorFragment textTranslatorFragment) {
        return textTranslatorFragment.requireArguments().getString("FILE_NAME");
    }

    /* JADX INFO: renamed from: D0 */
    private final String m110374D0() {
        return (String) this.filename.getValue();
    }

    /* JADX INFO: renamed from: G0 */
    private final TextTranslationResponse m110375G0() {
        return (TextTranslationResponse) this.response.getValue();
    }

    /* JADX INFO: renamed from: I0 */
    private final boolean m110376I0() {
        return ((Boolean) this.translationVisible.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: K0 */
    private final TextTranslator m110377K0() {
        return (TextTranslator) this.translator.getValue();
    }

    /* JADX INFO: renamed from: L0 */
    private final TranslatorViewModel m110378L0() {
        return (TranslatorViewModel) this.translatorViewModel.getValue();
    }

    /* JADX INFO: renamed from: M0 */
    private final WordsCountViewModel m110379M0() {
        return (WordsCountViewModel) this.wordsCountViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N0 */
    public static final TextTranslationResponse m110380N0(TextTranslatorFragment textTranslatorFragment) {
        TranslationResponse translationResponseM106111b = textTranslatorFragment.m110420c0().m106111b();
        Intrinsics.m151742h(translationResponseM106111b, "null cannot be cast to non-null type com.kursx.smartbook.server.text.TextTranslationResponse");
        return (TextTranslationResponse) translationResponseM106111b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O0 */
    public static final boolean m110381O0(TextTranslatorFragment textTranslatorFragment) {
        return textTranslatorFragment.requireArguments().getBoolean("VISIBLE", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P0 */
    public static final TextTranslator m110382P0(TextTranslatorFragment textTranslatorFragment) {
        Translator translatorM102627a = Translator.INSTANCE.m102627a(textTranslatorFragment.m110420c0().getTranslator());
        Intrinsics.m151742h(translatorM102627a, "null cannot be cast to non-null type com.kursx.smartbook.entities.TextTranslator");
        return (TextTranslator) translatorM102627a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x0 */
    public static final Unit m110390x0(TextTranslatorFragment textTranslatorFragment) {
        String strM110374D0 = textTranslatorFragment.m110374D0();
        if (strM110374D0 != null) {
            Router.DefaultImpls.m108935d(textTranslatorFragment.m110397H0(), new Router.BottomSheet.WordStatistics(strM110374D0, textTranslatorFragment.m110420c0().getText()), null, 2, null);
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y0 */
    public static final Unit m110391y0(TextTranslatorFragment textTranslatorFragment) {
        Router.DefaultImpls.m108935d(textTranslatorFragment.m110397H0(), new Router.BottomSheet.KnownWords(textTranslatorFragment.m110417Z()), null, 2, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z0 */
    public static final Unit m110392z0(TextTranslatorFragment textTranslatorFragment, String sentence) {
        Intrinsics.m151744j(sentence, "sentence");
        TranslatorViewModel translatorViewModelM110378L0 = textTranslatorFragment.m110378L0();
        Translator translatorM102627a = Translator.INSTANCE.m102627a(textTranslatorFragment.m110420c0().getTranslator());
        Intrinsics.m151742h(translatorM102627a, "null cannot be cast to non-null type com.kursx.smartbook.entities.TextTranslator");
        translatorViewModelM110378L0.m108184l(new TranslatorEvent.ReceiveGramma((TextTranslator) translatorM102627a, sentence, textTranslatorFragment.m110417Z()));
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: B0 */
    public final ABTesting m110393B0() {
        ABTesting aBTesting = this.abTesting;
        if (aBTesting != null) {
            return aBTesting;
        }
        Intrinsics.m151734B("abTesting");
        return null;
    }

    /* JADX INFO: renamed from: C0 */
    public final AiTextTranslationHolderFactory m110394C0() {
        AiTextTranslationHolderFactory aiTextTranslationHolderFactory = this.aiTextTranslationHolderFactory;
        if (aiTextTranslationHolderFactory != null) {
            return aiTextTranslationHolderFactory;
        }
        Intrinsics.m151734B("aiTextTranslationHolderFactory");
        return null;
    }

    /* JADX INFO: renamed from: E0 */
    public final KnownWordsRepository m110395E0() {
        KnownWordsRepository knownWordsRepository = this.knownWordsRepository;
        if (knownWordsRepository != null) {
            return knownWordsRepository;
        }
        Intrinsics.m151734B("knownWordsRepository");
        return null;
    }

    /* JADX INFO: renamed from: F0 */
    public final Preferences m110396F0() {
        Preferences preferences = this.prefs;
        if (preferences != null) {
            return preferences;
        }
        Intrinsics.m151734B("prefs");
        return null;
    }

    /* JADX INFO: renamed from: H0 */
    public final Router m110397H0() {
        Router router = this.router;
        if (router != null) {
            return router;
        }
        Intrinsics.m151734B("router");
        return null;
    }

    @Override // com.kursx.smartbook.translation.fragment.TranslationFragment
    /* JADX INFO: renamed from: J0, reason: merged with bridge method [inline-methods] */
    public TextTranslationAdapter mo110295d0() {
        TextPreferences textPreferences;
        Preferences preferencesM110396F0 = m110396F0();
        TextTranslator textTranslatorM110377K0 = m110377K0();
        Flow effects = m110378L0().getEffects();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        LifecycleCoroutineScope lifecycleCoroutineScopeM31350a = LifecycleOwnerKt.m31350a(viewLifecycleOwner);
        AiTextTranslationHolderFactory aiTextTranslationHolderFactoryM110394C0 = m110394C0();
        boolean zM110376I0 = m110376I0();
        String text = m110420c0().getText();
        String strM110417Z = m110417Z();
        String strM106519e = m110375G0().m106519e();
        if (m110419b0()) {
            Typeface typefaceMo107258c = mo110294Y().mo107258c();
            Colors colorsMo110291W = mo110291W();
            Context contextRequireContext = requireContext();
            Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
            textPreferences = new TextPreferences(typefaceMo107258c, Integer.valueOf(colorsMo110291W.m108905j(contextRequireContext)), Float.valueOf(m110393B0().m108127j(m110417Z()) * 1.2f));
        } else {
            textPreferences = new TextPreferences(null, null, Float.valueOf(m110393B0().m108127j(m110417Z()) * 1.2f), 3, null);
        }
        return new TextTranslationAdapter(preferencesM110396F0, textTranslatorM110377K0, effects, lifecycleCoroutineScopeM31350a, aiTextTranslationHolderFactoryM110394C0, zM110376I0, text, strM110417Z, strM106519e, textPreferences, m110395E0(), mo110291W(), m110379M0(), new Function0() { // from class: d1.z
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TextTranslatorFragment.m110390x0(this.f162315b);
            }
        }, new Function0() { // from class: d1.a0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TextTranslatorFragment.m110391y0(this.f162274b);
            }
        }, new Function1() { // from class: d1.b0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TextTranslatorFragment.m110392z0(this.f162277b, (String) obj);
            }
        });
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

    @Override // com.kursx.smartbook.translation.fragment.TranslationFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        if (m110376I0() || StringExtensions_androidKt.m101054a(m110420c0().getText()) || TranslatorExtensionsKt.m110174c(m110377K0())) {
            super.onViewCreated(view, savedInstanceState);
        } else {
            ViewExtensionsKt.m108795p(view);
        }
    }
}
