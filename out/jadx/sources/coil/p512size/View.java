package coil.p512size;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.jvm.JvmName;

/* JADX INFO: renamed from: coil.size.ViewSizeResolvers, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a1\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"Landroid/view/View;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "subtractPadding", "Lcoil/size/ViewSizeResolver;", "a", "(Landroid/view/View;Z)Lcoil/size/ViewSizeResolver;", "coil-base_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@JvmName
public final class View {
    /* JADX INFO: renamed from: a */
    public static final ViewSizeResolver m43301a(android.view.View view, boolean z2) {
        return new RealViewSizeResolver(view, z2);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ ViewSizeResolver m43302b(android.view.View view, boolean z2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = true;
        }
        return m43301a(view, z2);
    }
}
