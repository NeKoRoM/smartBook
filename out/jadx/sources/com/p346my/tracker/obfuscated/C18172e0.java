package com.p346my.tracker.obfuscated;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.util.Map;
import java.util.TreeSet;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.e0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C18172e0 {
    /* JADX INFO: renamed from: a */
    public static void m118558a(int i3, Map<String, String> map, ByteArrayOutputStream byteArrayOutputStream, OutputStream outputStream) {
        if (map == null || map.isEmpty()) {
            return;
        }
        for (String str : new TreeSet(map.keySet())) {
            byteArrayOutputStream.reset();
            for (int i4 : InterfaceC18247t0.f130268x) {
                if (i4 == 1) {
                    C18252u0.m119049a(1, str, byteArrayOutputStream);
                } else if (i4 == 2) {
                    C18252u0.m119049a(2, map.get(str), byteArrayOutputStream);
                }
            }
            if (byteArrayOutputStream.size() > 0) {
                C18252u0.m119047a(i3, byteArrayOutputStream, outputStream);
            }
        }
    }
}
