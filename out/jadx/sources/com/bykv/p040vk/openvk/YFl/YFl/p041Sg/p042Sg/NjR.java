package com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg;

import android.net.Uri;
import android.text.TextUtils;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.Command;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class NjR {

    /* JADX INFO: renamed from: a */
    public final C5466tN f62072a;

    /* JADX INFO: renamed from: b */
    public final List f62073b;

    /* JADX INFO: renamed from: c */
    public final YFl f62074c;

    /* JADX INFO: loaded from: classes8.dex */
    static final class AlY extends Exception {
        AlY(String str) {
            super(str);
        }
    }

    /* JADX INFO: renamed from: com.bykv.vk.openvk.YFl.YFl.Sg.Sg.NjR$Sg */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class C5465Sg {

        /* JADX INFO: renamed from: a */
        public final String f62075a;

        /* JADX INFO: renamed from: b */
        public final String f62076b;

        public C5465Sg(String str, String str2) {
            this.f62075a = str;
            this.f62076b = str2;
        }

        /* JADX INFO: renamed from: a */
        static C5465Sg m55439a(String str) throws AlY {
            int iIndexOf = str.indexOf(StringUtils.PROCESS_POSTFIX_DELIMITER);
            if (iIndexOf == -1) {
                throw new AlY("request header format error, header: ".concat(str));
            }
            String strTrim = str.substring(0, iIndexOf).trim();
            String strTrim2 = str.substring(iIndexOf + 1).trim();
            if (strTrim.length() == 0 || strTrim2.length() == 0) {
                throw new AlY("request header format error, header: ".concat(str));
            }
            return new C5465Sg(strTrim, strTrim2);
        }

        public String toString() {
            return "Header{name='" + this.f62075a + "', value='" + this.f62076b + "'}";
        }
    }

    static final class YFl {

        /* JADX INFO: renamed from: a */
        final int f62077a;

        /* JADX INFO: renamed from: b */
        final String f62078b;

        /* JADX INFO: renamed from: c */
        final String f62079c;

        /* JADX INFO: renamed from: d */
        final int f62080d;

        /* JADX INFO: renamed from: e */
        final int f62081e;

        /* JADX INFO: renamed from: f */
        final String f62082f;

        /* JADX INFO: renamed from: g */
        final List f62083g;

        private YFl(int i3, String str, String str2, int i4, int i5, String str3, List list) {
            this.f62077a = i3;
            this.f62078b = str;
            this.f62079c = str2;
            this.f62080d = i4;
            this.f62081e = i5;
            this.f62082f = str3;
            this.f62083g = list;
        }

        /* JADX INFO: renamed from: a */
        static YFl m55440a(C5466tN c5466tN, List list) throws AlY {
            String str;
            int i3;
            int i4;
            int iIndexOf = c5466tN.f62085b.indexOf("?");
            if (iIndexOf == -1) {
                throw new AlY("path format error, path: " + c5466tN.f62085b);
            }
            ArrayList arrayList = new ArrayList();
            String str2 = null;
            String strDecode = null;
            String strDecode2 = null;
            int i5 = 0;
            for (String str3 : c5466tN.f62085b.substring(iIndexOf + 1).split(C14170v8.i.f104244c)) {
                String[] strArrSplit = str3.split(C14170v8.i.f104242b);
                if (strArrSplit.length == 2) {
                    if ("rk".equals(strArrSplit[0])) {
                        strDecode = Uri.decode(strArrSplit[1]);
                    } else if (CampaignEx.JSON_KEY_AD_K.equals(strArrSplit[0])) {
                        strDecode2 = Uri.decode(strArrSplit[1]);
                    } else if (strArrSplit[0].startsWith("u")) {
                        arrayList.add(Uri.decode(strArrSplit[1]));
                    } else if ("f".equals(strArrSplit[0]) && com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55625a(strArrSplit[1]) == 1) {
                        i5 = 1;
                    }
                }
            }
            if (TextUtils.isEmpty(strDecode) || TextUtils.isEmpty(strDecode2)) {
                throw new AlY("rawKey or key is empty, path: " + c5466tN.f62085b);
            }
            if (list != null) {
                Iterator it = list.iterator();
                i4 = 0;
                int i6 = 0;
                while (it.hasNext()) {
                    C5465Sg c5465Sg = (C5465Sg) it.next();
                    if (c5465Sg != null && Command.HTTP_HEADER_RANGE.equalsIgnoreCase(c5465Sg.f62075a)) {
                        int iIndexOf2 = c5465Sg.f62076b.indexOf(C14170v8.i.f104242b);
                        if (iIndexOf2 == -1) {
                            throw new AlY("Range format error, Range: " + c5465Sg.f62076b);
                        }
                        if (!"bytes".equalsIgnoreCase(c5465Sg.f62076b.substring(0, iIndexOf2).trim())) {
                            throw new AlY("Range format error, Range: " + c5465Sg.f62076b);
                        }
                        String strSubstring = c5465Sg.f62076b.substring(iIndexOf2 + 1);
                        if (strSubstring.contains(StringUtils.COMMA)) {
                            throw new AlY("Range format error, Range: " + c5465Sg.f62076b);
                        }
                        int iIndexOf3 = strSubstring.indexOf("-");
                        if (iIndexOf3 == -1) {
                            throw new AlY("Range format error, Range: " + c5465Sg.f62076b);
                        }
                        String strTrim = strSubstring.substring(0, iIndexOf3).trim();
                        String strTrim2 = strSubstring.substring(iIndexOf3 + 1).trim();
                        try {
                            if (strTrim.length() > 0) {
                                i4 = Integer.parseInt(strTrim);
                            }
                            if (strTrim2.length() > 0 && i4 > (i6 = Integer.parseInt(strTrim2))) {
                                throw new AlY("Range format error, Range: " + c5465Sg.f62076b);
                            }
                            str2 = c5465Sg.f62076b;
                        } catch (NumberFormatException unused) {
                            throw new AlY("Range format error, Range: " + c5465Sg.f62076b);
                        }
                    }
                }
                i3 = i6;
                str = str2;
            } else {
                str = null;
                i3 = 0;
                i4 = 0;
            }
            if (!arrayList.isEmpty()) {
                return new YFl(i5, strDecode, strDecode2, i4, i3, str, arrayList);
            }
            throw new AlY("no url found: path: " + c5466tN.f62085b);
        }

        public String toString() {
            return "Extra{flag=" + this.f62077a + ", rawKey='" + this.f62078b + "', key='" + this.f62079c + "', from=" + this.f62080d + ", to=" + this.f62081e + ", urls=" + this.f62083g + '}';
        }
    }

    /* JADX INFO: renamed from: com.bykv.vk.openvk.YFl.YFl.Sg.Sg.NjR$tN */
    /* JADX INFO: loaded from: classes8.dex */
    static final class C5466tN {

        /* JADX INFO: renamed from: a */
        final String f62084a;

        /* JADX INFO: renamed from: b */
        final String f62085b;

        /* JADX INFO: renamed from: c */
        final String f62086c;

        private C5466tN(String str, String str2, String str3) {
            this.f62084a = str;
            this.f62085b = str2;
            this.f62086c = str3;
        }

        /* JADX INFO: renamed from: a */
        static C5466tN m55441a(String str) throws AlY {
            int iIndexOf = str.indexOf(32);
            if (iIndexOf == -1) {
                throw new AlY("request line format error, line: ".concat(str));
            }
            int iLastIndexOf = str.lastIndexOf(32);
            if (iLastIndexOf <= iIndexOf) {
                throw new AlY("request line format error, line: ".concat(str));
            }
            String strTrim = str.substring(0, iIndexOf).trim();
            String strTrim2 = str.substring(iIndexOf + 1, iLastIndexOf).trim();
            String strTrim3 = str.substring(iLastIndexOf + 1).trim();
            if (strTrim.length() == 0 || strTrim2.length() == 0 || strTrim3.length() == 0) {
                throw new AlY("request line format error, line: ".concat(str));
            }
            return new C5466tN(strTrim, strTrim2, strTrim3);
        }

        public String toString() {
            return "RequestLine{method='" + this.f62084a + "', path='" + this.f62085b + "', version='" + this.f62086c + "'}";
        }
    }

    public NjR(C5466tN c5466tN, List list, YFl yFl) {
        this.f62072a = c5466tN;
        this.f62073b = list;
        this.f62074c = yFl;
    }

    /* JADX INFO: renamed from: a */
    public static NjR m55436a(InputStream inputStream) throws AlY, IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.f62265b));
        ArrayList arrayList = new ArrayList();
        C5466tN c5466tNM55441a = null;
        while (true) {
            String line = bufferedReader.readLine();
            if (TextUtils.isEmpty(line)) {
                break;
            }
            String strTrim = line.trim();
            if (c5466tNM55441a == null) {
                c5466tNM55441a = C5466tN.m55441a(strTrim);
            } else {
                arrayList.add(C5465Sg.m55439a(strTrim));
            }
        }
        if (c5466tNM55441a != null) {
            return new NjR(c5466tNM55441a, arrayList, YFl.m55440a(c5466tNM55441a, arrayList));
        }
        throw new AlY("request line is null");
    }

    /* JADX INFO: renamed from: b */
    static String m55437b(String str, String str2, List list) {
        StringBuilder sb = new StringBuilder(512);
        String strM55438c = null;
        do {
            if (strM55438c != null) {
                if (list.size() == 1) {
                    return null;
                }
                list.remove(list.size() - 1);
            }
            strM55438c = m55438c(sb, str, str2, list);
        } while (strM55438c.length() > 3072);
        return strM55438c;
    }

    /* JADX INFO: renamed from: c */
    private static String m55438c(StringBuilder sb, String str, String str2, List list) {
        sb.delete(0, sb.length());
        sb.append("rk=");
        sb.append(Uri.encode(str));
        sb.append("&k=");
        sb.append(Uri.encode(str2));
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            sb.append("&u");
            sb.append(i3);
            sb.append(C14170v8.i.f104242b);
            sb.append(Uri.encode((String) list.get(i3)));
        }
        return sb.toString();
    }

    public String toString() {
        return "Request{requestLine=" + this.f62072a + ", headers=" + this.f62073b + ", extra=" + this.f62074c + '}';
    }
}
