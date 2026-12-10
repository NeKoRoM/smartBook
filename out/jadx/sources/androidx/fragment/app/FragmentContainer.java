package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;

/* JADX INFO: loaded from: classes14.dex */
public abstract class FragmentContainer {
    /* JADX INFO: renamed from: b */
    public Fragment m30850b(Context context, String str, Bundle bundle) {
        return Fragment.instantiate(context, str, bundle);
    }

    /* JADX INFO: renamed from: c */
    public abstract View mo30818c(int i3);

    /* JADX INFO: renamed from: d */
    public abstract boolean mo30819d();
}
