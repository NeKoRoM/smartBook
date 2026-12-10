package com.google.android.exoplayer2;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
public final class RendererConfiguration {

    /* JADX INFO: renamed from: b */
    public static final RendererConfiguration f74081b = new RendererConfiguration(false);

    /* JADX INFO: renamed from: a */
    public final boolean f74082a;

    public RendererConfiguration(boolean z2) {
        this.f74082a = z2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && RendererConfiguration.class == obj.getClass() && this.f74082a == ((RendererConfiguration) obj).f74082a;
    }

    public int hashCode() {
        return !this.f74082a ? 1 : 0;
    }
}
