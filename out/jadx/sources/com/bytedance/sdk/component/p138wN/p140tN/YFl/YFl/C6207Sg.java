package com.bytedance.sdk.component.p138wN.p140tN.YFl.YFl;

import android.util.Log;
import com.bytedance.sdk.component.p138wN.InterfaceC6201tN;
import com.bytedance.sdk.component.p138wN.p140tN.p143tN.C6215Sg;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: com.bytedance.sdk.component.wN.tN.YFl.YFl.Sg */
/* JADX INFO: loaded from: classes13.dex */
public class C6207Sg implements InterfaceC6201tN {

    /* JADX INFO: renamed from: Sg */
    private YFl f64836Sg;
    private long YFl;

    public C6207Sg(File file, long j3, ExecutorService executorService) {
        this.YFl = j3;
        try {
            this.f64836Sg = YFl.YFl(file, 20210302, 1, j3, executorService);
        } catch (IOException e3) {
            Log.w("LruCountDiskCache", e3.toString());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    @Override // com.bytedance.sdk.component.p138wN.YFl
    /* JADX INFO: renamed from: Sg, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public byte[] YFl(String str) throws Throwable {
        ?? r7;
        ByteArrayOutputStream byteArrayOutputStream;
        YFl yFl = this.f64836Sg;
        ?? r2 = 0;
        if (yFl != null) {
            try {
                if (str != 0) {
                    try {
                        YFl.C6211tN c6211tNYFl = yFl.YFl((String) str);
                        if (c6211tNYFl == null) {
                            C6215Sg.YFl(null);
                            C6215Sg.YFl(null);
                            return null;
                        }
                        str = c6211tNYFl.YFl(0);
                        if (str != 0) {
                            try {
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                try {
                                    byte[] bArr = new byte[1024];
                                    while (true) {
                                        int i3 = str.read(bArr);
                                        if (i3 == -1) {
                                            break;
                                        }
                                        byteArrayOutputStream.write(bArr, 0, i3);
                                    }
                                } catch (IOException e3) {
                                    e = e3;
                                    r7 = str;
                                }
                            } catch (IOException e4) {
                                e = e4;
                                byteArrayOutputStream = null;
                                r7 = str;
                            } catch (Throwable th) {
                                th = th;
                                r2 = str;
                                C6215Sg.YFl(r2);
                                C6215Sg.YFl(0);
                                throw th;
                            }
                        } else {
                            byteArrayOutputStream = null;
                        }
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        C6215Sg.YFl(str);
                        C6215Sg.YFl(byteArrayOutputStream);
                        return byteArray;
                    } catch (IOException e5) {
                        e = e5;
                        r7 = 0;
                        byteArrayOutputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        C6215Sg.YFl(r2);
                        C6215Sg.YFl(0);
                        throw th;
                    }
                    Log.w("LruCountDiskCache", e.toString());
                    C6215Sg.YFl(r7);
                    C6215Sg.YFl(byteArrayOutputStream);
                    return null;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        return null;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.sdk.component.p138wN.InterfaceC6201tN
    public InputStream YFl(String str) {
        YFl yFl = this.f64836Sg;
        if (yFl == null) {
            return null;
        }
        try {
            YFl.C6211tN c6211tNYFl = yFl.YFl(str);
            if (c6211tNYFl != null) {
                return c6211tNYFl.YFl(0);
            }
        } catch (IOException e3) {
            Log.w("LruCountDiskCache", e3.getMessage());
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.p138wN.YFl
    public boolean YFl(String str, byte[] bArr) throws Throwable {
        YFl yFl = this.f64836Sg;
        if (yFl == null || bArr == null || str == null) {
            return false;
        }
        Closeable closeable = null;
        YFl.C28289YFl c28289YFl = null;
        try {
            try {
                YFl.C28289YFl c28289YFlM57753Sg = yFl.m57753Sg(str);
                try {
                    if (c28289YFlM57753Sg == null) {
                        Log.w("LruCountDiskCache", "save " + str + " failed for edit null");
                        C6215Sg.YFl(null);
                        return false;
                    }
                    OutputStream outputStreamYFl = c28289YFlM57753Sg.YFl(0);
                    if (outputStreamYFl != YFl.f64837tN) {
                        outputStreamYFl.write(bArr);
                        c28289YFlM57753Sg.YFl();
                        this.f64836Sg.YFl();
                        C6215Sg.YFl(outputStreamYFl);
                        return true;
                    }
                    Log.w("LruCountDiskCache", "save " + str + " failed for null OutputStream");
                    C6215Sg.YFl(outputStreamYFl);
                    return false;
                } catch (IOException e3) {
                    e = e3;
                    c28289YFl = c28289YFlM57753Sg;
                    try {
                        Log.w("LruCountDiskCache", e.toString());
                        if (c28289YFl != null) {
                            try {
                                c28289YFl.m57762Sg();
                            } catch (IOException unused) {
                            }
                        }
                        C6215Sg.YFl(0);
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        closeable = closeable;
                        C6215Sg.YFl(closeable);
                        throw th;
                    }
                }
            } catch (IOException e4) {
                e = e4;
            }
        } catch (Throwable th2) {
            th = th2;
            C6215Sg.YFl(closeable);
            throw th;
        }
    }

    @Override // com.bytedance.sdk.component.p138wN.YFl
    /* JADX INFO: renamed from: tN, reason: merged with bridge method [inline-methods] */
    public boolean mo57729Sg(String str) {
        try {
            try {
                YFl.C6211tN c6211tNYFl = this.f64836Sg.YFl(str);
                boolean z2 = c6211tNYFl != null;
                C6215Sg.YFl(c6211tNYFl);
                return z2;
            } catch (IOException e3) {
                Log.w("LruCountDiskCache", e3.getMessage());
                C6215Sg.YFl(null);
                return false;
            }
        } catch (Throwable th) {
            C6215Sg.YFl(null);
            throw th;
        }
    }
}
