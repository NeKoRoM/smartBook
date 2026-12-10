package kotlinx.serialization.json.internal;

import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.internal.JsonInternalDependenciesKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonNamingStrategy;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.JsonSchemaCacheKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0012\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020!2\u0006\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010,\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010/\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00060"}, m150671d2 = {"Lkotlinx/serialization/json/internal/JsonTreeDecoder;", "Lkotlinx/serialization/json/internal/AbstractJsonTreeDecoder;", "Lkotlinx/serialization/json/Json;", "json", "Lkotlinx/serialization/json/JsonObject;", "value", "", "polymorphicDiscriminator", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "polyDescriptor", "<init>", "(Lkotlinx/serialization/json/Json;Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "descriptor", "", "index", "tag", "", "G0", "(Lkotlinx/serialization/descriptors/SerialDescriptor;ILjava/lang/String;)Z", "F0", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", "w", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)I", "D", "()Z", "h0", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Ljava/lang/String;", "Lkotlinx/serialization/json/JsonElement;", "n0", "(Ljava/lang/String;)Lkotlinx/serialization/json/JsonElement;", "Lkotlinx/serialization/encoding/CompositeDecoder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/CompositeDecoder;", "", "c", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "g", "Lkotlinx/serialization/json/JsonObject;", "H0", "()Lkotlinx/serialization/json/JsonObject;", "h", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "i", "I", C14170v8.h.f104147L, "j", "Z", "forceNull", "kotlinx-serialization-json"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
class JsonTreeDecoder extends AbstractJsonTreeDecoder {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final JsonObject value;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final SerialDescriptor polyDescriptor;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private int position;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private boolean forceNull;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JsonTreeDecoder(Json json, JsonObject value, String str, SerialDescriptor serialDescriptor) {
        super(json, value, str, null);
        Intrinsics.m151744j(json, "json");
        Intrinsics.m151744j(value, "value");
        this.value = value;
        this.polyDescriptor = serialDescriptor;
    }

    public /* synthetic */ JsonTreeDecoder(Json json, JsonObject jsonObject, String str, SerialDescriptor serialDescriptor, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(json, jsonObject, (i3 & 4) != 0 ? null : str, (i3 & 8) != 0 ? null : serialDescriptor);
    }

    /* JADX INFO: renamed from: F0 */
    private final boolean m160682F0(SerialDescriptor descriptor, int index) {
        boolean z2 = (getJson().getConfiguration().getExplicitNulls() || descriptor.mo55174i(index) || !descriptor.mo55169d(index).mo55167b()) ? false : true;
        this.forceNull = z2;
        return z2;
    }

    /* JADX INFO: renamed from: G0 */
    private final boolean m160683G0(SerialDescriptor descriptor, int index, String tag) {
        Json json = getJson();
        boolean zMo55174i = descriptor.mo55174i(index);
        SerialDescriptor serialDescriptorMo55169d = descriptor.mo55169d(index);
        if (zMo55174i && !serialDescriptorMo55169d.mo55167b() && (mo160534n0(tag) instanceof JsonNull)) {
            return true;
        }
        if (Intrinsics.m151739e(serialDescriptorMo55169d.getKind(), SerialKind.ENUM.f182609a) && (!serialDescriptorMo55169d.mo55167b() || !(mo160534n0(tag) instanceof JsonNull))) {
            JsonElement jsonElementMo160534n0 = mo160534n0(tag);
            JsonPrimitive jsonPrimitive = jsonElementMo160534n0 instanceof JsonPrimitive ? (JsonPrimitive) jsonElementMo160534n0 : null;
            String strM160412f = jsonPrimitive != null ? JsonElementKt.m160412f(jsonPrimitive) : null;
            if (strM160412f != null) {
                int iM160655j = JsonNamesMapKt.m160655j(serialDescriptorMo55169d, json, strM160412f);
                boolean z2 = !json.getConfiguration().getExplicitNulls() && serialDescriptorMo55169d.mo55167b();
                if (iM160655j == -3 && (zMo55174i || z2)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeDecoder, kotlinx.serialization.internal.TaggedDecoder, kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: D */
    public boolean mo39139D() {
        return !this.forceNull && super.mo39139D();
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeDecoder
    /* JADX INFO: renamed from: H0, reason: from getter */
    public JsonObject getValue() {
        return this.value;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeDecoder, kotlinx.serialization.internal.TaggedDecoder, kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: b */
    public CompositeDecoder mo159961b(SerialDescriptor descriptor) {
        Intrinsics.m151744j(descriptor, "descriptor");
        if (descriptor != this.polyDescriptor) {
            return super.mo159961b(descriptor);
        }
        Json json = getJson();
        JsonElement jsonElementM160535o0 = m160535o0();
        String serialName = this.polyDescriptor.getSerialName();
        if (jsonElementM160535o0 instanceof JsonObject) {
            return new JsonTreeDecoder(json, (JsonObject) jsonElementM160535o0, getPolymorphicDiscriminator(), this.polyDescriptor);
        }
        throw JsonExceptionsKt.m160638f(-1, "Expected " + Reflection.m151767b(JsonObject.class).mo151714I() + ", but had " + Reflection.m151767b(jsonElementM160535o0.getClass()).mo151714I() + " as the serialized body of " + serialName + " at element: " + m160185k0(), jsonElementM160535o0.toString());
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeDecoder, kotlinx.serialization.internal.TaggedDecoder, kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: c */
    public void mo159962c(SerialDescriptor descriptor) {
        Set setL;
        Intrinsics.m151744j(descriptor, "descriptor");
        if (this.configuration.getIgnoreUnknownKeys() || (descriptor.getKind() instanceof PolymorphicKind)) {
            return;
        }
        JsonNamingStrategy jsonNamingStrategyM160659n = JsonNamesMapKt.m160659n(descriptor, getJson());
        if (jsonNamingStrategyM160659n == null && !this.configuration.getUseAlternativeNames()) {
            setL = JsonInternalDependenciesKt.m160142a(descriptor);
        } else if (jsonNamingStrategyM160659n != null) {
            setL = JsonNamesMapKt.m160651f(getJson(), descriptor).keySet();
        } else {
            Set setM160142a = JsonInternalDependenciesKt.m160142a(descriptor);
            Map map = (Map) JsonSchemaCacheKt.m160474a(getJson()).m160617a(descriptor, JsonNamesMapKt.m160653h());
            Set setKeySet = map != null ? map.keySet() : null;
            if (setKeySet == null) {
                setKeySet = SetsKt.m151242e();
            }
            setL = SetsKt.m151249l(setM160142a, setKeySet);
        }
        for (String str : getValue().keySet()) {
            if (!setL.contains(str) && !Intrinsics.m151739e(str, getPolymorphicDiscriminator())) {
                throw JsonExceptionsKt.m160639g(str, getValue().toString());
            }
        }
    }

    @Override // kotlinx.serialization.internal.NamedValueDecoder
    /* JADX INFO: renamed from: h0 */
    protected String mo160182h0(SerialDescriptor descriptor, int index) {
        Object next;
        Intrinsics.m151744j(descriptor, "descriptor");
        JsonNamingStrategy jsonNamingStrategyM160659n = JsonNamesMapKt.m160659n(descriptor, getJson());
        String strMo55171f = descriptor.mo55171f(index);
        if (jsonNamingStrategyM160659n == null && (!this.configuration.getUseAlternativeNames() || getValue().keySet().contains(strMo55171f))) {
            return strMo55171f;
        }
        Map mapM160651f = JsonNamesMapKt.m160651f(getJson(), descriptor);
        Iterator<T> it = getValue().keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Integer num = (Integer) mapM160651f.get((String) next);
            if (num != null && num.intValue() == index) {
                break;
            }
        }
        String str = (String) next;
        if (str != null) {
            return str;
        }
        String strMo160452a = jsonNamingStrategyM160659n != null ? jsonNamingStrategyM160659n.mo160452a(descriptor, index, strMo55171f) : null;
        return strMo160452a == null ? strMo55171f : strMo160452a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeDecoder
    /* JADX INFO: renamed from: n0 */
    public JsonElement mo160534n0(String tag) {
        Intrinsics.m151744j(tag, "tag");
        return (JsonElement) MapsKt.m151207l(getValue(), tag);
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: w */
    public int mo39144w(SerialDescriptor descriptor) {
        Intrinsics.m151744j(descriptor, "descriptor");
        while (this.position < descriptor.getElementsCount()) {
            int i3 = this.position;
            this.position = i3 + 1;
            String strMo160180b0 = mo160180b0(descriptor, i3);
            int i4 = this.position - 1;
            this.forceNull = false;
            if (getValue().containsKey(strMo160180b0) || m160682F0(descriptor, i4)) {
                if (!this.configuration.getCoerceInputValues() || !m160683G0(descriptor, i4, strMo160180b0)) {
                    return i4;
                }
            }
        }
        return -1;
    }
}
