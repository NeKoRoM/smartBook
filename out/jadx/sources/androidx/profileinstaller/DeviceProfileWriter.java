package androidx.profileinstaller;

import android.content.res.AssetManager;
import android.os.Build;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
@RequiresApi
@RestrictTo
public class DeviceProfileWriter {

    /* JADX INFO: renamed from: a */
    private final AssetManager f46342a;

    /* JADX INFO: renamed from: b */
    private final Executor f46343b;

    /* JADX INFO: renamed from: c */
    private final ProfileInstaller.DiagnosticsCallback f46344c;

    /* JADX INFO: renamed from: e */
    private final File f46346e;

    /* JADX INFO: renamed from: f */
    private final String f46347f;

    /* JADX INFO: renamed from: g */
    private final String f46348g;

    /* JADX INFO: renamed from: h */
    private final String f46349h;

    /* JADX INFO: renamed from: j */
    private DexProfileData[] f46351j;

    /* JADX INFO: renamed from: k */
    private byte[] f46352k;

    /* JADX INFO: renamed from: i */
    private boolean f46350i = false;

    /* JADX INFO: renamed from: d */
    private final byte[] f46345d = m39436d();

    public DeviceProfileWriter(AssetManager assetManager, Executor executor, ProfileInstaller.DiagnosticsCallback diagnosticsCallback, String str, String str2, String str3, File file) {
        this.f46342a = assetManager;
        this.f46343b = executor;
        this.f46344c = diagnosticsCallback;
        this.f46347f = str;
        this.f46348g = str2;
        this.f46349h = str3;
        this.f46346e = file;
    }

    /* JADX INFO: renamed from: b */
    private DeviceProfileWriter m39434b(DexProfileData[] dexProfileDataArr, byte[] bArr) {
        try {
            InputStream inputStreamM39439h = m39439h(this.f46342a, this.f46349h);
            if (inputStreamM39439h == null) {
                if (inputStreamM39439h != null) {
                    inputStreamM39439h.close();
                }
                return null;
            }
            try {
                this.f46351j = ProfileTranscoder.m39527q(inputStreamM39439h, ProfileTranscoder.m39525o(inputStreamM39439h, ProfileTranscoder.f46373b), bArr, dexProfileDataArr);
                inputStreamM39439h.close();
                return this;
            } catch (Throwable th) {
                try {
                    inputStreamM39439h.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (FileNotFoundException e3) {
            this.f46344c.mo39468a(9, e3);
        } catch (IOException e4) {
            this.f46344c.mo39468a(7, e4);
        } catch (IllegalStateException e5) {
            this.f46351j = null;
            this.f46344c.mo39468a(8, e5);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m39435c() {
        if (!this.f46350i) {
            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
        }
    }

    /* JADX INFO: renamed from: d */
    private static byte[] m39436d() {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 24 || i3 > 34) {
            return null;
        }
        switch (i3) {
            case 24:
            case 25:
                return ProfileVersion.f46388e;
            case 26:
                return ProfileVersion.f46387d;
            case 27:
                return ProfileVersion.f46386c;
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
            case 29:
            case 30:
                return ProfileVersion.f46385b;
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
            case 32:
            case 33:
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                return ProfileVersion.f46384a;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: f */
    private InputStream m39437f(AssetManager assetManager) {
        try {
            return m39439h(assetManager, this.f46348g);
        } catch (FileNotFoundException e3) {
            this.f46344c.mo39468a(6, e3);
            return null;
        } catch (IOException e4) {
            this.f46344c.mo39468a(7, e4);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public /* synthetic */ void m39438g(int i3, Object obj) {
        this.f46344c.mo39468a(i3, obj);
    }

    /* JADX INFO: renamed from: h */
    private InputStream m39439h(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e3) {
            String message = e3.getMessage();
            if (message != null && message.contains("compressed")) {
                this.f46344c.mo39469b(5, null);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    private DexProfileData[] m39440j(InputStream inputStream) {
        try {
            try {
                try {
                    try {
                        DexProfileData[] dexProfileDataArrM39533w = ProfileTranscoder.m39533w(inputStream, ProfileTranscoder.m39525o(inputStream, ProfileTranscoder.f46372a), this.f46347f);
                        try {
                            return dexProfileDataArrM39533w;
                        } catch (IOException e3) {
                            return dexProfileDataArrM39533w;
                        }
                    } catch (IOException e4) {
                        this.f46344c.mo39468a(7, e4);
                        return null;
                    }
                } catch (IllegalStateException e5) {
                    this.f46344c.mo39468a(8, e5);
                    inputStream.close();
                    return null;
                }
            } catch (IOException e6) {
                this.f46344c.mo39468a(7, e6);
                inputStream.close();
                return null;
            }
        } finally {
            try {
                inputStream.close();
            } catch (IOException e7) {
                this.f46344c.mo39468a(7, e7);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    private static boolean m39441k() {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 24 || i3 > 34) {
            return false;
        }
        if (i3 != 24 && i3 != 25) {
            switch (i3) {
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                case 32:
                case 33:
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                    break;
                default:
                    return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: l */
    private void m39442l(final int i3, final Object obj) {
        this.f46343b.execute(new Runnable() { // from class: androidx.profileinstaller.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f46395b.m39438g(i3, obj);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public boolean m39443e() {
        if (this.f46345d == null) {
            m39442l(3, Integer.valueOf(Build.VERSION.SDK_INT));
            return false;
        }
        if (!this.f46346e.exists()) {
            try {
                this.f46346e.createNewFile();
            } catch (IOException unused) {
                m39442l(4, null);
                return false;
            }
        } else if (!this.f46346e.canWrite()) {
            m39442l(4, null);
            return false;
        }
        this.f46350i = true;
        return true;
    }

    /* JADX INFO: renamed from: i */
    public DeviceProfileWriter m39444i() {
        DeviceProfileWriter deviceProfileWriterM39434b;
        m39435c();
        if (this.f46345d == null) {
            return this;
        }
        InputStream inputStreamM39437f = m39437f(this.f46342a);
        if (inputStreamM39437f != null) {
            this.f46351j = m39440j(inputStreamM39437f);
        }
        DexProfileData[] dexProfileDataArr = this.f46351j;
        return (dexProfileDataArr == null || !m39441k() || (deviceProfileWriterM39434b = m39434b(dexProfileDataArr, this.f46345d)) == null) ? this : deviceProfileWriterM39434b;
    }

    /* JADX INFO: renamed from: m */
    public DeviceProfileWriter m39445m() {
        DexProfileData[] dexProfileDataArr = this.f46351j;
        byte[] bArr = this.f46345d;
        if (dexProfileDataArr != null && bArr != null) {
            m39435c();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    ProfileTranscoder.m39500E(byteArrayOutputStream, bArr);
                    if (!ProfileTranscoder.m39497B(byteArrayOutputStream, bArr, dexProfileDataArr)) {
                        this.f46344c.mo39468a(5, null);
                        this.f46351j = null;
                        byteArrayOutputStream.close();
                        return this;
                    }
                    this.f46352k = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    this.f46351j = null;
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e3) {
                this.f46344c.mo39468a(7, e3);
            } catch (IllegalStateException e4) {
                this.f46344c.mo39468a(8, e4);
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: n */
    public boolean m39446n() {
        byte[] bArr = this.f46352k;
        if (bArr == null) {
            return false;
        }
        m39435c();
        try {
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(this.f46346e);
                    try {
                        Encoding.m39458l(byteArrayInputStream, fileOutputStream);
                        m39442l(1, null);
                        fileOutputStream.close();
                        byteArrayInputStream.close();
                        this.f46352k = null;
                        this.f46351j = null;
                        return true;
                    } catch (Throwable th) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } catch (Throwable th5) {
                this.f46352k = null;
                this.f46351j = null;
                throw th5;
            }
        } catch (FileNotFoundException e3) {
            m39442l(6, e3);
            this.f46352k = null;
            this.f46351j = null;
            return false;
        } catch (IOException e4) {
            m39442l(7, e4);
            this.f46352k = null;
            this.f46351j = null;
            return false;
        }
    }
}
