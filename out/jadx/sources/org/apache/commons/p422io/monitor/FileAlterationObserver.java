package org.apache.commons.p422io.monitor;

import com.json.C14170v8;
import java.io.File;
import java.io.FileFilter;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.stream.Stream;
import org.apache.commons.p422io.FileUtils;
import org.apache.commons.p422io.IOCase;

/* JADX INFO: loaded from: classes13.dex */
public class FileAlterationObserver implements Serializable {

    /* JADX INFO: renamed from: b */
    private final transient List f185135b;

    /* JADX INFO: renamed from: c */
    private final FileEntry f185136c;

    /* JADX INFO: renamed from: d */
    private final transient FileFilter f185137d;

    /* JADX INFO: renamed from: f */
    private final Comparator f185138f;

    /* JADX INFO: renamed from: org.apache.commons.io.monitor.FileAlterationObserver$1 */
    /* JADX INFO: loaded from: classes6.dex */
    static /* synthetic */ class C256491 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f185139a;

        static {
            int[] iArr = new int[IOCase.values().length];
            f185139a = iArr;
            try {
                iArr[IOCase.SYSTEM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f185139a[IOCase.INSENSITIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: j */
    private void m162854j(FileEntry fileEntry, FileEntry[] fileEntryArr, File[] fileArr) {
        FileEntry[] fileEntryArr2 = fileArr.length > 0 ? new FileEntry[fileArr.length] : FileEntry.f185140k;
        int i3 = 0;
        for (FileEntry fileEntry2 : fileEntryArr) {
            while (i3 < fileArr.length && this.f185138f.compare(fileEntry2.m162870b(), fileArr[i3]) > 0) {
                FileEntry fileEntryM162855k = m162855k(fileEntry, fileArr[i3]);
                fileEntryArr2[i3] = fileEntryM162855k;
                m162856m(fileEntryM162855k);
                i3++;
            }
            if (i3 >= fileArr.length || this.f185138f.compare(fileEntry2.m162870b(), fileArr[i3]) != 0) {
                m162854j(fileEntry2, fileEntry2.m162869a(), FileUtils.f184615i);
                m162857n(fileEntry2);
            } else {
                m162859p(fileEntry2, fileArr[i3]);
                m162854j(fileEntry2, fileEntry2.m162869a(), m162866x(fileArr[i3]));
                fileEntryArr2[i3] = fileEntry2;
                i3++;
            }
        }
        while (i3 < fileArr.length) {
            FileEntry fileEntryM162855k2 = m162855k(fileEntry, fileArr[i3]);
            fileEntryArr2[i3] = fileEntryM162855k2;
            m162856m(fileEntryM162855k2);
            i3++;
        }
        fileEntry.m162875g(fileEntryArr2);
    }

    /* JADX INFO: renamed from: k */
    private FileEntry m162855k(FileEntry fileEntry, File file) {
        FileEntry fileEntryM162873e = fileEntry.m162873e(file);
        fileEntryM162873e.m162874f(file);
        fileEntryM162873e.m162875g(m162858o(file, fileEntryM162873e));
        return fileEntryM162873e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public void m162856m(final FileEntry fileEntry) {
        this.f185135b.forEach(new Consumer() { // from class: org.apache.commons.io.monitor.e
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                FileAlterationObserver.m162862t(fileEntry, (FileAlterationListener) obj);
            }
        });
        Stream.of((Object[]) fileEntry.m162869a()).forEach(new Consumer() { // from class: org.apache.commons.io.monitor.f
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f185154b.m162856m((FileEntry) obj);
            }
        });
    }

    /* JADX INFO: renamed from: n */
    private void m162857n(final FileEntry fileEntry) {
        this.f185135b.forEach(new Consumer() { // from class: org.apache.commons.io.monitor.i
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                FileAlterationObserver.m162863u(fileEntry, (FileAlterationListener) obj);
            }
        });
    }

    /* JADX INFO: renamed from: o */
    private FileEntry[] m162858o(File file, final FileEntry fileEntry) {
        final File[] fileArrM162866x = m162866x(file);
        FileEntry[] fileEntryArr = fileArrM162866x.length > 0 ? new FileEntry[fileArrM162866x.length] : FileEntry.f185140k;
        Arrays.setAll(fileEntryArr, new IntFunction() { // from class: org.apache.commons.io.monitor.g
            @Override // java.util.function.IntFunction
            public final Object apply(int i3) {
                return this.f185155a.m162864v(fileEntry, fileArrM162866x, i3);
            }
        });
        return fileEntryArr;
    }

    /* JADX INFO: renamed from: p */
    private void m162859p(final FileEntry fileEntry, final File file) {
        if (fileEntry.m162874f(file)) {
            this.f185135b.forEach(new Consumer() { // from class: org.apache.commons.io.monitor.h
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    FileAlterationObserver.m162865w(fileEntry, file, (FileAlterationListener) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public /* synthetic */ void m162860r(FileAlterationListener fileAlterationListener) {
        fileAlterationListener.mo162842d(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public /* synthetic */ void m162861s(FileAlterationListener fileAlterationListener) {
        fileAlterationListener.mo162846h(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static /* synthetic */ void m162862t(FileEntry fileEntry, FileAlterationListener fileAlterationListener) {
        if (fileEntry.m162871c()) {
            fileAlterationListener.mo162841c(fileEntry.m162870b());
        } else {
            fileAlterationListener.mo162839a(fileEntry.m162870b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m162863u(FileEntry fileEntry, FileAlterationListener fileAlterationListener) {
        if (fileEntry.m162871c()) {
            fileAlterationListener.mo162845g(fileEntry.m162870b());
        } else {
            fileAlterationListener.mo162843e(fileEntry.m162870b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public /* synthetic */ FileEntry m162864v(FileEntry fileEntry, File[] fileArr, int i3) {
        return m162855k(fileEntry, fileArr[i3]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m162865w(FileEntry fileEntry, File file, FileAlterationListener fileAlterationListener) {
        if (fileEntry.m162871c()) {
            fileAlterationListener.mo162840b(file);
        } else {
            fileAlterationListener.mo162844f(file);
        }
    }

    /* JADX INFO: renamed from: x */
    private File[] m162866x(File file) {
        File[] fileArrListFiles = file.isDirectory() ? file.listFiles(this.f185137d) : null;
        if (fileArrListFiles == null) {
            fileArrListFiles = FileUtils.f184615i;
        }
        if (fileArrListFiles.length > 1) {
            Arrays.sort(fileArrListFiles, this.f185138f);
        }
        return fileArrListFiles;
    }

    /* JADX INFO: renamed from: i */
    public void m162867i() {
        this.f185135b.forEach(new Consumer() { // from class: org.apache.commons.io.monitor.c
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f185151b.m162860r((FileAlterationListener) obj);
            }
        });
        File fileM162870b = this.f185136c.m162870b();
        if (fileM162870b.exists()) {
            FileEntry fileEntry = this.f185136c;
            m162854j(fileEntry, fileEntry.m162869a(), m162866x(fileM162870b));
        } else if (this.f185136c.m162872d()) {
            FileEntry fileEntry2 = this.f185136c;
            m162854j(fileEntry2, fileEntry2.m162869a(), FileUtils.f184615i);
        }
        this.f185135b.forEach(new Consumer() { // from class: org.apache.commons.io.monitor.d
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f185152b.m162861s((FileAlterationListener) obj);
            }
        });
    }

    /* JADX INFO: renamed from: q */
    public File m162868q() {
        return this.f185136c.m162870b();
    }

    public String toString() {
        return getClass().getSimpleName() + "[file='" + m162868q().getPath() + "', " + this.f185137d.toString() + ", listeners=" + this.f185135b.size() + C14170v8.i.f104248e;
    }
}
