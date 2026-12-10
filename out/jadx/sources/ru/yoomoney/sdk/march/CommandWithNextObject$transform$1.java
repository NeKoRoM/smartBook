package ru.yoomoney.sdk.march;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001 \u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m150671d2 = {"", "ACTION", "", "it", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/Unit;)Ljava/lang/Object;"}, m150672k = 3, m150673mv = {1, 7, 1})
final class CommandWithNextObject$transform$1 extends Lambda implements Function1<Unit, Object> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ CommandWithNextObject f194194g;

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Unit it) {
        Intrinsics.m151744j(it, "it");
        return this.f194194g.nextActionObject;
    }
}
