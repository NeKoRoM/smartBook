package com.google.gson;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class JsonArray extends JsonElement implements Iterable<JsonElement> {

    /* JADX INFO: renamed from: b */
    private final ArrayList f92664b = new ArrayList();

    /* JADX INFO: renamed from: p */
    private JsonElement m87116p() {
        int size = this.f92664b.size();
        if (size == 1) {
            return (JsonElement) this.f92664b.get(0);
        }
        throw new IllegalStateException("Array must have size 1, but has size " + size);
    }

    @Override // com.google.gson.JsonElement
    /* JADX INFO: renamed from: b */
    public int mo87117b() {
        return m87116p().mo87117b();
    }

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof JsonArray) && ((JsonArray) obj).f92664b.equals(this.f92664b));
    }

    @Override // com.google.gson.JsonElement
    /* JADX INFO: renamed from: g */
    public long mo87118g() {
        return m87116p().mo87118g();
    }

    @Override // com.google.gson.JsonElement
    /* JADX INFO: renamed from: h */
    public String mo87119h() {
        return m87116p().mo87119h();
    }

    public int hashCode() {
        return this.f92664b.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator<JsonElement> iterator() {
        return this.f92664b.iterator();
    }

    /* JADX INFO: renamed from: n */
    public void m87120n(JsonElement jsonElement) {
        if (jsonElement == null) {
            jsonElement = JsonNull.f92665b;
        }
        this.f92664b.add(jsonElement);
    }

    /* JADX INFO: renamed from: o */
    public JsonElement m87121o(int i3) {
        return (JsonElement) this.f92664b.get(i3);
    }

    public int size() {
        return this.f92664b.size();
    }
}
