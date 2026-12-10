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
import androidx.viewpager.widget.ViewPager;
import com.json.C14170v8;
import com.kursx.smartbook.entities.WordTranslator;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.IFonts;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.view.RecyclerTouchDisallower;
import com.kursx.smartbook.translation.TranslationViewPager;
import com.kursx.smartbook.translation.fragment.GoogleWordTranslationFragment;
import com.kursx.smartbook.translation.google.GoogleDefinitionsAdapter;
import com.kursx.smartbook.translation.google.GoogleWordAdapter;
import com.kursx.smartbook.translation.provider.GoogleWordAdaptersProvider;
import com.kursx.smartbook.words.count.WordsCountViewModel;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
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

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0014\u001a\u00020\r8\u0016@\u0016X\u0097.¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u001c\u001a\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010$\u001a\u00020\u001d8\u0016@\u0016X\u0097.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010,\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001b\u00102\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0014\u00106\u001a\u0002038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00105¨\u00067"}, m150671d2 = {"Lcom/kursx/smartbook/translation/fragment/GoogleWordTranslationFragment;", "Lcom/kursx/smartbook/translation/fragment/TranslationFragment;", "<init>", "()V", "", C14170v8.h.f104147L, "", "v0", "(I)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "g0", "(Landroid/view/View;)V", "Lcom/kursx/smartbook/shared/IFonts;", "o", "Lcom/kursx/smartbook/shared/IFonts;", "Y", "()Lcom/kursx/smartbook/shared/IFonts;", "setFonts", "(Lcom/kursx/smartbook/shared/IFonts;)V", "fonts", "Lcom/kursx/smartbook/prefs/Preferences;", TtmlNode.TAG_P, "Lcom/kursx/smartbook/prefs/Preferences;", "y0", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "Lcom/kursx/smartbook/shared/preferences/Colors;", CampaignEx.JSON_KEY_AD_Q, "Lcom/kursx/smartbook/shared/preferences/Colors;", "W", "()Lcom/kursx/smartbook/shared/preferences/Colors;", "setColors", "(Lcom/kursx/smartbook/shared/preferences/Colors;)V", "colors", "Lcom/kursx/smartbook/translation/provider/GoogleWordAdaptersProvider$Factory;", "r", "Lcom/kursx/smartbook/translation/provider/GoogleWordAdaptersProvider$Factory;", "x0", "()Lcom/kursx/smartbook/translation/provider/GoogleWordAdaptersProvider$Factory;", "setFactory", "(Lcom/kursx/smartbook/translation/provider/GoogleWordAdaptersProvider$Factory;)V", "factory", "Lcom/kursx/smartbook/translation/provider/GoogleWordAdaptersProvider;", "s", "Lkotlin/Lazy;", "w0", "()Lcom/kursx/smartbook/translation/provider/GoogleWordAdaptersProvider;", "adaptersProvider", "Lcom/kursx/smartbook/translation/google/GoogleWordAdapter;", "z0", "()Lcom/kursx/smartbook/translation/google/GoogleWordAdapter;", "translationsAdapter", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class GoogleWordTranslationFragment extends Hilt_GoogleWordTranslationFragment {

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public IFonts fonts;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public Preferences prefs;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public Colors colors;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public GoogleWordAdaptersProvider.Factory factory;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final Lazy adaptersProvider = LazyKt.m150666b(new Function0() { // from class: d1.o
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return GoogleWordTranslationFragment.m110314u0(this.f162304b);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A0 */
    public static final Unit m110308A0(GoogleWordTranslationFragment googleWordTranslationFragment, String text) {
        Intrinsics.m151744j(text, "text");
        googleWordTranslationFragment.requireActivity().getSupportFragmentManager().m30962H1("RESPONSE", BundleKt.m27422b(TuplesKt.m150704a("TRANSLATOR", WordTranslator.GoogleWord.getId()), TuplesKt.m150704a("TEXT", text)));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B0 */
    public static final void m110309B0(GoogleWordTranslationFragment googleWordTranslationFragment, View view) {
        ArrayList<Integer> heights;
        Preferences preferencesM110319y0 = googleWordTranslationFragment.m110319y0();
        KeyValue.Companion companion = KeyValue.INSTANCE;
        if (preferencesM110319y0.m104949j(companion.m104904d())) {
            ViewExtensionsKt.m108795p(googleWordTranslationFragment.m110418a0());
        }
        ViewExtensionsKt.m108774G(googleWordTranslationFragment.getAdapter().getPages(), 0, 1);
        TranslationViewPager translationViewPagerM110421e0 = googleWordTranslationFragment.m110421e0();
        if (!(translationViewPagerM110421e0 instanceof TranslationViewPager)) {
            translationViewPagerM110421e0 = null;
        }
        if (translationViewPagerM110421e0 != null && (heights = translationViewPagerM110421e0.getHeights()) != null) {
        }
        boolean z2 = !googleWordTranslationFragment.m110319y0().m104949j(companion.m104904d());
        googleWordTranslationFragment.m110319y0().m104963z(companion.m104904d(), z2);
        googleWordTranslationFragment.m110421e0().setAdapter(googleWordTranslationFragment.getAdapter());
        googleWordTranslationFragment.m110421e0().mo41294O(0, true);
        googleWordTranslationFragment.m110418a0().setSelected(z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u0 */
    public static final GoogleWordAdaptersProvider m110314u0(final GoogleWordTranslationFragment googleWordTranslationFragment) {
        GoogleWordAdaptersProvider.Factory factoryM110318x0 = googleWordTranslationFragment.m110318x0();
        Context contextRequireContext = googleWordTranslationFragment.requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
        Bundle bundleRequireArguments = googleWordTranslationFragment.requireArguments();
        Intrinsics.m151743i(bundleRequireArguments, "requireArguments(...)");
        final Function0 function0 = null;
        return factoryM110318x0.mo99716a(contextRequireContext, bundleRequireArguments, googleWordTranslationFragment.m110420c0(), (WordsCountViewModel) FragmentViewModelLazyKt.m31182c(googleWordTranslationFragment, Reflection.m151767b(WordsCountViewModel.class), new Function0<ViewModelStore>() { // from class: com.kursx.smartbook.translation.fragment.GoogleWordTranslationFragment$adaptersProvider_delegate$lambda$0$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = googleWordTranslationFragment.requireActivity().getViewModelStore();
                Intrinsics.m151743i(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<CreationExtras>() { // from class: com.kursx.smartbook.translation.fragment.GoogleWordTranslationFragment$adaptersProvider_delegate$lambda$0$$inlined$activityViewModels$default$2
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
                CreationExtras defaultViewModelCreationExtras = googleWordTranslationFragment.requireActivity().getDefaultViewModelCreationExtras();
                Intrinsics.m151743i(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.kursx.smartbook.translation.fragment.GoogleWordTranslationFragment$adaptersProvider_delegate$lambda$0$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = googleWordTranslationFragment.requireActivity().getDefaultViewModelProviderFactory();
                Intrinsics.m151743i(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        }).getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v0 */
    public final void m110315v0(int position) {
        if (getAdapter().getPages().size() <= 1 || !Intrinsics.m151739e(((RecyclerView) getAdapter().getPages().get(position)).getTag(R.id.f117438v), "DEFINITIONS")) {
            ViewExtensionsKt.m108795p(m110418a0());
        } else {
            ViewExtensionsKt.m108797r(m110418a0());
        }
    }

    /* JADX INFO: renamed from: w0 */
    private final GoogleWordAdaptersProvider m110316w0() {
        return (GoogleWordAdaptersProvider) this.adaptersProvider.getValue();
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
        m110316w0().m110568s(new Function1() { // from class: d1.p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GoogleWordTranslationFragment.m110308A0(this.f162305b, (String) obj);
            }
        });
        GoogleDefinitionsAdapter googleDefinitionsAdapterM110566m = m110316w0().m110566m();
        if (googleDefinitionsAdapterM110566m != null) {
            RecyclerView recyclerView = new RecyclerView(requireContext());
            recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
            recyclerView.setAdapter(googleDefinitionsAdapterM110566m);
            recyclerView.setTag(R.id.f117438v, "DEFINITIONS");
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            Intrinsics.m151742h(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            if (((LinearLayoutManager) layoutManager).findLastVisibleItemPosition() < mo110295d0().getItemCount() - 1) {
                recyclerView.addOnItemTouchListener(new RecyclerTouchDisallower(m110421e0()));
            }
            Preferences preferencesM110319y0 = m110319y0();
            KeyValue.Companion companion = KeyValue.INSTANCE;
            if (preferencesM110319y0.m104949j(companion.m104904d()) || getAdapter().getPages().isEmpty()) {
                getAdapter().getPages().add(0, recyclerView);
                m110315v0(0);
            } else {
                getAdapter().getPages().add(1, recyclerView);
            }
            m110421e0().mo41303c(new ViewPager.OnPageChangeListener() { // from class: com.kursx.smartbook.translation.fragment.GoogleWordTranslationFragment$initView$lambda$4$$inlined$addOnPageChangeListener$default$1
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                /* JADX INFO: renamed from: b */
                public void mo41264b(int position) {
                    this.f120310a.m110315v0(position);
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
            m110418a0().setSelected(m110319y0().m104949j(companion.m104904d()));
            m110418a0().setOnClickListener(new View.OnClickListener() { // from class: d1.q
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    GoogleWordTranslationFragment.m110309B0(this.f162306b, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: x0 */
    public final GoogleWordAdaptersProvider.Factory m110318x0() {
        GoogleWordAdaptersProvider.Factory factory = this.factory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.m151734B("factory");
        return null;
    }

    /* JADX INFO: renamed from: y0 */
    public final Preferences m110319y0() {
        Preferences preferences = this.prefs;
        if (preferences != null) {
            return preferences;
        }
        Intrinsics.m151734B("prefs");
        return null;
    }

    @Override // com.kursx.smartbook.translation.fragment.TranslationFragment
    /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
    public GoogleWordAdapter mo110295d0() {
        return m110316w0().m110567q();
    }
}
