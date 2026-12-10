package com.yandex.metrica.impl.p356ob;

import java.nio.charset.Charset;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z7 */
/* JADX INFO: loaded from: classes12.dex */
public final class C21178z7 implements InterfaceC20614ea<Map<String, ? extends String>, C20109Kf[]> {
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    /* JADX INFO: renamed from: a */
    public Map<String, ? extends String> mo130023a(C20109Kf[] c20109KfArr) {
        throw new UnsupportedOperationException();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public C20109Kf[] m133525a(@NotNull Map<String, String> map) {
        int size = map.size();
        C20109Kf[] c20109KfArr = new C20109Kf[size];
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            c20109KfArr[i4] = new C20109Kf();
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            C20109Kf c20109Kf = c20109KfArr[i3];
            String key = entry.getKey();
            Charset charset = Charsets.UTF_8;
            if (key == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            byte[] bytes = key.getBytes(charset);
            Intrinsics.m151743i(bytes, "(this as java.lang.String).getBytes(charset)");
            c20109Kf.f145545b = bytes;
            C20109Kf c20109Kf2 = c20109KfArr[i3];
            String value = entry.getValue();
            if (value == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            byte[] bytes2 = value.getBytes(charset);
            Intrinsics.m151743i(bytes2, "(this as java.lang.String).getBytes(charset)");
            c20109Kf2.f145546c = bytes2;
            i3++;
        }
        return c20109KfArr;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ C20109Kf[] mo130024b(Map<String, ? extends String> map) {
        return m133525a((Map<String, String>) map);
    }
}
