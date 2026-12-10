package net.lingala.zip4j.core;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.FileHeader;
import net.lingala.zip4j.model.UnzipParameters;
import net.lingala.zip4j.model.ZipModel;
import net.lingala.zip4j.model.ZipParameters;
import net.lingala.zip4j.progress.ProgressMonitor;
import net.lingala.zip4j.unzip.Unzip;
import net.lingala.zip4j.util.Zip4jUtil;
import net.lingala.zip4j.zip.ZipEngine;

/* JADX INFO: loaded from: classes11.dex */
public class ZipFile {

    /* JADX INFO: renamed from: a */
    private String f183522a;

    /* JADX INFO: renamed from: b */
    private int f183523b;

    /* JADX INFO: renamed from: c */
    private ZipModel f183524c;

    /* JADX INFO: renamed from: d */
    private ProgressMonitor f183525d;

    /* JADX INFO: renamed from: e */
    private boolean f183526e;

    /* JADX INFO: renamed from: f */
    private String f183527f;

    public ZipFile(File file) throws ZipException {
        if (file == null) {
            throw new ZipException("Input zip file parameter is not null", 1);
        }
        this.f183522a = file.getPath();
        this.f183523b = 2;
        this.f183525d = new ProgressMonitor();
        this.f183526e = false;
    }

    /* JADX INFO: renamed from: d */
    private void m161189d(File file, ZipParameters zipParameters, boolean z2) throws Throwable {
        m161190e();
        ZipModel zipModel = this.f183524c;
        if (zipModel == null) {
            throw new ZipException("internal error: zip model is null");
        }
        if (z2 && zipModel.m161449l()) {
            throw new ZipException("This is a split archive. Zip file format does not allow updating split/spanned files");
        }
        new ZipEngine(this.f183524c).m161592c(file, zipParameters, this.f183525d, this.f183526e);
    }

    /* JADX INFO: renamed from: e */
    private void m161190e() throws Throwable {
        if (this.f183524c == null) {
            if (Zip4jUtil.m161560c(this.f183522a)) {
                m161191m();
                return;
            }
            ZipModel zipModel = new ZipModel();
            this.f183524c = zipModel;
            zipModel.m161460w(this.f183522a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0056 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: m */
    private void m161191m() throws Throwable {
        RandomAccessFile randomAccessFile;
        Throwable th;
        FileNotFoundException e3;
        if (!Zip4jUtil.m161560c(this.f183522a)) {
            throw new ZipException("zip file does not exist");
        }
        if (!Zip4jUtil.m161561d(this.f183522a)) {
            throw new ZipException("no read access for the input zip file");
        }
        if (this.f183523b != 2) {
            throw new ZipException("Invalid mode");
        }
        try {
            randomAccessFile = new RandomAccessFile(new File(this.f183522a), "r");
            try {
                try {
                    if (this.f183524c == null) {
                        ZipModel zipModelM161173c = new HeaderReader(randomAccessFile).m161173c(this.f183527f);
                        this.f183524c = zipModelM161173c;
                        if (zipModelM161173c != null) {
                            zipModelM161173c.m161460w(this.f183522a);
                        }
                    }
                    try {
                        randomAccessFile.close();
                    } catch (IOException unused) {
                    }
                } catch (FileNotFoundException e4) {
                    e3 = e4;
                    throw new ZipException(e3);
                }
            } catch (Throwable th2) {
                th = th2;
                if (randomAccessFile != null) {
                    try {
                        randomAccessFile.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (FileNotFoundException e5) {
            randomAccessFile = null;
            e3 = e5;
        } catch (Throwable th3) {
            randomAccessFile = null;
            th = th3;
            if (randomAccessFile != null) {
                randomAccessFile.close();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m161192a(File file, ZipParameters zipParameters) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(file);
        m161193b(arrayList, zipParameters);
    }

    /* JADX INFO: renamed from: b */
    public void m161193b(ArrayList arrayList, ZipParameters zipParameters) throws Throwable {
        m161190e();
        if (this.f183524c == null) {
            throw new ZipException("internal error: zip model is null");
        }
        if (arrayList == null) {
            throw new ZipException("input file ArrayList is null, cannot add files");
        }
        if (!Zip4jUtil.m161558a(arrayList, 1)) {
            throw new ZipException("One or more elements in the input ArrayList is not of type File");
        }
        if (zipParameters == null) {
            throw new ZipException("input parameters are null, cannot add files to zip");
        }
        if (this.f183525d.m161486c() == 1) {
            throw new ZipException("invalid operation - Zip4j is in busy state");
        }
        if (Zip4jUtil.m161560c(this.f183522a) && this.f183524c.m161449l()) {
            throw new ZipException("Zip file already exists. Zip file format does not allow updating split/spanned files");
        }
        new ZipEngine(this.f183524c).m161591b(arrayList, zipParameters, this.f183525d, this.f183526e);
    }

    /* JADX INFO: renamed from: c */
    public void m161194c(File file, ZipParameters zipParameters) {
        if (file == null) {
            throw new ZipException("input path is null, cannot add folder to zip file");
        }
        if (zipParameters == null) {
            throw new ZipException("input parameters are null, cannot add folder to zip file");
        }
        m161189d(file, zipParameters, true);
    }

    /* JADX INFO: renamed from: f */
    public void m161195f(String str) throws Throwable {
        m161196g(str, null);
    }

    /* JADX INFO: renamed from: g */
    public void m161196g(String str, UnzipParameters unzipParameters) throws Throwable {
        if (!Zip4jUtil.m161581x(str)) {
            throw new ZipException("output path is null or invalid");
        }
        if (!Zip4jUtil.m161562e(str)) {
            throw new ZipException("invalid output path");
        }
        if (this.f183524c == null) {
            m161191m();
        }
        if (this.f183524c == null) {
            throw new ZipException("Internal error occurred when extracting zip file");
        }
        if (this.f183525d.m161486c() == 1) {
            throw new ZipException("invalid operation - Zip4j is in busy state");
        }
        new Unzip(this.f183524c).m161501e(unzipParameters, str, this.f183525d, this.f183526e);
    }

    /* JADX INFO: renamed from: h */
    public void m161197h(String str, String str2) throws Throwable {
        m161198i(str, str2, null);
    }

    /* JADX INFO: renamed from: i */
    public void m161198i(String str, String str2, UnzipParameters unzipParameters) throws Throwable {
        m161199j(str, str2, unzipParameters, null);
    }

    /* JADX INFO: renamed from: j */
    public void m161199j(String str, String str2, UnzipParameters unzipParameters, String str3) throws Throwable {
        if (!Zip4jUtil.m161581x(str)) {
            throw new ZipException("file to extract is null or empty, cannot extract file");
        }
        if (!Zip4jUtil.m161581x(str2)) {
            throw new ZipException("destination string path is empty or null, cannot extract file");
        }
        m161191m();
        FileHeader fileHeaderM161571n = Zip4jUtil.m161571n(this.f183524c, str);
        if (fileHeaderM161571n == null) {
            throw new ZipException("file header not found for given file name, cannot extract file");
        }
        if (this.f183525d.m161486c() == 1) {
            throw new ZipException("invalid operation - Zip4j is in busy state");
        }
        fileHeaderM161571n.m161338a(this.f183524c, str2, unzipParameters, str3, this.f183525d, this.f183526e);
    }

    /* JADX INFO: renamed from: k */
    public FileHeader m161200k(String str) throws Throwable {
        if (!Zip4jUtil.m161581x(str)) {
            throw new ZipException("input file name is emtpy or null, cannot get FileHeader");
        }
        m161191m();
        ZipModel zipModel = this.f183524c;
        if (zipModel == null || zipModel.m161441a() == null) {
            return null;
        }
        return Zip4jUtil.m161571n(this.f183524c, str);
    }

    /* JADX INFO: renamed from: l */
    public List m161201l() throws Throwable {
        m161191m();
        ZipModel zipModel = this.f183524c;
        if (zipModel == null || zipModel.m161441a() == null) {
            return null;
        }
        return this.f183524c.m161441a().m161284a();
    }

    /* JADX INFO: renamed from: n */
    public void m161202n(String str) throws Throwable {
        if (this.f183524c == null) {
            m161191m();
            if (this.f183524c == null) {
                throw new ZipException("Zip Model is null");
            }
        }
        if (this.f183524c.m161441a() == null || this.f183524c.m161441a().m161284a() == null) {
            throw new ZipException("invalid zip file");
        }
        for (int i3 = 0; i3 < this.f183524c.m161441a().m161284a().size(); i3++) {
            if (this.f183524c.m161441a().m161284a().get(i3) != null && ((FileHeader) this.f183524c.m161441a().m161284a().get(i3)).m161361x()) {
                ((FileHeader) this.f183524c.m161441a().m161284a().get(i3)).m161332U(str);
            }
        }
    }
}
