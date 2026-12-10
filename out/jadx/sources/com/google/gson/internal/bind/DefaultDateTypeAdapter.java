package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.JavaVersion;
import com.google.gson.internal.PreJava9DateFormatProvider;
import com.google.gson.internal.bind.util.ISO8601Utils;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes8.dex */
public final class DefaultDateTypeAdapter<T extends Date> extends TypeAdapter<T> {

    /* JADX INFO: renamed from: c */
    public static final TypeAdapterFactory f92778c = new TypeAdapterFactory() { // from class: com.google.gson.internal.bind.DefaultDateTypeAdapter.1
        @Override // com.google.gson.TypeAdapterFactory
        /* JADX INFO: renamed from: a */
        public TypeAdapter mo87154a(Gson gson, TypeToken typeToken) {
            if (typeToken.m87431c() != Date.class) {
                return null;
            }
            int i3 = 2;
            return new DefaultDateTypeAdapter(DateType.f92781b, i3, i3);
        }

        public String toString() {
            return "DefaultDateTypeAdapter#DEFAULT_STYLE_FACTORY";
        }
    };

    /* JADX INFO: renamed from: a */
    private final DateType f92779a;

    /* JADX INFO: renamed from: b */
    private final List f92780b;

    /* JADX INFO: loaded from: classes5.dex */
    public static abstract class DateType<T extends Date> {

        /* JADX INFO: renamed from: b */
        public static final DateType f92781b = new DateType<Date>(Date.class) { // from class: com.google.gson.internal.bind.DefaultDateTypeAdapter.DateType.1
            @Override // com.google.gson.internal.bind.DefaultDateTypeAdapter.DateType
            /* JADX INFO: renamed from: d */
            protected Date mo87249d(Date date) {
                return date;
            }
        };

        /* JADX INFO: renamed from: a */
        private final Class f92782a;

        protected DateType(Class cls) {
            this.f92782a = cls;
        }

        /* JADX INFO: renamed from: c */
        private TypeAdapterFactory m87246c(DefaultDateTypeAdapter defaultDateTypeAdapter) {
            return TypeAdapters.m87329b(this.f92782a, defaultDateTypeAdapter);
        }

        /* JADX INFO: renamed from: a */
        public final TypeAdapterFactory m87247a(int i3, int i4) {
            return m87246c(new DefaultDateTypeAdapter(this, i3, i4));
        }

        /* JADX INFO: renamed from: b */
        public final TypeAdapterFactory m87248b(String str) {
            return m87246c(new DefaultDateTypeAdapter(this, str));
        }

        /* JADX INFO: renamed from: d */
        protected abstract Date mo87249d(Date date);
    }

    private DefaultDateTypeAdapter(DateType dateType, int i3, int i4) {
        ArrayList arrayList = new ArrayList();
        this.f92780b = arrayList;
        Objects.requireNonNull(dateType);
        this.f92779a = dateType;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(i3, i4, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(i3, i4));
        }
        if (JavaVersion.m87195c()) {
            arrayList.add(PreJava9DateFormatProvider.m87221c(i3, i4));
        }
    }

    private DefaultDateTypeAdapter(DateType dateType, String str) {
        ArrayList arrayList = new ArrayList();
        this.f92780b = arrayList;
        Objects.requireNonNull(dateType);
        this.f92779a = dateType;
        Locale locale = Locale.US;
        arrayList.add(new SimpleDateFormat(str, locale));
        if (Locale.getDefault().equals(locale)) {
            return;
        }
        arrayList.add(new SimpleDateFormat(str));
    }

    /* JADX INFO: renamed from: e */
    private Date m87243e(JsonReader jsonReader) throws IOException {
        String strMo87266Q = jsonReader.mo87266Q();
        synchronized (this.f92780b) {
            try {
                for (DateFormat dateFormat : this.f92780b) {
                    TimeZone timeZone = dateFormat.getTimeZone();
                    try {
                        try {
                            Date date = dateFormat.parse(strMo87266Q);
                            dateFormat.setTimeZone(timeZone);
                            return date;
                        } catch (Throwable th) {
                            dateFormat.setTimeZone(timeZone);
                            throw th;
                        }
                    } catch (ParseException unused) {
                        dateFormat.setTimeZone(timeZone);
                    }
                }
                try {
                    return ISO8601Utils.m87396c(strMo87266Q, new ParsePosition(0));
                } catch (ParseException e3) {
                    throw new JsonSyntaxException("Failed parsing '" + strMo87266Q + "' as Date; at path " + jsonReader.mo87272l(), e3);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Date mo87095b(JsonReader jsonReader) throws IOException {
        if (jsonReader.mo87267Y() == JsonToken.NULL) {
            jsonReader.mo87264J();
            return null;
        }
        return this.f92779a.mo87249d(m87243e(jsonReader));
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void mo87096d(JsonWriter jsonWriter, Date date) throws IOException {
        String str;
        if (date == null) {
            jsonWriter.mo87294q();
            return;
        }
        DateFormat dateFormat = (DateFormat) this.f92780b.get(0);
        synchronized (this.f92780b) {
            str = dateFormat.format(date);
        }
        jsonWriter.mo87286b0(str);
    }

    public String toString() {
        DateFormat dateFormat = (DateFormat) this.f92780b.get(0);
        if (dateFormat instanceof SimpleDateFormat) {
            return "DefaultDateTypeAdapter(" + ((SimpleDateFormat) dateFormat).toPattern() + ')';
        }
        return "DefaultDateTypeAdapter(" + dateFormat.getClass().getSimpleName() + ')';
    }
}
