package com.google.firebase.installations.local;

import com.google.firebase.FirebaseApp;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import okhttp3.internal.http2.Http2;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class PersistedInstallation {

    /* JADX INFO: renamed from: a */
    private File f91062a;

    /* JADX INFO: renamed from: b */
    private final FirebaseApp f91063b;

    /* JADX INFO: loaded from: classes4.dex */
    public enum RegistrationStatus {
        ATTEMPT_MIGRATION,
        NOT_GENERATED,
        UNREGISTERED,
        REGISTERED,
        REGISTER_ERROR
    }

    public PersistedInstallation(FirebaseApp firebaseApp) {
        this.f91063b = firebaseApp;
    }

    /* JADX INFO: renamed from: a */
    private File m85155a() {
        if (this.f91062a == null) {
            synchronized (this) {
                try {
                    if (this.f91062a == null) {
                        this.f91062a = new File(this.f91063b.m82279k().getFilesDir(), "PersistedInstallation." + this.f91063b.m82282o() + ".json");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f91062a;
    }

    /* JADX INFO: renamed from: c */
    private JSONObject m85156c() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[Http2.INITIAL_MAX_FRAME_SIZE];
        try {
            FileInputStream fileInputStream = new FileInputStream(m85155a());
            while (true) {
                try {
                    int i3 = fileInputStream.read(bArr, 0, Http2.INITIAL_MAX_FRAME_SIZE);
                    if (i3 < 0) {
                        JSONObject jSONObject = new JSONObject(byteArrayOutputStream.toString());
                        fileInputStream.close();
                        return jSONObject;
                    }
                    byteArrayOutputStream.write(bArr, 0, i3);
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        } catch (IOException | JSONException unused) {
            return new JSONObject();
        }
    }

    /* JADX INFO: renamed from: b */
    public PersistedInstallationEntry m85157b(PersistedInstallationEntry persistedInstallationEntry) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", persistedInstallationEntry.mo85132d());
            jSONObject.put("Status", persistedInstallationEntry.mo85135g().ordinal());
            jSONObject.put("AuthToken", persistedInstallationEntry.mo85130b());
            jSONObject.put("RefreshToken", persistedInstallationEntry.mo85134f());
            jSONObject.put("TokenCreationEpochInSecs", persistedInstallationEntry.mo85136h());
            jSONObject.put("ExpiresInSecs", persistedInstallationEntry.mo85131c());
            jSONObject.put("FisError", persistedInstallationEntry.mo85133e());
            File fileCreateTempFile = File.createTempFile("PersistedInstallation", "tmp", this.f91063b.m82279k().getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes(C16907C.UTF8_NAME));
            fileOutputStream.close();
            if (!fileCreateTempFile.renameTo(m85155a())) {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
        return persistedInstallationEntry;
    }

    /* JADX INFO: renamed from: d */
    public PersistedInstallationEntry m85158d() {
        JSONObject jSONObjectM85156c = m85156c();
        String strOptString = jSONObjectM85156c.optString("Fid", null);
        int iOptInt = jSONObjectM85156c.optInt("Status", RegistrationStatus.ATTEMPT_MIGRATION.ordinal());
        String strOptString2 = jSONObjectM85156c.optString("AuthToken", null);
        String strOptString3 = jSONObjectM85156c.optString("RefreshToken", null);
        long jOptLong = jSONObjectM85156c.optLong("TokenCreationEpochInSecs", 0L);
        long jOptLong2 = jSONObjectM85156c.optLong("ExpiresInSecs", 0L);
        return PersistedInstallationEntry.m85160a().mo85141d(strOptString).mo85144g(RegistrationStatus.values()[iOptInt]).mo85139b(strOptString2).mo85143f(strOptString3).mo85145h(jOptLong).mo85140c(jOptLong2).mo85142e(jSONObjectM85156c.optString("FisError", null)).mo85138a();
    }
}
