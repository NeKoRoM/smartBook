package net.lingala.zip4j.unzip;

import java.io.File;
import java.util.ArrayList;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.CentralDirectory;
import net.lingala.zip4j.model.FileHeader;
import net.lingala.zip4j.model.UnzipParameters;
import net.lingala.zip4j.model.ZipModel;
import net.lingala.zip4j.progress.ProgressMonitor;
import net.lingala.zip4j.util.InternalZipConstants;
import net.lingala.zip4j.util.Zip4jUtil;

/* JADX INFO: loaded from: classes12.dex */
public class Unzip {

    /* JADX INFO: renamed from: a */
    private ZipModel f183753a;

    public Unzip(ZipModel zipModel) throws ZipException {
        if (zipModel == null) {
            throw new ZipException("ZipModel is null");
        }
        this.f183753a = zipModel;
    }

    /* JADX INFO: renamed from: c */
    private long m161497c(ArrayList arrayList) throws ZipException {
        if (arrayList == null) {
            throw new ZipException("fileHeaders is null, cannot calculate total work");
        }
        long jM161340c = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            FileHeader fileHeader = (FileHeader) arrayList.get(i3);
            jM161340c += (fileHeader.m161359v() == null || fileHeader.m161359v().m161436d() <= 0) ? fileHeader.m161340c() : fileHeader.m161359v().m161433a();
        }
        return jM161340c;
    }

    /* JADX INFO: renamed from: d */
    private void m161498d(FileHeader fileHeader, String str, String str2) throws ZipException {
        if (fileHeader == null || !Zip4jUtil.m161581x(str)) {
            throw new ZipException("Cannot check output directory structure...one of the parameters was null");
        }
        String strM161349l = fileHeader.m161349l();
        if (!Zip4jUtil.m161581x(str2)) {
            str2 = strM161349l;
        }
        if (Zip4jUtil.m161581x(str2)) {
            try {
                File file = new File(new File(str + str2).getParent());
                if (file.exists()) {
                    return;
                }
                file.mkdirs();
            } catch (Exception e3) {
                throw new ZipException(e3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m161499g(ArrayList arrayList, UnzipParameters unzipParameters, ProgressMonitor progressMonitor, String str) throws ZipException {
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            m161500h((FileHeader) arrayList.get(i3), str, unzipParameters, null, progressMonitor);
            if (progressMonitor.m161487d()) {
                progressMonitor.m161491h(3);
                progressMonitor.m161492i(0);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public void m161500h(FileHeader fileHeader, String str, UnzipParameters unzipParameters, String str2, ProgressMonitor progressMonitor) throws ZipException {
        if (fileHeader == null) {
            throw new ZipException("fileHeader is null");
        }
        try {
            progressMonitor.m161490g(fileHeader.m161349l());
            String str3 = InternalZipConstants.f183781b;
            if (!str.endsWith(str3)) {
                str = str + str3;
            }
            if (!fileHeader.m161360w()) {
                m161498d(fileHeader, str, str2);
                try {
                    new UnzipEngine(this.f183753a, fileHeader).m161522t(progressMonitor, str, str2, unzipParameters);
                    return;
                } catch (Exception e3) {
                    progressMonitor.m161484a(e3);
                    throw new ZipException(e3);
                }
            }
            try {
                String strM161349l = fileHeader.m161349l();
                if (Zip4jUtil.m161581x(strM161349l)) {
                    File file = new File(str + strM161349l);
                    if (file.exists()) {
                        return;
                    }
                    file.mkdirs();
                }
            } catch (Exception e4) {
                progressMonitor.m161484a(e4);
                throw new ZipException(e4);
            }
        } catch (ZipException e5) {
            progressMonitor.m161484a(e5);
            throw e5;
        } catch (Exception e6) {
            progressMonitor.m161484a(e6);
            throw new ZipException(e6);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m161501e(final UnzipParameters unzipParameters, final String str, final ProgressMonitor progressMonitor, boolean z2) throws ZipException {
        CentralDirectory centralDirectoryM161441a = this.f183753a.m161441a();
        if (centralDirectoryM161441a == null || centralDirectoryM161441a.m161284a() == null) {
            throw new ZipException("invalid central directory in zipModel");
        }
        final ArrayList arrayListM161284a = centralDirectoryM161441a.m161284a();
        progressMonitor.m161489f(1);
        progressMonitor.m161493j(m161497c(arrayListM161284a));
        progressMonitor.m161492i(1);
        if (z2) {
            new Thread("Zip4j") { // from class: net.lingala.zip4j.unzip.Unzip.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    try {
                        Unzip.this.m161499g(arrayListM161284a, unzipParameters, progressMonitor, str);
                        progressMonitor.m161485b();
                    } catch (ZipException unused) {
                    }
                }
            }.start();
        } else {
            m161499g(arrayListM161284a, unzipParameters, progressMonitor, str);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m161502f(final FileHeader fileHeader, final String str, final UnzipParameters unzipParameters, final String str2, final ProgressMonitor progressMonitor, boolean z2) {
        if (fileHeader == null) {
            throw new ZipException("fileHeader is null");
        }
        progressMonitor.m161493j(fileHeader.m161340c());
        if (z2) {
            new Thread("Zip4j") { // from class: net.lingala.zip4j.unzip.Unzip.2
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    try {
                        Unzip.this.m161500h(fileHeader, str, unzipParameters, str2, progressMonitor);
                    } catch (ZipException unused) {
                    }
                }
            }.start();
        } else {
            m161500h(fileHeader, str, unzipParameters, str2, progressMonitor);
        }
    }
}
