package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.json.C13474fc;

/* JADX INFO: loaded from: classes8.dex */
public class StackTraceElementDeserializer extends StdScalarDeserializer<StackTraceElement> {
    public StackTraceElementDeserializer() {
        super(StackTraceElement.class);
    }

    /* JADX INFO: renamed from: y0 */
    protected StackTraceElement m64218y0(DeserializationContext deserializationContext, String str, String str2, String str3, int i3, String str4, String str5, String str6) {
        return new StackTraceElement(str, str2, str3, i3);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
    public StackTraceElement deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws JsonMappingException {
        JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
        if (jsonTokenMo62014i != JsonToken.START_OBJECT) {
            if (jsonTokenMo62014i != JsonToken.START_ARRAY || !deserializationContext.m63081u0(DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS)) {
                return (StackTraceElement) deserializationContext.m63069j0(this.f70716b, jsonParser);
            }
            jsonParser.mo62019j1();
            StackTraceElement stackTraceElementDeserialize = deserialize(jsonParser, deserializationContext);
            if (jsonParser.mo62019j1() != JsonToken.END_ARRAY) {
                m64280t0(jsonParser, deserializationContext);
            }
            return stackTraceElementDeserialize;
        }
        String strMo62018j0 = null;
        String strMo62018j1 = null;
        String strMo62018j2 = null;
        String strMo62018j3 = "";
        String strMo62018j4 = strMo62018j3;
        String strMo62018j5 = strMo62018j4;
        int iMo61990J = -1;
        while (true) {
            JsonToken jsonTokenMo62022k1 = jsonParser.mo62022k1();
            if (jsonTokenMo62022k1 == JsonToken.END_OBJECT) {
                return m64218y0(deserializationContext, strMo62018j3, strMo62018j4, strMo62018j5, iMo61990J, strMo62018j0, strMo62018j1, strMo62018j2);
            }
            String strMo62011h = jsonParser.mo62011h();
            if ("className".equals(strMo62011h)) {
                strMo62018j3 = jsonParser.mo62018j0();
            } else if ("classLoaderName".equals(strMo62011h)) {
                strMo62018j2 = jsonParser.mo62018j0();
            } else if (C13474fc.c.f100190b.equals(strMo62011h)) {
                strMo62018j5 = jsonParser.mo62018j0();
            } else if ("lineNumber".equals(strMo62011h)) {
                iMo61990J = jsonTokenMo62022k1.m62069d() ? jsonParser.mo61990J() : m64242T(jsonParser, deserializationContext);
            } else if ("methodName".equals(strMo62011h)) {
                strMo62018j4 = jsonParser.mo62018j0();
            } else if (!"nativeMethod".equals(strMo62011h)) {
                if ("moduleName".equals(strMo62011h)) {
                    strMo62018j0 = jsonParser.mo62018j0();
                } else if ("moduleVersion".equals(strMo62011h)) {
                    strMo62018j1 = jsonParser.mo62018j0();
                } else if (!"declaringClass".equals(strMo62011h) && !"format".equals(strMo62011h)) {
                    mo63689v0(jsonParser, deserializationContext, this.f70716b, strMo62011h);
                }
            }
            jsonParser.mo61985B1();
        }
    }
}
