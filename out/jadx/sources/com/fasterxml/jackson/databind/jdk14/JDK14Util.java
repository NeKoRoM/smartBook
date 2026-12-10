package com.fasterxml.jackson.databind.jdk14;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.introspect.AnnotatedConstructor;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
public class JDK14Util {

    /* JADX INFO: loaded from: classes.dex */
    static class CreatorLocator {

        /* JADX INFO: renamed from: a */
        protected final BeanDescription f70991a;

        /* JADX INFO: renamed from: b */
        protected final DeserializationConfig f70992b;

        /* JADX INFO: renamed from: c */
        protected final AnnotationIntrospector f70993c;

        /* JADX INFO: renamed from: d */
        protected final List f70994d;

        /* JADX INFO: renamed from: e */
        protected final AnnotatedConstructor f70995e;

        /* JADX INFO: renamed from: f */
        protected final RawTypeName[] f70996f;

        CreatorLocator(DeserializationContext deserializationContext, BeanDescription beanDescription) {
            AnnotatedConstructor annotatedConstructorMo62944d;
            this.f70991a = beanDescription;
            this.f70993c = deserializationContext.m63043Q();
            this.f70992b = deserializationContext.mo62982m();
            RawTypeName[] rawTypeNameArrM64760b = RecordAccessor.m64758c().m64760b(beanDescription.m62957q());
            this.f70996f = rawTypeNameArrM64760b;
            int length = rawTypeNameArrM64760b.length;
            if (length != 0) {
                List listMo62960t = beanDescription.mo62960t();
                this.f70994d = listMo62960t;
                Iterator it = listMo62960t.iterator();
                loop0: while (true) {
                    if (!it.hasNext()) {
                        annotatedConstructorMo62944d = null;
                        break;
                    }
                    AnnotatedConstructor annotatedConstructor = (AnnotatedConstructor) it.next();
                    if (annotatedConstructor.mo64458w() == length) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= length) {
                                annotatedConstructorMo62944d = annotatedConstructor;
                                break loop0;
                            } else if (!annotatedConstructor.mo64460y(i3).equals(this.f70996f[i3].f70997a)) {
                                break;
                            } else {
                                i3++;
                            }
                        }
                    }
                }
            } else {
                annotatedConstructorMo62944d = beanDescription.mo62944d();
                this.f70994d = Collections.singletonList(annotatedConstructorMo62944d);
            }
            if (annotatedConstructorMo62944d != null) {
                this.f70995e = annotatedConstructorMo62944d;
                return;
            }
            throw new IllegalArgumentException("Failed to find the canonical Record constructor of type " + ClassUtil.m65488G(this.f70991a.m62966z()));
        }

        /* JADX INFO: renamed from: a */
        public AnnotatedConstructor m64757a(List list) {
            for (AnnotatedConstructor annotatedConstructor : this.f70994d) {
                JsonCreator.Mode modeMo62899i = this.f70993c.mo62899i(this.f70992b, annotatedConstructor);
                if (modeMo62899i != null && JsonCreator.Mode.DISABLED != modeMo62899i && (JsonCreator.Mode.DELEGATING == modeMo62899i || annotatedConstructor != this.f70995e)) {
                    return null;
                }
            }
            for (RawTypeName rawTypeName : this.f70996f) {
                list.add(rawTypeName.f70998b);
            }
            return this.f70995e;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static class RawTypeName {

        /* JADX INFO: renamed from: a */
        public final Class f70997a;

        /* JADX INFO: renamed from: b */
        public final String f70998b;

        public RawTypeName(Class cls, String str) {
            this.f70997a = cls;
            this.f70998b = str;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static class RecordAccessor {

        /* JADX INFO: renamed from: d */
        private static final RecordAccessor f70999d;

        /* JADX INFO: renamed from: e */
        private static final RuntimeException f71000e;

        /* JADX INFO: renamed from: a */
        private final Method f71001a;

        /* JADX INFO: renamed from: b */
        private final Method f71002b;

        /* JADX INFO: renamed from: c */
        private final Method f71003c;

        static {
            RecordAccessor recordAccessor = null;
            try {
                e = null;
                recordAccessor = new RecordAccessor();
            } catch (RuntimeException e3) {
                e = e3;
            }
            f70999d = recordAccessor;
            f71000e = e;
        }

        private RecordAccessor() {
            try {
                this.f71001a = Class.class.getMethod("getRecordComponents", null);
                Class<?> cls = Class.forName("java.lang.reflect.RecordComponent");
                this.f71002b = cls.getMethod("getName", null);
                this.f71003c = cls.getMethod("getType", null);
            } catch (Exception e3) {
                throw new RuntimeException(String.format("Failed to access Methods needed to support `java.lang.Record`: (%s) %s", e3.getClass().getName(), e3.getMessage()), e3);
            }
        }

        /* JADX INFO: renamed from: c */
        public static RecordAccessor m64758c() {
            RuntimeException runtimeException = f71000e;
            if (runtimeException == null) {
                return f70999d;
            }
            throw runtimeException;
        }

        /* JADX INFO: renamed from: a */
        public String[] m64759a(Class cls) {
            Object[] objArrM64761d = m64761d(cls);
            String[] strArr = new String[objArrM64761d.length];
            for (int i3 = 0; i3 < objArrM64761d.length; i3++) {
                try {
                    strArr[i3] = (String) this.f71002b.invoke(objArrM64761d[i3], null);
                } catch (Exception e3) {
                    throw new IllegalArgumentException(String.format("Failed to access name of field #%d (of %d) of Record type %s", Integer.valueOf(i3), Integer.valueOf(objArrM64761d.length), ClassUtil.m65505X(cls)), e3);
                }
            }
            return strArr;
        }

        /* JADX INFO: renamed from: b */
        public RawTypeName[] m64760b(Class cls) {
            Object[] objArrM64761d = m64761d(cls);
            RawTypeName[] rawTypeNameArr = new RawTypeName[objArrM64761d.length];
            for (int i3 = 0; i3 < objArrM64761d.length; i3++) {
                try {
                    try {
                        rawTypeNameArr[i3] = new RawTypeName((Class) this.f71003c.invoke(objArrM64761d[i3], null), (String) this.f71002b.invoke(objArrM64761d[i3], null));
                    } catch (Exception e3) {
                        throw new IllegalArgumentException(String.format("Failed to access type of field #%d (of %d) of Record type %s", Integer.valueOf(i3), Integer.valueOf(objArrM64761d.length), ClassUtil.m65505X(cls)), e3);
                    }
                } catch (Exception e4) {
                    throw new IllegalArgumentException(String.format("Failed to access name of field #%d (of %d) of Record type %s", Integer.valueOf(i3), Integer.valueOf(objArrM64761d.length), ClassUtil.m65505X(cls)), e4);
                }
            }
            return rawTypeNameArr;
        }

        /* JADX INFO: renamed from: d */
        protected Object[] m64761d(Class cls) {
            try {
                return (Object[]) this.f71001a.invoke(cls, null);
            } catch (Exception unused) {
                throw new IllegalArgumentException("Failed to access RecordComponents of type " + ClassUtil.m65505X(cls));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static AnnotatedConstructor m64755a(DeserializationContext deserializationContext, BeanDescription beanDescription, List list) {
        return new CreatorLocator(deserializationContext, beanDescription).m64757a(list);
    }

    /* JADX INFO: renamed from: b */
    public static String[] m64756b(Class cls) {
        return RecordAccessor.m64758c().m64759a(cls);
    }
}
