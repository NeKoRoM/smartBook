package com.arkivanov.decompose.router.pages;

import com.arkivanov.essenty.statekeeper.SerializableContainer;
import com.arkivanov.essenty.statekeeper.SerializableContainerKt;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.KSerializer;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0007\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000\"\b\b\u0001\u0010\u0003*\u00020\u0002\"\b\b\u0002\u0010\u0004*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m150671d2 = {"Lcom/arkivanov/decompose/GenericComponentContext;", "Ctx", "", "C", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/arkivanov/essenty/statekeeper/SerializableContainer;", "container", "Lcom/arkivanov/decompose/router/pages/Pages;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/arkivanov/essenty/statekeeper/SerializableContainer;)Lcom/arkivanov/decompose/router/pages/Pages;"}, m150672k = 3, m150673mv = {1, 9, 0})
final class ChildPagesFactoryKt$childPages$4 extends Lambda implements Function1<SerializableContainer, Pages<Object>> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ KSerializer f61590g;

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Pages invoke(SerializableContainer container) {
        Intrinsics.m151744j(container, "container");
        KSerializer kSerializer = this.f61590g;
        if (kSerializer == null) {
            return null;
        }
        SerializablePages serializablePages = (SerializablePages) SerializableContainerKt.m55186b(container, SerializablePages.INSTANCE.serializer(kSerializer));
        return new Pages(serializablePages.getItems(), serializablePages.getSelectedIndex());
    }
}
