package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.core.JsonFactory;

/* JADX INFO: loaded from: classes2.dex */
public class MappingJsonFactory extends JsonFactory {
    public MappingJsonFactory(ObjectMapper objectMapper) {
        super(objectMapper);
        if (objectMapper == null) {
            m61896z(new ObjectMapper(this));
        }
    }

    @Override // com.fasterxml.jackson.core.JsonFactory
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public final ObjectMapper mo61893w() {
        return (ObjectMapper) this.f69390h;
    }

    @Override // com.fasterxml.jackson.core.JsonFactory
    /* JADX INFO: renamed from: x */
    public String mo61894x() {
        return "JSON";
    }
}
