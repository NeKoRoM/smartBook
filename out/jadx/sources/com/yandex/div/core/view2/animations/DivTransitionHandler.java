package com.yandex.div.core.view2.animations;

import android.view.View;
import android.view.ViewGroup;
import androidx.transition.Transition;
import androidx.transition.TransitionListenerAdapter;
import androidx.transition.TransitionManager;
import androidx.transition.TransitionSet;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.view2.Div2View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001:\u0002)*B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\t*\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0014\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0015J%\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\r¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00020\n0!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u001c\u0010%\u001a\b\u0012\u0004\u0012\u00020\n0!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010#R\u0016\u0010(\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006+"}, m150671d2 = {"Lcom/yandex/div/core/view2/animations/DivTransitionHandler;", "", "Lcom/yandex/div/core/view2/Div2View;", "divView", "<init>", "(Lcom/yandex/div/core/view2/Div2View;)V", "", "g", "()V", "", "Lcom/yandex/div/core/view2/animations/DivTransitionHandler$TransitionData;", "Landroid/view/View;", "target", "Lcom/yandex/div/core/view2/animations/DivTransitionHandler$ChangeType$Visibility;", "e", "(Ljava/util/List;Landroid/view/View;)Ljava/util/List;", "Landroid/view/ViewGroup;", "root", "", "endTransitions", "c", "(Landroid/view/ViewGroup;Z)V", "j", "Landroidx/transition/Transition;", "transition", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "changeType", "i", "(Landroidx/transition/Transition;Landroid/view/View;Lcom/yandex/div/core/view2/animations/DivTransitionHandler$ChangeType$Visibility;)V", "f", "(Landroid/view/View;)Lcom/yandex/div/core/view2/animations/DivTransitionHandler$ChangeType$Visibility;", "a", "Lcom/yandex/div/core/view2/Div2View;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "pendingTransitions", "activeTransitions", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "posted", "ChangeType", "TransitionData", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class DivTransitionHandler {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Div2View divView;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private List pendingTransitions;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private List activeTransitions;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean posted;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, m150671d2 = {"Lcom/yandex/div/core/view2/animations/DivTransitionHandler$ChangeType;", "", "<init>", "()V", "Visibility", "Lcom/yandex/div/core/view2/animations/DivTransitionHandler$ChangeType$Visibility;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static abstract class ChangeType {

        @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lcom/yandex/div/core/view2/animations/DivTransitionHandler$ChangeType$Visibility;", "Lcom/yandex/div/core/view2/animations/DivTransitionHandler$ChangeType;", "", "new", "<init>", "(I)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "a", "(Landroid/view/View;)V", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()I", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final class Visibility extends ChangeType {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final int new;

            public Visibility(int i3) {
                super(null);
                this.new = i3;
            }

            /* JADX INFO: renamed from: a */
            public void m121240a(View view) {
                Intrinsics.m151744j(view, "view");
                view.setVisibility(this.new);
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final int getNew() {
                return this.new;
            }
        }

        private ChangeType() {
        }

        public /* synthetic */ ChangeType(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0014\u001a\u0004\b\f\u0010\u0015R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0014\u001a\u0004\b\u0010\u0010\u0015¨\u0006\u0016"}, m150671d2 = {"Lcom/yandex/div/core/view2/animations/DivTransitionHandler$TransitionData;", "", "Landroidx/transition/Transition;", "transition", "Landroid/view/View;", "target", "", "Lcom/yandex/div/core/view2/animations/DivTransitionHandler$ChangeType$Visibility;", "changes", "savedChanges", "<init>", "(Landroidx/transition/Transition;Landroid/view/View;Ljava/util/List;Ljava/util/List;)V", "a", "Landroidx/transition/Transition;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Landroidx/transition/Transition;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/view/View;", "c", "()Landroid/view/View;", "Ljava/util/List;", "()Ljava/util/List;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private static final class TransitionData {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Transition transition;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final View target;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final List changes;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final List savedChanges;

        public TransitionData(Transition transition, View target, List changes, List savedChanges) {
            Intrinsics.m151744j(transition, "transition");
            Intrinsics.m151744j(target, "target");
            Intrinsics.m151744j(changes, "changes");
            Intrinsics.m151744j(savedChanges, "savedChanges");
            this.transition = transition;
            this.target = target;
            this.changes = changes;
            this.savedChanges = savedChanges;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final List getChanges() {
            return this.changes;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final List getSavedChanges() {
            return this.savedChanges;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final View getTarget() {
            return this.target;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final Transition getTransition() {
            return this.transition;
        }
    }

    public DivTransitionHandler(Div2View divView) {
        Intrinsics.m151744j(divView, "divView");
        this.divView = divView;
        this.pendingTransitions = new ArrayList();
        this.activeTransitions = new ArrayList();
    }

    /* JADX INFO: renamed from: c */
    private final void m121232c(ViewGroup root, boolean endTransitions) {
        if (endTransitions) {
            TransitionManager.m41043d(root);
        }
        final TransitionSet transitionSet = new TransitionSet();
        Iterator it = this.pendingTransitions.iterator();
        while (it.hasNext()) {
            transitionSet.m41063v0(((TransitionData) it.next()).getTransition());
        }
        transitionSet.mo40998a(new TransitionListenerAdapter() { // from class: com.yandex.div.core.view2.animations.DivTransitionHandler$beginDelayedTransitions$$inlined$doOnEnd$1
            @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
            /* JADX INFO: renamed from: f */
            public void mo40867f(Transition transition) {
                Intrinsics.m151744j(transition, "transition");
                this.activeTransitions.clear();
                transitionSet.mo41004d0(this);
            }
        });
        TransitionManager.m41041b(root, transitionSet);
        for (TransitionData transitionData : this.pendingTransitions) {
            for (ChangeType.Visibility visibility : transitionData.getChanges()) {
                visibility.m121240a(transitionData.getTarget());
                transitionData.getSavedChanges().add(visibility);
            }
        }
        this.activeTransitions.clear();
        this.activeTransitions.addAll(this.pendingTransitions);
        this.pendingTransitions.clear();
    }

    /* JADX INFO: renamed from: d */
    static /* synthetic */ void m121233d(DivTransitionHandler divTransitionHandler, ViewGroup viewGroup, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            viewGroup = divTransitionHandler.divView;
        }
        if ((i3 & 2) != 0) {
            z2 = true;
        }
        divTransitionHandler.m121232c(viewGroup, z2);
    }

    /* JADX INFO: renamed from: e */
    private final List m121234e(List list, View view) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            TransitionData transitionData = (TransitionData) it.next();
            ChangeType.Visibility visibility = Intrinsics.m151739e(transitionData.getTarget(), view) ? (ChangeType.Visibility) CollectionsKt.m151095I0(transitionData.getSavedChanges()) : null;
            if (visibility != null) {
                arrayList.add(visibility);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    private final void m121235g() {
        if (this.posted) {
            return;
        }
        this.posted = true;
        this.divView.post(new Runnable() { // from class: com.yandex.div.core.view2.animations.b
            @Override // java.lang.Runnable
            public final void run() {
                DivTransitionHandler.m121236h(this.f132804b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final void m121236h(DivTransitionHandler this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        if (this$0.posted) {
            m121233d(this$0, null, false, 3, null);
        }
        this$0.posted = false;
    }

    /* JADX INFO: renamed from: f */
    public final ChangeType.Visibility m121237f(View target) {
        Intrinsics.m151744j(target, "target");
        ChangeType.Visibility visibility = (ChangeType.Visibility) CollectionsKt.m151095I0(m121234e(this.pendingTransitions, target));
        if (visibility != null) {
            return visibility;
        }
        ChangeType.Visibility visibility2 = (ChangeType.Visibility) CollectionsKt.m151095I0(m121234e(this.activeTransitions, target));
        if (visibility2 != null) {
            return visibility2;
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final void m121238i(Transition transition, View view, ChangeType.Visibility changeType) {
        Intrinsics.m151744j(transition, "transition");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(changeType, "changeType");
        this.pendingTransitions.add(new TransitionData(transition, view, CollectionsKt.m151048t(changeType), new ArrayList()));
        m121235g();
    }

    /* JADX INFO: renamed from: j */
    public final void m121239j(ViewGroup root, boolean endTransitions) {
        Intrinsics.m151744j(root, "root");
        this.posted = false;
        m121232c(root, endTransitions);
    }
}
