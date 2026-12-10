package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Vn */
/* JADX INFO: loaded from: classes8.dex */
public class C20391Vn extends AbstractC20291Rn {

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20366Un f146622b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20366Un f146623c;

    /* JADX INFO: renamed from: d */
    private Comparator<Map.Entry<String, String>> f146624d;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Vn$a */
    /* JADX INFO: loaded from: classes12.dex */
    class a implements Comparator<Map.Entry<String, String>> {
        a(C20391Vn c20391Vn) {
        }

        @Override // java.util.Comparator
        public int compare(Map.Entry<String, String> entry, Map.Entry<String, String> entry2) {
            String value = entry.getValue();
            String value2 = entry2.getValue();
            int length = C20196O2.m130864c(value).length;
            int length2 = C20196O2.m130864c(value2).length;
            if (length < length2) {
                return -1;
            }
            return length == length2 ? 0 : 1;
        }
    }

    public C20391Vn(int i3, int i4, int i5) {
        this(i3, new C20366Un(i4), new C20366Un(i5));
    }

    public C20391Vn(int i3, @NonNull C20366Un c20366Un, @NonNull C20366Un c20366Un2) {
        super(i3);
        this.f146624d = new a(this);
        this.f146622b = c20366Un;
        this.f146623c = c20366Un2;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20291Rn
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20267Qn<Map<String, String>, C20042Hn> mo131264a(@Nullable Map<String, String> map) {
        HashMap map2;
        int iMo130226a;
        int i3 = 0;
        if (map != null) {
            map2 = new HashMap();
            Set<Map.Entry<String, String>> setEntrySet = map.entrySet();
            Map.Entry[] entryArr = (Map.Entry[]) setEntrySet.toArray(new Map.Entry[setEntrySet.size()]);
            Arrays.sort(entryArr, this.f146624d);
            int length = entryArr.length;
            iMo130226a = 0;
            int i4 = 0;
            boolean z2 = false;
            int length2 = 0;
            while (i3 < length) {
                Map.Entry entry = entryArr[i3];
                C20267Qn<String, InterfaceC19992Fn> c20267QnMo131264a = this.f146622b.mo131264a((String) entry.getKey());
                C20267Qn<String, InterfaceC19992Fn> c20267QnMo131264a2 = this.f146623c.mo131264a((String) entry.getValue());
                int length3 = C20196O2.m130864c((String) entry.getKey()).length + C20196O2.m130864c((String) entry.getValue()).length;
                int length4 = C20196O2.m130864c(c20267QnMo131264a.f146042a).length + C20196O2.m130864c(c20267QnMo131264a2.f146042a).length;
                if (z2 || length4 + length2 > m131263a()) {
                    i4++;
                    iMo130226a += length3;
                    z2 = true;
                } else {
                    iMo130226a = iMo130226a + c20267QnMo131264a.f146043b.mo130226a() + c20267QnMo131264a2.f146043b.mo130226a();
                    length2 += C20196O2.m130864c(c20267QnMo131264a.f146042a).length + C20196O2.m130864c(c20267QnMo131264a2.f146042a).length;
                    map2.put(c20267QnMo131264a.f146042a, c20267QnMo131264a2.f146042a);
                }
                i3++;
            }
            i3 = i4;
        } else {
            map2 = null;
            iMo130226a = 0;
        }
        return new C20267Qn<>(map2, new C20042Hn(i3, iMo130226a));
    }
}
