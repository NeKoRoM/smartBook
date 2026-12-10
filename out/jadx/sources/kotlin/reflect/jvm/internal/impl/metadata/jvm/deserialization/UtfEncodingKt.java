package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class UtfEncodingKt {
    /* JADX INFO: renamed from: a */
    public static final byte[] m155615a(String[] strings) {
        Intrinsics.m151744j(strings, "strings");
        int length = 0;
        for (String str : strings) {
            length += str.length();
        }
        byte[] bArr = new byte[length];
        int i3 = 0;
        for (String str2 : strings) {
            int length2 = str2.length();
            int i4 = 0;
            while (i4 < length2) {
                bArr[i3] = (byte) str2.charAt(i4);
                i4++;
                i3++;
            }
        }
        return bArr;
    }
}
