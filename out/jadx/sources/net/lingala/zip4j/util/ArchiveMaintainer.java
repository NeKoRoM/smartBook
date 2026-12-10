package net.lingala.zip4j.util;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.HashMap;
import net.lingala.zip4j.core.HeaderReader;
import net.lingala.zip4j.core.HeaderWriter;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.FileHeader;
import net.lingala.zip4j.model.LocalFileHeader;
import net.lingala.zip4j.model.ZipModel;
import net.lingala.zip4j.p413io.SplitOutputStream;
import net.lingala.zip4j.progress.ProgressMonitor;

/* JADX INFO: loaded from: classes11.dex */
public class ArchiveMaintainer {

    /* JADX INFO: renamed from: net.lingala.zip4j.util.ArchiveMaintainer$1 */
    /* JADX INFO: loaded from: classes3.dex */
    class C253651 extends Thread {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ZipModel f183772b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ FileHeader f183773c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ ProgressMonitor f183774d;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ ArchiveMaintainer f183775f;

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws Throwable {
            try {
                this.f183775f.m161540f(this.f183772b, this.f183773c, this.f183774d);
                this.f183774d.m161485b();
            } catch (ZipException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: net.lingala.zip4j.util.ArchiveMaintainer$2 */
    class C253662 extends Thread {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ZipModel f183776b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ File f183777c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ ProgressMonitor f183778d;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ ArchiveMaintainer f183779f;

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws Throwable {
            try {
                this.f183779f.m161532e(this.f183776b, this.f183777c, this.f183778d);
            } catch (ZipException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m161529b(RandomAccessFile randomAccessFile, OutputStream outputStream, long j3, long j4, ProgressMonitor progressMonitor) throws ZipException {
        if (randomAccessFile == null || outputStream == null) {
            throw new ZipException("input or output stream is null, cannot copy file");
        }
        long j5 = 0;
        if (j3 < 0) {
            throw new ZipException("starting offset is negative, cannot copy file");
        }
        if (j4 < 0) {
            throw new ZipException("end offset is negative, cannot copy file");
        }
        if (j3 > j4) {
            throw new ZipException("start offset is greater than end offset, cannot copy file");
        }
        if (j3 == j4) {
            return;
        }
        if (progressMonitor.m161487d()) {
            progressMonitor.m161491h(3);
            progressMonitor.m161492i(0);
            return;
        }
        try {
            randomAccessFile.seek(j3);
            long j6 = j4 - j3;
            byte[] bArr = j6 < PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM ? new byte[(int) j6] : new byte[4096];
            while (true) {
                int i3 = randomAccessFile.read(bArr);
                if (i3 == -1) {
                    return;
                }
                outputStream.write(bArr, 0, i3);
                long j7 = i3;
                progressMonitor.m161494k(j7);
                if (progressMonitor.m161487d()) {
                    progressMonitor.m161491h(3);
                    return;
                }
                j5 += j7;
                if (j5 == j6) {
                    return;
                }
                if (((long) bArr.length) + j5 > j6) {
                    bArr = new byte[(int) (j6 - j5)];
                }
            }
        } catch (IOException e3) {
            throw new ZipException(e3);
        } catch (Exception e4) {
            throw new ZipException(e4);
        }
    }

    /* JADX INFO: renamed from: c */
    private RandomAccessFile m161530c(ZipModel zipModel, String str) throws ZipException {
        if (zipModel == null || !Zip4jUtil.m161581x(zipModel.m161448i())) {
            throw new ZipException("input parameter is null in getFilePointer, cannot create file handler to remove file");
        }
        try {
            return new RandomAccessFile(new File(zipModel.m161448i()), str);
        } catch (FileNotFoundException e3) {
            throw new ZipException(e3);
        }
    }

    /* JADX INFO: renamed from: d */
    private RandomAccessFile m161531d(ZipModel zipModel, int i3) throws ZipException {
        String strM161448i;
        if (zipModel == null) {
            throw new ZipException("zip model is null, cannot create split file handler");
        }
        if (i3 < 0) {
            throw new ZipException("invlaid part number, cannot create split file handler");
        }
        try {
            String strM161448i2 = zipModel.m161448i();
            if (i3 == zipModel.m161442b().m161290b()) {
                strM161448i = zipModel.m161448i();
            } else if (i3 >= 9) {
                strM161448i = strM161448i2.substring(0, strM161448i2.lastIndexOf(".")) + ".z" + (i3 + 1);
            } else {
                strM161448i = strM161448i2.substring(0, strM161448i2.lastIndexOf(".")) + ".z0" + (i3 + 1);
            }
            File file = new File(strM161448i);
            if (Zip4jUtil.m161559b(file)) {
                return new RandomAccessFile(file, "r");
            }
            throw new ZipException("split file does not exist: " + strM161448i);
        } catch (FileNotFoundException e3) {
            throw new ZipException(e3);
        } catch (Exception e4) {
            throw new ZipException(e4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:131:0x0184 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x018b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0087  */
    /* JADX INFO: renamed from: e */
    public void m161532e(ZipModel zipModel, File file, ProgressMonitor progressMonitor) throws Throwable {
        RandomAccessFile randomAccessFileM161531d;
        int i3;
        long j3;
        int i4;
        boolean z2;
        ArchiveMaintainer archiveMaintainer = this;
        if (zipModel == null) {
            ZipException zipException = new ZipException("one of the input parameters is null, cannot merge split zip file");
            progressMonitor.m161484a(zipException);
            throw zipException;
        }
        if (!zipModel.m161449l()) {
            ZipException zipException2 = new ZipException("archive not a split zip file");
            progressMonitor.m161484a(zipException2);
            throw zipException2;
        }
        ArrayList arrayList = new ArrayList();
        OutputStream outputStream = null;
        RandomAccessFile randomAccessFile = null;
        outputStream = null;
        try {
            try {
                int iM161290b = zipModel.m161442b().m161290b();
                if (iM161290b > 0) {
                    OutputStream outputStreamM161533g = archiveMaintainer.m161533g(file);
                    long j4 = 0;
                    long jLongValue = 0;
                    boolean z3 = false;
                    int i5 = 0;
                    while (i5 <= iM161290b) {
                        try {
                            randomAccessFileM161531d = archiveMaintainer.m161531d(zipModel, i5);
                            try {
                                Long l2 = new Long(randomAccessFileM161531d.length());
                                if (i5 == 0) {
                                    try {
                                        if (zipModel.m161441a() == null || zipModel.m161441a().m161284a() == null || zipModel.m161441a().m161284a().size() <= 0) {
                                            j3 = jLongValue;
                                            i3 = 0;
                                        } else {
                                            byte[] bArr = new byte[4];
                                            randomAccessFileM161531d.seek(j4);
                                            randomAccessFileM161531d.read(bArr);
                                            i3 = 0;
                                            j3 = jLongValue;
                                            if (Raw.m161544c(bArr, 0) == 134695760) {
                                                i4 = 4;
                                                z2 = true;
                                            }
                                        }
                                        z2 = z3;
                                        i4 = 0;
                                    } catch (IOException e3) {
                                        e = e3;
                                    } catch (Exception e4) {
                                        e = e4;
                                        progressMonitor.m161484a(e);
                                        throw new ZipException(e);
                                    } catch (Throwable th) {
                                        th = th;
                                        outputStream = outputStreamM161533g;
                                        if (outputStream != null) {
                                            try {
                                                outputStream.close();
                                            } catch (IOException unused) {
                                            }
                                        }
                                        if (randomAccessFileM161531d == null) {
                                            throw th;
                                        }
                                        try {
                                            randomAccessFileM161531d.close();
                                            throw th;
                                        } catch (IOException unused2) {
                                            throw th;
                                        }
                                    }
                                } else {
                                    j3 = jLongValue;
                                    i3 = 0;
                                    z2 = z3;
                                    i4 = 0;
                                }
                                if (i5 == iM161290b) {
                                    l2 = new Long(zipModel.m161442b().m161292d());
                                }
                                Long l3 = l2;
                                long j5 = i4;
                                long j6 = j3;
                                int i6 = i5;
                                try {
                                    try {
                                        m161529b(randomAccessFileM161531d, outputStreamM161533g, j5, l3.longValue(), progressMonitor);
                                        jLongValue = j6 + (l3.longValue() - j5);
                                        if (progressMonitor.m161487d()) {
                                            progressMonitor.m161491h(3);
                                            progressMonitor.m161492i(i3);
                                            if (outputStreamM161533g != null) {
                                                try {
                                                    outputStreamM161533g.close();
                                                } catch (IOException unused3) {
                                                }
                                            }
                                            try {
                                                randomAccessFileM161531d.close();
                                                return;
                                            } catch (IOException unused4) {
                                                return;
                                            }
                                        }
                                        arrayList.add(l3);
                                        try {
                                            randomAccessFileM161531d.close();
                                        } catch (IOException unused5) {
                                        }
                                        i5 = i6 + 1;
                                        j4 = 0;
                                        archiveMaintainer = this;
                                        z3 = z2;
                                        randomAccessFile = randomAccessFileM161531d;
                                    } catch (IOException e5) {
                                        e = e5;
                                    }
                                } catch (Exception e6) {
                                    e = e6;
                                    progressMonitor.m161484a(e);
                                    throw new ZipException(e);
                                } catch (Throwable th2) {
                                    th = th2;
                                    outputStream = outputStreamM161533g;
                                    randomAccessFileM161531d = randomAccessFileM161531d;
                                    if (outputStream != null) {
                                        outputStream.close();
                                    }
                                    if (randomAccessFileM161531d == null) {
                                        throw th;
                                    }
                                    randomAccessFileM161531d.close();
                                    throw th;
                                }
                            } catch (IOException e7) {
                                e = e7;
                            } catch (Exception e8) {
                                e = e8;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } catch (IOException e9) {
                            e = e9;
                            progressMonitor.m161484a(e);
                            throw new ZipException(e);
                        } catch (Exception e10) {
                            e = e10;
                            progressMonitor.m161484a(e);
                            throw new ZipException(e);
                        } catch (Throwable th4) {
                            th = th4;
                            randomAccessFileM161531d = randomAccessFile;
                            outputStream = outputStreamM161533g;
                            if (outputStream != null) {
                                outputStream.close();
                            }
                            if (randomAccessFileM161531d == null) {
                                throw th;
                            }
                            randomAccessFileM161531d.close();
                            throw th;
                        }
                    }
                    long j7 = jLongValue;
                    ZipModel zipModel2 = (ZipModel) zipModel.clone();
                    zipModel2.m161442b().m161301m(j7);
                    try {
                        m161539m(zipModel2, arrayList, z3);
                        new HeaderWriter().m161185e(zipModel2, outputStreamM161533g);
                        progressMonitor.m161485b();
                        if (outputStreamM161533g != null) {
                            try {
                                outputStreamM161533g.close();
                            } catch (IOException unused6) {
                            }
                        }
                        if (randomAccessFile != null) {
                            try {
                                randomAccessFile.close();
                                return;
                            } catch (IOException unused7) {
                                return;
                            }
                        }
                        return;
                    } catch (IOException e11) {
                        e = e11;
                        progressMonitor.m161484a(e);
                        throw new ZipException(e);
                    } catch (Exception e12) {
                        e = e12;
                        progressMonitor.m161484a(e);
                        throw new ZipException(e);
                    } catch (Throwable th5) {
                        th = th5;
                        randomAccessFileM161531d = randomAccessFile;
                        outputStream = outputStreamM161533g;
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        if (randomAccessFileM161531d == null) {
                            throw th;
                        }
                        randomAccessFileM161531d.close();
                        throw th;
                    }
                }
                try {
                    throw new ZipException("corrupt zip model, archive not a split zip file");
                } catch (IOException e13) {
                    e = e13;
                } catch (Exception e14) {
                    e = e14;
                    progressMonitor.m161484a(e);
                    throw new ZipException(e);
                } catch (Throwable th6) {
                    th = th6;
                    randomAccessFileM161531d = null;
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    if (randomAccessFileM161531d == null) {
                        throw th;
                    }
                    randomAccessFileM161531d.close();
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (IOException e15) {
            e = e15;
        } catch (Exception e16) {
            e = e16;
        } catch (Throwable th8) {
            th = th8;
        }
        progressMonitor.m161484a(e);
        throw new ZipException(e);
    }

    /* JADX INFO: renamed from: g */
    private OutputStream m161533g(File file) throws ZipException {
        if (file == null) {
            throw new ZipException("outFile is null, cannot create outputstream");
        }
        try {
            return new FileOutputStream(file);
        } catch (FileNotFoundException e3) {
            throw new ZipException(e3);
        } catch (Exception e4) {
            throw new ZipException(e4);
        }
    }

    /* JADX INFO: renamed from: h */
    private void m161534h(File file, String str) throws ZipException {
        if (!file.delete()) {
            throw new ZipException("cannot delete old zip file");
        }
        if (!new File(str).renameTo(file)) {
            throw new ZipException("cannot rename modified zip file");
        }
    }

    /* JADX INFO: renamed from: i */
    private void m161535i(ZipModel zipModel) throws ZipException {
        try {
            if (zipModel == null) {
                throw new ZipException("zip model is null - cannot update end of central directory for split zip model");
            }
            if (zipModel.m161441a() == null) {
                throw new ZipException("corrupt zip model - getCentralDirectory, cannot update split zip model");
            }
            zipModel.m161442b().m161299k(0);
            zipModel.m161442b().m161300l(0);
            zipModel.m161442b().m161304p(zipModel.m161441a().m161284a().size());
            zipModel.m161442b().m161305q(zipModel.m161441a().m161284a().size());
        } catch (ZipException e3) {
            throw e3;
        } catch (Exception e4) {
            throw new ZipException(e4);
        }
    }

    /* JADX INFO: renamed from: j */
    private void m161536j(ZipModel zipModel, ArrayList arrayList, boolean z2) throws ZipException {
        try {
            if (zipModel.m161441a() == null) {
                throw new ZipException("corrupt zip model - getCentralDirectory, cannot update split zip model");
            }
            int size = zipModel.m161441a().m161284a().size();
            int i3 = z2 ? 4 : 0;
            for (int i4 = 0; i4 < size; i4++) {
                long jLongValue = 0;
                for (int i5 = 0; i5 < ((FileHeader) zipModel.m161441a().m161284a().get(i4)).m161344g(); i5++) {
                    jLongValue += ((Long) arrayList.get(i5)).longValue();
                }
                ((FileHeader) zipModel.m161441a().m161284a().get(i4)).m161331T((((FileHeader) zipModel.m161441a().m161284a().get(i4)).m161353p() + jLongValue) - ((long) i3));
                ((FileHeader) zipModel.m161441a().m161284a().get(i4)).m161318G(0);
            }
        } catch (ZipException e3) {
            throw e3;
        } catch (Exception e4) {
            throw new ZipException(e4);
        }
    }

    /* JADX INFO: renamed from: k */
    private void m161537k(ZipModel zipModel, ArrayList arrayList) throws ZipException {
        if (zipModel == null) {
            throw new ZipException("zip model is null, cannot update split Zip64 end of central directory locator");
        }
        if (zipModel.m161446f() == null) {
            return;
        }
        zipModel.m161446f().m161414d(0);
        long jLongValue = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            jLongValue += ((Long) arrayList.get(i3)).longValue();
        }
        zipModel.m161446f().m161415e(zipModel.m161446f().m161412b() + jLongValue);
        zipModel.m161446f().m161417g(1);
    }

    /* JADX INFO: renamed from: l */
    private void m161538l(ZipModel zipModel, ArrayList arrayList) throws ZipException {
        if (zipModel == null) {
            throw new ZipException("zip model is null, cannot update split Zip64 end of central directory record");
        }
        if (zipModel.m161447h() == null) {
            return;
        }
        zipModel.m161447h().m161423f(0);
        zipModel.m161447h().m161424g(0);
        zipModel.m161447h().m161430m(zipModel.m161442b().m161294f());
        long jLongValue = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            jLongValue += ((Long) arrayList.get(i3)).longValue();
        }
        zipModel.m161447h().m161425h(zipModel.m161447h().m161419b() + jLongValue);
    }

    /* JADX INFO: renamed from: m */
    private void m161539m(ZipModel zipModel, ArrayList arrayList, boolean z2) throws ZipException {
        if (zipModel == null) {
            throw new ZipException("zip model is null, cannot update split zip model");
        }
        zipModel.m161455r(false);
        m161536j(zipModel, arrayList, z2);
        m161535i(zipModel);
        if (zipModel.m161450m()) {
            m161537k(zipModel, arrayList);
            m161538l(zipModel, arrayList);
        }
    }

    /* JADX WARN: Code duplicated, block: B:234:0x0426 A[Catch: IOException -> 0x042a, TRY_LEAVE, TryCatch #20 {IOException -> 0x042a, blocks: (B:232:0x0421, B:234:0x0426), top: B:248:0x0421 }] */
    /* JADX WARN: Code duplicated, block: B:239:0x0432  */
    /* JADX WARN: Code duplicated, block: B:240:0x0436  */
    /* JADX WARN: Code duplicated, block: B:248:0x0421 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x016e: MOVE (r8 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY]), block:B:71:0x016c */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x0176: MOVE (r8 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY]), block:B:74:0x0176 */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x017e: MOVE (r8 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY]), block:B:77:0x017e */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x0418: MOVE (r2 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY]), block:B:228:0x0418 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v35 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v42 */
    /* JADX WARN: Type inference failed for: r14v5, types: [java.io.RandomAccessFile] */
    /* JADX WARN: Type inference failed for: r14v57 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v80 */
    /* JADX WARN: Type inference failed for: r2v81 */
    /* JADX WARN: Type inference failed for: r2v82 */
    /* JADX WARN: Type inference failed for: r2v83 */
    /* JADX WARN: Type inference failed for: r2v84 */
    /* JADX WARN: Type inference failed for: r31v0, types: [net.lingala.zip4j.util.ArchiveMaintainer] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v71 */
    /* JADX WARN: Type inference failed for: r3v72 */
    /* JADX WARN: Type inference failed for: r3v73 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX INFO: renamed from: f */
    public HashMap m161540f(ZipModel zipModel, FileHeader fileHeader, ProgressMonitor progressMonitor) throws Throwable {
        FileHeader fileHeader2;
        FileHeader fileHeader3;
        FileHeader fileHeader4;
        Object obj;
        Object obj2;
        ?? r14;
        RandomAccessFile randomAccessFile;
        String str;
        File file;
        ?? r8;
        ?? r3;
        ?? r2;
        SplitOutputStream splitOutputStream;
        Object obj3;
        Object obj4;
        Object obj5;
        String str2;
        Object obj6;
        Object obj7;
        File file2;
        Object obj8;
        Object obj9;
        Object obj10;
        long jM161353p;
        long jM161435c;
        Object obj11;
        String str3;
        String str4;
        Object obj12;
        Object obj13;
        SplitOutputStream splitOutputStream2;
        File file3;
        String str5;
        SplitOutputStream splitOutputStream3;
        FileHeader fileHeader5 = fileHeader;
        if (fileHeader5 == null || zipModel == null) {
            throw new ZipException("input parameters is null in maintain zip file, cannot remove file from archive");
        }
        HashMap map = new HashMap();
        boolean z2 = false;
        try {
            try {
                int iM161576s = Zip4jUtil.m161576s(zipModel, fileHeader);
                try {
                    if (iM161576s < 0) {
                        throw new ZipException("file header not found in zip model, cannot remove file");
                    }
                    if (zipModel.m161449l()) {
                        throw new ZipException("This is a split archive. Zip file format does not allow updating split/spanned files");
                    }
                    String str6 = zipModel.m161448i() + (System.currentTimeMillis() % 1000);
                    try {
                        File file4 = new File(str6);
                        String str7 = str6;
                        while (file4.exists()) {
                            try {
                                try {
                                    str7 = zipModel.m161448i() + (System.currentTimeMillis() % 1000);
                                    file4 = new File(str7);
                                } catch (ZipException e3) {
                                    e = e3;
                                } catch (Exception e4) {
                                    e = e4;
                                    progressMonitor.m161484a(e);
                                    throw new ZipException(e);
                                } catch (Throwable th) {
                                    th = th;
                                    r2 = 0;
                                    r3 = 0;
                                    r14 = 0;
                                    r8 = str7;
                                }
                            } catch (ZipException e5) {
                                e = e5;
                                obj5 = null;
                            } catch (Exception e6) {
                                e = e6;
                                obj4 = null;
                            } catch (Throwable th2) {
                                th = th2;
                                splitOutputStream = null;
                                obj3 = null;
                                str2 = str7;
                            }
                        }
                        try {
                            SplitOutputStream splitOutputStream4 = new SplitOutputStream(new File(str7));
                            try {
                                File file5 = new File(zipModel.m161448i());
                                try {
                                    RandomAccessFile randomAccessFileM161530c = m161530c(zipModel, "r");
                                    try {
                                        LocalFileHeader localFileHeaderM161174n = new HeaderReader(randomAccessFileM161530c).m161174n(fileHeader5);
                                        try {
                                            if (localFileHeaderM161174n == null) {
                                                throw new ZipException("invalid local file header, cannot remove file from archive");
                                            }
                                            long jM161353p2 = fileHeader.m161353p();
                                            if (fileHeader.m161359v() != null) {
                                                try {
                                                    if (fileHeader.m161359v().m161435c() != -1) {
                                                        jM161353p2 = fileHeader.m161359v().m161435c();
                                                    }
                                                } catch (ZipException e7) {
                                                    e = e7;
                                                } catch (Exception e8) {
                                                    e = e8;
                                                    progressMonitor.m161484a(e);
                                                    throw new ZipException(e);
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    r14 = randomAccessFileM161530c;
                                                    r2 = splitOutputStream4;
                                                    r3 = file5;
                                                    r8 = str7;
                                                }
                                            }
                                            long j3 = jM161353p2;
                                            long jM161292d = zipModel.m161442b().m161292d();
                                            if (zipModel.m161450m() && zipModel.m161447h() != null) {
                                                jM161292d = zipModel.m161447h().m161419b();
                                            }
                                            long j4 = jM161292d;
                                            ArrayList arrayListM161284a = zipModel.m161441a().m161284a();
                                            if (iM161576s == arrayListM161284a.size() - 1) {
                                                jM161435c = j4 - 1;
                                            } else {
                                                FileHeader fileHeader6 = (FileHeader) arrayListM161284a.get(iM161576s + 1);
                                                if (fileHeader6 != null) {
                                                    jM161353p = fileHeader6.m161353p() - 1;
                                                    if (fileHeader6.m161359v() != null && fileHeader6.m161359v().m161435c() != -1) {
                                                        jM161435c = fileHeader6.m161359v().m161435c() - 1;
                                                    }
                                                    if (r14 != 0) {
                                                        try {
                                                            r14.close();
                                                        } catch (IOException unused) {
                                                            throw new ZipException("cannot close input stream or output stream when trying to delete a file from zip file");
                                                        }
                                                    }
                                                    if (r2 != 0) {
                                                        r2.close();
                                                    }
                                                    if (z2) {
                                                        m161534h(r3, r8);
                                                    } else {
                                                        new File((String) r8).delete();
                                                    }
                                                    throw th;
                                                }
                                                jM161353p = -1;
                                                if (j3 >= 0 || jM161353p < 0) {
                                                    throw new ZipException("invalid offset for start and end of local file, cannot remove file");
                                                }
                                                try {
                                                    if (iM161576s == 0) {
                                                        try {
                                                            if (zipModel.m161441a().m161284a().size() > 1) {
                                                                randomAccessFile = randomAccessFileM161530c;
                                                                splitOutputStream2 = splitOutputStream4;
                                                                file3 = file5;
                                                                str5 = str7;
                                                                m161529b(randomAccessFileM161530c, splitOutputStream4, jM161353p + 1, j4, progressMonitor);
                                                            } else {
                                                                randomAccessFile = randomAccessFileM161530c;
                                                                splitOutputStream2 = splitOutputStream4;
                                                                file3 = file5;
                                                                str5 = str7;
                                                            }
                                                        } catch (ZipException e9) {
                                                            e = e9;
                                                            obj13 = splitOutputStream4;
                                                            progressMonitor.m161484a(e);
                                                            throw e;
                                                        } catch (Exception e10) {
                                                            e = e10;
                                                            obj12 = splitOutputStream4;
                                                            progressMonitor.m161484a(e);
                                                            throw new ZipException(e);
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            obj11 = splitOutputStream4;
                                                            str4 = str7;
                                                            r14 = randomAccessFileM161530c;
                                                            r3 = file5;
                                                            r2 = obj11;
                                                            r8 = str4;
                                                        }
                                                    } else {
                                                        randomAccessFile = randomAccessFileM161530c;
                                                        splitOutputStream2 = splitOutputStream4;
                                                        file3 = file5;
                                                        str5 = str7;
                                                        try {
                                                            if (iM161576s == arrayListM161284a.size() - 1) {
                                                                m161529b(randomAccessFile, splitOutputStream2, 0L, j3, progressMonitor);
                                                                str5 = str5;
                                                            } else {
                                                                m161529b(randomAccessFile, splitOutputStream2, 0L, j3, progressMonitor);
                                                                m161529b(randomAccessFile, splitOutputStream2, jM161353p + 1, j4, progressMonitor);
                                                                str5 = str5;
                                                            }
                                                        } catch (ZipException e11) {
                                                            e = e11;
                                                            splitOutputStream3 = splitOutputStream2;
                                                            obj10 = splitOutputStream3;
                                                            obj7 = obj10;
                                                            progressMonitor.m161484a(e);
                                                            throw e;
                                                        } catch (Exception e12) {
                                                            e = e12;
                                                            splitOutputStream3 = splitOutputStream2;
                                                            obj9 = splitOutputStream3;
                                                            obj6 = obj9;
                                                            progressMonitor.m161484a(e);
                                                            throw new ZipException(e);
                                                        } catch (Throwable th5) {
                                                            th = th5;
                                                            splitOutputStream3 = splitOutputStream2;
                                                            file2 = file3;
                                                            obj8 = splitOutputStream3;
                                                            str = str5;
                                                            obj2 = obj8;
                                                            file = file2;
                                                            r14 = randomAccessFile;
                                                            r2 = obj2;
                                                            r3 = file;
                                                            r8 = str;
                                                            if (r14 != 0) {
                                                                r14.close();
                                                            }
                                                            if (r2 != 0) {
                                                                r2.close();
                                                            }
                                                            if (z2) {
                                                                m161534h(r3, r8);
                                                            } else {
                                                                new File((String) r8).delete();
                                                            }
                                                            throw th;
                                                        }
                                                    }
                                                    if (progressMonitor.m161487d()) {
                                                        progressMonitor.m161491h(3);
                                                        progressMonitor.m161492i(0);
                                                        if (randomAccessFile != null) {
                                                            try {
                                                                randomAccessFile.close();
                                                            } catch (IOException unused2) {
                                                                throw new ZipException("cannot close input stream or output stream when trying to delete a file from zip file");
                                                            }
                                                        }
                                                        splitOutputStream2.close();
                                                        new File(str5).delete();
                                                        return null;
                                                    }
                                                    zipModel.m161442b().m161301m(splitOutputStream2.m161268b());
                                                    zipModel.m161442b().m161304p(zipModel.m161442b().m161294f() - 1);
                                                    zipModel.m161442b().m161305q(zipModel.m161442b().m161295g() - 1);
                                                    zipModel.m161441a().m161284a().remove(iM161576s);
                                                    while (iM161576s < zipModel.m161441a().m161284a().size()) {
                                                        long jM161353p3 = ((FileHeader) zipModel.m161441a().m161284a().get(iM161576s)).m161353p();
                                                        if (((FileHeader) zipModel.m161441a().m161284a().get(iM161576s)).m161359v() != null && ((FileHeader) zipModel.m161441a().m161284a().get(iM161576s)).m161359v().m161435c() != -1) {
                                                            jM161353p3 = ((FileHeader) zipModel.m161441a().m161284a().get(iM161576s)).m161359v().m161435c();
                                                        }
                                                        ((FileHeader) zipModel.m161441a().m161284a().get(iM161576s)).m161331T((jM161353p3 - (jM161353p - j3)) - 1);
                                                        iM161576s++;
                                                    }
                                                    splitOutputStream3 = splitOutputStream2;
                                                    try {
                                                        new HeaderWriter().m161184d(zipModel, splitOutputStream3);
                                                        try {
                                                            map.put("offsetCentralDir", Long.toString(zipModel.m161442b().m161292d()));
                                                            if (randomAccessFile != null) {
                                                                try {
                                                                    randomAccessFile.close();
                                                                } catch (IOException unused3) {
                                                                    throw new ZipException("cannot close input stream or output stream when trying to delete a file from zip file");
                                                                }
                                                            }
                                                            splitOutputStream3.close();
                                                            m161534h(file3, str5);
                                                            return map;
                                                        } catch (ZipException e13) {
                                                            e = e13;
                                                            obj7 = splitOutputStream3;
                                                            progressMonitor.m161484a(e);
                                                            throw e;
                                                        } catch (Exception e14) {
                                                            e = e14;
                                                            obj6 = splitOutputStream3;
                                                            progressMonitor.m161484a(e);
                                                            throw new ZipException(e);
                                                        } catch (Throwable th6) {
                                                            th = th6;
                                                            r3 = file3;
                                                            r8 = str5;
                                                            r14 = randomAccessFile;
                                                            z2 = true;
                                                            r2 = splitOutputStream3;
                                                        }
                                                    } catch (ZipException e15) {
                                                        e = e15;
                                                        obj10 = splitOutputStream3;
                                                        obj7 = obj10;
                                                        progressMonitor.m161484a(e);
                                                        throw e;
                                                    } catch (Exception e16) {
                                                        e = e16;
                                                        obj9 = splitOutputStream3;
                                                        obj6 = obj9;
                                                        progressMonitor.m161484a(e);
                                                        throw new ZipException(e);
                                                    } catch (Throwable th7) {
                                                        th = th7;
                                                        file2 = file3;
                                                        obj8 = splitOutputStream3;
                                                        str = str5;
                                                        obj2 = obj8;
                                                        file = file2;
                                                        r14 = randomAccessFile;
                                                        r2 = obj2;
                                                        r3 = file;
                                                        r8 = str;
                                                    }
                                                } catch (ZipException e17) {
                                                    e = e17;
                                                    obj13 = fileHeader;
                                                } catch (Exception e18) {
                                                    e = e18;
                                                    obj12 = fileHeader;
                                                } catch (Throwable th8) {
                                                    th = th8;
                                                    obj11 = fileHeader;
                                                    str4 = str3;
                                                }
                                            }
                                            jM161353p = jM161435c;
                                            if (j3 >= 0) {
                                            }
                                            throw new ZipException("invalid offset for start and end of local file, cannot remove file");
                                        } catch (ZipException e19) {
                                            e = e19;
                                            obj10 = localFileHeaderM161174n;
                                        } catch (Exception e20) {
                                            e = e20;
                                            obj9 = localFileHeaderM161174n;
                                        } catch (Throwable th9) {
                                            th = th9;
                                            obj8 = localFileHeaderM161174n;
                                            file2 = file4;
                                        }
                                    } catch (ZipException e21) {
                                        e = e21;
                                        obj7 = splitOutputStream4;
                                    } catch (Exception e22) {
                                        e = e22;
                                        obj6 = splitOutputStream4;
                                    } catch (Throwable th10) {
                                        th = th10;
                                        randomAccessFile = randomAccessFileM161530c;
                                        obj2 = splitOutputStream4;
                                        file = file5;
                                        str = str7;
                                    }
                                } catch (ZipException e23) {
                                    e = e23;
                                    obj7 = splitOutputStream4;
                                } catch (Exception e24) {
                                    e = e24;
                                    obj6 = splitOutputStream4;
                                } catch (Throwable th11) {
                                    th = th11;
                                    r2 = splitOutputStream4;
                                    r3 = file5;
                                    r14 = 0;
                                    r8 = str7;
                                }
                            } catch (ZipException e25) {
                                e = e25;
                                obj7 = splitOutputStream4;
                            } catch (Exception e26) {
                                e = e26;
                                obj6 = splitOutputStream4;
                            } catch (Throwable th12) {
                                th = th12;
                                splitOutputStream = splitOutputStream4;
                                obj3 = null;
                                str2 = str7;
                                r14 = obj3;
                                r2 = splitOutputStream;
                                r3 = obj3;
                                r8 = str2;
                            }
                        } catch (FileNotFoundException e27) {
                            String str8 = str7;
                            try {
                                throw new ZipException(e27);
                            } catch (ZipException e28) {
                                e = e28;
                                obj5 = null;
                                progressMonitor.m161484a(e);
                                throw e;
                            } catch (Exception e29) {
                                e = e29;
                                obj4 = null;
                                progressMonitor.m161484a(e);
                                throw new ZipException(e);
                            } catch (Throwable th13) {
                                th = th13;
                                splitOutputStream = null;
                                obj3 = null;
                                str2 = str8;
                                r14 = obj3;
                                r2 = splitOutputStream;
                                r3 = obj3;
                                r8 = str2;
                                if (r14 != 0) {
                                    r14.close();
                                }
                                if (r2 != 0) {
                                    r2.close();
                                }
                                if (z2) {
                                    m161534h(r3, r8);
                                } else {
                                    new File((String) r8).delete();
                                }
                                throw th;
                            }
                        }
                    } catch (ZipException e30) {
                        e = e30;
                    } catch (Exception e31) {
                        e = e31;
                    } catch (Throwable th14) {
                        th = th14;
                        r3 = 0;
                        r14 = 0;
                        r8 = str6;
                        r2 = 0;
                    }
                } catch (ZipException e32) {
                    e = e32;
                    fileHeader4 = fileHeader5;
                } catch (Exception e33) {
                    e = e33;
                    fileHeader3 = fileHeader5;
                    progressMonitor.m161484a(e);
                    throw new ZipException(e);
                } catch (Throwable th15) {
                    th = th15;
                    fileHeader2 = fileHeader5;
                    FileHeader fileHeader7 = fileHeader2;
                    FileHeader fileHeader8 = fileHeader7;
                    FileHeader fileHeader9 = fileHeader8;
                    r14 = fileHeader9;
                    r2 = fileHeader7;
                    r3 = fileHeader8;
                    r8 = fileHeader9;
                }
            } catch (Throwable th16) {
                th = th16;
                obj2 = obj;
            }
        } catch (ZipException e34) {
            e = e34;
            fileHeader4 = null;
        } catch (Exception e35) {
            e = e35;
            fileHeader3 = null;
        } catch (Throwable th17) {
            th = th17;
            fileHeader2 = null;
        }
        progressMonitor.m161484a(e);
        throw e;
    }
}
