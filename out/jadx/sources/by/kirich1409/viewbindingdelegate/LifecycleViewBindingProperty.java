package by.kirich1409.viewbindingdelegate;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.RestrictTo;
import androidx.p504lifecycle.DefaultLifecycleObserver;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.viewbinding.ViewBinding;
import by.kirich1409.viewbindingdelegate.internal.core.UtilsKt;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b'\u0018\u0000 \u0014*\n\b\u0000\u0010\u0002 \u0000*\u00020\u0001*\n\b\u0001\u0010\u0004 \u0001*\u00020\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005:\u0002#$B1\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00028\u0000H$¢\u0006\u0004\b\u0010\u0010\u0011J$\u0010\u0014\u001a\u00028\u00012\u0006\u0010\f\u001a\u00028\u00002\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u0012H\u0097\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\f\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\f\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\bH\u0017¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\bH\u0005¢\u0006\u0004\b\u001e\u0010\u001dR \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\b0\u00068\bX\u0088\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010 R\u0018\u0010\"\u001a\u0004\u0018\u00018\u00018\b@\bX\u0088\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010!¨\u0006%"}, m150671d2 = {"Lby/kirich1409/viewbindingdelegate/LifecycleViewBindingProperty;", "", "R", "Landroidx/viewbinding/ViewBinding;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "Lkotlin/Function1;", "viewBinder", "", "onViewDestroyed", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "thisRef", "h", "(Ljava/lang/Object;)V", "Landroidx/lifecycle/LifecycleOwner;", "c", "(Ljava/lang/Object;)Landroidx/lifecycle/LifecycleOwner;", "Lkotlin/reflect/KProperty;", "property", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/Object;Lkotlin/reflect/KProperty;)Landroidx/viewbinding/ViewBinding;", "", "e", "(Ljava/lang/Object;)Z", "", "i", "(Ljava/lang/Object;)Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "f", "a", "Lkotlin/jvm/functions/Function1;", "Landroidx/viewbinding/ViewBinding;", "viewBinding", "ClearOnDestroyLifecycleObserver", "Companion", "com.github.kirich1409.ViewBindingPropertyDelegate.core"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@RestrictTo
@SourceDebugExtension
public abstract class LifecycleViewBindingProperty<R, T extends ViewBinding> implements ViewBindingProperty<R, T> {

    /* JADX INFO: renamed from: d */
    private static final Companion f49705d = new Companion(null);

    /* JADX INFO: renamed from: e */
    private static final Handler f49706e = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Function1 viewBinder;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function1 onViewDestroyed;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private ViewBinding viewBinding;

    /* JADX INFO: renamed from: by.kirich1409.viewbindingdelegate.LifecycleViewBindingProperty$1 */
    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\n\b\u0000\u0010\u0001 \u0000*\u00020\u0000\"\n\b\u0001\u0010\u0003 \u0001*\u00020\u00022\u0006\u0010\u0004\u001a\u00028\u0001H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m150671d2 = {"", "R", "Landroidx/viewbinding/ViewBinding;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "it", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/viewbinding/ViewBinding;)V"}, m150672k = 3, m150673mv = {1, 8, 0})
    final class C37631 extends Lambda implements Function1<ViewBinding, Unit> {

        /* JADX INFO: renamed from: g */
        public static final C37631 f49710g = new C37631();

        C37631() {
            super(1);
        }

        /* JADX INFO: renamed from: b */
        public final void m42726b(ViewBinding it) {
            Intrinsics.m151744j(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m42726b((ViewBinding) obj);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0003\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\nJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\nJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\u000f\u0010\nR\u001c\u0010\u0003\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m150671d2 = {"Lby/kirich1409/viewbindingdelegate/LifecycleViewBindingProperty$ClearOnDestroyLifecycleObserver;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Lby/kirich1409/viewbindingdelegate/LifecycleViewBindingProperty;", "property", "<init>", "(Lby/kirich1409/viewbindingdelegate/LifecycleViewBindingProperty;)V", "Landroidx/lifecycle/LifecycleOwner;", "owner", "", "r", "(Landroidx/lifecycle/LifecycleOwner;)V", CampaignEx.JSON_KEY_AD_Q, "g", "i", "K", TtmlNode.TAG_P, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lby/kirich1409/viewbindingdelegate/LifecycleViewBindingProperty;", "com.github.kirich1409.ViewBindingPropertyDelegate.core"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private static final class ClearOnDestroyLifecycleObserver implements DefaultLifecycleObserver {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final LifecycleViewBindingProperty property;

        public ClearOnDestroyLifecycleObserver(LifecycleViewBindingProperty property) {
            Intrinsics.m151744j(property, "property");
            this.property = property;
        }

        @Override // androidx.p504lifecycle.DefaultLifecycleObserver
        /* JADX INFO: renamed from: K */
        public void mo17045K(LifecycleOwner owner) {
            Intrinsics.m151744j(owner, "owner");
        }

        @Override // androidx.p504lifecycle.DefaultLifecycleObserver
        /* JADX INFO: renamed from: g */
        public void mo17047g(LifecycleOwner owner) {
            Intrinsics.m151744j(owner, "owner");
        }

        @Override // androidx.p504lifecycle.DefaultLifecycleObserver
        /* JADX INFO: renamed from: i */
        public void mo17048i(LifecycleOwner owner) {
            Intrinsics.m151744j(owner, "owner");
        }

        @Override // androidx.p504lifecycle.DefaultLifecycleObserver
        /* JADX INFO: renamed from: p */
        public void mo17052p(LifecycleOwner owner) {
            Intrinsics.m151744j(owner, "owner");
            this.property.m42725f();
        }

        @Override // androidx.p504lifecycle.DefaultLifecycleObserver
        /* JADX INFO: renamed from: q */
        public void mo17053q(LifecycleOwner owner) {
            Intrinsics.m151744j(owner, "owner");
        }

        @Override // androidx.p504lifecycle.DefaultLifecycleObserver
        /* JADX INFO: renamed from: r */
        public void mo17054r(LifecycleOwner owner) {
            Intrinsics.m151744j(owner, "owner");
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"}, m150671d2 = {"Lby/kirich1409/viewbindingdelegate/LifecycleViewBindingProperty$Companion;", "", "()V", "mainHandler", "Landroid/os/Handler;", "com.github.kirich1409.ViewBindingPropertyDelegate.core"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public LifecycleViewBindingProperty(Function1 viewBinder, Function1 onViewDestroyed) {
        Intrinsics.m151744j(viewBinder, "viewBinder");
        Intrinsics.m151744j(onViewDestroyed, "onViewDestroyed");
        this.viewBinder = viewBinder;
        this.onViewDestroyed = onViewDestroyed;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final void m42723g(LifecycleViewBindingProperty this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.mo42701b();
    }

    /* JADX INFO: renamed from: h */
    private final void m42724h(Object thisRef) {
        Lifecycle lifecycle = mo42685c(thisRef).getLifecycle();
        Intrinsics.m151743i(lifecycle, "getLifecycleOwner(thisRef).lifecycle");
        if (lifecycle.getState() == Lifecycle.State.DESTROYED) {
            throw new IllegalStateException("Accessing viewBinding after Lifecycle is destroyed or hasn't been created yet. The instance of viewBinding isn't cached.");
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo42701b() {
        UtilsKt.m42742a();
        ViewBinding viewBinding = this.viewBinding;
        this.viewBinding = null;
        if (viewBinding != null) {
            this.onViewDestroyed.invoke(viewBinding);
        }
    }

    /* JADX INFO: renamed from: c */
    protected abstract LifecycleOwner mo42685c(Object thisRef);

    @Override // kotlin.properties.ReadOnlyProperty
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public ViewBinding getValue(Object thisRef, KProperty property) {
        Intrinsics.m151744j(thisRef, "thisRef");
        Intrinsics.m151744j(property, "property");
        UtilsKt.m42743b("access to ViewBinding from non UI (Main) thread");
        ViewBinding viewBinding = this.viewBinding;
        if (viewBinding != null) {
            return viewBinding;
        }
        if (!mo42686e(thisRef)) {
            throw new IllegalStateException(mo42703i(thisRef).toString());
        }
        if (ViewBindingPropertyDelegate.f49712a.m42727a()) {
            m42724h(thisRef);
        }
        Lifecycle lifecycle = mo42685c(thisRef).getLifecycle();
        Intrinsics.m151743i(lifecycle, "getLifecycleOwner(thisRef).lifecycle");
        if (lifecycle.getState() == Lifecycle.State.DESTROYED) {
            this.viewBinding = null;
            Log.w("ViewBindingProperty", "Accessing viewBinding after Lifecycle is destroyed or hasn't been created yet. The instance of viewBinding isn't cached.");
            return (ViewBinding) this.viewBinder.invoke(thisRef);
        }
        ViewBinding viewBinding2 = (ViewBinding) this.viewBinder.invoke(thisRef);
        lifecycle.mo31327a(new ClearOnDestroyLifecycleObserver(this));
        this.viewBinding = viewBinding2;
        return viewBinding2;
    }

    /* JADX INFO: renamed from: e */
    protected boolean mo42686e(Object thisRef) {
        Intrinsics.m151744j(thisRef, "thisRef");
        return true;
    }

    /* JADX INFO: renamed from: f */
    protected final void m42725f() {
        if (f49706e.post(new Runnable() { // from class: by.kirich1409.viewbindingdelegate.a
            @Override // java.lang.Runnable
            public final void run() {
                LifecycleViewBindingProperty.m42723g(this.f49729b);
            }
        })) {
            return;
        }
        mo42701b();
    }

    /* JADX INFO: renamed from: i */
    protected String mo42703i(Object thisRef) {
        Intrinsics.m151744j(thisRef, "thisRef");
        return "Host view isn't ready. LifecycleViewBindingProperty.isViewInitialized return false";
    }
}
