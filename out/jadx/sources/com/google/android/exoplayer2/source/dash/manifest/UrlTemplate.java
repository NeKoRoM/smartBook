package com.google.android.exoplayer2.source.dash.manifest;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Locale;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
public final class UrlTemplate {

    /* JADX INFO: renamed from: a */
    private final String[] f77763a;

    /* JADX INFO: renamed from: b */
    private final int[] f77764b;

    /* JADX INFO: renamed from: c */
    private final String[] f77765c;

    /* JADX INFO: renamed from: d */
    private final int f77766d;

    private UrlTemplate(String[] strArr, int[] iArr, String[] strArr2, int i3) {
        this.f77763a = strArr;
        this.f77764b = iArr;
        this.f77765c = strArr2;
        this.f77766d = i3;
    }

    /* JADX INFO: renamed from: b */
    public static UrlTemplate m71491b(String str) {
        String[] strArr = new String[5];
        int[] iArr = new int[4];
        String[] strArr2 = new String[4];
        return new UrlTemplate(strArr, iArr, strArr2, m71492c(str, strArr, iArr, strArr2));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x00c5  */
    /* JADX INFO: renamed from: c */
    private static int m71492c(String str, String[] strArr, int[] iArr, String[] strArr2) {
        String strSubstring;
        strArr[0] = "";
        int length = 0;
        int i3 = 0;
        while (length < str.length()) {
            int iIndexOf = str.indexOf("$", length);
            if (iIndexOf == -1) {
                strArr[i3] = strArr[i3] + str.substring(length);
                length = str.length();
            } else if (iIndexOf != length) {
                strArr[i3] = strArr[i3] + str.substring(length, iIndexOf);
                length = iIndexOf;
            } else if (str.startsWith("$$", length)) {
                strArr[i3] = strArr[i3] + "$";
                length += 2;
            } else {
                int i4 = length + 1;
                int iIndexOf2 = str.indexOf("$", i4);
                String strSubstring2 = str.substring(i4, iIndexOf2);
                if (strSubstring2.equals("RepresentationID")) {
                    iArr[i3] = 1;
                } else {
                    int iIndexOf3 = strSubstring2.indexOf("%0");
                    if (iIndexOf3 != -1) {
                        strSubstring = strSubstring2.substring(iIndexOf3);
                        if (!strSubstring.endsWith(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D) && !strSubstring.endsWith("x") && !strSubstring.endsWith("X")) {
                            strSubstring = strSubstring + DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D;
                        }
                        strSubstring2 = strSubstring2.substring(0, iIndexOf3);
                    } else {
                        strSubstring = "%01d";
                    }
                    strSubstring2.hashCode();
                    switch (strSubstring2) {
                        case "Number":
                            iArr[i3] = 2;
                            break;
                        case "Time":
                            iArr[i3] = 4;
                            break;
                        case "Bandwidth":
                            iArr[i3] = 3;
                            break;
                        default:
                            throw new IllegalArgumentException("Invalid template: " + str);
                    }
                    strArr2[i3] = strSubstring;
                }
                i3++;
                strArr[i3] = "";
                length = iIndexOf2 + 1;
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: a */
    public String m71493a(String str, long j3, int i3, long j4) {
        StringBuilder sb = new StringBuilder();
        int i4 = 0;
        while (true) {
            int i5 = this.f77766d;
            if (i4 >= i5) {
                sb.append(this.f77763a[i5]);
                return sb.toString();
            }
            sb.append(this.f77763a[i4]);
            int i6 = this.f77764b[i4];
            if (i6 == 1) {
                sb.append(str);
            } else if (i6 == 2) {
                sb.append(String.format(Locale.US, this.f77765c[i4], Long.valueOf(j3)));
            } else if (i6 == 3) {
                sb.append(String.format(Locale.US, this.f77765c[i4], Integer.valueOf(i3)));
            } else if (i6 == 4) {
                sb.append(String.format(Locale.US, this.f77765c[i4], Long.valueOf(j4)));
            }
            i4++;
        }
    }
}
