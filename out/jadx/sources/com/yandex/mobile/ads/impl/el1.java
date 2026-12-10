package com.yandex.mobile.ads.impl;

import java.io.IOException;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.CharsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class el1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final DecimalFormat f152014a;

    public el1() {
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
        decimalFormatSymbols.setGroupingSeparator(' ');
        this.f152014a = new DecimalFormat("#,###,###", decimalFormatSymbols);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m135873a(@NotNull String value) throws n11, IOException {
        Intrinsics.m151744j(value, "value");
        try {
            StringBuilder sb = new StringBuilder();
            for (int i3 = 0; i3 < value.length(); i3++) {
                char cCharAt = value.charAt(i3);
                if (!CharsKt.m157862c(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            String string = sb.toString();
            Intrinsics.m151743i(string, "toString(...)");
            String str = this.f152014a.format(Long.parseLong(string));
            Intrinsics.m151743i(str, "format(...)");
            return str;
        } catch (NumberFormatException e3) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
            Intrinsics.m151743i(String.format("Could not parse review count value. Review Count value is %s", Arrays.copyOf(new Object[]{value}, 1)), "format(...)");
            Object[] args = {e3};
            int i4 = dl0.f151601b;
            Intrinsics.m151744j(args, "args");
            throw new n11("Native Ad json has not required attributes");
        }
    }
}
