package com.yandex.div.core.expression.variables;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div2.DivVariable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m150671d2 = {"", "Lcom/yandex/div2/DivVariable;", "it", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/List;)Ljava/lang/Boolean;"}, m150672k = 3, m150673mv = {1, 5, 1})
final class DivVariablesParser$parse$listValidator$1 extends Lambda implements Function1<List<? extends DivVariable>, Boolean> {

    /* JADX INFO: renamed from: g */
    public static final DivVariablesParser$parse$listValidator$1 f132127g = new DivVariablesParser$parse$listValidator$1();

    DivVariablesParser$parse$listValidator$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Boolean invoke(List it) {
        Intrinsics.m151744j(it, "it");
        return Boolean.TRUE;
    }
}
