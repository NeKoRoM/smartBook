package androidx.media3.common;

import androidx.media3.common.util.UnstableApi;
import java.util.HashSet;

/* JADX INFO: loaded from: classes5.dex */
@UnstableApi
public final class MediaLibraryInfo {

    /* JADX INFO: renamed from: a */
    private static final HashSet f39169a = new HashSet();

    /* JADX INFO: renamed from: b */
    private static String f39170b = "media3.common";

    /* JADX INFO: renamed from: a */
    public static synchronized void m32026a(String str) {
        if (f39169a.add(str)) {
            f39170b += ", " + str;
        }
    }

    /* JADX INFO: renamed from: b */
    public static synchronized String m32027b() {
        return f39170b;
    }
}
