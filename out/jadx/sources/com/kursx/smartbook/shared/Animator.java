package com.kursx.smartbook.shared;

import android.content.Context;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.interfaces.AnimationListener;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m150671d2 = {"Lcom/kursx/smartbook/shared/Animator;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "animationId", "Landroid/view/View;", "animatedView", "Lkotlin/Function0;", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "c", "(Landroid/content/Context;ILandroid/view/View;Lkotlin/jvm/functions/Function0;)V", "", "g", "()Ljava/lang/String;", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class Animator {

    /* JADX INFO: renamed from: a */
    public static final Animator f117235a = new Animator();

    private Animator() {
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m108170d(Animator animator, Context context, int i3, View view, Function0 function0, int i4, Object obj) {
        if ((i4 & 8) != 0) {
            function0 = new Function0() { // from class: com.kursx.smartbook.shared.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Animator.m108171e();
                }
            };
        }
        animator.m108173c(context, i3, view, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final Unit m108171e() {
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final Unit m108172f(Context context, int i3, View view, final Function0 function0) {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, i3);
        animationLoadAnimation.setAnimationListener(new AnimationListener() { // from class: com.kursx.smartbook.shared.Animator$animate$2$1
            @Override // com.kursx.smartbook.shared.interfaces.AnimationListener, android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                Intrinsics.m151744j(animation, "animation");
                function0.invoke();
            }
        });
        view.startAnimation(animationLoadAnimation);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: c */
    public final void m108173c(final Context context, final int animationId, final View animatedView, final Function0 listener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(animatedView, "animatedView");
        Intrinsics.m151744j(listener, "listener");
        ViewExtensionsKt.m108788i(animatedView, 0L, null, new Function0() { // from class: com.kursx.smartbook.shared.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Animator.m108172f(context, animationId, animatedView, listener);
            }
        }, 3, null);
    }

    /* JADX INFO: renamed from: g */
    public final String m108174g() {
        return TtmlNode.TAG_P;
    }
}
