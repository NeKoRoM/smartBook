package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;

/* JADX INFO: loaded from: classes11.dex */
public class NullifyingDeserializer extends StdDeserializer<Object> {

    /* JADX INFO: renamed from: g */
    public static final NullifyingDeserializer f70671g = new NullifyingDeserializer();

    public NullifyingDeserializer() {
        super(Object.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
        if (!jsonParser.mo61993L0(JsonToken.FIELD_NAME)) {
            jsonParser.mo61985B1();
            return null;
        }
        while (true) {
            JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
            if (jsonTokenMo62019j1 == null || jsonTokenMo62019j1 == JsonToken.END_OBJECT) {
                return null;
            }
            jsonParser.mo61985B1();
        }
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public Object deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, TypeDeserializer typeDeserializer) {
        int iMo62017j = jsonParser.mo62017j();
        if (iMo62017j == 1 || iMo62017j == 3 || iMo62017j == 5) {
            return typeDeserializer.mo64782c(jsonParser, deserializationContext);
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Boolean supportsUpdate(DeserializationConfig deserializationConfig) {
        return Boolean.FALSE;
    }
}
