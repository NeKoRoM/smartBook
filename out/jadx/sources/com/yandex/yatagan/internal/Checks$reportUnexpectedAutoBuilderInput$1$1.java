package com.yandex.yatagan.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\n\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"Ljava/lang/Class;", "it", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Class;)Ljava/lang/CharSequence;"}, m150672k = 3, m150673mv = {1, 8, 0})
final class Checks$reportUnexpectedAutoBuilderInput$1$1 extends Lambda implements Function1<Class<?>, CharSequence> {

    /* JADX INFO: renamed from: g */
    public static final Checks$reportUnexpectedAutoBuilderInput$1$1 f162267g = new Checks$reportUnexpectedAutoBuilderInput$1$1();

    Checks$reportUnexpectedAutoBuilderInput$1$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final CharSequence invoke(Class it) {
        Intrinsics.m151744j(it, "it");
        String canonicalName = it.getCanonicalName();
        Intrinsics.m151743i(canonicalName, "it.canonicalName");
        return canonicalName;
    }
}
