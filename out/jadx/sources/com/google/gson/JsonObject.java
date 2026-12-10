package com.google.gson;

import com.google.gson.internal.LinkedTreeMap;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class JsonObject extends JsonElement {

    /* JADX INFO: renamed from: b */
    private final LinkedTreeMap f92666b = new LinkedTreeMap(false);

    public Set entrySet() {
        return this.f92666b.entrySet();
    }

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof JsonObject) && ((JsonObject) obj).f92666b.equals(this.f92666b));
    }

    public int hashCode() {
        return this.f92666b.hashCode();
    }

    /* JADX INFO: renamed from: n */
    public void m87130n(String str, JsonElement jsonElement) {
        LinkedTreeMap linkedTreeMap = this.f92666b;
        if (jsonElement == null) {
            jsonElement = JsonNull.f92665b;
        }
        linkedTreeMap.put(str, jsonElement);
    }

    /* JADX INFO: renamed from: o */
    public JsonElement m87131o(String str) {
        return (JsonElement) this.f92666b.get(str);
    }

    /* JADX INFO: renamed from: p */
    public boolean m87132p(String str) {
        return this.f92666b.containsKey(str);
    }
}
