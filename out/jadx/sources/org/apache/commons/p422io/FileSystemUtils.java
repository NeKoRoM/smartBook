package org.apache.commons.p422io;

import java.io.IOException;
import java.util.Locale;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
public class FileSystemUtils {

    /* JADX INFO: renamed from: a */
    private static final FileSystemUtils f184604a = new FileSystemUtils();

    /* JADX INFO: renamed from: b */
    private static final int f184605b;

    /* JADX INFO: renamed from: c */
    private static final String f184606c;

    static {
        int i3;
        String str = "df";
        try {
            String property = System.getProperty("os.name");
            if (property == null) {
                throw new IOException("os.name not found");
            }
            String lowerCase = property.toLowerCase(Locale.ENGLISH);
            if (lowerCase.contains("windows")) {
                i3 = 1;
            } else if (lowerCase.contains("linux") || lowerCase.contains("mpe/ix") || lowerCase.contains("freebsd") || lowerCase.contains("openbsd") || lowerCase.contains("irix") || lowerCase.contains("digital unix") || lowerCase.contains("unix") || lowerCase.contains("mac os x")) {
                i3 = 2;
            } else {
                if (lowerCase.contains("sun os") || lowerCase.contains("sunos") || lowerCase.contains("solaris")) {
                    str = "/usr/xpg4/bin/df";
                } else if (!lowerCase.contains("hp-ux") && !lowerCase.contains("aix")) {
                    i3 = 0;
                }
                i3 = 3;
            }
            f184605b = i3;
            f184606c = str;
        } catch (Exception unused) {
            i3 = -1;
        }
    }
}
