package com.bytedance.sdk.component.pglcrypt;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import com.json.C13832nb;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class PglCryptUtils {
    public static final int BASE64_FAILED = 504;
    public static final int COMPRESS_FAILED = 503;
    public static final int CRYPT_OK = 0;
    public static final int CYPHER_VERSION = 4;
    public static final int DECRYPT_FAILED = 506;
    public static final int ENCRYPT_FAILED = 505;
    public static final int INPUT_INVALID = 502;
    public static final String KEY_CYPHER = "cypher";
    public static final String KEY_MESSAGE = "message";
    public static final int LOAD_SO_FAILED = 501;

    /* JADX INFO: renamed from: Sg */
    private static volatile boolean f64561Sg = true;
    private static volatile PglCryptUtils YFl;

    private PglCryptUtils() {
    }

    /* JADX WARN: Code duplicated, block: B:37:0x006d A[Catch: Exception -> 0x0069, TRY_LEAVE, TryCatch #4 {Exception -> 0x0069, blocks: (B:33:0x0065, B:37:0x006d), top: B:56:0x0065 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0084 A[Catch: Exception -> 0x0080, TRY_LEAVE, TryCatch #0 {Exception -> 0x0080, blocks: (B:43:0x007c, B:47:0x0084), top: B:52:0x007c }] */
    private static String YFl(byte[] bArr) throws Throwable {
        GZIPInputStream gZIPInputStream;
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream;
        Exception exc;
        String str;
        GZIPInputStream gZIPInputStream2 = null;
        String string = null;
        gZIPInputStream2 = null;
        gZIPInputStream2 = null;
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                try {
                    gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                    try {
                        byte[] bArr2 = new byte[1024];
                        while (true) {
                            int i3 = gZIPInputStream.read(bArr2);
                            if (i3 == -1) {
                                string = byteArrayOutputStream.toString(C13832nb.f102272N);
                                byteArrayInputStream.close();
                                try {
                                    gZIPInputStream.close();
                                    byteArrayOutputStream.close();
                                    return string;
                                } catch (Exception e3) {
                                    Log.e("ARMOR", e3.toString());
                                    return string;
                                }
                            }
                            byteArrayOutputStream.write(bArr2, 0, i3);
                        }
                    } catch (Exception e4) {
                        str = string;
                        gZIPInputStream2 = gZIPInputStream;
                        exc = e4;
                        Log.e("ARMOR", exc.toString());
                        if (gZIPInputStream2 != null) {
                            try {
                                gZIPInputStream2.close();
                                if (byteArrayOutputStream != null) {
                                    byteArrayOutputStream.close();
                                }
                            } catch (Exception e5) {
                                Log.e("ARMOR", e5.toString());
                                return str;
                            }
                        } else if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                        return str;
                    } catch (Throwable th2) {
                        th = th2;
                        if (gZIPInputStream != null) {
                            try {
                                gZIPInputStream.close();
                                if (byteArrayOutputStream != null) {
                                    byteArrayOutputStream.close();
                                }
                            } catch (Exception e6) {
                                Log.e("ARMOR", e6.toString());
                                throw th;
                            }
                        } else if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                        throw th;
                    }
                } catch (Exception e7) {
                    exc = e7;
                    str = null;
                }
            } catch (Throwable th3) {
                gZIPInputStream = gZIPInputStream2;
                th = th3;
            }
        } catch (Exception e8) {
            byteArrayOutputStream = null;
            exc = e8;
            str = null;
        } catch (Throwable th4) {
            gZIPInputStream = null;
            th = th4;
            byteArrayOutputStream = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0064 A[Catch: Exception -> 0x0060, TRY_LEAVE, TryCatch #0 {Exception -> 0x0060, blocks: (B:33:0x005c, B:37:0x0064), top: B:42:0x005c }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.io.ByteArrayOutputStream, java.io.OutputStream] */
    private static byte[] YFl(String str) throws Throwable {
        GZIPOutputStream gZIPOutputStream;
        byte[] byteArray = null;
        gZIPOutputStream = null;
        byteArray = null;
        GZIPOutputStream gZIPOutputStream2 = null;
        if (str != null) {
            ?? length = str.length();
            try {
                try {
                    if (length != 0) {
                        try {
                            length = new ByteArrayOutputStream();
                            try {
                                gZIPOutputStream = new GZIPOutputStream(length);
                                try {
                                    gZIPOutputStream.write(str.getBytes(C13832nb.f102272N));
                                    gZIPOutputStream.close();
                                    byteArray = length.toByteArray();
                                    length.close();
                                } catch (Exception e3) {
                                    e = e3;
                                    Log.e("ARMOR", e.toString());
                                    if (gZIPOutputStream != null) {
                                        gZIPOutputStream.close();
                                    }
                                    if (length != 0) {
                                        byteArray = length.toByteArray();
                                        length.close();
                                    }
                                }
                            } catch (Exception e4) {
                                e = e4;
                                gZIPOutputStream = null;
                            } catch (Throwable th) {
                                th = th;
                                if (gZIPOutputStream2 != null) {
                                    try {
                                        gZIPOutputStream2.close();
                                        if (length != 0) {
                                            length.toByteArray();
                                            length.close();
                                        }
                                    } catch (Exception e5) {
                                        Log.e("ARMOR", e5.toString());
                                        throw th;
                                    }
                                } else if (length != 0) {
                                    length.toByteArray();
                                    length.close();
                                }
                                throw th;
                            }
                        } catch (Exception e6) {
                            e = e6;
                            length = 0;
                            gZIPOutputStream = null;
                        } catch (Throwable th2) {
                            th = th2;
                            length = 0;
                        }
                        return byteArray;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    gZIPOutputStream2 = gZIPOutputStream;
                }
            } catch (Exception e7) {
                Log.e("ARMOR", e7.toString());
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: bc */
    public static native byte[] m57413bc(int i3, byte[] bArr);

    public static PglCryptUtils getInstance() {
        if (YFl == null) {
            synchronized (PglCryptUtils.class) {
                try {
                    if (YFl == null) {
                        try {
                            System.loadLibrary("pglarmor");
                        } catch (Throwable unused) {
                            f64561Sg = false;
                        }
                        YFl = new PglCryptUtils();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return YFl;
    }

    public Pair<Integer, String> cypher4Decrypt(String str) throws Throwable {
        byte[] bArrM57413bc;
        if (!f64561Sg) {
            return new Pair<>(501, null);
        }
        if (str == null || str.length() == 0) {
            return new Pair<>(502, null);
        }
        byte[] bArrDecode = Base64.decode(str, 0);
        if (bArrDecode == null || bArrDecode.length == 0) {
            return new Pair<>(Integer.valueOf(BASE64_FAILED), null);
        }
        try {
            bArrM57413bc = m57413bc(1011, bArrDecode);
        } catch (Throwable th) {
            Log.e("ARMOR", th.toString());
            bArrM57413bc = null;
        }
        if (bArrM57413bc == null || bArrM57413bc.length == 0) {
            return new Pair<>(506, null);
        }
        String strYFl = YFl(bArrM57413bc);
        return TextUtils.isEmpty(strYFl) ? new Pair<>(Integer.valueOf(COMPRESS_FAILED), null) : new Pair<>(0, strYFl);
    }

    public Pair<Integer, JSONObject> cypher4Encrypt(JSONObject jSONObject) throws Throwable {
        byte[] bArrM57413bc;
        if (!f64561Sg) {
            return new Pair<>(501, null);
        }
        if (jSONObject == null) {
            return new Pair<>(502, null);
        }
        byte[] bArrYFl = YFl(jSONObject.toString());
        if (bArrYFl == null || bArrYFl.length == 0) {
            return new Pair<>(Integer.valueOf(COMPRESS_FAILED), null);
        }
        try {
            bArrM57413bc = m57413bc(1010, bArrYFl);
        } catch (Throwable th) {
            Log.e("ARMOR", th.toString());
            bArrM57413bc = null;
        }
        if (bArrM57413bc == null || bArrM57413bc.length == 0) {
            return new Pair<>(505, null);
        }
        String strEncodeToString = Base64.encodeToString(bArrM57413bc, 0);
        JSONObject jSONObject2 = new JSONObject();
        if (TextUtils.isEmpty(strEncodeToString)) {
            return new Pair<>(Integer.valueOf(BASE64_FAILED), null);
        }
        jSONObject2.put(KEY_MESSAGE, strEncodeToString);
        jSONObject2.put("cypher", 4);
        return new Pair<>(0, jSONObject2);
    }

    public Pair<Integer, byte[]> cypher4Encrypt(byte[] bArr) {
        byte[] bArrM57413bc;
        if (!f64561Sg) {
            return new Pair<>(501, null);
        }
        if (bArr == null || bArr.length == 0) {
            return new Pair<>(502, null);
        }
        try {
            bArrM57413bc = m57413bc(1010, bArr);
        } catch (Throwable th) {
            Log.e("ARMOR", th.toString());
            bArrM57413bc = null;
        }
        return (bArrM57413bc == null || bArrM57413bc.length == 0) ? new Pair<>(505, null) : new Pair<>(0, bArrM57413bc);
    }
}
