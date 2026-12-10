package com.arkivanov.decompose.backhandler;

import com.arkivanov.decompose.UtilsKt;
import com.arkivanov.essenty.backhandler.BackHandler;
import com.arkivanov.essenty.lifecycle.Lifecycle;
import com.arkivanov.essenty.lifecycle.LifecycleExtKt;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a)\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\n\u001a\u00020\t*\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Lcom/arkivanov/essenty/backhandler/BackHandler;", "Lcom/arkivanov/essenty/lifecycle/Lifecycle;", "lifecycle", "", HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, "a", "(Lcom/arkivanov/essenty/backhandler/BackHandler;Lcom/arkivanov/essenty/lifecycle/Lifecycle;I)Lcom/arkivanov/essenty/backhandler/BackHandler;", "", "isEnabled", "Lcom/arkivanov/decompose/backhandler/ChildBackHandler;", "c", "(Lcom/arkivanov/essenty/backhandler/BackHandler;ZI)Lcom/arkivanov/decompose/backhandler/ChildBackHandler;", "decompose_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class ChildBackHandlerKt {
    /* JADX INFO: renamed from: a */
    public static final BackHandler m54642a(BackHandler backHandler, Lifecycle lifecycle, int i3) {
        Intrinsics.m151744j(backHandler, "<this>");
        final ChildBackHandler childBackHandlerM54644c = m54644c(backHandler, false, i3);
        if (lifecycle == null) {
            childBackHandlerM54644c.setEnabled(true);
            childBackHandlerM54644c.start();
        } else if (!UtilsKt.m54640b(lifecycle)) {
            childBackHandlerM54644c.setEnabled(lifecycle.get_state().compareTo(Lifecycle.State.STARTED) >= 0);
            childBackHandlerM54644c.start();
            LifecycleExtKt.m55132b(lifecycle, null, new Function0<Unit>() { // from class: com.arkivanov.decompose.backhandler.ChildBackHandlerKt$child$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168325invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168325invoke() {
                    childBackHandlerM54644c.setEnabled(true);
                }
            }, null, null, new Function0<Unit>() { // from class: com.arkivanov.decompose.backhandler.ChildBackHandlerKt$child$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168326invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168326invoke() {
                    childBackHandlerM54644c.setEnabled(false);
                }
            }, new ChildBackHandlerKt$child$3(childBackHandlerM54644c), 13, null);
        }
        return childBackHandlerM54644c;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ BackHandler m54643b(BackHandler backHandler, Lifecycle lifecycle, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            lifecycle = null;
        }
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        return m54642a(backHandler, lifecycle, i3);
    }

    /* JADX INFO: renamed from: c */
    public static final ChildBackHandler m54644c(BackHandler backHandler, boolean z2, int i3) {
        Intrinsics.m151744j(backHandler, "<this>");
        return new DefaultChildBackHandler(backHandler, z2, i3, null, 8, null);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ ChildBackHandler m54645d(BackHandler backHandler, boolean z2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            z2 = true;
        }
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        return m54644c(backHandler, z2, i3);
    }
}
