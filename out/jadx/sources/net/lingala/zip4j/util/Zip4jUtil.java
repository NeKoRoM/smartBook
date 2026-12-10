package net.lingala.zip4j.util;

import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import java.util.TimeZone;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.FileHeader;
import net.lingala.zip4j.model.ZipModel;

/* JADX INFO: loaded from: classes13.dex */
public class Zip4jUtil {
    /* JADX INFO: renamed from: A */
    public static void m161554A(File file) throws ZipException {
        if (file == null) {
            throw new ZipException("input file is null. cannot set archive file attribute");
        }
        if (m161582y() && file.exists()) {
            try {
                if (file.isDirectory()) {
                    Runtime.getRuntime().exec("attrib +A \"" + file.getAbsolutePath() + "\"");
                } else {
                    Runtime.getRuntime().exec("attrib +A \"" + file.getAbsolutePath() + "\"");
                }
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: B */
    public static void m161555B(File file) throws ZipException {
        if (file == null) {
            throw new ZipException("input file is null. cannot set hidden file attribute");
        }
        if (m161582y() && file.exists()) {
            try {
                Runtime.getRuntime().exec("attrib +H \"" + file.getAbsolutePath() + "\"");
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: C */
    public static void m161556C(File file) throws ZipException {
        if (file == null) {
            throw new ZipException("input file is null. cannot set read only file attribute");
        }
        if (file.exists()) {
            file.setReadOnly();
        }
    }

    /* JADX INFO: renamed from: D */
    public static void m161557D(File file) throws ZipException {
        if (file == null) {
            throw new ZipException("input file is null. cannot set archive file attribute");
        }
        if (m161582y() && file.exists()) {
            try {
                Runtime.getRuntime().exec("attrib +S \"" + file.getAbsolutePath() + "\"");
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m161558a(ArrayList arrayList, int i3) throws ZipException {
        if (arrayList == null) {
            throw new ZipException("input arraylist is null, cannot check types");
        }
        if (arrayList.size() <= 0) {
            return true;
        }
        boolean z2 = false;
        if (i3 == 1) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                if (!(arrayList.get(i4) instanceof File)) {
                    z2 = true;
                    break;
                }
            }
        } else if (i3 == 2) {
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                if (!(arrayList.get(i5) instanceof String)) {
                    z2 = true;
                    break;
                }
            }
        }
        return !z2;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m161559b(File file) throws ZipException {
        if (file != null) {
            return file.exists();
        }
        throw new ZipException("cannot check if file exists: input file is null");
    }

    /* JADX INFO: renamed from: c */
    public static boolean m161560c(String str) throws ZipException {
        if (m161581x(str)) {
            return m161559b(new File(str));
        }
        throw new ZipException("path is null");
    }

    /* JADX INFO: renamed from: d */
    public static boolean m161561d(String str) throws ZipException {
        if (!m161581x(str)) {
            throw new ZipException("path is null");
        }
        if (!m161560c(str)) {
            throw new ZipException("zip file does not exist");
        }
        try {
            return new File(str).canRead();
        } catch (Exception unused) {
            throw new ZipException("cannot read zip file");
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m161562e(String str) throws ZipException {
        if (!m161581x(str)) {
            throw new ZipException(new NullPointerException("output path is null"));
        }
        File file = new File(str);
        if (file.exists()) {
            if (!file.isDirectory()) {
                throw new ZipException("output folder is not valid");
            }
            if (file.canWrite()) {
                return true;
            }
            throw new ZipException("no write access to output folder");
        }
        try {
            file.mkdirs();
            if (!file.isDirectory()) {
                throw new ZipException("output folder is not valid");
            }
            if (file.canWrite()) {
                return true;
            }
            throw new ZipException("no write access to destination folder");
        } catch (Exception unused) {
            throw new ZipException("Cannot create destination folder");
        }
    }

    /* JADX INFO: renamed from: f */
    public static byte[] m161563f(String str) throws ZipException {
        try {
            String strM161565h = m161565h(str);
            if (strM161565h.equals("Cp850")) {
                return str.getBytes("Cp850");
            }
            return strM161565h.equals("UTF8") ? str.getBytes("UTF8") : str.getBytes();
        } catch (UnsupportedEncodingException unused) {
            return str.getBytes();
        } catch (Exception e3) {
            throw new ZipException(e3);
        }
    }

    /* JADX INFO: renamed from: g */
    public static String m161564g(byte[] bArr, boolean z2) {
        if (!z2) {
            return m161567j(bArr);
        }
        try {
            return new String(bArr, "UTF8");
        } catch (UnsupportedEncodingException unused) {
            return new String(bArr);
        }
    }

    /* JADX INFO: renamed from: h */
    public static String m161565h(String str) throws ZipException {
        if (str == null) {
            throw new ZipException("input string is null, cannot detect charset");
        }
        try {
            if (str.equals(new String(str.getBytes("Cp850"), "Cp850"))) {
                return "Cp850";
            }
            return str.equals(new String(str.getBytes("UTF8"), "UTF8")) ? "UTF8" : InternalZipConstants.f183780a;
        } catch (UnsupportedEncodingException unused) {
            return InternalZipConstants.f183780a;
        } catch (Exception unused2) {
            return InternalZipConstants.f183780a;
        }
    }

    /* JADX INFO: renamed from: i */
    public static long m161566i(int i3) {
        int i4 = (i3 & 31) * 2;
        int i5 = (i3 >> 5) & 63;
        int i6 = (i3 >> 11) & 31;
        int i7 = (i3 >> 16) & 31;
        int i8 = ((i3 >> 21) & 15) - 1;
        int i9 = ((i3 >> 25) & 127) + 1980;
        Calendar calendar = Calendar.getInstance();
        calendar.set(i9, i8, i7, i6, i5, i4);
        return calendar.getTime().getTime();
    }

    /* JADX INFO: renamed from: j */
    public static String m161567j(byte[] bArr) {
        try {
            return new String(bArr, "Cp850");
        } catch (UnsupportedEncodingException unused) {
            return new String(bArr);
        }
    }

    /* JADX INFO: renamed from: k */
    private static long m161568k(TimeZone timeZone, long j3) {
        if (timeZone == null) {
            try {
                timeZone = TimeZone.getDefault();
            } catch (Exception unused) {
                return j3;
            }
        }
        return (timeZone == null || timeZone.getDSTSavings() <= 0) ? j3 : j3 - ((long) (timeZone.getOffset(j3) - timeZone.getDSTSavings()));
    }

    /* JADX INFO: renamed from: l */
    public static int m161569l(String str) throws ZipException {
        if (m161581x(str)) {
            return m161570m(str, m161565h(str));
        }
        throw new ZipException("input string is null, cannot calculate encoded String length");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.nio.ByteBuffer] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.nio.Buffer] */
    /* JADX INFO: renamed from: m */
    public static int m161570m(String str, String str2) throws ZipException {
        if (!m161581x(str)) {
            throw new ZipException("input string is null, cannot calculate encoded String length");
        }
        if (!m161581x(str2)) {
            throw new ZipException("encoding is not defined, cannot calculate string length");
        }
        try {
            if (str2.equals("Cp850")) {
                str = ByteBuffer.wrap(str.getBytes("Cp850"));
            } else {
                str = str2.equals("UTF8") ? ByteBuffer.wrap(str.getBytes("UTF8")) : ByteBuffer.wrap(str.getBytes(str2));
            }
        } catch (UnsupportedEncodingException unused) {
            str = ByteBuffer.wrap(str.getBytes());
        } catch (Exception e3) {
            throw new ZipException(e3);
        }
        return str.limit();
    }

    /* JADX INFO: renamed from: n */
    public static FileHeader m161571n(ZipModel zipModel, String str) throws ZipException {
        if (zipModel == null) {
            throw new ZipException("zip model is null, cannot determine file header for fileName: " + str);
        }
        if (!m161581x(str)) {
            throw new ZipException("file name is null, cannot determine file header for fileName: " + str);
        }
        FileHeader fileHeaderM161572o = m161572o(zipModel, str);
        if (fileHeaderM161572o != null) {
            return fileHeaderM161572o;
        }
        String strReplaceAll = str.replaceAll("\\\\", UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
        FileHeader fileHeaderM161572o2 = m161572o(zipModel, strReplaceAll);
        return fileHeaderM161572o2 == null ? m161572o(zipModel, strReplaceAll.replaceAll(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, "\\\\")) : fileHeaderM161572o2;
    }

    /* JADX INFO: renamed from: o */
    public static FileHeader m161572o(ZipModel zipModel, String str) throws ZipException {
        if (zipModel == null) {
            throw new ZipException("zip model is null, cannot determine file header with exact match for fileName: " + str);
        }
        if (!m161581x(str)) {
            throw new ZipException("file name is null, cannot determine file header with exact match for fileName: " + str);
        }
        if (zipModel.m161441a() == null) {
            throw new ZipException("central directory is null, cannot determine file header with exact match for fileName: " + str);
        }
        if (zipModel.m161441a().m161284a() == null) {
            throw new ZipException("file Headers are null, cannot determine file header with exact match for fileName: " + str);
        }
        if (zipModel.m161441a().m161284a().size() <= 0) {
            return null;
        }
        ArrayList arrayListM161284a = zipModel.m161441a().m161284a();
        for (int i3 = 0; i3 < arrayListM161284a.size(); i3++) {
            FileHeader fileHeader = (FileHeader) arrayListM161284a.get(i3);
            String strM161349l = fileHeader.m161349l();
            if (m161581x(strM161349l) && str.equalsIgnoreCase(strM161349l)) {
                return fileHeader;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    public static long m161573p(File file) throws ZipException {
        if (file == null) {
            throw new ZipException("input file is null, cannot calculate file length");
        }
        if (file.isDirectory()) {
            return -1L;
        }
        return file.length();
    }

    /* JADX INFO: renamed from: q */
    public static String m161574q(File file) throws ZipException {
        if (file == null) {
            throw new ZipException("input file is null, cannot get file name");
        }
        if (file.isDirectory()) {
            return null;
        }
        return file.getName();
    }

    /* JADX INFO: renamed from: r */
    public static ArrayList m161575r(File file, boolean z2) throws ZipException {
        if (file == null) {
            throw new ZipException("input path is null, cannot read files in the directory");
        }
        ArrayList arrayList = new ArrayList();
        List listAsList = Arrays.asList(file.listFiles());
        if (!file.canRead()) {
            return arrayList;
        }
        for (int i3 = 0; i3 < listAsList.size(); i3++) {
            File file2 = (File) listAsList.get(i3);
            if (file2.isHidden() && !z2) {
                return arrayList;
            }
            arrayList.add(file2);
            if (file2.isDirectory()) {
                arrayList.addAll(m161575r(file2, z2));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: s */
    public static int m161576s(ZipModel zipModel, FileHeader fileHeader) throws ZipException {
        if (zipModel == null || fileHeader == null) {
            throw new ZipException("input parameters is null, cannot determine index of file header");
        }
        if (zipModel.m161441a() == null) {
            throw new ZipException("central directory is null, ccannot determine index of file header");
        }
        if (zipModel.m161441a().m161284a() == null) {
            throw new ZipException("file Headers are null, cannot determine index of file header");
        }
        if (zipModel.m161441a().m161284a().size() <= 0) {
            return -1;
        }
        String strM161349l = fileHeader.m161349l();
        if (!m161581x(strM161349l)) {
            throw new ZipException("file name in file header is empty or null, cannot determine index of file header");
        }
        ArrayList arrayListM161284a = zipModel.m161441a().m161284a();
        for (int i3 = 0; i3 < arrayListM161284a.size(); i3++) {
            String strM161349l2 = ((FileHeader) arrayListM161284a.get(i3)).m161349l();
            if (m161581x(strM161349l2) && strM161349l.equalsIgnoreCase(strM161349l2)) {
                return i3;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: t */
    public static long m161577t(File file, TimeZone timeZone) throws ZipException {
        if (file == null) {
            throw new ZipException("input file is null, cannot read last modified file time");
        }
        if (file.exists()) {
            return m161568k(timeZone, file.lastModified());
        }
        throw new ZipException("input file does not exist, cannot read last modified file time");
    }

    /* JADX INFO: renamed from: u */
    public static long m161578u(TimeZone timeZone, long j3) {
        if (timeZone == null) {
            try {
                timeZone = TimeZone.getDefault();
            } catch (Exception unused) {
                return j3;
            }
        }
        return (timeZone == null || timeZone.getDSTSavings() <= 0) ? j3 : j3 + ((long) (timeZone.getOffset(j3) - timeZone.getDSTSavings()));
    }

    /* JADX INFO: renamed from: v */
    public static String m161579v(String str, String str2, String str3) throws ZipException {
        String strM161574q;
        if (!m161581x(str)) {
            throw new ZipException("input file path/name is empty, cannot calculate relative file name");
        }
        if (m161581x(str3)) {
            String strSubstring = str.substring(str3.length());
            if (strSubstring.startsWith(System.getProperty("file.separator"))) {
                strSubstring = strSubstring.substring(1);
            }
            File file = new File(str);
            if (file.isDirectory()) {
                strM161574q = strSubstring.replaceAll("\\\\", UnityAdsConstants.DefaultUrls.AD_ASSET_PATH) + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH;
            } else {
                strM161574q = strSubstring.substring(0, strSubstring.indexOf(file.getName())).replaceAll("\\\\", UnityAdsConstants.DefaultUrls.AD_ASSET_PATH) + file.getName();
            }
        } else {
            File file2 = new File(str);
            if (file2.isDirectory()) {
                strM161574q = file2.getName() + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH;
            } else {
                strM161574q = m161574q(new File(str));
            }
        }
        if (m161581x(str2)) {
            strM161574q = str2 + strM161574q;
        }
        if (m161581x(strM161574q)) {
            return strM161574q;
        }
        throw new ZipException("Error determining file name");
    }

    /* JADX INFO: renamed from: w */
    public static String m161580w(String str) throws ZipException {
        if (!m161581x(str)) {
            throw new ZipException("zip file name is empty or null, cannot determine zip file name");
        }
        if (str.indexOf(System.getProperty("file.separator")) >= 0) {
            str = str.substring(str.lastIndexOf(System.getProperty("file.separator")));
        }
        return str.indexOf(".") > 0 ? str.substring(0, str.indexOf(".")) : str;
    }

    /* JADX INFO: renamed from: x */
    public static boolean m161581x(String str) {
        return str != null && str.trim().length() > 0;
    }

    /* JADX INFO: renamed from: y */
    public static boolean m161582y() {
        return System.getProperty("os.name").toLowerCase().indexOf("win") >= 0;
    }

    /* JADX INFO: renamed from: z */
    public static long m161583z(long j3) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j3);
        int i3 = calendar.get(1);
        if (i3 < 1980) {
            return 2162688L;
        }
        return (calendar.get(13) >> 1) | ((i3 - 1980) << 25) | ((calendar.get(2) + 1) << 21) | (calendar.get(5) << 16) | (calendar.get(11) << 11) | (calendar.get(12) << 5);
    }
}
