package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
final class ur1 extends C21281al {

    /* JADX INFO: renamed from: h */
    private static final Pattern f159559h = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$", 32);

    /* JADX INFO: renamed from: i */
    private static final Pattern f159560i = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$", 32);

    /* JADX INFO: renamed from: j */
    private static final Pattern f159561j = Pattern.compile("^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$", 32);

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ int f159562k = 0;

    private ur1(String str, long j3, long j4, long j5, @Nullable File file) {
        super(str, j3, j4, j5, file);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0091  */
    @Nullable
    /* JADX INFO: renamed from: a */
    public static ur1 m141754a(File file, long j3, long j4, C21618fl c21618fl) {
        File file2;
        long j5;
        String strGroup;
        File file3;
        String name = file.getName();
        if (name.endsWith(".v3.exo")) {
            file2 = file;
        } else {
            String name2 = file.getName();
            Matcher matcher = f159560i.matcher(name2);
            if (matcher.matches()) {
                String strGroup2 = matcher.group(1);
                strGroup2.getClass();
                strGroup = u12.m141325f(strGroup2);
            } else {
                matcher = f159559h.matcher(name2);
                if (matcher.matches()) {
                    strGroup = matcher.group(1);
                    strGroup.getClass();
                } else {
                    strGroup = null;
                }
            }
            if (strGroup != null) {
                File parentFile = file.getParentFile();
                if (parentFile == null) {
                    throw new IllegalStateException();
                }
                int i3 = c21618fl.m136230c(strGroup).f152007a;
                String strGroup3 = matcher.group(2);
                strGroup3.getClass();
                long j6 = Long.parseLong(strGroup3);
                String strGroup4 = matcher.group(3);
                strGroup4.getClass();
                file3 = new File(parentFile, i3 + "." + j6 + "." + Long.parseLong(strGroup4) + ".v3.exo");
                if (!file.renameTo(file3)) {
                    file3 = null;
                }
            } else {
                file3 = null;
            }
            if (file3 == null) {
                return null;
            }
            name = file3.getName();
            file2 = file3;
        }
        Matcher matcher2 = f159561j.matcher(name);
        if (!matcher2.matches()) {
            return null;
        }
        String strGroup5 = matcher2.group(1);
        strGroup5.getClass();
        String strM136224a = c21618fl.m136224a(Integer.parseInt(strGroup5));
        if (strM136224a == null) {
            return null;
        }
        long length = j3 == -1 ? file2.length() : j3;
        if (length == 0) {
            return null;
        }
        String strGroup6 = matcher2.group(2);
        strGroup6.getClass();
        long j7 = Long.parseLong(strGroup6);
        if (j4 == C16907C.TIME_UNSET) {
            String strGroup7 = matcher2.group(3);
            strGroup7.getClass();
            j5 = Long.parseLong(strGroup7);
        } else {
            j5 = j4;
        }
        return new ur1(strM136224a, j7, length, j5, file2);
    }

    /* JADX INFO: renamed from: a */
    public static ur1 m141755a(String str, long j3) {
        return new ur1(str, j3, -1L, C16907C.TIME_UNSET, null);
    }

    /* JADX INFO: renamed from: a */
    public static ur1 m141756a(String str, long j3, long j4) {
        return new ur1(str, j3, j4, C16907C.TIME_UNSET, null);
    }

    /* JADX INFO: renamed from: a */
    public final ur1 m141757a(File file, long j3) {
        if (this.f149986e) {
            return new ur1(this.f149983b, this.f149984c, this.f149985d, j3, file);
        }
        throw new IllegalStateException();
    }
}
