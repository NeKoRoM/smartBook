package coil.target;

import android.view.View;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003R\u0012\u0010\u0004\u001a\u00028\u0000X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0003"}, m150671d2 = {"Lcoil/target/ViewTarget;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroid/view/View;", "Lcoil/target/Target;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "getView", "()Landroid/view/View;", "coil-base_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public interface ViewTarget<T extends View> extends Target {

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class DefaultImpls {
    }

    View getView();
}
