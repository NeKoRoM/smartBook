package com.yandex.div.core.expression.variables;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.data.Variable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"Lcom/yandex/div/data/Variable;", "it", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div/data/Variable;)V"}, m150672k = 3, m150673mv = {1, 5, 1})
final class GlobalVariableController$putOrUpdateInternal$1$1$1$1 extends Lambda implements Function1<Variable, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Variable f132137g;

    /* JADX INFO: renamed from: b */
    public final void m120465b(Variable it) {
        Intrinsics.m151744j(it, "it");
        this.f132137g.m122825m(it);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m120465b((Variable) obj);
        return Unit.f175455a;
    }
}
