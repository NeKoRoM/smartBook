package com.yandex.android.util;

import androidx.collection.ArrayMap;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.internal.Assert;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a!\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a!\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000*\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/Map;)Ljava/lang/String;", "a", "(Ljava/lang/String;)Ljava/util/Map;", "beacon_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
@JvmName
@SourceDebugExtension
public final class SerializationUtils {
    /* JADX INFO: renamed from: a */
    public static final Map m119931a(String str) {
        if (str == null) {
            return MapsKt.m151206k();
        }
        List listN0 = StringsKt.m157994N0(str, new char[]{0}, false, 0, 6, null);
        if (listN0.isEmpty()) {
            Assert.m123222k("Incorrect serialization: empty map should be serialized into null value!");
            return MapsKt.m151206k();
        }
        ArrayMap arrayMap = new ArrayMap(listN0.size());
        int size = listN0.size();
        for (int i3 = 0; i3 < size; i3++) {
            List listN1 = StringsKt.m157994N0((CharSequence) listN0.get(i3), new char[]{'\t'}, false, 0, 6, null);
            if (listN1.size() == 1) {
                arrayMap.put(listN1.get(0), "");
            } else {
                arrayMap.put(listN1.get(0), listN1.get(1));
            }
        }
        return arrayMap;
    }

    /* JADX INFO: renamed from: b */
    public static final String m119932b(Map map) {
        Intrinsics.m151744j(map, "<this>");
        if (map.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            sb.append(str);
            sb.append('\t');
            sb.append(str2);
            sb.append((char) 0);
        }
        return sb.toString();
    }
}
