package com.yandex.div.core.view2.animations;

import androidx.transition.Transition;
import androidx.transition.TransitionListenerAdapter;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"com/yandex/div/core/view2/animations/TransitionsKt$doOnEnd$1", "Landroidx/transition/TransitionListenerAdapter;", "Landroidx/transition/Transition;", "transition", "", "f", "(Landroidx/transition/Transition;)V", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 176)
@SourceDebugExtension
public final class TransitionsKt$doOnEnd$1 extends TransitionListenerAdapter {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ Function0 f132778a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Transition f132779b;

    @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
    /* JADX INFO: renamed from: f */
    public void mo40867f(Transition transition) {
        Intrinsics.m151744j(transition, "transition");
        this.f132778a.invoke();
        this.f132779b.mo41004d0(this);
    }
}
