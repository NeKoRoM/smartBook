package com.kursx.smartbook.translation.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.json.C14170v8;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.oxford.OxfordResponse;
import com.kursx.smartbook.shared.IFonts;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.view.RecyclerTouchDisallower;
import com.kursx.smartbook.translation.TranslationViewPager;
import com.kursx.smartbook.translation.adapter.TranslationAdapter;
import com.kursx.smartbook.translation.fragment.OxfordTranslatorFragment;
import com.kursx.smartbook.translation.oxford.DefinitionsAdapter;
import com.kursx.smartbook.translation.oxford.PronunciationAdapter;
import com.kursx.smartbook.translation.provider.OxfordAdaptersProvider;
import com.kursx.smartbook.words.count.WordsCountViewModel;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0014\u001a\u00020\r8\u0016@\u0016X\u0097.¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u001c\u001a\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010,\u001a\u00020%8\u0016@\u0016X\u0097.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001b\u00102\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0014\u00106\u001a\u0002038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00105¨\u00067"}, m150671d2 = {"Lcom/kursx/smartbook/translation/fragment/OxfordTranslatorFragment;", "Lcom/kursx/smartbook/translation/fragment/TranslationFragment;", "<init>", "()V", "", C14170v8.h.f104147L, "", "u0", "(I)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "g0", "(Landroid/view/View;)V", "Lcom/kursx/smartbook/shared/preferences/Colors;", "o", "Lcom/kursx/smartbook/shared/preferences/Colors;", "W", "()Lcom/kursx/smartbook/shared/preferences/Colors;", "setColors", "(Lcom/kursx/smartbook/shared/preferences/Colors;)V", "colors", "Lcom/kursx/smartbook/prefs/Preferences;", TtmlNode.TAG_P, "Lcom/kursx/smartbook/prefs/Preferences;", "x0", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "Lcom/kursx/smartbook/translation/provider/OxfordAdaptersProvider$Factory;", CampaignEx.JSON_KEY_AD_Q, "Lcom/kursx/smartbook/translation/provider/OxfordAdaptersProvider$Factory;", "w0", "()Lcom/kursx/smartbook/translation/provider/OxfordAdaptersProvider$Factory;", "setFactory", "(Lcom/kursx/smartbook/translation/provider/OxfordAdaptersProvider$Factory;)V", "factory", "Lcom/kursx/smartbook/shared/IFonts;", "r", "Lcom/kursx/smartbook/shared/IFonts;", "Y", "()Lcom/kursx/smartbook/shared/IFonts;", "setFonts", "(Lcom/kursx/smartbook/shared/IFonts;)V", "fonts", "Lcom/kursx/smartbook/translation/provider/OxfordAdaptersProvider;", "s", "Lkotlin/Lazy;", "v0", "()Lcom/kursx/smartbook/translation/provider/OxfordAdaptersProvider;", "adaptersProvider", "Lcom/kursx/smartbook/translation/adapter/TranslationAdapter;", "y0", "()Lcom/kursx/smartbook/translation/adapter/TranslationAdapter;", "translationsAdapter", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class OxfordTranslatorFragment extends Hilt_OxfordTranslatorFragment {

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public Colors colors;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public Preferences prefs;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public OxfordAdaptersProvider.Factory factory;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public IFonts fonts;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final Lazy adaptersProvider = LazyKt.m150666b(new Function0() { // from class: d1.r
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return OxfordTranslatorFragment.m110352t0(this.f162307b);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t0 */
    public static final OxfordAdaptersProvider m110352t0(final OxfordTranslatorFragment oxfordTranslatorFragment) {
        OxfordAdaptersProvider.Factory factoryM110356w0 = oxfordTranslatorFragment.m110356w0();
        Context contextRequireContext = oxfordTranslatorFragment.requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
        Bundle bundleRequireArguments = oxfordTranslatorFragment.requireArguments();
        Intrinsics.m151743i(bundleRequireArguments, "requireArguments(...)");
        final Function0 function0 = null;
        return factoryM110356w0.mo99717a(contextRequireContext, bundleRequireArguments, oxfordTranslatorFragment.m110420c0(), (WordsCountViewModel) FragmentViewModelLazyKt.m31182c(oxfordTranslatorFragment, Reflection.m151767b(WordsCountViewModel.class), new Function0<ViewModelStore>() { // from class: com.kursx.smartbook.translation.fragment.OxfordTranslatorFragment$adaptersProvider_delegate$lambda$0$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = oxfordTranslatorFragment.requireActivity().getViewModelStore();
                Intrinsics.m151743i(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<CreationExtras>() { // from class: com.kursx.smartbook.translation.fragment.OxfordTranslatorFragment$adaptersProvider_delegate$lambda$0$$inlined$activityViewModels$default$2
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
                CreationExtras defaultViewModelCreationExtras = oxfordTranslatorFragment.requireActivity().getDefaultViewModelCreationExtras();
                Intrinsics.m151743i(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.kursx.smartbook.translation.fragment.OxfordTranslatorFragment$adaptersProvider_delegate$lambda$0$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = oxfordTranslatorFragment.requireActivity().getDefaultViewModelProviderFactory();
                Intrinsics.m151743i(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        }).getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u0 */
    public final void m110353u0(int position) {
        if (getAdapter().getPages().size() <= 1 || !Intrinsics.m151739e(((RecyclerView) getAdapter().getPages().get(position)).getTag(R.id.f117438v), "DEFINITIONS")) {
            ViewExtensionsKt.m108795p(m110418a0());
        } else {
            ViewExtensionsKt.m108797r(m110418a0());
        }
    }

    /* JADX INFO: renamed from: v0 */
    private final OxfordAdaptersProvider m110354v0() {
        return (OxfordAdaptersProvider) this.adaptersProvider.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z0 */
    public static final void m110355z0(OxfordTranslatorFragment oxfordTranslatorFragment, View view) {
        ArrayList<Integer> heights;
        Preferences preferencesM110357x0 = oxfordTranslatorFragment.m110357x0();
        KeyValue.Companion companion = KeyValue.INSTANCE;
        if (preferencesM110357x0.m104949j(companion.m104904d())) {
            ViewExtensionsKt.m108795p(oxfordTranslatorFragment.m110418a0());
        }
        ViewExtensionsKt.m108774G(oxfordTranslatorFragment.getAdapter().getPages(), 0, 1);
        TranslationViewPager translationViewPagerM110421e0 = oxfordTranslatorFragment.m110421e0();
        if (!(translationViewPagerM110421e0 instanceof TranslationViewPager)) {
            translationViewPagerM110421e0 = null;
        }
        if (translationViewPagerM110421e0 != null && (heights = translationViewPagerM110421e0.getHeights()) != null) {
        }
        boolean z2 = !oxfordTranslatorFragment.m110357x0().m104949j(companion.m104904d());
        oxfordTranslatorFragment.m110357x0().m104963z(companion.m104904d(), z2);
        oxfordTranslatorFragment.m110418a0().setSelected(z2);
        oxfordTranslatorFragment.m110421e0().setAdapter(oxfordTranslatorFragment.getAdapter());
        oxfordTranslatorFragment.m110421e0().mo41294O(0, true);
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

    /* JADX WARN: Code duplicated, block: B:9:0x0030  */
    @Override // com.kursx.smartbook.translation.fragment.TranslationFragment
    /* JADX INFO: renamed from: g0 */
    public void mo110317g0(View view) {
        Intrinsics.m151744j(view, "view");
        super.mo110317g0(view);
        PronunciationAdapter pronunciationAdapterM110580j = m110354v0().m110580j();
        if (pronunciationAdapterM110580j.getPronunciations().size() > 1) {
            RecyclerView recyclerView = new RecyclerView(requireContext());
            getAdapter().getPages().add(recyclerView);
            recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
            recyclerView.setAdapter(pronunciationAdapterM110580j);
        } else {
            OxfordResponse.Result.LexicalEntry.Entry.Pronunciation pronunciation = (OxfordResponse.Result.LexicalEntry.Entry.Pronunciation) CollectionsKt.m151154x0(pronunciationAdapterM110580j.getPronunciations(), 0);
            if ((pronunciation != null ? pronunciation.getAudioFile() : null) != null) {
                RecyclerView recyclerView2 = new RecyclerView(requireContext());
                getAdapter().getPages().add(recyclerView2);
                recyclerView2.setLayoutManager(new LinearLayoutManager(requireContext()));
                recyclerView2.setAdapter(pronunciationAdapterM110580j);
            }
        }
        DefinitionsAdapter definitionsAdapterM110579i = m110354v0().m110579i();
        if (definitionsAdapterM110579i != null) {
            RecyclerView recyclerView3 = new RecyclerView(requireContext());
            recyclerView3.setLayoutManager(new LinearLayoutManager(requireContext()));
            recyclerView3.setAdapter(definitionsAdapterM110579i);
            recyclerView3.setTag(R.id.f117438v, "DEFINITIONS");
            RecyclerView.LayoutManager layoutManager = recyclerView3.getLayoutManager();
            Intrinsics.m151742h(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            if (((LinearLayoutManager) layoutManager).findLastVisibleItemPosition() < mo110295d0().getItemCount() - 1) {
                recyclerView3.addOnItemTouchListener(new RecyclerTouchDisallower(m110421e0()));
            }
            Preferences preferencesM110357x0 = m110357x0();
            KeyValue.Companion companion = KeyValue.INSTANCE;
            if (preferencesM110357x0.m104949j(companion.m104904d()) || getAdapter().getPages().isEmpty()) {
                getAdapter().getPages().add(0, recyclerView3);
                m110353u0(0);
            } else {
                getAdapter().getPages().add(1, recyclerView3);
            }
            m110421e0().mo41303c(new ViewPager.OnPageChangeListener() { // from class: com.kursx.smartbook.translation.fragment.OxfordTranslatorFragment$initView$lambda$3$$inlined$addOnPageChangeListener$default$1
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                /* JADX INFO: renamed from: b */
                public void mo41264b(int position) {
                    this.f120350a.m110353u0(position);
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                /* JADX INFO: renamed from: c */
                public void mo41265c(int position, float positionOffset, int positionOffsetPixels) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                /* JADX INFO: renamed from: d */
                public void mo41266d(int state) {
                }
            });
            m110418a0().setSelected(m110357x0().m104949j(companion.m104904d()));
            m110418a0().setOnClickListener(new View.OnClickListener() { // from class: d1.s
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    OxfordTranslatorFragment.m110355z0(this.f162308b, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: w0 */
    public final OxfordAdaptersProvider.Factory m110356w0() {
        OxfordAdaptersProvider.Factory factory = this.factory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.m151734B("factory");
        return null;
    }

    /* JADX INFO: renamed from: x0 */
    public final Preferences m110357x0() {
        Preferences preferences = this.prefs;
        if (preferences != null) {
            return preferences;
        }
        Intrinsics.m151734B("prefs");
        return null;
    }

    @Override // com.kursx.smartbook.translation.fragment.TranslationFragment
    /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
    public TranslationAdapter mo110295d0() {
        return m110354v0().m110581k();
    }
}
