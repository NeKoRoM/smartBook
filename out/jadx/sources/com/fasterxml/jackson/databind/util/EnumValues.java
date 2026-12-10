package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.core.SerializableString;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public final class EnumValues implements Serializable {

    /* JADX INFO: renamed from: b */
    private final Class f71533b;

    /* JADX INFO: renamed from: c */
    private final Enum[] f71534c;

    /* JADX INFO: renamed from: d */
    private final SerializableString[] f71535d;

    private EnumValues(Class cls, SerializableString[] serializableStringArr) {
        this.f71533b = cls;
        this.f71534c = (Enum[]) cls.getEnumConstants();
        this.f71535d = serializableStringArr;
    }

    /* JADX INFO: renamed from: a */
    public static EnumValues m65582a(Class cls, SerializableString[] serializableStringArr) {
        return new EnumValues(cls, serializableStringArr);
    }

    /* JADX INFO: renamed from: b */
    public static EnumValues m65583b(MapperConfig mapperConfig, Class cls) {
        Class clsM65540r = ClassUtil.m65540r(cls);
        Enum[] enumArr = (Enum[]) clsM65540r.getEnumConstants();
        if (enumArr == null) {
            throw new IllegalArgumentException("Cannot determine enum constants for Class " + cls.getName());
        }
        String[] strArrMo62914q = mapperConfig.m63508g().mo62914q(clsM65540r, enumArr, new String[enumArr.length]);
        SerializableString[] serializableStringArr = new SerializableString[enumArr.length];
        int length = enumArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            Enum r5 = enumArr[i3];
            String strName = strArrMo62914q[i3];
            if (strName == null) {
                strName = r5.name();
            }
            serializableStringArr[r5.ordinal()] = mapperConfig.m63505d(strName);
        }
        return m65582a(cls, serializableStringArr);
    }

    /* JADX INFO: renamed from: c */
    public Class m65584c() {
        return this.f71533b;
    }

    /* JADX INFO: renamed from: d */
    public SerializableString m65585d(Enum r2) {
        return this.f71535d[r2.ordinal()];
    }
}
