package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.persistence.FileStore;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes10.dex */
class CrashlyticsAppQualitySessionsStore {

    /* JADX INFO: renamed from: d */
    private static final FilenameFilter f89168d = new FilenameFilter() { // from class: com.google.firebase.crashlytics.internal.common.a
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return CrashlyticsAppQualitySessionsStore.m82782d(file, str);
        }
    };

    /* JADX INFO: renamed from: e */
    private static final Comparator f89169e = new Comparator() { // from class: com.google.firebase.crashlytics.internal.common.b
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return CrashlyticsAppQualitySessionsStore.m82783e((File) obj, (File) obj2);
        }
    };

    /* JADX INFO: renamed from: a */
    private final FileStore f89170a;

    /* JADX INFO: renamed from: b */
    private String f89171b = null;

    /* JADX INFO: renamed from: c */
    private String f89172c = null;

    CrashlyticsAppQualitySessionsStore(FileStore fileStore) {
        this.f89170a = fileStore;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static /* synthetic */ boolean m82782d(File file, String str) {
        return str.startsWith("aqs.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static /* synthetic */ int m82783e(File file, File file2) {
        return Long.compare(file2.lastModified(), file.lastModified());
    }

    /* JADX INFO: renamed from: f */
    private static void m82784f(FileStore fileStore, String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        try {
            fileStore.m83602q(str, "aqs." + str2).createNewFile();
        } catch (IOException e3) {
            Logger.m82701f().m82711l("Failed to persist App Quality Sessions session id.", e3);
        }
    }

    /* JADX INFO: renamed from: g */
    static String m82785g(FileStore fileStore, String str) {
        List listM83603r = fileStore.m83603r(str, f89168d);
        if (!listM83603r.isEmpty()) {
            return ((File) Collections.min(listM83603r, f89169e)).getName().substring(4);
        }
        Logger.m82701f().m82710k("Unable to read App Quality Sessions session id.");
        return null;
    }

    /* JADX INFO: renamed from: c */
    public synchronized String m82786c(String str) {
        if (Objects.equals(this.f89171b, str)) {
            return this.f89172c;
        }
        return m82785g(this.f89170a, str);
    }

    /* JADX INFO: renamed from: h */
    public synchronized void m82787h(String str) {
        if (!Objects.equals(this.f89172c, str)) {
            m82784f(this.f89170a, this.f89171b, str);
            this.f89172c = str;
        }
    }

    /* JADX INFO: renamed from: i */
    public synchronized void m82788i(String str) {
        if (!Objects.equals(this.f89171b, str)) {
            m82784f(this.f89170a, str, this.f89172c);
            this.f89171b = str;
        }
    }
}
