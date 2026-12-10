package com.kursx.smartbook.translation.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.core.os.BundleKt;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.kursx.smartbook.entities.WordTranslator;
import com.kursx.smartbook.shared.IFonts;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.translation.R;
import com.kursx.smartbook.translation.adapter.TranslationAdapter;
import com.kursx.smartbook.translation.fragment.ReversoTranslationFragment;
import com.kursx.smartbook.translation.provider.ReversoAdaptersProvider;
import com.kursx.smartbook.words.count.WordsCountViewModel;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u0010\u001a\u00020\t8\u0016@\u0016X\u0097.¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0018\u001a\u00020\u00118\u0016@\u0016X\u0097.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0014\u0010*\u001a\u00020'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006+"}, m150671d2 = {"Lcom/kursx/smartbook/translation/fragment/ReversoTranslationFragment;", "Lcom/kursx/smartbook/translation/fragment/TranslationFragment;", "<init>", "()V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "g0", "(Landroid/view/View;)V", "Lcom/kursx/smartbook/shared/preferences/Colors;", "o", "Lcom/kursx/smartbook/shared/preferences/Colors;", "W", "()Lcom/kursx/smartbook/shared/preferences/Colors;", "setColors", "(Lcom/kursx/smartbook/shared/preferences/Colors;)V", "colors", "Lcom/kursx/smartbook/shared/IFonts;", TtmlNode.TAG_P, "Lcom/kursx/smartbook/shared/IFonts;", "Y", "()Lcom/kursx/smartbook/shared/IFonts;", "setFonts", "(Lcom/kursx/smartbook/shared/IFonts;)V", "fonts", "Lcom/kursx/smartbook/translation/provider/ReversoAdaptersProvider$Factory;", CampaignEx.JSON_KEY_AD_Q, "Lcom/kursx/smartbook/translation/provider/ReversoAdaptersProvider$Factory;", "u0", "()Lcom/kursx/smartbook/translation/provider/ReversoAdaptersProvider$Factory;", "setFactory", "(Lcom/kursx/smartbook/translation/provider/ReversoAdaptersProvider$Factory;)V", "factory", "Lcom/kursx/smartbook/translation/provider/ReversoAdaptersProvider;", "r", "Lkotlin/Lazy;", "t0", "()Lcom/kursx/smartbook/translation/provider/ReversoAdaptersProvider;", "adaptersProvider", "Lcom/kursx/smartbook/translation/adapter/TranslationAdapter;", "v0", "()Lcom/kursx/smartbook/translation/adapter/TranslationAdapter;", "translationsAdapter", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class ReversoTranslationFragment extends Hilt_ReversoTranslationFragment {

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public Colors colors;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public IFonts fonts;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public ReversoAdaptersProvider.Factory factory;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final Lazy adaptersProvider = LazyKt.m150666b(new Function0() { // from class: d1.t
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ReversoTranslationFragment.m110365s0(this.f162309b);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s0 */
    public static final ReversoAdaptersProvider m110365s0(final ReversoTranslationFragment reversoTranslationFragment) {
        ReversoAdaptersProvider.Factory factoryM110368u0 = reversoTranslationFragment.m110368u0();
        Context contextRequireContext = reversoTranslationFragment.requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
        Bundle bundleRequireArguments = reversoTranslationFragment.requireArguments();
        Intrinsics.m151743i(bundleRequireArguments, "requireArguments(...)");
        final Function0 function0 = null;
        return factoryM110368u0.mo99718a(contextRequireContext, bundleRequireArguments, reversoTranslationFragment.m110420c0(), (WordsCountViewModel) FragmentViewModelLazyKt.m31182c(reversoTranslationFragment, Reflection.m151767b(WordsCountViewModel.class), new Function0<ViewModelStore>() { // from class: com.kursx.smartbook.translation.fragment.ReversoTranslationFragment$adaptersProvider_delegate$lambda$0$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = reversoTranslationFragment.requireActivity().getViewModelStore();
                Intrinsics.m151743i(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<CreationExtras>() { // from class: com.kursx.smartbook.translation.fragment.ReversoTranslationFragment$adaptersProvider_delegate$lambda$0$$inlined$activityViewModels$default$2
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
                CreationExtras defaultViewModelCreationExtras = reversoTranslationFragment.requireActivity().getDefaultViewModelCreationExtras();
                Intrinsics.m151743i(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.kursx.smartbook.translation.fragment.ReversoTranslationFragment$adaptersProvider_delegate$lambda$0$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = reversoTranslationFragment.requireActivity().getDefaultViewModelProviderFactory();
                Intrinsics.m151743i(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        }).getValue());
    }

    /* JADX INFO: renamed from: t0 */
    private final ReversoAdaptersProvider m110366t0() {
        return (ReversoAdaptersProvider) this.adaptersProvider.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w0 */
    public static final Unit m110367w0(ReversoTranslationFragment reversoTranslationFragment, String text) {
        Intrinsics.m151744j(text, "text");
        reversoTranslationFragment.requireActivity().getSupportFragmentManager().m30962H1("RESPONSE", BundleKt.m27422b(TuplesKt.m150704a("TRANSLATOR", WordTranslator.Reverso.getId()), TuplesKt.m150704a("TEXT", text)));
        return Unit.f175455a;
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

    @Override // com.kursx.smartbook.translation.fragment.TranslationFragment
    /* JADX INFO: renamed from: g0 */
    public void mo110317g0(View view) {
        Intrinsics.m151744j(view, "view");
        super.mo110317g0(view);
        m110366t0().m110596l(new Function1() { // from class: d1.u
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReversoTranslationFragment.m110367w0(this.f162310b, (String) obj);
            }
        });
        View viewFindViewById = view.findViewById(R.id.f119791a0);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext(), 0, false));
        ViewExtensionsKt.m108797r(recyclerView);
        recyclerView.setAdapter(m110366t0().m110594j());
    }

    /* JADX INFO: renamed from: u0 */
    public final ReversoAdaptersProvider.Factory m110368u0() {
        ReversoAdaptersProvider.Factory factory = this.factory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.m151734B("factory");
        return null;
    }

    @Override // com.kursx.smartbook.translation.fragment.TranslationFragment
    /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
    public TranslationAdapter mo110295d0() {
        return m110366t0().m110595k();
    }
}
