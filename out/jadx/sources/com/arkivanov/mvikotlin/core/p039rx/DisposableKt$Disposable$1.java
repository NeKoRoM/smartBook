package com.arkivanov.mvikotlin.core.p039rx;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m150671d2 = {"Lcom/arkivanov/mvikotlin/core/rx/Disposable;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/arkivanov/mvikotlin/core/rx/Disposable;)V"}, m150672k = 3, m150673mv = {1, 9, 0})
final class DisposableKt$Disposable$1 extends Lambda implements Function1<Disposable, Unit> {

    /* JADX INFO: renamed from: g */
    public static final DisposableKt$Disposable$1 f61850g = new DisposableKt$Disposable$1();

    DisposableKt$Disposable$1() {
        super(1);
    }

    /* JADX INFO: renamed from: b */
    public final void m55213b(Disposable disposable) {
        Intrinsics.m151744j(disposable, "$this$null");
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m55213b((Disposable) obj);
        return Unit.f175455a;
    }
}
