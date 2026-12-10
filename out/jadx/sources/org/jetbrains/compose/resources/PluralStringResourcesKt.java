package org.jetbrains.compose.resources;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.compose.resources.plural.PluralCategory;
import org.jetbrains.compose.resources.plural.PluralRuleList;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\u001a0\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\t\u0010\n\u001a>\u0010\r\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010²\u0006\f\u0010\u000f\u001a\u00020\b8\nX\u008a\u0084\u0002²\u0006\f\u0010\u000f\u001a\u00020\b8\nX\u008a\u0084\u0002"}, m150671d2 = {"Lorg/jetbrains/compose/resources/PluralStringResource;", "resource", "", "quantity", "Lorg/jetbrains/compose/resources/ResourceReader;", "resourceReader", "Lorg/jetbrains/compose/resources/ResourceEnvironment;", "environment", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lorg/jetbrains/compose/resources/PluralStringResource;ILorg/jetbrains/compose/resources/ResourceReader;Lorg/jetbrains/compose/resources/ResourceEnvironment;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "args", "c", "(Lorg/jetbrains/compose/resources/PluralStringResource;ILjava/util/List;Lorg/jetbrains/compose/resources/ResourceReader;Lorg/jetbrains/compose/resources/ResourceEnvironment;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pluralStr", "library_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class PluralStringResourcesKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public static final Object m163657c(PluralStringResource pluralStringResource, int i3, List list, ResourceReader resourceReader, ResourceEnvironment resourceEnvironment, Continuation continuation) {
        PluralStringResourcesKt$loadPluralString$2 pluralStringResourcesKt$loadPluralString$2;
        if (continuation instanceof PluralStringResourcesKt$loadPluralString$2) {
            pluralStringResourcesKt$loadPluralString$2 = (PluralStringResourcesKt$loadPluralString$2) continuation;
            int i4 = pluralStringResourcesKt$loadPluralString$2.f186113n;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                pluralStringResourcesKt$loadPluralString$2.f186113n = i4 - Integer.MIN_VALUE;
            } else {
                pluralStringResourcesKt$loadPluralString$2 = new PluralStringResourcesKt$loadPluralString$2(continuation);
            }
        } else {
            pluralStringResourcesKt$loadPluralString$2 = new PluralStringResourcesKt$loadPluralString$2(continuation);
        }
        Object objM163658d = pluralStringResourcesKt$loadPluralString$2.f186112m;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = pluralStringResourcesKt$loadPluralString$2.f186113n;
        if (i5 == 0) {
            ResultKt.m150695b(objM163658d);
            pluralStringResourcesKt$loadPluralString$2.f186111l = list;
            pluralStringResourcesKt$loadPluralString$2.f186113n = 1;
            objM163658d = m163658d(pluralStringResource, i3, resourceReader, resourceEnvironment, pluralStringResourcesKt$loadPluralString$2);
            if (objM163658d == objF) {
                return objF;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) pluralStringResourcesKt$loadPluralString$2.f186111l;
            ResultKt.m150695b(objM163658d);
        }
        return StringResourcesUtilsKt.m163726h((String) objM163658d, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public static final Object m163658d(PluralStringResource pluralStringResource, int i3, ResourceReader resourceReader, ResourceEnvironment resourceEnvironment, Continuation continuation) {
        PluralStringResourcesKt$loadPluralString$1 pluralStringResourcesKt$loadPluralString$1;
        PluralStringResource pluralStringResource2;
        int i4;
        StringItem.Plurals plurals;
        String str;
        if (continuation instanceof PluralStringResourcesKt$loadPluralString$1) {
            pluralStringResourcesKt$loadPluralString$1 = (PluralStringResourcesKt$loadPluralString$1) continuation;
            int i5 = pluralStringResourcesKt$loadPluralString$1.f186110p;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                pluralStringResourcesKt$loadPluralString$1.f186110p = i5 - Integer.MIN_VALUE;
            } else {
                pluralStringResourcesKt$loadPluralString$1 = new PluralStringResourcesKt$loadPluralString$1(continuation);
            }
        } else {
            pluralStringResourcesKt$loadPluralString$1 = new PluralStringResourcesKt$loadPluralString$1(continuation);
        }
        Object objM163725g = pluralStringResourcesKt$loadPluralString$1.f186109o;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = pluralStringResourcesKt$loadPluralString$1.f186110p;
        if (i6 != 0) {
            if (i6 == 1) {
                i3 = pluralStringResourcesKt$loadPluralString$1.f186108n;
                resourceEnvironment = (ResourceEnvironment) pluralStringResourcesKt$loadPluralString$1.f186107m;
                pluralStringResource = (PluralStringResource) pluralStringResourcesKt$loadPluralString$1.f186106l;
                ResultKt.m150695b(objM163725g);
            } else {
                if (i6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i4 = pluralStringResourcesKt$loadPluralString$1.f186108n;
                plurals = (StringItem.Plurals) pluralStringResourcesKt$loadPluralString$1.f186107m;
                pluralStringResource2 = (PluralStringResource) pluralStringResourcesKt$loadPluralString$1.f186106l;
                ResultKt.m150695b(objM163725g);
            }
            PluralCategory pluralCategoryM163763c = ((PluralRuleList) objM163725g).m163763c(i4);
            str = (String) plurals.getItems().get(pluralCategoryM163763c);
            if (str == null || (str = (String) plurals.getItems().get(PluralCategory.OTHER)) != null) {
                return str;
            }
            throw new IllegalStateException(("Quantity string ID=`" + pluralStringResource2.getCom.ironsource.v8.h.W java.lang.String() + "` does not have the pluralization " + pluralCategoryM163763c + " for quantity " + i4 + "!").toString());
        }
        ResultKt.m150695b(objM163725g);
        ResourceItem resourceItemM163675f = ResourceEnvironmentKt.m163675f(pluralStringResource, resourceEnvironment);
        pluralStringResourcesKt$loadPluralString$1.f186106l = pluralStringResource;
        pluralStringResourcesKt$loadPluralString$1.f186107m = resourceEnvironment;
        pluralStringResourcesKt$loadPluralString$1.f186108n = i3;
        pluralStringResourcesKt$loadPluralString$1.f186110p = 1;
        objM163725g = StringResourcesUtilsKt.m163725g(resourceItemM163675f, resourceReader, pluralStringResourcesKt$loadPluralString$1);
        if (objM163725g == objF) {
            return objF;
        }
        Intrinsics.m151742h(objM163725g, "null cannot be cast to non-null type org.jetbrains.compose.resources.StringItem.Plurals");
        StringItem.Plurals plurals2 = (StringItem.Plurals) objM163725g;
        PluralRuleList.Companion companion = PluralRuleList.INSTANCE;
        LanguageQualifier language = resourceEnvironment.getLanguage();
        RegionQualifier region = resourceEnvironment.getRegion();
        pluralStringResourcesKt$loadPluralString$1.f186106l = pluralStringResource;
        pluralStringResourcesKt$loadPluralString$1.f186107m = plurals2;
        pluralStringResourcesKt$loadPluralString$1.f186108n = i3;
        pluralStringResourcesKt$loadPluralString$1.f186110p = 2;
        objM163725g = companion.m163768e(language, region, pluralStringResourcesKt$loadPluralString$1);
        if (objM163725g == objF) {
            return objF;
        }
        pluralStringResource2 = pluralStringResource;
        i4 = i3;
        plurals = plurals2;
        PluralCategory pluralCategoryM163763c2 = ((PluralRuleList) objM163725g).m163763c(i4);
        str = (String) plurals.getItems().get(pluralCategoryM163763c2);
        if (str == null) {
        }
        return str;
    }
}
