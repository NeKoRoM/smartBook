package androidx.media3.common;

import android.os.Bundle;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public interface Bundleable {

    /* JADX INFO: loaded from: classes3.dex */
    public interface Creator<T extends Bundleable> {
        Bundleable fromBundle(Bundle bundle);
    }

    Bundle toBundle();
}
