package com.bytedance.adsdk.ugeno.qsH;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.qsH.Sg */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5883Sg {

    /* JADX INFO: renamed from: Sg */
    private DataSetObserver f63679Sg;
    private final DataSetObservable YFl = new DataSetObservable();

    /* JADX INFO: renamed from: Sg */
    public Parcelable m56609Sg() {
        return null;
    }

    public float YFl(int i3) {
        return 1.0f;
    }

    public abstract int YFl();

    public int YFl(Object obj) {
        return -1;
    }

    @Deprecated
    public Object YFl(View view, int i3) {
        throw new UnsupportedOperationException("Required method instantiateItem was not overridden");
    }

    public Object YFl(ViewGroup viewGroup, int i3) {
        return YFl((View) viewGroup, i3);
    }

    void YFl(DataSetObserver dataSetObserver) {
        synchronized (this) {
            this.f63679Sg = dataSetObserver;
        }
    }

    @Deprecated
    public void YFl(View view, int i3, Object obj) {
        throw new UnsupportedOperationException("Required method destroyItem was not overridden");
    }

    public void YFl(ViewGroup viewGroup, int i3, Object obj) {
        YFl((View) viewGroup, i3, obj);
    }

    public abstract boolean YFl(View view, Object obj);

    /* JADX INFO: renamed from: tN */
    public void m56610tN() {
        synchronized (this) {
            try {
                DataSetObserver dataSetObserver = this.f63679Sg;
                if (dataSetObserver != null) {
                    dataSetObserver.onChanged();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.YFl.notifyChanged();
    }
}
