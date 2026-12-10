package com.arkivanov.decompose.router.children;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\f\u001a\u00020\u000b\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000\"\b\b\u0001\u0010\u0003*\u00020\u0002\"\b\b\u0002\u0010\u0004*\u00020\u0002\"\b\b\u0003\u0010\u0005*\u00020\u0002\"\u000e\b\u0004\u0010\u0007*\b\u0012\u0004\u0012\u00028\u00010\u0006\"\b\b\u0005\u0010\b*\u00020\u00022\u0006\u0010\t\u001a\u00028\u00042\b\u0010\n\u001a\u0004\u0018\u00018\u0004H\n¢\u0006\u0004\b\f\u0010\r"}, m150671d2 = {"Lcom/arkivanov/decompose/GenericComponentContext;", "Ctx", "", "C", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "E", "Lcom/arkivanov/decompose/router/children/NavState;", "N", "S", "<anonymous parameter 0>", "<anonymous parameter 1>", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/arkivanov/decompose/router/children/NavState;Lcom/arkivanov/decompose/router/children/NavState;)V"}, m150672k = 3, m150673mv = {1, 9, 0})
final class ChildrenFactoryKt$children$1 extends Lambda implements Function2 {

    /* JADX INFO: renamed from: g */
    public static final ChildrenFactoryKt$children$1 f61531g = new ChildrenFactoryKt$children$1();

    ChildrenFactoryKt$children$1() {
        super(2);
    }

    /* JADX INFO: renamed from: b */
    public final void m54903b(NavState navState, NavState navState2) {
        Intrinsics.m151744j(navState, "<anonymous parameter 0>");
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        m54903b((NavState) obj, (NavState) obj2);
        return Unit.f175455a;
    }
}
