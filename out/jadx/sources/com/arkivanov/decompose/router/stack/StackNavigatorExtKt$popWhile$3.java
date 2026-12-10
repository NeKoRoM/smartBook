package com.arkivanov.decompose.router.stack;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m150671d2 = {"", "C", "", "newStack", "oldStack", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/List;Ljava/util/List;)V"}, m150672k = 3, m150673mv = {1, 9, 0})
@SourceDebugExtension
public final class StackNavigatorExtKt$popWhile$3 extends Lambda implements Function2<List<Object>, List<Object>, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function1 f61690g;

    /* JADX INFO: renamed from: b */
    public final void m55049b(List newStack, List oldStack) {
        Intrinsics.m151744j(newStack, "newStack");
        Intrinsics.m151744j(oldStack, "oldStack");
        this.f61690g.invoke(Boolean.valueOf(newStack.size() < oldStack.size()));
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        m55049b((List) obj, (List) obj2);
        return Unit.f175455a;
    }
}
