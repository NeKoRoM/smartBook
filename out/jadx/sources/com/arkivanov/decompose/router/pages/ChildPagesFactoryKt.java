package com.arkivanov.decompose.router.pages;

import com.arkivanov.decompose.router.children.ChildNavState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"", "index", "Lcom/arkivanov/decompose/router/pages/Pages;", "pages", "Lcom/arkivanov/decompose/router/children/ChildNavState$Status;", "a", "(ILcom/arkivanov/decompose/router/pages/Pages;)Lcom/arkivanov/decompose/router/children/ChildNavState$Status;", "decompose_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class ChildPagesFactoryKt {
    /* JADX INFO: renamed from: a */
    public static final ChildNavState.Status m54947a(int i3, Pages pages) {
        Intrinsics.m151744j(pages, "pages");
        if (i3 == pages.getSelectedIndex()) {
            return ChildNavState.Status.RESUMED;
        }
        return (i3 > pages.getSelectedIndex() + 1 || pages.getSelectedIndex() + (-1) > i3) ? ChildNavState.Status.DESTROYED : ChildNavState.Status.CREATED;
    }
}
