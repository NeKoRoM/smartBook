package com.arkivanov.decompose.router.children;

import com.arkivanov.essenty.statekeeper.SerializableContainer;
import com.arkivanov.essenty.statekeeper.SerializableContainerKt;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.KSerializer;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000\"\b\b\u0001\u0010\u0003*\u00020\u0002\"\b\b\u0002\u0010\u0004*\u00020\u0002\"\b\b\u0003\u0010\u0005*\u00020\u0002\"\u000e\b\u0004\u0010\u0007*\b\u0012\u0004\u0012\u00028\u00010\u0006\"\b\b\u0005\u0010\b*\u00020\u00022\u0015\u0010\u000b\u001a\u00118\u0004¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000bH\n¢\u0006\u0004\b\r\u0010\u000e"}, m150671d2 = {"Lcom/arkivanov/decompose/GenericComponentContext;", "Ctx", "", "C", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "E", "Lcom/arkivanov/decompose/router/children/NavState;", "N", "S", "Lkotlin/ParameterName;", "name", "state", "Lcom/arkivanov/essenty/statekeeper/SerializableContainer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/arkivanov/decompose/router/children/NavState;)Lcom/arkivanov/essenty/statekeeper/SerializableContainer;"}, m150672k = 3, m150673mv = {1, 9, 0})
final class ChildrenFactoryKt$children$4 extends Lambda implements Function1<NavState<Object>, SerializableContainer> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ KSerializer f61534g;

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final SerializableContainer invoke(NavState state) {
        Intrinsics.m151744j(state, "state");
        KSerializer kSerializer = this.f61534g;
        if (kSerializer != null) {
            return SerializableContainerKt.m55185a(state, kSerializer);
        }
        return null;
    }
}
