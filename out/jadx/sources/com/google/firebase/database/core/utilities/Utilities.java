package com.google.firebase.database.core.utilities;

import android.net.Uri;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseException;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.RepoInfo;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.network.model.HttpRequest;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;

/* JADX INFO: loaded from: classes9.dex */
public class Utilities {

    /* JADX INFO: renamed from: a */
    private static final char[] f90660a = "0123456789abcdef".toCharArray();

    /* JADX INFO: renamed from: a */
    public static int m84582a(int i3, int i4) {
        if (i3 < i4) {
            return -1;
        }
        return i3 == i4 ? 0 : 1;
    }

    /* JADX INFO: renamed from: b */
    public static int m84583b(long j3, long j4) {
        if (j3 < j4) {
            return -1;
        }
        return j3 == j4 ? 0 : 1;
    }

    /* JADX INFO: renamed from: c */
    public static String m84584c(double d3) {
        StringBuilder sb = new StringBuilder(16);
        long jDoubleToLongBits = Double.doubleToLongBits(d3);
        for (int i3 = 7; i3 >= 0; i3--) {
            int i4 = (int) ((jDoubleToLongBits >>> (i3 * 8)) & 255);
            char[] cArr = f90660a;
            sb.append(cArr[(i4 >> 4) & 15]);
            sb.append(cArr[i4 & 15]);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: d */
    public static boolean m84585d(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        return obj.equals(obj2);
    }

    /* JADX INFO: renamed from: e */
    private static String m84586e(String str) {
        int iIndexOf = str.indexOf("//");
        if (iIndexOf == -1) {
            throw new DatabaseException("Firebase Database URL is missing URL scheme");
        }
        String strSubstring = str.substring(iIndexOf + 2);
        int iIndexOf2 = strSubstring.indexOf(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
        if (iIndexOf2 == -1) {
            return "";
        }
        int iIndexOf3 = strSubstring.indexOf("?");
        return iIndexOf3 != -1 ? strSubstring.substring(iIndexOf2 + 1, iIndexOf3) : strSubstring.substring(iIndexOf2 + 1);
    }

    /* JADX INFO: renamed from: f */
    public static void m84587f(boolean z2) {
        m84588g(z2, "");
    }

    /* JADX INFO: renamed from: g */
    public static void m84588g(boolean z2, String str) {
        if (z2) {
            return;
        }
        Log.w("FirebaseDatabase", "Assertion failed: " + str);
    }

    /* JADX INFO: renamed from: h */
    public static ParsedUrl m84589h(String str) {
        try {
            Uri uri = Uri.parse(str);
            String scheme = uri.getScheme();
            if (scheme == null) {
                throw new IllegalArgumentException("Database URL does not specify a URL scheme");
            }
            String host = uri.getHost();
            if (host == null) {
                throw new IllegalArgumentException("Database URL does not specify a valid host");
            }
            String queryParameter = uri.getQueryParameter("ns");
            if (queryParameter == null) {
                queryParameter = host.split("\\.", -1)[0].toLowerCase(Locale.US);
            }
            RepoInfo repoInfo = new RepoInfo();
            repoInfo.f90441a = host.toLowerCase(Locale.US);
            int port = uri.getPort();
            if (port != -1) {
                repoInfo.f90442b = scheme.equals(HttpRequest.DEFAULT_SCHEME) || scheme.equals("wss");
                repoInfo.f90441a += StringUtils.PROCESS_POSTFIX_DELIMITER + port;
            } else {
                repoInfo.f90442b = true;
            }
            repoInfo.f90444d = repoInfo.f90441a;
            repoInfo.f90443c = queryParameter;
            String strReplace = m84586e(str).replace("+", " ");
            Validation.m84599f(strReplace);
            ParsedUrl parsedUrl = new ParsedUrl();
            parsedUrl.f90647b = new Path(strReplace);
            parsedUrl.f90646a = repoInfo;
            return parsedUrl;
        } catch (Exception e3) {
            throw new DatabaseException("Invalid Firebase Database url specified: " + str, e3);
        }
    }

    /* JADX INFO: renamed from: i */
    public static String m84590i(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1);
            messageDigest.update(str.getBytes(C16907C.UTF8_NAME));
            return Base64.encodeToString(messageDigest.digest(), 2);
        } catch (UnsupportedEncodingException unused) {
            throw new RuntimeException("UTF-8 encoding is required for Firebase Database to run!");
        } catch (NoSuchAlgorithmException e3) {
            throw new RuntimeException("Missing SHA-1 MessageDigest provider.", e3);
        }
    }

    /* JADX INFO: renamed from: j */
    public static String m84591j(String str) {
        String strReplace = str.indexOf(92) != -1 ? str.replace("\\", "\\\\") : str;
        if (str.indexOf(34) != -1) {
            strReplace = strReplace.replace("\"", "\\\"");
        }
        return '\"' + strReplace + '\"';
    }

    /* JADX INFO: renamed from: k */
    public static Integer m84592k(String str) {
        boolean z2;
        if (str.length() > 11 || str.length() == 0) {
            return null;
        }
        int i3 = 0;
        if (str.charAt(0) == '-') {
            z2 = true;
            if (str.length() == 1) {
                return null;
            }
            i3 = 1;
        } else {
            z2 = false;
        }
        long j3 = 0;
        while (i3 < str.length()) {
            char cCharAt = str.charAt(i3);
            if (cCharAt < '0' || cCharAt > '9') {
                return null;
            }
            j3 = (j3 * 10) + ((long) (cCharAt - '0'));
            i3++;
        }
        if (!z2) {
            if (j3 > 2147483647L) {
                return null;
            }
            return Integer.valueOf((int) j3);
        }
        long j4 = -j3;
        if (j4 < -2147483648L) {
            return null;
        }
        return Integer.valueOf((int) j4);
    }

    /* JADX INFO: renamed from: l */
    public static Pair m84593l(DatabaseReference.CompletionListener completionListener) {
        if (completionListener != null) {
            return new Pair(null, completionListener);
        }
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        return new Pair(taskCompletionSource.getTask(), new DatabaseReference.CompletionListener() { // from class: com.google.firebase.database.core.utilities.Utilities.1
            @Override // com.google.firebase.database.DatabaseReference.CompletionListener
            /* JADX INFO: renamed from: a */
            public void mo83707a(DatabaseError databaseError, DatabaseReference databaseReference) {
                if (databaseError != null) {
                    taskCompletionSource.setException(databaseError.m83689g());
                } else {
                    taskCompletionSource.setResult(null);
                }
            }
        });
    }
}
