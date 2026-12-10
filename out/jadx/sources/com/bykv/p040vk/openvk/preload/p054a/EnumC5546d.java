package com.bykv.p040vk.openvk.preload.p054a;

import java.lang.reflect.Field;
import java.util.Locale;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.d */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC5546d implements InterfaceC5551e {
    IDENTITY { // from class: com.bykv.vk.openvk.preload.a.d.1
        @Override // com.bykv.p040vk.openvk.preload.p054a.InterfaceC5551e
        /* JADX INFO: renamed from: a */
        public final String mo55912a(Field field) {
            return field.getName();
        }
    },
    UPPER_CAMEL_CASE { // from class: com.bykv.vk.openvk.preload.a.d.2
        @Override // com.bykv.p040vk.openvk.preload.p054a.InterfaceC5551e
        /* JADX INFO: renamed from: a */
        public final String mo55912a(Field field) {
            return EnumC5546d.m55910a(field.getName());
        }
    },
    UPPER_CAMEL_CASE_WITH_SPACES { // from class: com.bykv.vk.openvk.preload.a.d.3
        @Override // com.bykv.p040vk.openvk.preload.p054a.InterfaceC5551e
        /* JADX INFO: renamed from: a */
        public final String mo55912a(Field field) {
            return EnumC5546d.m55910a(EnumC5546d.m55911a(field.getName(), " "));
        }
    },
    LOWER_CASE_WITH_UNDERSCORES { // from class: com.bykv.vk.openvk.preload.a.d.4
        @Override // com.bykv.p040vk.openvk.preload.p054a.InterfaceC5551e
        /* JADX INFO: renamed from: a */
        public final String mo55912a(Field field) {
            return EnumC5546d.m55911a(field.getName(), "_").toLowerCase(Locale.ENGLISH);
        }
    },
    LOWER_CASE_WITH_DASHES { // from class: com.bykv.vk.openvk.preload.a.d.5
        @Override // com.bykv.p040vk.openvk.preload.p054a.InterfaceC5551e
        /* JADX INFO: renamed from: a */
        public final String mo55912a(Field field) {
            return EnumC5546d.m55911a(field.getName(), "-").toLowerCase(Locale.ENGLISH);
        }
    },
    LOWER_CASE_WITH_DOTS { // from class: com.bykv.vk.openvk.preload.a.d.6
        @Override // com.bykv.p040vk.openvk.preload.p054a.InterfaceC5551e
        /* JADX INFO: renamed from: a */
        public final String mo55912a(Field field) {
            return EnumC5546d.m55911a(field.getName(), ".").toLowerCase(Locale.ENGLISH);
        }
    };

    /* synthetic */ EnumC5546d(byte b3) {
        this();
    }

    /* JADX INFO: renamed from: a */
    static String m55910a(String str) {
        int length = str.length() - 1;
        int i3 = 0;
        while (!Character.isLetter(str.charAt(i3)) && i3 < length) {
            i3++;
        }
        char cCharAt = str.charAt(i3);
        if (Character.isUpperCase(cCharAt)) {
            return str;
        }
        char upperCase = Character.toUpperCase(cCharAt);
        if (i3 == 0) {
            return upperCase + str.substring(1);
        }
        return str.substring(0, i3) + upperCase + str.substring(i3 + 1);
    }

    /* JADX INFO: renamed from: a */
    static String m55911a(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = str.charAt(i3);
            if (Character.isUpperCase(cCharAt) && sb.length() != 0) {
                sb.append(str2);
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }
}
