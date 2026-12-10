package org.apache.commons.p422io.monitor;

import com.json.C14170v8;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.attribute.FileTime;
import java.util.Objects;
import org.apache.commons.p422io.FileUtils;
import org.apache.commons.p422io.file.attribute.FileTimes;

/* JADX INFO: loaded from: classes.dex */
public class FileEntry implements Serializable {

    /* JADX INFO: renamed from: k */
    static final FileEntry[] f185140k = new FileEntry[0];

    /* JADX INFO: renamed from: b */
    private final FileEntry f185141b;

    /* JADX INFO: renamed from: c */
    private FileEntry[] f185142c;

    /* JADX INFO: renamed from: d */
    private final File f185143d;

    /* JADX INFO: renamed from: f */
    private String f185144f;

    /* JADX INFO: renamed from: g */
    private boolean f185145g;

    /* JADX INFO: renamed from: h */
    private boolean f185146h;

    /* JADX INFO: renamed from: i */
    private SerializableFileTime f185147i = SerializableFileTime.f185149c;

    /* JADX INFO: renamed from: j */
    private long f185148j;

    public FileEntry(FileEntry fileEntry, File file) {
        Objects.requireNonNull(file, C14170v8.h.f104164b);
        this.f185143d = file;
        this.f185141b = fileEntry;
        this.f185144f = file.getName();
    }

    /* JADX INFO: renamed from: a */
    public FileEntry[] m162869a() {
        FileEntry[] fileEntryArr = this.f185142c;
        return fileEntryArr != null ? fileEntryArr : f185140k;
    }

    /* JADX INFO: renamed from: b */
    public File m162870b() {
        return this.f185143d;
    }

    /* JADX INFO: renamed from: c */
    public boolean m162871c() {
        return this.f185146h;
    }

    /* JADX INFO: renamed from: d */
    public boolean m162872d() {
        return this.f185145g;
    }

    /* JADX INFO: renamed from: e */
    public FileEntry m162873e(File file) {
        return new FileEntry(this, file);
    }

    /* JADX INFO: renamed from: f */
    public boolean m162874f(File file) {
        boolean z2 = this.f185145g;
        SerializableFileTime serializableFileTime = this.f185147i;
        boolean z3 = this.f185146h;
        long j3 = this.f185148j;
        this.f185144f = file.getName();
        boolean zExists = Files.exists(file.toPath(), new LinkOption[0]);
        this.f185145g = zExists;
        this.f185146h = zExists && file.isDirectory();
        try {
            m162876i(this.f185145g ? FileUtils.m162214m(file) : FileTimes.f184751a);
        } catch (IOException unused) {
            m162877j(SerializableFileTime.f185149c);
        }
        this.f185148j = (!this.f185145g || this.f185146h) ? 0L : file.length();
        return (this.f185145g == z2 && this.f185147i.equals(serializableFileTime) && this.f185146h == z3 && this.f185148j == j3) ? false : true;
    }

    /* JADX INFO: renamed from: g */
    public void m162875g(FileEntry... fileEntryArr) {
        this.f185142c = fileEntryArr;
    }

    /* JADX INFO: renamed from: i */
    public void m162876i(FileTime fileTime) {
        m162877j(new SerializableFileTime(fileTime));
    }

    /* JADX INFO: renamed from: j */
    void m162877j(SerializableFileTime serializableFileTime) {
        this.f185147i = serializableFileTime;
    }
}
