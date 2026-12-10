package net.lingala.zip4j.zip;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.HashMap;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.EndCentralDirRecord;
import net.lingala.zip4j.model.FileHeader;
import net.lingala.zip4j.model.ZipModel;
import net.lingala.zip4j.model.ZipParameters;
import net.lingala.zip4j.p413io.SplitOutputStream;
import net.lingala.zip4j.p413io.ZipOutputStream;
import net.lingala.zip4j.progress.ProgressMonitor;
import net.lingala.zip4j.util.ArchiveMaintainer;
import net.lingala.zip4j.util.CRCUtil;
import net.lingala.zip4j.util.Zip4jUtil;

/* JADX INFO: loaded from: classes10.dex */
public class ZipEngine {

    /* JADX INFO: renamed from: a */
    private ZipModel f183782a;

    public ZipEngine(ZipModel zipModel) throws ZipException {
        if (zipModel == null) {
            throw new ZipException("zip model is null in ZipEngine constructor");
        }
        this.f183782a = zipModel;
    }

    /* JADX INFO: renamed from: d */
    private long m161585d(ArrayList arrayList, ZipParameters zipParameters) throws ZipException {
        if (arrayList == null) {
            throw new ZipException("file list is null, cannot calculate total work");
        }
        long jM161573p = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if ((arrayList.get(i3) instanceof File) && ((File) arrayList.get(i3)).exists()) {
                jM161573p += (zipParameters.m161471n() && zipParameters.m161465e() == 0) ? Zip4jUtil.m161573p((File) arrayList.get(i3)) * 2 : Zip4jUtil.m161573p((File) arrayList.get(i3));
                if (this.f183782a.m161441a() != null && this.f183782a.m161441a().m161284a() != null && this.f183782a.m161441a().m161284a().size() > 0) {
                    FileHeader fileHeaderM161571n = Zip4jUtil.m161571n(this.f183782a, Zip4jUtil.m161579v(((File) arrayList.get(i3)).getAbsolutePath(), zipParameters.m161468i(), zipParameters.m161464d()));
                    if (fileHeaderM161571n != null) {
                        jM161573p += Zip4jUtil.m161573p(new File(this.f183782a.m161448i())) - fileHeaderM161571n.m161340c();
                    }
                }
            }
        }
        return jM161573p;
    }

    /* JADX INFO: renamed from: e */
    private void m161586e(ZipParameters zipParameters) throws ZipException {
        if (zipParameters == null) {
            throw new ZipException("cannot validate zip parameters");
        }
        if (zipParameters.m161463c() != 0 && zipParameters.m161463c() != 8) {
            throw new ZipException("unsupported compression type");
        }
        if (zipParameters.m161463c() == 8 && zipParameters.m161462b() < 0 && zipParameters.m161462b() > 9) {
            throw new ZipException("invalid compression level. compression level dor deflate should be in the range of 0-9");
        }
        if (!zipParameters.m161471n()) {
            zipParameters.m161475r(-1);
            zipParameters.m161480w(-1);
        } else {
            if (zipParameters.m161465e() != 0 && zipParameters.m161465e() != 99) {
                throw new ZipException("unsupported encryption method");
            }
            if (!Zip4jUtil.m161581x(zipParameters.m161467h())) {
                throw new ZipException("input password is empty or null");
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private EndCentralDirRecord m161587f() {
        EndCentralDirRecord endCentralDirRecord = new EndCentralDirRecord();
        endCentralDirRecord.m161302n(101010256L);
        endCentralDirRecord.m161299k(0);
        endCentralDirRecord.m161304p(0);
        endCentralDirRecord.m161305q(0);
        endCentralDirRecord.m161301m(0L);
        return endCentralDirRecord;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:82:0x0115 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x011c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:? A[SYNTHETIC] */
    /* JADX INFO: renamed from: g */
    public void m161588g(ArrayList arrayList, ZipParameters zipParameters, ProgressMonitor progressMonitor) throws Throwable {
        ZipOutputStream zipOutputStream;
        if (arrayList == null || zipParameters == null) {
            throw new ZipException("one of the input parameters is null when adding files");
        }
        if (arrayList.size() <= 0) {
            throw new ZipException("no files to add");
        }
        if (this.f183782a.m161442b() == null) {
            this.f183782a.m161452o(m161587f());
        }
        FileInputStream fileInputStream = null;
        try {
            try {
                m161586e(zipParameters);
                m161590i(arrayList, zipParameters, progressMonitor);
                boolean zM161560c = Zip4jUtil.m161560c(this.f183782a.m161448i());
                SplitOutputStream splitOutputStream = new SplitOutputStream(new File(this.f183782a.m161448i()), this.f183782a.m161445e());
                zipOutputStream = new ZipOutputStream(splitOutputStream, this.f183782a);
                if (zM161560c) {
                    try {
                        if (this.f183782a.m161442b() == null) {
                            throw new ZipException("invalid end of central directory record");
                        }
                        splitOutputStream.seek(this.f183782a.m161442b().m161292d());
                    } catch (ZipException e3) {
                        e = e3;
                        progressMonitor.m161484a(e);
                        throw e;
                    } catch (Exception e4) {
                        e = e4;
                        progressMonitor.m161484a(e);
                        throw new ZipException(e);
                    } catch (Throwable th) {
                        th = th;
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        if (zipOutputStream != null) {
                            throw th;
                        }
                        try {
                            zipOutputStream.close();
                            throw th;
                        } catch (IOException unused2) {
                            throw th;
                        }
                    }
                }
                byte[] bArr = new byte[4096];
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (zipParameters.m161471n() && zipParameters.m161465e() == 0) {
                        progressMonitor.m161489f(3);
                        zipParameters.m161483z((int) CRCUtil.m161541a(((File) arrayList.get(i3)).getAbsolutePath(), progressMonitor));
                        progressMonitor.m161489f(0);
                    }
                    zipOutputStream.mo161262l((File) arrayList.get(i3), zipParameters);
                    if (((File) arrayList.get(i3)).isDirectory()) {
                        zipOutputStream.mo161260a();
                    } else {
                        FileInputStream fileInputStream2 = new FileInputStream((File) arrayList.get(i3));
                        while (true) {
                            try {
                                int i4 = fileInputStream2.read(bArr);
                                if (i4 == -1) {
                                    break;
                                }
                                zipOutputStream.write(bArr, 0, i4);
                                progressMonitor.m161494k(i4);
                            } catch (ZipException e5) {
                                e = e5;
                                progressMonitor.m161484a(e);
                                throw e;
                            } catch (Exception e6) {
                                e = e6;
                                progressMonitor.m161484a(e);
                                throw new ZipException(e);
                            } catch (Throwable th2) {
                                th = th2;
                                fileInputStream = fileInputStream2;
                                if (fileInputStream != null) {
                                    fileInputStream.close();
                                }
                                if (zipOutputStream != null) {
                                    throw th;
                                }
                                zipOutputStream.close();
                                throw th;
                            }
                        }
                        zipOutputStream.mo161260a();
                        fileInputStream2.close();
                        fileInputStream = fileInputStream2;
                    }
                }
                zipOutputStream.mo161261e();
                progressMonitor.m161485b();
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException unused3) {
                    }
                }
                try {
                    zipOutputStream.close();
                } catch (IOException unused4) {
                }
            } catch (Throwable th3) {
                th = th3;
                zipOutputStream = null;
            }
        } catch (ZipException e7) {
            e = e7;
        } catch (Exception e8) {
            e = e8;
        } catch (Throwable th4) {
            th = th4;
            zipOutputStream = null;
        }
    }

    /* JADX INFO: renamed from: h */
    private RandomAccessFile m161589h() throws ZipException {
        String strM161448i = this.f183782a.m161448i();
        if (!Zip4jUtil.m161581x(strM161448i)) {
            throw new ZipException("invalid output path");
        }
        try {
            File file = new File(strM161448i);
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            return new RandomAccessFile(file, "rw");
        } catch (FileNotFoundException e3) {
            throw new ZipException(e3);
        }
    }

    /* JADX INFO: renamed from: i */
    private void m161590i(ArrayList arrayList, ZipParameters zipParameters, ProgressMonitor progressMonitor) {
        ZipModel zipModel = this.f183782a;
        if (zipModel == null || zipModel.m161441a() == null || this.f183782a.m161441a().m161284a() == null || this.f183782a.m161441a().m161284a().size() <= 0) {
            return;
        }
        RandomAccessFile randomAccessFileM161589h = null;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            try {
                try {
                    FileHeader fileHeaderM161571n = Zip4jUtil.m161571n(this.f183782a, Zip4jUtil.m161579v(((File) arrayList.get(i3)).getAbsolutePath(), zipParameters.m161468i(), zipParameters.m161464d()));
                    if (fileHeaderM161571n != null) {
                        if (randomAccessFileM161589h != null) {
                            randomAccessFileM161589h.close();
                            randomAccessFileM161589h = null;
                        }
                        ArchiveMaintainer archiveMaintainer = new ArchiveMaintainer();
                        progressMonitor.m161489f(2);
                        HashMap mapM161540f = archiveMaintainer.m161540f(this.f183782a, fileHeaderM161571n, progressMonitor);
                        if (progressMonitor.m161487d()) {
                            progressMonitor.m161491h(3);
                            progressMonitor.m161492i(0);
                            if (randomAccessFileM161589h != null) {
                                try {
                                    randomAccessFileM161589h.close();
                                    return;
                                } catch (IOException unused) {
                                    return;
                                }
                            }
                            return;
                        }
                        progressMonitor.m161489f(0);
                        if (randomAccessFileM161589h == null) {
                            randomAccessFileM161589h = m161589h();
                            if (mapM161540f != null && mapM161540f.get("offsetCentralDir") != null) {
                                try {
                                    long j3 = Long.parseLong((String) mapM161540f.get("offsetCentralDir"));
                                    if (j3 >= 0) {
                                        randomAccessFileM161589h.seek(j3);
                                    }
                                } catch (NumberFormatException unused2) {
                                    throw new ZipException("NumberFormatException while parsing offset central directory. Cannot update already existing file header");
                                } catch (Exception unused3) {
                                    throw new ZipException("Error while parsing offset central directory. Cannot update already existing file header");
                                }
                            }
                        } else {
                            continue;
                        }
                    }
                } catch (Throwable th) {
                    if (randomAccessFileM161589h != null) {
                        try {
                            randomAccessFileM161589h.close();
                        } catch (IOException unused4) {
                        }
                    }
                    throw th;
                }
            } catch (IOException e3) {
                throw new ZipException(e3);
            }
        }
        if (randomAccessFileM161589h != null) {
            try {
                randomAccessFileM161589h.close();
            } catch (IOException unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m161591b(final ArrayList arrayList, final ZipParameters zipParameters, final ProgressMonitor progressMonitor, boolean z2) {
        if (arrayList == null || zipParameters == null) {
            throw new ZipException("one of the input parameters is null when adding files");
        }
        if (arrayList.size() <= 0) {
            throw new ZipException("no files to add");
        }
        progressMonitor.m161493j(m161585d(arrayList, zipParameters));
        progressMonitor.m161489f(0);
        progressMonitor.m161492i(1);
        progressMonitor.m161491h(1);
        if (z2) {
            new Thread("Zip4j") { // from class: net.lingala.zip4j.zip.ZipEngine.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() throws Throwable {
                    try {
                        ZipEngine.this.m161588g(arrayList, zipParameters, progressMonitor);
                    } catch (ZipException unused) {
                    }
                }
            }.start();
        } else {
            m161588g(arrayList, zipParameters, progressMonitor);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m161592c(File file, ZipParameters zipParameters, ProgressMonitor progressMonitor, boolean z2) {
        String absolutePath;
        if (file == null || zipParameters == null) {
            throw new ZipException("one of the input parameters is null, cannot add folder to zip");
        }
        if (!Zip4jUtil.m161560c(file.getAbsolutePath())) {
            throw new ZipException("input folder does not exist");
        }
        if (!file.isDirectory()) {
            throw new ZipException("input file is not a folder, user addFileToZip method to add files");
        }
        if (!Zip4jUtil.m161561d(file.getAbsolutePath())) {
            throw new ZipException("cannot read folder: " + file.getAbsolutePath());
        }
        if (zipParameters.m161472o()) {
            absolutePath = file.getParentFile() != null ? file.getParentFile().getAbsolutePath() : "";
        } else {
            absolutePath = file.getAbsolutePath();
        }
        zipParameters.m161478u(absolutePath);
        m161591b(Zip4jUtil.m161575r(file, zipParameters.m161473p()), zipParameters, progressMonitor, z2);
    }
}
