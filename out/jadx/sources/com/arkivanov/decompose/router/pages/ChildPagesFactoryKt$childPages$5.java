package com.arkivanov.decompose.router.pages;

import com.arkivanov.decompose.router.children.ChildNavState;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
final /* synthetic */ class ChildPagesFactoryKt$childPages$5 extends FunctionReferenceImpl implements Function2<Integer, Pages<?>, ChildNavState.Status> {

    /* JADX INFO: renamed from: b */
    public static final ChildPagesFactoryKt$childPages$5 f61591b = new ChildPagesFactoryKt$childPages$5();

    ChildPagesFactoryKt$childPages$5() {
        super(2, ChildPagesFactoryKt.class, "getDefaultPageStatus", "getDefaultPageStatus(ILcom/arkivanov/decompose/router/pages/Pages;)Lcom/arkivanov/decompose/router/children/ChildNavState$Status;", 1);
    }

    /* JADX INFO: renamed from: M */
    public final ChildNavState.Status m54956M(int i3, Pages p2) {
        Intrinsics.m151744j(p2, "p1");
        return ChildPagesFactoryKt.m54947a(i3, p2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m54956M(((Number) obj).intValue(), (Pages) obj2);
    }
}
