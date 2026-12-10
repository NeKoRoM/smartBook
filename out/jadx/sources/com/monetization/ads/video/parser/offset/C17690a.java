package com.monetization.ads.video.parser.offset;

import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.mobile.ads.impl.pd1;
import com.yandex.mobile.ads.impl.ta1;
import com.yandex.mobile.ads.impl.xx1;
import com.yandex.mobile.ads.impl.zx1;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Set;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.monetization.ads.video.parser.offset.a */
/* JADX INFO: loaded from: classes7.dex */
public final class C17690a {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Set<xx1> f127827a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ta1 f127828b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final pd1 f127829c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final zx1 f127830d;

    public /* synthetic */ C17690a(Set set) {
        this(set, new ta1(), new pd1(), new zx1());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public C17690a(@NotNull Set<? extends xx1> allowedFormats, @NotNull ta1 percentageParser, @NotNull pd1 positionParser, @NotNull zx1 timeParser) {
        Intrinsics.m151744j(allowedFormats, "allowedFormats");
        Intrinsics.m151744j(percentageParser, "percentageParser");
        Intrinsics.m151744j(positionParser, "positionParser");
        Intrinsics.m151744j(timeParser, "timeParser");
        this.f127827a = allowedFormats;
        this.f127828b = percentageParser;
        this.f127829c = positionParser;
        this.f127830d = timeParser;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007c  */
    @Nullable
    /* JADX INFO: renamed from: a */
    public final VastTimeOffset m116389a(@NotNull String rawValue) {
        Long lValueOf;
        VastTimeOffset vastTimeOffset;
        Integer numValueOf;
        Float fL;
        Intrinsics.m151744j(rawValue, "rawValue");
        if (this.f127827a.contains(xx1.f161091d) && Intrinsics.m151739e("start", rawValue)) {
            return new VastTimeOffset(VastTimeOffset.EnumC17689b.f127823b, 0.0f);
        }
        if (this.f127827a.contains(xx1.f161092e) && Intrinsics.m151739e(TtmlNode.END, rawValue)) {
            return new VastTimeOffset(VastTimeOffset.EnumC17689b.f127824c, 100.0f);
        }
        if (this.f127827a.contains(xx1.f161090c) && StringsKt.m157980z(rawValue, "%", false, 2, null)) {
            this.f127828b.getClass();
            Intrinsics.m151744j(rawValue, "rawValue");
            try {
                String strSubstring = rawValue.substring(0, StringsKt.m158023e0(rawValue));
                Intrinsics.m151743i(strSubstring, "substring(...)");
                fL = StringsKt.m157948l(strSubstring);
                if (fL != null) {
                    float fFloatValue = fL.floatValue();
                    if (0.0f > fFloatValue || fFloatValue > 100.0f) {
                        fL = null;
                    }
                } else {
                    fL = null;
                }
            } catch (Throwable unused) {
            }
            if (fL != null) {
                vastTimeOffset = new VastTimeOffset(VastTimeOffset.EnumC17689b.f127824c, fL.floatValue());
                return vastTimeOffset;
            }
            return null;
        }
        if (this.f127827a.contains(xx1.f161093f) && StringsKt.m157971R(rawValue, "#", false, 2, null)) {
            this.f127829c.getClass();
            Intrinsics.m151744j(rawValue, "rawValue");
            try {
                String strSubstring2 = rawValue.substring(1);
                Intrinsics.m151743i(strSubstring2, "substring(...)");
                int i3 = Integer.parseInt(strSubstring2);
                numValueOf = i3 >= 1 ? Integer.valueOf(i3) : null;
            } catch (Exception unused2) {
            }
            if (numValueOf != null) {
                vastTimeOffset = new VastTimeOffset(VastTimeOffset.EnumC17689b.f127825d, numValueOf.intValue());
                return vastTimeOffset;
            }
            return null;
        }
        if (this.f127827a.contains(xx1.f161089b)) {
            this.f127830d.getClass();
            Intrinsics.m151744j(rawValue, "rawValue");
            try {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("hh:mm:ss", Locale.US);
                lValueOf = Long.valueOf(simpleDateFormat.parse(rawValue).getTime() - simpleDateFormat.parse("00:00:00").getTime());
            } catch (ParseException unused3) {
                lValueOf = null;
            }
            if (lValueOf != null) {
                vastTimeOffset = new VastTimeOffset(VastTimeOffset.EnumC17689b.f127823b, lValueOf.longValue());
                return vastTimeOffset;
            }
        }
        return null;
    }
}
