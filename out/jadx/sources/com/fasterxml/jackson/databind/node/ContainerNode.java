package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.databind.node.ContainerNode;

/* JADX INFO: loaded from: classes10.dex */
public abstract class ContainerNode<T extends ContainerNode<T>> extends BaseJsonNode implements JsonNodeCreator {

    /* JADX INFO: renamed from: b */
    protected final JsonNodeFactory f71125b;

    protected ContainerNode(JsonNodeFactory jsonNodeFactory) {
        this.f71125b = jsonNodeFactory;
    }

    /* JADX INFO: renamed from: D */
    public final NullNode m64880D() {
        return this.f71125b.m64891e();
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: g */
    public String mo63159g() {
        return "";
    }
}
