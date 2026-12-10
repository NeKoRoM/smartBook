package com.yandex.div.core.view2.animations;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.Transition;
import androidx.transition.TransitionListenerAdapter;
import androidx.transition.TransitionValues;
import androidx.transition.Visibility;
import com.yandex.div.internal.widget.TransientView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ=\u0010\u000f\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, m150671d2 = {"Lcom/yandex/div/core/view2/animations/OutlineAwareVisibility;", "Landroidx/transition/Visibility;", "<init>", "()V", "Landroid/view/ViewGroup;", "sceneRoot", "Landroidx/transition/TransitionValues;", "startValues", "", "startVisibility", "endValues", "endVisibility", "Landroid/animation/Animator;", "w0", "(Landroid/view/ViewGroup;Landroidx/transition/TransitionValues;ILandroidx/transition/TransitionValues;I)Landroid/animation/Animator;", "y0", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public class OutlineAwareVisibility extends Visibility {
    @Override // androidx.transition.Visibility
    /* JADX INFO: renamed from: w0 */
    public Animator mo41111w0(ViewGroup sceneRoot, TransitionValues startValues, int startVisibility, final TransitionValues endValues, int endVisibility) {
        Intrinsics.m151744j(sceneRoot, "sceneRoot");
        View view = endValues != null ? endValues.f47881b : null;
        final TransientView transientView = view instanceof TransientView ? (TransientView) view : null;
        if (transientView != null) {
            View view2 = endValues.f47881b;
            Intrinsics.m151743i(view2, "endValues.view");
            transientView.mo122296i(view2);
        }
        mo40998a(new TransitionListenerAdapter() { // from class: com.yandex.div.core.view2.animations.OutlineAwareVisibility$onAppear$$inlined$doOnEnd$1
            @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
            /* JADX INFO: renamed from: f */
            public void mo40867f(Transition transition) {
                Intrinsics.m151744j(transition, "transition");
                TransientView transientView2 = transientView;
                if (transientView2 != null) {
                    View view3 = endValues.f47881b;
                    Intrinsics.m151743i(view3, "endValues.view");
                    transientView2.mo122297j(view3);
                }
                this.mo41004d0(this);
            }
        });
        return super.mo41111w0(sceneRoot, startValues, startVisibility, endValues, endVisibility);
    }

    @Override // androidx.transition.Visibility
    /* JADX INFO: renamed from: y0 */
    public Animator mo41112y0(ViewGroup sceneRoot, final TransitionValues startValues, int startVisibility, TransitionValues endValues, int endVisibility) {
        Intrinsics.m151744j(sceneRoot, "sceneRoot");
        View view = startValues != null ? startValues.f47881b : null;
        final TransientView transientView = view instanceof TransientView ? (TransientView) view : null;
        if (transientView != null) {
            View view2 = startValues.f47881b;
            Intrinsics.m151743i(view2, "startValues.view");
            transientView.mo122296i(view2);
        }
        mo40998a(new TransitionListenerAdapter() { // from class: com.yandex.div.core.view2.animations.OutlineAwareVisibility$onDisappear$$inlined$doOnEnd$1
            @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
            /* JADX INFO: renamed from: f */
            public void mo40867f(Transition transition) {
                Intrinsics.m151744j(transition, "transition");
                TransientView transientView2 = transientView;
                if (transientView2 != null) {
                    View view3 = startValues.f47881b;
                    Intrinsics.m151743i(view3, "startValues.view");
                    transientView2.mo122297j(view3);
                }
                this.mo41004d0(this);
            }
        });
        return super.mo41112y0(sceneRoot, startValues, startVisibility, endValues, endVisibility);
    }
}
