package androidx.compose.foundation.content.internal;

import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.ContextWrapper;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import androidx.compose.p005ui.draganddrop.DragAndDropEvent;
import androidx.compose.p005ui.draganddrop.DragAndDrop_androidKt;
import androidx.compose.p005ui.node.DelegatableNode;
import androidx.compose.p005ui.node.DelegatableNode_androidKt;
import androidx.core.app.NotificationCompat;
import androidx.core.view.DragAndDropPermissionsCompat;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"Landroidx/compose/ui/node/DelegatableNode;", "Landroidx/compose/ui/draganddrop/DragAndDropEvent;", NotificationCompat.CATEGORY_EVENT, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/node/DelegatableNode;Landroidx/compose/ui/draganddrop/DragAndDropEvent;)V", "Landroid/content/ClipData;", "", "a", "(Landroid/content/ClipData;)Z", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/app/Activity;", "c", "(Landroid/view/View;)Landroid/app/Activity;", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class DragAndDropRequestPermission_androidKt {
    /* JADX INFO: renamed from: a */
    private static final boolean m4289a(ClipData clipData) {
        int itemCount = clipData.getItemCount();
        for (int i3 = 0; i3 < itemCount; i3++) {
            Uri uri = clipData.getItemAt(i3).getUri();
            if (uri != null && Intrinsics.m151739e(uri.getScheme(), "content")) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static final void m4290b(DelegatableNode delegatableNode, DragAndDropEvent dragAndDropEvent) {
        Activity activityM4291c;
        if (Build.VERSION.SDK_INT >= 24 && m4289a(DragAndDrop_androidKt.m17104b(dragAndDropEvent).getClipData()) && delegatableNode.getNode().getIsAttached() && (activityM4291c = m4291c(DelegatableNode_androidKt.m19998a(delegatableNode))) != null) {
            DragAndDropPermissionsCompat.m27747a(activityM4291c, DragAndDrop_androidKt.m17104b(dragAndDropEvent));
        }
    }

    /* JADX INFO: renamed from: c */
    private static final Activity m4291c(View view) {
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }
}
