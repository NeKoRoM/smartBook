package com.arkivanov.decompose.router.pages;

import com.arkivanov.decompose.router.children.ChildNavState;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
final /* synthetic */ class ChildPagesFactoryKt$childPages$2 extends FunctionReferenceImpl implements Function2<Integer, Pages<?>, ChildNavState.Status> {

    /* JADX INFO: renamed from: b */
    public static final ChildPagesFactoryKt$childPages$2 f61588b = new ChildPagesFactoryKt$childPages$2();

    ChildPagesFactoryKt$childPages$2() {
        super(2, ChildPagesFactoryKt.class, "getDefaultPageStatus", "getDefaultPageStatus(ILcom/arkivanov/decompose/router/pages/Pages;)Lcom/arkivanov/decompose/router/children/ChildNavState$Status;", 1);
    }

    /* JADX INFO: renamed from: M */
    public final ChildNavState.Status m54953M(int i3, Pages p2) {
        Intrinsics.m151744j(p2, "p1");
        return ChildPagesFactoryKt.m54947a(i3, p2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m54953M(((Number) obj).intValue(), (Pages) obj2);
    }
}
