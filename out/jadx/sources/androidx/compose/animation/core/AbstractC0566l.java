package androidx.compose.animation.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.compose.animation.core.l */
/* JADX INFO: loaded from: classes12.dex */
public abstract /* synthetic */ class AbstractC0566l {
    /* JADX INFO: renamed from: a */
    public static boolean m3759a(Transition.Segment segment, Object obj, Object obj2) {
        return Intrinsics.m151739e(obj, segment.getInitialState()) && Intrinsics.m151739e(obj2, segment.getTargetState());
    }
}
