package com.yandex.div.core.view2.animations;

import androidx.transition.Transition;
import androidx.transition.TransitionSet;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\"\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0080\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Landroidx/transition/TransitionSet;", "", "Landroidx/transition/Transition;", "transitions", "", "a", "(Landroidx/transition/TransitionSet;Ljava/lang/Iterable;)V", "div_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class TransitionsKt {
    /* JADX INFO: renamed from: a */
    public static final void m121273a(TransitionSet transitionSet, Iterable transitions) {
        Intrinsics.m151744j(transitionSet, "<this>");
        Intrinsics.m151744j(transitions, "transitions");
        Iterator it = transitions.iterator();
        while (it.hasNext()) {
            transitionSet.m41063v0((Transition) it.next());
        }
    }
}
