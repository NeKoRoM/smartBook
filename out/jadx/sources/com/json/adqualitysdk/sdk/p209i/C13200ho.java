package com.json.adqualitysdk.sdk.p209i;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ho */
/* JADX INFO: loaded from: classes12.dex */
public class C13200ho {

    /* JADX INFO: renamed from: ﻛ */
    private a f98454;

    /* JADX INFO: renamed from: ｋ */
    private C13195hj f98455;

    /* JADX INFO: renamed from: ﾇ */
    private List<Field> f98456;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ho$a */
    /* JADX INFO: loaded from: classes2.dex */
    class a {

        /* JADX INFO: renamed from: ｋ */
        private int f98458;

        /* JADX INFO: renamed from: ﾒ */
        private C13195hj f98459;

        private a() {
        }

        /* synthetic */ a(C13200ho c13200ho) {
            this();
        }

        /* JADX INFO: renamed from: ｋ */
        public boolean mo92746(Field field) {
            if (this.f98459 == null || (field.getModifiers() & this.f98459.m92663()) != this.f98459.m92663() || (field.getModifiers() & this.f98459.m92660()) != 0 || this.f98459.m92674().contains(field.getType())) {
                return false;
            }
            if (this.f98459.m92673() ? field.getType().equals(this.f98459.m92675()) : this.f98459.m92675().isAssignableFrom(field.getType())) {
                int i3 = this.f98458;
                if (i3 == 0) {
                    return true;
                }
                this.f98458 = i3 - 1;
            }
            return false;
        }

        /* JADX INFO: renamed from: ﾒ */
        public final C13195hj m92747() {
            return this.f98459;
        }

        /* JADX INFO: renamed from: ﾒ */
        public final void m92748(C13195hj c13195hj) {
            this.f98459 = c13195hj;
            this.f98458 = c13195hj.m92672();
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    public static C13195hj.b m92737() {
        return new C13195hj.b();
    }

    /* JADX INFO: renamed from: ﻐ */
    private void m92738(Class cls, C13195hj c13195hj, List<Field> list) {
        synchronized (C13200ho.class) {
            try {
                if (this.f98454 == null) {
                    this.f98454 = new a(this);
                }
                this.f98454.m92748(c13195hj);
                m92739(cls, this.f98454, list);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    private void m92739(Class cls, a aVar, List<Field> list) {
        for (Field field : m92741(cls, aVar.m92747())) {
            if (aVar.mo92746(field)) {
                field.setAccessible(true);
                list.add(field);
            }
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    public static Field[] m92740(Class cls, boolean z2, int i3, List<String> list) {
        while (cls != null && !C13266ka.m93235(cls, list)) {
            cls = cls.getSuperclass();
        }
        Field[] fieldArrM93239 = new Field[0];
        if (cls != null) {
            Field[] declaredFields = new Field[0];
            Field[] fields = new Field[0];
            try {
                declaredFields = cls.getDeclaredFields();
            } catch (Error unused) {
            }
            try {
                fields = cls.getFields();
            } catch (Error unused2) {
            }
            fieldArrM93239 = C13266ka.m93239(declaredFields, fields);
            if (!z2) {
                return fieldArrM93239;
            }
            Class superclass = cls.getSuperclass();
            for (int i4 = 0; superclass != null && i4 != i3; i4++) {
                try {
                    fieldArrM93239 = C13266ka.m93239(fieldArrM93239, superclass.getDeclaredFields());
                } catch (Error unused3) {
                }
                try {
                    fieldArrM93239 = C13266ka.m93239(fieldArrM93239, superclass.getFields());
                } catch (Error unused4) {
                }
                superclass = superclass.getSuperclass();
            }
        }
        return fieldArrM93239;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static Field[] m92741(Class cls, C13195hj c13195hj) {
        if (c13195hj != null && c13195hj.m92659()) {
            return m92740(cls, c13195hj.m92659(), c13195hj.m92662(), null);
        }
        try {
            return cls.getDeclaredFields();
        } catch (Error unused) {
            return cls.getFields();
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    public final <T> Field m92742(Class cls, Class<T> cls2) {
        Field fieldM92744;
        synchronized (C13255jp.class) {
            try {
                if (this.f98455 == null) {
                    this.f98455 = new C13195hj();
                }
                this.f98455.m92676(cls2);
                fieldM92744 = m92744(cls, this.f98455);
            } catch (Throwable th) {
                throw th;
            }
        }
        return fieldM92744;
    }

    /* JADX INFO: renamed from: ﻛ */
    public final List<Field> m92743(Class cls, C13195hj c13195hj) {
        ArrayList arrayList = new ArrayList();
        m92738(cls, c13195hj, arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: ｋ */
    public final Field m92744(Class cls, C13195hj c13195hj) {
        synchronized (C13255jp.class) {
            try {
                if (this.f98456 == null) {
                    this.f98456 = new ArrayList();
                }
                this.f98456.clear();
                m92738(cls, c13195hj, this.f98456);
                if (this.f98456.isEmpty()) {
                    return null;
                }
                return this.f98456.get(0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    public final Field m92745(Class cls, final String str) {
        a aVar = new a(this) { // from class: com.ironsource.adqualitysdk.sdk.i.ho.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13200ho.a
            /* JADX INFO: renamed from: ｋ */
            public final boolean mo92746(Field field) {
                return field.getType().getName().toLowerCase().startsWith(str.toLowerCase());
            }
        };
        synchronized (C13200ho.class) {
            try {
                if (this.f98456 == null) {
                    this.f98456 = new ArrayList();
                }
                this.f98456.clear();
                m92739(cls, aVar, this.f98456);
                if (this.f98456.isEmpty()) {
                    return null;
                }
                return this.f98456.get(0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
