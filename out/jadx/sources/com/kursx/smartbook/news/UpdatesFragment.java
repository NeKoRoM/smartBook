package com.kursx.smartbook.news;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.viewbinding.ViewBinding;
import androidx.viewpager.widget.ViewPager;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.json.C13832nb;
import com.kursx.smartbook.news.databinding.FragmentNewsBinding;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.UpdatesManager;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\"\u0010\u0018\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u00100\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00108\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010@\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?¨\u0006A"}, m150671d2 = {"Lcom/kursx/smartbook/news/UpdatesFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/kursx/smartbook/news/databinding/FragmentNewsBinding;", "h", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "g0", "()Lcom/kursx/smartbook/news/databinding/FragmentNewsBinding;", "binding", "Lcom/kursx/smartbook/news/UpdatesPagerAdapter;", "i", "Lcom/kursx/smartbook/news/UpdatesPagerAdapter;", "e0", "()Lcom/kursx/smartbook/news/UpdatesPagerAdapter;", "setAdapter", "(Lcom/kursx/smartbook/news/UpdatesPagerAdapter;)V", "adapter", "Lcom/kursx/smartbook/shared/UpdatesManager;", "j", "Lcom/kursx/smartbook/shared/UpdatesManager;", "i0", "()Lcom/kursx/smartbook/shared/UpdatesManager;", "setUpdatesManager", "(Lcom/kursx/smartbook/shared/UpdatesManager;)V", "updatesManager", "Lcom/kursx/smartbook/news/UpdatesPrefs;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/news/UpdatesPrefs;", "getPrefs", "()Lcom/kursx/smartbook/news/UpdatesPrefs;", "setPrefs", "(Lcom/kursx/smartbook/news/UpdatesPrefs;)V", "prefs", "Lcom/kursx/smartbook/prefs/Preferences;", "l", "Lcom/kursx/smartbook/prefs/Preferences;", "getAppPrefs", "()Lcom/kursx/smartbook/prefs/Preferences;", "setAppPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "appPrefs", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "m", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "f0", "()Lcom/kursx/smartbook/shared/AnalyticsImpl;", "setAnalytics", "(Lcom/kursx/smartbook/shared/AnalyticsImpl;)V", "analytics", "Lcom/kursx/smartbook/news/UpdateAppUseCase;", C13832nb.f102296q, "Lcom/kursx/smartbook/news/UpdateAppUseCase;", "h0", "()Lcom/kursx/smartbook/news/UpdateAppUseCase;", "setUpdateApp", "(Lcom/kursx/smartbook/news/UpdateAppUseCase;)V", "updateApp", "news_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class UpdatesFragment extends Hilt_UpdatesFragment {

    /* JADX INFO: renamed from: o */
    static final /* synthetic */ KProperty[] f111439o = {Reflection.m151775j(new PropertyReference1Impl(UpdatesFragment.class, "binding", "getBinding()Lcom/kursx/smartbook/news/databinding/FragmentNewsBinding;", 0))};

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final ViewBindingProperty binding;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public UpdatesPagerAdapter adapter;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public UpdatesManager updatesManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public UpdatesPrefs prefs;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public Preferences appPrefs;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public AnalyticsImpl analytics;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public UpdateAppUseCase updateApp;

    /* JADX INFO: renamed from: com.kursx.smartbook.news.UpdatesFragment$onViewCreated$5 */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.news.UpdatesFragment$onViewCreated$5", m151441f = "UpdatesFragment.kt", m151442l = {63}, m151443m = "invokeSuspend")
    static final class C149815 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f111450l;

        /* JADX INFO: renamed from: m */
        private /* synthetic */ Object f111451m;

        C149815(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C149815 c149815 = UpdatesFragment.this.new C149815(continuation);
            c149815.f111451m = obj;
            return c149815;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C149815) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x005a  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope;
            CoroutineScope coroutineScope2;
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f111450l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                coroutineScope = (CoroutineScope) this.f111451m;
                if (!((Boolean) UpdatesFragment.this.m104152i0().m108569v().getFirst()).booleanValue()) {
                    UpdatesManager updatesManagerM104152i0 = UpdatesFragment.this.m104152i0();
                    this.f111451m = coroutineScope;
                    this.f111450l = 1;
                    Object objM108566k = updatesManagerM104152i0.m108566k(this);
                    if (objM108566k == objF) {
                        return objF;
                    }
                    coroutineScope2 = coroutineScope;
                    obj = objM108566k;
                } else if (CoroutineScopeKt.m158415i(coroutineScope)) {
                    Button update = UpdatesFragment.this.m104144g0().f111506f;
                    Intrinsics.m151743i(update, "update");
                    ViewExtensionsKt.m108797r(update);
                }
                return Unit.f175455a;
            }
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            coroutineScope2 = (CoroutineScope) this.f111451m;
            ResultKt.m150695b(obj);
            if (((Boolean) obj).booleanValue()) {
                coroutineScope = coroutineScope2;
                if (CoroutineScopeKt.m158415i(coroutineScope)) {
                    Button update2 = UpdatesFragment.this.m104144g0().f111506f;
                    Intrinsics.m151743i(update2, "update");
                    ViewExtensionsKt.m108797r(update2);
                }
            }
            return Unit.f175455a;
        }
    }

    public UpdatesFragment() {
        super(R.layout.f111327a);
        this.binding = FragmentViewBindings.m42712e(this, new Function1<UpdatesFragment, FragmentNewsBinding>() { // from class: com.kursx.smartbook.news.UpdatesFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ViewBinding invoke(Fragment fragment) {
                Intrinsics.m151744j(fragment, "fragment");
                return FragmentNewsBinding.m104181a(fragment.requireView());
            }
        }, UtilsKt.m42738a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g0 */
    public final FragmentNewsBinding m104144g0() {
        return (FragmentNewsBinding) this.binding.getValue(this, f111439o[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j0 */
    public static final void m104145j0(UpdatesFragment updatesFragment, View view) {
        updatesFragment.m104144g0().f111504d.setCurrentItem(updatesFragment.m104144g0().f111504d.getCurrentItem() + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k0 */
    public static final void m104146k0(UpdatesFragment updatesFragment, View view) {
        updatesFragment.m104144g0().f111504d.setCurrentItem(updatesFragment.m104144g0().f111504d.getCurrentItem() - 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l0 */
    public static final void m104147l0(UpdatesFragment updatesFragment, View view) {
        updatesFragment.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m0 */
    public static final void m104148m0(UpdatesFragment updatesFragment, View view) {
        LifecycleOwner viewLifecycleOwner = updatesFragment.getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(viewLifecycleOwner), null, null, new UpdatesFragment$onViewCreated$4$1(updatesFragment, null), 3, null);
    }

    /* JADX INFO: renamed from: e0 */
    public final UpdatesPagerAdapter m104149e0() {
        UpdatesPagerAdapter updatesPagerAdapter = this.adapter;
        if (updatesPagerAdapter != null) {
            return updatesPagerAdapter;
        }
        Intrinsics.m151734B("adapter");
        return null;
    }

    /* JADX INFO: renamed from: f0 */
    public final AnalyticsImpl m104150f0() {
        AnalyticsImpl analyticsImpl = this.analytics;
        if (analyticsImpl != null) {
            return analyticsImpl;
        }
        Intrinsics.m151734B("analytics");
        return null;
    }

    /* JADX INFO: renamed from: h0 */
    public final UpdateAppUseCase m104151h0() {
        UpdateAppUseCase updateAppUseCase = this.updateApp;
        if (updateAppUseCase != null) {
            return updateAppUseCase;
        }
        Intrinsics.m151734B("updateApp");
        return null;
    }

    /* JADX INFO: renamed from: i0 */
    public final UpdatesManager m104152i0() {
        UpdatesManager updatesManager = this.updatesManager;
        if (updatesManager != null) {
            return updatesManager;
        }
        Intrinsics.m151734B("updatesManager");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        AnalyticsImpl.m108162g(m104150f0(), "UPDATES_SCREEN", null, 2, null);
        m104144g0().f111503c.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.news.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UpdatesFragment.m104145j0(this.f111498b, view2);
            }
        });
        m104144g0().f111505e.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.news.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UpdatesFragment.m104146k0(this.f111499b, view2);
            }
        });
        m104144g0().f111502b.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.news.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UpdatesFragment.m104147l0(this.f111500b, view2);
            }
        });
        m104144g0().f111506f.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.news.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UpdatesFragment.m104148m0(this.f111512b, view2);
            }
        });
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(viewLifecycleOwner), null, null, new C149815(null), 3, null);
        m104144g0().f111504d.setAdapter(m104149e0());
        ViewPager pager = m104144g0().f111504d;
        Intrinsics.m151743i(pager, "pager");
        pager.mo41303c(new ViewPager.OnPageChangeListener() { // from class: com.kursx.smartbook.news.UpdatesFragment$onViewCreated$$inlined$addOnPageChangeListener$default$1
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            /* JADX INFO: renamed from: b */
            public void mo41264b(int position) {
                String str;
                ImageView next = this.f111447a.m104144g0().f111503c;
                Intrinsics.m151743i(next, "next");
                ViewExtensionsKt.m108795p(next);
                ImageView previous = this.f111447a.m104144g0().f111505e;
                Intrinsics.m151743i(previous, "previous");
                ViewExtensionsKt.m108795p(previous);
                if (position == 0) {
                    str = "Smart Book 3.0";
                } else if (position == 1) {
                    str = "Smart Book 3.1";
                } else if (position == 2) {
                    str = "Smart Book 3.2";
                } else if (position == 3) {
                    str = "Smart Book 3.3";
                } else if (position != 4) {
                    str = position != 5 ? null : "Smart Book 3.5";
                } else {
                    str = "Smart Book 3.4";
                }
                if (str != null) {
                    this.f111447a.m104144g0().f111507g.setText(str);
                }
                if (position == 0) {
                    ImageView next2 = this.f111447a.m104144g0().f111503c;
                    Intrinsics.m151743i(next2, "next");
                    ViewExtensionsKt.m108797r(next2);
                } else if (position == this.f111447a.m104149e0().getCount() - 1) {
                    ImageView previous2 = this.f111447a.m104144g0().f111505e;
                    Intrinsics.m151743i(previous2, "previous");
                    ViewExtensionsKt.m108797r(previous2);
                } else {
                    ImageView next3 = this.f111447a.m104144g0().f111503c;
                    Intrinsics.m151743i(next3, "next");
                    ViewExtensionsKt.m108797r(next3);
                    ImageView previous3 = this.f111447a.m104144g0().f111505e;
                    Intrinsics.m151743i(previous3, "previous");
                    ViewExtensionsKt.m108797r(previous3);
                }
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
        m104144g0().f111504d.setCurrentItem(4);
    }
}
