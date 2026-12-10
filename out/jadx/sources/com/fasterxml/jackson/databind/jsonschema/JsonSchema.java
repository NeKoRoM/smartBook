package com.fasterxml.jackson.databind.jsonschema;

import com.fasterxml.jackson.databind.node.ObjectNode;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
public class JsonSchema {

    /* JADX INFO: renamed from: a */
    private final ObjectNode f71030a;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof JsonSchema)) {
            return false;
        }
        JsonSchema jsonSchema = (JsonSchema) obj;
        ObjectNode objectNode = this.f71030a;
        if (objectNode == null) {
            return jsonSchema.f71030a == null;
        }
        return objectNode.equals(jsonSchema.f71030a);
    }

    public int hashCode() {
        return this.f71030a.hashCode();
    }

    public String toString() {
        return this.f71030a.toString();
    }
}
