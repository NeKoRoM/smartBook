package androidx.webkit.internal;

import java.util.Objects;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: loaded from: classes9.dex */
public class WebMessagePayloadAdapter implements WebMessagePayloadBoundaryInterface {

    /* JADX INFO: renamed from: b */
    private final int f48366b;

    /* JADX INFO: renamed from: c */
    private final String f48367c;

    /* JADX INFO: renamed from: d */
    private final byte[] f48368d;

    public WebMessagePayloadAdapter(String str) {
        this.f48366b = 0;
        this.f48367c = str;
        this.f48368d = null;
    }

    public WebMessagePayloadAdapter(byte[] bArr) {
        this.f48366b = 1;
        this.f48367c = null;
        this.f48368d = bArr;
    }

    /* JADX INFO: renamed from: a */
    private void m41554a(int i3) {
        if (this.f48366b == i3) {
            return;
        }
        throw new IllegalStateException("Expected " + i3 + ", but type is " + this.f48366b);
    }

    @Override // org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface
    public byte[] getAsArrayBuffer() {
        m41554a(1);
        byte[] bArr = this.f48368d;
        Objects.requireNonNull(bArr);
        return bArr;
    }

    @Override // org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface
    public String getAsString() {
        m41554a(0);
        return this.f48367c;
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public String[] getSupportedFeatures() {
        return new String[0];
    }

    @Override // org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface
    public int getType() {
        return this.f48366b;
    }
}
