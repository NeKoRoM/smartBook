package androidx.view;

import android.view.View;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;

/* JADX INFO: renamed from: androidx.activity.ViewTreeFullyDrawnReporterOwner, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"Landroid/view/View;", "Landroidx/activity/FullyDrawnReporterOwner;", "fullyDrawnReporterOwner", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/view/View;Landroidx/activity/FullyDrawnReporterOwner;)V", "a", "(Landroid/view/View;)Landroidx/activity/FullyDrawnReporterOwner;", "activity_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmName
public final class View {
    /* JADX INFO: renamed from: a */
    public static final FullyDrawnReporterOwner m346a(android.view.View view) {
        Intrinsics.m151744j(view, "<this>");
        return (FullyDrawnReporterOwner) SequencesKt.m157819v(SequencesKt.m157798F(SequencesKt.m157785i(view, new Function1<android.view.View, android.view.View>() { // from class: androidx.activity.ViewTreeFullyDrawnReporterOwner$findViewTreeFullyDrawnReporterOwner$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final View invoke(View it) {
                Intrinsics.m151744j(it, "it");
                Object parent = it.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            }
        }), new Function1<android.view.View, FullyDrawnReporterOwner>() { // from class: androidx.activity.ViewTreeFullyDrawnReporterOwner$findViewTreeFullyDrawnReporterOwner$2
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final FullyDrawnReporterOwner invoke(View it) {
                Intrinsics.m151744j(it, "it");
                Object tag = it.getTag(R.id.f1473a);
                if (tag instanceof FullyDrawnReporterOwner) {
                    return (FullyDrawnReporterOwner) tag;
                }
                return null;
            }
        }));
    }

    /* JADX INFO: renamed from: b */
    public static final void m347b(android.view.View view, FullyDrawnReporterOwner fullyDrawnReporterOwner) {
        Intrinsics.m151744j(view, "<this>");
        Intrinsics.m151744j(fullyDrawnReporterOwner, "fullyDrawnReporterOwner");
        view.setTag(R.id.f1473a, fullyDrawnReporterOwner);
    }
}
