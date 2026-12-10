package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.util.VersionUtil;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.cfg.CoercionAction;
import com.fasterxml.jackson.databind.cfg.CoercionInputShape;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import com.fasterxml.jackson.databind.exc.MismatchedInputException;
import com.fasterxml.jackson.databind.type.LogicalType;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.json.C14170v8;
import java.io.File;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.Currency;
import java.util.IllformedLocaleException;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes12.dex */
public abstract class FromStringDeserializer<T> extends StdScalarDeserializer<T> {

    /* JADX INFO: loaded from: classes13.dex */
    public static class Std extends FromStringDeserializer<Object> {

        /* JADX INFO: renamed from: g */
        protected final int f70646g;

        protected Std(Class cls, int i3) {
            super(cls);
            this.f70646g = i3;
        }

        /* JADX INFO: renamed from: G0 */
        private Locale m64121G0(String str, int i3, String str2, String str3, int i4) {
            String strSubstring = "";
            if (i4 > 0 && i4 > i3) {
                try {
                    strSubstring = str.substring(i3 + 1, i4);
                } catch (IllformedLocaleException unused) {
                    return new Locale(str2, str3, "");
                }
            }
            String strSubstring2 = str.substring(i4 + 2);
            if (strSubstring2.indexOf(95) < 0 && strSubstring2.indexOf(45) < 0) {
                return new Locale.Builder().setLanguage(str2).setRegion(str3).setVariant(strSubstring).setScript(strSubstring2).build();
            }
            if (strSubstring2.indexOf(95) < 0) {
                return new Locale.Builder().setLanguage(str2).setRegion(str3).setVariant(strSubstring).setExtension(strSubstring2.charAt(0), strSubstring2.substring(strSubstring2.indexOf(45) + 1)).build();
            }
            int iIndexOf = strSubstring2.indexOf(95);
            return new Locale.Builder().setLanguage(str2).setRegion(str3).setVariant(strSubstring).setScript(strSubstring2.substring(0, iIndexOf)).setExtension(strSubstring2.charAt(iIndexOf + 1), strSubstring2.substring(iIndexOf + 3)).build();
        }

        /* JADX INFO: renamed from: H0 */
        private Locale m64122H0(String str, DeserializationContext deserializationContext) {
            int iM64123I0 = m64123I0(str);
            if (iM64123I0 < 0) {
                return new Locale(str);
            }
            String strSubstring = str.substring(0, iM64123I0);
            String strSubstring2 = str.substring(iM64123I0 + 1);
            int iM64123I1 = m64123I0(strSubstring2);
            if (iM64123I1 < 0) {
                return new Locale(strSubstring, strSubstring2);
            }
            String strSubstring3 = strSubstring2.substring(0, iM64123I1);
            int iIndexOf = strSubstring2.indexOf("_#");
            return iIndexOf < 0 ? new Locale(strSubstring, strSubstring3, strSubstring2.substring(iM64123I1 + 1)) : m64121G0(strSubstring2, iM64123I1, strSubstring, strSubstring3, iIndexOf);
        }

        @Override // com.fasterxml.jackson.databind.deser.std.FromStringDeserializer
        /* JADX INFO: renamed from: B0 */
        protected Object mo64116B0(DeserializationContext deserializationContext) {
            return getEmptyValue(deserializationContext);
        }

        @Override // com.fasterxml.jackson.databind.deser.std.FromStringDeserializer
        /* JADX INFO: renamed from: D0 */
        protected boolean mo64118D0() {
            return this.f70646g != 7;
        }

        /* JADX INFO: renamed from: I0 */
        protected int m64123I0(String str) {
            int length = str.length();
            for (int i3 = 0; i3 < length; i3++) {
                char cCharAt = str.charAt(i3);
                if (cCharAt == '_' || cCharAt == '-') {
                    return i3;
                }
            }
            return -1;
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        public Object getEmptyValue(DeserializationContext deserializationContext) {
            int i3 = this.f70646g;
            if (i3 != 3) {
                return i3 != 8 ? super.getEmptyValue(deserializationContext) : Locale.ROOT;
            }
            return URI.create("");
        }

        @Override // com.fasterxml.jackson.databind.deser.std.FromStringDeserializer
        /* JADX INFO: renamed from: y0 */
        protected Object mo64119y0(String str, DeserializationContext deserializationContext) throws InvalidFormatException {
            switch (this.f70646g) {
                case 1:
                    return new File(str);
                case 2:
                    return new URL(str);
                case 3:
                    return URI.create(str);
                case 4:
                    try {
                        return deserializationContext.m63023G(str);
                    } catch (Exception e3) {
                        return deserializationContext.m63062b0(this.f70716b, str, ClassUtil.m65487F(e3));
                    }
                case 5:
                    return deserializationContext.mo62983n().m65419C(str);
                case 6:
                    return Currency.getInstance(str);
                case 7:
                    return Pattern.compile(str);
                case 8:
                    return m64122H0(str, deserializationContext);
                case 9:
                    return Charset.forName(str);
                case 10:
                    return TimeZone.getTimeZone(str);
                case 11:
                    return InetAddress.getByName(str);
                case 12:
                    if (str.startsWith(C14170v8.i.f104246d)) {
                        int iLastIndexOf = str.lastIndexOf(93);
                        if (iLastIndexOf == -1) {
                            throw new InvalidFormatException(deserializationContext.m63059Y(), "Bracketed IPv6 address must contain closing bracket", str, InetSocketAddress.class);
                        }
                        int iIndexOf = str.indexOf(58, iLastIndexOf);
                        return new InetSocketAddress(str.substring(0, iLastIndexOf + 1), iIndexOf > -1 ? Integer.parseInt(str.substring(iIndexOf + 1)) : 0);
                    }
                    int iIndexOf2 = str.indexOf(58);
                    if (iIndexOf2 >= 0) {
                        int i3 = iIndexOf2 + 1;
                        if (str.indexOf(58, i3) < 0) {
                            return new InetSocketAddress(str.substring(0, iIndexOf2), Integer.parseInt(str.substring(i3)));
                        }
                    }
                    return new InetSocketAddress(str, 0);
                default:
                    VersionUtil.m62855c();
                    return null;
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static class StringBufferDeserializer extends FromStringDeserializer<Object> {
        public StringBufferDeserializer() {
            super(StringBuffer.class);
        }

        @Override // com.fasterxml.jackson.databind.deser.std.FromStringDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
        public Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
            String strMo61987F0 = jsonParser.mo61987F0();
            return strMo61987F0 != null ? mo64119y0(strMo61987F0, deserializationContext) : super.deserialize(jsonParser, deserializationContext);
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        public Object getEmptyValue(DeserializationContext deserializationContext) {
            return new StringBuffer();
        }

        @Override // com.fasterxml.jackson.databind.deser.std.FromStringDeserializer, com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
        public LogicalType logicalType() {
            return LogicalType.Textual;
        }

        @Override // com.fasterxml.jackson.databind.deser.std.FromStringDeserializer
        /* JADX INFO: renamed from: y0 */
        protected Object mo64119y0(String str, DeserializationContext deserializationContext) {
            return new StringBuffer(str);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static class StringBuilderDeserializer extends FromStringDeserializer<Object> {
        public StringBuilderDeserializer() {
            super(StringBuilder.class);
        }

        @Override // com.fasterxml.jackson.databind.deser.std.FromStringDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
        public Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
            String strMo61987F0 = jsonParser.mo61987F0();
            return strMo61987F0 != null ? mo64119y0(strMo61987F0, deserializationContext) : super.deserialize(jsonParser, deserializationContext);
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        public Object getEmptyValue(DeserializationContext deserializationContext) {
            return new StringBuilder();
        }

        @Override // com.fasterxml.jackson.databind.deser.std.FromStringDeserializer, com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
        public LogicalType logicalType() {
            return LogicalType.Textual;
        }

        @Override // com.fasterxml.jackson.databind.deser.std.FromStringDeserializer
        /* JADX INFO: renamed from: y0 */
        protected Object mo64119y0(String str, DeserializationContext deserializationContext) {
            return new StringBuilder(str);
        }
    }

    protected FromStringDeserializer(Class cls) {
        super(cls);
    }

    /* JADX INFO: renamed from: E0 */
    public static FromStringDeserializer m64113E0(Class cls) {
        int i3;
        if (cls == File.class) {
            i3 = 1;
        } else if (cls == URL.class) {
            i3 = 2;
        } else if (cls == URI.class) {
            i3 = 3;
        } else if (cls == Class.class) {
            i3 = 4;
        } else if (cls == JavaType.class) {
            i3 = 5;
        } else if (cls == Currency.class) {
            i3 = 6;
        } else if (cls == Pattern.class) {
            i3 = 7;
        } else if (cls == Locale.class) {
            i3 = 8;
        } else if (cls == Charset.class) {
            i3 = 9;
        } else if (cls == TimeZone.class) {
            i3 = 10;
        } else if (cls == InetAddress.class) {
            i3 = 11;
        } else {
            if (cls != InetSocketAddress.class) {
                if (cls == StringBuilder.class) {
                    return new StringBuilderDeserializer();
                }
                if (cls == StringBuffer.class) {
                    return new StringBufferDeserializer();
                }
                return null;
            }
            i3 = 12;
        }
        return new Std(cls, i3);
    }

    /* JADX INFO: renamed from: F0 */
    public static Class[] m64114F0() {
        return new Class[]{File.class, URL.class, URI.class, Class.class, JavaType.class, Currency.class, Pattern.class, Locale.class, Charset.class, TimeZone.class, InetAddress.class, InetSocketAddress.class, StringBuilder.class, StringBuffer.class};
    }

    /* JADX INFO: renamed from: A0 */
    protected Object m64115A0(DeserializationContext deserializationContext) throws MismatchedInputException {
        CoercionAction coercionActionM63025H = deserializationContext.m63025H(logicalType(), this.f70716b, CoercionInputShape.EmptyString);
        if (coercionActionM63025H == CoercionAction.Fail) {
            deserializationContext.m63028I0(this, "Cannot coerce empty String (\"\") to %s (but could if enabling coercion using `CoercionConfig`)", m64272o());
        }
        if (coercionActionM63025H == CoercionAction.AsNull) {
            return getNullValue(deserializationContext);
        }
        return coercionActionM63025H == CoercionAction.AsEmpty ? getEmptyValue(deserializationContext) : mo64116B0(deserializationContext);
    }

    /* JADX INFO: renamed from: B0 */
    protected Object mo64116B0(DeserializationContext deserializationContext) {
        return getNullValue(deserializationContext);
    }

    /* JADX INFO: renamed from: C0 */
    protected Object m64117C0(JsonParser jsonParser, DeserializationContext deserializationContext, JsonToken jsonToken) {
        if (jsonToken == JsonToken.START_ARRAY) {
            return mo63645p(jsonParser, deserializationContext);
        }
        if (jsonToken != JsonToken.VALUE_EMBEDDED_OBJECT) {
            return deserializationContext.m63069j0(this.f70716b, jsonParser);
        }
        Object objMo62040w = jsonParser.mo62040w();
        if (objMo62040w == null) {
            return null;
        }
        return this.f70716b.isAssignableFrom(objMo62040w.getClass()) ? objMo62040w : mo64120z0(objMo62040w, deserializationContext);
    }

    /* JADX INFO: renamed from: D0 */
    protected boolean mo64118D0() {
        return true;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws JsonMappingException {
        String strMo61987F0 = jsonParser.mo61987F0();
        if (strMo61987F0 == null) {
            JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
            if (jsonTokenMo62014i != JsonToken.START_OBJECT) {
                return m64117C0(jsonParser, deserializationContext, jsonTokenMo62014i);
            }
            strMo61987F0 = deserializationContext.m63021F(jsonParser, this, this.f70716b);
        }
        if (strMo61987F0.isEmpty()) {
            return m64115A0(deserializationContext);
        }
        if (mo64118D0()) {
            String strTrim = strMo61987F0.trim();
            if (strTrim != strMo61987F0 && strTrim.isEmpty()) {
                return m64115A0(deserializationContext);
            }
            strMo61987F0 = strTrim;
        }
        try {
            return mo64119y0(strMo61987F0, deserializationContext);
        } catch (IllegalArgumentException | MalformedURLException e3) {
            String message = e3.getMessage();
            String str = "not a valid textual representation";
            if (message != null) {
                str = "not a valid textual representation, problem: " + message;
            }
            throw deserializationContext.m63054V0(strMo61987F0, this.f70716b, str).m63154r(e3);
        }
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public LogicalType logicalType() {
        return LogicalType.OtherScalar;
    }

    /* JADX INFO: renamed from: y0 */
    protected abstract Object mo64119y0(String str, DeserializationContext deserializationContext);

    /* JADX INFO: renamed from: z0 */
    protected Object mo64120z0(Object obj, DeserializationContext deserializationContext) throws MismatchedInputException {
        deserializationContext.m63028I0(this, "Don't know how to convert embedded Object of type %s into %s", obj.getClass().getName(), this.f70716b.getName());
        return null;
    }
}
