package kotlinx.serialization.json.internal;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.descriptors.StructureKind;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonNames;
import kotlinx.serialization.json.JsonNamingStrategy;
import kotlinx.serialization.json.JsonSchemaCacheKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u001a'\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003*\u00020\u00012\u0006\u0010\b\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\n\u001a)\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\r*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a#\u0010\u0011\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001d\u0010\u0013\u001a\u0004\u0018\u00010\u000b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a#\u0010\u0016\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001b\u0010\u0019\u001a\u00020\u0018*\u00020\u00012\u0006\u0010\b\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a#\u0010\u001b\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u001b\u0010\u0017\u001a-\u0010\u001d\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00042\b\b\u0002\u0010\u001c\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u001d\u0010\u001e\",\u0010$\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u001f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"&\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\r0\u001f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b&\u0010#¨\u0006("}, m150671d2 = {"Lkotlinx/serialization/descriptors/SerialDescriptor;", "Lkotlinx/serialization/json/Json;", "json", "", "", "", "c", "(Lkotlinx/serialization/descriptors/SerialDescriptor;Lkotlinx/serialization/json/Json;)Ljava/util/Map;", "descriptor", "f", "(Lkotlinx/serialization/json/Json;Lkotlinx/serialization/descriptors/SerialDescriptor;)Ljava/util/Map;", "Lkotlinx/serialization/json/JsonNamingStrategy;", "strategy", "", "o", "(Lkotlinx/serialization/descriptors/SerialDescriptor;Lkotlinx/serialization/json/Json;Lkotlinx/serialization/json/JsonNamingStrategy;)[Ljava/lang/String;", "index", "i", "(Lkotlinx/serialization/descriptors/SerialDescriptor;Lkotlinx/serialization/json/Json;I)Ljava/lang/String;", C13832nb.f102296q, "(Lkotlinx/serialization/descriptors/SerialDescriptor;Lkotlinx/serialization/json/Json;)Lkotlinx/serialization/json/JsonNamingStrategy;", "name", "m", "(Lkotlinx/serialization/descriptors/SerialDescriptor;Lkotlinx/serialization/json/Json;Ljava/lang/String;)I", "", "e", "(Lkotlinx/serialization/json/Json;Lkotlinx/serialization/descriptors/SerialDescriptor;)Z", "j", "suffix", CampaignEx.JSON_KEY_AD_K, "(Lkotlinx/serialization/descriptors/SerialDescriptor;Lkotlinx/serialization/json/Json;Ljava/lang/String;Ljava/lang/String;)I", "Lkotlinx/serialization/json/internal/DescriptorSchemaCache$Key;", "a", "Lkotlinx/serialization/json/internal/DescriptorSchemaCache$Key;", "h", "()Lkotlinx/serialization/json/internal/DescriptorSchemaCache$Key;", "JsonDeserializationNamesKey", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getJsonSerializationNamesKey", "JsonSerializationNamesKey", "kotlinx-serialization-json"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class JsonNamesMapKt {

    /* JADX INFO: renamed from: a */
    private static final DescriptorSchemaCache.Key f182949a = new DescriptorSchemaCache.Key();

    /* JADX INFO: renamed from: b */
    private static final DescriptorSchemaCache.Key f182950b = new DescriptorSchemaCache.Key();

    /* JADX INFO: renamed from: c */
    private static final Map m160648c(SerialDescriptor serialDescriptor, Json json) {
        String strMo160452a;
        String[] strArrNames;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean zM160650e = m160650e(json, serialDescriptor);
        JsonNamingStrategy jsonNamingStrategyM160659n = m160659n(serialDescriptor, json);
        int elementsCount = serialDescriptor.getElementsCount();
        for (int i3 = 0; i3 < elementsCount; i3++) {
            List listMo55172g = serialDescriptor.mo55172g(i3);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listMo55172g) {
                if (obj instanceof JsonNames) {
                    arrayList.add(obj);
                }
            }
            JsonNames jsonNames = (JsonNames) CollectionsKt.m151113a1(arrayList);
            if (jsonNames != null && (strArrNames = jsonNames.names()) != null) {
                for (String lowerCase : strArrNames) {
                    if (zM160650e) {
                        lowerCase = lowerCase.toLowerCase(Locale.ROOT);
                        Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
                    }
                    m160649d(linkedHashMap, serialDescriptor, lowerCase, i3);
                }
            }
            if (zM160650e) {
                strMo160452a = serialDescriptor.mo55171f(i3).toLowerCase(Locale.ROOT);
                Intrinsics.m151743i(strMo160452a, "toLowerCase(...)");
            } else {
                strMo160452a = jsonNamingStrategyM160659n != null ? jsonNamingStrategyM160659n.mo160452a(serialDescriptor, i3, serialDescriptor.mo55171f(i3)) : null;
            }
            if (strMo160452a != null) {
                m160649d(linkedHashMap, serialDescriptor, strMo160452a, i3);
            }
        }
        return linkedHashMap.isEmpty() ? MapsKt.m151206k() : linkedHashMap;
    }

    /* JADX INFO: renamed from: d */
    private static final void m160649d(Map map, SerialDescriptor serialDescriptor, String str, int i3) {
        String str2 = Intrinsics.m151739e(serialDescriptor.getKind(), SerialKind.ENUM.f182609a) ? "enum value" : "property";
        if (!map.containsKey(str)) {
            map.put(str, Integer.valueOf(i3));
            return;
        }
        throw new JsonException("The suggested name '" + str + "' for " + str2 + ' ' + serialDescriptor.mo55171f(i3) + " is already one of the names for " + str2 + ' ' + serialDescriptor.mo55171f(((Number) MapsKt.m151207l(map, str)).intValue()) + " in " + serialDescriptor);
    }

    /* JADX INFO: renamed from: e */
    private static final boolean m160650e(Json json, SerialDescriptor serialDescriptor) {
        return json.getConfiguration().getDecodeEnumsCaseInsensitive() && Intrinsics.m151739e(serialDescriptor.getKind(), SerialKind.ENUM.f182609a);
    }

    /* JADX INFO: renamed from: f */
    public static final Map m160651f(final Json json, final SerialDescriptor descriptor) {
        Intrinsics.m151744j(json, "<this>");
        Intrinsics.m151744j(descriptor, "descriptor");
        return (Map) JsonSchemaCacheKt.m160474a(json).m160618b(descriptor, f182949a, new Function0() { // from class: kotlinx.serialization.json.internal.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return JsonNamesMapKt.m160652g(descriptor, json);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final Map m160652g(SerialDescriptor descriptor, Json this_deserializationNamesMap) {
        Intrinsics.m151744j(descriptor, "$descriptor");
        Intrinsics.m151744j(this_deserializationNamesMap, "$this_deserializationNamesMap");
        return m160648c(descriptor, this_deserializationNamesMap);
    }

    /* JADX INFO: renamed from: h */
    public static final DescriptorSchemaCache.Key m160653h() {
        return f182949a;
    }

    /* JADX INFO: renamed from: i */
    public static final String m160654i(SerialDescriptor serialDescriptor, Json json, int i3) {
        Intrinsics.m151744j(serialDescriptor, "<this>");
        Intrinsics.m151744j(json, "json");
        JsonNamingStrategy jsonNamingStrategyM160659n = m160659n(serialDescriptor, json);
        return jsonNamingStrategyM160659n == null ? serialDescriptor.mo55171f(i3) : m160660o(serialDescriptor, json, jsonNamingStrategyM160659n)[i3];
    }

    /* JADX INFO: renamed from: j */
    public static final int m160655j(SerialDescriptor serialDescriptor, Json json, String name) {
        Intrinsics.m151744j(serialDescriptor, "<this>");
        Intrinsics.m151744j(json, "json");
        Intrinsics.m151744j(name, "name");
        if (m160650e(json, serialDescriptor)) {
            String lowerCase = name.toLowerCase(Locale.ROOT);
            Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
            return m160658m(serialDescriptor, json, lowerCase);
        }
        if (m160659n(serialDescriptor, json) != null) {
            return m160658m(serialDescriptor, json, name);
        }
        int iMo55168c = serialDescriptor.mo55168c(name);
        return (iMo55168c == -3 && json.getConfiguration().getUseAlternativeNames()) ? m160658m(serialDescriptor, json, name) : iMo55168c;
    }

    /* JADX INFO: renamed from: k */
    public static final int m160656k(SerialDescriptor serialDescriptor, Json json, String name, String suffix) {
        Intrinsics.m151744j(serialDescriptor, "<this>");
        Intrinsics.m151744j(json, "json");
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(suffix, "suffix");
        int iM160655j = m160655j(serialDescriptor, json, name);
        if (iM160655j != -3) {
            return iM160655j;
        }
        throw new SerializationException(serialDescriptor.getSerialName() + " does not contain element with name '" + name + '\'' + suffix);
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ int m160657l(SerialDescriptor serialDescriptor, Json json, String str, String str2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            str2 = "";
        }
        return m160656k(serialDescriptor, json, str, str2);
    }

    /* JADX INFO: renamed from: m */
    private static final int m160658m(SerialDescriptor serialDescriptor, Json json, String str) {
        Integer num = (Integer) m160651f(json, serialDescriptor).get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    /* JADX INFO: renamed from: n */
    public static final JsonNamingStrategy m160659n(SerialDescriptor serialDescriptor, Json json) {
        Intrinsics.m151744j(serialDescriptor, "<this>");
        Intrinsics.m151744j(json, "json");
        if (Intrinsics.m151739e(serialDescriptor.getKind(), StructureKind.CLASS.f182610a)) {
            return json.getConfiguration().getNamingStrategy();
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    public static final String[] m160660o(final SerialDescriptor serialDescriptor, Json json, final JsonNamingStrategy strategy) {
        Intrinsics.m151744j(serialDescriptor, "<this>");
        Intrinsics.m151744j(json, "json");
        Intrinsics.m151744j(strategy, "strategy");
        return (String[]) JsonSchemaCacheKt.m160474a(json).m160618b(serialDescriptor, f182950b, new Function0() { // from class: kotlinx.serialization.json.internal.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return JsonNamesMapKt.m160661p(serialDescriptor, strategy);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final String[] m160661p(SerialDescriptor this_serializationNamesIndices, JsonNamingStrategy strategy) {
        Intrinsics.m151744j(this_serializationNamesIndices, "$this_serializationNamesIndices");
        Intrinsics.m151744j(strategy, "$strategy");
        int elementsCount = this_serializationNamesIndices.getElementsCount();
        String[] strArr = new String[elementsCount];
        for (int i3 = 0; i3 < elementsCount; i3++) {
            strArr[i3] = strategy.mo160452a(this_serializationNamesIndices, i3, this_serializationNamesIndices.mo55171f(i3));
        }
        return strArr;
    }
}
