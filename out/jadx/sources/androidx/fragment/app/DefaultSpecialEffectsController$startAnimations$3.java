package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\b"}, m150671d2 = {"androidx/fragment/app/DefaultSpecialEffectsController$startAnimations$3", "Landroid/view/animation/Animation$AnimationListener;", "onAnimationEnd", "", "animation", "Landroid/view/animation/Animation;", "onAnimationRepeat", "onAnimationStart", "fragment_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class DefaultSpecialEffectsController$startAnimations$3 implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ SpecialEffectsController.Operation f37640a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ DefaultSpecialEffectsController f37641b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ View f37642c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ DefaultSpecialEffectsController.AnimationInfo f37643d;

    DefaultSpecialEffectsController$startAnimations$3(SpecialEffectsController.Operation operation, DefaultSpecialEffectsController defaultSpecialEffectsController, View view, DefaultSpecialEffectsController.AnimationInfo animationInfo) {
        this.f37640a = operation;
        this.f37641b = defaultSpecialEffectsController;
        this.f37642c = view;
        this.f37643d = animationInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m30813b(DefaultSpecialEffectsController this$0, View view, DefaultSpecialEffectsController.AnimationInfo animationInfo) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(animationInfo, "$animationInfo");
        this$0.getContainer().endViewTransition(view);
        animationInfo.m30801a();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        Intrinsics.m151744j(animation, "animation");
        ViewGroup container = this.f37641b.getContainer();
        final DefaultSpecialEffectsController defaultSpecialEffectsController = this.f37641b;
        final View view = this.f37642c;
        final DefaultSpecialEffectsController.AnimationInfo animationInfo = this.f37643d;
        container.post(new Runnable() { // from class: androidx.fragment.app.h
            @Override // java.lang.Runnable
            public final void run() {
                DefaultSpecialEffectsController$startAnimations$3.m30813b(defaultSpecialEffectsController, view, animationInfo);
            }
        });
        if (FragmentManager.m30899P0(2)) {
            Log.v("FragmentManager", "Animation from operation " + this.f37640a + " has ended.");
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
        Intrinsics.m151744j(animation, "animation");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        Intrinsics.m151744j(animation, "animation");
        if (FragmentManager.m30899P0(2)) {
            Log.v("FragmentManager", "Animation from operation " + this.f37640a + " has reached onAnimationStart.");
        }
    }
}
