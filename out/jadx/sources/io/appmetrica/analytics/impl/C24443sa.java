package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.sa */
/* JADX INFO: loaded from: classes8.dex */
public final class C24443sa extends AbstractC23552J2 {

    /* JADX INFO: renamed from: b */
    public final C24365pa f165700b;

    /* JADX INFO: renamed from: c */
    public final C24365pa f165701c;

    /* JADX INFO: renamed from: d */
    public final C24417ra f165702d;

    public C24443sa(int i3, int i4, int i5) {
        this(i3, new C24365pa(i4), new C24365pa(i5));
    }

    public C24443sa(int i3, @NonNull C24365pa c24365pa, @NonNull C24365pa c24365pa2) {
        super(i3);
        this.f165702d = new C24417ra();
        this.f165700b = c24365pa;
        this.f165701c = c24365pa2;
    }

    @Override // io.appmetrica.analytics.impl.AbstractC23552J2, io.appmetrica.analytics.impl.InterfaceC24391qa
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23548Im mo144270a(@Nullable Map<String, String> map) {
        HashMap map2;
        int bytesTruncated;
        int i3 = 0;
        if (map != null) {
            map2 = new HashMap();
            Set<Map.Entry<String, String>> setEntrySet = map.entrySet();
            Map.Entry[] entryArr = (Map.Entry[]) setEntrySet.toArray(new Map.Entry[setEntrySet.size()]);
            Arrays.sort(entryArr, this.f165702d);
            int length = entryArr.length;
            bytesTruncated = 0;
            int i4 = 0;
            boolean z2 = false;
            int i5 = 0;
            while (i3 < length) {
                Map.Entry entry = entryArr[i3];
                C23548Im c23548ImMo144270a = this.f165700b.mo144270a((String) entry.getKey());
                C23548Im c23548ImMo144270a2 = this.f165701c.mo144270a((String) entry.getValue());
                int utf8BytesLength = StringUtils.getUtf8BytesLength((String) entry.getValue()) + StringUtils.getUtf8BytesLength((String) entry.getKey());
                int utf8BytesLength2 = StringUtils.getUtf8BytesLength((String) c23548ImMo144270a2.f163420a) + StringUtils.getUtf8BytesLength((String) c23548ImMo144270a.f163420a);
                if (z2 || utf8BytesLength2 + i5 > this.f163426a) {
                    i4++;
                    bytesTruncated += utf8BytesLength;
                    z2 = true;
                } else {
                    bytesTruncated = c23548ImMo144270a2.f163421b.getBytesTruncated() + c23548ImMo144270a.f163421b.getBytesTruncated() + bytesTruncated;
                    int utf8BytesLength3 = StringUtils.getUtf8BytesLength((String) c23548ImMo144270a2.f163420a) + StringUtils.getUtf8BytesLength((String) c23548ImMo144270a.f163420a) + i5;
                    map2.put((String) c23548ImMo144270a.f163420a, (String) c23548ImMo144270a2.f163420a);
                    i5 = utf8BytesLength3;
                }
                i3++;
            }
            i3 = i4;
        } else {
            map2 = null;
            bytesTruncated = 0;
        }
        return new C23548Im(map2, new C23359B4(i3, bytesTruncated));
    }
}
