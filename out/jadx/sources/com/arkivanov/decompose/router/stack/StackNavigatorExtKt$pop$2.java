package com.arkivanov.decompose.router.stack;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m150671d2 = {"", "C", "", "stack", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/List;)Ljava/util/List;"}, m150672k = 3, m150673mv = {1, 9, 0})
@SourceDebugExtension
public final class StackNavigatorExtKt$pop$2 extends Lambda implements Function1<List<Object>, List<Object>> {

    /* JADX INFO: renamed from: g */
    public static final StackNavigatorExtKt$pop$2 f61684g = new StackNavigatorExtKt$pop$2();

    public StackNavigatorExtKt$pop$2() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final List invoke(List stack) {
        List listN0;
        Intrinsics.m151744j(stack, "stack");
        List list = stack.size() > 1 ? stack : null;
        return (list == null || (listN0 = CollectionsKt.m151134n0(list, 1)) == null) ? stack : listN0;
    }
}
