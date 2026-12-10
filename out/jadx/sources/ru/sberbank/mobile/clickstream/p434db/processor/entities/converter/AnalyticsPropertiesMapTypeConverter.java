package ru.sberbank.mobile.clickstream.p434db.processor.entities.converter;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import ru.sberbank.mobile.clickstream.utils.CollectionUtils;
import ru.sberbank.mobile.clickstream.utils.StringUtils;

/* JADX INFO: loaded from: classes13.dex */
public class AnalyticsPropertiesMapTypeConverter {
    /* JADX INFO: renamed from: a */
    private static String m165746a(String str, String str2) {
        String str3;
        if (str2 == null) {
            str2 = "null";
            str3 = "\"%s\":%s";
        } else {
            str3 = "\"%s\":\"%s\"";
        }
        return String.format(str3, str, str2);
    }

    /* JADX INFO: renamed from: b */
    public String m165747b(SortedMap sortedMap) {
        if (CollectionUtils.m165878b(sortedMap)) {
            return JsonUtils.EMPTY_JSON;
        }
        StringBuilder sb = new StringBuilder("{");
        String str = "";
        for (Map.Entry entry : sortedMap.entrySet()) {
            if (StringUtils.m165888c((CharSequence) entry.getKey())) {
                sb.append(str);
                sb.append(m165746a((String) entry.getKey(), (String) entry.getValue()));
                str = io.appmetrica.analytics.coreutils.internal.StringUtils.COMMA;
            }
        }
        sb.append("}");
        return sb.toString();
    }

    /* JADX INFO: renamed from: c */
    public SortedMap m165748c(String str) {
        if (StringUtils.m165886a(str)) {
            return new TreeMap();
        }
        try {
            return (SortedMap) new ObjectMapper().m63229N(str, new TypeReference<TreeMap<String, String>>() { // from class: ru.sberbank.mobile.clickstream.db.processor.entities.converter.AnalyticsPropertiesMapTypeConverter.1
            });
        } catch (IOException unused) {
            return new TreeMap();
        }
    }
}
