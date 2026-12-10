package androidx.media3.exoplayer;

import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes5.dex */
@UnstableApi
public final class RendererConfiguration {

    /* JADX INFO: renamed from: c */
    public static final RendererConfiguration f40802c = new RendererConfiguration(0, false);

    /* JADX INFO: renamed from: a */
    public final int f40803a;

    /* JADX INFO: renamed from: b */
    public final boolean f40804b;

    public RendererConfiguration(int i3, boolean z2) {
        this.f40803a = i3;
        this.f40804b = z2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || RendererConfiguration.class != obj.getClass()) {
            return false;
        }
        RendererConfiguration rendererConfiguration = (RendererConfiguration) obj;
        return this.f40803a == rendererConfiguration.f40803a && this.f40804b == rendererConfiguration.f40804b;
    }

    public int hashCode() {
        return (this.f40803a << 1) + (this.f40804b ? 1 : 0);
    }
}
