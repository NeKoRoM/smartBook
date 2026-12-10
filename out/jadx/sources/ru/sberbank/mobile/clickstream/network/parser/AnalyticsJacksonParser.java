package ru.sberbank.mobile.clickstream.network.parser;

import android.util.Log;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public class AnalyticsJacksonParser {

    /* JADX INFO: renamed from: a */
    private final ObjectMapper f188015a;

    public AnalyticsJacksonParser() {
        ObjectMapper objectMapper = new ObjectMapper();
        this.f188015a = objectMapper;
        objectMapper.m63218C(DeserializationFeature.READ_UNKNOWN_ENUM_VALUES_USING_DEFAULT_VALUE);
        ObjectMapper objectMapperM63240Y = objectMapper.m63236U(new JacksonAnnotationIntrospector()).m63260u(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false).m63261v(MapperFeature.AUTO_DETECT_CREATORS, false).m63261v(MapperFeature.AUTO_DETECT_FIELDS, false).m63261v(MapperFeature.AUTO_DETECT_GETTERS, false).m63261v(MapperFeature.AUTO_DETECT_IS_GETTERS, false).m63261v(MapperFeature.AUTO_DETECT_SETTERS, false).m63261v(MapperFeature.USE_GETTERS_AS_SETTERS, false).m63262w(SerializationFeature.FAIL_ON_EMPTY_BEANS, false).m63240Y(JsonInclude.Include.NON_NULL);
        PropertyAccessor propertyAccessor = PropertyAccessor.FIELD;
        JsonAutoDetect.Visibility visibility = JsonAutoDetect.Visibility.NONE;
        objectMapperM63240Y.m63241Z(propertyAccessor, visibility).m63241Z(PropertyAccessor.GETTER, visibility).m63241Z(PropertyAccessor.IS_GETTER, visibility);
    }

    /* JADX INFO: renamed from: a */
    public void m165875a(OutputStream outputStream, Object obj) {
        try {
            this.f188015a.m63243b0(outputStream, obj);
        } catch (IOException unused) {
            Log.e("JacksonParserAnalytics", "Can't serialize value");
        }
    }
}
