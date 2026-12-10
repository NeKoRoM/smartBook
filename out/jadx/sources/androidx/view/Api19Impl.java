package androidx.view;

import android.view.View;
import androidx.annotation.RequiresApi;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@RequiresApi
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Landroidx/activity/Api19Impl;", "", "<init>", "()V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "a", "(Landroid/view/View;)Z", "activity-ktx_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class Api19Impl {

    /* JADX INFO: renamed from: a */
    public static final Api19Impl f1387a = new Api19Impl();

    private Api19Impl() {
    }

    /* JADX INFO: renamed from: a */
    public final boolean m247a(View view) {
        return view.isAttachedToWindow();
    }
}
