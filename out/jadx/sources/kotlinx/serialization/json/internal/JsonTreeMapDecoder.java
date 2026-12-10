package kotlinx.serialization.json.internal;

import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\f0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010$\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010!¨\u0006%"}, m150671d2 = {"Lkotlinx/serialization/json/internal/JsonTreeMapDecoder;", "Lkotlinx/serialization/json/internal/JsonTreeDecoder;", "Lkotlinx/serialization/json/Json;", "json", "Lkotlinx/serialization/json/JsonObject;", "value", "<init>", "(Lkotlinx/serialization/json/Json;Lkotlinx/serialization/json/JsonObject;)V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "", "index", "", "h0", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Ljava/lang/String;", "w", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)I", "tag", "Lkotlinx/serialization/json/JsonElement;", "n0", "(Ljava/lang/String;)Lkotlinx/serialization/json/JsonElement;", "", "c", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)V", CampaignEx.JSON_KEY_AD_K, "Lkotlinx/serialization/json/JsonObject;", "H0", "()Lkotlinx/serialization/json/JsonObject;", "", "l", "Ljava/util/List;", "keys", "m", "I", "size", C13832nb.f102296q, C14170v8.h.f104147L, "kotlinx-serialization-json"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
final class JsonTreeMapDecoder extends JsonTreeDecoder {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final JsonObject value;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final List keys;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final int size;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private int position;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JsonTreeMapDecoder(Json json, JsonObject value) {
        super(json, value, null, null, 12, null);
        Intrinsics.m151744j(json, "json");
        Intrinsics.m151744j(value, "value");
        this.value = value;
        List listO1 = CollectionsKt.m151137o1(getValue().keySet());
        this.keys = listO1;
        this.size = listO1.size() * 2;
        this.position = -1;
    }

    @Override // kotlinx.serialization.json.internal.JsonTreeDecoder, kotlinx.serialization.json.internal.AbstractJsonTreeDecoder
    /* JADX INFO: renamed from: H0, reason: from getter and merged with bridge method [inline-methods] */
    public JsonObject getValue() {
        return this.value;
    }

    @Override // kotlinx.serialization.json.internal.JsonTreeDecoder, kotlinx.serialization.json.internal.AbstractJsonTreeDecoder, kotlinx.serialization.internal.TaggedDecoder, kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: c */
    public void mo159962c(SerialDescriptor descriptor) {
        Intrinsics.m151744j(descriptor, "descriptor");
    }

    @Override // kotlinx.serialization.json.internal.JsonTreeDecoder, kotlinx.serialization.internal.NamedValueDecoder
    /* JADX INFO: renamed from: h0 */
    protected String mo160182h0(SerialDescriptor descriptor, int index) {
        Intrinsics.m151744j(descriptor, "descriptor");
        return (String) this.keys.get(index / 2);
    }

    @Override // kotlinx.serialization.json.internal.JsonTreeDecoder, kotlinx.serialization.json.internal.AbstractJsonTreeDecoder
    /* JADX INFO: renamed from: n0 */
    protected JsonElement mo160534n0(String tag) {
        Intrinsics.m151744j(tag, "tag");
        return this.position % 2 == 0 ? JsonElementKt.m160409c(tag) : (JsonElement) MapsKt.m151207l(getValue(), tag);
    }

    @Override // kotlinx.serialization.json.internal.JsonTreeDecoder, kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: w */
    public int mo39144w(SerialDescriptor descriptor) {
        Intrinsics.m151744j(descriptor, "descriptor");
        int i3 = this.position;
        if (i3 >= this.size - 1) {
            return -1;
        }
        int i4 = i3 + 1;
        this.position = i4;
        return i4;
    }
}
