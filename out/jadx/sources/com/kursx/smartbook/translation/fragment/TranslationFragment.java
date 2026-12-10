package com.kursx.smartbook.translation.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.tabs.TabLayout;
import com.google.gson.Gson;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.server.ServerTranslation;
import com.kursx.smartbook.shared.DisplayManager;
import com.kursx.smartbook.shared.IFonts;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.SystemWindowInsets;
import com.kursx.smartbook.shared.extensions.ActivityExtensionsKt;
import com.kursx.smartbook.shared.extensions.BundleExtensionsKt;
import com.kursx.smartbook.shared.extensions.ColorInt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.view.RecyclerTouchDisallower;
import com.kursx.smartbook.shared.view.ViewPagerAdapter;
import com.kursx.smartbook.translation.TranslationViewPager;
import com.kursx.smartbook.translation.context.ContextAdapter;
import com.kursx.smartbook.translation.fragment.TranslationFragment;
import com.kursx.smartbook.translation.handler.TranslationResponseHandler;
import com.kursx.smartbook.translation.handler.TranslationResponseHandlerKt;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b&\u0018\u0000 L2\u00020\u0001:\u0001MB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\"\u0010!\u001a\u00020\u001a8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010)\u001a\u00020\"8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001b\u0010/\u001a\u00020*8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001b\u00104\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010,\u001a\u0004\b2\u00103R\u001b\u00109\u001a\u0002058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b6\u0010,\u001a\u0004\b7\u00108R\u0014\u0010=\u001a\u00020:8&X¦\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<R\u0014\u0010A\u001a\u00020>8&X¦\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@R\u0018\u0010E\u001a\u0006\u0012\u0002\b\u00030B8&X¦\u0004¢\u0006\u0006\u001a\u0004\bC\u0010DR\u0011\u0010I\u001a\u00020F8F¢\u0006\u0006\u001a\u0004\bG\u0010HR\u0013\u0010K\u001a\u0004\u0018\u00010F8F¢\u0006\u0006\u001a\u0004\bJ\u0010H¨\u0006N"}, m150671d2 = {"Lcom/kursx/smartbook/translation/fragment/TranslationFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "g0", "(Landroid/view/View;)V", "Lcom/kursx/smartbook/shared/view/ViewPagerAdapter;", "Landroidx/recyclerview/widget/RecyclerView;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/shared/view/ViewPagerAdapter;", "V", "()Lcom/kursx/smartbook/shared/view/ViewPagerAdapter;", "adapter", "Lcom/kursx/smartbook/translation/TranslationViewPager;", "c", "Lcom/kursx/smartbook/translation/TranslationViewPager;", "e0", "()Lcom/kursx/smartbook/translation/TranslationViewPager;", "j0", "(Lcom/kursx/smartbook/translation/TranslationViewPager;)V", "viewPager", "Landroid/widget/ImageView;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroid/widget/ImageView;", "a0", "()Landroid/widget/ImageView;", "i0", "(Landroid/widget/ImageView;)V", "pin", "", "f", "Lkotlin/Lazy;", "b0", "()Z", "short", "Lcom/kursx/smartbook/translation/context/ContextAdapter;", "g", "X", "()Lcom/kursx/smartbook/translation/context/ContextAdapter;", "contextsAdapter", "Lcom/kursx/smartbook/server/ServerTranslation;", "h", "c0", "()Lcom/kursx/smartbook/server/ServerTranslation;", "translation", "Lcom/kursx/smartbook/shared/preferences/Colors;", "W", "()Lcom/kursx/smartbook/shared/preferences/Colors;", "colors", "Lcom/kursx/smartbook/shared/IFonts;", "Y", "()Lcom/kursx/smartbook/shared/IFonts;", "fonts", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "d0", "()Landroidx/recyclerview/widget/RecyclerView$Adapter;", "translationsAdapter", "", "Z", "()Ljava/lang/String;", "language", "f0", "wordContext", "i", "Companion", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class TranslationFragment extends Fragment {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public TranslationViewPager viewPager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public ImageView pin;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ViewPagerAdapter adapter = new ViewPagerAdapter(new ArrayList());

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Lazy short = LazyKt.m150666b(new Function0() { // from class: d1.d0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(TranslationFragment.m110414k0(this.f162283b));
        }
    });

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Lazy contextsAdapter = LazyKt.m150666b(new Function0() { // from class: d1.e0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TranslationFragment.m110411U(this.f162286b);
        }
    });

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Lazy translation = LazyKt.m150666b(new Function0() { // from class: d1.f0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TranslationFragment.m110415l0(this.f162288b);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public static final ContextAdapter m110411U(TranslationFragment translationFragment) {
        String strM110417Z = translationFragment.m110417Z();
        Context contextRequireContext = translationFragment.requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
        return new ContextAdapter(strM110417Z, contextRequireContext, translationFragment.mo110294Y(), translationFragment.requireArguments().getBoolean("SHORT"), translationFragment.mo110291W());
    }

    /* JADX INFO: renamed from: X */
    private final ContextAdapter m110412X() {
        return (ContextAdapter) this.contextsAdapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h0 */
    public static final void m110413h0(TranslationFragment translationFragment) {
        int size = translationFragment.adapter.getPages().size();
        for (int i3 = 0; i3 < size; i3++) {
            RecyclerView.LayoutManager layoutManager = ((RecyclerView) translationFragment.adapter.getPages().get(i3)).getLayoutManager();
            Intrinsics.m151742h(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            int iFindLastVisibleItemPosition = ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
            RecyclerView.Adapter adapter = ((RecyclerView) translationFragment.adapter.getPages().get(i3)).getAdapter();
            Intrinsics.m151741g(adapter);
            if (iFindLastVisibleItemPosition < adapter.getItemCount() - 1) {
                ((RecyclerView) translationFragment.adapter.getPages().get(i3)).addOnItemTouchListener(new RecyclerTouchDisallower(translationFragment.m110421e0()));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k0 */
    public static final boolean m110414k0(TranslationFragment translationFragment) {
        return translationFragment.requireArguments().getBoolean("SHORT");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l0 */
    public static final ServerTranslation m110415l0(TranslationFragment translationFragment) {
        ServerTranslation serverTranslation = (ServerTranslation) new Gson().m87082m(translationFragment.requireArguments().getString("RESPONSE"), ServerTranslation.class);
        ContextAdapter contextAdapterM110412X = translationFragment.m110412X();
        TranslationResponseHandler translationResponseHandlerM110472a = TranslationResponseHandlerKt.m110472a(Translator.INSTANCE.m102627a(serverTranslation.getTranslator()));
        Intrinsics.m151741g(serverTranslation);
        contextAdapterM110412X.m110220l(translationResponseHandlerM110472a.mo110458c(serverTranslation), translationFragment.m110419b0());
        return serverTranslation;
    }

    /* JADX INFO: renamed from: V, reason: from getter */
    public final ViewPagerAdapter getAdapter() {
        return this.adapter;
    }

    /* JADX INFO: renamed from: W */
    public abstract Colors mo110291W();

    /* JADX INFO: renamed from: Y */
    public abstract IFonts mo110294Y();

    /* JADX INFO: renamed from: Z */
    public final String m110417Z() {
        Bundle bundleRequireArguments = requireArguments();
        Intrinsics.m151743i(bundleRequireArguments, "requireArguments(...)");
        return BundleExtensionsKt.m108713b(bundleRequireArguments, "LANG_EXTRA");
    }

    /* JADX INFO: renamed from: a0 */
    public final ImageView m110418a0() {
        ImageView imageView = this.pin;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.m151734B("pin");
        return null;
    }

    /* JADX INFO: renamed from: b0 */
    public final boolean m110419b0() {
        return ((Boolean) this.short.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: c0 */
    public final ServerTranslation m110420c0() {
        Object value = this.translation.getValue();
        Intrinsics.m151743i(value, "getValue(...)");
        return (ServerTranslation) value;
    }

    /* JADX INFO: renamed from: d0 */
    public abstract RecyclerView.Adapter mo110295d0();

    /* JADX INFO: renamed from: e0 */
    public final TranslationViewPager m110421e0() {
        TranslationViewPager translationViewPager = this.viewPager;
        if (translationViewPager != null) {
            return translationViewPager;
        }
        Intrinsics.m151734B("viewPager");
        return null;
    }

    /* JADX INFO: renamed from: f0 */
    public final String m110422f0() {
        return requireArguments().getString("CONTEXT_EXTRA");
    }

    /* JADX INFO: renamed from: g0 */
    public void mo110317g0(View view) {
        Intrinsics.m151744j(view, "view");
        if (mo110295d0().getItemCount() > 0) {
            RecyclerView recyclerView = new RecyclerView(requireContext());
            recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
            recyclerView.setAdapter(mo110295d0());
            this.adapter.getPages().add(0, recyclerView);
        }
        if (m110412X().getItemCount() > 0) {
            RecyclerView recyclerView2 = new RecyclerView(requireContext());
            recyclerView2.setLayoutManager(new LinearLayoutManager(requireContext()));
            recyclerView2.setAdapter(m110412X());
            recyclerView2.setTag(R.id.f117438v, "CONTEXT");
            this.adapter.getPages().add(recyclerView2);
        }
    }

    /* JADX INFO: renamed from: i0 */
    public final void m110423i0(ImageView imageView) {
        Intrinsics.m151744j(imageView, "<set-?>");
        this.pin = imageView;
    }

    /* JADX INFO: renamed from: j0 */
    public final void m110424j0(TranslationViewPager translationViewPager) {
        Intrinsics.m151744j(translationViewPager, "<set-?>");
        this.viewPager = translationViewPager;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m151744j(inflater, "inflater");
        View viewInflate = inflater.inflate(requireArguments().getBoolean("SHORT") ? com.kursx.smartbook.translation.R.layout.f119845b : com.kursx.smartbook.translation.R.layout.f119847d, container, false);
        m110424j0((TranslationViewPager) viewInflate.findViewById(com.kursx.smartbook.translation.R.id.f119781U));
        m110423i0((ImageView) viewInflate.findViewById(com.kursx.smartbook.translation.R.id.f119751F));
        ImageView imageViewM110418a0 = m110418a0();
        Colors colorsMo110291W = mo110291W();
        Context context = m110418a0().getContext();
        Intrinsics.m151743i(context, "getContext(...)");
        ViewExtensionsKt.m108804y(imageViewM110418a0, ColorInt.m108714a(colorsMo110291W.m108899c(context)));
        Intrinsics.m151743i(viewInflate, "also(...)");
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        super.onCreate(savedInstanceState);
        mo110317g0(view);
        m110421e0().setAdapter(this.adapter);
        if (m110419b0()) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.m151743i(fragmentActivityRequireActivity, "requireActivity(...)");
            int iHeight = ActivityExtensionsKt.m108702i(fragmentActivityRequireActivity).height();
            SystemWindowInsets systemWindowInsets = SystemWindowInsets.f117999a;
            m110421e0().setMaxHeight((int) (((double) (((iHeight - systemWindowInsets.m108514a()) - systemWindowInsets.m108515b()) - DisplayManager.f117298a.m108240b(45))) * 0.6d));
            view.post(new Runnable() { // from class: d1.c0
                @Override // java.lang.Runnable
                public final void run() {
                    TranslationFragment.m110413h0(this.f162280b);
                }
            });
        } else {
            m110421e0().setAutoHeight(false);
            ViewExtensionsKt.m108795p(m110418a0());
        }
        TabLayout tabLayout = (TabLayout) view.findViewById(com.kursx.smartbook.translation.R.id.f119783V);
        if (this.adapter.getPages().size() > 1) {
            tabLayout.m78101Q(m110421e0(), true);
        }
        Intrinsics.m151741g(tabLayout);
        tabLayout.setVisibility(this.adapter.getPages().size() > 1 ? 0 : 8);
    }
}
