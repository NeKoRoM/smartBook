package androidx.webkit.internal;

import android.content.Context;
import android.util.TypedValue;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: classes8.dex */
public class AssetHelper {

    /* JADX INFO: renamed from: a */
    private Context f48343a;

    /* JADX INFO: renamed from: a */
    public static String m41535a(File file) throws IOException {
        String canonicalPath = file.getCanonicalPath();
        if (canonicalPath.endsWith(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH)) {
            return canonicalPath;
        }
        return canonicalPath + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH;
    }

    /* JADX INFO: renamed from: b */
    public static File m41536b(File file, String str) throws IOException {
        String strM41535a = m41535a(file);
        String canonicalPath = new File(file, str).getCanonicalPath();
        if (canonicalPath.startsWith(strM41535a)) {
            return new File(canonicalPath);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    private int m41537c(String str, String str2) {
        return this.f48343a.getResources().getIdentifier(str2, str, this.f48343a.getPackageName());
    }

    /* JADX INFO: renamed from: d */
    private int m41538d(int i3) {
        TypedValue typedValue = new TypedValue();
        this.f48343a.getResources().getValue(i3, typedValue, true);
        return typedValue.type;
    }

    /* JADX INFO: renamed from: e */
    public static String m41539e(String str) {
        String strM41547a = MimeUtil.m41547a(str);
        return strM41547a == null ? "text/plain" : strM41547a;
    }

    /* JADX INFO: renamed from: f */
    private static InputStream m41540f(String str, InputStream inputStream) {
        return str.endsWith(".svgz") ? new GZIPInputStream(inputStream) : inputStream;
    }

    /* JADX INFO: renamed from: h */
    public static InputStream m41541h(File file) {
        return m41540f(file.getPath(), new FileInputStream(file));
    }

    /* JADX INFO: renamed from: j */
    private static String m41542j(String str) {
        return (str.length() <= 1 || str.charAt(0) != '/') ? str : str.substring(1);
    }

    /* JADX INFO: renamed from: g */
    public InputStream m41543g(String str) {
        String strM41542j = m41542j(str);
        return m41540f(strM41542j, this.f48343a.getAssets().open(strM41542j, 2));
    }

    /* JADX INFO: renamed from: i */
    public InputStream m41544i(String str) throws IOException {
        String strM41542j = m41542j(str);
        String[] strArrSplit = strM41542j.split(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, -1);
        if (strArrSplit.length != 2) {
            throw new IllegalArgumentException("Incorrect resource path: " + strM41542j);
        }
        String str2 = strArrSplit[0];
        String strSubstring = strArrSplit[1];
        int iLastIndexOf = strSubstring.lastIndexOf(46);
        if (iLastIndexOf != -1) {
            strSubstring = strSubstring.substring(0, iLastIndexOf);
        }
        int iM41537c = m41537c(str2, strSubstring);
        int iM41538d = m41538d(iM41537c);
        if (iM41538d == 3) {
            return m41540f(strM41542j, this.f48343a.getResources().openRawResource(iM41537c));
        }
        throw new IOException(String.format("Expected %s resource to be of TYPE_STRING but was %d", strM41542j, Integer.valueOf(iM41538d)));
    }
}
