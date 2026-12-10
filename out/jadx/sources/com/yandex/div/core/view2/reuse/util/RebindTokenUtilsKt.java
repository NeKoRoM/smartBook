package com.yandex.div.core.view2.reuse.util;

import com.yandex.div.core.view2.reuse.ExistingToken;
import com.yandex.div.core.view2.reuse.NewToken;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"Lcom/yandex/div/core/view2/reuse/ExistingToken;", "existingToken", "Lcom/yandex/div/core/view2/reuse/NewToken;", "newToken", "a", "(Lcom/yandex/div/core/view2/reuse/ExistingToken;Lcom/yandex/div/core/view2/reuse/NewToken;)Lcom/yandex/div/core/view2/reuse/ExistingToken;", "div_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class RebindTokenUtilsKt {
    /* JADX INFO: renamed from: a */
    public static final ExistingToken m122544a(ExistingToken existingToken, NewToken newToken) {
        Intrinsics.m151744j(existingToken, "existingToken");
        Intrinsics.m151744j(newToken, "newToken");
        return new ExistingToken(newToken.getItem(), newToken.getChildIndex(), existingToken.getCom.mbridge.msdk.MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW java.lang.String(), existingToken.getParentToken());
    }
}
