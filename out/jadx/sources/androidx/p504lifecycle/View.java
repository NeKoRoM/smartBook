package androidx.p504lifecycle;

import android.view.View;
import androidx.p504lifecycle.runtime.R;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;

/* JADX INFO: renamed from: androidx.lifecycle.ViewTreeLifecycleOwner, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"Landroid/view/View;", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/view/View;Landroidx/lifecycle/LifecycleOwner;)V", "a", "(Landroid/view/View;)Landroidx/lifecycle/LifecycleOwner;", "lifecycle-runtime_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmName
public final class View {
    /* JADX INFO: renamed from: a */
    public static final LifecycleOwner m31491a(android.view.View view) {
        Intrinsics.m151744j(view, "<this>");
        return (LifecycleOwner) SequencesKt.m157819v(SequencesKt.m157798F(SequencesKt.m157785i(view, new Function1<android.view.View, android.view.View>() { // from class: androidx.lifecycle.ViewTreeLifecycleOwner$findViewTreeLifecycleOwner$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final View invoke(View currentView) {
                Intrinsics.m151744j(currentView, "currentView");
                Object parent = currentView.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            }
        }), new Function1<android.view.View, LifecycleOwner>() { // from class: androidx.lifecycle.ViewTreeLifecycleOwner$findViewTreeLifecycleOwner$2
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final LifecycleOwner invoke(View viewParent) {
                Intrinsics.m151744j(viewParent, "viewParent");
                Object tag = viewParent.getTag(R.id.f38529a);
                if (tag instanceof LifecycleOwner) {
                    return (LifecycleOwner) tag;
                }
                return null;
            }
        }));
    }

    /* JADX INFO: renamed from: b */
    public static final void m31492b(android.view.View view, LifecycleOwner lifecycleOwner) {
        Intrinsics.m151744j(view, "<this>");
        view.setTag(R.id.f38529a, lifecycleOwner);
    }
}
