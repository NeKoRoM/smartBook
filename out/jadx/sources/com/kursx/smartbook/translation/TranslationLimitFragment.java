package com.kursx.smartbook.translation;

import android.os.Bundle;
import android.view.View;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.LifecycleOwnerKt;
import com.kursx.smartbook.ads.video.VideoAdsManager;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.server.TranslateInspector;
import com.kursx.smartbook.shared.DestinationActivity;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.routing.Router;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010%\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010-\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u00105\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104¨\u00066"}, m150671d2 = {"Lcom/kursx/smartbook/translation/TranslationLimitFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "", "l0", "()Z", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/kursx/smartbook/ads/video/VideoAdsManager;", "h", "Lcom/kursx/smartbook/ads/video/VideoAdsManager;", "h0", "()Lcom/kursx/smartbook/ads/video/VideoAdsManager;", "setVideoAdsManager", "(Lcom/kursx/smartbook/ads/video/VideoAdsManager;)V", "videoAdsManager", "Lcom/kursx/smartbook/prefs/Preferences;", "i", "Lcom/kursx/smartbook/prefs/Preferences;", "e0", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "Lcom/kursx/smartbook/server/TranslateInspector;", "j", "Lcom/kursx/smartbook/server/TranslateInspector;", "getTranslateInspector", "()Lcom/kursx/smartbook/server/TranslateInspector;", "setTranslateInspector", "(Lcom/kursx/smartbook/server/TranslateInspector;)V", "translateInspector", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "f0", "()Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "setRemoteConfig", "(Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;)V", "remoteConfig", "Lcom/kursx/smartbook/shared/routing/Router;", "l", "Lcom/kursx/smartbook/shared/routing/Router;", "g0", "()Lcom/kursx/smartbook/shared/routing/Router;", "setRouter", "(Lcom/kursx/smartbook/shared/routing/Router;)V", "router", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class TranslationLimitFragment extends Hilt_TranslationLimitFragment {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public VideoAdsManager videoAdsManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public Preferences prefs;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public TranslateInspector translateInspector;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public Router router;

    public TranslationLimitFragment() {
        super(com.kursx.smartbook.shared.R.layout.f117447f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0 */
    public static final void m110092i0(TranslationLimitFragment translationLimitFragment, View view) {
        Router.DefaultImpls.m108934c(translationLimitFragment.m110099g0(), new DestinationActivity.Store(Product.TRANSLATION), null, false, false, null, 30, null);
        translationLimitFragment.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j0 */
    public static final void m110093j0(TranslationLimitFragment translationLimitFragment, View view, View view2, View view3) {
        if (translationLimitFragment.m110095l0()) {
            return;
        }
        Intrinsics.m151741g(view);
        ViewExtensionsKt.m108797r(view);
        Intrinsics.m151741g(view2);
        ViewExtensionsKt.m108796q(view2);
        LifecycleOwner viewLifecycleOwner = translationLimitFragment.getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(viewLifecycleOwner), EmptyCoroutineContext.f175698b, null, new C15902x75b5a59c(translationLimitFragment.m110100h0().getVideoAvailable(), null, translationLimitFragment), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k0 */
    public static final void m110094k0(TranslationLimitFragment translationLimitFragment, View view) {
        translationLimitFragment.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l0 */
    public final boolean m110095l0() {
        return m110100h0().m100123e(true, new Function0() { // from class: com.kursx.smartbook.translation.s
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TranslationLimitFragment.m110096m0(this.f120728b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m0 */
    public static final Unit m110096m0(TranslationLimitFragment translationLimitFragment) {
        Preferences preferencesM110097e0 = translationLimitFragment.m110097e0();
        SBKey.TRANSLATE_INSPECTOR_COUNT translate_inspector_count = SBKey.TRANSLATE_INSPECTOR_COUNT.f112728c;
        translationLimitFragment.m110097e0().m104929A(translate_inspector_count, preferencesM110097e0.m104943d(new KeyValue(translate_inspector_count, 0)) - (translationLimitFragment.m110098f0().mo101052b("translation_limit") / 10));
        try {
            translationLimitFragment.dismissAllowingStateLoss();
        } catch (IllegalStateException e3) {
            LoggerKt.m108355b(e3, "isAdded " + translationLimitFragment.isAdded());
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: e0 */
    public final Preferences m110097e0() {
        Preferences preferences = this.prefs;
        if (preferences != null) {
            return preferences;
        }
        Intrinsics.m151734B("prefs");
        return null;
    }

    /* JADX INFO: renamed from: f0 */
    public final FirebaseRemoteConfig m110098f0() {
        FirebaseRemoteConfig firebaseRemoteConfig = this.remoteConfig;
        if (firebaseRemoteConfig != null) {
            return firebaseRemoteConfig;
        }
        Intrinsics.m151734B("remoteConfig");
        return null;
    }

    /* JADX INFO: renamed from: g0 */
    public final Router m110099g0() {
        Router router = this.router;
        if (router != null) {
            return router;
        }
        Intrinsics.m151734B("router");
        return null;
    }

    /* JADX INFO: renamed from: h0 */
    public final VideoAdsManager m110100h0() {
        VideoAdsManager videoAdsManager = this.videoAdsManager;
        if (videoAdsManager != null) {
            return videoAdsManager;
        }
        Intrinsics.m151734B("videoAdsManager");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        m110100h0().m100122d();
        View viewFindViewById = view.findViewById(com.kursx.smartbook.shared.R.id.f117437u);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.translation.t
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TranslationLimitFragment.m110092i0(this.f120824b, view2);
                }
            });
        }
        final View viewFindViewById2 = view.findViewById(com.kursx.smartbook.shared.R.id.f117418b);
        final View viewFindViewById3 = view.findViewById(com.kursx.smartbook.shared.R.id.f117433q);
        viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.translation.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TranslationLimitFragment.m110093j0(this.f120921b, viewFindViewById3, viewFindViewById2, view2);
            }
        });
        View viewFindViewById4 = view.findViewById(com.kursx.smartbook.shared.R.id.f117423g);
        if (viewFindViewById4 != null) {
            viewFindViewById4.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.translation.v
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TranslationLimitFragment.m110094k0(this.f120961b, view2);
                }
            });
        }
    }
}
