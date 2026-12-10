package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.collection.ArrayMap;
import androidx.core.app.SharedElementCallback;
import androidx.core.os.CancellationSignal;
import androidx.core.view.OneShotPreDrawListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewGroupCompat;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001:\u0003345B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJG\u0010\u0014\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00100\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015JS\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00100\u00122\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\u0006\u0010\u0018\u001a\u00020\u00102\b\u0010\u0019\u001a\u0004\u0018\u00010\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010\"\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001d2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0 H\u0002¢\u0006\u0004\b\"\u0010#J/\u0010(\u001a\u00020\t2\u0016\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\u001f0$j\b\u0012\u0004\u0012\u00020\u001f`%2\u0006\u0010'\u001a\u00020\u001fH\u0002¢\u0006\u0004\b(\u0010)J+\u0010,\u001a\u00020\t2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0*2\u0006\u0010'\u001a\u00020\u001fH\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\t2\u0006\u0010.\u001a\u00020\u0007H\u0002¢\u0006\u0004\b/\u00100J%\u00101\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0018\u001a\u00020\u0010H\u0016¢\u0006\u0004\b1\u00102¨\u00066"}, m150671d2 = {"Landroidx/fragment/app/DefaultSpecialEffectsController;", "Landroidx/fragment/app/SpecialEffectsController;", "Landroid/view/ViewGroup;", "container", "<init>", "(Landroid/view/ViewGroup;)V", "", "Landroidx/fragment/app/SpecialEffectsController$Operation;", "operations", "", "Q", "(Ljava/util/List;)V", "Landroidx/fragment/app/DefaultSpecialEffectsController$AnimationInfo;", "animationInfos", "", "awaitingContainerChanges", "", "startedAnyTransition", "", "startedTransitions", "I", "(Ljava/util/List;Ljava/util/List;ZLjava/util/Map;)V", "Landroidx/fragment/app/DefaultSpecialEffectsController$TransitionInfo;", "transitionInfos", "isPop", "firstOut", "lastIn", "L", "(Ljava/util/List;Ljava/util/List;ZLandroidx/fragment/app/SpecialEffectsController$Operation;Landroidx/fragment/app/SpecialEffectsController$Operation;)Ljava/util/Map;", "Landroidx/collection/ArrayMap;", "", "Landroid/view/View;", "", "names", "H", "(Landroidx/collection/ArrayMap;Ljava/util/Collection;)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "transitioningViews", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "E", "(Ljava/util/ArrayList;Landroid/view/View;)V", "", "namedViews", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Ljava/util/Map;Landroid/view/View;)V", "operation", "D", "(Landroidx/fragment/app/SpecialEffectsController$Operation;)V", "j", "(Ljava/util/List;Z)V", "AnimationInfo", "SpecialEffectsInfo", "TransitionInfo", "fragment_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DefaultSpecialEffectsController extends SpecialEffectsController {

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0012\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0013¨\u0006\u0015"}, m150671d2 = {"Landroidx/fragment/app/DefaultSpecialEffectsController$AnimationInfo;", "Landroidx/fragment/app/DefaultSpecialEffectsController$SpecialEffectsInfo;", "Landroidx/fragment/app/SpecialEffectsController$Operation;", "operation", "Landroidx/core/os/CancellationSignal;", "signal", "", "isPop", "<init>", "(Landroidx/fragment/app/SpecialEffectsController$Operation;Landroidx/core/os/CancellationSignal;Z)V", "Landroid/content/Context;", "context", "Landroidx/fragment/app/FragmentAnim$AnimationOrAnimator;", "e", "(Landroid/content/Context;)Landroidx/fragment/app/FragmentAnim$AnimationOrAnimator;", "c", "Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "isAnimLoaded", "Landroidx/fragment/app/FragmentAnim$AnimationOrAnimator;", "animation", "fragment_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    static final class AnimationInfo extends SpecialEffectsInfo {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final boolean isPop;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private boolean isAnimLoaded;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private FragmentAnim.AnimationOrAnimator animation;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnimationInfo(SpecialEffectsController.Operation operation, CancellationSignal signal, boolean z2) {
            super(operation, signal);
            Intrinsics.m151744j(operation, "operation");
            Intrinsics.m151744j(signal, "signal");
            this.isPop = z2;
        }

        /* JADX INFO: renamed from: e */
        public final FragmentAnim.AnimationOrAnimator m30800e(Context context) {
            Intrinsics.m151744j(context, "context");
            if (this.isAnimLoaded) {
                return this.animation;
            }
            FragmentAnim.AnimationOrAnimator animationOrAnimatorM30847b = FragmentAnim.m30847b(context, getOperation().getFragment(), getOperation().getFinalState() == SpecialEffectsController.Operation.State.VISIBLE, this.isPop);
            this.animation = animationOrAnimatorM30847b;
            this.isAnimLoaded = true;
            return animationOrAnimatorM30847b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0012\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0014\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m150671d2 = {"Landroidx/fragment/app/DefaultSpecialEffectsController$SpecialEffectsInfo;", "", "Landroidx/fragment/app/SpecialEffectsController$Operation;", "operation", "Landroidx/core/os/CancellationSignal;", "signal", "<init>", "(Landroidx/fragment/app/SpecialEffectsController$Operation;Landroidx/core/os/CancellationSignal;)V", "", "a", "()V", "Landroidx/fragment/app/SpecialEffectsController$Operation;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroidx/fragment/app/SpecialEffectsController$Operation;", "Landroidx/core/os/CancellationSignal;", "c", "()Landroidx/core/os/CancellationSignal;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Z", "isVisibilityUnchanged", "fragment_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    static class SpecialEffectsInfo {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final SpecialEffectsController.Operation operation;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final CancellationSignal signal;

        public SpecialEffectsInfo(SpecialEffectsController.Operation operation, CancellationSignal signal) {
            Intrinsics.m151744j(operation, "operation");
            Intrinsics.m151744j(signal, "signal");
            this.operation = operation;
            this.signal = signal;
        }

        /* JADX INFO: renamed from: a */
        public final void m30801a() {
            this.operation.m31219f(this.signal);
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final SpecialEffectsController.Operation getOperation() {
            return this.operation;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final CancellationSignal getSignal() {
            return this.signal;
        }

        /* JADX INFO: renamed from: d */
        public final boolean m30804d() {
            SpecialEffectsController.Operation.State state;
            SpecialEffectsController.Operation.State.Companion companion = SpecialEffectsController.Operation.State.INSTANCE;
            View view = this.operation.getFragment().mView;
            Intrinsics.m151743i(view, "operation.fragment.mView");
            SpecialEffectsController.Operation.State stateM31231a = companion.m31231a(view);
            SpecialEffectsController.Operation.State finalState = this.operation.getFinalState();
            return stateM31231a == finalState || !(stateM31231a == (state = SpecialEffectsController.Operation.State.VISIBLE) || finalState == state);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0019\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0011R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0013\u001a\u0004\b\u001b\u0010\u0015R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001d¨\u0006\u001f"}, m150671d2 = {"Landroidx/fragment/app/DefaultSpecialEffectsController$TransitionInfo;", "Landroidx/fragment/app/DefaultSpecialEffectsController$SpecialEffectsInfo;", "Landroidx/fragment/app/SpecialEffectsController$Operation;", "operation", "Landroidx/core/os/CancellationSignal;", "signal", "", "isPop", "providesSharedElementTransition", "<init>", "(Landroidx/fragment/app/SpecialEffectsController$Operation;Landroidx/core/os/CancellationSignal;ZZ)V", "", "transition", "Landroidx/fragment/app/FragmentTransitionImpl;", "f", "(Ljava/lang/Object;)Landroidx/fragment/app/FragmentTransitionImpl;", "i", "()Z", "c", "Ljava/lang/Object;", "h", "()Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "j", "isOverlapAllowed", "e", "g", "sharedElementTransition", "()Landroidx/fragment/app/FragmentTransitionImpl;", "handlingImpl", "fragment_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    static final class TransitionInfo extends SpecialEffectsInfo {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final Object transition;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final boolean isOverlapAllowed;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final Object sharedElementTransition;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TransitionInfo(SpecialEffectsController.Operation operation, CancellationSignal signal, boolean z2, boolean z3) {
            Object returnTransition;
            super(operation, signal);
            Intrinsics.m151744j(operation, "operation");
            Intrinsics.m151744j(signal, "signal");
            SpecialEffectsController.Operation.State finalState = operation.getFinalState();
            SpecialEffectsController.Operation.State state = SpecialEffectsController.Operation.State.VISIBLE;
            if (finalState == state) {
                Fragment fragment = operation.getFragment();
                returnTransition = z2 ? fragment.getReenterTransition() : fragment.getEnterTransition();
            } else {
                Fragment fragment2 = operation.getFragment();
                returnTransition = z2 ? fragment2.getReturnTransition() : fragment2.getExitTransition();
            }
            this.transition = returnTransition;
            this.isOverlapAllowed = operation.getFinalState() == state ? z2 ? operation.getFragment().getAllowReturnTransitionOverlap() : operation.getFragment().getAllowEnterTransitionOverlap() : true;
            this.sharedElementTransition = z3 ? z2 ? operation.getFragment().getSharedElementReturnTransition() : operation.getFragment().getSharedElementEnterTransition() : null;
        }

        /* JADX INFO: renamed from: f */
        private final FragmentTransitionImpl m30805f(Object transition) {
            if (transition == null) {
                return null;
            }
            FragmentTransitionImpl fragmentTransitionImpl = FragmentTransition.PLATFORM_IMPL;
            if (fragmentTransitionImpl != null && fragmentTransitionImpl.mo31155e(transition)) {
                return fragmentTransitionImpl;
            }
            FragmentTransitionImpl fragmentTransitionImpl2 = FragmentTransition.SUPPORT_IMPL;
            if (fragmentTransitionImpl2 != null && fragmentTransitionImpl2.mo31155e(transition)) {
                return fragmentTransitionImpl2;
            }
            throw new IllegalArgumentException("Transition " + transition + " for fragment " + getOperation().getFragment() + " is not a valid framework Transition or AndroidX Transition");
        }

        /* JADX INFO: renamed from: e */
        public final FragmentTransitionImpl m30806e() {
            FragmentTransitionImpl fragmentTransitionImplM30805f = m30805f(this.transition);
            FragmentTransitionImpl fragmentTransitionImplM30805f2 = m30805f(this.sharedElementTransition);
            if (fragmentTransitionImplM30805f == null || fragmentTransitionImplM30805f2 == null || fragmentTransitionImplM30805f == fragmentTransitionImplM30805f2) {
                return fragmentTransitionImplM30805f == null ? fragmentTransitionImplM30805f2 : fragmentTransitionImplM30805f;
            }
            throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + getOperation().getFragment() + " returned Transition " + this.transition + " which uses a different Transition  type than its shared element transition " + this.sharedElementTransition).toString());
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final Object getSharedElementTransition() {
            return this.sharedElementTransition;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final Object getTransition() {
            return this.transition;
        }

        /* JADX INFO: renamed from: i */
        public final boolean m30809i() {
            return this.sharedElementTransition != null;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final boolean getIsOverlapAllowed() {
            return this.isOverlapAllowed;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultSpecialEffectsController(ViewGroup container) {
        super(container);
        Intrinsics.m151744j(container, "container");
    }

    /* JADX INFO: renamed from: D */
    private final void m30781D(SpecialEffectsController.Operation operation) {
        View view = operation.getFragment().mView;
        SpecialEffectsController.Operation.State finalState = operation.getFinalState();
        Intrinsics.m151743i(view, "view");
        finalState.m31230b(view);
    }

    /* JADX INFO: renamed from: E */
    private final void m30782E(ArrayList transitioningViews, View view) {
        if (!(view instanceof ViewGroup)) {
            if (transitioningViews.contains(view)) {
                return;
            }
            transitioningViews.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (ViewGroupCompat.m28094a(viewGroup)) {
            if (transitioningViews.contains(view)) {
                return;
            }
            transitioningViews.add(view);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View child = viewGroup.getChildAt(i3);
            if (child.getVisibility() == 0) {
                Intrinsics.m151743i(child, "child");
                m30782E(transitioningViews, child);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public static final void m30783F(List awaitingContainerChanges, SpecialEffectsController.Operation operation, DefaultSpecialEffectsController this$0) {
        Intrinsics.m151744j(awaitingContainerChanges, "$awaitingContainerChanges");
        Intrinsics.m151744j(operation, "$operation");
        Intrinsics.m151744j(this$0, "this$0");
        if (awaitingContainerChanges.contains(operation)) {
            awaitingContainerChanges.remove(operation);
            this$0.m30781D(operation);
        }
    }

    /* JADX INFO: renamed from: G */
    private final void m30784G(Map namedViews, View view) {
        String strM27888O = ViewCompat.m27888O(view);
        if (strM27888O != null) {
            namedViews.put(strM27888O, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View child = viewGroup.getChildAt(i3);
                if (child.getVisibility() == 0) {
                    Intrinsics.m151743i(child, "child");
                    m30784G(namedViews, child);
                }
            }
        }
    }

    /* JADX INFO: renamed from: H */
    private final void m30785H(ArrayMap arrayMap, final Collection collection) {
        Set entries = arrayMap.entrySet();
        Intrinsics.m151743i(entries, "entries");
        CollectionsKt.m151073R(entries, new Function1<Map.Entry<String, View>, Boolean>() { // from class: androidx.fragment.app.DefaultSpecialEffectsController$retainMatchingViews$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Map.Entry entry) {
                Intrinsics.m151744j(entry, "entry");
                return Boolean.valueOf(CollectionsKt.m151126j0(collection, ViewCompat.m27888O((View) entry.getValue())));
            }
        });
    }

    /* JADX INFO: renamed from: I */
    private final void m30786I(List animationInfos, List awaitingContainerChanges, boolean startedAnyTransition, Map startedTransitions) {
        Context context = getContainer().getContext();
        ArrayList<AnimationInfo> arrayList = new ArrayList();
        Iterator it = animationInfos.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            final AnimationInfo animationInfo = (AnimationInfo) it.next();
            if (animationInfo.m30804d()) {
                animationInfo.m30801a();
            } else {
                Intrinsics.m151743i(context, "context");
                FragmentAnim.AnimationOrAnimator animationOrAnimatorM30800e = animationInfo.m30800e(context);
                if (animationOrAnimatorM30800e == null) {
                    animationInfo.m30801a();
                } else {
                    final Animator animator = animationOrAnimatorM30800e.f37693b;
                    if (animator == null) {
                        arrayList.add(animationInfo);
                    } else {
                        final SpecialEffectsController.Operation operation = animationInfo.getOperation();
                        Fragment fragment = operation.getFragment();
                        if (Intrinsics.m151739e(startedTransitions.get(operation), Boolean.TRUE)) {
                            if (FragmentManager.m30899P0(2)) {
                                Log.v("FragmentManager", "Ignoring Animator set on " + fragment + " as this Fragment was involved in a Transition.");
                            }
                            animationInfo.m30801a();
                        } else {
                            final boolean z3 = operation.getFinalState() == SpecialEffectsController.Operation.State.GONE;
                            if (z3) {
                                awaitingContainerChanges.remove(operation);
                            }
                            final View view = fragment.mView;
                            getContainer().startViewTransition(view);
                            animator.addListener(new AnimatorListenerAdapter() { // from class: androidx.fragment.app.DefaultSpecialEffectsController$startAnimations$1
                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public void onAnimationEnd(Animator anim) {
                                    Intrinsics.m151744j(anim, "anim");
                                    this.f37635a.getContainer().endViewTransition(view);
                                    if (z3) {
                                        SpecialEffectsController.Operation.State finalState = operation.getFinalState();
                                        View viewToAnimate = view;
                                        Intrinsics.m151743i(viewToAnimate, "viewToAnimate");
                                        finalState.m31230b(viewToAnimate);
                                    }
                                    animationInfo.m30801a();
                                    if (FragmentManager.m30899P0(2)) {
                                        Log.v("FragmentManager", "Animator from operation " + operation + " has ended.");
                                    }
                                }
                            });
                            animator.setTarget(view);
                            animator.start();
                            if (FragmentManager.m30899P0(2)) {
                                Log.v("FragmentManager", "Animator from operation " + operation + " has started.");
                            }
                            animationInfo.getSignal().m27426c(new CancellationSignal.OnCancelListener() { // from class: androidx.fragment.app.b
                                @Override // androidx.core.os.CancellationSignal.OnCancelListener
                                public final void onCancel() {
                                    DefaultSpecialEffectsController.m30787J(animator, operation);
                                }
                            });
                            z2 = true;
                        }
                    }
                }
            }
        }
        for (final AnimationInfo animationInfo2 : arrayList) {
            final SpecialEffectsController.Operation operation2 = animationInfo2.getOperation();
            Fragment fragment2 = operation2.getFragment();
            if (startedAnyTransition) {
                if (FragmentManager.m30899P0(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + fragment2 + " as Animations cannot run alongside Transitions.");
                }
                animationInfo2.m30801a();
            } else if (z2) {
                if (FragmentManager.m30899P0(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + fragment2 + " as Animations cannot run alongside Animators.");
                }
                animationInfo2.m30801a();
            } else {
                final View view2 = fragment2.mView;
                Intrinsics.m151743i(context, "context");
                FragmentAnim.AnimationOrAnimator animationOrAnimatorM30800e2 = animationInfo2.m30800e(context);
                if (animationOrAnimatorM30800e2 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                Animation animation = animationOrAnimatorM30800e2.f37692a;
                if (animation == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                if (operation2.getFinalState() != SpecialEffectsController.Operation.State.REMOVED) {
                    view2.startAnimation(animation);
                    animationInfo2.m30801a();
                } else {
                    getContainer().startViewTransition(view2);
                    FragmentAnim.EndViewTransitionAnimation endViewTransitionAnimation = new FragmentAnim.EndViewTransitionAnimation(animation, getContainer(), view2);
                    endViewTransitionAnimation.setAnimationListener(new DefaultSpecialEffectsController$startAnimations$3(operation2, this, view2, animationInfo2));
                    view2.startAnimation(endViewTransitionAnimation);
                    if (FragmentManager.m30899P0(2)) {
                        Log.v("FragmentManager", "Animation from operation " + operation2 + " has started.");
                    }
                }
                animationInfo2.getSignal().m27426c(new CancellationSignal.OnCancelListener() { // from class: androidx.fragment.app.c
                    @Override // androidx.core.os.CancellationSignal.OnCancelListener
                    public final void onCancel() {
                        DefaultSpecialEffectsController.m30788K(view2, this, animationInfo2, operation2);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public static final void m30787J(Animator animator, SpecialEffectsController.Operation operation) {
        Intrinsics.m151744j(operation, "$operation");
        animator.end();
        if (FragmentManager.m30899P0(2)) {
            Log.v("FragmentManager", "Animator from operation " + operation + " has been canceled.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public static final void m30788K(View view, DefaultSpecialEffectsController this$0, AnimationInfo animationInfo, SpecialEffectsController.Operation operation) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(animationInfo, "$animationInfo");
        Intrinsics.m151744j(operation, "$operation");
        view.clearAnimation();
        this$0.getContainer().endViewTransition(view);
        animationInfo.m30801a();
        if (FragmentManager.m30899P0(2)) {
            Log.v("FragmentManager", "Animation from operation " + operation + " has been cancelled.");
        }
    }

    /* JADX INFO: renamed from: L */
    private final Map m30789L(List transitionInfos, List awaitingContainerChanges, boolean isPop, final SpecialEffectsController.Operation firstOut, final SpecialEffectsController.Operation lastIn) {
        String str;
        String str2;
        Object obj;
        View view;
        Object obj2;
        String str3;
        Object obj3;
        ArrayList arrayList;
        View view2;
        final ArrayList arrayList2;
        SpecialEffectsController.Operation operation;
        View view3;
        FragmentTransitionImpl fragmentTransitionImpl;
        LinkedHashMap linkedHashMap;
        View view4;
        Rect rect;
        FragmentTransitionImpl fragmentTransitionImpl2;
        final FragmentTransitionImpl fragmentTransitionImpl3;
        Object obj4;
        View view5;
        final View view6;
        DefaultSpecialEffectsController defaultSpecialEffectsController = this;
        final boolean z2 = isPop;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj5 : transitionInfos) {
            if (!((TransitionInfo) obj5).m30804d()) {
                arrayList3.add(obj5);
            }
        }
        ArrayList<TransitionInfo> arrayList4 = new ArrayList();
        for (Object obj6 : arrayList3) {
            if (((TransitionInfo) obj6).m30806e() != null) {
                arrayList4.add(obj6);
            }
        }
        FragmentTransitionImpl fragmentTransitionImpl4 = null;
        for (TransitionInfo transitionInfo : arrayList4) {
            FragmentTransitionImpl fragmentTransitionImplM30806e = transitionInfo.m30806e();
            if (fragmentTransitionImpl4 != null && fragmentTransitionImplM30806e != fragmentTransitionImpl4) {
                throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + transitionInfo.getOperation().getFragment() + " returned Transition " + transitionInfo.getTransition() + " which uses a different Transition type than other Fragments.").toString());
            }
            fragmentTransitionImpl4 = fragmentTransitionImplM30806e;
        }
        if (fragmentTransitionImpl4 == null) {
            Iterator it = transitionInfos.iterator();
            while (it.hasNext()) {
                TransitionInfo transitionInfo2 = (TransitionInfo) it.next();
                linkedHashMap2.put(transitionInfo2.getOperation(), Boolean.FALSE);
                transitionInfo2.m30801a();
            }
            return linkedHashMap2;
        }
        View view7 = new View(getContainer().getContext());
        Rect rect2 = new Rect();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayMap arrayMap = new ArrayMap();
        Iterator it2 = transitionInfos.iterator();
        View view8 = null;
        Object obj7 = null;
        boolean z3 = false;
        while (true) {
            str = "FragmentManager";
            if (!it2.hasNext()) {
                break;
            }
            TransitionInfo transitionInfo3 = (TransitionInfo) it2.next();
            if (!transitionInfo3.m30809i() || firstOut == null || lastIn == null) {
                fragmentTransitionImpl = fragmentTransitionImpl4;
                Rect rect3 = rect2;
                linkedHashMap = linkedHashMap2;
                view4 = view7;
                rect = rect3;
                arrayList6 = arrayList6;
                arrayList5 = arrayList5;
                arrayMap = arrayMap;
                view8 = view8;
                fragmentTransitionImpl4 = fragmentTransitionImpl;
                z2 = isPop;
                Rect rect4 = rect;
                view7 = view4;
                linkedHashMap2 = linkedHashMap;
                rect2 = rect4;
            } else {
                Object objMo31166u = fragmentTransitionImpl4.mo31166u(fragmentTransitionImpl4.mo31156f(transitionInfo3.getSharedElementTransition()));
                ArrayList<String> sharedElementSourceNames = lastIn.getFragment().getSharedElementSourceNames();
                Intrinsics.m151743i(sharedElementSourceNames, "lastIn.fragment.sharedElementSourceNames");
                ArrayList<String> sharedElementSourceNames2 = firstOut.getFragment().getSharedElementSourceNames();
                View view9 = view8;
                Intrinsics.m151743i(sharedElementSourceNames2, "firstOut.fragment.sharedElementSourceNames");
                ArrayList<String> sharedElementTargetNames = firstOut.getFragment().getSharedElementTargetNames();
                LinkedHashMap linkedHashMap3 = linkedHashMap2;
                Intrinsics.m151743i(sharedElementTargetNames, "firstOut.fragment.sharedElementTargetNames");
                int size = sharedElementTargetNames.size();
                view4 = view7;
                final Rect rect5 = rect2;
                int i3 = 0;
                while (i3 < size) {
                    int i4 = size;
                    int iIndexOf = sharedElementSourceNames.indexOf(sharedElementTargetNames.get(i3));
                    if (iIndexOf != -1) {
                        sharedElementSourceNames.set(iIndexOf, sharedElementSourceNames2.get(i3));
                    }
                    i3++;
                    size = i4;
                }
                ArrayList<String> sharedElementTargetNames2 = lastIn.getFragment().getSharedElementTargetNames();
                Intrinsics.m151743i(sharedElementTargetNames2, "lastIn.fragment.sharedElementTargetNames");
                Pair pairM150704a = !z2 ? TuplesKt.m150704a(firstOut.getFragment().getExitTransitionCallback(), lastIn.getFragment().getEnterTransitionCallback()) : TuplesKt.m150704a(firstOut.getFragment().getEnterTransitionCallback(), lastIn.getFragment().getExitTransitionCallback());
                SharedElementCallback sharedElementCallback = (SharedElementCallback) pairM150704a.getFirst();
                SharedElementCallback sharedElementCallback2 = (SharedElementCallback) pairM150704a.getSecond();
                int size2 = sharedElementSourceNames.size();
                int i5 = 0;
                while (i5 < size2) {
                    arrayMap.put(sharedElementSourceNames.get(i5), sharedElementTargetNames2.get(i5));
                    i5++;
                    size2 = size2;
                    objMo31166u = objMo31166u;
                }
                Object obj8 = objMo31166u;
                if (FragmentManager.m30899P0(2)) {
                    Log.v("FragmentManager", ">>> entering view names <<<");
                    for (Iterator<String> it3 = sharedElementTargetNames2.iterator(); it3.hasNext(); it3 = it3) {
                        Log.v("FragmentManager", "Name: " + it3.next());
                    }
                    Log.v("FragmentManager", ">>> exiting view names <<<");
                    for (Iterator<String> it4 = sharedElementSourceNames.iterator(); it4.hasNext(); it4 = it4) {
                        Log.v("FragmentManager", "Name: " + it4.next());
                    }
                }
                ArrayMap arrayMap2 = new ArrayMap();
                View view10 = firstOut.getFragment().mView;
                Intrinsics.m151743i(view10, "firstOut.fragment.mView");
                defaultSpecialEffectsController.m30784G(arrayMap2, view10);
                arrayMap2.m2182p(sharedElementSourceNames);
                if (sharedElementCallback != null) {
                    if (FragmentManager.m30899P0(2)) {
                        Log.v("FragmentManager", "Executing exit callback for operation " + firstOut);
                    }
                    sharedElementCallback.m26865d(sharedElementSourceNames, arrayMap2);
                    int size3 = sharedElementSourceNames.size() - 1;
                    if (size3 >= 0) {
                        while (true) {
                            int i6 = size3 - 1;
                            Object obj9 = (String) sharedElementSourceNames.get(size3);
                            View view11 = (View) arrayMap2.get(obj9);
                            if (view11 == null) {
                                arrayMap.remove(obj9);
                                fragmentTransitionImpl2 = fragmentTransitionImpl4;
                            } else {
                                fragmentTransitionImpl2 = fragmentTransitionImpl4;
                                if (!Intrinsics.m151739e(obj9, ViewCompat.m27888O(view11))) {
                                    arrayMap.put(ViewCompat.m27888O(view11), (String) arrayMap.remove(obj9));
                                }
                            }
                            if (i6 < 0) {
                                break;
                            }
                            size3 = i6;
                            fragmentTransitionImpl4 = fragmentTransitionImpl2;
                        }
                    } else {
                        fragmentTransitionImpl2 = fragmentTransitionImpl4;
                    }
                } else {
                    fragmentTransitionImpl2 = fragmentTransitionImpl4;
                    arrayMap.m2182p(arrayMap2.keySet());
                }
                final ArrayMap arrayMap3 = new ArrayMap();
                View view12 = lastIn.getFragment().mView;
                Intrinsics.m151743i(view12, "lastIn.fragment.mView");
                defaultSpecialEffectsController.m30784G(arrayMap3, view12);
                arrayMap3.m2182p(sharedElementTargetNames2);
                arrayMap3.m2182p(arrayMap.values());
                if (sharedElementCallback2 != null) {
                    if (FragmentManager.m30899P0(2)) {
                        Log.v("FragmentManager", "Executing enter callback for operation " + lastIn);
                    }
                    sharedElementCallback2.m26865d(sharedElementTargetNames2, arrayMap3);
                    int size4 = sharedElementTargetNames2.size() - 1;
                    if (size4 >= 0) {
                        while (true) {
                            int i7 = size4 - 1;
                            String name = sharedElementTargetNames2.get(size4);
                            View view13 = (View) arrayMap3.get(name);
                            if (view13 == null) {
                                Intrinsics.m151743i(name, "name");
                                String strM31146b = FragmentTransition.m31146b(arrayMap, name);
                                if (strM31146b != null) {
                                    arrayMap.remove(strM31146b);
                                }
                            } else if (!Intrinsics.m151739e(name, ViewCompat.m27888O(view13))) {
                                Intrinsics.m151743i(name, "name");
                                String strM31146b2 = FragmentTransition.m31146b(arrayMap, name);
                                if (strM31146b2 != null) {
                                    arrayMap.put(strM31146b2, ViewCompat.m27888O(view13));
                                }
                            }
                            if (i7 < 0) {
                                break;
                            }
                            size4 = i7;
                        }
                    }
                } else {
                    FragmentTransition.m31148d(arrayMap, arrayMap3);
                }
                Collection collectionKeySet = arrayMap.keySet();
                Intrinsics.m151743i(collectionKeySet, "sharedElementNameMapping.keys");
                defaultSpecialEffectsController.m30785H(arrayMap2, collectionKeySet);
                Collection collectionValues = arrayMap.values();
                Intrinsics.m151743i(collectionValues, "sharedElementNameMapping.values");
                defaultSpecialEffectsController.m30785H(arrayMap3, collectionValues);
                if (arrayMap.isEmpty()) {
                    arrayList5.clear();
                    arrayList6.clear();
                    view8 = view9;
                    linkedHashMap2 = linkedHashMap3;
                    view7 = view4;
                    rect2 = rect5;
                    fragmentTransitionImpl4 = fragmentTransitionImpl2;
                    obj7 = null;
                } else {
                    FragmentTransition.m31145a(lastIn.getFragment(), firstOut.getFragment(), z2, arrayMap2, true);
                    OneShotPreDrawListener.m27830a(getContainer(), new Runnable() { // from class: androidx.fragment.app.d
                        @Override // java.lang.Runnable
                        public final void run() {
                            DefaultSpecialEffectsController.m30793P(lastIn, firstOut, z2, arrayMap3);
                        }
                    });
                    arrayList5.addAll(arrayMap2.values());
                    if (sharedElementSourceNames.isEmpty()) {
                        fragmentTransitionImpl3 = fragmentTransitionImpl2;
                        obj4 = obj8;
                        view5 = view9;
                    } else {
                        view5 = (View) arrayMap2.get((String) sharedElementSourceNames.get(0));
                        fragmentTransitionImpl3 = fragmentTransitionImpl2;
                        obj4 = obj8;
                        fragmentTransitionImpl3.mo31162p(obj4, view5);
                    }
                    arrayList6.addAll(arrayMap3.values());
                    if (!sharedElementTargetNames2.isEmpty() && (view6 = (View) arrayMap3.get((String) sharedElementTargetNames2.get(0))) != null) {
                        rect5 = rect5;
                        OneShotPreDrawListener.m27830a(getContainer(), new Runnable() { // from class: androidx.fragment.app.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                DefaultSpecialEffectsController.m30790M(fragmentTransitionImpl3, view6, rect5);
                            }
                        });
                        z3 = true;
                    }
                    fragmentTransitionImpl3.mo31164s(obj4, view4, arrayList5);
                    Object obj10 = obj4;
                    ArrayList arrayList7 = arrayList6;
                    View view14 = view5;
                    fragmentTransitionImpl = fragmentTransitionImpl3;
                    rect = rect5;
                    fragmentTransitionImpl3.mo31160n(obj4, null, null, null, null, obj10, arrayList7);
                    Boolean bool = Boolean.TRUE;
                    linkedHashMap = linkedHashMap3;
                    linkedHashMap.put(firstOut, bool);
                    linkedHashMap.put(lastIn, bool);
                    arrayList6 = arrayList7;
                    arrayList5 = arrayList5;
                    view8 = view14;
                    arrayMap = arrayMap;
                    obj7 = obj10;
                    fragmentTransitionImpl4 = fragmentTransitionImpl;
                    z2 = isPop;
                    Rect rect6 = rect;
                    view7 = view4;
                    linkedHashMap2 = linkedHashMap;
                    rect2 = rect6;
                }
            }
        }
        View view15 = view8;
        ArrayMap arrayMap4 = arrayMap;
        ArrayList arrayList8 = arrayList6;
        FragmentTransitionImpl fragmentTransitionImpl5 = fragmentTransitionImpl4;
        Rect rect7 = rect2;
        LinkedHashMap linkedHashMap4 = linkedHashMap2;
        View view16 = view7;
        ArrayList arrayList9 = new ArrayList();
        Iterator it5 = transitionInfos.iterator();
        Object objMo31158k = null;
        Object objMo31158k2 = null;
        while (it5.hasNext()) {
            TransitionInfo transitionInfo4 = (TransitionInfo) it5.next();
            if (transitionInfo4.m30804d()) {
                linkedHashMap4.put(transitionInfo4.getOperation(), Boolean.FALSE);
                transitionInfo4.m30801a();
            } else {
                Object objMo31156f = fragmentTransitionImpl5.mo31156f(transitionInfo4.getTransition());
                SpecialEffectsController.Operation operation2 = transitionInfo4.getOperation();
                boolean z4 = obj7 != null && (operation2 == firstOut || operation2 == lastIn);
                if (objMo31156f != null) {
                    LinkedHashMap linkedHashMap5 = linkedHashMap4;
                    ArrayList arrayList10 = new ArrayList();
                    Object obj11 = objMo31158k;
                    View view17 = operation2.getFragment().mView;
                    Object obj12 = obj7;
                    Intrinsics.m151743i(view17, "operation.fragment.mView");
                    defaultSpecialEffectsController.m30782E(arrayList10, view17);
                    if (z4) {
                        if (operation2 == firstOut) {
                            arrayList10.removeAll(CollectionsKt.m151147t1(arrayList5));
                        } else {
                            arrayList10.removeAll(CollectionsKt.m151147t1(arrayList8));
                        }
                    }
                    if (arrayList10.isEmpty()) {
                        fragmentTransitionImpl5.mo31152a(objMo31156f, view16);
                        obj = obj11;
                        view2 = view16;
                        operation = operation2;
                        str3 = str;
                        obj3 = objMo31158k2;
                        arrayList = arrayList9;
                        arrayList2 = arrayList10;
                        view = view15;
                        linkedHashMap4 = linkedHashMap5;
                        obj2 = obj12;
                        arrayList5 = arrayList5;
                    } else {
                        fragmentTransitionImpl5.mo31153b(objMo31156f, arrayList10);
                        obj = obj11;
                        view = view15;
                        obj2 = obj12;
                        str3 = str;
                        obj3 = objMo31158k2;
                        arrayList = arrayList9;
                        arrayList5 = arrayList5;
                        view2 = view16;
                        arrayList2 = arrayList10;
                        linkedHashMap4 = linkedHashMap5;
                        fragmentTransitionImpl5.mo31160n(objMo31156f, objMo31156f, arrayList10, null, null, null, null);
                        if (operation2.getFinalState() == SpecialEffectsController.Operation.State.GONE) {
                            operation = operation2;
                            awaitingContainerChanges.remove(operation);
                            ArrayList arrayList11 = new ArrayList(arrayList2);
                            arrayList11.remove(operation.getFragment().mView);
                            fragmentTransitionImpl5.mo31159m(objMo31156f, operation.getFragment().mView, arrayList11);
                            OneShotPreDrawListener.m27830a(getContainer(), new Runnable() { // from class: androidx.fragment.app.f
                                @Override // java.lang.Runnable
                                public final void run() {
                                    DefaultSpecialEffectsController.m30791N(arrayList2);
                                }
                            });
                        } else {
                            operation = operation2;
                        }
                    }
                    if (operation.getFinalState() == SpecialEffectsController.Operation.State.VISIBLE) {
                        arrayList9 = arrayList;
                        arrayList9.addAll(arrayList2);
                        if (z3) {
                            fragmentTransitionImpl5.mo31161o(objMo31156f, rect7);
                        }
                        view3 = view;
                    } else {
                        view3 = view;
                        arrayList9 = arrayList;
                        fragmentTransitionImpl5.mo31162p(objMo31156f, view3);
                    }
                    linkedHashMap4.put(operation, Boolean.TRUE);
                    if (transitionInfo4.getIsOverlapAllowed()) {
                        objMo31158k2 = fragmentTransitionImpl5.mo31158k(obj3, objMo31156f, null);
                        objMo31158k = obj;
                    } else {
                        objMo31158k2 = obj3;
                        objMo31158k = fragmentTransitionImpl5.mo31158k(obj, objMo31156f, null);
                    }
                    obj7 = obj2;
                    str = str3;
                    defaultSpecialEffectsController = this;
                    view15 = view3;
                    view16 = view2;
                } else if (!z4) {
                    linkedHashMap4.put(operation2, Boolean.FALSE);
                    transitionInfo4.m30801a();
                }
            }
        }
        String str4 = str;
        ArrayList arrayList12 = arrayList5;
        LinkedHashMap linkedHashMap6 = linkedHashMap4;
        Object obj13 = obj7;
        ArrayList arrayList13 = arrayList9;
        Object objMo31157j = fragmentTransitionImpl5.mo31157j(objMo31158k2, objMo31158k, obj13);
        if (objMo31157j == null) {
            return linkedHashMap6;
        }
        ArrayList<TransitionInfo> arrayList14 = new ArrayList();
        for (Object obj14 : transitionInfos) {
            if (!((TransitionInfo) obj14).m30804d()) {
                arrayList14.add(obj14);
            }
        }
        for (final TransitionInfo transitionInfo5 : arrayList14) {
            Object transition = transitionInfo5.getTransition();
            final SpecialEffectsController.Operation operation3 = transitionInfo5.getOperation();
            boolean z5 = obj13 != null && (operation3 == firstOut || operation3 == lastIn);
            if (transition == null && !z5) {
                str2 = str4;
            } else if (ViewCompat.m27910Z(getContainer())) {
                str2 = str4;
                fragmentTransitionImpl5.mo31163q(transitionInfo5.getOperation().getFragment(), objMo31157j, transitionInfo5.getSignal(), new Runnable() { // from class: androidx.fragment.app.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        DefaultSpecialEffectsController.m30792O(transitionInfo5, operation3);
                    }
                });
            } else {
                if (FragmentManager.m30899P0(2)) {
                    str2 = str4;
                    Log.v(str2, "SpecialEffectsController: Container " + getContainer() + " has not been laid out. Completing operation " + operation3);
                } else {
                    str2 = str4;
                }
                transitionInfo5.m30801a();
            }
            str4 = str2;
        }
        String str5 = str4;
        if (!ViewCompat.m27910Z(getContainer())) {
            return linkedHashMap6;
        }
        FragmentTransition.m31149e(arrayList13, 4);
        ArrayList arrayListM31172l = fragmentTransitionImpl5.m31172l(arrayList8);
        if (FragmentManager.m30899P0(2)) {
            Log.v(str5, ">>>>> Beginning transition <<<<<");
            Log.v(str5, ">>>>> SharedElementFirstOutViews <<<<<");
            for (Object sharedElementFirstOutViews : arrayList12) {
                Intrinsics.m151743i(sharedElementFirstOutViews, "sharedElementFirstOutViews");
                View view18 = (View) sharedElementFirstOutViews;
                Log.v(str5, "View: " + view18 + " Name: " + ViewCompat.m27888O(view18));
            }
            Log.v(str5, ">>>>> SharedElementLastInViews <<<<<");
            for (Object sharedElementLastInViews : arrayList8) {
                Intrinsics.m151743i(sharedElementLastInViews, "sharedElementLastInViews");
                View view19 = (View) sharedElementLastInViews;
                Log.v(str5, "View: " + view19 + " Name: " + ViewCompat.m27888O(view19));
            }
        }
        fragmentTransitionImpl5.mo31154c(getContainer(), objMo31157j);
        fragmentTransitionImpl5.m31173r(getContainer(), arrayList12, arrayList8, arrayListM31172l, arrayMap4);
        FragmentTransition.m31149e(arrayList13, 0);
        fragmentTransitionImpl5.mo31165t(obj13, arrayList12, arrayList8);
        return linkedHashMap6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public static final void m30790M(FragmentTransitionImpl impl, View view, Rect lastInEpicenterRect) {
        Intrinsics.m151744j(impl, "$impl");
        Intrinsics.m151744j(lastInEpicenterRect, "$lastInEpicenterRect");
        impl.m31171h(view, lastInEpicenterRect);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public static final void m30791N(ArrayList transitioningViews) {
        Intrinsics.m151744j(transitioningViews, "$transitioningViews");
        FragmentTransition.m31149e(transitioningViews, 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public static final void m30792O(TransitionInfo transitionInfo, SpecialEffectsController.Operation operation) {
        Intrinsics.m151744j(transitionInfo, "$transitionInfo");
        Intrinsics.m151744j(operation, "$operation");
        transitionInfo.m30801a();
        if (FragmentManager.m30899P0(2)) {
            Log.v("FragmentManager", "Transition for operation " + operation + " has completed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public static final void m30793P(SpecialEffectsController.Operation operation, SpecialEffectsController.Operation operation2, boolean z2, ArrayMap lastInViews) {
        Intrinsics.m151744j(lastInViews, "$lastInViews");
        FragmentTransition.m31145a(operation.getFragment(), operation2.getFragment(), z2, lastInViews, false);
    }

    /* JADX INFO: renamed from: Q */
    private final void m30794Q(List operations) {
        Fragment fragment = ((SpecialEffectsController.Operation) CollectionsKt.m151093G0(operations)).getFragment();
        Iterator it = operations.iterator();
        while (it.hasNext()) {
            SpecialEffectsController.Operation operation = (SpecialEffectsController.Operation) it.next();
            operation.getFragment().mAnimationInfo.f37670c = fragment.mAnimationInfo.f37670c;
            operation.getFragment().mAnimationInfo.f37671d = fragment.mAnimationInfo.f37671d;
            operation.getFragment().mAnimationInfo.f37672e = fragment.mAnimationInfo.f37672e;
            operation.getFragment().mAnimationInfo.f37673f = fragment.mAnimationInfo.f37673f;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00d3  */
    @Override // androidx.fragment.app.SpecialEffectsController
    /* JADX INFO: renamed from: j */
    public void mo30799j(List operations, boolean isPop) {
        Object obj;
        Object next;
        Intrinsics.m151744j(operations, "operations");
        Iterator it = operations.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            SpecialEffectsController.Operation operation = (SpecialEffectsController.Operation) next;
            SpecialEffectsController.Operation.State.Companion companion = SpecialEffectsController.Operation.State.INSTANCE;
            View view = operation.getFragment().mView;
            Intrinsics.m151743i(view, "operation.fragment.mView");
            SpecialEffectsController.Operation.State stateM31231a = companion.m31231a(view);
            SpecialEffectsController.Operation.State state = SpecialEffectsController.Operation.State.VISIBLE;
            if (stateM31231a == state && operation.getFinalState() != state) {
                break;
            }
        }
        SpecialEffectsController.Operation operation2 = (SpecialEffectsController.Operation) next;
        ListIterator listIterator = operations.listIterator(operations.size());
        while (listIterator.hasPrevious()) {
            Object objPrevious = listIterator.previous();
            SpecialEffectsController.Operation operation3 = (SpecialEffectsController.Operation) objPrevious;
            SpecialEffectsController.Operation.State.Companion companion2 = SpecialEffectsController.Operation.State.INSTANCE;
            View view2 = operation3.getFragment().mView;
            Intrinsics.m151743i(view2, "operation.fragment.mView");
            SpecialEffectsController.Operation.State stateM31231a2 = companion2.m31231a(view2);
            SpecialEffectsController.Operation.State state2 = SpecialEffectsController.Operation.State.VISIBLE;
            if (stateM31231a2 != state2 && operation3.getFinalState() == state2) {
                obj = objPrevious;
                break;
            }
        }
        SpecialEffectsController.Operation operation4 = (SpecialEffectsController.Operation) obj;
        if (FragmentManager.m30899P0(2)) {
            Log.v("FragmentManager", "Executing operations from " + operation2 + " to " + operation4);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        final List listR1 = CollectionsKt.m151143r1(operations);
        m30794Q(operations);
        Iterator it2 = operations.iterator();
        while (it2.hasNext()) {
            final SpecialEffectsController.Operation operation5 = (SpecialEffectsController.Operation) it2.next();
            CancellationSignal cancellationSignal = new CancellationSignal();
            operation5.m31225l(cancellationSignal);
            arrayList.add(new AnimationInfo(operation5, cancellationSignal, isPop));
            CancellationSignal cancellationSignal2 = new CancellationSignal();
            operation5.m31225l(cancellationSignal2);
            boolean z2 = false;
            if (isPop) {
                if (operation5 == operation2) {
                    z2 = true;
                }
            } else if (operation5 == operation4) {
                z2 = true;
            }
            arrayList2.add(new TransitionInfo(operation5, cancellationSignal2, isPop, z2));
            operation5.m31217c(new Runnable() { // from class: androidx.fragment.app.a
                @Override // java.lang.Runnable
                public final void run() {
                    DefaultSpecialEffectsController.m30783F(listR1, operation5, this);
                }
            });
        }
        Map mapM30789L = m30789L(arrayList2, listR1, isPop, operation2, operation4);
        m30786I(arrayList, listR1, mapM30789L.containsValue(Boolean.TRUE), mapM30789L);
        Iterator it3 = listR1.iterator();
        while (it3.hasNext()) {
            m30781D((SpecialEffectsController.Operation) it3.next());
        }
        listR1.clear();
        if (FragmentManager.m30899P0(2)) {
            Log.v("FragmentManager", "Completed executing operations from " + operation2 + " to " + operation4);
        }
    }
}
