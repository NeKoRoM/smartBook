package org.jetbrains.compose.resources;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\u001a(\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0007\u0010\b\u001a+\u0010\f\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t\"\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001a,\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t\"\u00020\nH\u0086@¢\u0006\u0004\b\u000e\u0010\u000f\u001a6\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0015²\u0006\f\u0010\u0014\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\u0014\u001a\u00020\u00068\nX\u008a\u0084\u0002"}, m150671d2 = {"Lorg/jetbrains/compose/resources/StringResource;", "resource", "Lorg/jetbrains/compose/resources/ResourceReader;", "resourceReader", "Lorg/jetbrains/compose/resources/ResourceEnvironment;", "environment", "", "e", "(Lorg/jetbrains/compose/resources/StringResource;Lorg/jetbrains/compose/resources/ResourceReader;Lorg/jetbrains/compose/resources/ResourceEnvironment;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "", "formatArgs", "f", "(Lorg/jetbrains/compose/resources/StringResource;[Ljava/lang/Object;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "c", "(Lorg/jetbrains/compose/resources/StringResource;[Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "args", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lorg/jetbrains/compose/resources/StringResource;Ljava/util/List;Lorg/jetbrains/compose/resources/ResourceReader;Lorg/jetbrains/compose/resources/ResourceEnvironment;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "str", "library_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class StringResourcesKt {
    /* JADX INFO: renamed from: c */
    public static final Object m163710c(StringResource stringResource, Object[] objArr, Continuation continuation) {
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            arrayList.add(obj.toString());
        }
        return m163711d(stringResource, arrayList, ResourceReaderKt.m163687a(), ResourceEnvironmentKt.m163676g(), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public static final Object m163711d(StringResource stringResource, List list, ResourceReader resourceReader, ResourceEnvironment resourceEnvironment, Continuation continuation) {
        StringResourcesKt$loadString$2 stringResourcesKt$loadString$2;
        if (continuation instanceof StringResourcesKt$loadString$2) {
            stringResourcesKt$loadString$2 = (StringResourcesKt$loadString$2) continuation;
            int i3 = stringResourcesKt$loadString$2.f186173n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                stringResourcesKt$loadString$2.f186173n = i3 - Integer.MIN_VALUE;
            } else {
                stringResourcesKt$loadString$2 = new StringResourcesKt$loadString$2(continuation);
            }
        } else {
            stringResourcesKt$loadString$2 = new StringResourcesKt$loadString$2(continuation);
        }
        Object objM163712e = stringResourcesKt$loadString$2.f186172m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = stringResourcesKt$loadString$2.f186173n;
        if (i4 == 0) {
            ResultKt.m150695b(objM163712e);
            stringResourcesKt$loadString$2.f186171l = list;
            stringResourcesKt$loadString$2.f186173n = 1;
            objM163712e = m163712e(stringResource, resourceReader, resourceEnvironment, stringResourcesKt$loadString$2);
            if (objM163712e == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) stringResourcesKt$loadString$2.f186171l;
            ResultKt.m150695b(objM163712e);
        }
        return StringResourcesUtilsKt.m163726h((String) objM163712e, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public static final Object m163712e(StringResource stringResource, ResourceReader resourceReader, ResourceEnvironment resourceEnvironment, Continuation continuation) {
        StringResourcesKt$loadString$1 stringResourcesKt$loadString$1;
        if (continuation instanceof StringResourcesKt$loadString$1) {
            stringResourcesKt$loadString$1 = (StringResourcesKt$loadString$1) continuation;
            int i3 = stringResourcesKt$loadString$1.f186170m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                stringResourcesKt$loadString$1.f186170m = i3 - Integer.MIN_VALUE;
            } else {
                stringResourcesKt$loadString$1 = new StringResourcesKt$loadString$1(continuation);
            }
        } else {
            stringResourcesKt$loadString$1 = new StringResourcesKt$loadString$1(continuation);
        }
        Object objM163725g = stringResourcesKt$loadString$1.f186169l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = stringResourcesKt$loadString$1.f186170m;
        if (i4 == 0) {
            ResultKt.m150695b(objM163725g);
            ResourceItem resourceItemM163675f = ResourceEnvironmentKt.m163675f(stringResource, resourceEnvironment);
            stringResourcesKt$loadString$1.f186170m = 1;
            objM163725g = StringResourcesUtilsKt.m163725g(resourceItemM163675f, resourceReader, stringResourcesKt$loadString$1);
            if (objM163725g == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objM163725g);
        }
        Intrinsics.m151742h(objM163725g, "null cannot be cast to non-null type org.jetbrains.compose.resources.StringItem.Value");
        return ((StringItem.Value) objM163725g).getText();
    }

    /* JADX INFO: renamed from: f */
    public static final String m163713f(StringResource resource, Object[] formatArgs, Composer composer, int i3) {
        Intrinsics.m151744j(resource, "resource");
        Intrinsics.m151744j(formatArgs, "formatArgs");
        composer.mo14936q(-217376913);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-217376913, i3, -1, "org.jetbrains.compose.resources.stringResource (StringResources.kt:76)");
        }
        ResourceReader resourceReaderM163690a = ResourceReader_androidKt.m163690a(ResourceReaderKt.m163688b(), composer, 6);
        ArrayList arrayList = new ArrayList(formatArgs.length);
        for (Object obj : formatArgs) {
            arrayList.add(obj.toString());
        }
        String strM163714g = m163714g(ResourceState_blockingKt.m163701b(resource, arrayList, new Function0<String>() { // from class: org.jetbrains.compose.resources.StringResourcesKt$stringResource$str$5
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "";
            }
        }, new StringResourcesKt$stringResource$str$6(resource, arrayList, resourceReaderM163690a, null), composer, (i3 & 14) | 4544));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return strM163714g;
    }

    /* JADX INFO: renamed from: g */
    private static final String m163714g(State state) {
        return (String) state.getValue();
    }
}
