package com.google.firebase.crashlytics.internal.persistence;

import android.content.Context;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.ProcessDetailsProvider;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.google.firebase.crashlytics.internal.persistence.FileStore;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class FileStore {

    /* JADX INFO: renamed from: a */
    final String f89841a;

    /* JADX INFO: renamed from: b */
    private final File f89842b;

    /* JADX INFO: renamed from: c */
    private final File f89843c;

    /* JADX INFO: renamed from: d */
    private final File f89844d;

    /* JADX INFO: renamed from: e */
    private final File f89845e;

    /* JADX INFO: renamed from: f */
    private final File f89846f;

    /* JADX INFO: renamed from: g */
    private final File f89847g;

    public FileStore(Context context) {
        String str;
        String strMo83380d = ProcessDetailsProvider.f89115a.m82717e(context).mo83380d();
        this.f89841a = strMo83380d;
        File filesDir = context.getFilesDir();
        this.f89842b = filesDir;
        if (m83589y()) {
            str = ".crashlytics.v3" + File.separator + m83588x(strMo83380d);
        } else {
            str = ".com.google.firebase.crashlytics.files.v1";
        }
        File fileM83584t = m83584t(new File(filesDir, str));
        this.f89843c = fileM83584t;
        this.f89844d = m83584t(new File(fileM83584t, "open-sessions"));
        this.f89845e = m83584t(new File(fileM83584t, "reports"));
        this.f89846f = m83584t(new File(fileM83584t, "priority-reports"));
        this.f89847g = m83584t(new File(fileM83584t, "native-reports"));
    }

    /* JADX INFO: renamed from: b */
    private void m83580b(String str) {
        File file = new File(this.f89842b, str);
        if (file.exists() && m83586v(file)) {
            Logger.m82701f().m82702b("Deleted previous Crashlytics file system: " + file.getPath());
        }
    }

    /* JADX INFO: renamed from: c */
    private void m83581c(final String str) {
        String[] list;
        if (!this.f89842b.exists() || (list = this.f89842b.list(new FilenameFilter() { // from class: v.e
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str2) {
                return FileStore.m83583s(str, file, str2);
            }
        })) == null) {
            return;
        }
        for (String str2 : list) {
            m83580b(str2);
        }
    }

    /* JADX INFO: renamed from: p */
    private File m83582p(String str) {
        return m83585u(new File(this.f89844d, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static /* synthetic */ boolean m83583s(String str, File file, String str2) {
        return str2.startsWith(str);
    }

    /* JADX INFO: renamed from: t */
    private static synchronized File m83584t(File file) {
        try {
            if (file.exists()) {
                if (file.isDirectory()) {
                    return file;
                }
                Logger.m82701f().m82702b("Unexpected non-directory file: " + file + "; deleting file and creating new directory.");
                file.delete();
            }
            if (!file.mkdirs()) {
                Logger.m82701f().m82704d("Could not create Crashlytics-specific directory: " + file);
            }
            return file;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: u */
    private static File m83585u(File file) {
        file.mkdirs();
        return file;
    }

    /* JADX INFO: renamed from: v */
    static boolean m83586v(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                m83586v(file2);
            }
        }
        return file.delete();
    }

    /* JADX INFO: renamed from: w */
    private static List m83587w(Object[] objArr) {
        return objArr == null ? Collections.emptyList() : Arrays.asList(objArr);
    }

    /* JADX INFO: renamed from: x */
    static String m83588x(String str) {
        return str.length() > 40 ? CommonUtils.m82777z(str) : str.replaceAll("[^a-zA-Z0-9.]", "_");
    }

    /* JADX INFO: renamed from: y */
    private boolean m83589y() {
        return !this.f89841a.isEmpty();
    }

    /* JADX INFO: renamed from: d */
    public void m83590d() {
        m83580b(".com.google.firebase.crashlytics");
        m83580b(".com.google.firebase.crashlytics-ndk");
        if (m83589y()) {
            m83580b(".com.google.firebase.crashlytics.files.v1");
            m83581c(".com.google.firebase.crashlytics.files.v2" + File.pathSeparator);
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean m83591e(String str) {
        return m83586v(new File(this.f89844d, str));
    }

    /* JADX INFO: renamed from: f */
    public List m83592f() {
        return m83587w(this.f89844d.list());
    }

    /* JADX INFO: renamed from: g */
    public File m83593g(String str) {
        return new File(this.f89843c, str);
    }

    /* JADX INFO: renamed from: h */
    public List m83594h(FilenameFilter filenameFilter) {
        return m83587w(this.f89843c.listFiles(filenameFilter));
    }

    /* JADX INFO: renamed from: i */
    public File m83595i(String str) {
        return new File(this.f89847g, str);
    }

    /* JADX INFO: renamed from: j */
    public List m83596j() {
        return m83587w(this.f89847g.listFiles());
    }

    /* JADX INFO: renamed from: k */
    public File m83597k(String str) {
        return m83585u(new File(m83582p(str), "native"));
    }

    /* JADX INFO: renamed from: l */
    public File m83598l(String str) {
        return new File(this.f89846f, str);
    }

    /* JADX INFO: renamed from: m */
    public List m83599m() {
        return m83587w(this.f89846f.listFiles());
    }

    /* JADX INFO: renamed from: n */
    public File m83600n(String str) {
        return new File(this.f89845e, str);
    }

    /* JADX INFO: renamed from: o */
    public List m83601o() {
        return m83587w(this.f89845e.listFiles());
    }

    /* JADX INFO: renamed from: q */
    public File m83602q(String str, String str2) {
        return new File(m83582p(str), str2);
    }

    /* JADX INFO: renamed from: r */
    public List m83603r(String str, FilenameFilter filenameFilter) {
        return m83587w(m83582p(str).listFiles(filenameFilter));
    }
}
