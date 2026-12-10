package com.kursx.smartbook.reader.tutors;

import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.os.BundleKt;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.tabs.TabLayout;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.common.RemoteConfig;
import com.kursx.smartbook.reader.R;
import com.kursx.smartbook.shared.SoftKeysPanel;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 72\u00020\u0001:\u00018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\u0003R\"\u0010!\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010.\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R(\u00106\u001a\b\u0012\u0004\u0012\u00020\b0/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105¨\u00069"}, m150671d2 = {"Lcom/kursx/smartbook/reader/tutors/TutorsFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/kursx/smartbook/reader/tutors/TutorialListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "j0", "(Lcom/kursx/smartbook/reader/tutors/TutorialListener;)V", "", "text", "", "isLast", "k0", "(Landroid/view/View;Ljava/lang/CharSequence;Z)V", "", C14170v8.h.f104147L, "c0", "(I)V", "a0", "Lcom/kursx/smartbook/common/RemoteConfig;", "h", "Lcom/kursx/smartbook/common/RemoteConfig;", "getRemoteConfig", "()Lcom/kursx/smartbook/common/RemoteConfig;", "setRemoteConfig", "(Lcom/kursx/smartbook/common/RemoteConfig;)V", "remoteConfig", "i", "Lcom/kursx/smartbook/reader/tutors/TutorialListener;", "Lcom/kursx/smartbook/reader/tutors/TutorialLayout;", "j", "Lcom/kursx/smartbook/reader/tutors/TutorialLayout;", "tutorialLayout", "Lcom/google/android/material/tabs/TabLayout;", CampaignEx.JSON_KEY_AD_K, "Lcom/google/android/material/tabs/TabLayout;", "tabs", "l", "Landroid/view/View;", "prev", "Lkotlin/Function0;", "m", "Lkotlin/jvm/functions/Function0;", "getInitializedCallback", "()Lkotlin/jvm/functions/Function0;", "i0", "(Lkotlin/jvm/functions/Function0;)V", "initializedCallback", C13832nb.f102296q, "Companion", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class TutorsFragment extends Hilt_TutorsFragment {

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public RemoteConfig remoteConfig;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private TutorialListener listener;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private TutorialLayout tutorialLayout;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private TabLayout tabs;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private View prev;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private Function0 initializedCallback;

    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/reader/tutors/TutorsFragment$Companion;", "", "<init>", "()V", "", "dotsCount", "Lcom/kursx/smartbook/reader/tutors/TutorsFragment;", "a", "(I)Lcom/kursx/smartbook/reader/tutors/TutorsFragment;", "", "DOTS_COUNT", "Ljava/lang/String;", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final TutorsFragment m105921a(int dotsCount) {
            TutorsFragment tutorsFragment = new TutorsFragment();
            tutorsFragment.setArguments(BundleKt.m27422b(TuplesKt.m150704a("DOTS_COUNT", Integer.valueOf(dotsCount))));
            return tutorsFragment;
        }
    }

    public TutorsFragment() {
        super(R.layout.f112868n);
        this.initializedCallback = new Function0() { // from class: com.kursx.smartbook.reader.tutors.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TutorsFragment.m105910b0();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b0 */
    public static final Unit m105910b0() {
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d0 */
    public static final boolean m105911d0(View view, MotionEvent motionEvent) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e0 */
    public static final void m105912e0(TutorsFragment tutorsFragment, View view) {
        TutorialListener tutorialListener = tutorsFragment.listener;
        if (tutorialListener != null) {
            tutorialListener.onComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f0 */
    public static final void m105913f0(TutorsFragment tutorsFragment, View view) {
        TutorialListener tutorialListener = tutorsFragment.listener;
        if (tutorialListener != null) {
            tutorialListener.mo105903b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g0 */
    public static final Unit m105914g0(TutorsFragment tutorsFragment, View it) {
        Intrinsics.m151744j(it, "it");
        TutorialListener tutorialListener = tutorsFragment.listener;
        if (tutorialListener != null) {
            tutorialListener.mo105902a();
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h0 */
    public static final void m105915h0(TutorsFragment tutorsFragment) {
        tutorsFragment.initializedCallback.invoke();
    }

    /* JADX INFO: renamed from: a0 */
    public final void m105916a0() {
        FragmentManager parentFragmentManager = getParentFragmentManager();
        Intrinsics.m151743i(parentFragmentManager, "getParentFragmentManager(...)");
        FragmentTransaction fragmentTransactionM31024q = parentFragmentManager.m31024q();
        Intrinsics.m151743i(fragmentTransactionM31024q, "beginTransaction()");
        fragmentTransactionM31024q.mo30765r(this);
        fragmentTransactionM31024q.mo30758j();
    }

    /* JADX INFO: renamed from: c0 */
    public final void m105917c0(int position) {
        TabLayout tabLayout = this.tabs;
        View view = null;
        if (tabLayout == null) {
            Intrinsics.m151734B("tabs");
            tabLayout = null;
        }
        TabLayout.Tab tabM78088B = tabLayout.m78088B(position);
        if (tabM78088B != null) {
            tabM78088B.m78136l();
        }
        View view2 = this.prev;
        if (view2 == null) {
            Intrinsics.m151734B("prev");
        } else {
            view = view2;
        }
        view.setVisibility(position != 0 ? 0 : 8);
    }

    /* JADX INFO: renamed from: i0 */
    public final void m105918i0(Function0 function0) {
        Intrinsics.m151744j(function0, "<set-?>");
        this.initializedCallback = function0;
    }

    /* JADX INFO: renamed from: j0 */
    public final void m105919j0(TutorialListener listener) {
        Intrinsics.m151744j(listener, "listener");
        this.listener = listener;
    }

    /* JADX INFO: renamed from: k0 */
    public final void m105920k0(View view, CharSequence text, boolean isLast) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(text, "text");
        TutorialLayout tutorialLayout = this.tutorialLayout;
        if (tutorialLayout == null) {
            Intrinsics.m151734B("tutorialLayout");
            tutorialLayout = null;
        }
        tutorialLayout.m105901e(view, text, isLast, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        TabLayout tabLayout;
        Intrinsics.m151744j(view, "view");
        View viewFindViewById = view.findViewById(R.id.f112843o);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        TabLayout tabLayout2 = (TabLayout) view.findViewById(R.id.f112834i0);
        this.tabs = tabLayout2;
        if (tabLayout2 == null) {
            Intrinsics.m151734B("tabs");
            tabLayout = null;
        } else {
            tabLayout = tabLayout2;
        }
        SoftKeysPanel softKeysPanel = SoftKeysPanel.f117961a;
        ViewExtensionsKt.m108768A(tabLayout, null, softKeysPanel.m108475k(), null, null, 13, null);
        ViewExtensionsKt.m108768A(viewFindViewById, null, softKeysPanel.m108475k(), null, null, 13, null);
        TabLayout tabLayout3 = this.tabs;
        if (tabLayout3 == null) {
            Intrinsics.m151734B("tabs");
            tabLayout3 = null;
        }
        tabLayout3.setOnTouchListener(new View.OnTouchListener() { // from class: com.kursx.smartbook.reader.tutors.c
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return TutorsFragment.m105911d0(view2, motionEvent);
            }
        });
        this.tutorialLayout = (TutorialLayout) view.findViewById(R.id.f112840l0);
        this.prev = view.findViewById(R.id.f112804N);
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.reader.tutors.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TutorsFragment.m105912e0(this.f114167b, view2);
            }
        });
        View view2 = this.prev;
        if (view2 == null) {
            Intrinsics.m151734B("prev");
            view2 = null;
        }
        view2.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.reader.tutors.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                TutorsFragment.m105913f0(this.f114168b, view3);
            }
        });
        ViewExtensionsKt.m108799t(view, R.id.f112850v, new Function1() { // from class: com.kursx.smartbook.reader.tutors.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TutorsFragment.m105914g0(this.f114169b, (View) obj);
            }
        });
        TutorialLayout tutorialLayout = this.tutorialLayout;
        if (tutorialLayout == null) {
            Intrinsics.m151734B("tutorialLayout");
            tutorialLayout = null;
        }
        tutorialLayout.setListener(this.listener);
        int i3 = requireArguments().getInt("DOTS_COUNT");
        for (int i4 = 0; i4 < i3; i4++) {
            TabLayout tabLayout4 = this.tabs;
            if (tabLayout4 == null) {
                Intrinsics.m151734B("tabs");
                tabLayout4 = null;
            }
            TabLayout tabLayout5 = this.tabs;
            if (tabLayout5 == null) {
                Intrinsics.m151734B("tabs");
                tabLayout5 = null;
            }
            tabLayout4.m78106i(tabLayout5.m78090E());
        }
        viewFindViewById.post(new Runnable() { // from class: com.kursx.smartbook.reader.tutors.g
            @Override // java.lang.Runnable
            public final void run() {
                TutorsFragment.m105915h0(this.f114170b);
            }
        });
    }
}
