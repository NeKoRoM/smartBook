package com.arkivanov.decompose.router.children;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\r\u001a\u00020\f\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000\"\b\b\u0001\u0010\u0003*\u00020\u0002\"\b\b\u0002\u0010\u0004*\u00020\u0002\"\b\b\u0003\u0010\u0005*\u00020\u0002\"\u000e\b\u0004\u0010\u0007*\b\u0012\u0004\u0012\u00028\u00010\u0006\"\b\b\u0005\u0010\b*\u00020\u00022\u0006\u0010\t\u001a\u00028\u00032\u0006\u0010\n\u001a\u00028\u00042\u0006\u0010\u000b\u001a\u00028\u0004H\n¢\u0006\u0004\b\r\u0010\u000e"}, m150671d2 = {"Lcom/arkivanov/decompose/GenericComponentContext;", "Ctx", "", "C", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "E", "Lcom/arkivanov/decompose/router/children/NavState;", "N", "S", "<anonymous parameter 0>", "<anonymous parameter 1>", "<anonymous parameter 2>", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;Lcom/arkivanov/decompose/router/children/NavState;Lcom/arkivanov/decompose/router/children/NavState;)V"}, m150672k = 3, m150673mv = {1, 9, 0})
final class ChildrenFactoryKt$children$2 extends Lambda implements Function3 {

    /* JADX INFO: renamed from: g */
    public static final ChildrenFactoryKt$children$2 f61532g = new ChildrenFactoryKt$children$2();

    ChildrenFactoryKt$children$2() {
        super(3);
    }

    /* JADX INFO: renamed from: b */
    public final void m54904b(Object obj, NavState navState, NavState navState2) {
        Intrinsics.m151744j(obj, "<anonymous parameter 0>");
        Intrinsics.m151744j(navState, "<anonymous parameter 1>");
        Intrinsics.m151744j(navState2, "<anonymous parameter 2>");
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        m54904b(obj, (NavState) obj2, (NavState) obj3);
        return Unit.f175455a;
    }
}
