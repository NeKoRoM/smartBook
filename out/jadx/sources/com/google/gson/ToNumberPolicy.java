package com.google.gson;

import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.internal.NumberLimits;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.MalformedJsonException;
import java.io.IOException;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes3.dex */
public enum ToNumberPolicy implements ToNumberStrategy {
    DOUBLE { // from class: com.google.gson.ToNumberPolicy.1
        @Override // com.google.gson.ToNumberStrategy
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Double mo87148a(JsonReader jsonReader) {
            return Double.valueOf(jsonReader.mo87275t());
        }
    },
    LAZILY_PARSED_NUMBER { // from class: com.google.gson.ToNumberPolicy.2
        @Override // com.google.gson.ToNumberStrategy
        /* JADX INFO: renamed from: a */
        public Number mo87148a(JsonReader jsonReader) {
            return new LazilyParsedNumber(jsonReader.mo87266Q());
        }
    },
    LONG_OR_DOUBLE { // from class: com.google.gson.ToNumberPolicy.3
        /* JADX INFO: renamed from: b */
        private Number m87150b(String str, JsonReader jsonReader) throws MalformedJsonException {
            try {
                Double dValueOf = Double.valueOf(str);
                if (dValueOf.isInfinite() || dValueOf.isNaN()) {
                    if (!jsonReader.m87455p()) {
                        throw new MalformedJsonException("JSON forbids NaN and infinities: " + dValueOf + "; at path " + jsonReader.mo87272l());
                    }
                }
                return dValueOf;
            } catch (NumberFormatException e3) {
                throw new JsonParseException("Cannot parse " + str + "; at path " + jsonReader.mo87272l(), e3);
            }
        }

        @Override // com.google.gson.ToNumberStrategy
        /* JADX INFO: renamed from: a */
        public Number mo87148a(JsonReader jsonReader) throws IOException {
            String strMo87266Q = jsonReader.mo87266Q();
            if (strMo87266Q.indexOf(46) >= 0) {
                return m87150b(strMo87266Q, jsonReader);
            }
            try {
                return Long.valueOf(Long.parseLong(strMo87266Q));
            } catch (NumberFormatException unused) {
                return m87150b(strMo87266Q, jsonReader);
            }
        }
    },
    BIG_DECIMAL { // from class: com.google.gson.ToNumberPolicy.4
        @Override // com.google.gson.ToNumberStrategy
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public BigDecimal mo87148a(JsonReader jsonReader) throws IOException {
            String strMo87266Q = jsonReader.mo87266Q();
            try {
                return NumberLimits.m87217b(strMo87266Q);
            } catch (NumberFormatException e3) {
                throw new JsonParseException("Cannot parse " + strMo87266Q + "; at path " + jsonReader.mo87272l(), e3);
            }
        }
    }
}
