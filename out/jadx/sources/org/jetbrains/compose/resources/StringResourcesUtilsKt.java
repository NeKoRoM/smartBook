package org.jetbrains.compose.resources;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.services.UnityAdsConstants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p400io.encoding.Base64;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.compose.resources.plural.PluralCategory;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00000\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a \u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0080@¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\r\u001a\u00020\f*\u00020\u0000H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u0000H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\"\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017\" \u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\t0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m150671d2 = {"", "", "args", "h", "(Ljava/lang/String;Ljava/util/List;)Ljava/lang/String;", "Lorg/jetbrains/compose/resources/ResourceItem;", "resourceItem", "Lorg/jetbrains/compose/resources/ResourceReader;", "resourceReader", "Lorg/jetbrains/compose/resources/StringItem;", "g", "(Lorg/jetbrains/compose/resources/ResourceItem;Lorg/jetbrains/compose/resources/ResourceReader;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lorg/jetbrains/compose/resources/StringItem$Value;", "f", "(Ljava/lang/String;)Lorg/jetbrains/compose/resources/StringItem$Value;", "Lorg/jetbrains/compose/resources/StringItem$Array;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;)Lorg/jetbrains/compose/resources/StringItem$Array;", "Lorg/jetbrains/compose/resources/StringItem$Plurals;", "e", "(Ljava/lang/String;)Lorg/jetbrains/compose/resources/StringItem$Plurals;", "Lkotlin/text/Regex;", "a", "Lkotlin/text/Regex;", "SimpleStringFormatRegex", "Lorg/jetbrains/compose/resources/AsyncCache;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lorg/jetbrains/compose/resources/AsyncCache;", "stringItemsCache", "library_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class StringResourcesUtilsKt {

    /* JADX INFO: renamed from: a */
    private static final Regex f186185a = new Regex("%(\\d)\\$[ds]");

    /* JADX INFO: renamed from: b */
    private static final AsyncCache f186186b = new AsyncCache();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final StringItem.Array m163722d(String str) {
        List listO0 = StringsKt.m157995O0(str, new String[]{StringUtils.COMMA}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listO0, 10));
        Iterator it = listO0.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.m157977w(Base64.m151527h(Base64.INSTANCE, (String) it.next(), 0, 0, 6, null)));
        }
        return new StringItem.Array(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final StringItem.Plurals m163723e(String str) {
        List<String> listO0 = StringsKt.m157995O0(str, new String[]{StringUtils.COMMA}, false, 0, 6, null);
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(CollectionsKt.m151055y(listO0, 10)), 16));
        for (String str2 : listO0) {
            String strH1 = StringsKt.m158030h1(str2, ':', null, 2, null);
            String strZ0 = StringsKt.m158014Z0(str2, ':', null, 2, null);
            PluralCategory pluralCategoryM163734a = PluralCategory.INSTANCE.m163734a(strH1);
            Intrinsics.m151741g(pluralCategoryM163734a);
            Pair pairM150704a = TuplesKt.m150704a(pluralCategoryM163734a, StringsKt.m157977w(Base64.m151527h(Base64.INSTANCE, strZ0, 0, 0, 6, null)));
            linkedHashMap.put(pairM150704a.m150681e(), pairM150704a.m150682f());
        }
        return new StringItem.Plurals(linkedHashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final StringItem.Value m163724f(String str) {
        return new StringItem.Value(StringsKt.m157977w(Base64.m151527h(Base64.INSTANCE, str, 0, 0, 6, null)));
    }

    /* JADX INFO: renamed from: g */
    public static final Object m163725g(ResourceItem resourceItem, ResourceReader resourceReader, Continuation continuation) {
        return f186186b.m163617c(resourceItem.getPath() + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + resourceItem.getOffset() + "-" + resourceItem.getSize(), new StringResourcesUtilsKt$getStringItem$2(resourceReader, resourceItem, null), continuation);
    }

    /* JADX INFO: renamed from: h */
    public static final String m163726h(String str, final List args) {
        Intrinsics.m151744j(str, "<this>");
        Intrinsics.m151744j(args, "args");
        return f186185a.m157913k(str, new Function1<MatchResult, CharSequence>() { // from class: org.jetbrains.compose.resources.StringResourcesUtilsKt$replaceWithArgs$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(MatchResult matchResult) {
                Intrinsics.m151744j(matchResult, "matchResult");
                return (CharSequence) args.get(Integer.parseInt((String) matchResult.mo157892c().get(1)) - 1);
            }
        });
    }
}
