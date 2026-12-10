package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.p195io.NumberInput;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.KeyDeserializer;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.EnumResolver;
import com.fasterxml.jackson.databind.util.TokenBuffer;
import com.json.mediationsdk.metadata.C13781a;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.util.Calendar;
import java.util.Currency;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
@JacksonStdImpl
public class StdKeyDeserializer extends KeyDeserializer implements Serializable {

    /* JADX INFO: renamed from: b */
    protected final int f70719b;

    /* JADX INFO: renamed from: c */
    protected final Class f70720c;

    /* JADX INFO: renamed from: d */
    protected final FromStringDeserializer f70721d;

    /* JADX INFO: loaded from: classes8.dex */
    static final class DelegatingKD extends KeyDeserializer implements Serializable {

        /* JADX INFO: renamed from: b */
        protected final Class f70722b;

        /* JADX INFO: renamed from: c */
        protected final JsonDeserializer f70723c;

        protected DelegatingKD(Class cls, JsonDeserializer jsonDeserializer) {
            this.f70722b = cls;
            this.f70723c = jsonDeserializer;
        }

        @Override // com.fasterxml.jackson.databind.KeyDeserializer
        /* JADX INFO: renamed from: a */
        public final Object mo63183a(String str, DeserializationContext deserializationContext) {
            if (str == null) {
                return null;
            }
            TokenBuffer tokenBufferM63088y = deserializationContext.m63088y();
            tokenBufferM63088y.mo61914K1(str);
            try {
                JsonParser jsonParserM65665p2 = tokenBufferM63088y.m65665p2();
                jsonParserM65665p2.mo62019j1();
                Object objDeserialize = this.f70723c.deserialize(jsonParserM65665p2, deserializationContext);
                return objDeserialize != null ? objDeserialize : deserializationContext.m63073n0(this.f70722b, str, "not a valid representation", new Object[0]);
            } catch (Exception e3) {
                return deserializationContext.m63073n0(this.f70722b, str, "not a valid representation: %s", e3.getMessage());
            }
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @JacksonStdImpl
    static final class EnumKD extends StdKeyDeserializer {

        /* JADX INFO: renamed from: f */
        protected final EnumResolver f70724f;

        /* JADX INFO: renamed from: g */
        protected final AnnotatedMethod f70725g;

        /* JADX INFO: renamed from: h */
        protected EnumResolver f70726h;

        /* JADX INFO: renamed from: i */
        protected final Enum f70727i;

        protected EnumKD(EnumResolver enumResolver, AnnotatedMethod annotatedMethod) {
            super(-1, enumResolver.m65578q());
            this.f70724f = enumResolver;
            this.f70725g = annotatedMethod;
            this.f70727i = enumResolver.m65577p();
        }

        /* JADX INFO: renamed from: i */
        private EnumResolver m64295i(DeserializationContext deserializationContext) {
            EnumResolver enumResolverM65573n = this.f70726h;
            if (enumResolverM65573n == null) {
                synchronized (this) {
                    enumResolverM65573n = EnumResolver.m65573n(deserializationContext.mo62982m(), this.f70724f.m65578q());
                    this.f70726h = enumResolverM65573n;
                }
            }
            return enumResolverM65573n;
        }

        @Override // com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer
        /* JADX INFO: renamed from: b */
        public Object mo64290b(String str, DeserializationContext deserializationContext) {
            AnnotatedMethod annotatedMethod = this.f70725g;
            if (annotatedMethod != null) {
                try {
                    return annotatedMethod.mo64457t(str);
                } catch (Exception e3) {
                    ClassUtil.m65531l0(e3);
                }
            }
            EnumResolver enumResolverM64295i = deserializationContext.m63081u0(DeserializationFeature.READ_ENUMS_USING_TO_STRING) ? m64295i(deserializationContext) : this.f70724f;
            Enum enumM65576o = enumResolverM64295i.m65576o(str);
            if (enumM65576o != null) {
                return enumM65576o;
            }
            if (this.f70727i == null || !deserializationContext.m63081u0(DeserializationFeature.READ_UNKNOWN_ENUM_VALUES_USING_DEFAULT_VALUE)) {
                return !deserializationContext.m63081u0(DeserializationFeature.READ_UNKNOWN_ENUM_VALUES_AS_NULL) ? deserializationContext.m63073n0(this.f70720c, str, "not one of the values accepted for Enum class: %s", enumResolverM64295i.m65579r()) : enumM65576o;
            }
            return this.f70727i;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    static final class StringCtorKeyDeserializer extends StdKeyDeserializer {

        /* JADX INFO: renamed from: f */
        protected final Constructor f70728f;

        public StringCtorKeyDeserializer(Constructor constructor) {
            super(-1, constructor.getDeclaringClass());
            this.f70728f = constructor;
        }

        @Override // com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer
        /* JADX INFO: renamed from: b */
        public Object mo64290b(String str, DeserializationContext deserializationContext) {
            return this.f70728f.newInstance(str);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static final class StringFactoryKeyDeserializer extends StdKeyDeserializer {

        /* JADX INFO: renamed from: f */
        final Method f70729f;

        public StringFactoryKeyDeserializer(Method method) {
            super(-1, method.getDeclaringClass());
            this.f70729f = method;
        }

        @Override // com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer
        /* JADX INFO: renamed from: b */
        public Object mo64290b(String str, DeserializationContext deserializationContext) {
            return this.f70729f.invoke(null, str);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @JacksonStdImpl
    static final class StringKD extends StdKeyDeserializer {

        /* JADX INFO: renamed from: f */
        private static final StringKD f70730f = new StringKD(String.class);

        /* JADX INFO: renamed from: g */
        private static final StringKD f70731g = new StringKD(Object.class);

        private StringKD(Class cls) {
            super(-1, cls);
        }

        /* JADX INFO: renamed from: i */
        public static StringKD m64296i(Class cls) {
            if (cls == String.class) {
                return f70730f;
            }
            return cls == Object.class ? f70731g : new StringKD(cls);
        }

        @Override // com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer, com.fasterxml.jackson.databind.KeyDeserializer
        /* JADX INFO: renamed from: a */
        public Object mo63183a(String str, DeserializationContext deserializationContext) {
            return str;
        }
    }

    protected StdKeyDeserializer(int i3, Class cls) {
        this(i3, cls, null);
    }

    protected StdKeyDeserializer(int i3, Class cls, FromStringDeserializer fromStringDeserializer) {
        this.f70719b = i3;
        this.f70720c = cls;
        this.f70721d = fromStringDeserializer;
    }

    /* JADX INFO: renamed from: g */
    public static StdKeyDeserializer m64289g(Class cls) {
        int i3;
        if (cls == String.class || cls == Object.class || cls == CharSequence.class || cls == Serializable.class) {
            return StringKD.m64296i(cls);
        }
        if (cls == UUID.class) {
            i3 = 12;
        } else if (cls == Integer.class) {
            i3 = 5;
        } else if (cls == Long.class) {
            i3 = 6;
        } else if (cls == Date.class) {
            i3 = 10;
        } else if (cls == Calendar.class) {
            i3 = 11;
        } else if (cls == Boolean.class) {
            i3 = 1;
        } else if (cls == Byte.class) {
            i3 = 2;
        } else if (cls == Character.class) {
            i3 = 4;
        } else if (cls == Short.class) {
            i3 = 3;
        } else if (cls == Float.class) {
            i3 = 7;
        } else if (cls == Double.class) {
            i3 = 8;
        } else if (cls == URI.class) {
            i3 = 13;
        } else if (cls == URL.class) {
            i3 = 14;
        } else if (cls == Class.class) {
            i3 = 15;
        } else {
            if (cls == Locale.class) {
                return new StdKeyDeserializer(9, cls, FromStringDeserializer.m64113E0(Locale.class));
            }
            if (cls == Currency.class) {
                return new StdKeyDeserializer(16, cls, FromStringDeserializer.m64113E0(Currency.class));
            }
            if (cls != byte[].class) {
                return null;
            }
            i3 = 17;
        }
        return new StdKeyDeserializer(i3, cls);
    }

    @Override // com.fasterxml.jackson.databind.KeyDeserializer
    /* JADX INFO: renamed from: a */
    public Object mo63183a(String str, DeserializationContext deserializationContext) {
        if (str == null) {
            return null;
        }
        try {
            Object objMo64290b = mo64290b(str, deserializationContext);
            if (objMo64290b != null) {
                return objMo64290b;
            }
            if (ClassUtil.m65493L(this.f70720c) && deserializationContext.mo62982m().m63007s0(DeserializationFeature.READ_UNKNOWN_ENUM_VALUES_AS_NULL)) {
                return null;
            }
            return deserializationContext.m63073n0(this.f70720c, str, "not a valid representation", new Object[0]);
        } catch (Exception e3) {
            return deserializationContext.m63073n0(this.f70720c, str, "not a valid representation, problem: (%s) %s", e3.getClass().getName(), ClassUtil.m65536o(e3));
        }
    }

    /* JADX INFO: renamed from: b */
    protected Object mo64290b(String str, DeserializationContext deserializationContext) {
        switch (this.f70719b) {
            case 1:
                if (C13781a.f101796g.equals(str)) {
                    return Boolean.TRUE;
                }
                return "false".equals(str) ? Boolean.FALSE : deserializationContext.m63073n0(this.f70720c, str, "value not 'true' or 'false'", new Object[0]);
            case 2:
                int iM64292d = m64292d(str);
                return (iM64292d < -128 || iM64292d > 255) ? deserializationContext.m63073n0(this.f70720c, str, "overflow, value cannot be represented as 8-bit value", new Object[0]) : Byte.valueOf((byte) iM64292d);
            case 3:
                int iM64292d2 = m64292d(str);
                return (iM64292d2 < -32768 || iM64292d2 > 32767) ? deserializationContext.m63073n0(this.f70720c, str, "overflow, value cannot be represented as 16-bit value", new Object[0]) : Short.valueOf((short) iM64292d2);
            case 4:
                return str.length() == 1 ? Character.valueOf(str.charAt(0)) : deserializationContext.m63073n0(this.f70720c, str, "can only convert 1-character Strings", new Object[0]);
            case 5:
                return Integer.valueOf(m64292d(str));
            case 6:
                return Long.valueOf(m64293e(str));
            case 7:
                return Float.valueOf((float) m64291c(str));
            case 8:
                return Double.valueOf(m64291c(str));
            case 9:
                try {
                    return this.f70721d.mo64119y0(str, deserializationContext);
                } catch (IllegalArgumentException e3) {
                    return m64294f(deserializationContext, str, e3);
                }
            case 10:
                return deserializationContext.m63091z0(str);
            case 11:
                return deserializationContext.m63013B(deserializationContext.m63091z0(str));
            case 12:
                try {
                    return UUID.fromString(str);
                } catch (Exception e4) {
                    return m64294f(deserializationContext, str, e4);
                }
            case 13:
                try {
                    return URI.create(str);
                } catch (Exception e5) {
                    return m64294f(deserializationContext, str, e5);
                }
            case 14:
                try {
                    return new URL(str);
                } catch (MalformedURLException e6) {
                    return m64294f(deserializationContext, str, e6);
                }
            case 15:
                try {
                    return deserializationContext.m63023G(str);
                } catch (Exception unused) {
                    return deserializationContext.m63073n0(this.f70720c, str, "unable to parse key as Class", new Object[0]);
                }
            case 16:
                try {
                    return this.f70721d.mo64119y0(str, deserializationContext);
                } catch (IllegalArgumentException e7) {
                    return m64294f(deserializationContext, str, e7);
                }
            case 17:
                try {
                    return deserializationContext.mo62982m().m63509i().m61846f(str);
                } catch (IllegalArgumentException e8) {
                    return m64294f(deserializationContext, str, e8);
                }
            default:
                throw new IllegalStateException("Internal error: unknown key type " + this.f70720c);
        }
    }

    /* JADX INFO: renamed from: c */
    protected double m64291c(String str) {
        return NumberInput.m62297h(str);
    }

    /* JADX INFO: renamed from: d */
    protected int m64292d(String str) {
        return Integer.parseInt(str);
    }

    /* JADX INFO: renamed from: e */
    protected long m64293e(String str) {
        return Long.parseLong(str);
    }

    /* JADX INFO: renamed from: f */
    protected Object m64294f(DeserializationContext deserializationContext, String str, Exception exc) {
        return deserializationContext.m63073n0(this.f70720c, str, "problem: %s", ClassUtil.m65536o(exc));
    }
}
