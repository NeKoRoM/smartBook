package com.kursx.smartbook.translation.fragment;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import com.kursx.smartbook.shared.IFonts;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.translation.adapter.TranslationAdapter;
import com.kursx.smartbook.translation.fragment.YandexTranslationFragment;
import com.kursx.smartbook.translation.provider.YandexAdaptersProvider;
import com.kursx.smartbook.words.count.WordsCountViewModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0016@\u0016X\u0097.¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u0013\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u001b\u001a\u00020\u00148\u0016@\u0016X\u0097.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006&"}, m150671d2 = {"Lcom/kursx/smartbook/translation/fragment/YandexTranslationFragment;", "Lcom/kursx/smartbook/translation/fragment/TranslationFragment;", "<init>", "()V", "Lcom/kursx/smartbook/shared/preferences/Colors;", "o", "Lcom/kursx/smartbook/shared/preferences/Colors;", "W", "()Lcom/kursx/smartbook/shared/preferences/Colors;", "setColors", "(Lcom/kursx/smartbook/shared/preferences/Colors;)V", "colors", "Lcom/kursx/smartbook/translation/provider/YandexAdaptersProvider$Factory;", TtmlNode.TAG_P, "Lcom/kursx/smartbook/translation/provider/YandexAdaptersProvider$Factory;", "t0", "()Lcom/kursx/smartbook/translation/provider/YandexAdaptersProvider$Factory;", "setFactory", "(Lcom/kursx/smartbook/translation/provider/YandexAdaptersProvider$Factory;)V", "factory", "Lcom/kursx/smartbook/shared/IFonts;", CampaignEx.JSON_KEY_AD_Q, "Lcom/kursx/smartbook/shared/IFonts;", "Y", "()Lcom/kursx/smartbook/shared/IFonts;", "setFonts", "(Lcom/kursx/smartbook/shared/IFonts;)V", "fonts", "Lcom/kursx/smartbook/translation/provider/YandexAdaptersProvider;", "r", "Lkotlin/Lazy;", "s0", "()Lcom/kursx/smartbook/translation/provider/YandexAdaptersProvider;", "adaptersProvider", "Lcom/kursx/smartbook/translation/adapter/TranslationAdapter;", "u0", "()Lcom/kursx/smartbook/translation/adapter/TranslationAdapter;", "translationsAdapter", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class YandexTranslationFragment extends Hilt_YandexTranslationFragment {

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public Colors colors;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public YandexAdaptersProvider.Factory factory;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public IFonts fonts;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final Lazy adaptersProvider = LazyKt.m150666b(new Function0() { // from class: d1.g0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return YandexTranslationFragment.m110426r0(this.f162290b);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r0 */
    public static final YandexAdaptersProvider m110426r0(final YandexTranslationFragment yandexTranslationFragment) {
        YandexAdaptersProvider.Factory factoryM110428t0 = yandexTranslationFragment.m110428t0();
        Context contextRequireContext = yandexTranslationFragment.requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
        Bundle bundleRequireArguments = yandexTranslationFragment.requireArguments();
        Intrinsics.m151743i(bundleRequireArguments, "requireArguments(...)");
        final Function0 function0 = null;
        return factoryM110428t0.mo99719a(contextRequireContext, bundleRequireArguments, yandexTranslationFragment.m110420c0(), (WordsCountViewModel) FragmentViewModelLazyKt.m31182c(yandexTranslationFragment, Reflection.m151767b(WordsCountViewModel.class), new Function0<ViewModelStore>() { // from class: com.kursx.smartbook.translation.fragment.YandexTranslationFragment$adaptersProvider_delegate$lambda$0$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = yandexTranslationFragment.requireActivity().getViewModelStore();
                Intrinsics.m151743i(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<CreationExtras>() { // from class: com.kursx.smartbook.translation.fragment.YandexTranslationFragment$adaptersProvider_delegate$lambda$0$$inlined$activityViewModels$default$2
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
                CreationExtras defaultViewModelCreationExtras = yandexTranslationFragment.requireActivity().getDefaultViewModelCreationExtras();
                Intrinsics.m151743i(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.kursx.smartbook.translation.fragment.YandexTranslationFragment$adaptersProvider_delegate$lambda$0$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = yandexTranslationFragment.requireActivity().getDefaultViewModelProviderFactory();
                Intrinsics.m151743i(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        }).getValue());
    }

    /* JADX INFO: renamed from: s0 */
    private final YandexAdaptersProvider m110427s0() {
        return (YandexAdaptersProvider) this.adaptersProvider.getValue();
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

    /* JADX INFO: renamed from: t0 */
    public final YandexAdaptersProvider.Factory m110428t0() {
        YandexAdaptersProvider.Factory factory = this.factory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.m151734B("factory");
        return null;
    }

    @Override // com.kursx.smartbook.translation.fragment.TranslationFragment
    /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
    public TranslationAdapter mo110295d0() {
        return m110427s0().m110607i();
    }
}
