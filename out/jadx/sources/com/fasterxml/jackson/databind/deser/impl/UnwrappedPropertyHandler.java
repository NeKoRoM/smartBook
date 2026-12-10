package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.util.NameTransformer;
import com.fasterxml.jackson.databind.util.TokenBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class UnwrappedPropertyHandler {

    /* JADX INFO: renamed from: a */
    protected final List f70594a;

    public UnwrappedPropertyHandler() {
        this.f70594a = new ArrayList();
    }

    protected UnwrappedPropertyHandler(List list) {
        this.f70594a = list;
    }

    /* JADX INFO: renamed from: a */
    public void m64031a(SettableBeanProperty settableBeanProperty) {
        this.f70594a.add(settableBeanProperty);
    }

    /* JADX INFO: renamed from: b */
    public Object m64032b(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj, TokenBuffer tokenBuffer) {
        int size = this.f70594a.size();
        for (int i3 = 0; i3 < size; i3++) {
            SettableBeanProperty settableBeanProperty = (SettableBeanProperty) this.f70594a.get(i3);
            JsonParser jsonParserM65665p2 = tokenBuffer.m65665p2();
            jsonParserM65665p2.mo62019j1();
            settableBeanProperty.mo63775n(jsonParserM65665p2, deserializationContext, obj);
        }
        return obj;
    }

    /* JADX INFO: renamed from: c */
    public UnwrappedPropertyHandler m64033c(NameTransformer nameTransformer) {
        JsonDeserializer jsonDeserializerUnwrappingDeserializer;
        ArrayList arrayList = new ArrayList(this.f70594a.size());
        for (SettableBeanProperty settableBeanProperty : this.f70594a) {
            SettableBeanProperty settableBeanPropertyM63842N = settableBeanProperty.m63842N(nameTransformer.mo65605c(settableBeanProperty.getName()));
            JsonDeserializer jsonDeserializerMo63853x = settableBeanPropertyM63842N.mo63853x();
            if (jsonDeserializerMo63853x != null && (jsonDeserializerUnwrappingDeserializer = jsonDeserializerMo63853x.unwrappingDeserializer(nameTransformer)) != jsonDeserializerMo63853x) {
                settableBeanPropertyM63842N = settableBeanPropertyM63842N.mo63773O(jsonDeserializerUnwrappingDeserializer);
            }
            arrayList.add(settableBeanPropertyM63842N);
        }
        return new UnwrappedPropertyHandler(arrayList);
    }
}
