package com.yandex.div.core.view2;

import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleEventObserver;
import androidx.p504lifecycle.LifecycleOwner;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.dagger.DivScope;
import com.yandex.div.core.expression.ExpressionsRuntimeProvider;
import com.yandex.div.internal.Log;
import java.util.HashMap;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0011\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0012¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R<\u0010\u0016\u001a*\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00120\u0011j\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0012`\u00138\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00018\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00198\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001a¨\u0006\u001e"}, m150671d2 = {"Lcom/yandex/div/core/view2/ReleaseManager;", "", "Lcom/yandex/div/core/expression/ExpressionsRuntimeProvider;", "runtimeProvider", "<init>", "(Lcom/yandex/div/core/expression/ExpressionsRuntimeProvider;)V", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lcom/yandex/div/core/view2/Div2View;", "divView", "c", "(Landroidx/lifecycle/LifecycleOwner;Lcom/yandex/div/core/view2/Div2View;)Ljava/lang/Object;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div/core/view2/Div2View;)V", "a", "Lcom/yandex/div/core/expression/ExpressionsRuntimeProvider;", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/HashMap;", "divToRelease", "Ljava/lang/Object;", "monitor", "Landroidx/lifecycle/LifecycleEventObserver;", "Landroidx/lifecycle/LifecycleEventObserver;", "observer", "e", "Companion", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@DivScope
@SourceDebugExtension
public class ReleaseManager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ExpressionsRuntimeProvider runtimeProvider;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final HashMap divToRelease;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Object monitor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final LifecycleEventObserver observer;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f132696a;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f132696a = iArr;
        }
    }

    public ReleaseManager(ExpressionsRuntimeProvider runtimeProvider) {
        Intrinsics.m151744j(runtimeProvider, "runtimeProvider");
        this.runtimeProvider = runtimeProvider;
        this.divToRelease = new HashMap();
        this.monitor = new Object();
        this.observer = new LifecycleEventObserver() { // from class: com.yandex.div.core.view2.v
            @Override // androidx.p504lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                ReleaseManager.m121188e(this.f134201b, lifecycleOwner, event);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public Object m121187c(LifecycleOwner lifecycleOwner, Div2View divView) {
        Object objValueOf;
        synchronized (this.monitor) {
            try {
                if (this.divToRelease.containsKey(lifecycleOwner)) {
                    Set set = (Set) this.divToRelease.get(lifecycleOwner);
                    objValueOf = set != null ? Boolean.valueOf(set.add(divView)) : null;
                } else {
                    this.divToRelease.put(lifecycleOwner, SetsKt.m151244g(divView));
                    lifecycleOwner.getLifecycle().mo31327a(this.observer);
                    objValueOf = Unit.f175455a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return objValueOf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m121188e(ReleaseManager this$0, LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(source, "source");
        Intrinsics.m151744j(event, "event");
        synchronized (this$0.monitor) {
            try {
                if (WhenMappings.f132696a[event.ordinal()] == 1) {
                    Set<Div2View> set = (Set) this$0.divToRelease.get(source);
                    if (set != null) {
                        Intrinsics.m151743i(set, "divToRelease[source]");
                        for (Div2View div2View : set) {
                            div2View.m120993R();
                            this$0.runtimeProvider.m120390c(div2View);
                        }
                    }
                    this$0.divToRelease.remove(source);
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m121189d(final Div2View divView) {
        Intrinsics.m151744j(divView, "divView");
        LifecycleOwner lifecycleOwner$div_release = divView.getContext().getLifecycleOwner();
        if (lifecycleOwner$div_release != null) {
            m121187c(lifecycleOwner$div_release, divView);
            return;
        }
        if (!ViewCompat.m27908Y(divView)) {
            divView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.yandex.div.core.view2.ReleaseManager$observeDivLifecycle$$inlined$doOnAttach$1
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view) {
                    Intrinsics.m151744j(view, "view");
                    divView.removeOnAttachStateChangeListener(this);
                    LifecycleOwner lifecycleOwnerM31491a = androidx.p504lifecycle.View.m31491a(divView);
                    if (lifecycleOwnerM31491a != null) {
                        this.m121187c(lifecycleOwnerM31491a, divView);
                    } else {
                        Log.m123257f("ReleaseManager", "Attempt to bind a Div2View, which has no LifecycleOwner. Release event will not be caught! If you're using some long-lived resources, like a video player, call cleanup explicitly when you don't need Div2View anymore");
                    }
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view) {
                    Intrinsics.m151744j(view, "view");
                }
            });
            return;
        }
        LifecycleOwner lifecycleOwnerM31491a = androidx.p504lifecycle.View.m31491a(divView);
        if (lifecycleOwnerM31491a != null) {
            m121187c(lifecycleOwnerM31491a, divView);
        } else {
            Log.m123257f("ReleaseManager", "Attempt to bind a Div2View, which has no LifecycleOwner. Release event will not be caught! If you're using some long-lived resources, like a video player, call cleanup explicitly when you don't need Div2View anymore");
        }
    }
}
