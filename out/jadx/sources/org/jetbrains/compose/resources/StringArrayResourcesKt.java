package org.jetbrains.compose.resources;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\u001a.\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b²\u0006\u0012\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\nX\u008a\u0084\u0002"}, m150671d2 = {"Lorg/jetbrains/compose/resources/StringArrayResource;", "resource", "Lorg/jetbrains/compose/resources/ResourceReader;", "resourceReader", "Lorg/jetbrains/compose/resources/ResourceEnvironment;", "environment", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lorg/jetbrains/compose/resources/StringArrayResource;Lorg/jetbrains/compose/resources/ResourceReader;Lorg/jetbrains/compose/resources/ResourceEnvironment;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "array", "library_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class StringArrayResourcesKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public static final Object m163703b(StringArrayResource stringArrayResource, ResourceReader resourceReader, ResourceEnvironment resourceEnvironment, Continuation continuation) {
        StringArrayResourcesKt$loadStringArray$1 stringArrayResourcesKt$loadStringArray$1;
        if (continuation instanceof StringArrayResourcesKt$loadStringArray$1) {
            stringArrayResourcesKt$loadStringArray$1 = (StringArrayResourcesKt$loadStringArray$1) continuation;
            int i3 = stringArrayResourcesKt$loadStringArray$1.f186159m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                stringArrayResourcesKt$loadStringArray$1.f186159m = i3 - Integer.MIN_VALUE;
            } else {
                stringArrayResourcesKt$loadStringArray$1 = new StringArrayResourcesKt$loadStringArray$1(continuation);
            }
        } else {
            stringArrayResourcesKt$loadStringArray$1 = new StringArrayResourcesKt$loadStringArray$1(continuation);
        }
        Object objM163725g = stringArrayResourcesKt$loadStringArray$1.f186158l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = stringArrayResourcesKt$loadStringArray$1.f186159m;
        if (i4 == 0) {
            ResultKt.m150695b(objM163725g);
            ResourceItem resourceItemM163675f = ResourceEnvironmentKt.m163675f(stringArrayResource, resourceEnvironment);
            stringArrayResourcesKt$loadStringArray$1.f186159m = 1;
            objM163725g = StringResourcesUtilsKt.m163725g(resourceItemM163675f, resourceReader, stringArrayResourcesKt$loadStringArray$1);
            if (objM163725g == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objM163725g);
        }
        Intrinsics.m151742h(objM163725g, "null cannot be cast to non-null type org.jetbrains.compose.resources.StringItem.Array");
        return ((StringItem.Array) objM163725g).getItems();
    }
}
