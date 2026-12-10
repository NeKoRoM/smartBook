package com.arkivanov.decompose.router.stack;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m150671d2 = {"", "C", "", "stack", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/List;)Ljava/util/List;"}, m150672k = 3, m150673mv = {1, 9, 0})
@SourceDebugExtension
public final class StackNavigatorExtKt$popWhile$2 extends Lambda implements Function1<List<Object>, List<Object>> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function1 f61689g;

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final List invoke(List stack) {
        List listN;
        Intrinsics.m151744j(stack, "stack");
        Function1 function1 = this.f61689g;
        if (!stack.isEmpty()) {
            ListIterator listIterator = stack.listIterator(stack.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    listN = CollectionsKt.m151042n();
                    break;
                }
                if (!((Boolean) function1.invoke(listIterator.previous())).booleanValue()) {
                    listN = CollectionsKt.m151119f1(stack, listIterator.nextIndex() + 1);
                    break;
                }
            }
        } else {
            listN = CollectionsKt.m151042n();
            break;
        }
        if (listN.isEmpty()) {
            listN = null;
        }
        return listN == null ? CollectionsKt.m151119f1(stack, 1) : listN;
    }
}
