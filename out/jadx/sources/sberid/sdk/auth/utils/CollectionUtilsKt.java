package sberid.sdk.auth.utils;

import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0010\u001e\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\u001a\u001d\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a'\u0010\u0007\u001a\u0004\u0018\u00010\u0001*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/Collection;)Ljava/util/List;", "", C14170v8.h.f104159W, "a", "(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;", "SberIdSDK_release"}, m150672k = 2, m150673mv = {1, 4, 0})
public final class CollectionUtilsKt {
    /* JADX INFO: renamed from: a */
    public static final String m167411a(Map getToLowerCase, String key) {
        Intrinsics.m151744j(getToLowerCase, "$this$getToLowerCase");
        Intrinsics.m151744j(key, "key");
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.m151195f(getToLowerCase.size()));
        for (Map.Entry entry : getToLowerCase.entrySet()) {
            String str = (String) entry.getKey();
            Locale locale = Locale.getDefault();
            Intrinsics.m151743i(locale, "Locale.getDefault()");
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String lowerCase = str.toLowerCase(locale);
            Intrinsics.m151743i(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            linkedHashMap.put(lowerCase, entry.getValue());
        }
        Locale locale2 = Locale.getDefault();
        Intrinsics.m151743i(locale2, "Locale.getDefault()");
        String lowerCase2 = key.toLowerCase(locale2);
        Intrinsics.m151743i(lowerCase2, "(this as java.lang.String).toLowerCase(locale)");
        return (String) linkedHashMap.get(lowerCase2);
    }

    /* JADX INFO: renamed from: b */
    public static final List m167412b(Collection toLowerCase) {
        Intrinsics.m151744j(toLowerCase, "$this$toLowerCase");
        Collection<String> collection = toLowerCase;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(collection, 10));
        for (String str : collection) {
            Locale locale = Locale.getDefault();
            Intrinsics.m151743i(locale, "Locale.getDefault()");
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String lowerCase = str.toLowerCase(locale);
            Intrinsics.m151743i(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            arrayList.add(lowerCase);
        }
        return arrayList;
    }
}
