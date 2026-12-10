package com.yandex.div.core.view2.divs;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m150671d2 = {"<anonymous>", "", "id", "", "invoke"}, m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class DivBaseBinder$bindNextFocusId$1 extends Lambda implements Function1<String, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function1 f132972g;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return Unit.f175455a;
    }

    public final void invoke(String id) {
        Intrinsics.m151744j(id, "id");
        this.f132972g.invoke(id);
    }
}
