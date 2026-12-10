package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.instream.InstreamAdBreakType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.j2 */
/* JADX INFO: loaded from: classes13.dex */
public final class C21836j2 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static EnumC22158o2 m137675a(@Nullable String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -318297696) {
                if (iHashCode != 757909789) {
                    if (iHashCode == 1055572677 && str.equals(InstreamAdBreakType.MIDROLL)) {
                        return EnumC22158o2.f156134c;
                    }
                } else if (str.equals(InstreamAdBreakType.POSTROLL)) {
                    return EnumC22158o2.f156135d;
                }
            } else if (str.equals(InstreamAdBreakType.PREROLL)) {
                return EnumC22158o2.f156133b;
            }
        }
        return EnumC22158o2.f156136e;
    }
}
