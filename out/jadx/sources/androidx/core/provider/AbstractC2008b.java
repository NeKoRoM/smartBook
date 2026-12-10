package androidx.core.provider;

import android.content.Context;
import android.net.Uri;
import android.os.Build;

/* JADX INFO: renamed from: androidx.core.provider.b */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC2008b {
    /* JADX INFO: renamed from: a */
    public static FontProvider.ContentQueryWrapper m27546a(Context context, Uri uri) {
        return Build.VERSION.SDK_INT < 24 ? new FontProvider.ContentQueryWrapperApi16Impl(context, uri) : new FontProvider.ContentQueryWrapperApi24Impl(context, uri);
    }
}
