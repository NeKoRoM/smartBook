package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.text.TextUtils;
import com.unity3d.services.UnityAdsConstants;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes10.dex */
public class pDU {

    /* JADX INFO: renamed from: tN */
    private static volatile pDU f64632tN;
    private Context AlY;

    /* JADX INFO: renamed from: Sg */
    private volatile boolean f64633Sg = false;
    private Map<String, String> YFl;

    private pDU(Context context) {
        if (context != null && this.AlY == null) {
            this.AlY = context.getApplicationContext();
            YFl();
        }
        this.AlY = context;
    }

    private String AlY(String str) {
        String str2;
        String strM57501wN = m57501wN(str);
        if (strM57501wN.isEmpty()) {
            return null;
        }
        YFl();
        Map<String, String> map = this.YFl;
        if (map == null || map.isEmpty()) {
            return null;
        }
        do {
            str2 = this.YFl.get(strM57501wN);
            if (str2 == null) {
                strM57501wN = m57501wN(strM57501wN);
            }
            if (str2 != null) {
                break;
            }
        } while (!strM57501wN.isEmpty());
        return str2;
    }

    /* JADX INFO: renamed from: Sg */
    private static String m57498Sg(String str) {
        int iIndexOf = str.indexOf(47);
        int iIndexOf2 = str.indexOf(59);
        if (iIndexOf < 0) {
            return null;
        }
        String strTrim = str.substring(0, iIndexOf).trim();
        Locale locale = Locale.ENGLISH;
        String lowerCase = strTrim.toLowerCase(locale);
        if (!m57499tN(lowerCase)) {
            return null;
        }
        int i3 = iIndexOf + 1;
        String lowerCase2 = (iIndexOf2 < 0 ? str.substring(i3) : str.substring(i3, iIndexOf2)).trim().toLowerCase(locale);
        if (!m57499tN(lowerCase2)) {
            return null;
        }
        StringBuilder sb = new StringBuilder(lowerCase.length() + lowerCase2.length() + 1);
        sb.append(lowerCase);
        sb.append('/');
        sb.append(lowerCase2);
        return sb.toString();
    }

    static pDU YFl(Context context) {
        if (f64632tN == null) {
            synchronized (pDU.class) {
                try {
                    if (f64632tN == null) {
                        f64632tN = new pDU(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f64632tN;
    }

    public static String YFl(Context context, String str) {
        if (str != null) {
            try {
                if (str.startsWith("http") && str.contains("?")) {
                    str = str.split("\\?")[0];
                    if (str.endsWith(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH)) {
                        str = str.substring(0, str.length() - 1);
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return YFl(context).YFl(str);
    }

    private void YFl() {
        if (this.AlY == null || this.f64633Sg) {
            return;
        }
        synchronized (this) {
            try {
                if (!this.f64633Sg) {
                    List list = (List) AccessController.doPrivileged(new PrivilegedAction<List<String>>() { // from class: com.bytedance.sdk.component.utils.pDU.1
                        @Override // java.security.PrivilegedAction
                        /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
                        public List<String> run() {
                            BufferedReader bufferedReader;
                            InputStream inputStream = null;
                            try {
                                ArrayList arrayList = new ArrayList();
                                InputStream inputStreamOpen = pDU.this.AlY.getAssets().open("tt_mime_type.pro");
                                try {
                                    bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen));
                                    while (true) {
                                        try {
                                            String line = bufferedReader.readLine();
                                            if (line == null) {
                                                break;
                                            }
                                            if (!TextUtils.isEmpty(line)) {
                                                arrayList.add(line);
                                            }
                                        } catch (Throwable unused) {
                                            inputStream = inputStreamOpen;
                                            try {
                                                return Collections.emptyList();
                                            } finally {
                                                if (inputStream != null) {
                                                    try {
                                                        inputStream.close();
                                                    } catch (Throwable unused2) {
                                                    }
                                                }
                                                if (bufferedReader != null) {
                                                    try {
                                                        bufferedReader.close();
                                                    } catch (Throwable unused3) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    if (inputStreamOpen != null) {
                                        try {
                                            inputStreamOpen.close();
                                        } catch (Throwable unused4) {
                                        }
                                    }
                                    try {
                                        bufferedReader.close();
                                    } catch (Throwable unused5) {
                                    }
                                    return arrayList;
                                } catch (Throwable unused6) {
                                    bufferedReader = null;
                                }
                            } catch (Throwable unused7) {
                                bufferedReader = null;
                            }
                        }
                    });
                    this.YFl = new HashMap(list.size());
                    String strSubstring = "";
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        String str = strSubstring + ((String) it.next());
                        if (str.endsWith("\\")) {
                            strSubstring = str.substring(0, str.length() - 1);
                        } else {
                            m57500vc(str);
                            strSubstring = "";
                        }
                    }
                    if (!strSubstring.isEmpty()) {
                        m57500vc(strSubstring);
                    }
                    this.f64633Sg = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void YFl(String str, String str2) {
        if (str == null || str.isEmpty() || str2 == null || str2.isEmpty() || this.YFl.containsKey(str)) {
            return;
        }
        this.YFl.put(str, str2);
    }

    private static boolean YFl(char c3) {
        return c3 > ' ' && c3 < 127 && "()<>@,;:/[]?=\\\"".indexOf(c3) < 0;
    }

    /* JADX INFO: renamed from: tN */
    private static boolean m57499tN(String str) {
        int length = str.length();
        if (length == 0) {
            return false;
        }
        for (int i3 = 0; i3 < length; i3++) {
            if (!YFl(str.charAt(i3))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: vc */
    private void m57500vc(String str) {
        String strTrim = str.trim();
        if (strTrim.isEmpty()) {
            return;
        }
        if (strTrim.charAt(0) == '#') {
            return;
        }
        String strReplaceAll = strTrim.replaceAll("\\s*#.*", "");
        if (strReplaceAll.indexOf(61) <= 0) {
            String[] strArrSplit = strReplaceAll.split("\\s+");
            for (int i3 = 1; i3 < strArrSplit.length; i3++) {
                YFl(strArrSplit[i3], strArrSplit[0]);
            }
            return;
        }
        Matcher matcher = Pattern.compile("\\btype=(\"\\p{Graph}+?/\\p{Graph}+?\"|\\p{Graph}+/\\p{Graph}+\\b)").matcher(strReplaceAll);
        if (matcher.find()) {
            String strSubstring = matcher.group().substring(5);
            if (strSubstring.charAt(0) == '\"') {
                strSubstring = strSubstring.substring(1, strSubstring.length() - 1);
            }
            Matcher matcher2 = Pattern.compile("\\bexts=(\"[\\p{Graph}|\\p{Blank}]+?\"|\\p{Graph}+\\b)").matcher(strReplaceAll);
            if (matcher2.find()) {
                String strSubstring2 = matcher2.group().substring(5);
                if (strSubstring2.charAt(0) == '\"') {
                    strSubstring2 = strSubstring2.substring(1, strSubstring2.length() - 1);
                }
                for (String str2 : strSubstring2.split("[\\p{Blank}|\\p{Punct}]+")) {
                    YFl(str2, strSubstring);
                }
            }
        }
    }

    /* JADX INFO: renamed from: wN */
    private static String m57501wN(String str) {
        int iIndexOf;
        return (str == null || str.isEmpty() || (iIndexOf = str.indexOf(46)) < 0 || iIndexOf >= str.length() + (-1)) ? "" : str.substring(iIndexOf + 1);
    }

    public final String YFl(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strAlY = AlY(str);
        if (TextUtils.isEmpty(strAlY)) {
            return null;
        }
        return m57498Sg(strAlY);
    }
}
