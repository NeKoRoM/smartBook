package coil.target;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.p504lifecycle.AbstractC2380a;
import androidx.p504lifecycle.DefaultLifecycleObserver;
import androidx.p504lifecycle.LifecycleOwner;
import coil.transition.TransitionTarget;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\fJ\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\bH\u0004¢\u0006\u0004\b\u0017\u0010\fJ\u000f\u0010\u0018\u001a\u00020\nH\u0004¢\u0006\u0004\b\u0018\u0010\u0007R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001e\u0010\u0016\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010\f¨\u0006 "}, m150671d2 = {"Lcoil/target/GenericViewTarget;", "Landroid/view/View;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcoil/target/ViewTarget;", "Lcoil/transition/TransitionTarget;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "<init>", "()V", "Landroid/graphics/drawable/Drawable;", "placeholder", "", "c", "(Landroid/graphics/drawable/Drawable;)V", "error", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "result", "a", "Landroidx/lifecycle/LifecycleOwner;", "owner", CampaignEx.JSON_KEY_AD_Q, "(Landroidx/lifecycle/LifecycleOwner;)V", "K", "drawable", CampaignEx.JSON_KEY_AD_K, "h", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "isStarted", "e", "()Landroid/graphics/drawable/Drawable;", "f", "coil-base_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public abstract class GenericViewTarget<T extends View> implements ViewTarget<T>, TransitionTarget, DefaultLifecycleObserver {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private boolean isStarted;

    @Override // androidx.p504lifecycle.DefaultLifecycleObserver
    /* JADX INFO: renamed from: K */
    public void mo17045K(LifecycleOwner owner) {
        this.isStarted = false;
        m43305h();
    }

    @Override // coil.target.Target
    /* JADX INFO: renamed from: a */
    public void mo43230a(Drawable result) {
        m43306k(result);
    }

    @Override // coil.target.Target
    /* JADX INFO: renamed from: c */
    public void mo43231c(Drawable placeholder) {
        m43306k(placeholder);
    }

    @Override // coil.target.Target
    /* JADX INFO: renamed from: d */
    public void mo43232d(Drawable error) {
        m43306k(error);
    }

    @Override // coil.transition.TransitionTarget
    /* JADX INFO: renamed from: e */
    public abstract Drawable mo43303e();

    /* JADX INFO: renamed from: f */
    public abstract void mo43304f(Drawable drawable);

    @Override // androidx.p504lifecycle.DefaultLifecycleObserver
    /* JADX INFO: renamed from: g */
    public /* synthetic */ void mo17047g(LifecycleOwner lifecycleOwner) {
        AbstractC2380a.m31502d(this, lifecycleOwner);
    }

    /* JADX INFO: renamed from: h */
    protected final void m43305h() {
        Object objMo43303e = mo43303e();
        Animatable animatable = objMo43303e instanceof Animatable ? (Animatable) objMo43303e : null;
        if (animatable == null) {
            return;
        }
        if (this.isStarted) {
            animatable.start();
        } else {
            animatable.stop();
        }
    }

    @Override // androidx.p504lifecycle.DefaultLifecycleObserver
    /* JADX INFO: renamed from: i */
    public /* synthetic */ void mo17048i(LifecycleOwner lifecycleOwner) {
        AbstractC2380a.m31501c(this, lifecycleOwner);
    }

    /* JADX INFO: renamed from: k */
    protected final void m43306k(Drawable drawable) {
        Object objMo43303e = mo43303e();
        Animatable animatable = objMo43303e instanceof Animatable ? (Animatable) objMo43303e : null;
        if (animatable != null) {
            animatable.stop();
        }
        mo43304f(drawable);
        m43305h();
    }

    @Override // androidx.p504lifecycle.DefaultLifecycleObserver
    /* JADX INFO: renamed from: p */
    public /* synthetic */ void mo17052p(LifecycleOwner lifecycleOwner) {
        AbstractC2380a.m31500b(this, lifecycleOwner);
    }

    @Override // androidx.p504lifecycle.DefaultLifecycleObserver
    /* JADX INFO: renamed from: q */
    public void mo17053q(LifecycleOwner owner) {
        this.isStarted = true;
        m43305h();
    }

    @Override // androidx.p504lifecycle.DefaultLifecycleObserver
    /* JADX INFO: renamed from: r */
    public /* synthetic */ void mo17054r(LifecycleOwner lifecycleOwner) {
        AbstractC2380a.m31499a(this, lifecycleOwner);
    }
}
