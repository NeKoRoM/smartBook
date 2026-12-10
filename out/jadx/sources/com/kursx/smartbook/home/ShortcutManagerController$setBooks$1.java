package com.kursx.smartbook.home;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.home.ShortcutManagerController", m151441f = "ShortcutManagerController.kt", m151442l = {45, IronSourceConstants.REGISTER_TRIGGER}, m151443m = "setBooks")
final class ShortcutManagerController$setBooks$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f109823l;

    /* JADX INFO: renamed from: m */
    Object f109824m;

    /* JADX INFO: renamed from: n */
    Object f109825n;

    /* JADX INFO: renamed from: o */
    Object f109826o;

    /* JADX INFO: renamed from: p */
    Object f109827p;

    /* JADX INFO: renamed from: q */
    Object f109828q;

    /* JADX INFO: renamed from: r */
    /* synthetic */ Object f109829r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ ShortcutManagerController f109830s;

    /* JADX INFO: renamed from: t */
    int f109831t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ShortcutManagerController$setBooks$1(ShortcutManagerController shortcutManagerController, Continuation continuation) {
        super(continuation);
        this.f109830s = shortcutManagerController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f109829r = obj;
        this.f109831t |= Integer.MIN_VALUE;
        return this.f109830s.m103078c(null, this);
    }
}
