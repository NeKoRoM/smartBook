package com.yandex.mobile.ads.impl;

import android.view.View;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ik0 implements t82 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final si0 f153807a;

    public ik0(@NotNull si0 instreamAdViewsHolderManager) {
        Intrinsics.m151744j(instreamAdViewsHolderManager, "instreamAdViewsHolderManager");
        this.f153807a = instreamAdViewsHolderManager;
    }

    @Override // com.yandex.mobile.ads.impl.t82
    @NotNull
    /* JADX INFO: renamed from: a */
    public final List<g42> mo137502a() {
        List<g42> listM140342a;
        ri0 ri0VarM140749a = this.f153807a.m140749a();
        return (ri0VarM140749a == null || (listM140342a = ri0VarM140749a.m140342a()) == null) ? CollectionsKt.m151042n() : listM140342a;
    }

    @Override // com.yandex.mobile.ads.impl.t82
    @Nullable
    public final View getView() {
        ri0 ri0VarM140749a = this.f153807a.m140749a();
        if (ri0VarM140749a != null) {
            return ri0VarM140749a.m140343b();
        }
        return null;
    }
}
