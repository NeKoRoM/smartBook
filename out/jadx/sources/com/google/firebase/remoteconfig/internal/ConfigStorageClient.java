package com.google.firebase.remoteconfig.internal;

import android.content.Context;
import androidx.annotation.AnyThread;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@AnyThread
public class ConfigStorageClient {

    /* JADX INFO: renamed from: c */
    private static final Map f92003c = new HashMap();

    /* JADX INFO: renamed from: a */
    private final Context f92004a;

    /* JADX INFO: renamed from: b */
    private final String f92005b;

    private ConfigStorageClient(Context context, String str) {
        this.f92004a = context;
        this.f92005b = str;
    }

    /* JADX INFO: renamed from: c */
    public static synchronized ConfigStorageClient m86619c(Context context, String str) {
        Map map;
        try {
            map = f92003c;
            if (!map.containsKey(str)) {
                map.put(str, new ConfigStorageClient(context, str));
            }
        } catch (Throwable th) {
            throw th;
        }
        return (ConfigStorageClient) map.get(str);
    }

    /* JADX INFO: renamed from: a */
    public synchronized Void m86620a() {
        this.f92004a.deleteFile(this.f92005b);
        return null;
    }

    /* JADX INFO: renamed from: b */
    String m86621b() {
        return this.f92005b;
    }

    /* JADX INFO: renamed from: d */
    public synchronized ConfigContainer m86622d() {
        FileInputStream fileInputStreamOpenFileInput;
        Throwable th;
        try {
            try {
                fileInputStreamOpenFileInput = this.f92004a.openFileInput(this.f92005b);
                try {
                    int iAvailable = fileInputStreamOpenFileInput.available();
                    byte[] bArr = new byte[iAvailable];
                    fileInputStreamOpenFileInput.read(bArr, 0, iAvailable);
                    ConfigContainer configContainerM86480b = ConfigContainer.m86480b(new JSONObject(new String(bArr, C16907C.UTF8_NAME)));
                    fileInputStreamOpenFileInput.close();
                    return configContainerM86480b;
                } catch (FileNotFoundException | JSONException unused) {
                    if (fileInputStreamOpenFileInput != null) {
                        fileInputStreamOpenFileInput.close();
                    }
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    if (fileInputStreamOpenFileInput != null) {
                        fileInputStreamOpenFileInput.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        } catch (FileNotFoundException | JSONException unused2) {
            fileInputStreamOpenFileInput = null;
        } catch (Throwable th4) {
            fileInputStreamOpenFileInput = null;
            th = th4;
        }
    }

    /* JADX INFO: renamed from: e */
    public synchronized Void m86623e(ConfigContainer configContainer) {
        FileOutputStream fileOutputStreamOpenFileOutput = this.f92004a.openFileOutput(this.f92005b, 0);
        try {
            fileOutputStreamOpenFileOutput.write(configContainer.toString().getBytes(C16907C.UTF8_NAME));
            fileOutputStreamOpenFileOutput.close();
        } catch (Throwable th) {
            fileOutputStreamOpenFileOutput.close();
            throw th;
        }
        return null;
    }
}
